package com.p060wj.rebound;

/* renamed from: com.wj.rebound.SynchronousLooper */
/* loaded from: classes2.dex */
public class SynchronousLooper extends SpringLooper {
    public static final double SIXTY_FPS = 16.6667d;
    public boolean mRunning;
    public double mTimeStep = 16.6667d;

    public double getTimeStep() {
        return this.mTimeStep;
    }

    public void setTimeStep(double d) {
        this.mTimeStep = d;
    }

    @Override // com.p060wj.rebound.SpringLooper
    public void start() {
        this.mRunning = true;
        while (!this.mSpringSystem.getIsIdle() && this.mRunning) {
            this.mSpringSystem.loop(this.mTimeStep);
        }
    }

    @Override // com.p060wj.rebound.SpringLooper
    public void stop() {
        this.mRunning = false;
    }
}
