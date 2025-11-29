package com.bumptech.glide.request;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.target.SizeReadyCallback;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.request.transition.Transition;
import com.bumptech.glide.util.Util;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: classes.dex */
public class RequestFutureTarget<R> implements FutureTarget<R>, RequestListener<R> {

    /* renamed from: a */
    public static final Waiter f12210a = new Waiter();

    /* renamed from: b */
    public final int f12211b;

    /* renamed from: c */
    public final int f12212c;

    /* renamed from: d */
    public final boolean f12213d;

    /* renamed from: e */
    public final Waiter f12214e;
    @Nullable

    /* renamed from: f */
    public R f12215f;
    @Nullable

    /* renamed from: g */
    public Request f12216g;

    /* renamed from: h */
    public boolean f12217h;

    /* renamed from: i */
    public boolean f12218i;

    /* renamed from: j */
    public boolean f12219j;
    @Nullable

    /* renamed from: k */
    public GlideException f12220k;

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting
    /* loaded from: classes.dex */
    public static class Waiter {
        /* renamed from: a */
        public void m32228a(Object obj, long j) throws InterruptedException {
            obj.wait(j);
        }

        /* renamed from: a */
        public void m32229a(Object obj) {
            obj.notifyAll();
        }
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    /* renamed from: a */
    public void mo32161a() {
    }

    @Override // com.bumptech.glide.request.target.Target
    /* renamed from: a */
    public void mo32150a(@Nullable Drawable drawable) {
    }

    @Override // com.bumptech.glide.request.target.Target
    /* renamed from: a */
    public synchronized void mo32149a(@Nullable Request request) {
        this.f12216g = request;
    }

    @Override // com.bumptech.glide.request.target.Target
    /* renamed from: a */
    public void mo32148a(@NonNull SizeReadyCallback sizeReadyCallback) {
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    /* renamed from: b */
    public void mo32160b() {
    }

    @Override // com.bumptech.glide.request.target.Target
    /* renamed from: b */
    public void mo32146b(@Nullable Drawable drawable) {
    }

    @Override // com.bumptech.glide.request.target.Target
    /* renamed from: b */
    public void mo32145b(@NonNull SizeReadyCallback sizeReadyCallback) {
        sizeReadyCallback.mo32052a(this.f12211b, this.f12212c);
    }

    @Override // com.bumptech.glide.request.target.Target
    @Nullable
    /* renamed from: c */
    public synchronized Request mo32144c() {
        return this.f12216g;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        Request request;
        synchronized (this) {
            if (isDone()) {
                return false;
            }
            this.f12217h = true;
            this.f12214e.m32229a(this);
            if (z) {
                request = this.f12216g;
                this.f12216g = null;
            } else {
                request = null;
            }
            if (request != null) {
                request.clear();
            }
            return true;
        }
    }

    @Override // java.util.concurrent.Future
    public R get() throws InterruptedException, ExecutionException {
        try {
            return m32230a((Long) null);
        } catch (TimeoutException e) {
            throw new AssertionError(e);
        }
    }

    @Override // java.util.concurrent.Future
    public synchronized boolean isCancelled() {
        return this.f12217h;
    }

    @Override // java.util.concurrent.Future
    public synchronized boolean isDone() {
        boolean z;
        if (!this.f12217h && !this.f12218i) {
            if (!this.f12219j) {
                z = false;
            }
        }
        z = true;
        return z;
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    public void onDestroy() {
    }

    @Override // com.bumptech.glide.request.target.Target
    /* renamed from: c */
    public synchronized void mo32049c(@Nullable Drawable drawable) {
    }

    @Override // com.bumptech.glide.request.target.Target
    /* renamed from: a */
    public synchronized void mo32050a(@NonNull R r, @Nullable Transition<? super R> transition) {
    }

    @Override // java.util.concurrent.Future
    public R get(long j, @NonNull TimeUnit timeUnit) throws InterruptedException, ExecutionException, TimeoutException {
        return m32230a(Long.valueOf(timeUnit.toMillis(j)));
    }

    /* renamed from: a */
    public final synchronized R m32230a(Long l) throws ExecutionException, InterruptedException, TimeoutException {
        if (this.f12213d && !isDone()) {
            Util.m32076a();
        }
        if (this.f12217h) {
            throw new CancellationException();
        } else if (this.f12219j) {
            throw new ExecutionException(this.f12220k);
        } else if (this.f12218i) {
            return this.f12215f;
        } else {
            if (l == null) {
                this.f12214e.m32228a(this, 0L);
            } else if (l.longValue() > 0) {
                long currentTimeMillis = System.currentTimeMillis();
                long longValue = l.longValue() + currentTimeMillis;
                while (!isDone() && currentTimeMillis < longValue) {
                    this.f12214e.m32228a(this, longValue - currentTimeMillis);
                    currentTimeMillis = System.currentTimeMillis();
                }
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            } else if (this.f12219j) {
                throw new ExecutionException(this.f12220k);
            } else if (this.f12217h) {
                throw new CancellationException();
            } else if (this.f12218i) {
                return this.f12215f;
            } else {
                throw new TimeoutException();
            }
        }
    }

    @Override // com.bumptech.glide.request.RequestListener
    /* renamed from: a */
    public synchronized boolean mo32227a(@Nullable GlideException glideException, Object obj, Target<R> target, boolean z) {
        this.f12219j = true;
        this.f12220k = glideException;
        this.f12214e.m32229a(this);
        return false;
    }

    @Override // com.bumptech.glide.request.RequestListener
    /* renamed from: a */
    public synchronized boolean mo32226a(R r, Object obj, Target<R> target, DataSource dataSource, boolean z) {
        this.f12218i = true;
        this.f12215f = r;
        this.f12214e.m32229a(this);
        return false;
    }
}
