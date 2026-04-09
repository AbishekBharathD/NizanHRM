package StepDefinition;


import org.hamcrest.Matchers;

import POJO.Employee;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class EmployeeController {

	private Response response;
	
	private static final String BaseURL = "http://49.249.28.218:8091";
	private static String employeeId;
	
	@Given("Set Base URI for Employee")
	public void setBaseURLForEmployee() {
		RestAssured.baseURI = BaseURL;
	}
	
	@When("I send the POST request with {string} to {string}")
	public void createEmployee(String jsonBody, String endpoint) {
		String[] json = jsonBody.split(" ");
		Employee emp = new Employee();
		emp.setDesignation(json[0]);
		emp.setDob(json[1]);
		emp.setEmail(json[2]);
		emp.setEmpName(json[3]);
		emp.setExperiencel(Integer.parseInt(json[4]));
		emp.setMobileNo(json[5]);
		emp.setProject(json[6]);
		emp.setUsername(json[7]);
		response = 
				RestAssured
					.given()
						.contentType(ContentType.JSON)
						.body(emp)
					.when()
						.post(endpoint);
		employeeId = response.jsonPath().getString("employeeId");
		System.out.println(employeeId);
	}
	
	@When("I send the GET request to {string}")
	public void getEmployeeById(String endpoint) {
		response = 
				RestAssured
					.given()
						.pathParam("empId", employeeId)
					.when()
						.get(endpoint);
	}
	
	@When("I send the PUT request with {string} and {string} to {string}")
	public void updateEmployee(String jsonBody, String des, String endpoint) {
		String[] json = jsonBody.split(" ");
		Employee emp = new Employee();
		emp.setDesignation(des);
		emp.setDob(json[1]);
		emp.setEmail(json[2]);
		emp.setEmpName(json[3]);
		emp.setExperiencel(Integer.parseInt(json[4]));
		emp.setMobileNo(json[5]);
		emp.setProject(json[6]);
		emp.setUsername(json[7]);
		response = 
				RestAssured
					.given()
						.contentType(ContentType.JSON)
						.body(emp)
						.pathParam("empId", employeeId)
					.when()
						.put(endpoint);
	}
	
	@When("I send DELETE request to {string}")
	public void deleteEmployee(String endpoint) {
		response = 
				RestAssured
					.given()
						.pathParam("empId", employeeId)
					.when()
						.delete(endpoint);
	}
	
	@Then("Validate the response status is {int}")
	public void validateStatusCode(int statusCode) {
		response
			.then()
				.statusCode(statusCode);
	}

	@Then("Validate the response time less than {int}")
	public void validateResponseTime(long time) {
		response
			.then()
				.time(Matchers.lessThan(time));
	}

	
}
