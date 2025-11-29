package com.slzhibo.library.slwebsocket.retry;

public class DefaultRetryStrategy implements RetryStrategy {
    public long onRetry(long j) {
        return j < 2 ? 0 : j <= 5 ? 2000 : 30000;
    }
}
