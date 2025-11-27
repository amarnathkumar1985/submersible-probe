package com.submersible.probe.model;

public class CommandRequest {
	
	private int startPositionX;
	
	private int startPositionY;
	
	private String commands;
	
	private String startDirection;

	public CommandRequest() {
	
	}

	public CommandRequest(int startPositionX, int startPositionY, String commands, String startDirection) {
		super();
		this.startPositionX = startPositionX;
		this.startPositionY = startPositionY;
		this.commands = commands;
		this.startDirection = startDirection;
	}

	public int getStartPositionX() {
		return startPositionX;
	}

	public void setStartPositionX(int startPositionX) {
		this.startPositionX = startPositionX;
	}

	public int getStartPositionY() {
		return startPositionY;
	}

	public void setStartPositionY(int startPositionY) {
		this.startPositionY = startPositionY;
	}

	public String getCommands() {
		return commands;
	}

	public void setCommands(String commands) {
		this.commands = commands;
	}

	public String getStartDirection() {
		return startDirection;
	}

	public void setStartDirection(String startDirection) {
		this.startDirection = startDirection;
	}
	
	

}
