package p067e.p170j.p171a.p172a.p179m0.p183u;

import android.support.annotation.Nullable;
import p067e.p170j.p171a.p172a.p179m0.MpegAudioHeader;
import p067e.p170j.p171a.p172a.p179m0.SeekMap;
import p067e.p170j.p171a.p172a.p179m0.SeekPoint;
import p067e.p170j.p171a.p172a.p179m0.p183u.Mp3Extractor;
import p067e.p170j.p171a.p172a.p219w0.Assertions;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.C4646o;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;

/* renamed from: e.j.a.a.m0.u.g */
/* loaded from: classes.dex */
public final class XingSeeker implements Mp3Extractor.AbstractC4423a {

    /* renamed from: a */
    public final long f14084a;

    /* renamed from: b */
    public final int f14085b;

    /* renamed from: c */
    public final long f14086c;

    /* renamed from: d */
    public final long f14087d;

    /* renamed from: e */
    public final long f14088e;
    @Nullable

    /* renamed from: f */
    public final long[] f14089f;

    public XingSeeker(long j, int i, long j2) {
        this(j, i, j2, -1L, null);
    }

    @Nullable
    /* renamed from: a */
    public static XingSeeker m8174a(long j, long j2, MpegAudioHeader mVar, ParsableByteArray vVar) {
        int y;
        int i = mVar.f13872g;
        int i2 = mVar.f13869d;
        int i3 = vVar.m6110i();
        if ((i3 & 1) != 1 || (y = vVar.m6094y()) == 0) {
            return null;
        }
        long c = C4643i0.m6232c(y, i * 1000000, i2);
        if ((i3 & 6) != 6) {
            return new XingSeeker(j2, mVar.f13868c, c);
        }
        long y2 = vVar.m6094y();
        long[] jArr = new long[100];
        for (int i4 = 0; i4 < 100; i4++) {
            jArr[i4] = vVar.m6098u();
        }
        if (j != -1) {
            long j3 = j2 + y2;
            if (j != j3) {
                C4646o.m6182d("XingSeeker", "XING data size mismatch: " + j + ", " + j3);
            }
        }
        return new XingSeeker(j2, mVar.f13868c, c, y2, jArr);
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.SeekMap
    /* renamed from: b */
    public boolean mo7802b() {
        return this.f14089f != null;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.SeekMap
    /* renamed from: c */
    public long mo7800c() {
        return this.f14086c;
    }

    public XingSeeker(long j, int i, long j2, long j3, @Nullable long[] jArr) {
        this.f14084a = j;
        this.f14085b = i;
        this.f14086c = j2;
        this.f14089f = jArr;
        this.f14087d = j3;
        this.f14088e = j3 != -1 ? j + j3 : -1L;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.SeekMap
    /* renamed from: b */
    public SeekMap.C4409a mo7801b(long j) {
        long[] jArr;
        if (!mo7802b()) {
            return new SeekMap.C4409a(new SeekPoint(0L, this.f14084a + this.f14085b));
        }
        long b = C4643i0.m6241b(j, 0L, this.f14086c);
        double d = b;
        Double.isNaN(d);
        double d2 = this.f14086c;
        Double.isNaN(d2);
        double d3 = (d * 100.0d) / d2;
        double d4 = 0.0d;
        if (d3 > 0.0d) {
            if (d3 >= 100.0d) {
                d4 = 256.0d;
            } else {
                int i = (int) d3;
                long[] jArr2 = this.f14089f;
                Assertions.m6345a(jArr2);
                double d5 = jArr2[i];
                double d6 = i == 99 ? 256.0d : jArr[i + 1];
                double d7 = i;
                Double.isNaN(d7);
                Double.isNaN(d5);
                Double.isNaN(d5);
                d4 = d5 + ((d3 - d7) * (d6 - d5));
            }
        }
        double d8 = this.f14087d;
        Double.isNaN(d8);
        return new SeekMap.C4409a(new SeekPoint(b, this.f14084a + C4643i0.m6241b(Math.round((d4 / 256.0d) * d8), this.f14085b, this.f14087d - 1)));
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p183u.Mp3Extractor.AbstractC4423a
    /* renamed from: a */
    public long mo8175a(long j) {
        double d;
        long j2 = j - this.f14084a;
        if (!mo7802b() || j2 <= this.f14085b) {
            return 0L;
        }
        long[] jArr = this.f14089f;
        Assertions.m6345a(jArr);
        long[] jArr2 = jArr;
        double d2 = j2;
        Double.isNaN(d2);
        double d3 = this.f14087d;
        Double.isNaN(d3);
        double d4 = (d2 * 256.0d) / d3;
        int b = C4643i0.m6235b(jArr2, (long) d4, true, true);
        long a = m8176a(b);
        long j3 = jArr2[b];
        int i = b + 1;
        long a2 = m8176a(i);
        long j4 = b == 99 ? 256L : jArr2[i];
        if (j3 == j4) {
            d = 0.0d;
        } else {
            double d5 = j3;
            Double.isNaN(d5);
            double d6 = j4 - j3;
            Double.isNaN(d6);
            d = (d4 - d5) / d6;
        }
        double d7 = a2 - a;
        Double.isNaN(d7);
        return a + Math.round(d * d7);
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p183u.Mp3Extractor.AbstractC4423a
    /* renamed from: a */
    public long mo8177a() {
        return this.f14088e;
    }

    /* renamed from: a */
    public final long m8176a(int i) {
        return (this.f14086c * i) / 100;
    }
}
