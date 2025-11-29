package g.k0.h;

import g.e;
import g.g0;
import g.k;
import g.k0.h.f;
import g.k0.i.c;
import g.k0.k.b;
import g.k0.k.n;
import g.r;
import g.w;
import g.z;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.util.List;

/* compiled from: StreamAllocation.java */
/* loaded from: classes.dex */
public final class g {
    static final /* synthetic */ boolean o = false;

    /* renamed from: a  reason: collision with root package name */
    public final g.a f11994a;

    /* renamed from: b  reason: collision with root package name */
    private f.a f11995b;

    /* renamed from: c  reason: collision with root package name */
    private g0 f11996c;

    /* renamed from: d  reason: collision with root package name */
    private final k f11997d;

    /* renamed from: e  reason: collision with root package name */
    public final e f11998e;

    /* renamed from: f  reason: collision with root package name */
    public final r f11999f;

    /* renamed from: g  reason: collision with root package name */
    private final Object f12000g;

    /* renamed from: h  reason: collision with root package name */
    private final f f12001h;

    /* renamed from: i  reason: collision with root package name */
    private int f12002i;

    /* renamed from: j  reason: collision with root package name */
    private c f12003j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f12004k;
    private boolean l;
    private boolean m;
    private c n;

    /* compiled from: StreamAllocation.java */
    /* loaded from: classes.dex */
    public static final class a extends WeakReference<g> {

        /* renamed from: a  reason: collision with root package name */
        public final Object f12005a;

        a(g gVar, Object obj) {
            super(gVar);
            this.f12005a = obj;
        }
    }

    public g(k kVar, g.a aVar, e eVar, r rVar, Object obj) {
        this.f11997d = kVar;
        this.f11994a = aVar;
        this.f11998e = eVar;
        this.f11999f = rVar;
        this.f12001h = new f(aVar, i(), eVar, rVar);
        this.f12000g = obj;
    }

    private Socket h() {
        c cVar = this.f12003j;
        if (cVar == null || !cVar.f11977j) {
            return null;
        }
        return a(false, false, true);
    }

    private d i() {
        return g.k0.a.instance.a(this.f11997d);
    }

    public c a(z zVar, w.a aVar, boolean z) {
        try {
            c a2 = a(aVar.d(), aVar.a(), aVar.b(), zVar.s(), zVar.y(), z).a(zVar, aVar, this);
            synchronized (this.f11997d) {
                this.n = a2;
            }
            return a2;
        } catch (IOException e2) {
            throw new e(e2);
        }
    }

    public c b() {
        c cVar;
        synchronized (this.f11997d) {
            cVar = this.n;
        }
        return cVar;
    }

    public synchronized c c() {
        return this.f12003j;
    }

    public boolean d() {
        f.a aVar;
        return this.f11996c != null || ((aVar = this.f11995b) != null && aVar.b()) || this.f12001h.a();
    }

    public void e() {
        c cVar;
        Socket a2;
        synchronized (this.f11997d) {
            cVar = this.f12003j;
            a2 = a(true, false, false);
            if (this.f12003j != null) {
                cVar = null;
            }
        }
        g.k0.c.a(a2);
        if (cVar != null) {
            this.f11999f.b(this.f11998e, cVar);
        }
    }

    public void f() {
        c cVar;
        Socket a2;
        synchronized (this.f11997d) {
            cVar = this.f12003j;
            a2 = a(false, true, false);
            if (this.f12003j != null) {
                cVar = null;
            }
        }
        g.k0.c.a(a2);
        if (cVar != null) {
            g.k0.a.instance.a(this.f11998e, (IOException) null);
            this.f11999f.b(this.f11998e, cVar);
            this.f11999f.a(this.f11998e);
        }
    }

    public g0 g() {
        return this.f11996c;
    }

    public String toString() {
        c c2 = c();
        return c2 != null ? c2.toString() : this.f11994a.toString();
    }

