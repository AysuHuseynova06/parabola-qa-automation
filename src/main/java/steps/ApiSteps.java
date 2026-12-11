package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import utils.Config;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

import static org.testng.Assert.assertEquals;

public class ApiSteps {

    private static final Logger log = LogManager.getLogger(ApiSteps.class);
    private static final Map<String, String> TOKENS = new ConcurrentHashMap<>();

    private RequestSpecification request;
    private Response response;
    private String endpoint;
    private int statusCode;
    private String body;
    private final Map<String, String> keystore = new HashMap<>();
    private final String unique = UUID.randomUUID().toString().substring(0, 8);

    private String fill(String text) {
        String result = text.replace("{{unique}}", unique);
        for (Map.Entry<String, String> e : keystore.entrySet()) {
            result = result.replace("{{" + e.getKey() + "}}", e.getValue());
        }
        java.util.regex.Matcher m = java.util.regex.Pattern
                .compile("\\{\\{cfg\\.([A-Za-z0-9.]+)\\}\\}").matcher(result);
        StringBuffer sb = new StringBuffer();
        while (m.find()) {
            m.appendReplacement(sb, java.util.regex.Matcher.quoteReplacement(Config.get(m.group(1))));
        }
        m.appendTail(sb);
        return sb.toString();
    }

    private static String login(String role) {
        return TOKENS.computeIfAbsent(role, r -> {
            Response res = RestAssured.given()
                    .baseUri(Config.get("base.url"))
                    .contentType(ContentType.JSON)
                    .body(Map.of(
                            "email", Config.get(r + ".email"),
                            "password", Config.get(r + ".password"),
                            "captchaToken", Config.get("captcha.token")))
                    .post("/auth/login");
            if (res.statusCode() != 200) {
                throw new RuntimeException("Login alınmadı: " + r + " -> " + res.statusCode());
            }
            return res.jsonPath().getString("token");
        });
    }

    @Given("Define new request")
    public void define_new_request() {
        request = RestAssured.given();
    }

    @Given("Add base url {string}")
    public void add_base_url(String url) {
        request = request.baseUri(url);
    }

    @Given("Add bearer token of {string}")
    public void add_bearer_token(String role) {
        request = request.header("Authorization", "Bearer " + login(role));
    }

    @Given("Add endpoint {string}")
    public void add_endpoint(String endpoint) {
        this.endpoint = fill(endpoint);
    }

    @Given("Add header key {string} and value {string}")
    public void add_header(String key, String value) {
        request = request.header(key, value);
    }

    @Given("Add request body:")
    public void add_request_body(String body) {
        request = request.body(fill(body));
    }

    @When("Send {string} method")
    public void send_method(String methodType) {
        try {
            switch (methodType.toUpperCase()) {
                case "POST":
                    response = request.when().post(endpoint);
                    break;
                case "GET":
                    response = request.when().get(endpoint);
                    break;
                case "PUT":
                    response = request.when().put(endpoint);
                    break;
                case "DELETE":
                    response = request.when().delete(endpoint);
                    break;
            }
            statusCode = response.statusCode();
            body = response.asString();
        } catch (Exception e) {
            if (e instanceof io.restassured.internal.http.HttpResponseException) {
                statusCode = ((io.restassured.internal.http.HttpResponseException) e).getStatusCode();
                body = e.getMessage();
                response = null;
            } else {
                throw new RuntimeException(e);
            }
        }
        log.info("{} {} -> {} {}", methodType, endpoint, statusCode, body);
    }
    @Then("Check response code is {string}")
    public void check_response_code(String expectedCode) {
        assertEquals(String.valueOf(statusCode), expectedCode, body);
    }
    @Then("Check response field {string} equals {string}")
    public void check_response_field(String field, String expectedValue) {
        assertEquals(response.jsonPath().getString(field), expectedValue);
    }

    @Then("Get {string} jsonpath value from response and store as keystore {string}")
    public void store_value(String field, String keyName) {
        keystore.put(keyName, response.jsonPath().getString(field));
    }
    @Then("Check in database that query {string} returns {string}")
    public void check_database(String query, String expected) throws Exception {
        String sql = fill(query);
        try (Connection c = DriverManager.getConnection(
                Config.get("db.url"), Config.get("db.user"), Config.get("db.password"));
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            String actual = rs.next() ? rs.getString(1) : "NO_ROWS";
            log.info("DB: {} -> {}", sql, actual);
            assertEquals(actual, fill(expected));
        }
    }
}
