package com.google.common.util.concurrent;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.util.concurrent.FluentFuture;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

@GwtIncompatible
/* loaded from: classes2.dex */
public final class TimeoutFuture<V> extends FluentFuture.TrustedFuture<V> {

    /* renamed from: h */
    public ListenableFuture<V> f26692h;

    /* renamed from: i */
    public ScheduledFuture<?> f26693i;

    /* loaded from: classes2.dex */
    private static final class Fire<V> implements Runnable {

        /* renamed from: a */
        public TimeoutFuture<V> f26694a;

        @Override // java.lang.Runnable
        public void run() {
            ListenableFuture<? extends V> listenableFuture;
            TimeoutFuture<V> timeoutFuture = this.f26694a;
            if (timeoutFuture != null && (listenableFuture = timeoutFuture.f26692h) != null) {
                this.f26694a = null;
                if (listenableFuture.isDone()) {
                    timeoutFuture.mo16732c((ListenableFuture) listenableFuture);
                    return;
                }
                try {
                    ScheduledFuture scheduledFuture = timeoutFuture.f26693i;
                    String str = "Timed out";
                    if (scheduledFuture != null) {
                        long abs = Math.abs(scheduledFuture.getDelay(TimeUnit.MILLISECONDS));
                        if (abs > 10) {
                            str = str + " (timeout delayed by " + abs + " ms after scheduled time)";
                        }
                    }
                    timeoutFuture.f26693i = null;
                    timeoutFuture.mo16734a((Throwable) new TimeoutFutureException(str + ": " + listenableFuture));
                } finally {
                    listenableFuture.cancel(true);
                }
            }
        }
    }

    /* loaded from: classes2.dex */
    private static final class TimeoutFutureException extends TimeoutException {
        @Override // java.lang.Throwable
        public synchronized Throwable fillInStackTrace() {
            setStackTrace(new StackTraceElement[0]);
            return this;
        }

        public TimeoutFutureException(String str) {
            super(str);
        }
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    /* renamed from: d */
    public void mo16711d() {
        m16925b((Future<?>) this.f26692h);
        ScheduledFuture<?> scheduledFuture = this.f26693i;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.f26692h = null;
        this.f26693i = null;
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    /* renamed from: f */
    public String mo16710f() {
        ListenableFuture<V> listenableFuture = this.f26692h;
        ScheduledFuture<?> scheduledFuture = this.f26693i;
        if (listenableFuture == null) {
            return null;
        }
        String str = "inputFuture=[" + listenableFuture + "]";
        if (scheduledFuture == null) {
            return str;
        }
        long delay = scheduledFuture.getDelay(TimeUnit.MILLISECONDS);
        if (delay <= 0) {
            return str;
        }
        return str + ", remaining delay=[" + delay + " ms]";
    }
}
