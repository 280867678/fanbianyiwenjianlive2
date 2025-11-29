package d.b.a.q.p;

import a.b.a.g0;
import a.b.a.w0;
import a.b.v.l.p;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import d.b.a.q.p.g;
import d.b.a.u.h;
import d.b.a.w.l;
import d.b.a.w.n.a;
import d.b.a.w.n.c;
import java.util.ArrayList;
import java.util.List;

/* compiled from: EngineJob.java */
/* loaded from: classes.dex */
class k<R> implements g.b<R>, a.f {
    private static final int A = 2;
    private static final int B = 3;
    private static final a x = new a();
    private static final Handler y = new Handler(Looper.getMainLooper(), new b());
    private static final int z = 1;

    /* renamed from: a  reason: collision with root package name */
    private final List<h> f6674a;

    /* renamed from: b  reason: collision with root package name */
    private final c f6675b;

    /* renamed from: c  reason: collision with root package name */
    private final p.a<k<?>> f6676c;

    /* renamed from: d  reason: collision with root package name */
    private final a f6677d;

    /* renamed from: e  reason: collision with root package name */
    private final l f6678e;

    /* renamed from: f  reason: collision with root package name */
    private final d.b.a.q.p.b0.a f6679f;

    /* renamed from: g  reason: collision with root package name */
    private final d.b.a.q.p.b0.a f6680g;

    /* renamed from: h  reason: collision with root package name */
    private final d.b.a.q.p.b0.a f6681h;

    /* renamed from: i  reason: collision with root package name */
    private final d.b.a.q.p.b0.a f6682i;

    /* renamed from: j  reason: collision with root package name */
    private d.b.a.q.h f6683j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f6684k;
    private boolean l;
    private boolean m;
    private boolean n;
    private u<?> o;
    private d.b.a.q.a p;
    private boolean q;
    private p r;
    private boolean s;
    private List<h> t;
    private o<?> u;
    private g<R> v;
    private volatile boolean w;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: EngineJob.java */
    @w0
    /* loaded from: classes.dex */
    public static class a {
        a() {
        }

        public <R> o<R> a(u<R> uVar, boolean z) {
            return new o<>(uVar, z, true);
        }
    }

