### SUBMERSIBLE-PROBE



#### Getting Started


1.Run the SubmersibleProbeApplication.java  to start the application.


###### End point URL


http://localhost:8080/api/v1/probe/execute/commands



###### 1.Sample Request valid scenario



{
"startPositionX": 0,
"startPositionY": 0,
"commands": "MMLRMMB",
"startDirection": "NORTH"
}

###### Sample response



Probe at (0, 3) facing NORTH. Visited: [(0, 0), (0, 1), (0, 2), (0, 3), (0, 4), (0, 3)]



###### 2.Sample Request invalid scenario



{
"startPositionX": 0,
"startPositionY": 0,
"commands": "MMLRMMB",
"startDirection": "NOR"
}

###### Sample response



invalid direction provided



###### Swagger UI and API docs



URL: http://localhost:8080/swagger-ui/index.html

API DOC : api-docs.yaml

