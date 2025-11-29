package com.google.android.exoplayer2.extractor.mp4;

import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2855ab;

/* renamed from: com.google.android.exoplayer2.extractor.mp4.i */
/* loaded from: classes.dex */
final class TrackSampleTable {

    /* renamed from: a */
    public final Track f16768a;

    /* renamed from: b */
    public final int f16769b;

    /* renamed from: c */
    public final long[] f16770c;

    /* renamed from: d */
    public final int[] f16771d;

    /* renamed from: e */
    public final int f16772e;

    /* renamed from: f */
    public final long[] f16773f;

    /* renamed from: g */
    public final int[] f16774g;

    /* renamed from: h */
    public final long f16775h;

    public TrackSampleTable(Track track, long[] jArr, int[] iArr, int i, long[] jArr2, int[] iArr2, long j) {
        boolean z = true;
        Assertions.m22987a(iArr.length == jArr2.length);
        Assertions.m22987a(jArr.length == jArr2.length);
        Assertions.m22987a(iArr2.length != jArr2.length ? false : z);
        this.f16768a = track;
        this.f16770c = jArr;
        this.f16771d = iArr;
        this.f16772e = i;
        this.f16773f = jArr2;
        this.f16774g = iArr2;
        this.f16775h = j;
        this.f16769b = jArr.length;
    }

    /* renamed from: a */
    public int m25483a(long j) {
        for (int a = C2855ab.m22939a(this.f16773f, j, true, false); a >= 0; a--) {
            if ((this.f16774g[a] & 1) != 0) {
                return a;
            }
        }
        return -1;
    }

    /* renamed from: b */
    public int m25482b(long j) {
        for (int b = C2855ab.m22923b(this.f16773f, j, true, false); b < this.f16773f.length; b++) {
            if ((this.f16774g[b] & 1) != 0) {
                return b;
            }
        }
        return -1;
    }
}