    /* compiled from: EngineJob.java */
    /* loaded from: classes.dex */
    private static class b implements Handler.Callback {
        b() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            k kVar = (k) message.obj;
            int i2 = message.what;
            if (i2 == 1) {
                kVar.e();
            } else if (i2 == 2) {
                kVar.c();
            } else if (i2 == 3) {
                kVar.b();
            } else {
                throw new IllegalStateException("Unrecognized message: " + message.what);
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public k(d.b.a.q.p.b0.a aVar, d.b.a.q.p.b0.a aVar2, d.b.a.q.p.b0.a aVar3, d.b.a.q.p.b0.a aVar4, l lVar, p.a<k<?>> aVar5) {
        this(aVar, aVar2, aVar3, aVar4, lVar, aVar5, x);
    }

    private void c(h hVar) {
        if (this.t == null) {
            this.t = new ArrayList(2);
        }
        if (!this.t.contains(hVar)) {
            this.t.add(hVar);
        }
    }

    private boolean d(h hVar) {
        List<h> list = this.t;
        return list != null && list.contains(hVar);
    }

    private d.b.a.q.p.b0.a h() {
        if (this.l) {
            return this.f6681h;
        }
        return this.m ? this.f6682i : this.f6680g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @w0
    public k<R> a(d.b.a.q.h hVar, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.f6683j = hVar;
        this.f6684k = z2;
        this.l = z3;
        this.m = z4;
        this.n = z5;
        return this;
    }

    public void b(g<R> gVar) {
        d.b.a.q.p.b0.a aVar;
        this.v = gVar;
        if (gVar.c()) {
            aVar = this.f6679f;
        } else {
            aVar = h();
        }
        aVar.execute(gVar);
    }

    void e() {
        this.f6675b.a();
        if (this.w) {
            this.o.a();
            a(false);
        } else if (this.f6674a.isEmpty()) {
            throw new IllegalStateException("Received a resource without any callbacks to notify");
        } else if (!this.q) {
            this.u = this.f6677d.a(this.o, this.f6684k);
            this.q = true;
            this.u.d();
            this.f6678e.a(this, this.f6683j, this.u);
            int size = this.f6674a.size();
            for (int i2 = 0; i2 < size; i2++) {
                h hVar = this.f6674a.get(i2);
                if (!d(hVar)) {
                    this.u.d();
                    hVar.a(this.u, this.p);
                }
            }
            this.u.g();
            a(false);
        } else {
            throw new IllegalStateException("Already have resource");
        }
    }

    boolean f() {
        return this.w;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean g() {
        return this.n;
    }

    @w0
    k(d.b.a.q.p.b0.a aVar, d.b.a.q.p.b0.a aVar2, d.b.a.q.p.b0.a aVar3, d.b.a.q.p.b0.a aVar4, l lVar, p.a<k<?>> aVar5, a aVar6) {
        this.f6674a = new ArrayList(2);
        this.f6675b = c.b();
        this.f6679f = aVar;
        this.f6680g = aVar2;
        this.f6681h = aVar3;
        this.f6682i = aVar4;
        this.f6678e = lVar;
        this.f6676c = aVar5;
        this.f6677d = aVar6;
    }

    @Override // d.b.a.w.n.a.f
    @g0
    public c d() {
        return this.f6675b;
    }

    void c() {
        this.f6675b.a();
        if (this.w) {
            a(false);
        } else if (this.f6674a.isEmpty()) {
            throw new IllegalStateException("Received an exception without any callbacks to notify");
        } else if (!this.s) {
            this.s = true;
            this.f6678e.a(this, this.f6683j, null);
            for (h hVar : this.f6674a) {
                if (!d(hVar)) {
                    hVar.a(this.r);
                }
            }
            a(false);
        } else {
            throw new IllegalStateException("Already failed once");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(h hVar) {
        l.b();
        this.f6675b.a();
        if (this.q) {
            hVar.a(this.u, this.p);
        } else if (this.s) {
            hVar.a(this.r);
        } else {
            this.f6674a.add(hVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(h hVar) {
        l.b();
        this.f6675b.a();
        if (this.q || this.s) {
            c(hVar);
            return;
        }
        this.f6674a.remove(hVar);
        if (this.f6674a.isEmpty()) {
            a();
        }
    }

    void a() {
        if (!this.s && !this.q && !this.w) {
            this.w = true;
            this.v.a();
            this.f6678e.a(this, this.f6683j);
        }
    }

    void b() {
        this.f6675b.a();
        if (this.w) {
            this.f6678e.a(this, this.f6683j);
            a(false);
            return;
        }
        throw new IllegalStateException("Not cancelled");
    }

    private void a(boolean z2) {
        l.b();
        this.f6674a.clear();
        this.f6683j = null;
        this.u = null;
        this.o = null;
        List<h> list = this.t;
        if (list != null) {
            list.clear();
        }
        this.s = false;
        this.w = false;
        this.q = false;
        this.v.a(z2);
        this.v = null;
        this.r = null;
        this.p = null;
        this.f6676c.a(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // d.b.a.q.p.g.b
    public void a(u<R> uVar, d.b.a.q.a aVar) {
        this.o = uVar;
        this.p = aVar;
        y.obtainMessage(1, this).sendToTarget();
    }

    @Override // d.b.a.q.p.g.b
    public void a(p pVar) {
        this.r = pVar;
        y.obtainMessage(2, this).sendToTarget();
    }

    @Override // d.b.a.q.p.g.b
    public void a(g<?> gVar) {
        h().execute(gVar);
    }
}
