Feature: Project Controller

	Background:
		Given Set Base URL

	Scenario Outline: Create New Project
		
		When I send POST request to "/addProject"
		|createdBy|<createdBy>|
		|projectName|<projectName>|
		|status|<status>|
		|teamSize|<teamSize>|
		Then Response status should be 201
		And Response time should be less than 5000 ms
		And Status of the project is "Created"
		
		When I send GET request with projectId to "/project/{projectId}"
		Then Response status should be 200
		And Response time should be less than 5000 ms

		When I send PUT request with projectId createdBy:"<createdBy>" projectName:"<projectName>" status:"Completed" teamSize:<teamSize> to "/project/{projectId}"
		Then Response status should be 200
		And Response time should be less than 5000 ms

		When I send DELETE request with projectId to "/project/{projectId}"
		Then Response status should be 204
		And Response time should be less than 5000 ms
		
	Examples:
		|createdBy|projectName|status|teamSize|
		|Abish|CAP_PROJ_0011|Created|0|
		|Abish|CAP_PROJ_0012|Created|0|
		|Abish|CAP_PROJ_0013|Created|0|
		|Abish|CAP_PROJ_0014|Created|0|
		|Abish|CAP_PROJ_0015|Created|0|