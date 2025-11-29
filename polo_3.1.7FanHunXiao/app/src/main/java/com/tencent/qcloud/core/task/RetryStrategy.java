package com.tencent.qcloud.core.task;

import com.tencent.qcloud.core.http.QCloudHttpRetryHandler;

/* loaded from: classes2.dex */
public class RetryStrategy {
    public static final int BACKOFF_MULTIPLIER = 2;
    public static final int DEFAULT_ATTEMPTS = 3;
    public static final int DEFAULT_INIT_BACKOFF = 1000;
    public static final int DEFAULT_MAX_BACKOFF = 2000;
    public final int baseAttempts;
    public final int initBackoff;
    public final int maxBackoff;
    public QCloudHttpRetryHandler qCloudHttpRetryHandler = QCloudHttpRetryHandler.DEFAULT;
    public static RetryStrategy DEFAULT = new RetryStrategy(1000, 2000, 0);
    public static RetryStrategy FAIL_FAST = new RetryStrategy(0, 0, Integer.MIN_VALUE);

    /* loaded from: classes2.dex */
    public static class WeightAndReliableAddition {
        public final int maxWeight = 2;
        public final int minWeight = 0;
        public final int minReliable = 0;
        public final int maxReliable = 4;
        public final int[][] addTable = {new int[]{0, 1, 2, 2, 2}, new int[]{0, 1, 2, 3, 3}, new int[]{0, 1, 2, 3, 4}};

        private int regular(int i, int i2, int i3) {
            return i > i2 ? i2 : i < i3 ? i3 : i;
        }

        public int getRetryAddition(int i, int i2) {
            int regular = regular(i, 2, 0);
            return this.addTable[regular][regular(i2, 4, 0)] + 1;
        }
    }

    public RetryStrategy(int i, int i2, int i3) {
        this.initBackoff = i;
        this.maxBackoff = i2;
        this.baseAttempts = i3;
    }

    public long getNextDelay(int i) {
        if (i < 1) {
            return 0L;
        }
        return Math.min(this.maxBackoff, this.initBackoff * ((int) Math.pow(2.0d, i - 1)));
    }

    public QCloudHttpRetryHandler getQCloudHttpRetryHandler() {
        return this.qCloudHttpRetryHandler;
    }

    public void onTaskEnd(boolean z, Exception exc) {
    }

    public void setRetryHandler(QCloudHttpRetryHandler qCloudHttpRetryHandler) {
        this.qCloudHttpRetryHandler = qCloudHttpRetryHandler;
    }

    public boolean shouldRetry(int i, long j, int i2) {
        return i < this.baseAttempts + i2;
    }
}
