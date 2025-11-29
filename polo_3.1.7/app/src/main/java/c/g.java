package c;

import bolts.ExecutorException;
import bolts.UnobservedTaskException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* compiled from: Task.java */
/* loaded from: classes.dex */
public class g<TResult> {

    /* renamed from: i  reason: collision with root package name */
    public static final Executor f36i = c.b.b();
    public static volatile f j;

    /* renamed from: b  reason: collision with root package name */
    public boolean f38b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f39c;

    /* renamed from: d  reason: collision with root package name */
    public TResult f40d;

    /* renamed from: e  reason: collision with root package name */
    public Exception f41e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f42f;

    /* renamed from: g  reason: collision with root package name */
    public i f43g;

    /* renamed from: a  reason: collision with root package name */
    public final Object f37a = new Object();

    /* renamed from: h  reason: collision with root package name */
    public List<c.f<TResult, Void>> f44h = new ArrayList();

    /* compiled from: Task.java */
    /* loaded from: classes.dex */
    public class a implements c.f<TResult, Void> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ h f45a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ c.f f46b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ Executor f47c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ c.c f48d;

        public a(g gVar, h hVar, c.f fVar, Executor executor, c.c cVar) {
            this.f45a = hVar;
            this.f46b = fVar;
            this.f47c = executor;
            this.f48d = cVar;
        }

