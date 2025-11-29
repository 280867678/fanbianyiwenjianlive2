package com.slzhibo.library.slwebsocket.retry;

/* loaded from: classes6.dex */
public class DefaultRetryStrategy implements RetryStrategy {
    @Override // com.slzhibo.library.slwebsocket.retry.RetryStrategy
    public long onRetry(long j) {
        if (j < 2) {
            return 0L;
        }
        return j <= 5 ? 2000L : 30000L;
    }
}
