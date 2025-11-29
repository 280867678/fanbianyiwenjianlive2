package com.google.android.exoplayer2.extractor.p199c;

import android.util.Log;
import com.google.android.exoplayer2.extractor.AbstractC6199m;
import com.google.android.exoplayer2.extractor.C6197k;
import com.google.android.exoplayer2.extractor.C6233n;
import com.google.android.exoplayer2.extractor.p199c.C6108b;
import com.google.android.exoplayer2.util.C6812ad;
import com.google.android.exoplayer2.util.C6836r;

/* renamed from: com.google.android.exoplayer2.extractor.c.c */
/* loaded from: classes4.dex */
final class C6112c implements C6108b.AbstractC6111b {

    /* renamed from: a */
    private static final String f18316a = "VbriSeeker";

    /* renamed from: b */
    private final long[] f18317b;

    /* renamed from: c */
    private final long[] f18318c;

    /* renamed from: d */
    private final long f18319d;

    @Override // com.google.android.exoplayer2.extractor.AbstractC6199m
    /* renamed from: a */
    public boolean mo50192a() {
        return true;
    }

    /* renamed from: a */
    public static C6112c m50524a(long j, long j2, C6197k kVar, C6836r rVar) {
        int i;
        rVar.m47594d(10);
        int s = rVar.m47577s();
        if (s <= 0) {
            return null;
        }
        int i2 = kVar.f18960e;
        long d = C6812ad.m47739d(s, 1000000 * (i2 >= 32000 ? 1152 : 576), i2);
        int i3 = rVar.m47587i();
        int i4 = rVar.m47587i();
        int i5 = rVar.m47587i();
        rVar.m47594d(2);
        long j3 = j2 + kVar.f18959d;
        long[] jArr = new long[i3];
        long[] jArr2 = new long[i3];
        int i6 = 0;
        long j4 = j2;
        while (i6 < i3) {
            long j5 = i6 * d;
            d = d;
            jArr[i6] = j5 / i3;
            long j6 = j3;
            jArr2[i6] = Math.max(j4, j6);
            if (i5 == 1) {
                i = rVar.m47588h();
            } else if (i5 == 2) {
                i = rVar.m47587i();
            } else if (i5 == 3) {
                i = rVar.m47583m();
            } else if (i5 != 4) {
                return null;
            } else {
                i = rVar.m47571y();
            }
            j4 += i * i4;
            i6++;
            j3 = j6;
        }
        long j7 = d;
        if (!(j == -1 || j == j4)) {
            Log.w(f18316a, "VBRI data size mismatch: " + j + ", " + j4);
        }
        return new C6112c(jArr, jArr2, j7);
    }

    private C6112c(long[] jArr, long[] jArr2, long j) {
        this.f18317b = jArr;
        this.f18318c = jArr2;
        this.f18319d = j;
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6199m
    /* renamed from: b */
    public AbstractC6199m.C6200a mo50181b(long j) {
        int a = C6812ad.m47762a(this.f18317b, j, true, true);
        C6233n nVar = new C6233n(this.f18317b[a], this.f18318c[a]);
        if (nVar.f19293b < j) {
            long[] jArr = this.f18317b;
            if (a != jArr.length - 1) {
                int i = a + 1;
                return new AbstractC6199m.C6200a(nVar, new C6233n(jArr[i], this.f18318c[i]));
            }
        }
        return new AbstractC6199m.C6200a(nVar);
    }

    @Override // com.google.android.exoplayer2.extractor.p199c.C6108b.AbstractC6111b
    /* renamed from: a */
    public long mo50522a(long j) {
        return this.f18317b[C6812ad.m47762a(this.f18318c, j, true, true)];
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6199m
    /* renamed from: b */
    public long mo50183b() {
        return this.f18319d;
    }
}
