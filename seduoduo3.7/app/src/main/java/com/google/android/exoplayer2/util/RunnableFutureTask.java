package com.google.android.exoplayer2.util;

import androidx.annotation.Nullable;
import java.lang.Exception;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: classes.dex */
public abstract class RunnableFutureTask<R, E extends Exception> implements RunnableFuture<R> {

    /* renamed from: a */
    public final ConditionVariable f19535a = new ConditionVariable();

    /* renamed from: b */
    public final ConditionVariable f19536b = new ConditionVariable();

    /* renamed from: c */
    public final Object f19537c = new Object();
    @Nullable

    /* renamed from: d */
    public Exception f19538d;
    @Nullable

    /* renamed from: e */
    public R f19539e;
    @Nullable

    /* renamed from: f */
    public Thread f19540f;

    /* renamed from: g */
    public boolean f19541g;

    /* renamed from: a */
    public final void m25458a() {
        this.f19536b.m25688b();
    }

    /* renamed from: b */
    public final void m25457b() {
        this.f19535a.m25688b();
    }

    /* renamed from: c */
    public void mo25456c() {
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        synchronized (this.f19537c) {
            if (!this.f19541g && !this.f19536b.m25686d()) {
                this.f19541g = true;
                mo25456c();
                Thread thread = this.f19540f;
                if (thread == null) {
                    this.f19535a.m25685e();
                    this.f19536b.m25685e();
                } else if (z) {
                    thread.interrupt();
                }
                return true;
            }
            return false;
        }
    }

    @UnknownNull
    /* renamed from: d */
    public abstract R mo25455d() throws Exception;

    @UnknownNull
    /* renamed from: e */
    public final R m25454e() throws ExecutionException {
        if (!this.f19541g) {
            Exception exc = this.f19538d;
            if (exc == null) {
                return this.f19539e;
            }
            throw new ExecutionException(exc);
        }
        throw new CancellationException();
    }

    @Override // java.util.concurrent.Future
    @UnknownNull
    public final R get() throws ExecutionException, InterruptedException {
        this.f19536b.m25690a();
        return m25454e();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f19541g;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f19536b.m25686d();
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        synchronized (this.f19537c) {
            if (!this.f19541g) {
                this.f19540f = Thread.currentThread();
                this.f19535a.m25685e();
                try {
                    try {
                        this.f19539e = mo25455d();
                        synchronized (this.f19537c) {
                            this.f19536b.m25685e();
                            this.f19540f = null;
                            Thread.interrupted();
                        }
                    } catch (Exception e) {
                        this.f19538d = e;
                        synchronized (this.f19537c) {
                            this.f19536b.m25685e();
                            this.f19540f = null;
                            Thread.interrupted();
                        }
                    }
                } catch (Throwable th) {
                    synchronized (this.f19537c) {
                        this.f19536b.m25685e();
                        this.f19540f = null;
                        Thread.interrupted();
                        throw th;
                    }
                }
            }
        }
    }

    @Override // java.util.concurrent.Future
    @UnknownNull
    public final R get(long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        if (this.f19536b.m25689a(TimeUnit.MILLISECONDS.convert(j, timeUnit))) {
            return m25454e();
        }
        throw new TimeoutException();
    }
}
