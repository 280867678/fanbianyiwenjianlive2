package com.wj.rebound;

public class SteppingLooper extends SpringLooper {
    private long mLastTime;
    private boolean mStarted;

    public void start() {
        this.mStarted = true;
        this.mLastTime = 0;
    }

    public boolean step(long j) {
        BaseSpringSystem baseSpringSystem = this.mSpringSystem;
        if (baseSpringSystem != null) {
            if (this.mStarted) {
                long j2 = this.mLastTime + j;
                baseSpringSystem.loop((double) j2);
                this.mLastTime = j2;
                return this.mSpringSystem.getIsIdle();
            }
        }
        return 0;
    }

    public void stop() {
        this.mStarted = false;
    }
}
