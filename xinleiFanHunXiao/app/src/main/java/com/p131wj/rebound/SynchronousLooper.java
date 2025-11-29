package com.p131wj.rebound;

/* renamed from: com.wj.rebound.SynchronousLooper */
/* loaded from: classes13.dex */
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

    @Override // com.p131wj.rebound.SpringLooper
    public void start() {
        this.mRunning = true;
        while (!this.mSpringSystem.getIsIdle() && this.mRunning) {
            this.mSpringSystem.loop(this.mTimeStep);
        }
    }

    @Override // com.p131wj.rebound.SpringLooper
    public void stop() {
        this.mRunning = false;
    }
}
