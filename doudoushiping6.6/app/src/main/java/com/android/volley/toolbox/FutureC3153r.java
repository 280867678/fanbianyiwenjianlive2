package com.android.volley.toolbox;

import com.android.volley.C3112j;
import com.android.volley.Request;
import com.android.volley.VolleyError;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* renamed from: com.android.volley.toolbox.r */
/* loaded from: classes2.dex */
public class FutureC3153r<T> implements C3112j.AbstractC3113a, C3112j.AbstractC3114b<T>, Future<T> {

    /* renamed from: a */
    private Request<?> f9437a;

    /* renamed from: b */
    private boolean f9438b = false;

    /* renamed from: c */
    private T f9439c;

    /* renamed from: d */
    private VolleyError f9440d;

    /* renamed from: a */
    public static <E> FutureC3153r<E> m61592a() {
        return new FutureC3153r<>();
    }

    private FutureC3153r() {
    }

    /* renamed from: a */
    public void m61591a(Request<?> request) {
        this.f9437a = request;
    }

    @Override // java.util.concurrent.Future
    public synchronized boolean cancel(boolean z) {
        if (this.f9437a == null) {
            return false;
        }
        if (isDone()) {
            return false;
        }
        this.f9437a.m61740i();
        return true;
    }

    @Override // java.util.concurrent.Future
    public T get() throws InterruptedException, ExecutionException {
        try {
            return m61589a((Long) null);
        } catch (TimeoutException e) {
            throw new AssertionError(e);
        }
    }

    @Override // java.util.concurrent.Future
    public T get(long j, TimeUnit timeUnit) throws InterruptedException, ExecutionException, TimeoutException {
        return m61589a(Long.valueOf(TimeUnit.MILLISECONDS.convert(j, timeUnit)));
    }

    /* renamed from: a */
    private synchronized T m61589a(Long l) throws InterruptedException, ExecutionException, TimeoutException {
        if (this.f9440d != null) {
            throw new ExecutionException(this.f9440d);
        } else if (this.f9438b) {
            return this.f9439c;
        } else {
            if (l == null) {
                wait(0L);
            } else if (l.longValue() > 0) {
                wait(l.longValue());
            }
            if (this.f9440d != null) {
                throw new ExecutionException(this.f9440d);
            } else if (this.f9438b) {
                return this.f9439c;
            } else {
                throw new TimeoutException();
            }
        }
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        Request<?> request = this.f9437a;
        if (request == null) {
            return false;
        }
        return request.mo61673j();
    }

    @Override // java.util.concurrent.Future
    public synchronized boolean isDone() {
        boolean z;
        if (!this.f9438b && this.f9440d == null) {
            if (!isCancelled()) {
                z = false;
            }
        }
        z = true;
        return z;
    }

    @Override // com.android.volley.C3112j.AbstractC3114b
    /* renamed from: a */
    public synchronized void mo61588a(T t) {
        this.f9438b = true;
        this.f9439c = t;
        notifyAll();
    }

    @Override // com.android.volley.C3112j.AbstractC3113a
    /* renamed from: a */
    public synchronized void mo61590a(VolleyError volleyError) {
        this.f9440d = volleyError;
        notifyAll();
    }
}
