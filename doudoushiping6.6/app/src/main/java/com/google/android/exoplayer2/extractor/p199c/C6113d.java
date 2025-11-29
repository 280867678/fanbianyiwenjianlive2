package com.google.android.exoplayer2.extractor.p199c;

import android.util.Log;
import com.google.android.exoplayer2.extractor.AbstractC6199m;
import com.google.android.exoplayer2.extractor.C6197k;
import com.google.android.exoplayer2.extractor.C6233n;
import com.google.android.exoplayer2.extractor.p199c.C6108b;
import com.google.android.exoplayer2.util.C6812ad;
import com.google.android.exoplayer2.util.C6836r;

/* renamed from: com.google.android.exoplayer2.extractor.c.d */
/* loaded from: classes4.dex */
final class C6113d implements C6108b.AbstractC6111b {

    /* renamed from: a */
    private static final String f18320a = "XingSeeker";

    /* renamed from: b */
    private final long f18321b;

    /* renamed from: c */
    private final int f18322c;

    /* renamed from: d */
    private final long f18323d;

    /* renamed from: e */
    private final long f18324e;

    /* renamed from: f */
    private final long[] f18325f;

    /* renamed from: a */
    public static C6113d m50521a(long j, long j2, C6197k kVar, C6836r rVar) {
        int y;
        int i = kVar.f18963h;
        int i2 = kVar.f18960e;
        int s = rVar.m47577s();
        if ((s & 1) != 1 || (y = rVar.m47571y()) == 0) {
            return null;
        }
        long d = C6812ad.m47739d(y, i * 1000000, i2);
        if ((s & 6) != 6) {
            return new C6113d(j2, kVar.f18959d, d);
        }
        long y2 = rVar.m47571y();
        long[] jArr = new long[100];
        for (int i3 = 0; i3 < 100; i3++) {
            jArr[i3] = rVar.m47588h();
        }
        if (j != -1) {
            long j3 = j2 + y2;
            if (j != j3) {
                Log.w(f18320a, "XING data size mismatch: " + j + ", " + j3);
            }
        }
        return new C6113d(j2, kVar.f18959d, d, y2, jArr);
    }

    private C6113d(long j, int i, long j2) {
        this(j, i, j2, -1L, null);
    }

    private C6113d(long j, int i, long j2, long j3, long[] jArr) {
        this.f18321b = j;
        this.f18322c = i;
        this.f18323d = j2;
        this.f18324e = j3;
        this.f18325f = jArr;
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6199m
    /* renamed from: a */
    public boolean mo50192a() {
        return this.f18325f != null;
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6199m
    /* renamed from: b */
    public AbstractC6199m.C6200a mo50181b(long j) {
        long[] jArr;
        if (!mo50192a()) {
            return new AbstractC6199m.C6200a(new C6233n(0L, this.f18321b + this.f18322c));
        }
        long a = C6812ad.m47794a(j, 0L, this.f18323d);
        double d = a;
        Double.isNaN(d);
        double d2 = this.f18323d;
        Double.isNaN(d2);
        double d3 = (d * 100.0d) / d2;
        double d4 = 0.0d;
        if (d3 > 0.0d) {
            if (d3 >= 100.0d) {
                d4 = 256.0d;
            } else {
                int i = (int) d3;
                double d5 = this.f18325f[i];
                double d6 = i == 99 ? 256.0d : jArr[i + 1];
                double d7 = i;
                Double.isNaN(d7);
                Double.isNaN(d5);
                Double.isNaN(d5);
                d4 = d5 + ((d3 - d7) * (d6 - d5));
            }
        }
        double d8 = this.f18324e;
        Double.isNaN(d8);
        return new AbstractC6199m.C6200a(new C6233n(a, this.f18321b + C6812ad.m47794a(Math.round((d4 / 256.0d) * d8), this.f18322c, this.f18324e - 1)));
    }

    @Override // com.google.android.exoplayer2.extractor.p199c.C6108b.AbstractC6111b
    /* renamed from: a */
    public long mo50522a(long j) {
        double d;
        long j2 = j - this.f18321b;
        if (!mo50192a() || j2 <= this.f18322c) {
            return 0L;
        }
        double d2 = j2;
        Double.isNaN(d2);
        double d3 = this.f18324e;
        Double.isNaN(d3);
        double d4 = (d2 * 256.0d) / d3;
        int a = C6812ad.m47762a(this.f18325f, (long) d4, true, true);
        long a2 = m50523a(a);
        long j3 = this.f18325f[a];
        int i = a + 1;
        long a3 = m50523a(i);
        long j4 = a == 99 ? 256L : this.f18325f[i];
        if (j3 == j4) {
            d = 0.0d;
        } else {
            double d5 = j3;
            Double.isNaN(d5);
            double d6 = j4 - j3;
            Double.isNaN(d6);
            d = (d4 - d5) / d6;
        }
        double d7 = a3 - a2;
        Double.isNaN(d7);
        return a2 + Math.round(d * d7);
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6199m
    /* renamed from: b */
    public long mo50183b() {
        return this.f18323d;
    }

    /* renamed from: a */
    private long m50523a(int i) {
        return (this.f18323d * i) / 100;
    }
}
