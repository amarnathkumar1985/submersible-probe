package com.submersible.probe.model;

import java.util.Set;

public class Grid {
	private final int width;
    private final int height;
    private final Set<String> obstacles; 

    public Grid(int width, int height, Set<String> obstacles) {
        this.width = width;
        this.height = height;
        this.obstacles = obstacles;
    }

    public boolean isWithinGrid(int x, int y) {
        return x >= 0 && x < width && y >= 0 && y < height;
    }

    public boolean hasObstacle(int x, int y) {
        return obstacles.contains(String.format("%d,%d", x, y));
    }

}
