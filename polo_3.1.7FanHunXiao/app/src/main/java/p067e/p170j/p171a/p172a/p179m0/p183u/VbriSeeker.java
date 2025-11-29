package p067e.p170j.p171a.p172a.p179m0.p183u;

import android.support.annotation.Nullable;
import p067e.p170j.p171a.p172a.p179m0.MpegAudioHeader;
import p067e.p170j.p171a.p172a.p179m0.SeekMap;
import p067e.p170j.p171a.p172a.p179m0.SeekPoint;
import p067e.p170j.p171a.p172a.p179m0.p183u.Mp3Extractor;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.C4646o;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;

/* renamed from: e.j.a.a.m0.u.f */
/* loaded from: classes.dex */
public final class VbriSeeker implements Mp3Extractor.AbstractC4423a {

    /* renamed from: a */
    public final long[] f14080a;

    /* renamed from: b */
    public final long[] f14081b;

    /* renamed from: c */
    public final long f14082c;

    /* renamed from: d */
    public final long f14083d;

    public VbriSeeker(long[] jArr, long[] jArr2, long j, long j2) {
        this.f14080a = jArr;
        this.f14081b = jArr2;
        this.f14082c = j;
        this.f14083d = j2;
    }

    @Nullable
    /* renamed from: a */
    public static VbriSeeker m8178a(long j, long j2, MpegAudioHeader mVar, ParsableByteArray vVar) {
        int i;
        vVar.m6113f(10);
        int i2 = vVar.m6110i();
        if (i2 <= 0) {
            return null;
        }
        int i3 = mVar.f13869d;
        long c = C4643i0.m6232c(i2, 1000000 * (i3 >= 32000 ? 1152 : 576), i3);
        int A = vVar.m6132A();
        int A2 = vVar.m6132A();
        int A3 = vVar.m6132A();
        vVar.m6113f(2);
        long j3 = j2 + mVar.f13868c;
        long[] jArr = new long[A];
        long[] jArr2 = new long[A];
        int i4 = 0;
        long j4 = j2;
        while (i4 < A) {
            jArr[i4] = (i4 * c) / A;
            jArr2[i4] = Math.max(j4, j3);
            if (A3 == 1) {
                i = vVar.m6098u();
            } else if (A3 == 2) {
                i = vVar.m6132A();
            } else if (A3 == 3) {
                i = vVar.m6095x();
            } else if (A3 != 4) {
                return null;
            } else {
                i = vVar.m6094y();
            }
            j4 += i * A2;
            i4++;
            j3 = j3;
            A2 = A2;
        }
        if (!(j == -1 || j == j4)) {
            C4646o.m6182d("VbriSeeker", "VBRI data size mismatch: " + j + ", " + j4);
        }
        return new VbriSeeker(jArr, jArr2, c, j4);
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.SeekMap
    /* renamed from: b */
    public SeekMap.C4409a mo7801b(long j) {
        int b = C4643i0.m6235b(this.f14080a, j, true, true);
        SeekPoint pVar = new SeekPoint(this.f14080a[b], this.f14081b[b]);
        if (pVar.f13879a < j) {
            long[] jArr = this.f14080a;
            if (b != jArr.length - 1) {
                int i = b + 1;
                return new SeekMap.C4409a(pVar, new SeekPoint(jArr[i], this.f14081b[i]));
            }
        }
        return new SeekMap.C4409a(pVar);
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.SeekMap
    /* renamed from: b */
    public boolean mo7802b() {
        return true;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.SeekMap
    /* renamed from: c */
    public long mo7800c() {
        return this.f14082c;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p183u.Mp3Extractor.AbstractC4423a
    /* renamed from: a */
    public long mo8175a(long j) {
        return this.f14080a[C4643i0.m6235b(this.f14081b, j, true, true)];
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p183u.Mp3Extractor.AbstractC4423a
    /* renamed from: a */
    public long mo8177a() {
        return this.f14083d;
    }
}
