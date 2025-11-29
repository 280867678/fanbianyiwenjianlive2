package com.bumptech.glide.request;

import android.graphics.drawable.Drawable;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.k.o;
import com.bumptech.glide.request.k.p;
import com.bumptech.glide.request.l.f;
import com.bumptech.glide.util.l;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: RequestFutureTarget.java */
/* loaded from: classes.dex */
public class e<R> implements c<R>, f<R> {
    private static final a y0 = new a();
    private final int o0;
    private final int p0;
    private final boolean q0;
    private final a r0;
    @Nullable
    @GuardedBy("this")
    private R s0;
    @Nullable
    @GuardedBy("this")
    private d t0;
    @GuardedBy("this")
    private boolean u0;
    @GuardedBy("this")
    private boolean v0;
    @GuardedBy("this")
    private boolean w0;
    @Nullable
    @GuardedBy("this")
    private GlideException x0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RequestFutureTarget.java */
    @VisibleForTesting
    /* loaded from: classes.dex */
    public static class a {
        a() {
        }

        void a(Object obj, long j) throws InterruptedException {
            obj.wait(j);
        }

        void a(Object obj) {
            obj.notifyAll();
        }
    }

    public e(int i, int i2) {
        this(i, i2, true, y0);
    }

    @Override // com.bumptech.glide.manager.i
    public void a() {
    }

    @Override // com.bumptech.glide.request.k.p
    public synchronized void a(@Nullable d dVar) {
        this.t0 = dVar;
    }

    @Override // com.bumptech.glide.request.k.p
    public void a(@NonNull o oVar) {
    }

    @Override // com.bumptech.glide.request.k.p
    public void b(@Nullable Drawable drawable) {
    }

    @Override // com.bumptech.glide.request.k.p
    public void b(@NonNull o oVar) {
        oVar.a(this.o0, this.p0);
    }

    @Override // com.bumptech.glide.request.k.p
    @Nullable
    public synchronized d c() {
        return this.t0;
    }

    @Override // com.bumptech.glide.request.k.p
    public void c(@Nullable Drawable drawable) {
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        d dVar;
        synchronized (this) {
            if (isDone()) {
                return false;
            }
            this.u0 = true;
            this.r0.a(this);
            if (z) {
                dVar = this.t0;
                this.t0 = null;
            } else {
                dVar = null;
            }
            if (dVar != null) {
                dVar.clear();
            }
            return true;
        }
    }

    @Override // java.util.concurrent.Future
    public R get() throws InterruptedException, ExecutionException {
        try {
            return a((Long) null);
        } catch (TimeoutException e) {
            throw new AssertionError(e);
        }
    }

    @Override // java.util.concurrent.Future
    public synchronized boolean isCancelled() {
        return this.u0;
    }

    @Override // java.util.concurrent.Future
    public synchronized boolean isDone() {
        boolean z;
        if (!this.u0 && !this.v0) {
            if (!this.w0) {
                z = false;
            }
        }
        z = true;
        return z;
    }

    @Override // com.bumptech.glide.manager.i
    public void onStart() {
    }

    @Override // com.bumptech.glide.manager.i
    public void onStop() {
    }

    e(int i, int i2, boolean z, a aVar) {
        this.o0 = i;
        this.p0 = i2;
        this.q0 = z;
        this.r0 = aVar;
    }

    @Override // com.bumptech.glide.request.k.p
    public synchronized void a(@Nullable Drawable drawable) {
    }

    @Override // java.util.concurrent.Future
    public R get(long j, @NonNull TimeUnit timeUnit) throws InterruptedException, ExecutionException, TimeoutException {
        return a(Long.valueOf(timeUnit.toMillis(j)));
    }

    @Override // com.bumptech.glide.request.k.p
    public synchronized void a(@NonNull R r, @Nullable f<? super R> fVar) {
    }

    private synchronized R a(Long l) throws ExecutionException, InterruptedException, TimeoutException {
        if (this.q0 && !isDone()) {
            l.a();
        }
        if (this.u0) {
            throw new CancellationException();
        } else if (this.w0) {
            throw new ExecutionException(this.x0);
        } else if (this.v0) {
            return this.s0;
        } else {
            if (l == null) {
                this.r0.a(this, 0L);
            } else if (l.longValue() > 0) {
                long currentTimeMillis = System.currentTimeMillis();
                long longValue = l.longValue() + currentTimeMillis;
                while (!isDone() && currentTimeMillis < longValue) {
                    this.r0.a(this, longValue - currentTimeMillis);
                    currentTimeMillis = System.currentTimeMillis();
                }
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            } else if (this.w0) {
                throw new ExecutionException(this.x0);
            } else if (this.u0) {
                throw new CancellationException();
            } else if (this.v0) {
                return this.s0;
            } else {
                throw new TimeoutException();
            }
        }
    }

    @Override // com.bumptech.glide.request.f
    public synchronized boolean a(@Nullable GlideException glideException, Object obj, p<R> pVar, boolean z) {
        this.w0 = true;
        this.x0 = glideException;
        this.r0.a(this);
        return false;
    }

    @Override // com.bumptech.glide.request.f
    public synchronized boolean a(R r, Object obj, p<R> pVar, DataSource dataSource, boolean z) {
        this.v0 = true;
        this.s0 = r;
        this.r0.a(this);
        return false;
    }
}
