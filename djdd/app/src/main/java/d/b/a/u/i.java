package d.b.a.u;

import a.b.a.g0;
import a.b.a.h0;
import a.b.v.l.p;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Log;
import d.b.a.e;
import d.b.a.q.p.j;
import d.b.a.q.p.u;
import d.b.a.u.k.m;
import d.b.a.u.k.n;
import d.b.a.u.l.g;
import d.b.a.w.f;
import d.b.a.w.l;
import d.b.a.w.n.a;
import d.b.a.w.n.c;

/* compiled from: SingleRequest.java */
/* loaded from: classes.dex */
public final class i<R> implements c, m, h, a.f {
    private static final String B = "Glide";

    /* renamed from: a  reason: collision with root package name */
    private boolean f7169a;
    @h0

    /* renamed from: b  reason: collision with root package name */
    private final String f7170b;

    /* renamed from: c  reason: collision with root package name */
    private final c f7171c;
    @h0

    /* renamed from: d  reason: collision with root package name */
    private f<R> f7172d;

    /* renamed from: e  reason: collision with root package name */
    private d f7173e;

    /* renamed from: f  reason: collision with root package name */
    private Context f7174f;

    /* renamed from: g  reason: collision with root package name */
    private e f7175g;
    @h0

    /* renamed from: h  reason: collision with root package name */
    private Object f7176h;

    /* renamed from: i  reason: collision with root package name */
    private Class<R> f7177i;

    /* renamed from: j  reason: collision with root package name */
    private g f7178j;

    /* renamed from: k  reason: collision with root package name */
    private int f7179k;
    private int l;
    private d.b.a.i m;
    private n<R> n;
    private f<R> o;
    private j p;
    private g<? super R> q;
    private u<R> r;
    private j.d s;
    private long t;
    private b u;
    private Drawable v;
    private Drawable w;
    private Drawable x;
    private int y;
    private int z;
    private static final p.a<i<?>> C = d.b.a.w.n.a.a(150, new a());
    private static final String A = "Request";
    private static final boolean D = Log.isLoggable(A, 2);

