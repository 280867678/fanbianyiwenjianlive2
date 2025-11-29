package com.google.android.exoplayer2.extractor.mp4;

import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2493ab;

/* renamed from: com.google.android.exoplayer2.extractor.mp4.i */
/* loaded from: classes.dex */
final class TrackSampleTable {

    /* renamed from: a */
    public final Track f14742a;

    /* renamed from: b */
    public final int f14743b;

    /* renamed from: c */
    public final long[] f14744c;

    /* renamed from: d */
    public final int[] f14745d;

    /* renamed from: e */
    public final int f14746e;

    /* renamed from: f */
    public final long[] f14747f;

    /* renamed from: g */
    public final int[] f14748g;

    /* renamed from: h */
    public final long f14749h;

    public TrackSampleTable(Track track, long[] jArr, int[] iArr, int i, long[] jArr2, int[] iArr2, long j) {
        boolean z = true;
        Assertions.m20402a(iArr.length == jArr2.length);
        Assertions.m20402a(jArr.length == jArr2.length);
        Assertions.m20402a(iArr2.length != jArr2.length ? false : z);
        this.f14742a = track;
        this.f14744c = jArr;
        this.f14745d = iArr;
        this.f14746e = i;
        this.f14747f = jArr2;
        this.f14748g = iArr2;
        this.f14749h = j;
        this.f14743b = jArr.length;
    }

    /* renamed from: a */
    public int m22898a(long j) {
        for (int a = C2493ab.m20354a(this.f14747f, j, true, false); a >= 0; a--) {
            if ((this.f14748g[a] & 1) != 0) {
                return a;
            }
        }
        return -1;
    }

    /* renamed from: b */
    public int m22897b(long j) {
        for (int b = C2493ab.m20338b(this.f14747f, j, true, false); b < this.f14747f.length; b++) {
            if ((this.f14748g[b] & 1) != 0) {
                return b;
            }
        }
        return -1;
    }
}
