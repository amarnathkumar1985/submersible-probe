package com.submersible.probe.service;

import java.util.Set;

import org.springframework.stereotype.Service;

import com.submersible.probe.model.CommandRequest;
import com.submersible.probe.model.Direction;
import com.submersible.probe.model.Grid;
import com.submersible.probe.model.Probe;

@Service
public class SubmersibleProbeService {
	
	private final Grid grid = new Grid (10,10, Set.of("2,2","3,5"));
	
	public Probe executeCommands(CommandRequest request) {
		
	Probe probe = new Probe(request.getStartPositionX(),request.getStartPositionY(),
			Direction.valueOf(request.getStartDirection().toUpperCase()));
	for(char command: request.getCommands().toUpperCase().toCharArray()) {
		switch (command) {
		case 'M' -> move(probe,1);
		case 'B' -> move(probe,-1);
		case 'L' -> probe.setDirection(probe.getDirection().turnLeft());
		case 'R' -> probe.setDirection(probe.getDirection().turnRight());
		default ->
			 System.out.println("Unknown command: " + command);
		   //throw new RuntimeException("Unknown command: " + command);
		}
		
	}
	return probe;
	}

	private void move(Probe probe, int distance) {
        int nextX = probe.getX();
        int nextY = probe.getY();

        switch (probe.getDirection()) {
            case NORTH:
                nextY += distance;
                break;
            case SOUTH:
                nextY -= distance;
                break;
            case EAST:
                nextX += distance;
                break;
            case WEST:
                nextX -= distance;
                break;
        }

        if (grid.isWithinGrid(nextX, nextY) && !grid.hasObstacle(nextX, nextY)) {
            probe.setX(nextX);
            probe.setY(nextY);
            probe.addVisitedCoordinate(String.format("(%d, %d)", nextX, nextY));
        } else {
            System.out.printf("Obstacle or boundary hit at (%d, %d). Staying put.\n", nextX, nextY);
        }
    }
}
