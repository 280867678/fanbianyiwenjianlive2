package e.j.a.a.m0.u;

import android.util.Pair;
import com.google.android.exoplayer2.metadata.id3.MlltFrame;
import e.j.a.a.m0.o;
import e.j.a.a.m0.p;
import e.j.a.a.m0.u.e;
import e.j.a.a.w0.i0;

/* compiled from: MlltSeeker.java */
/* loaded from: classes.dex */
public final class d implements e.a {

    /* renamed from: a  reason: collision with root package name */
    public final long[] f9324a;

    /* renamed from: b  reason: collision with root package name */
    public final long[] f9325b;

    /* renamed from: c  reason: collision with root package name */
    public final long f9326c;

    public d(long[] jArr, long[] jArr2) {
        this.f9324a = jArr;
        this.f9325b = jArr2;
        this.f9326c = e.j.a.a.d.a(jArr2[jArr2.length - 1]);
    }

    public static d a(long j, MlltFrame mlltFrame) {
        int length = mlltFrame.f2472f.length;
        int i2 = length + 1;
        long[] jArr = new long[i2];
        long[] jArr2 = new long[i2];
        jArr[0] = j;
        long j2 = 0;
        jArr2[0] = 0;
        for (int i3 = 1; i3 <= length; i3++) {
            int i4 = i3 - 1;
            j += mlltFrame.f2470d + mlltFrame.f2472f[i4];
            j2 += mlltFrame.f2471e + mlltFrame.f2473g[i4];
            jArr[i3] = j;
            jArr2[i3] = j2;
        }
        return new d(jArr, jArr2);
    }

    @Override // e.j.a.a.m0.u.e.a
    public long a() {
        return -1L;
    }

    @Override // e.j.a.a.m0.o
    public o.a b(long j) {
        Pair<Long, Long> a2 = a(e.j.a.a.d.b(i0.b(j, 0L, this.f9326c)), this.f9325b, this.f9324a);
        return new o.a(new p(e.j.a.a.d.a(((Long) a2.first).longValue()), ((Long) a2.second).longValue()));
    }

    @Override // e.j.a.a.m0.o
    public boolean b() {
        return true;
    }

    @Override // e.j.a.a.m0.o
    public long c() {
        return this.f9326c;
    }

    @Override // e.j.a.a.m0.u.e.a
    public long a(long j) {
        return e.j.a.a.d.a(((Long) a(j, this.f9324a, this.f9325b).second).longValue());
    }

    public static Pair<Long, Long> a(long j, long[] jArr, long[] jArr2) {
        double d2;
        int b2 = i0.b(jArr, j, true, true);
        long j2 = jArr[b2];
        long j3 = jArr2[b2];
        int i2 = b2 + 1;
        if (i2 == jArr.length) {
            return Pair.create(Long.valueOf(j2), Long.valueOf(j3));
        }
        long j4 = jArr[i2];
        long j5 = jArr2[i2];
        if (j4 == j2) {
            d2 = 0.0d;
        } else {
            double d3 = j;
            double d4 = j2;
            Double.isNaN(d3);
            Double.isNaN(d4);
            double d5 = j4 - j2;
            Double.isNaN(d5);
            d2 = (d3 - d4) / d5;
        }
        double d6 = j5 - j3;
        Double.isNaN(d6);
        return Pair.create(Long.valueOf(j), Long.valueOf(((long) (d2 * d6)) + j3));
    }
}
