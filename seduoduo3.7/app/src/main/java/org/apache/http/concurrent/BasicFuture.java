package org.apache.http.concurrent;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class BasicFuture<T> implements Future<T>, Cancellable {

    /* renamed from: a */
    public final FutureCallback<T> f42782a;

    /* renamed from: b */
    public volatile boolean f42783b;

    /* renamed from: c */
    public volatile boolean f42784c;

    /* renamed from: d */
    public volatile T f42785d;

    /* renamed from: e */
    public volatile Exception f42786e;

    /* renamed from: a */
    public final T m1894a() throws ExecutionException {
        if (this.f42786e != null) {
            throw new ExecutionException(this.f42786e);
        } else if (!this.f42784c) {
            return this.f42785d;
        } else {
            throw new CancellationException();
        }
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        synchronized (this) {
            if (this.f42783b) {
                return false;
            }
            this.f42783b = true;
            this.f42784c = true;
            notifyAll();
            FutureCallback<T> futureCallback = this.f42782a;
            if (futureCallback != null) {
                futureCallback.m1889b();
            }
            return true;
        }
    }

    @Override // java.util.concurrent.Future
    public synchronized T get() throws InterruptedException, ExecutionException {
        while (!this.f42783b) {
            wait();
        }
        return m1894a();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.f42784c;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.f42783b;
    }

    @Override // java.util.concurrent.Future
    public synchronized T get(long j, TimeUnit timeUnit) throws InterruptedException, ExecutionException, TimeoutException {
        Args.m475a(timeUnit, "Time unit");
        long millis = timeUnit.toMillis(j);
        int i = (millis > 0L ? 1 : (millis == 0L ? 0 : -1));
        long currentTimeMillis = i <= 0 ? 0L : System.currentTimeMillis();
        if (this.f42783b) {
            return m1894a();
        } else if (i > 0) {
            long j2 = millis;
            while (true) {
                wait(j2);
                if (this.f42783b) {
                    return m1894a();
                }
                j2 = millis - (System.currentTimeMillis() - currentTimeMillis);
                if (j2 <= 0) {
                    throw new TimeoutException();
                }
            }
        } else {
            throw new TimeoutException();
        }
    }

    /* renamed from: a */
    public boolean m1892a(T t) {
        synchronized (this) {
            if (this.f42783b) {
                return false;
            }
            this.f42783b = true;
            this.f42785d = t;
            notifyAll();
            FutureCallback<T> futureCallback = this.f42782a;
            if (futureCallback != null) {
                futureCallback.m1890a((FutureCallback<T>) t);
            }
            return true;
        }
    }

    @Override // org.apache.http.concurrent.Cancellable
    public boolean cancel() {
        return cancel(true);
    }

    /* renamed from: a */
    public boolean m1893a(Exception exc) {
        synchronized (this) {
            if (this.f42783b) {
                return false;
            }
            this.f42783b = true;
            this.f42786e = exc;
            notifyAll();
            FutureCallback<T> futureCallback = this.f42782a;
            if (futureCallback != null) {
                futureCallback.m1891a(exc);
            }
            return true;
        }
    }
}