        @Override // c.f
        public Void a(g<TResult> gVar) {
            g.d(this.f45a, this.f46b, gVar, this.f47c, this.f48d);
            return null;
        }
    }

    /* compiled from: Task.java */
    /* loaded from: classes.dex */
    public class b implements c.f<TResult, Void> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ h f49a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ c.f f50b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ Executor f51c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ c.c f52d;

        public b(g gVar, h hVar, c.f fVar, Executor executor, c.c cVar) {
            this.f49a = hVar;
            this.f50b = fVar;
            this.f51c = executor;
            this.f52d = cVar;
        }

        @Override // c.f
        public Void a(g<TResult> gVar) {
            g.c(this.f49a, this.f50b, gVar, this.f51c, this.f52d);
            return null;
        }
    }

    /* compiled from: Task.java */
    /* loaded from: classes.dex */
    public static class c implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ c.c f53b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ h f54c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ c.f f55d;

        /* renamed from: e  reason: collision with root package name */
        public final /* synthetic */ g f56e;

        public c(c.c cVar, h hVar, c.f fVar, g gVar) {
            this.f53b = cVar;
            this.f54c = hVar;
            this.f55d = fVar;
            this.f56e = gVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            c.c cVar = this.f53b;
            if (cVar == null || !cVar.a()) {
                try {
                    this.f54c.a((h) this.f55d.a(this.f56e));
                } catch (CancellationException unused) {
                    this.f54c.b();
                } catch (Exception e2) {
                    this.f54c.a(e2);
                }
            } else {
                this.f54c.b();
            }
        }
    }

    /* compiled from: Task.java */
    /* loaded from: classes.dex */
    public static class d implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ c.c f57b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ h f58c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ c.f f59d;

        /* renamed from: e  reason: collision with root package name */
        public final /* synthetic */ g f60e;

        /* compiled from: Task.java */
        /* loaded from: classes.dex */
        public class a implements c.f<TContinuationResult, Void> {
            public a() {
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // c.f
            public Void a(g<TContinuationResult> gVar) {
                c.c cVar = d.this.f57b;
                if (cVar == null || !cVar.a()) {
                    if (gVar.c()) {
                        d.this.f58c.b();
                    } else if (gVar.e()) {
                        d.this.f58c.a(gVar.a());
                    } else {
                        d.this.f58c.a((h) gVar.b());
                    }
                    return null;
                }
                d.this.f58c.b();
                return null;
            }
        }

        public d(c.c cVar, h hVar, c.f fVar, g gVar) {
            this.f57b = cVar;
            this.f58c = hVar;
            this.f59d = fVar;
            this.f60e = gVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            c.c cVar = this.f57b;
            if (cVar == null || !cVar.a()) {
                try {
                    g gVar = (g) this.f59d.a(this.f60e);
                    if (gVar == null) {
                        this.f58c.a((h) null);
                    } else {
                        gVar.a((c.f) new a());
                    }
                } catch (CancellationException unused) {
                    this.f58c.b();
                } catch (Exception e2) {
                    this.f58c.a(e2);
                }
            } else {
                this.f58c.b();
            }
        }
    }

    /* compiled from: Task.java */
    /* loaded from: classes.dex */
    public static class e implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ c.c f62b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ h f63c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ Callable f64d;

        public e(c.c cVar, h hVar, Callable callable) {
            this.f62b = cVar;
            this.f63c = hVar;
            this.f64d = callable;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            c.c cVar = this.f62b;
            if (cVar == null || !cVar.a()) {
                try {
                    this.f63c.a((h) this.f64d.call());
                } catch (CancellationException unused) {
                    this.f63c.b();
                } catch (Exception e2) {
                    this.f63c.a(e2);
                }
            } else {
                this.f63c.b();
            }
        }
    }

    /* compiled from: Task.java */
    /* loaded from: classes.dex */
    public interface f {
        void a(g<?> gVar, UnobservedTaskException unobservedTaskException);
    }

    static {
        c.b.a();
        c.a.b();
        new g((Object) null);
        new g(true);
        new g(false);
        new g(true);
    }

    public g() {
    }

    public static f h() {
        return j;
    }

    public boolean c() {
        boolean z;
        synchronized (this.f37a) {
            z = this.f39c;
        }
        return z;
    }

    public boolean d() {
        boolean z;
        synchronized (this.f37a) {
            z = this.f38b;
        }
        return z;
    }

    public boolean e() {
        boolean z;
        synchronized (this.f37a) {
            z = a() != null;
        }
        return z;
    }

    public final void f() {
        synchronized (this.f37a) {
            for (c.f<TResult, Void> fVar : this.f44h) {
                try {
                    fVar.a(this);
                } catch (RuntimeException e2) {
                    throw e2;
                } catch (Exception e3) {
                    throw new RuntimeException(e3);
                }
            }
            this.f44h = null;
        }
    }

    public boolean g() {
        synchronized (this.f37a) {
            if (this.f38b) {
                return false;
            }
            this.f38b = true;
            this.f39c = true;
            this.f37a.notifyAll();
            f();
            return true;
        }
    }

    public Exception a() {
        Exception exc;
        synchronized (this.f37a) {
            if (this.f41e != null) {
                this.f42f = true;
                if (this.f43g != null) {
                    this.f43g.a();
                    this.f43g = null;
                }
            }
            exc = this.f41e;
        }
        return exc;
    }

    public TResult b() {
        TResult tresult;
        synchronized (this.f37a) {
            tresult = this.f40d;
        }
        return tresult;
    }

    public g(TResult tresult) {
        a((g<TResult>) tresult);
    }

    public static <TContinuationResult, TResult> void c(h<TContinuationResult> hVar, c.f<TResult, g<TContinuationResult>> fVar, g<TResult> gVar, Executor executor, c.c cVar) {
        try {
            executor.execute(new d(cVar, hVar, fVar, gVar));
        } catch (Exception e2) {
            hVar.a(new ExecutorException(e2));
        }
    }

    public static <TContinuationResult, TResult> void d(h<TContinuationResult> hVar, c.f<TResult, TContinuationResult> fVar, g<TResult> gVar, Executor executor, c.c cVar) {
        try {
            executor.execute(new c(cVar, hVar, fVar, gVar));
        } catch (Exception e2) {
            hVar.a(new ExecutorException(e2));
        }
    }

    public <TContinuationResult> g<TContinuationResult> b(c.f<TResult, g<TContinuationResult>> fVar, Executor executor, c.c cVar) {
        boolean d2;
        h hVar = new h();
        synchronized (this.f37a) {
            d2 = d();
            if (!d2) {
                this.f44h.add(new b(this, hVar, fVar, executor, cVar));
            }
        }
        if (d2) {
            c(hVar, fVar, this, executor, cVar);
        }
        return hVar.a();
    }

    public g(boolean z) {
        if (z) {
            g();
        } else {
            a((g<TResult>) null);
        }
    }

    public static <TResult> g<TResult> a(Callable<TResult> callable, Executor executor) {
        return a(callable, executor, (c.c) null);
    }

    public static <TResult> g<TResult> a(Callable<TResult> callable, Executor executor, c.c cVar) {
        h hVar = new h();
        try {
            executor.execute(new e(cVar, hVar, callable));
        } catch (Exception e2) {
            hVar.a((Exception) new ExecutorException(e2));
        }
        return hVar.a();
    }

    public <TContinuationResult> g<TContinuationResult> b(c.f<TResult, g<TContinuationResult>> fVar) {
        return b(fVar, f36i, null);
    }

    public static <TResult> g<TResult> a(Callable<TResult> callable) {
        return a(callable, f36i, (c.c) null);
    }

    public <TContinuationResult> g<TContinuationResult> a(c.f<TResult, TContinuationResult> fVar, Executor executor, c.c cVar) {
        boolean d2;
        h hVar = new h();
        synchronized (this.f37a) {
            d2 = d();
            if (!d2) {
                this.f44h.add(new a(this, hVar, fVar, executor, cVar));
            }
        }
        if (d2) {
            d(hVar, fVar, this, executor, cVar);
        }
        return hVar.a();
    }

    public <TContinuationResult> g<TContinuationResult> a(c.f<TResult, TContinuationResult> fVar) {
        return a(fVar, f36i, (c.c) null);
    }

    public boolean a(TResult tresult) {
        synchronized (this.f37a) {
            if (this.f38b) {
                return false;
            }
            this.f38b = true;
            this.f40d = tresult;
            this.f37a.notifyAll();
            f();
            return true;
        }
    }

    public boolean a(Exception exc) {
        synchronized (this.f37a) {
            if (this.f38b) {
                return false;
            }
            this.f38b = true;
            this.f41e = exc;
            this.f42f = false;
            this.f37a.notifyAll();
            f();
            if (!this.f42f && h() != null) {
                this.f43g = new i(this);
            }
            return true;
        }
    }
}
