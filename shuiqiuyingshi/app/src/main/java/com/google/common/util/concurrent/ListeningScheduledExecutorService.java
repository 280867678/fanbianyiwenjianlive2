package com.google.common.util.concurrent;

import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes6.dex */
public interface ListeningScheduledExecutorService extends ScheduledExecutorService, ListeningExecutorService {
    @Override // java.util.concurrent.ScheduledExecutorService
    /* renamed from: schedule */
    ListenableScheduledFuture<?> mo1316schedule(Runnable runnable, long j, TimeUnit timeUnit);

    @Override // java.util.concurrent.ScheduledExecutorService
    /* renamed from: schedule */
    <V> ListenableScheduledFuture<V> mo1317schedule(Callable<V> callable, long j, TimeUnit timeUnit);

    @Override // java.util.concurrent.ScheduledExecutorService
    /* renamed from: scheduleAtFixedRate */
    ListenableScheduledFuture<?> mo1318scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit);

    @Override // java.util.concurrent.ScheduledExecutorService
    /* renamed from: scheduleWithFixedDelay */
    ListenableScheduledFuture<?> mo1319scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit);
}
