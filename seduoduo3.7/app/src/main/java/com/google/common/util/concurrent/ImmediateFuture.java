package com.google.common.util.concurrent;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.AbstractFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes2.dex */
public abstract class ImmediateFuture<V> implements ListenableFuture<V> {

    /* renamed from: a */
    public static final Logger f26578a = Logger.getLogger(ImmediateFuture.class.getName());

    /* loaded from: classes2.dex */
    static final class ImmediateCancelledFuture<V> extends AbstractFuture.TrustedFuture<V> {
        public ImmediateCancelledFuture() {
            cancel(false);
        }
    }

    @GwtIncompatible
    /* loaded from: classes2.dex */
    static class ImmediateFailedCheckedFuture<V, X extends Exception> extends ImmediateFuture<V> implements CheckedFuture<V, X> {

        /* renamed from: b */
        public final X f26579b;

        @Override // com.google.common.util.concurrent.ImmediateFuture, java.util.concurrent.Future
        public V get() throws ExecutionException {
            throw new ExecutionException(this.f26579b);
        }

        public String toString() {
            return super.toString() + "[status=FAILURE, cause=[" + this.f26579b + "]]";
        }
    }

    /* loaded from: classes2.dex */
    static final class ImmediateFailedFuture<V> extends AbstractFuture.TrustedFuture<V> {
        public ImmediateFailedFuture(Throwable th) {
            mo16734a(th);
        }
    }

    @GwtIncompatible
    /* loaded from: classes2.dex */
    static class ImmediateSuccessfulCheckedFuture<V, X extends Exception> extends ImmediateFuture<V> implements CheckedFuture<V, X> {

        /* renamed from: b */
        public final V f26580b;

        @Override // com.google.common.util.concurrent.ImmediateFuture, java.util.concurrent.Future
        public V get() {
            return this.f26580b;
        }

        public String toString() {
            return super.toString() + "[status=SUCCESS, result=[" + this.f26580b + "]]";
        }
    }

    /* loaded from: classes2.dex */
    static class ImmediateSuccessfulFuture<V> extends ImmediateFuture<V> {

        /* renamed from: b */
        public static final ImmediateSuccessfulFuture<Object> f26581b = new ImmediateSuccessfulFuture<>(null);

        /* renamed from: c */
        public final V f26582c;

        public ImmediateSuccessfulFuture(V v) {
            this.f26582c = v;
        }

        @Override // com.google.common.util.concurrent.ImmediateFuture, java.util.concurrent.Future
        public V get() {
            return this.f26582c;
        }

        public String toString() {
            return super.toString() + "[status=SUCCESS, result=[" + this.f26582c + "]]";
        }
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    /* renamed from: a */
    public void mo16792a(Runnable runnable, Executor executor) {
        Preconditions.m19034a(runnable, "Runnable was null.");
        Preconditions.m19034a(executor, "Executor was null.");
        try {
            executor.execute(runnable);
        } catch (RuntimeException e) {
            Logger logger = f26578a;
            Level level = Level.SEVERE;
            logger.log(level, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e);
        }
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public abstract V get() throws ExecutionException;

    @Override // java.util.concurrent.Future
    public V get(long j, TimeUnit timeUnit) throws ExecutionException {
        Preconditions.m19035a(timeUnit);
        return get();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return true;
    }
}
