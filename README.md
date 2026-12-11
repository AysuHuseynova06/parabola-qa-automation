# parabola-qa-automation

parabola.az "Tələbə qrupları" modulunun test avtomatlaşdırması.

Alətlər: Java, Selenium, Cucumber (Gherkin), RestAssured, TestNG, MySQL (JDBC), Log4j2.

Başlamaq:
1. `src/main/resources/config.properties.example` faylını eyni qovluqda `config.properties` adı ilə kopyalayın və dəyərləri doldurun.
2. `mvn clean test` və ya IntelliJ-də `TestRunner`-i işə salın.

Tag-lar: `@api`, `@db`, `@ui`, `@smoke`, `@positive`, `@negative`.
Loglar: `logs/test.log`. Hesabat: `target/cucumber-report.html`.