package d.b.a.u;

import a.b.a.g0;
import a.b.a.h0;
import a.b.a.w0;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import d.b.a.q.p.p;
import d.b.a.u.k.m;
import d.b.a.u.k.n;
import d.b.a.u.l.f;
import d.b.a.w.l;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: RequestFutureTarget.java */
/* loaded from: classes.dex */
public class e<R> implements b<R>, f<R>, Runnable {
    private static final a l = new a();

    /* renamed from: a  reason: collision with root package name */
    private final Handler f7147a;

    /* renamed from: b  reason: collision with root package name */
    private final int f7148b;

    /* renamed from: c  reason: collision with root package name */
    private final int f7149c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f7150d;

    /* renamed from: e  reason: collision with root package name */
    private final a f7151e;
    @h0

    /* renamed from: f  reason: collision with root package name */
    private R f7152f;
    @h0

    /* renamed from: g  reason: collision with root package name */
    private c f7153g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f7154h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f7155i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f7156j;
    @h0

    /* renamed from: k  reason: collision with root package name */
    private p f7157k;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RequestFutureTarget.java */
    @w0
    /* loaded from: classes.dex */
    public static class a {
        a() {
        }

        void a(Object obj, long j2) throws InterruptedException {
            obj.wait(j2);
        }

        void a(Object obj) {
            obj.notifyAll();
        }
    }

    public e(Handler handler, int i2, int i3) {
        this(handler, i2, i3, true, l);
    }

    private void d() {
        this.f7147a.post(this);
    }

    @Override // d.b.a.r.i
    public void a() {
    }

    @Override // d.b.a.u.k.n
    public void a(@h0 c cVar) {
        this.f7153g = cVar;
    }

    @Override // d.b.a.u.k.n
    public void a(@g0 m mVar) {
    }

    @Override // d.b.a.r.i
    public void b() {
    }

    @Override // d.b.a.u.k.n
    public void b(@h0 Drawable drawable) {
    }

    @Override // d.b.a.u.k.n
    public void b(@g0 m mVar) {
        mVar.a(this.f7148b, this.f7149c);
    }

    @Override // d.b.a.u.k.n
    @h0
    public c c() {
        return this.f7153g;
    }

    @Override // d.b.a.u.k.n
    public void c(@h0 Drawable drawable) {
    }

    @Override // java.util.concurrent.Future
    public synchronized boolean cancel(boolean z) {
        if (isDone()) {
            return false;
        }
        this.f7154h = true;
        this.f7151e.a(this);
        if (z) {
            d();
        }
        return true;
    }

    @Override // java.util.concurrent.Future
    public R get() throws InterruptedException, ExecutionException {
        try {
            return a((Long) null);
        } catch (TimeoutException e2) {
            throw new AssertionError(e2);
        }
    }

    @Override // java.util.concurrent.Future
    public synchronized boolean isCancelled() {
        return this.f7154h;
    }

    @Override // java.util.concurrent.Future
    public synchronized boolean isDone() {
        boolean z;
        if (!this.f7154h && !this.f7155i) {
            if (!this.f7156j) {
                z = false;
            }
        }
        z = true;
        return z;
    }

    @Override // d.b.a.r.i
    public void onDestroy() {
    }

    @Override // java.lang.Runnable
    public void run() {
        c cVar = this.f7153g;
        if (cVar != null) {
            cVar.clear();
            this.f7153g = null;
        }
    }

    e(Handler handler, int i2, int i3, boolean z, a aVar) {
        this.f7147a = handler;
        this.f7148b = i2;
        this.f7149c = i3;
        this.f7150d = z;
        this.f7151e = aVar;
    }

    @Override // d.b.a.u.k.n
    public synchronized void a(@h0 Drawable drawable) {
    }

    @Override // d.b.a.u.k.n
    public synchronized void a(@g0 R r, @h0 f<? super R> fVar) {
    }

    @Override // java.util.concurrent.Future
    public R get(long j2, @g0 TimeUnit timeUnit) throws InterruptedException, ExecutionException, TimeoutException {
        return a(Long.valueOf(timeUnit.toMillis(j2)));
    }

    private synchronized R a(Long l2) throws ExecutionException, InterruptedException, TimeoutException {
        if (this.f7150d && !isDone()) {
            l.a();
        }
        if (this.f7154h) {
            throw new CancellationException();
        } else if (this.f7156j) {
            throw new ExecutionException(this.f7157k);
        } else if (this.f7155i) {
            return this.f7152f;
        } else {
            if (l2 == null) {
                this.f7151e.a(this, 0L);
            } else if (l2.longValue() > 0) {
                long currentTimeMillis = System.currentTimeMillis();
                long longValue = l2.longValue() + currentTimeMillis;
                while (!isDone() && currentTimeMillis < longValue) {
                    this.f7151e.a(this, longValue - currentTimeMillis);
                    currentTimeMillis = System.currentTimeMillis();
                }
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            } else if (this.f7156j) {
                throw new ExecutionException(this.f7157k);
            } else if (this.f7154h) {
                throw new CancellationException();
            } else if (this.f7155i) {
                return this.f7152f;
            } else {
                throw new TimeoutException();
            }
        }
    }

    @Override // d.b.a.u.f
    public synchronized boolean a(@h0 p pVar, Object obj, n<R> nVar, boolean z) {
        this.f7156j = true;
        this.f7157k = pVar;
        this.f7151e.a(this);
        return false;
    }

    @Override // d.b.a.u.f
    public synchronized boolean a(R r, Object obj, n<R> nVar, d.b.a.q.a aVar, boolean z) {
        this.f7155i = true;
        this.f7152f = r;
        this.f7151e.a(this);
        return false;
    }
}
