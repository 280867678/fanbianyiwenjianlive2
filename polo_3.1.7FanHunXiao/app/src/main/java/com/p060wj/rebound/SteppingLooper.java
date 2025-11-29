package com.p060wj.rebound;

/* renamed from: com.wj.rebound.SteppingLooper */
/* loaded from: classes2.dex */
public class SteppingLooper extends SpringLooper {
    public long mLastTime;
    public boolean mStarted;

    @Override // com.p060wj.rebound.SpringLooper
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

    @Override // com.p060wj.rebound.SpringLooper
    public void stop() {
        this.mStarted = false;
    }
}
