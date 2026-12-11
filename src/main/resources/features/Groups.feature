Feature: Tələbə qrupları API

  @api @smoke @positive
  Scenario: Müəllimin tələbə qrupunu uğurla yaratması
    Given Define new request
    And Add base url "https://test.parabola.az/parabola"
    And Add bearer token of "teacher1"
    And Add endpoint "/groups"
    And Add header key "Content-Type" and value "application/json"
    And Add request body:
      """
      { "name": "API-auto-{{unique}}" }
      """
    When Send "POST" method
    Then Check response code is "201"
    And Check response field "memberCount" equals "0"
    And Check response field "groupType" equals "STUDENT"

  @api @negative
  Scenario: Tokensiz qrupun yaradılması
    Given Define new request
    And Add base url "https://test.parabola.az/parabola"
    And Add endpoint "/groups"
    And Add header key "Content-Type" and value "application/json"
    And Add request body:
      """
      { "name": "API-auto-{{unique}}" }
      """
    When Send "POST" method
    Then Check response code is "401"

  @api @smoke @positive
  Scenario: Tələbənin düzgün kodla üzvlük sorğusu göndərməsi
    Given Define new request
    And Add base url "https://test.parabola.az/parabola"
    And Add bearer token of "teacher1"
    And Add endpoint "/groups"
    And Add header key "Content-Type" and value "application/json"
    And Add request body:
      """
      { "name": "API-auto-{{unique}}" }
      """
    When Send "POST" method
    Then Check response code is "201"
    And Get "groupCode" jsonpath value from response and store as keystore "groupCode"
    Given Define new request
    And Add base url "https://test.parabola.az/parabola"
    And Add bearer token of "student"
    And Add endpoint "/groups/join"
    And Add header key "Content-Type" and value "application/json"
    And Add request body:
      """
      { "groupCode": "{{groupCode}}" }
      """
    When Send "POST" method
    Then Check response code is "201"
    And Check response field "status" equals "PENDING"
  @api @negative
  Scenario: Boş adla qrupun yaradılmaması
    Given Define new request
    And Add base url "https://test.parabola.az/parabola"
    And Add bearer token of "teacher1"
    And Add endpoint "/groups"
    And Add header key "Content-Type" and value "application/json"
    And Add request body:
      """
      { "name": "" }
      """
    When Send "POST" method
    Then Check response code is "400"

  @api @negative
  Scenario: Eyni müəllifin eyni adla ikinci qrup yarada bilməməsi
    Given Define new request
    And Add base url "https://test.parabola.az/parabola"
    And Add bearer token of "teacher1"
    And Add endpoint "/groups"
    And Add header key "Content-Type" and value "application/json"
    And Add request body:
      """
      { "name": "API-auto-{{unique}}" }
      """
    When Send "POST" method
    Then Check response code is "201"
    Given Define new request
    And Add base url "https://test.parabola.az/parabola"
    And Add bearer token of "teacher1"
    And Add endpoint "/groups"
    And Add header key "Content-Type" and value "application/json"
    And Add request body:
      """
      { "name": "API-auto-{{unique}}" }
      """
    When Send "POST" method
    Then Check response code is "409"

  @api @negative
  Scenario: Mövcud olmayan kodla sorğunun göndərilməməsi
    Given Define new request
    And Add base url "https://test.parabola.az/parabola"
    And Add bearer token of "student"
    And Add endpoint "/groups/join"
    And Add header key "Content-Type" and value "application/json"
    And Add request body:
      """
      { "groupCode": "ZZZZ9999" }
      """
    When Send "POST" method
    Then Check response code is "404"

  @api @negative
  Scenario: Eyni koda ikinci sorğunun göndərilməməsi
    Given Define new request
    And Add base url "https://test.parabola.az/parabola"
    And Add bearer token of "teacher1"
    And Add endpoint "/groups"
    And Add header key "Content-Type" and value "application/json"
    And Add request body:
      """
      { "name": "API-auto-{{unique}}" }
      """
    When Send "POST" method
    Then Check response code is "201"
    And Get "groupCode" jsonpath value from response and store as keystore "groupCode"
    Given Define new request
    And Add base url "https://test.parabola.az/parabola"
    And Add bearer token of "student"
    And Add endpoint "/groups/join"
    And Add header key "Content-Type" and value "application/json"
    And Add request body:
      """
      { "groupCode": "{{groupCode}}" }
      """
    When Send "POST" method
    Then Check response code is "201"
    Given Define new request
    And Add base url "https://test.parabola.az/parabola"
    And Add bearer token of "student"
    And Add endpoint "/groups/join"
    And Add header key "Content-Type" and value "application/json"
    And Add request body:
      """
      { "groupCode": "{{groupCode}}" }
      """
    When Send "POST" method
    Then Check response code is "409"

  @api @smoke @positive
  Scenario: Müəllimin tələbənin sorğusunu təsdiq etməsi
    Given Define new request
    And Add base url "https://test.parabola.az/parabola"
    And Add bearer token of "teacher1"
    And Add endpoint "/groups"
    And Add header key "Content-Type" and value "application/json"
    And Add request body:
      """
      { "name": "API-auto-{{unique}}" }
      """
    When Send "POST" method
    Then Check response code is "201"
    And Get "groupCode" jsonpath value from response and store as keystore "groupCode"
    Given Define new request
    And Add base url "https://test.parabola.az/parabola"
    And Add bearer token of "student"
    And Add endpoint "/groups/join"
    And Add header key "Content-Type" and value "application/json"
    And Add request body:
      """
      { "groupCode": "{{groupCode}}" }
      """
    When Send "POST" method
    Then Check response code is "201"
    And Get "id" jsonpath value from response and store as keystore "requestId"
    Given Define new request
    And Add base url "https://test.parabola.az/parabola"
    And Add bearer token of "teacher1"
    And Add endpoint "/groups/members/{{requestId}}/approve"
    When Send "POST" method
    Then Check response code is "200"
    And Check response field "status" equals "APPROVED"

  @api @negative
  Scenario: Başqa müəllimin sorğunu təsdiq edə bilməməsi
    Given Define new request
    And Add base url "https://test.parabola.az/parabola"
    And Add bearer token of "teacher1"
    And Add endpoint "/groups"
    And Add header key "Content-Type" and value "application/json"
    And Add request body:
      """
      { "name": "API-auto-{{unique}}" }
      """
    When Send "POST" method
    Then Check response code is "201"
    And Get "groupCode" jsonpath value from response and store as keystore "groupCode"
    Given Define new request
    And Add base url "https://test.parabola.az/parabola"
    And Add bearer token of "student"
    And Add endpoint "/groups/join"
    And Add header key "Content-Type" and value "application/json"
    And Add request body:
      """
      { "groupCode": "{{groupCode}}" }
      """
    When Send "POST" method
    Then Check response code is "201"
    And Get "id" jsonpath value from response and store as keystore "requestId"
    Given Define new request
    And Add base url "https://test.parabola.az/parabola"
    And Add bearer token of "teacher2"
    And Add endpoint "/groups/members/{{requestId}}/approve"
    When Send "POST" method
    Then Check response code is "403"

  @api @negative
  Scenario: Tokensiz gözləyən sorğuların alınmaması
    Given Define new request
    And Add base url "https://test.parabola.az/parabola"
    And Add endpoint "/groups/pending-members"
    When Send "GET" method
    Then Check response code is "401"



  @db @positive
  Scenario: Yaradılan qrupun bazada saxlanması
    Given Define new request
    And Add base url "https://test.parabola.az/parabola"
    And Add bearer token of "teacher1"
    And Add endpoint "/groups"
    And Add header key "Content-Type" and value "application/json"
    And Add request body:
      """
      { "name": "API-auto-{{unique}}" }
      """
    When Send "POST" method
    Then Check response code is "201"
    And Get "groupCode" jsonpath value from response and store as keystore "groupCode"
    And Check in database that query "SELECT name FROM student_groups WHERE group_code = '{{groupCode}}'" returns "API-auto-{{unique}}"
    And Check in database that query "SELECT group_type FROM student_groups WHERE group_code = '{{groupCode}}'" returns "STUDENT"
    And Check in database that query "SELECT LENGTH(group_code) FROM student_groups WHERE group_code = '{{groupCode}}'" returns "8"
  @db @positive
  Scenario: Üzvlük sorğusunun bazada PENDING statusu ilə saxlanması
    Given Define new request
    And Add base url "https://test.parabola.az/parabola"
    And Add bearer token of "teacher1"
    And Add endpoint "/groups"
    And Add header key "Content-Type" and value "application/json"
    And Add request body:
      """
      { "name": "API-auto-{{unique}}" }
      """
    When Send "POST" method
    Then Check response code is "201"
    And Get "groupCode" jsonpath value from response and store as keystore "groupCode"
    Given Define new request
    And Add base url "https://test.parabola.az/parabola"
    And Add bearer token of "student"
    And Add endpoint "/groups/join"
    And Add header key "Content-Type" and value "application/json"
    And Add request body:
      """
      { "groupCode": "{{groupCode}}" }
      """
    When Send "POST" method
    Then Check response code is "201"
    And Get "id" jsonpath value from response and store as keystore "requestId"
    And Check in database that query "SELECT status FROM group_members WHERE id = {{requestId}}" returns "PENDING"

  @db @positive
  Scenario: Təsdiqdən sonra bazada statusun APPROVED olması
    Given Define new request
    And Add base url "https://test.parabola.az/parabola"
    And Add bearer token of "teacher1"
    And Add endpoint "/groups"
    And Add header key "Content-Type" and value "application/json"
    And Add request body:
      """
      { "name": "API-auto-{{unique}}" }
      """
    When Send "POST" method
    Then Check response code is "201"
    And Get "groupCode" jsonpath value from response and store as keystore "groupCode"
    Given Define new request
    And Add base url "https://test.parabola.az/parabola"
    And Add bearer token of "student"
    And Add endpoint "/groups/join"
    And Add header key "Content-Type" and value "application/json"
    And Add request body:
      """
      { "groupCode": "{{groupCode}}" }
      """
    When Send "POST" method
    Then Check response code is "201"
    And Get "id" jsonpath value from response and store as keystore "requestId"
    Given Define new request
    And Add base url "https://test.parabola.az/parabola"
    And Add bearer token of "teacher1"
    And Add endpoint "/groups/members/{{requestId}}/approve"
    When Send "POST" method
    Then Check response code is "200"
    And Check in database that query "SELECT status FROM group_members WHERE id = {{requestId}}" returns "APPROVED"

  @db @positive
  Scenario: Rədd edildikdən sonra bazada statusun REJECTED olması
    Given Define new request
    And Add base url "https://test.parabola.az/parabola"
    And Add bearer token of "teacher1"
    And Add endpoint "/groups"
    And Add header key "Content-Type" and value "application/json"
    And Add request body:
      """
      { "name": "API-auto-{{unique}}" }
      """
    When Send "POST" method
    Then Check response code is "201"
    And Get "groupCode" jsonpath value from response and store as keystore "groupCode"
    Given Define new request
    And Add base url "https://test.parabola.az/parabola"
    And Add bearer token of "student"
    And Add endpoint "/groups/join"
    And Add header key "Content-Type" and value "application/json"
    And Add request body:
      """
      { "groupCode": "{{groupCode}}" }
      """
    When Send "POST" method
    Then Check response code is "201"
    And Get "id" jsonpath value from response and store as keystore "requestId"
    Given Define new request
    And Add base url "https://test.parabola.az/parabola"
    And Add bearer token of "teacher1"
    And Add endpoint "/groups/members/{{requestId}}/reject"
    When Send "POST" method
    Then Check response code is "200"
    And Check in database that query "SELECT status FROM group_members WHERE id = {{requestId}}" returns "REJECTED"

  @api @negative
  Scenario: Tələbənin tələbə qrupu yarada bilməməsi
    Given Define new request
    And Add base url "https://test.parabola.az/parabola"
    And Add bearer token of "student"
    And Add endpoint "/groups"
    And Add header key "Content-Type" and value "application/json"
    And Add request body:
      """
      { "name": "API-auto-{{unique}}" }
      """
    When Send "POST" method
    Then Check response code is "403"

  @api @negative
  Scenario: 8 simvoldan az kodla sorğunun göndərilməməsi
    Given Define new request
    And Add base url "https://test.parabola.az/parabola"
    And Add bearer token of "student"
    And Add endpoint "/groups/join"
    And Add header key "Content-Type" and value "application/json"
    And Add request body:
      """
      { "groupCode": "ABC12" }
      """
    When Send "POST" method
    Then Check response code is "400"

  @api @negative
  Scenario: Müəllimin qrupa üzvlük sorğusu göndərə bilməməsi
    Given Define new request
    And Add base url "https://test.parabola.az/parabola"
    And Add bearer token of "teacher1"
    And Add endpoint "/groups"
    And Add header key "Content-Type" and value "application/json"
    And Add request body:
      """
      { "name": "API-auto-{{unique}}" }
      """
    When Send "POST" method
    Then Check response code is "201"
    And Get "groupCode" jsonpath value from response and store as keystore "groupCode"
    Given Define new request
    And Add base url "https://test.parabola.az/parabola"
    And Add bearer token of "teacher2"
    And Add endpoint "/groups/join"
    And Add header key "Content-Type" and value "application/json"
    And Add request body:
      """
      { "groupCode": "{{groupCode}}" }
      """
    When Send "POST" method
    Then Check response code is "403"

  @api @positive
  Scenario: Müəllimin tələbənin sorğusunu rədd etməsi
    Given Define new request
    And Add base url "https://test.parabola.az/parabola"
    And Add bearer token of "teacher1"
    And Add endpoint "/groups"
    And Add header key "Content-Type" and value "application/json"
    And Add request body:
      """
      { "name": "API-auto-{{unique}}" }
      """
    When Send "POST" method
    Then Check response code is "201"
    And Get "groupCode" jsonpath value from response and store as keystore "groupCode"
    Given Define new request
    And Add base url "https://test.parabola.az/parabola"
    And Add bearer token of "student"
    And Add endpoint "/groups/join"
    And Add header key "Content-Type" and value "application/json"
    And Add request body:
      """
      { "groupCode": "{{groupCode}}" }
      """
    When Send "POST" method
    Then Check response code is "201"
    And Get "id" jsonpath value from response and store as keystore "requestId"
    Given Define new request
    And Add base url "https://test.parabola.az/parabola"
    And Add bearer token of "teacher1"
    And Add endpoint "/groups/members/{{requestId}}/reject"
    When Send "POST" method
    Then Check response code is "200"
    And Check response field "status" equals "REJECTED"

  @api @positive
  Scenario: Müəllimin gözləyən sorğular siyahısını görməsi
    Given Define new request
    And Add base url "https://test.parabola.az/parabola"
    And Add bearer token of "teacher1"
    And Add endpoint "/groups/pending-members"
    When Send "GET" method
    Then Check response code is "200"

  @api @positive
  Scenario: Müəllimin öz qruplarını görməsi
    Given Define new request
    And Add base url "https://test.parabola.az/parabola"
    And Add bearer token of "teacher1"
    And Add endpoint "/groups/my"
    When Send "GET" method
    Then Check response code is "200"

  @api @positive
  Scenario: Tələbənin göndərdiyi sorğuları görməsi
    Given Define new request
    And Add base url "https://test.parabola.az/parabola"
    And Add bearer token of "student"
    And Add endpoint "/groups/my-requests"
    When Send "GET" method
    Then Check response code is "200"

  @api @positive
  Scenario: Təsdiqlənmiş tələbənin qrupun üzv siyahısında görünməsi
    Given Define new request
    And Add base url "https://test.parabola.az/parabola"
    And Add bearer token of "teacher1"
    And Add endpoint "/groups"
    And Add header key "Content-Type" and value "application/json"
    And Add request body:
      """
      { "name": "API-auto-{{unique}}" }
      """
    When Send "POST" method
    Then Check response code is "201"
    And Get "groupCode" jsonpath value from response and store as keystore "groupCode"
    And Get "id" jsonpath value from response and store as keystore "groupId"
    Given Define new request
    And Add base url "https://test.parabola.az/parabola"
    And Add bearer token of "student"
    And Add endpoint "/groups/join"
    And Add header key "Content-Type" and value "application/json"
    And Add request body:
      """
      { "groupCode": "{{groupCode}}" }
      """
    When Send "POST" method
    Then Check response code is "201"
    And Get "id" jsonpath value from response and store as keystore "requestId"
    Given Define new request
    And Add base url "https://test.parabola.az/parabola"
    And Add bearer token of "teacher1"
    And Add endpoint "/groups/members/{{requestId}}/approve"
    When Send "POST" method
    Then Check response code is "200"
    Given Define new request
    And Add base url "https://test.parabola.az/parabola"
    And Add bearer token of "teacher1"
    And Add endpoint "/groups/{{groupId}}/members"
    When Send "GET" method
    Then Check response code is "200"
    And Check response field "[0].status" equals "APPROVED"

  @api @positive
  Scenario: Tələbənin e-poçtla qrupa birbaşa əlavə olunması
    Given Define new request
    And Add base url "https://test.parabola.az/parabola"
    And Add bearer token of "teacher1"
    And Add endpoint "/groups"
    And Add header key "Content-Type" and value "application/json"
    And Add request body:
      """
      { "name": "API-auto-{{unique}}" }
      """
    When Send "POST" method
    Then Check response code is "201"
    And Get "id" jsonpath value from response and store as keystore "groupId"
    Given Define new request
    And Add base url "https://test.parabola.az/parabola"
    And Add bearer token of "teacher1"
    And Add endpoint "/groups/{{groupId}}/members/bulk-by-email"
    And Add header key "Content-Type" and value "application/json"
    And Add request body:
      """
      { "emails": ["{{cfg.student.email}}"] }
      """
    When Send "POST" method
    Then Check response code is "200"
    And Check response field "added" equals "1"

  @api @negative
  Scenario: Səhv formatlı e-poçtun qrupa əlavə olunmaması
    Given Define new request
    And Add base url "https://test.parabola.az/parabola"
    And Add bearer token of "teacher1"
    And Add endpoint "/groups"
    And Add header key "Content-Type" and value "application/json"
    And Add request body:
      """
      { "name": "API-auto-{{unique}}" }
      """
    When Send "POST" method
    Then Check response code is "201"
    And Get "id" jsonpath value from response and store as keystore "groupId"
    Given Define new request
    And Add base url "https://test.parabola.az/parabola"
    And Add bearer token of "teacher1"
    And Add endpoint "/groups/{{groupId}}/members/bulk-by-email"
    And Add header key "Content-Type" and value "application/json"
    And Add request body:
      """
      { "emails": ["salam"] }
      """
    When Send "POST" method
    Then Check response code is "200"
    And Check response field "failed" equals "1"