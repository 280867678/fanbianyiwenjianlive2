package com.wj.rebound;

public class SynchronousLooper extends SpringLooper {
    public static final double SIXTY_FPS = 16.6667d;
    private boolean mRunning;
    private double mTimeStep = 16.6667d;

    public double getTimeStep() {
        return this.mTimeStep;
    }

    public void setTimeStep(double d) {
        this.mTimeStep = d;
    }

    public void start() {
        this.mRunning = true;
        while (!this.mSpringSystem.getIsIdle()) {
            if (this.mRunning) {
                this.mSpringSystem.loop(this.mTimeStep);
            } else {
                return;
            }
        }
    }

    public void stop() {
        this.mRunning = false;
    }
}
