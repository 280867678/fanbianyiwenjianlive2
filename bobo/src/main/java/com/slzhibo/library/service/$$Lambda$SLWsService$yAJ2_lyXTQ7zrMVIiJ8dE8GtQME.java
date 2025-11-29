package com.slzhibo.library.service;

import com.slzhibo.library.slwebsocket.retry.RetryStrategy;

/* renamed from: com.slzhibo.library.service.-$$Lambda$SLWsService$yAJ2_lyXTQ7zrMVIiJ8dE8GtQME  reason: invalid class name */
/* compiled from: lambda */
public final /* synthetic */ class $$Lambda$SLWsService$yAJ2_lyXTQ7zrMVIiJ8dE8GtQME implements RetryStrategy {
    public static final /* synthetic */ $$Lambda$SLWsService$yAJ2_lyXTQ7zrMVIiJ8dE8GtQME INSTANCE = new $$Lambda$SLWsService$yAJ2_lyXTQ7zrMVIiJ8dE8GtQME();

    private /* synthetic */ $$Lambda$SLWsService$yAJ2_lyXTQ7zrMVIiJ8dE8GtQME() {
    }

    @Override // com.slzhibo.library.slwebsocket.retry.RetryStrategy
    public final long onRetry(long j) {
        return SLWsService.lambda$init$0(j);
    }
}
