****Maven commands to run tests:****

1. To Build all modules:
   
  **mvn clean install -DskipTests**
   
2. Goto to module core-product-tests and run below maven command
   
  **mvn clean install -Pcore_product_warriors_tests -Dbrowser=chrome -Dtarget=local -DthreadCount=2**
		
    -Pcore_product_warriors_tests: maven profile name where TestNg.xml value
    -Dbrowser: To run tests against which browser (Values to be passed: chrome / firefox)
    -Dtarget: To run tests in local or remote (Values to be passed: local / remote)
    -DthreadCount: threadCount value to run tests in parallel
    
3. Report generation (Allure report)
   
   **mvn allure:report**
   
   To view the report Goto Intellij and click on html file: /veeva_assignment/core-product-tests/target/site/allure-maven-plugin/index.html
   (or) http://localhost:63342/veeva_assignment/core-product-tests/target/site/allure-maven-plugin/index.html

TestNg.xml Run: /veeva_assignment/core-product-tests/core_product_warriors_test.xml

Run above TestNG xml to run tests: Run configuration/VM arguments to be passed:

**_-Dbrowser=chrome -Dtarget=local -DthreadCount=2_**


****Project Structure:****
4 modules:
  1. **automation-framework**: Classes with core logic related to WebDriver object setup, BasePage, Listeners, some Util classes
     Important classes: all under folder src/main/java
       BaseTest, DriverFactory, BrowserFactory, BasePage, TestListener, FileUtil, ScreenshotUtil etc
       All these classes can be reused by other modules in the project
  2. **core-product-tests**: Contains Test and Page (PageObject Pattern) classed related to Core Product Web Page functional test cases
     All Test and Page Classes under folers src/test/java
     All the tests and pages will inherit/use core functionalities from automation-framework module
  3. **derived-product1-test**: It is also Derived Product1 Web page functional test case module
     All Test and Page Classes under folers src/test/java
     All the tests and pages will inherit/use core functionalities from automation-framework module
  4. **derived-product2-test**: It is also Derived Product2 Web page functional test case module
     All Test and Page Classes under folers src/test/java
     All the tests and pages will inherit/use core functionalities from automation-framework module

****Tech stack:****
Core Java, Maven, TestNG, Selenium, Apache Log4j, Allure Report

     
