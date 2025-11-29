package com.p131wj.rebound;

/* renamed from: com.wj.rebound.SteppingLooper */
/* loaded from: classes13.dex */
public class SteppingLooper extends SpringLooper {
    private long mLastTime;
    private boolean mStarted;

    @Override // com.p131wj.rebound.SpringLooper
    public void start() {
        this.mStarted = true;
        this.mLastTime = 0L;
    }

    public boolean step(long j) {
        BaseSpringSystem baseSpringSystem = this.mSpringSystem;
        if (baseSpringSystem == null || !this.mStarted) {
            return false;
        }
        long j2 = this.mLastTime + j;
        baseSpringSystem.loop(j2);
        this.mLastTime = j2;
        return this.mSpringSystem.getIsIdle();
    }

    @Override // com.p131wj.rebound.SpringLooper
    public void stop() {
        this.mStarted = false;
    }
}
