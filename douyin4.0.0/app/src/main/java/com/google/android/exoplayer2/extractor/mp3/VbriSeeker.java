package com.google.android.exoplayer2.extractor.mp3;

import android.util.Log;
import com.google.android.exoplayer2.extractor.MpegAudioHeader;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.SeekPoint;
import com.google.android.exoplayer2.extractor.mp3.Mp3Extractor;
import com.google.android.exoplayer2.util.C2855ab;
import com.google.android.exoplayer2.util.ParsableByteArray;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.exoplayer2.extractor.mp3.b */
/* loaded from: classes.dex */
public final class VbriSeeker implements Mp3Extractor.AbstractC2529a {

    /* renamed from: a */
    private static final String f16443a = "VbriSeeker";

    /* renamed from: b */
    private final long[] f16444b;

    /* renamed from: c */
    private final long[] f16445c;

    /* renamed from: d */
    private final long f16446d;

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    /* renamed from: a */
    public boolean mo25540a() {
        return true;
    }

    /* renamed from: a */
    public static VbriSeeker m25617a(long j, long j2, MpegAudioHeader kVar, ParsableByteArray qVar) {
        int i;
        qVar.m22773d(10);
        int s = qVar.m22756s();
        if (s <= 0) {
            return null;
        }
        int i2 = kVar.f16123e;
        long d = C2855ab.m22916d(s, 1000000 * (i2 >= 32000 ? 1152 : 576), i2);
        int i3 = qVar.m22766i();
        int i4 = qVar.m22766i();
        int i5 = qVar.m22766i();
        qVar.m22773d(2);
        long j3 = j2 + kVar.f16122d;
        long[] jArr = new long[i3];
        long[] jArr2 = new long[i3];
        int i6 = 0;
        long j4 = j2;
        while (i6 < i3) {
            jArr[i6] = (i6 * d) / i3;
            jArr2[i6] = Math.max(j4, j3);
            switch (i5) {
                case 1:
                    i = qVar.m22767h();
                    break;
                case 2:
                    i = qVar.m22766i();
                    break;
                case 3:
                    i = qVar.m22762m();
                    break;
                case 4:
                    i = qVar.m22750y();
                    break;
                default:
                    return null;
            }
            j4 += i * i4;
            i6++;
            d = d;
        }
        if (!(j == -1 || j == j4)) {
            Log.w(f16443a, "VBRI data size mismatch: " + j + ", " + j4);
        }
        return new VbriSeeker(jArr, jArr2, d);
    }

    private VbriSeeker(long[] jArr, long[] jArr2, long j) {
        this.f16444b = jArr;
        this.f16445c = jArr2;
        this.f16446d = j;
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    /* renamed from: b */
    public SeekMap.C2520a mo25529b(long j) {
        int a = C2855ab.m22939a(this.f16444b, j, true, true);
        SeekPoint nVar = new SeekPoint(this.f16444b[a], this.f16445c[a]);
        if (nVar.f16777b < j) {
            long[] jArr = this.f16444b;
            if (a != jArr.length - 1) {
                int i = a + 1;
                return new SeekMap.C2520a(nVar, new SeekPoint(jArr[i], this.f16445c[i]));
            }
        }
        return new SeekMap.C2520a(nVar);
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.Mp3Extractor.AbstractC2529a
    /* renamed from: a */
    public long mo25615a(long j) {
        return this.f16444b[C2855ab.m22939a(this.f16445c, j, true, true)];
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    /* renamed from: b */
    public long mo25531b() {
        return this.f16446d;
    }
}
