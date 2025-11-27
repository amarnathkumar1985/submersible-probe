package com.submersible.probe.service;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.submersible.probe.model.CommandRequest;
import com.submersible.probe.model.Direction;
import com.submersible.probe.model.Probe;

public class SubmersibleProbeServiceTest {
	
	private SubmersibleProbeService service;
	
	@BeforeEach
	void setup()
	{
		service = new SubmersibleProbeService();
	}

	@Test
	void testMoveForwandCommand() {
	  CommandRequest req = new CommandRequest();
	  req.setStartPositionX(0);
	  req.setStartPositionY(0);
	  req.setStartDirection("NORTH");
	  req.setCommands("MMM");
	  
	  Probe probe = service.executeCommands(req);
	  
	  assertEquals(0, probe.getX());
	  assertEquals(3, probe.getY());
	  assertEquals(Direction.NORTH, probe.getDirection());
	  	
	}
	
	@Test
	void testLeftAndMoveForwandCommand() {
	  CommandRequest req = new CommandRequest();
	  req.setStartPositionX(2);
	  req.setStartPositionY(2);
	  req.setStartDirection("NORTH");
	  req.setCommands("LM");
	  
	  Probe probe = service.executeCommands(req);
	  
	  assertEquals(1, probe.getX());
	  assertEquals(2, probe.getY());
	  assertEquals(Direction.WEST, probe.getDirection());
	  	
	}
	
	@Test
	void testRightAndMoveForwandCommand() {
	  CommandRequest req = new CommandRequest();
	  req.setStartPositionX(1);
	  req.setStartPositionY(1);
	  req.setStartDirection("NORTH");
	  req.setCommands("RMM");
	  
	  Probe probe = service.executeCommands(req);
	  
	  assertEquals(3, probe.getX());
	  assertEquals(1, probe.getY());
	  assertEquals(Direction.EAST, probe.getDirection());
	  	
	}
	
	@Test
	void testObstacleMovemment() {
	  CommandRequest req = new CommandRequest();
	  req.setStartPositionX(2);
	  req.setStartPositionY(1);
	  req.setStartDirection("NORTH");
	  req.setCommands("M");
	  
	  Probe probe = service.executeCommands(req);
	  
	  assertEquals(2, probe.getX());
	  assertEquals(1, probe.getY());
	 	  	
	}
	@Test
	void testBoundary() {
	  CommandRequest req = new CommandRequest();
	  req.setStartPositionX(0);
	  req.setStartPositionY(8);
	  req.setStartDirection("NORTH");
	  req.setCommands("MM");
	  
	  Probe probe = service.executeCommands(req);
	  
	  assertEquals(0, probe.getX());
	  assertEquals(9, probe.getY());
	 	  	
	}
	@Test
	void testWithCommands() {
	  CommandRequest req = new CommandRequest();
	  req.setStartPositionX(0);
	  req.setStartPositionY(0);
	  req.setStartDirection("WEST");
	  req.setCommands("MMRLB");
	  
	  Probe probe = service.executeCommands(req);
	  
	  assertEquals(1, probe.getX());
	  assertEquals(0, probe.getY());
	  assertEquals(Direction.WEST, probe.getDirection());	  	
	}
}
