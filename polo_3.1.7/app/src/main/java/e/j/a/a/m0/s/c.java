package e.j.a.a.m0.s;

import e.j.a.a.m0.g;
import e.j.a.a.m0.h;
import e.j.a.a.m0.i;
import e.j.a.a.m0.n;
import e.j.a.a.m0.o;
import e.j.a.a.w0.i0;
import e.j.a.a.w0.v;
import java.io.IOException;

/* compiled from: FlvExtractor.java */
/* loaded from: classes.dex */
public final class c implements g {
    public static final int p = i0.b("FLV");

    /* renamed from: f  reason: collision with root package name */
    public i f9271f;

    /* renamed from: i  reason: collision with root package name */
    public int f9274i;
    public int j;
    public int k;
    public long l;
    public boolean m;
    public b n;
    public e o;

    /* renamed from: a  reason: collision with root package name */
    public final v f9266a = new v(4);

    /* renamed from: b  reason: collision with root package name */
    public final v f9267b = new v(9);

    /* renamed from: c  reason: collision with root package name */
    public final v f9268c = new v(11);

    /* renamed from: d  reason: collision with root package name */
    public final v f9269d = new v();

    /* renamed from: e  reason: collision with root package name */
    public final d f9270e = new d();

    /* renamed from: g  reason: collision with root package name */
    public int f9272g = 1;

    /* renamed from: h  reason: collision with root package name */
    public long f9273h = -9223372036854775807L;

    static {
        a aVar = a.f9261a;
    }

    public static /* synthetic */ g[] b() {
        return new g[]{new c()};
    }

    @Override // e.j.a.a.m0.g
    public boolean a(h hVar) throws IOException, InterruptedException {
        hVar.a(this.f9266a.f10906a, 0, 3);
        this.f9266a.e(0);
        if (this.f9266a.x() != p) {
            return false;
        }
        hVar.a(this.f9266a.f10906a, 0, 2);
        this.f9266a.e(0);
        if ((this.f9266a.A() & 250) != 0) {
            return false;
        }
        hVar.a(this.f9266a.f10906a, 0, 4);
        this.f9266a.e(0);
        int i2 = this.f9266a.i();
        hVar.c();
        hVar.a(i2);
        hVar.a(this.f9266a.f10906a, 0, 4);
        this.f9266a.e(0);
        return this.f9266a.i() == 0;
    }

    public final boolean c(h hVar) throws IOException, InterruptedException {
        boolean z = false;
        if (!hVar.a(this.f9267b.f10906a, 0, 9, true)) {
            return false;
        }
        this.f9267b.e(0);
        this.f9267b.f(4);
        int u = this.f9267b.u();
        boolean z2 = (u & 4) != 0;
        if ((u & 1) != 0) {
            z = true;
        }
        if (z2 && this.n == null) {
            this.n = new b(this.f9271f.a(8, 1));
        }
        if (z && this.o == null) {
            this.o = new e(this.f9271f.a(9, 2));
        }
        this.f9271f.a();
        this.f9274i = (this.f9267b.i() - 9) + 4;
        this.f9272g = 2;
        return true;
    }

    public final boolean d(h hVar) throws IOException, InterruptedException {
        boolean z = true;
        if (this.j == 8 && this.n != null) {
            a();
            this.n.a(b(hVar), this.f9273h + this.l);
        } else if (this.j == 9 && this.o != null) {
            a();
            this.o.a(b(hVar), this.f9273h + this.l);
        } else if (this.j != 18 || this.m) {
            hVar.c(this.k);
            z = false;
        } else {
            this.f9270e.a(b(hVar), this.l);
            long a2 = this.f9270e.a();
            if (a2 != -9223372036854775807L) {
                this.f9271f.a(new o.b(a2));
                this.m = true;
            }
        }
        this.f9274i = 4;
        this.f9272g = 2;
        return z;
    }

    public final boolean e(h hVar) throws IOException, InterruptedException {
        if (!hVar.a(this.f9268c.f10906a, 0, 11, true)) {
            return false;
        }
        this.f9268c.e(0);
        this.j = this.f9268c.u();
        this.k = this.f9268c.x();
        this.l = this.f9268c.x();
        this.l = ((this.f9268c.u() << 24) | this.l) * 1000;
        this.f9268c.f(3);
        this.f9272g = 4;
        return true;
    }

    public final void f(h hVar) throws IOException, InterruptedException {
        hVar.c(this.f9274i);
        this.f9274i = 0;
        this.f9272g = 3;
    }

    @Override // e.j.a.a.m0.g
    public void release() {
    }

    public final v b(h hVar) throws IOException, InterruptedException {
        if (this.k > this.f9269d.b()) {
            v vVar = this.f9269d;
            vVar.a(new byte[Math.max(vVar.b() * 2, this.k)], 0);
        } else {
            this.f9269d.e(0);
        }
        this.f9269d.d(this.k);
        hVar.readFully(this.f9269d.f10906a, 0, this.k);
        return this.f9269d;
    }

    @Override // e.j.a.a.m0.g
    public void a(i iVar) {
        this.f9271f = iVar;
    }

    @Override // e.j.a.a.m0.g
    public void a(long j, long j2) {
        this.f9272g = 1;
        this.f9273h = -9223372036854775807L;
        this.f9274i = 0;
    }

    @Override // e.j.a.a.m0.g
    public int a(h hVar, n nVar) throws IOException, InterruptedException {
        while (true) {
            int i2 = this.f9272g;
            if (i2 != 1) {
                if (i2 == 2) {
                    f(hVar);
                } else if (i2 != 3) {
                    if (i2 != 4) {
                        throw new IllegalStateException();
                    } else if (d(hVar)) {
                        return 0;
                    }
                } else if (!e(hVar)) {
                    return -1;
                }
            } else if (!c(hVar)) {
                return -1;
            }
        }
    }

    public final void a() {
        if (!this.m) {
            this.f9271f.a(new o.b(-9223372036854775807L));
            this.m = true;
        }
        if (this.f9273h == -9223372036854775807L) {
            this.f9273h = this.f9270e.a() == -9223372036854775807L ? -this.l : 0L;
        }
    }
}
