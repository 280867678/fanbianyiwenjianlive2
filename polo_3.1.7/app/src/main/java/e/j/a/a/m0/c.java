package e.j.a.a.m0;

import e.j.a.a.m0.o;
import e.j.a.a.w0.i0;

/* compiled from: ConstantBitrateSeekMap.java */
/* loaded from: classes.dex */
public class c implements o {

    /* renamed from: a  reason: collision with root package name */
    public final long f9204a;

    /* renamed from: b  reason: collision with root package name */
    public final long f9205b;

    /* renamed from: c  reason: collision with root package name */
    public final int f9206c;

    /* renamed from: d  reason: collision with root package name */
    public final long f9207d;

    /* renamed from: e  reason: collision with root package name */
    public final int f9208e;

    /* renamed from: f  reason: collision with root package name */
    public final long f9209f;

    public c(long j, long j2, int i2, int i3) {
        this.f9204a = j;
        this.f9205b = j2;
        this.f9206c = i3 == -1 ? 1 : i3;
        this.f9208e = i2;
        if (j == -1) {
            this.f9207d = -1L;
            this.f9209f = -9223372036854775807L;
            return;
        }
        this.f9207d = j - j2;
        this.f9209f = a(j, j2, i2);
    }

    public static long a(long j, long j2, int i2) {
        return ((Math.max(0L, j - j2) * 8) * 1000000) / i2;
    }

    @Override // e.j.a.a.m0.o
    public boolean b() {
        return this.f9207d != -1;
    }

    @Override // e.j.a.a.m0.o
    public long c() {
        return this.f9209f;
    }

    public long d(long j) {
        return a(j, this.f9205b, this.f9208e);
    }

    @Override // e.j.a.a.m0.o
    public o.a b(long j) {
        if (this.f9207d == -1) {
            return new o.a(new p(0L, this.f9205b));
        }
        long c2 = c(j);
        long d2 = d(c2);
        p pVar = new p(d2, c2);
        if (d2 < j) {
            int i2 = this.f9206c;
            if (i2 + c2 < this.f9204a) {
                long j2 = c2 + i2;
                return new o.a(pVar, new p(d(j2), j2));
            }
        }
        return new o.a(pVar);
    }

    public final long c(long j) {
        int i2 = this.f9206c;
        return this.f9205b + i0.b((((j * this.f9208e) / 8000000) / i2) * i2, 0L, this.f9207d - i2);
    }
}
