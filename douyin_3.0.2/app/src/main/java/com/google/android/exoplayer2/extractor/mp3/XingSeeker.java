package com.google.android.exoplayer2.extractor.mp3;

import android.util.Log;
import com.google.android.exoplayer2.extractor.MpegAudioHeader;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.SeekPoint;
import com.google.android.exoplayer2.extractor.mp3.Mp3Extractor;
import com.google.android.exoplayer2.util.C2493ab;
import com.google.android.exoplayer2.util.ParsableByteArray;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.exoplayer2.extractor.mp3.c */
/* loaded from: classes.dex */
public final class XingSeeker implements Mp3Extractor.AbstractC2167a {

    /* renamed from: a */
    private static final String f14421a = "XingSeeker";

    /* renamed from: b */
    private final long f14422b;

    /* renamed from: c */
    private final int f14423c;

    /* renamed from: d */
    private final long f14424d;

    /* renamed from: e */
    private final long f14425e;

    /* renamed from: f */
    private final long[] f14426f;

    /* renamed from: a */
    public static XingSeeker m23029a(long j, long j2, MpegAudioHeader kVar, ParsableByteArray qVar) {
        int y;
        int i = kVar.f14100h;
        int i2 = kVar.f14097e;
        int s = qVar.m20171s();
        if ((s & 1) != 1 || (y = qVar.m20165y()) == 0) {
            return null;
        }
        long d = C2493ab.m20331d(y, i * 1000000, i2);
        if ((s & 6) != 6) {
            return new XingSeeker(j2, kVar.f14096d, d);
        }
        long y2 = qVar.m20165y();
        long[] jArr = new long[100];
        for (int i3 = 0; i3 < 100; i3++) {
            jArr[i3] = qVar.m20182h();
        }
        if (j != -1) {
            long j3 = j2 + y2;
            if (j != j3) {
                Log.w(f14421a, "XING data size mismatch: " + j + ", " + j3);
            }
        }
        return new XingSeeker(j2, kVar.f14096d, d, y2, jArr);
    }

    private XingSeeker(long j, int i, long j2) {
        this(j, i, j2, -1L, null);
    }

    private XingSeeker(long j, int i, long j2, long j3, long[] jArr) {
        this.f14422b = j;
        this.f14423c = i;
        this.f14424d = j2;
        this.f14425e = j3;
        this.f14426f = jArr;
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    /* renamed from: a */
    public boolean mo22955a() {
        return this.f14426f != null;
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    /* renamed from: b */
    public SeekMap.C2158a mo22944b(long j) {
        long[] jArr;
        if (!mo22955a()) {
            return new SeekMap.C2158a(new SeekPoint(0L, this.f14422b + this.f14423c));
        }
        long a = C2493ab.m20386a(j, 0L, this.f14424d);
        double d = (a * 100.0d) / this.f14424d;
        double d2 = 0.0d;
        if (d > 0.0d) {
            if (d >= 100.0d) {
                d2 = 256.0d;
            } else {
                int i = (int) d;
                double d3 = this.f14426f[i];
                d2 = d3 + ((d - i) * ((i == 99 ? 256.0d : jArr[i + 1]) - d3));
            }
        }
        return new SeekMap.C2158a(new SeekPoint(a, this.f14422b + C2493ab.m20386a(Math.round((d2 / 256.0d) * this.f14425e), this.f14423c, this.f14425e - 1)));
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.Mp3Extractor.AbstractC2167a
    /* renamed from: a */
    public long mo23030a(long j) {
        long j2 = j - this.f14422b;
        if (!mo22955a() || j2 <= this.f14423c) {
            return 0L;
        }
        double d = (j2 * 256.0d) / this.f14425e;
        int a = C2493ab.m20354a(this.f14426f, (long) d, true, true);
        long a2 = m23031a(a);
        long j3 = this.f14426f[a];
        int i = a + 1;
        long a3 = m23031a(i);
        long j4 = a == 99 ? 256L : this.f14426f[i];
        return a2 + Math.round((j3 == j4 ? 0.0d : (d - j3) / (j4 - j3)) * (a3 - a2));
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    /* renamed from: b */
    public long mo22946b() {
        return this.f14424d;
    }

    /* renamed from: a */
    private long m23031a(int i) {
        return (this.f14424d * i) / 100;
    }
}
