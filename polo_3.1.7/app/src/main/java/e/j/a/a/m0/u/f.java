package e.j.a.a.m0.u;

import android.support.annotation.Nullable;
import e.j.a.a.m0.m;
import e.j.a.a.m0.o;
import e.j.a.a.m0.p;
import e.j.a.a.m0.u.e;
import e.j.a.a.w0.i0;
import e.j.a.a.w0.o;
import e.j.a.a.w0.v;

/* compiled from: VbriSeeker.java */
/* loaded from: classes.dex */
public final class f implements e.a {

    /* renamed from: a  reason: collision with root package name */
    public final long[] f9336a;

    /* renamed from: b  reason: collision with root package name */
    public final long[] f9337b;

    /* renamed from: c  reason: collision with root package name */
    public final long f9338c;

    /* renamed from: d  reason: collision with root package name */
    public final long f9339d;

    public f(long[] jArr, long[] jArr2, long j, long j2) {
        this.f9336a = jArr;
        this.f9337b = jArr2;
        this.f9338c = j;
        this.f9339d = j2;
    }

    @Nullable
    public static f a(long j, long j2, m mVar, v vVar) {
        int i2;
        vVar.f(10);
        int i3 = vVar.i();
        if (i3 <= 0) {
            return null;
        }
        int i4 = mVar.f9235d;
        long c2 = i0.c(i3, 1000000 * (i4 >= 32000 ? 1152 : 576), i4);
        int A = vVar.A();
        int A2 = vVar.A();
        int A3 = vVar.A();
        vVar.f(2);
        long j3 = j2 + mVar.f9234c;
        long[] jArr = new long[A];
        long[] jArr2 = new long[A];
        int i5 = 0;
        long j4 = j2;
        while (i5 < A) {
            jArr[i5] = (i5 * c2) / A;
            jArr2[i5] = Math.max(j4, j3);
            if (A3 == 1) {
                i2 = vVar.u();
            } else if (A3 == 2) {
                i2 = vVar.A();
            } else if (A3 == 3) {
                i2 = vVar.x();
            } else if (A3 != 4) {
                return null;
            } else {
                i2 = vVar.y();
            }
            j4 += i2 * A2;
            i5++;
            j3 = j3;
            A2 = A2;
        }
        if (!(j == -1 || j == j4)) {
            o.d("VbriSeeker", "VBRI data size mismatch: " + j + ", " + j4);
        }
        return new f(jArr, jArr2, c2, j4);
    }

    @Override // e.j.a.a.m0.o
    public o.a b(long j) {
        int b2 = i0.b(this.f9336a, j, true, true);
        p pVar = new p(this.f9336a[b2], this.f9337b[b2]);
        if (pVar.f9245a < j) {
            long[] jArr = this.f9336a;
            if (b2 != jArr.length - 1) {
                int i2 = b2 + 1;
                return new o.a(pVar, new p(jArr[i2], this.f9337b[i2]));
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
        return this.f9338c;
    }

    @Override // e.j.a.a.m0.u.e.a
    public long a(long j) {
        return this.f9336a[i0.b(this.f9337b, j, true, true)];
    }

    @Override // e.j.a.a.m0.u.e.a
    public long a() {
        return this.f9339d;
    }
}
