package com.google.android.exoplayer2.extractor.mp3;

import android.util.Log;
import com.google.android.exoplayer2.extractor.MpegAudioHeader;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.SeekPoint;
import com.google.android.exoplayer2.extractor.mp3.Mp3Extractor;
import com.google.android.exoplayer2.util.C2493ab;
import com.google.android.exoplayer2.util.ParsableByteArray;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.exoplayer2.extractor.mp3.b */
/* loaded from: classes.dex */
public final class VbriSeeker implements Mp3Extractor.AbstractC2167a {

    /* renamed from: a */
    private static final String f14417a = "VbriSeeker";

    /* renamed from: b */
    private final long[] f14418b;

    /* renamed from: c */
    private final long[] f14419c;

    /* renamed from: d */
    private final long f14420d;

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    /* renamed from: a */
    public boolean mo22955a() {
        return true;
    }

    /* renamed from: a */
    public static VbriSeeker m23032a(long j, long j2, MpegAudioHeader kVar, ParsableByteArray qVar) {
        int i;
        qVar.m20188d(10);
        int s = qVar.m20171s();
        if (s <= 0) {
            return null;
        }
        int i2 = kVar.f14097e;
        long d = C2493ab.m20331d(s, 1000000 * (i2 >= 32000 ? 1152 : 576), i2);
        int i3 = qVar.m20181i();
        int i4 = qVar.m20181i();
        int i5 = qVar.m20181i();
        qVar.m20188d(2);
        long j3 = j2 + kVar.f14096d;
        long[] jArr = new long[i3];
        long[] jArr2 = new long[i3];
        int i6 = 0;
        long j4 = j2;
        while (i6 < i3) {
            jArr[i6] = (i6 * d) / i3;
            jArr2[i6] = Math.max(j4, j3);
            switch (i5) {
                case 1:
                    i = qVar.m20182h();
                    break;
                case 2:
                    i = qVar.m20181i();
                    break;
                case 3:
                    i = qVar.m20177m();
                    break;
                case 4:
                    i = qVar.m20165y();
                    break;
                default:
                    return null;
            }
            j4 += i * i4;
            i6++;
            d = d;
        }
        if (!(j == -1 || j == j4)) {
            Log.w(f14417a, "VBRI data size mismatch: " + j + ", " + j4);
        }
        return new VbriSeeker(jArr, jArr2, d);
    }

    private VbriSeeker(long[] jArr, long[] jArr2, long j) {
        this.f14418b = jArr;
        this.f14419c = jArr2;
        this.f14420d = j;
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    /* renamed from: b */
    public SeekMap.C2158a mo22944b(long j) {
        int a = C2493ab.m20354a(this.f14418b, j, true, true);
        SeekPoint nVar = new SeekPoint(this.f14418b[a], this.f14419c[a]);
        if (nVar.f14751b < j) {
            long[] jArr = this.f14418b;
            if (a != jArr.length - 1) {
                int i = a + 1;
                return new SeekMap.C2158a(nVar, new SeekPoint(jArr[i], this.f14419c[i]));
            }
        }
        return new SeekMap.C2158a(nVar);
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.Mp3Extractor.AbstractC2167a
    /* renamed from: a */
    public long mo23030a(long j) {
        return this.f14418b[C2493ab.m20354a(this.f14419c, j, true, true)];
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    /* renamed from: b */
    public long mo22946b() {
        return this.f14420d;
    }
}
