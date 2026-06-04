package com.hollowgymi.app;

public class Exercise {
    private final String name;
    private final String description;
    private boolean started;
    private boolean done;

    public Exercise(String name, String description) {
        this.name = name;
        this.description = description;
        this.started = false;
        this.done = false;
    }

    public String getName() { return name; }
    public String getDescription() { return description; }
    public boolean isStarted() { return started; }
    public boolean isDone() { return done; }
    public void start() { this.started = true; }
    public void markDone() { this.done = true; }
}
