package com.submersible.probe.model;

import java.util.ArrayList;
import java.util.List;

public class Probe {
	
	private int x;
	
	private int y;
	
	private Direction direction;
	
	private final List<String> visitedCordinates= new ArrayList<String>();

	public Probe(int startPositionX, int startPositionY, Direction startDirection) {
		this.x = startPositionX;
		this.y = startPositionY;
		this.direction = startDirection;
		visitedCordinates.add(String.format("(%d, %d)", x, y));
	}

	public int getX() {
		return x;
	}

	public void setX(int x) {
		this.x = x;
	}

	public int getY() {
		return y;
	}

	public void setY(int y) {
		this.y = y;
	}

	public Direction getDirection() {
		return direction;
	}

	public void setDirection(Direction direction) {
		this.direction = direction;
	}

	public List<String> getVisitedCordinates() {
		return visitedCordinates;
	}
	
	public void addVisitedCoordinate(String coordinate) 
	{ 
		this.visitedCordinates.add(coordinate); 
		
	}

	@Override
	public String toString() {
		 return String.format("Probe at (%d, %d) facing %s. Visited: %s", x, y, direction, visitedCordinates);
	}
	
	

}
