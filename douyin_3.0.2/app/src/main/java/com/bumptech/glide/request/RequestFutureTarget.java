package com.bumptech.glide.request;

import android.graphics.drawable.Drawable;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.p148a.SizeReadyCallback;
import com.bumptech.glide.request.p148a.Target;
import com.bumptech.glide.request.p149b.Transition;
import com.bumptech.glide.util.C1996l;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* renamed from: com.bumptech.glide.request.e */
/* loaded from: classes.dex */
public class RequestFutureTarget<R> implements FutureTarget<R>, RequestListener<R> {

    /* renamed from: a */
    private static final C1978a f12514a = new C1978a();

    /* renamed from: b */
    private final int f12515b;

    /* renamed from: d */
    private final int f12516d;

    /* renamed from: e */
    private final boolean f12517e;

    /* renamed from: f */
    private final C1978a f12518f;
    @Nullable
    @GuardedBy("this")

    /* renamed from: g */
    private R f12519g;
    @Nullable
    @GuardedBy("this")

    /* renamed from: h */
    private Request f12520h;
    @GuardedBy("this")

    /* renamed from: i */
    private boolean f12521i;
    @GuardedBy("this")

    /* renamed from: j */
    private boolean f12522j;
    @GuardedBy("this")

    /* renamed from: k */
    private boolean f12523k;
    @Nullable
    @GuardedBy("this")

    /* renamed from: l */
    private GlideException f12524l;

    @Override // com.bumptech.glide.request.p148a.Target
    /* renamed from: a */
    public void mo24329a(@Nullable Drawable drawable) {
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    /* renamed from: b */
    public void mo24325b() {
    }

    @Override // com.bumptech.glide.request.p148a.Target
    /* renamed from: b */
    public void mo24324b(@NonNull SizeReadyCallback oVar) {
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    /* renamed from: c */
    public void mo24323c() {
    }

    @Override // com.bumptech.glide.request.p148a.Target
    /* renamed from: c */
    public void mo24322c(@Nullable Drawable drawable) {
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    /* renamed from: d */
    public void mo24321d() {
    }

    public RequestFutureTarget(int i, int i2) {
        this(i, i2, true, f12514a);
    }

    RequestFutureTarget(int i, int i2, boolean z, C1978a aVar) {
        this.f12515b = i;
        this.f12516d = i2;
        this.f12517e = z;
        this.f12518f = aVar;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        Request dVar;
        synchronized (this) {
            if (isDone()) {
                return false;
            }
            this.f12521i = true;
            this.f12518f.m24320a(this);
            if (z) {
                dVar = this.f12520h;
                this.f12520h = null;
            } else {
                dVar = null;
            }
            if (dVar != null) {
                dVar.mo24268b();
            }
            return true;
        }
    }

    @Override // java.util.concurrent.Future
    public synchronized boolean isCancelled() {
        return this.f12521i;
    }

    @Override // java.util.concurrent.Future
    public synchronized boolean isDone() {
        boolean z;
        if (!this.f12521i && !this.f12522j) {
            if (!this.f12523k) {
                z = false;
            }
        }
        z = true;
        return z;
    }

    @Override // java.util.concurrent.Future
    public R get() throws InterruptedException, ExecutionException {
        try {
            return m24326a((Long) null);
        } catch (TimeoutException e) {
            throw new AssertionError(e);
        }
    }

    @Override // java.util.concurrent.Future
    public R get(long j, @NonNull TimeUnit timeUnit) throws InterruptedException, ExecutionException, TimeoutException {
        return m24326a(Long.valueOf(timeUnit.toMillis(j)));
    }

    @Override // com.bumptech.glide.request.p148a.Target
    /* renamed from: a */
    public void mo24328a(@NonNull SizeReadyCallback oVar) {
        oVar.mo24161a(this.f12515b, this.f12516d);
    }

    @Override // com.bumptech.glide.request.p148a.Target
    /* renamed from: a */
    public synchronized void mo24327a(@Nullable Request dVar) {
        this.f12520h = dVar;
    }

    @Override // com.bumptech.glide.request.p148a.Target
    @Nullable
    /* renamed from: a */
    public synchronized Request mo24330a() {
        return this.f12520h;
    }

    @Override // com.bumptech.glide.request.p148a.Target
    /* renamed from: b */
    public synchronized void mo24158b(@Nullable Drawable drawable) {
    }

    @Override // com.bumptech.glide.request.p148a.Target
    /* renamed from: a */
    public synchronized void mo7619a(@NonNull R r, @Nullable Transition<? super R> fVar) {
    }

    /* renamed from: a */
    private synchronized R m24326a(Long l) throws ExecutionException, InterruptedException, TimeoutException {
        if (this.f12517e && !isDone()) {
            C1996l.m24169b();
        }
        if (this.f12521i) {
            throw new CancellationException();
        } else if (this.f12523k) {
            throw new ExecutionException(this.f12524l);
        } else if (this.f12522j) {
            return this.f12519g;
        } else {
            if (l == null) {
                this.f12518f.m24319a(this, 0L);
            } else if (l.longValue() > 0) {
                long currentTimeMillis = System.currentTimeMillis();
                long longValue = l.longValue() + currentTimeMillis;
                while (!isDone() && currentTimeMillis < longValue) {
                    this.f12518f.m24319a(this, longValue - currentTimeMillis);
                    currentTimeMillis = System.currentTimeMillis();
                }
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            } else if (this.f12523k) {
                throw new ExecutionException(this.f12524l);
            } else if (this.f12521i) {
                throw new CancellationException();
            } else if (this.f12522j) {
                return this.f12519g;
            } else {
                throw new TimeoutException();
            }
        }
    }

    @Override // com.bumptech.glide.request.RequestListener
    /* renamed from: a */
    public synchronized boolean mo6349a(@Nullable GlideException glideException, Object obj, Target<R> pVar, boolean z) {
        this.f12523k = true;
        this.f12524l = glideException;
        this.f12518f.m24320a(this);
        return false;
    }

    @Override // com.bumptech.glide.request.RequestListener
    /* renamed from: a */
    public synchronized boolean mo6348a(R r, Object obj, Target<R> pVar, DataSource dataSource, boolean z) {
        this.f12522j = true;
        this.f12519g = r;
        this.f12518f.m24320a(this);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RequestFutureTarget.java */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.request.e$a */
    /* loaded from: classes.dex */
    public static class C1978a {
        C1978a() {
        }

        /* renamed from: a */
        void m24319a(Object obj, long j) throws InterruptedException {
            obj.wait(j);
        }

        /* renamed from: a */
        void m24320a(Object obj) {
            obj.notifyAll();
        }
    }
}
