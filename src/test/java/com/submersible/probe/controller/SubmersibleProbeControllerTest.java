package com.submersible.probe.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.submersible.probe.model.CommandRequest;
import com.submersible.probe.model.Direction;
import com.submersible.probe.model.Probe;
import com.submersible.probe.service.SubmersibleProbeService;

@AutoConfigureMockMvc
@ExtendWith(MockitoExtension.class)
class SubmersibleProbeControllerTest {

	private MockMvc mockMvc;

	@InjectMocks
	private SubmersibleProbeController controller;

	@Mock
	private SubmersibleProbeService service;

	private ObjectMapper mapper;

	@BeforeEach
	void setUp() {
		mapper = new ObjectMapper();
		mockMvc = MockMvcBuilders.standaloneSetup(controller).build();
	}

	@Test
	void testExecuteCommandsSucess() throws Exception
	{
		Probe probe = new Probe(1, 2, Direction.valueOf("SOUTH"));
		Mockito.when(service.executeCommands(any(CommandRequest.class))).thenReturn(probe);

		CommandRequest request = new CommandRequest(1, 2, "MMLRM", "SOUTH");

		mockMvc.perform(post("/api/v1/probe/execute/commands").content(mapper.writeValueAsString(request))
				.contentType(MediaType.APPLICATION_JSON)).andExpect(status().isOk())
				.andExpect(content().string(probe.toString()));

	}
	
	@Test
	void testExecuteCommandsInvalidDirection() throws Exception
	{
		Mockito.when(service.executeCommands(any(CommandRequest.class))).thenThrow(new IllegalArgumentException("invalid direction"));

		CommandRequest request = new CommandRequest(1, 2, "MMLRM", "DIR");

		mockMvc.perform(post("/api/v1/probe/execute/commands").content(mapper.writeValueAsString(request))
				.contentType(MediaType.APPLICATION_JSON)).andExpect(status().isBadRequest())
				.andExpect(content().string("invalid direction provided"));

	}
	
	@Test
	void testExecuteCommandsServerError() throws Exception
	{
		Mockito.when(service.executeCommands(any(CommandRequest.class))).thenThrow(new RuntimeException("Unexpected failure"));

		CommandRequest request = new CommandRequest(1, 2, "", "DIR");

		mockMvc.perform(post("/api/v1/probe/execute/commands").content(mapper.writeValueAsString(request))
				.contentType(MediaType.APPLICATION_JSON)).andExpect(status().isInternalServerError())
				.andExpect(content().string("An error occured: Unexpected failure"));

	}



}
