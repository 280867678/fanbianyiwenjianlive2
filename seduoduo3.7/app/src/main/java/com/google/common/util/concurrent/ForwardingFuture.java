package com.google.common.util.concurrent;

import com.google.common.annotations.GwtCompatible;
import com.google.common.collect.ForwardingObject;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

@GwtCompatible
/* loaded from: classes2.dex */
public abstract class ForwardingFuture<V> extends ForwardingObject implements Future<V> {

    /* loaded from: classes2.dex */
    public static abstract class SimpleForwardingFuture<V> extends ForwardingFuture<V> {

        /* renamed from: a */
        public final Future<V> f26551a;

        @Override // com.google.common.util.concurrent.ForwardingFuture, com.google.common.collect.ForwardingObject
        /* renamed from: q */
        public final Future<V> mo16793q() {
            return this.f26551a;
        }
    }

    public boolean cancel(boolean z) {
        return mo16793q().cancel(z);
    }

    @Override // java.util.concurrent.Future
    public V get() throws InterruptedException, ExecutionException {
        return mo16793q().get();
    }

    public boolean isCancelled() {
        return mo16793q().isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return mo16793q().isDone();
    }

    @Override // com.google.common.collect.ForwardingObject
    /* renamed from: q */
    public abstract Future<? extends V> mo16793q();

    @Override // java.util.concurrent.Future
    public V get(long j, TimeUnit timeUnit) throws InterruptedException, ExecutionException, TimeoutException {
        return mo16793q().get(j, timeUnit);
    }
}
