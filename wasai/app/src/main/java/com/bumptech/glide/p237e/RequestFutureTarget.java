package com.bumptech.glide.p237e;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.p245b.GlideException;
import com.bumptech.glide.p237e.p238a.SizeReadyCallback;
import com.bumptech.glide.p237e.p238a.Target;
import com.bumptech.glide.p237e.p239b.AbstractC2705d;
import com.bumptech.glide.p241g.C2726k;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* renamed from: com.bumptech.glide.e.f */
/* loaded from: classes.dex */
public class RequestFutureTarget<R> implements FutureTarget<R>, RequestListener<R> {

    /* renamed from: a */
    private static final C2708a f13565a = new C2708a();

    /* renamed from: b */
    private final int f13566b;

    /* renamed from: c */
    private final int f13567c;

    /* renamed from: d */
    private final boolean f13568d;

    /* renamed from: e */
    private final C2708a f13569e;

    /* renamed from: f */
    private R f13570f;

    /* renamed from: g */
    private AbstractC2707d f13571g;

    /* renamed from: h */
    private boolean f13572h;

    /* renamed from: i */
    private boolean f13573i;

    /* renamed from: j */
    private boolean f13574j;

    /* renamed from: k */
    private GlideException f13575k;

    @Override // com.bumptech.glide.p237e.p238a.Target
    /* renamed from: a */
    public void mo11322a(Drawable drawable) {
    }

    @Override // com.bumptech.glide.p237e.p238a.Target
    /* renamed from: b */
    public void mo11318b(Drawable drawable) {
    }

    @Override // com.bumptech.glide.p237e.p238a.Target
    /* renamed from: b */
    public void mo11317b(SizeReadyCallback gVar) {
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    /* renamed from: c */
    public void mo10409c() {
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    /* renamed from: d */
    public void mo10408d() {
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    /* renamed from: e */
    public void mo10407e() {
    }

    public RequestFutureTarget(int i, int i2) {
        this(i, i2, true, f13565a);
    }

    RequestFutureTarget(int i, int i2, boolean z, C2708a aVar) {
        this.f13566b = i;
        this.f13567c = i2;
        this.f13568d = z;
        this.f13569e = aVar;
    }

    @Override // java.util.concurrent.Future
    public synchronized boolean cancel(boolean z) {
        if (isDone()) {
            return false;
        }
        this.f13572h = true;
        this.f13569e.m11316a(this);
        if (z && this.f13571g != null) {
            this.f13571g.mo11282b();
            this.f13571g = null;
        }
        return true;
    }

    @Override // java.util.concurrent.Future
    public synchronized boolean isCancelled() {
        return this.f13572h;
    }

    @Override // java.util.concurrent.Future
    public synchronized boolean isDone() {
        boolean z;
        if (!this.f13572h && !this.f13573i) {
            if (!this.f13574j) {
                z = false;
            }
        }
        z = true;
        return z;
    }

    @Override // java.util.concurrent.Future
    public R get() throws InterruptedException, ExecutionException {
        try {
            return m11319a((Long) null);
        } catch (TimeoutException e) {
            throw new AssertionError(e);
        }
    }

    @Override // java.util.concurrent.Future
    public R get(long j, TimeUnit timeUnit) throws InterruptedException, ExecutionException, TimeoutException {
        return m11319a(Long.valueOf(timeUnit.toMillis(j)));
    }

    @Override // com.bumptech.glide.p237e.p238a.Target
    /* renamed from: a */
    public void mo11321a(SizeReadyCallback gVar) {
        gVar.mo11308a(this.f13566b, this.f13567c);
    }

    @Override // com.bumptech.glide.p237e.p238a.Target
    /* renamed from: a */
    public synchronized void mo11320a(AbstractC2707d dVar) {
        this.f13571g = dVar;
    }

    @Override // com.bumptech.glide.p237e.p238a.Target
    /* renamed from: a */
    public synchronized AbstractC2707d mo11323a() {
        return this.f13571g;
    }

    @Override // com.bumptech.glide.p237e.p238a.Target
    /* renamed from: c */
    public synchronized void mo3929c(Drawable drawable) {
    }

    @Override // com.bumptech.glide.p237e.p238a.Target
    /* renamed from: a */
    public synchronized void mo3930a(R r, AbstractC2705d<? super R> dVar) {
    }

    /* renamed from: a */
    private synchronized R m11319a(Long l) throws ExecutionException, InterruptedException, TimeoutException {
        if (this.f13568d && !isDone()) {
            C2726k.m11195b();
        }
        if (this.f13572h) {
            throw new CancellationException();
        } else if (this.f13574j) {
            throw new ExecutionException(this.f13575k);
        } else if (this.f13573i) {
            return this.f13570f;
        } else {
            if (l == null) {
                this.f13569e.m11315a(this, 0L);
            } else if (l.longValue() > 0) {
                long currentTimeMillis = System.currentTimeMillis();
                long longValue = l.longValue() + currentTimeMillis;
                while (!isDone() && currentTimeMillis < longValue) {
                    this.f13569e.m11315a(this, longValue - currentTimeMillis);
                    currentTimeMillis = System.currentTimeMillis();
                }
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            } else if (this.f13574j) {
                throw new ExecutionException(this.f13575k);
            } else if (this.f13572h) {
                throw new CancellationException();
            } else if (this.f13573i) {
                return this.f13570f;
            } else {
                throw new TimeoutException();
            }
        }
    }

    @Override // com.bumptech.glide.p237e.RequestListener
    public synchronized boolean onLoadFailed(GlideException qVar, Object obj, Target<R> hVar, boolean z) {
        this.f13574j = true;
        this.f13575k = qVar;
        this.f13569e.m11316a(this);
        return false;
    }

    @Override // com.bumptech.glide.p237e.RequestListener
    public synchronized boolean onResourceReady(R r, Object obj, Target<R> hVar, DataSource aVar, boolean z) {
        this.f13573i = true;
        this.f13570f = r;
        this.f13569e.m11316a(this);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RequestFutureTarget.java */
    /* renamed from: com.bumptech.glide.e.f$a */
    /* loaded from: classes.dex */
    public static class C2708a {
        C2708a() {
        }

        /* renamed from: a */
        void m11315a(Object obj, long j) throws InterruptedException {
            obj.wait(j);
        }

        /* renamed from: a */
        void m11316a(Object obj) {
            obj.notifyAll();
        }
    }
}
