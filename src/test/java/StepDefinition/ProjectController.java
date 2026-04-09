package StepDefinition;

import java.util.Map;

import org.hamcrest.Matchers;
import org.testng.Assert;

import POJO.Project;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class ProjectController {

	Response response;
	String projectId;
	
	@Given("Set Base URL")
	public void setBaseURI() {
		RestAssured.baseURI = "http://49.249.28.218:8091";
	}
	
	@When("I send POST request to {string}")
	public void addproject(String endpoint, DataTable table) {
		Map<String, String> data = table.asMap();
		Project project = new Project();
		project.setCreatedBy(data.get("createdBy"));
		project.setProjectName(data.get("projectName"));
		project.setStatus(data.get("status"));
		project.setTeamSize(Integer.parseInt(data.get("teamSize")));
		
		response = 
				RestAssured
					.given()
						.contentType(ContentType.JSON)
						.body(project)
					.when()
						.post(endpoint);
		
		projectId = response.jsonPath().getString("projectId");
		System.out.println(projectId);
		
	}
	
	@When("I send GET request with projectId to {string}")
	public void getProjectById(String endpoint) {
		
		response = 
				RestAssured
					.given()
						.pathParam("projectId", projectId)
					.when()
						.get(endpoint);
		
	}
	
	@When("I send PUT request with projectId createdBy:{string} projectName:{string} status:{string} teamSize:{int} to {string}")
	public void updateproject(String createdBy, String projectName, String status, int teamSize, String endpoint) {
		
		Project project = new Project();
		project.setCreatedBy(createdBy);
		project.setProjectName(projectName);
		project.setStatus(status);
		project.setTeamSize(teamSize);
		
		response = 
				RestAssured
					.given()
						.contentType(ContentType.JSON)
						.body(project)
						.pathParam("projectId", projectId)
					.when()
						.put(endpoint);
		
	}
	
	@When("I send DELETE request with projectId to {string}")
	public void deleteProject(String endpoint) {
		
		response = 
				RestAssured
					.given()
						.pathParam("projectId", projectId)
					.when()
						.delete(endpoint);
		
	}
	
	@Then("Response status should be {int}")
	public void validateStatusCode(int statusCode) {
		response
			.then()
				.statusCode(statusCode);
	}
	
	@Then("Response time should be less than {int} ms")
	public void validateResponseTime(long time) {
		response
			.then()
				.time(Matchers.lessThan(time));
	}
	
	@Then("Status of the project is {string}")
	public void validateStatusOfProject(String status) {
		Assert.assertEquals(response.jsonPath().getString("status"), status);
	}
	
}
