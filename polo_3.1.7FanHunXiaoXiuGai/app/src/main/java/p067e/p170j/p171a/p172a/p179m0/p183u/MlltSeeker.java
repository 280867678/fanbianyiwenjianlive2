package p067e.p170j.p171a.p172a.p179m0.p183u;

import android.util.Pair;
import com.google.android.exoplayer2.metadata.id3.MlltFrame;
import p067e.p170j.p171a.p172a.C;
import p067e.p170j.p171a.p172a.p179m0.SeekMap;
import p067e.p170j.p171a.p172a.p179m0.SeekPoint;
import p067e.p170j.p171a.p172a.p179m0.p183u.Mp3Extractor;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;

/* renamed from: e.j.a.a.m0.u.d */
/* loaded from: classes.dex */
public final class MlltSeeker implements Mp3Extractor.AbstractC4423a {

    /* renamed from: a */
    public final long[] f14059a;

    /* renamed from: b */
    public final long[] f14060b;

    /* renamed from: c */
    public final long f14061c;

    public MlltSeeker(long[] jArr, long[] jArr2) {
        this.f14059a = jArr;
        this.f14060b = jArr2;
        this.f14061c = C.m8807a(jArr2[jArr2.length - 1]);
    }

    /* renamed from: a */
    public static MlltSeeker m8190a(long j, MlltFrame mlltFrame) {
        int length = mlltFrame.f3459f.length;
        int i = length + 1;
        long[] jArr = new long[i];
        long[] jArr2 = new long[i];
        jArr[0] = j;
        long j2 = 0;
        jArr2[0] = 0;
        for (int i2 = 1; i2 <= length; i2++) {
            int i3 = i2 - 1;
            j += mlltFrame.f3457d + mlltFrame.f3459f[i3];
            j2 += mlltFrame.f3458e + mlltFrame.f3460g[i3];
            jArr[i2] = j;
            jArr2[i2] = j2;
        }
        return new MlltSeeker(jArr, jArr2);
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p183u.Mp3Extractor.AbstractC4423a
    /* renamed from: a */
    public long mo8177a() {
        return -1L;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.SeekMap
    /* renamed from: b */
    public SeekMap.C4409a mo7801b(long j) {
        Pair<Long, Long> a = m8189a(C.m8806b(C4643i0.m6241b(j, 0L, this.f14061c)), this.f14060b, this.f14059a);
        return new SeekMap.C4409a(new SeekPoint(C.m8807a(((Long) a.first).longValue()), ((Long) a.second).longValue()));
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.SeekMap
    /* renamed from: b */
    public boolean mo7802b() {
        return true;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.SeekMap
    /* renamed from: c */
    public long mo7800c() {
        return this.f14061c;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p183u.Mp3Extractor.AbstractC4423a
    /* renamed from: a */
    public long mo8175a(long j) {
        return C.m8807a(((Long) m8189a(j, this.f14059a, this.f14060b).second).longValue());
    }

    /* renamed from: a */
    public static Pair<Long, Long> m8189a(long j, long[] jArr, long[] jArr2) {
        double d;
        int b = C4643i0.m6235b(jArr, j, true, true);
        long j2 = jArr[b];
        long j3 = jArr2[b];
        int i = b + 1;
        if (i == jArr.length) {
            return Pair.create(Long.valueOf(j2), Long.valueOf(j3));
        }
        long j4 = jArr[i];
        long j5 = jArr2[i];
        if (j4 == j2) {
            d = 0.0d;
        } else {
            double d2 = j;
            double d3 = j2;
            Double.isNaN(d2);
            Double.isNaN(d3);
            double d4 = j4 - j2;
            Double.isNaN(d4);
            d = (d2 - d3) / d4;
        }
        double d5 = j5 - j3;
        Double.isNaN(d5);
        return Pair.create(Long.valueOf(j), Long.valueOf(((long) (d * d5)) + j3));
    }
}
