package com.google.android.exoplayer2.extractor.mp3;

import android.util.Log;
import com.google.android.exoplayer2.extractor.MpegAudioHeader;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.SeekPoint;
import com.google.android.exoplayer2.extractor.mp3.Mp3Extractor;
import com.google.android.exoplayer2.util.C2855ab;
import com.google.android.exoplayer2.util.ParsableByteArray;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.exoplayer2.extractor.mp3.c */
/* loaded from: classes.dex */
public final class XingSeeker implements Mp3Extractor.AbstractC2529a {

    /* renamed from: a */
    private static final String f16447a = "XingSeeker";

    /* renamed from: b */
    private final long f16448b;

    /* renamed from: c */
    private final int f16449c;

    /* renamed from: d */
    private final long f16450d;

    /* renamed from: e */
    private final long f16451e;

    /* renamed from: f */
    private final long[] f16452f;

    /* renamed from: a */
    public static XingSeeker m25614a(long j, long j2, MpegAudioHeader kVar, ParsableByteArray qVar) {
        int y;
        int i = kVar.f16126h;
        int i2 = kVar.f16123e;
        int s = qVar.m22756s();
        if ((s & 1) != 1 || (y = qVar.m22750y()) == 0) {
            return null;
        }
        long d = C2855ab.m22916d(y, i * 1000000, i2);
        if ((s & 6) != 6) {
            return new XingSeeker(j2, kVar.f16122d, d);
        }
        long y2 = qVar.m22750y();
        long[] jArr = new long[100];
        for (int i3 = 0; i3 < 100; i3++) {
            jArr[i3] = qVar.m22767h();
        }
        if (j != -1) {
            long j3 = j2 + y2;
            if (j != j3) {
                Log.w(f16447a, "XING data size mismatch: " + j + ", " + j3);
            }
        }
        return new XingSeeker(j2, kVar.f16122d, d, y2, jArr);
    }

    private XingSeeker(long j, int i, long j2) {
        this(j, i, j2, -1L, null);
    }

    private XingSeeker(long j, int i, long j2, long j3, long[] jArr) {
        this.f16448b = j;
        this.f16449c = i;
        this.f16450d = j2;
        this.f16451e = j3;
        this.f16452f = jArr;
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    /* renamed from: a */
    public boolean mo25540a() {
        return this.f16452f != null;
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    /* renamed from: b */
    public SeekMap.C2520a mo25529b(long j) {
        long[] jArr;
        if (!mo25540a()) {
            return new SeekMap.C2520a(new SeekPoint(0L, this.f16448b + this.f16449c));
        }
        long a = C2855ab.m22971a(j, 0L, this.f16450d);
        double d = (a * 100.0d) / this.f16450d;
        double d2 = 0.0d;
        if (d > 0.0d) {
            if (d >= 100.0d) {
                d2 = 256.0d;
            } else {
                int i = (int) d;
                double d3 = this.f16452f[i];
                d2 = d3 + ((d - i) * ((i == 99 ? 256.0d : jArr[i + 1]) - d3));
            }
        }
        return new SeekMap.C2520a(new SeekPoint(a, this.f16448b + C2855ab.m22971a(Math.round((d2 / 256.0d) * this.f16451e), this.f16449c, this.f16451e - 1)));
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.Mp3Extractor.AbstractC2529a
    /* renamed from: a */
    public long mo25615a(long j) {
        long j2 = j - this.f16448b;
        if (!mo25540a() || j2 <= this.f16449c) {
            return 0L;
        }
        double d = (j2 * 256.0d) / this.f16451e;
        int a = C2855ab.m22939a(this.f16452f, (long) d, true, true);
        long a2 = m25616a(a);
        long j3 = this.f16452f[a];
        int i = a + 1;
        long a3 = m25616a(i);
        long j4 = a == 99 ? 256L : this.f16452f[i];
        return a2 + Math.round((j3 == j4 ? 0.0d : (d - j3) / (j4 - j3)) * (a3 - a2));
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    /* renamed from: b */
    public long mo25531b() {
        return this.f16450d;
    }

    /* renamed from: a */
    private long m25616a(int i) {
        return (this.f16450d * i) / 100;
    }
}
