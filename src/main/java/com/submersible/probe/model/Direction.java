package com.submersible.probe.model;

public enum Direction {

	NORTH, EAST, SOUTH, WEST; 

	public Direction turnRight() {
		return values()[(ordinal() + 1) % values().length];
	}

	public Direction turnLeft() {
		return values()[(ordinal() - 1 + values().length) % values().length];
	}

}
