package com.slzhibo.library.slwebsocket.retry;

public interface RetryStrategy {
    long onRetry(long j);
}
