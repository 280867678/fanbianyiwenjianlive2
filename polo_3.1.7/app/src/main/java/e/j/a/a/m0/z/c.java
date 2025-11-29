package e.j.a.a.m0.z;

import e.j.a.a.m0.o;
import e.j.a.a.m0.p;
import e.j.a.a.w0.i0;

/* compiled from: WavHeader.java */
/* loaded from: classes.dex */
public final class c implements o {

    /* renamed from: a  reason: collision with root package name */
    public final int f9776a;

    /* renamed from: b  reason: collision with root package name */
    public final int f9777b;

    /* renamed from: c  reason: collision with root package name */
    public final int f9778c;

    /* renamed from: d  reason: collision with root package name */
    public final int f9779d;

    /* renamed from: e  reason: collision with root package name */
    public final int f9780e;

    /* renamed from: f  reason: collision with root package name */
    public final int f9781f;

    /* renamed from: g  reason: collision with root package name */
    public long f9782g;

    /* renamed from: h  reason: collision with root package name */
    public long f9783h;

    public c(int i2, int i3, int i4, int i5, int i6, int i7) {
        this.f9776a = i2;
        this.f9777b = i3;
        this.f9778c = i4;
        this.f9779d = i5;
        this.f9780e = i6;
        this.f9781f = i7;
    }

    public void a(long j, long j2) {
        this.f9782g = j;
        this.f9783h = j2;
    }

    @Override // e.j.a.a.m0.o
    public o.a b(long j) {
        int i2 = this.f9779d;
        long b2 = i0.b((((this.f9778c * j) / 1000000) / i2) * i2, 0L, this.f9783h - i2);
        long j2 = this.f9782g + b2;
        long a2 = a(j2);
        p pVar = new p(a2, j2);
        if (a2 < j) {
            long j3 = this.f9783h;
            int i3 = this.f9779d;
            if (b2 != j3 - i3) {
                long j4 = j2 + i3;
                return new o.a(pVar, new p(a(j4), j4));
            }
        }
        return new o.a(pVar);
    }

    @Override // e.j.a.a.m0.o
    public boolean b() {
        return true;
    }

    @Override // e.j.a.a.m0.o
    public long c() {
        return ((this.f9783h / this.f9779d) * 1000000) / this.f9777b;
    }

    public int d() {
        return this.f9777b * this.f9780e * this.f9776a;
    }

    public int e() {
        return this.f9779d;
    }

    public long f() {
        if (j()) {
            return this.f9782g + this.f9783h;
        }
        return -1L;
    }

    public int g() {
        return this.f9781f;
    }

    public int h() {
        return this.f9776a;
    }

    public int i() {
        return this.f9777b;
    }

    public boolean j() {
        return (this.f9782g == 0 || this.f9783h == 0) ? false : true;
    }

    public long a(long j) {
        return (Math.max(0L, j - this.f9782g) * 1000000) / this.f9778c;
    }
}
