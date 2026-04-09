Feature: Employee Controller
	Background:
		Given Set Base URI for Employee
	Scenario Outline:
		When I send the POST request with "<jsonBody>" to "/employees"
		Then Validate the response status is 201
		And Validate the response time less than 5000
		When I send the GET request to "/employees/{empId}"
		Then Validate the response status is 200
		And Validate the response time less than 5000
		When I send the PUT request with "<jsonBody>" and "Sr Tester" to "/employees/{empId}"
		Then Validate the response status is 200
		And Validate the response time less than 5000
		When I send DELETE request to "/employee/{empId}"
		Then Validate the response status is 204
		And Validate the response time less than 5000
	Examples:
		|jsonBody|
		|Tester 11/06/2001 nithin123@gmail.com NithinR 3 9100000006 NH_PROJ_1061 nithin1234|
		|Tester 23/07/2002 pooja123@gmail.com PoojaS 4 9100000007 NH_PROJ_1071 pooja1234|
		|Tester 14/08/2003 rahul123@gmail.com RahulK 5 9100000008 NH_PROJ_1081 rahul1234|