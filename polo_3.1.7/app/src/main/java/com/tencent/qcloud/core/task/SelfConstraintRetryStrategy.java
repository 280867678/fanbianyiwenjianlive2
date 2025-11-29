package com.tencent.qcloud.core.task;

import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes2.dex */
public abstract class SelfConstraintRetryStrategy extends RetryStrategy {
    public AtomicLong nextDelay = new AtomicLong(0);

    public SelfConstraintRetryStrategy(int i2, int i3, int i4) {
        super(i2, i3, i4);
    }

    @Override // com.tencent.qcloud.core.task.RetryStrategy
    public long getNextDelay(int i2) {
        return this.nextDelay.get();
    }

    @Override // com.tencent.qcloud.core.task.RetryStrategy
    public void onTaskEnd(boolean z, Exception exc) {
        if (z) {
            this.nextDelay.set(0L);
        } else if (shouldIncreaseDelay(exc)) {
            AtomicLong atomicLong = this.nextDelay;
            atomicLong.set(Math.max(Math.min(this.maxBackoff, atomicLong.get() * 2), this.initBackoff));
        }
    }

    public abstract boolean shouldIncreaseDelay(Exception exc);
}
