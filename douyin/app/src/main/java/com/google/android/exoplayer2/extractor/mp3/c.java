package com.google.android.exoplayer2.extractor.mp3;

import android.util.Log;
import com.google.android.exoplayer2.e0.k;
import com.google.android.exoplayer2.e0.m;
import com.google.android.exoplayer2.e0.n;
import com.google.android.exoplayer2.extractor.mp3.Mp3Extractor;
import com.google.android.exoplayer2.util.b0;
import com.google.android.exoplayer2.util.q;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: XingSeeker.java */
/* loaded from: classes.dex */
public final class c implements Mp3Extractor.b {
    private static final String i = "XingSeeker";

    /* renamed from: d  reason: collision with root package name */
    private final long f4745d;
    private final int e;
    private final long f;
    private final long g;
    private final long[] h;

    private c(long j, int i2, long j2) {
        this(j, i2, j2, -1L, null);
    }

    public static c a(long j, long j2, k kVar, q qVar) {
        int B;
        int i2 = kVar.g;
        int i3 = kVar.f4639d;
        int i4 = qVar.i();
        if ((i4 & 1) != 1 || (B = qVar.B()) == 0) {
            return null;
        }
        long c2 = b0.c(B, i2 * 1000000, i3);
        if ((i4 & 6) != 6) {
            return new c(j2, kVar.f4638c, c2);
        }
        long B2 = qVar.B();
        long[] jArr = new long[100];
        for (int i5 = 0; i5 < 100; i5++) {
            jArr[i5] = qVar.x();
        }
        if (j != -1) {
            long j3 = j2 + B2;
            if (j != j3) {
                Log.w(i, "XING data size mismatch: " + j + ", " + j3);
            }
        }
        return new c(j2, kVar.f4638c, c2, B2, jArr);
    }

    @Override // com.google.android.exoplayer2.e0.m
    public m.a b(long j) {
        long[] jArr;
        if (!a()) {
            return new m.a(new n(0L, this.f4745d + this.e));
        }
        long b2 = b0.b(j, 0L, this.f);
        double d2 = (b2 * 100.0d) / this.f;
        double d3 = 0.0d;
        if (d2 > 0.0d) {
            if (d2 >= 100.0d) {
                d3 = 256.0d;
            } else {
                int i2 = (int) d2;
                double d4 = this.h[i2];
                d3 = d4 + ((d2 - i2) * ((i2 == 99 ? 256.0d : jArr[i2 + 1]) - d4));
            }
        }
        return new m.a(new n(b2, this.f4745d + b0.b(Math.round((d3 / 256.0d) * this.g), this.e, this.g - 1)));
    }

    private c(long j, int i2, long j2, long j3, long[] jArr) {
        this.f4745d = j;
        this.e = i2;
        this.f = j2;
        this.g = j3;
        this.h = jArr;
    }

    @Override // com.google.android.exoplayer2.e0.m
    public long b() {
        return this.f;
    }

    @Override // com.google.android.exoplayer2.e0.m
    public boolean a() {
        return this.h != null;
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.Mp3Extractor.b
    public long a(long j) {
        long j2 = j - this.f4745d;
        if (!a() || j2 <= this.e) {
            return 0L;
        }
        double d2 = (j2 * 256.0d) / this.g;
        int b2 = b0.b(this.h, (long) d2, true, true);
        long a2 = a(b2);
        long j3 = this.h[b2];
        int i2 = b2 + 1;
        long a3 = a(i2);
        long j4 = b2 == 99 ? 256L : this.h[i2];
        return a2 + Math.round((j3 == j4 ? 0.0d : (d2 - j3) / (j4 - j3)) * (a3 - a2));
    }

    private long a(int i2) {
        return (this.f * i2) / 100;
    }
}