    private void b(c cVar) {
        int size = cVar.m.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (cVar.m.get(i2).get() == this) {
                cVar.m.remove(i2);
                return;
            }
        }
        throw new IllegalStateException();
    }

    private c a(int i2, int i3, int i4, int i5, boolean z, boolean z2) throws IOException {
        while (true) {
            c a2 = a(i2, i3, i4, i5, z);
            synchronized (this.f11997d) {
                if (a2.f11978k == 0) {
                    return a2;
                }
                if (a2.a(z2)) {
                    return a2;
                }
                e();
            }
        }
    }

    private c a(int i2, int i3, int i4, int i5, boolean z) throws IOException {
        Socket h2;
        Socket socket;
        c cVar;
        c cVar2;
        g0 g0Var;
        c cVar3;
        boolean z2;
        boolean z3;
        f.a aVar;
        synchronized (this.f11997d) {
            if (this.l) {
                throw new IllegalStateException("released");
            } else if (this.n != null) {
                throw new IllegalStateException("codec != null");
            } else if (!this.m) {
                c cVar4 = this.f12003j;
                h2 = h();
                socket = null;
                if (this.f12003j != null) {
                    cVar2 = this.f12003j;
                    cVar = null;
                } else {
                    cVar = cVar4;
                    cVar2 = null;
                }
                if (!this.f12004k) {
                    cVar = null;
                }
                if (cVar2 == null) {
                    g.k0.a.instance.a(this.f11997d, this.f11994a, this, null);
                    if (this.f12003j != null) {
                        cVar3 = this.f12003j;
                        g0Var = null;
                        z2 = true;
                    } else {
                        g0Var = this.f11996c;
                        cVar3 = cVar2;
                    }
                } else {
                    cVar3 = cVar2;
                    g0Var = null;
                }
                z2 = false;
            } else {
                throw new IOException("Canceled");
            }
        }
        g.k0.c.a(h2);
        if (cVar != null) {
            this.f11999f.b(this.f11998e, cVar);
        }
        if (z2) {
            this.f11999f.a(this.f11998e, cVar3);
        }
        if (cVar3 != null) {
            this.f11996c = this.f12003j.b();
            return cVar3;
        }
        if (g0Var != null || ((aVar = this.f11995b) != null && aVar.b())) {
            z3 = false;
        } else {
            this.f11995b = this.f12001h.b();
            z3 = true;
        }
        synchronized (this.f11997d) {
            if (!this.m) {
                if (z3) {
                    List<g0> a2 = this.f11995b.a();
                    int size = a2.size();
                    int i6 = 0;
                    while (true) {
                        if (i6 >= size) {
                            break;
                        }
                        g0 g0Var2 = a2.get(i6);
                        g.k0.a.instance.a(this.f11997d, this.f11994a, this, g0Var2);
                        if (this.f12003j != null) {
                            cVar3 = this.f12003j;
                            this.f11996c = g0Var2;
                            z2 = true;
                            break;
                        }
                        i6++;
                    }
                }
                if (!z2) {
                    if (g0Var == null) {
                        g0Var = this.f11995b.c();
                    }
                    this.f11996c = g0Var;
                    this.f12002i = 0;
                    cVar3 = new c(this.f11997d, g0Var);
                    a(cVar3, false);
                }
            } else {
                throw new IOException("Canceled");
            }
        }
        if (z2) {
            this.f11999f.a(this.f11998e, cVar3);
            return cVar3;
        }
        cVar3.a(i2, i3, i4, i5, z, this.f11998e, this.f11999f);
        i().a(cVar3.b());
        synchronized (this.f11997d) {
            this.f12004k = true;
            g.k0.a.instance.b(this.f11997d, cVar3);
            if (cVar3.f()) {
                socket = g.k0.a.instance.a(this.f11997d, this.f11994a, this);
                cVar3 = this.f12003j;
            }
        }
        g.k0.c.a(socket);
        this.f11999f.a(this.f11998e, cVar3);
        return cVar3;
    }

    public void a(boolean z, c cVar, long j2, IOException iOException) {
        c cVar2;
        Socket a2;
        boolean z2;
        this.f11999f.b(this.f11998e, j2);
        synchronized (this.f11997d) {
            if (cVar != null) {
                if (cVar == this.n) {
                    if (!z) {
                        this.f12003j.f11978k++;
                    }
                    cVar2 = this.f12003j;
                    a2 = a(z, false, true);
                    if (this.f12003j != null) {
                        cVar2 = null;
                    }
                    z2 = this.l;
                }
            }
            throw new IllegalStateException("expected " + this.n + " but was " + cVar);
        }
        g.k0.c.a(a2);
        if (cVar2 != null) {
            this.f11999f.b(this.f11998e, cVar2);
        }
        if (iOException != null) {
            this.f11999f.a(this.f11998e, g.k0.a.instance.a(this.f11998e, iOException));
        } else if (z2) {
            g.k0.a.instance.a(this.f11998e, (IOException) null);
            this.f11999f.a(this.f11998e);
        }
    }

    private Socket a(boolean z, boolean z2, boolean z3) {
        Socket socket;
        if (z3) {
            this.n = null;
        }
        if (z2) {
            this.l = true;
        }
        c cVar = this.f12003j;
        if (cVar != null) {
            if (z) {
                cVar.f11977j = true;
            }
            if (this.n == null && (this.l || this.f12003j.f11977j)) {
                b(this.f12003j);
                if (this.f12003j.m.isEmpty()) {
                    this.f12003j.n = System.nanoTime();
                    if (g.k0.a.instance.a(this.f11997d, this.f12003j)) {
                        socket = this.f12003j.d();
                        this.f12003j = null;
                        return socket;
                    }
                }
                socket = null;
                this.f12003j = null;
                return socket;
            }
        }
        return null;
    }

    public void a() {
        c cVar;
        c cVar2;
        synchronized (this.f11997d) {
            this.m = true;
            cVar = this.n;
            cVar2 = this.f12003j;
        }
        if (cVar != null) {
            cVar.cancel();
        } else if (cVar2 != null) {
            cVar2.e();
        }
    }

    public void a(IOException iOException) {
        boolean z;
        c cVar;
        Socket a2;
        synchronized (this.f11997d) {
            if (iOException instanceof n) {
                b bVar = ((n) iOException).f12235a;
                if (bVar == b.REFUSED_STREAM) {
                    this.f12002i++;
                    if (this.f12002i > 1) {
                        this.f11996c = null;
                        z = true;
                    }
                    z = false;
                } else {
                    if (bVar != b.CANCEL) {
                        this.f11996c = null;
                        z = true;
                    }
                    z = false;
                }
            } else {
                if (this.f12003j != null && (!this.f12003j.f() || (iOException instanceof g.k0.k.a))) {
                    if (this.f12003j.f11978k == 0) {
                        if (!(this.f11996c == null || iOException == null)) {
                            this.f12001h.a(this.f11996c, iOException);
                        }
                        this.f11996c = null;
                    }
                    z = true;
                }
                z = false;
            }
            cVar = this.f12003j;
            a2 = a(z, false, true);
            if (this.f12003j != null || !this.f12004k) {
                cVar = null;
            }
        }
        g.k0.c.a(a2);
        if (cVar != null) {
            this.f11999f.b(this.f11998e, cVar);
        }
    }

    public void a(c cVar, boolean z) {
        if (this.f12003j == null) {
            this.f12003j = cVar;
            this.f12004k = z;
            cVar.m.add(new a(this, this.f12000g));
            return;
        }
        throw new IllegalStateException();
    }

    public Socket a(c cVar) {
        if (this.n == null && this.f12003j.m.size() == 1) {
            Socket a2 = a(true, false, false);
            this.f12003j = cVar;
            cVar.m.add(this.f12003j.m.get(0));
            return a2;
        }
        throw new IllegalStateException();
    }
}
