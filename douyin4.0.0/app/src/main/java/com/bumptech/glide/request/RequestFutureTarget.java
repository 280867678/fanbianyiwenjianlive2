package com.bumptech.glide.request;

import android.graphics.drawable.Drawable;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.p155a.SizeReadyCallback;
import com.bumptech.glide.request.p155a.Target;
import com.bumptech.glide.request.p156b.Transition;
import com.bumptech.glide.util.C2281l;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* renamed from: com.bumptech.glide.request.e */
/* loaded from: classes.dex */
public class RequestFutureTarget<R> implements FutureTarget<R>, RequestListener<R> {

    /* renamed from: a */
    private static final C2263a f14258a = new C2263a();

    /* renamed from: b */
    private final int f14259b;

    /* renamed from: d */
    private final int f14260d;

    /* renamed from: e */
    private final boolean f14261e;

    /* renamed from: f */
    private final C2263a f14262f;
    @Nullable
    @GuardedBy("this")

    /* renamed from: g */
    private R f14263g;
    @Nullable
    @GuardedBy("this")

    /* renamed from: h */
    private Request f14264h;
    @GuardedBy("this")

    /* renamed from: i */
    private boolean f14265i;
    @GuardedBy("this")

    /* renamed from: j */
    private boolean f14266j;
    @GuardedBy("this")

    /* renamed from: k */
    private boolean f14267k;
    @Nullable
    @GuardedBy("this")

    /* renamed from: l */
    private GlideException f14268l;

    @Override // com.bumptech.glide.request.p155a.Target
    /* renamed from: a */
    public void mo27462a(@Nullable Drawable drawable) {
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    /* renamed from: b */
    public void mo27458b() {
    }

    @Override // com.bumptech.glide.request.p155a.Target
    /* renamed from: b */
    public void mo27457b(@NonNull SizeReadyCallback oVar) {
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    /* renamed from: c */
    public void mo27456c() {
    }

    @Override // com.bumptech.glide.request.p155a.Target
    /* renamed from: c */
    public void mo27455c(@Nullable Drawable drawable) {
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    /* renamed from: d */
    public void mo27454d() {
    }

    public RequestFutureTarget(int i, int i2) {
        this(i, i2, true, f14258a);
    }

    RequestFutureTarget(int i, int i2, boolean z, C2263a aVar) {
        this.f14259b = i;
        this.f14260d = i2;
        this.f14261e = z;
        this.f14262f = aVar;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        Request dVar;
        synchronized (this) {
            if (isDone()) {
                return false;
            }
            this.f14265i = true;
            this.f14262f.m27453a(this);
            if (z) {
                dVar = this.f14264h;
                this.f14264h = null;
            } else {
                dVar = null;
            }
            if (dVar != null) {
                dVar.mo27401b();
            }
            return true;
        }
    }

    @Override // java.util.concurrent.Future
    public synchronized boolean isCancelled() {
        return this.f14265i;
    }

    @Override // java.util.concurrent.Future
    public synchronized boolean isDone() {
        boolean z;
        if (!this.f14265i && !this.f14266j) {
            if (!this.f14267k) {
                z = false;
            }
        }
        z = true;
        return z;
    }

    @Override // java.util.concurrent.Future
    public R get() throws InterruptedException, ExecutionException {
        try {
            return m27459a((Long) null);
        } catch (TimeoutException e) {
            throw new AssertionError(e);
        }
    }

    @Override // java.util.concurrent.Future
    public R get(long j, @NonNull TimeUnit timeUnit) throws InterruptedException, ExecutionException, TimeoutException {
        return m27459a(Long.valueOf(timeUnit.toMillis(j)));
    }

    @Override // com.bumptech.glide.request.p155a.Target
    /* renamed from: a */
    public void mo27461a(@NonNull SizeReadyCallback oVar) {
        oVar.mo27294a(this.f14259b, this.f14260d);
    }

    @Override // com.bumptech.glide.request.p155a.Target
    /* renamed from: a */
    public synchronized void mo27460a(@Nullable Request dVar) {
        this.f14264h = dVar;
    }

    @Override // com.bumptech.glide.request.p155a.Target
    @Nullable
    /* renamed from: a */
    public synchronized Request mo27463a() {
        return this.f14264h;
    }

    @Override // com.bumptech.glide.request.p155a.Target
    /* renamed from: b */
    public synchronized void mo7037b(@Nullable Drawable drawable) {
    }

    @Override // com.bumptech.glide.request.p155a.Target
    /* renamed from: a */
    public synchronized void mo7038a(@NonNull R r, @Nullable Transition<? super R> fVar) {
    }

    /* renamed from: a */
    private synchronized R m27459a(Long l) throws ExecutionException, InterruptedException, TimeoutException {
        if (this.f14261e && !isDone()) {
            C2281l.m27302b();
        }
        if (this.f14265i) {
            throw new CancellationException();
        } else if (this.f14267k) {
            throw new ExecutionException(this.f14268l);
        } else if (this.f14266j) {
            return this.f14263g;
        } else {
            if (l == null) {
                this.f14262f.m27452a(this, 0L);
            } else if (l.longValue() > 0) {
                long currentTimeMillis = System.currentTimeMillis();
                long longValue = l.longValue() + currentTimeMillis;
                while (!isDone() && currentTimeMillis < longValue) {
                    this.f14262f.m27452a(this, longValue - currentTimeMillis);
                    currentTimeMillis = System.currentTimeMillis();
                }
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            } else if (this.f14267k) {
                throw new ExecutionException(this.f14268l);
            } else if (this.f14265i) {
                throw new CancellationException();
            } else if (this.f14266j) {
                return this.f14263g;
            } else {
                throw new TimeoutException();
            }
        }
    }

    @Override // com.bumptech.glide.request.RequestListener
    /* renamed from: a */
    public synchronized boolean mo6382a(@Nullable GlideException glideException, Object obj, Target<R> pVar, boolean z) {
        this.f14267k = true;
        this.f14268l = glideException;
        this.f14262f.m27453a(this);
        return false;
    }

    @Override // com.bumptech.glide.request.RequestListener
    /* renamed from: a */
    public synchronized boolean mo6381a(R r, Object obj, Target<R> pVar, DataSource dataSource, boolean z) {
        this.f14266j = true;
        this.f14263g = r;
        this.f14262f.m27453a(this);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RequestFutureTarget.java */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.request.e$a */
    /* loaded from: classes.dex */
    public static class C2263a {
        C2263a() {
        }

        /* renamed from: a */
        void m27452a(Object obj, long j) throws InterruptedException {
            obj.wait(j);
        }

        /* renamed from: a */
        void m27453a(Object obj) {
            obj.notifyAll();
        }
    }
}