    /* compiled from: SingleRequest.java */
    /* loaded from: classes.dex */
    class a implements a.d<i<?>> {
        a() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // d.b.a.w.n.a.d
        public i<?> a() {
            return new i<>();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SingleRequest.java */
    /* loaded from: classes.dex */
    public enum b {
        PENDING,
        RUNNING,
        WAITING_FOR_SIZE,
        COMPLETE,
        FAILED,
        CANCELLED,
        CLEARED,
        PAUSED
    }

    i() {
        this.f7170b = D ? String.valueOf(super.hashCode()) : null;
        this.f7171c = c.b();
    }

    private void a(Context context, e eVar, Object obj, Class<R> cls, g gVar, int i2, int i3, d.b.a.i iVar, n<R> nVar, f<R> fVar, f<R> fVar2, d dVar, j jVar, g<? super R> gVar2) {
        this.f7174f = context;
        this.f7175g = eVar;
        this.f7176h = obj;
        this.f7177i = cls;
        this.f7178j = gVar;
        this.f7179k = i2;
        this.l = i3;
        this.m = iVar;
        this.n = nVar;
        this.f7172d = fVar;
        this.o = fVar2;
        this.f7173e = dVar;
        this.p = jVar;
        this.q = gVar2;
        this.u = b.PENDING;
    }

    public static <R> i<R> b(Context context, e eVar, Object obj, Class<R> cls, g gVar, int i2, int i3, d.b.a.i iVar, n<R> nVar, f<R> fVar, f<R> fVar2, d dVar, j jVar, g<? super R> gVar2) {
        i<R> iVar2 = (i<R>) C.a();
        if (iVar2 == null) {
            iVar2 = new i<>();
        }
        iVar2.a(context, eVar, obj, cls, gVar, i2, i3, iVar, nVar, fVar, fVar2, dVar, jVar, gVar2);
        return iVar2;
    }

    private void i() {
        if (this.f7169a) {
            throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
        }
    }

    private boolean j() {
        d dVar = this.f7173e;
        return dVar == null || dVar.f(this);
    }

    private boolean k() {
        d dVar = this.f7173e;
        return dVar == null || dVar.c(this);
    }

    private boolean l() {
        d dVar = this.f7173e;
        return dVar == null || dVar.d(this);
    }

    private Drawable m() {
        if (this.v == null) {
            this.v = this.f7178j.k();
            if (this.v == null && this.f7178j.j() > 0) {
                this.v = a(this.f7178j.j());
            }
        }
        return this.v;
    }

    private Drawable n() {
        if (this.x == null) {
            this.x = this.f7178j.l();
            if (this.x == null && this.f7178j.m() > 0) {
                this.x = a(this.f7178j.m());
            }
        }
        return this.x;
    }

    private Drawable o() {
        if (this.w == null) {
            this.w = this.f7178j.r();
            if (this.w == null && this.f7178j.s() > 0) {
                this.w = a(this.f7178j.s());
            }
        }
        return this.w;
    }

    private boolean p() {
        d dVar = this.f7173e;
        return dVar == null || !dVar.b();
    }

    private void q() {
        d dVar = this.f7173e;
        if (dVar != null) {
            dVar.b(this);
        }
    }

    private void r() {
        d dVar = this.f7173e;
        if (dVar != null) {
            dVar.e(this);
        }
    }

    private void s() {
        if (k()) {
            Drawable drawable = null;
            if (this.f7176h == null) {
                drawable = n();
            }
            if (drawable == null) {
                drawable = m();
            }
            if (drawable == null) {
                drawable = o();
            }
            this.n.a(drawable);
        }
    }

    @Override // d.b.a.u.c
    public boolean c() {
        return this.u == b.PAUSED;
    }

    @Override // d.b.a.u.c
    public void clear() {
        l.b();
        i();
        this.f7171c.a();
        if (this.u != b.CLEARED) {
            b();
            u<R> uVar = this.r;
            if (uVar != null) {
                a((u<?>) uVar);
            }
            if (j()) {
                this.n.c(o());
            }
            this.u = b.CLEARED;
        }
    }

    @Override // d.b.a.w.n.a.f
    @g0
    public c d() {
        return this.f7171c;
    }

    @Override // d.b.a.u.c
    public boolean e() {
        return h();
    }

    @Override // d.b.a.u.c
    public boolean f() {
        return this.u == b.FAILED;
    }

    @Override // d.b.a.u.c
    public void g() {
        i();
        this.f7171c.a();
        this.t = f.a();
        if (this.f7176h == null) {
            if (l.b(this.f7179k, this.l)) {
                this.y = this.f7179k;
                this.z = this.l;
            }
            a(new d.b.a.q.p.p("Received null model"), n() == null ? 5 : 3);
            return;
        }
        b bVar = this.u;
        if (bVar == b.RUNNING) {
            throw new IllegalArgumentException("Cannot restart a running request");
        } else if (bVar == b.COMPLETE) {
            a((u<?>) this.r, d.b.a.q.a.MEMORY_CACHE);
        } else {
            this.u = b.WAITING_FOR_SIZE;
            if (l.b(this.f7179k, this.l)) {
                a(this.f7179k, this.l);
            } else {
                this.n.b(this);
            }
            b bVar2 = this.u;
            if ((bVar2 == b.RUNNING || bVar2 == b.WAITING_FOR_SIZE) && k()) {
                this.n.b(o());
            }
            if (D) {
                a("finished run method in " + f.a(this.t));
            }
        }
    }

    @Override // d.b.a.u.c
    public boolean h() {
        return this.u == b.COMPLETE;
    }

    @Override // d.b.a.u.c
    public boolean isCancelled() {
        b bVar = this.u;
        return bVar == b.CANCELLED || bVar == b.CLEARED;
    }

    @Override // d.b.a.u.c
    public boolean isRunning() {
        b bVar = this.u;
        return bVar == b.RUNNING || bVar == b.WAITING_FOR_SIZE;
    }

    @Override // d.b.a.u.c
    public void pause() {
        clear();
        this.u = b.PAUSED;
    }

    void b() {
        i();
        this.f7171c.a();
        this.n.a((m) this);
        this.u = b.CANCELLED;
        j.d dVar = this.s;
        if (dVar != null) {
            dVar.a();
            this.s = null;
        }
    }

    @Override // d.b.a.u.c
    public void a() {
        i();
        this.f7174f = null;
        this.f7175g = null;
        this.f7176h = null;
        this.f7177i = null;
        this.f7178j = null;
        this.f7179k = -1;
        this.l = -1;
        this.n = null;
        this.o = null;
        this.f7172d = null;
        this.f7173e = null;
        this.q = null;
        this.s = null;
        this.v = null;
        this.w = null;
        this.x = null;
        this.y = -1;
        this.z = -1;
        C.a(this);
    }

    private void a(u<?> uVar) {
        this.p.b(uVar);
        this.r = null;
    }

    private Drawable a(@a.b.a.p int i2) {
        return d.b.a.q.r.e.a.a(this.f7175g, i2, this.f7178j.x() != null ? this.f7178j.x() : this.f7174f.getTheme());
    }

    @Override // d.b.a.u.k.m
    public void a(int i2, int i3) {
        this.f7171c.a();
        if (D) {
            a("Got onSizeReady in " + f.a(this.t));
        }
        if (this.u == b.WAITING_FOR_SIZE) {
            this.u = b.RUNNING;
            float w = this.f7178j.w();
            this.y = a(i2, w);
            this.z = a(i3, w);
            if (D) {
                a("finished setup for calling load in " + f.a(this.t));
            }
            this.s = this.p.a(this.f7175g, this.f7176h, this.f7178j.v(), this.y, this.z, this.f7178j.u(), this.f7177i, this.m, this.f7178j.i(), this.f7178j.y(), this.f7178j.J(), this.f7178j.G(), this.f7178j.o(), this.f7178j.E(), this.f7178j.A(), this.f7178j.z(), this.f7178j.n(), this);
            if (this.u != b.RUNNING) {
                this.s = null;
            }
            if (D) {
                a("finished onSizeReady in " + f.a(this.t));
            }
        }
    }

    private static int a(int i2, float f2) {
        return i2 == Integer.MIN_VALUE ? i2 : Math.round(f2 * i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // d.b.a.u.h
    public void a(u<?> uVar, d.b.a.q.a aVar) {
        this.f7171c.a();
        this.s = null;
        if (uVar == null) {
            a(new d.b.a.q.p.p("Expected to receive a Resource<R> with an object of " + this.f7177i + " inside, but instead got null."));
            return;
        }
        Object obj = uVar.get();
        if (obj == null || !this.f7177i.isAssignableFrom(obj.getClass())) {
            a(uVar);
            StringBuilder sb = new StringBuilder();
            sb.append("Expected to receive an object of ");
            sb.append(this.f7177i);
            sb.append(" but instead got ");
            String str = "";
            sb.append(obj != null ? obj.getClass() : str);
            sb.append("{");
            sb.append(obj);
            sb.append("} inside Resource{");
            sb.append(uVar);
            sb.append("}.");
            String str2 = str;
            if (obj == null) {
                str2 = " To indicate failure return a null Resource object, rather than a Resource object containing null data.";
            }
            sb.append(str2);
            a(new d.b.a.q.p.p(sb.toString()));
        } else if (!l()) {
            a(uVar);
            this.u = b.COMPLETE;
        } else {
            a(uVar, obj, aVar);
        }
    }

    /* JADX WARN: Finally extract failed */
    private void a(u<R> uVar, R r, d.b.a.q.a aVar) {
        boolean p = p();
        this.u = b.COMPLETE;
        this.r = uVar;
        if (this.f7175g.d() <= 3) {
            Log.d(B, "Finished loading " + r.getClass().getSimpleName() + " from " + aVar + " for " + this.f7176h + " with size [" + this.y + "x" + this.z + "] in " + f.a(this.t) + " ms");
        }
        this.f7169a = true;
        try {
            if ((this.o == null || !this.o.a(r, this.f7176h, this.n, aVar, p)) && (this.f7172d == null || !this.f7172d.a(r, this.f7176h, this.n, aVar, p))) {
                this.n.a(r, this.q.a(aVar, p));
            }
            this.f7169a = false;
            r();
        } catch (Throwable th) {
            this.f7169a = false;
            throw th;
        }
    }

    @Override // d.b.a.u.h
    public void a(d.b.a.q.p.p pVar) {
        a(pVar, 5);
    }

    /* JADX WARN: Finally extract failed */
    private void a(d.b.a.q.p.p pVar, int i2) {
        this.f7171c.a();
        int d2 = this.f7175g.d();
        if (d2 <= i2) {
            Log.w(B, "Load failed for " + this.f7176h + " with size [" + this.y + "x" + this.z + "]", pVar);
            if (d2 <= 4) {
                pVar.a(B);
            }
        }
        this.s = null;
        this.u = b.FAILED;
        this.f7169a = true;
        try {
            if ((this.o == null || !this.o.a(pVar, this.f7176h, this.n, p())) && (this.f7172d == null || !this.f7172d.a(pVar, this.f7176h, this.n, p()))) {
                s();
            }
            this.f7169a = false;
            q();
        } catch (Throwable th) {
            this.f7169a = false;
            throw th;
        }
    }

    @Override // d.b.a.u.c
    public boolean a(c cVar) {
        if (!(cVar instanceof i)) {
            return false;
        }
        i iVar = (i) cVar;
        if (this.f7179k != iVar.f7179k || this.l != iVar.l || !l.a(this.f7176h, iVar.f7176h) || !this.f7177i.equals(iVar.f7177i) || !this.f7178j.equals(iVar.f7178j) || this.m != iVar.m) {
            return false;
        }
        f<R> fVar = this.o;
        f<R> fVar2 = iVar.o;
        if (fVar != null) {
            if (fVar2 == null) {
                return false;
            }
        } else if (fVar2 != null) {
            return false;
        }
        return true;
    }

    private void a(String str) {
        Log.v(A, str + " this: " + this.f7170b);
    }
}
