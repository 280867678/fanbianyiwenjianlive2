package org.apache.http.impl.client.cache;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class ImmediateSchedulingStrategy implements SchedulingStrategy {

    /* renamed from: a */
    public final ExecutorService f43564a;

    public ImmediateSchedulingStrategy(CacheConfig cacheConfig) {
        this(new ThreadPoolExecutor(cacheConfig.m1396c(), cacheConfig.m1395d(), cacheConfig.m1397a(), TimeUnit.SECONDS, new ArrayBlockingQueue(cacheConfig.m1390i())));
    }

    @Override // org.apache.http.impl.client.cache.SchedulingStrategy
    /* renamed from: a */
    public void mo1149a(AsynchronousValidationRequest asynchronousValidationRequest) {
        Args.m475a(asynchronousValidationRequest, "AsynchronousValidationRequest");
        this.f43564a.execute(asynchronousValidationRequest);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f43564a.shutdown();
    }

    public ImmediateSchedulingStrategy(ExecutorService executorService) {
        this.f43564a = executorService;
    }
}
