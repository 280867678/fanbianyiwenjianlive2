package e.j.a.a.m0.u;

import android.support.annotation.Nullable;
import e.j.a.a.m0.m;
import e.j.a.a.m0.o;
import e.j.a.a.m0.p;
import e.j.a.a.m0.u.e;
import e.j.a.a.w0.i0;
import e.j.a.a.w0.o;
import e.j.a.a.w0.v;

/* compiled from: XingSeeker.java */
/* loaded from: classes.dex */
public final class g implements e.a {

    /* renamed from: a  reason: collision with root package name */
    public final long f9340a;

    /* renamed from: b  reason: collision with root package name */
    public final int f9341b;

    /* renamed from: c  reason: collision with root package name */
    public final long f9342c;

    /* renamed from: d  reason: collision with root package name */
    public final long f9343d;

    /* renamed from: e  reason: collision with root package name */
    public final long f9344e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    public final long[] f9345f;

    public g(long j, int i2, long j2) {
        this(j, i2, j2, -1L, null);
    }

    @Nullable
    public static g a(long j, long j2, m mVar, v vVar) {
        int y;
        int i2 = mVar.f9238g;
        int i3 = mVar.f9235d;
        int i4 = vVar.i();
        if ((i4 & 1) != 1 || (y = vVar.y()) == 0) {
            return null;
        }
        long c2 = i0.c(y, i2 * 1000000, i3);
        if ((i4 & 6) != 6) {
            return new g(j2, mVar.f9234c, c2);
        }
        long y2 = vVar.y();
        long[] jArr = new long[100];
        for (int i5 = 0; i5 < 100; i5++) {
            jArr[i5] = vVar.u();
        }
        if (j != -1) {
            long j3 = j2 + y2;
            if (j != j3) {
                o.d("XingSeeker", "XING data size mismatch: " + j + ", " + j3);
            }
        }
        return new g(j2, mVar.f9234c, c2, y2, jArr);
    }

    @Override // e.j.a.a.m0.o
    public boolean b() {
        return this.f9345f != null;
    }

    @Override // e.j.a.a.m0.o
    public long c() {
        return this.f9342c;
    }

    public g(long j, int i2, long j2, long j3, @Nullable long[] jArr) {
        this.f9340a = j;
        this.f9341b = i2;
        this.f9342c = j2;
        this.f9345f = jArr;
        this.f9343d = j3;
        this.f9344e = j3 != -1 ? j + j3 : -1L;
    }

    @Override // e.j.a.a.m0.o
    public o.a b(long j) {
        long[] jArr;
        if (!b()) {
            return new o.a(new p(0L, this.f9340a + this.f9341b));
        }
        long b2 = i0.b(j, 0L, this.f9342c);
        double d2 = b2;
        Double.isNaN(d2);
        double d3 = this.f9342c;
        Double.isNaN(d3);
        double d4 = (d2 * 100.0d) / d3;
        double d5 = 0.0d;
        if (d4 > 0.0d) {
            if (d4 >= 100.0d) {
                d5 = 256.0d;
            } else {
                int i2 = (int) d4;
                long[] jArr2 = this.f9345f;
                e.j.a.a.w0.e.a(jArr2);
                double d6 = jArr2[i2];
                double d7 = i2 == 99 ? 256.0d : jArr[i2 + 1];
                double d8 = i2;
                Double.isNaN(d8);
                Double.isNaN(d6);
                Double.isNaN(d6);
                d5 = d6 + ((d4 - d8) * (d7 - d6));
            }
        }
        double d9 = this.f9343d;
        Double.isNaN(d9);
        return new o.a(new p(b2, this.f9340a + i0.b(Math.round((d5 / 256.0d) * d9), this.f9341b, this.f9343d - 1)));
    }

    @Override // e.j.a.a.m0.u.e.a
    public long a(long j) {
        double d2;
        long j2 = j - this.f9340a;
        if (!b() || j2 <= this.f9341b) {
            return 0L;
        }
        long[] jArr = this.f9345f;
        e.j.a.a.w0.e.a(jArr);
        long[] jArr2 = jArr;
        double d3 = j2;
        Double.isNaN(d3);
        double d4 = this.f9343d;
        Double.isNaN(d4);
        double d5 = (d3 * 256.0d) / d4;
        int b2 = i0.b(jArr2, (long) d5, true, true);
        long a2 = a(b2);
        long j3 = jArr2[b2];
        int i2 = b2 + 1;
        long a3 = a(i2);
        long j4 = b2 == 99 ? 256L : jArr2[i2];
        if (j3 == j4) {
            d2 = 0.0d;
        } else {
            double d6 = j3;
            Double.isNaN(d6);
            double d7 = j4 - j3;
            Double.isNaN(d7);
            d2 = (d5 - d6) / d7;
        }
        double d8 = a3 - a2;
        Double.isNaN(d8);
        return a2 + Math.round(d2 * d8);
    }

    @Override // e.j.a.a.m0.u.e.a
    public long a() {
        return this.f9344e;
    }

    public final long a(int i2) {
        return (this.f9342c * i2) / 100;
    }
}
