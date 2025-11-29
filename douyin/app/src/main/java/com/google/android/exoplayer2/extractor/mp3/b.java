package com.google.android.exoplayer2.extractor.mp3;

import android.util.Log;
import com.google.android.exoplayer2.e0.k;
import com.google.android.exoplayer2.e0.m;
import com.google.android.exoplayer2.e0.n;
import com.google.android.exoplayer2.extractor.mp3.Mp3Extractor;
import com.google.android.exoplayer2.util.b0;
import com.google.android.exoplayer2.util.q;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: VbriSeeker.java */
/* loaded from: classes.dex */
public final class b implements Mp3Extractor.b {
    private static final String g = "VbriSeeker";

    /* renamed from: d  reason: collision with root package name */
    private final long[] f4744d;
    private final long[] e;
    private final long f;

    private b(long[] jArr, long[] jArr2, long j) {
        this.f4744d = jArr;
        this.e = jArr2;
        this.f = j;
    }

    public static b a(long j, long j2, k kVar, q qVar) {
        int i;
        qVar.f(10);
        int i2 = qVar.i();
        if (i2 <= 0) {
            return null;
        }
        int i3 = kVar.f4639d;
        long c2 = b0.c(i2, 1000000 * (i3 >= 32000 ? 1152 : 576), i3);
        int D = qVar.D();
        int D2 = qVar.D();
        int D3 = qVar.D();
        qVar.f(2);
        long j3 = j2 + kVar.f4638c;
        long[] jArr = new long[D];
        long[] jArr2 = new long[D];
        int i4 = 0;
        long j4 = j2;
        while (i4 < D) {
            jArr[i4] = (i4 * c2) / D;
            jArr2[i4] = Math.max(j4, j3);
            if (D3 == 1) {
                i = qVar.x();
            } else if (D3 == 2) {
                i = qVar.D();
            } else if (D3 == 3) {
                i = qVar.A();
            } else if (D3 != 4) {
                return null;
            } else {
                i = qVar.B();
            }
            j4 += i * D2;
            i4++;
            j3 = j3;
            c2 = c2;
        }
        if (!(j == -1 || j == j4)) {
            Log.w(g, "VBRI data size mismatch: " + j + ", " + j4);
        }
        return new b(jArr, jArr2, c2);
    }

    @Override // com.google.android.exoplayer2.e0.m
    public boolean a() {
        return true;
    }

    @Override // com.google.android.exoplayer2.e0.m
    public m.a b(long j) {
        int b2 = b0.b(this.f4744d, j, true, true);
        n nVar = new n(this.f4744d[b2], this.e[b2]);
        if (nVar.f4645a < j) {
            long[] jArr = this.f4744d;
            if (b2 != jArr.length - 1) {
                int i = b2 + 1;
                return new m.a(nVar, new n(jArr[i], this.e[i]));
            }
        }
        return new m.a(nVar);
    }

    @Override // com.google.android.exoplayer2.e0.m
    public long b() {
        return this.f;
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.Mp3Extractor.b
    public long a(long j) {
        return this.f4744d[b0.b(this.e, j, true, true)];
    }
}
