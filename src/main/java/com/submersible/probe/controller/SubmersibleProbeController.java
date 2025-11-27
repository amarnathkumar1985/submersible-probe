package com.submersible.probe.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.submersible.probe.model.CommandRequest;
import com.submersible.probe.model.Probe;
import com.submersible.probe.service.SubmersibleProbeService;

@RestController
@RequestMapping("api/v1/probe")
public class SubmersibleProbeController {
	
	private final SubmersibleProbeService submersibleProbeService;

	
	@Autowired
	public SubmersibleProbeController(SubmersibleProbeService submersibleProbeService) {
		this.submersibleProbeService = submersibleProbeService;
	}

	@PostMapping("/execute/commands")
	public ResponseEntity<String> executeCommands(@RequestBody CommandRequest request){
		
	try {
		Probe responseProbeState = submersibleProbeService.executeCommands(request);
		return ResponseEntity.ok(responseProbeState.toString());
	}
	catch(IllegalArgumentException e) {
		return ResponseEntity.badRequest().body("invalid direction provided");
	}
	catch(Exception e) {
		return ResponseEntity.internalServerError().body("An error occured: " + e.getMessage());
	}
		
	}
}
