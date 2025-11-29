package com.google.android.exoplayer2.extractor.mp4;

import com.google.android.exoplayer2.util.C6808a;
import com.google.android.exoplayer2.util.C6812ad;

/* renamed from: com.google.android.exoplayer2.extractor.mp4.l */
/* loaded from: classes4.dex */
final class C6232l {

    /* renamed from: a */
    public final C6228i f19284a;

    /* renamed from: b */
    public final int f19285b;

    /* renamed from: c */
    public final long[] f19286c;

    /* renamed from: d */
    public final int[] f19287d;

    /* renamed from: e */
    public final int f19288e;

    /* renamed from: f */
    public final long[] f19289f;

    /* renamed from: g */
    public final int[] f19290g;

    /* renamed from: h */
    public final long f19291h;

    public C6232l(C6228i iVar, long[] jArr, int[] iArr, int i, long[] jArr2, int[] iArr2, long j) {
        boolean z = true;
        C6808a.m47824a(iArr.length == jArr2.length);
        C6808a.m47824a(jArr.length == jArr2.length);
        C6808a.m47824a(iArr2.length != jArr2.length ? false : z);
        this.f19284a = iVar;
        this.f19286c = jArr;
        this.f19287d = iArr;
        this.f19288e = i;
        this.f19289f = jArr2;
        this.f19290g = iArr2;
        this.f19291h = j;
        this.f19285b = jArr.length;
    }

    /* renamed from: a */
    public int m50152a(long j) {
        for (int a = C6812ad.m47762a(this.f19289f, j, true, false); a >= 0; a--) {
            if ((this.f19290g[a] & 1) != 0) {
                return a;
            }
        }
        return -1;
    }

    /* renamed from: b */
    public int m50151b(long j) {
        for (int b = C6812ad.m47746b(this.f19289f, j, true, false); b < this.f19289f.length; b++) {
            if ((this.f19290g[b] & 1) != 0) {
                return b;
            }
        }
        return -1;
    }
}
