package com.google.android.exoplayer2.extractor.mp4;

import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;

/* loaded from: classes.dex */
public final class TrackSampleTable {

    /* renamed from: a */
    public final Track f15558a;

    /* renamed from: b */
    public final int f15559b;

    /* renamed from: c */
    public final long[] f15560c;

    /* renamed from: d */
    public final int[] f15561d;

    /* renamed from: e */
    public final int f15562e;

    /* renamed from: f */
    public final long[] f15563f;

    /* renamed from: g */
    public final int[] f15564g;

    /* renamed from: h */
    public final long f15565h;

    public TrackSampleTable(Track track, long[] jArr, int[] iArr, int i, long[] jArr2, int[] iArr2, long j) {
        boolean z = false;
        Assertions.m25714a(iArr.length == jArr2.length);
        Assertions.m25714a(jArr.length == jArr2.length);
        Assertions.m25714a(iArr2.length == jArr2.length ? true : z);
        this.f15558a = track;
        this.f15560c = jArr;
        this.f15561d = iArr;
        this.f15562e = i;
        this.f15563f = jArr2;
        this.f15564g = iArr2;
        this.f15565h = j;
        this.f15559b = jArr.length;
        if (iArr2.length > 0) {
            int length = iArr2.length - 1;
            iArr2[length] = iArr2[length] | 536870912;
        }
    }

    /* renamed from: a */
    public int m28973a(long j) {
        for (int b = Util.m25288b(this.f15563f, j, true, false); b >= 0; b--) {
            if ((this.f15564g[b] & 1) != 0) {
                return b;
            }
        }
        return -1;
    }

    /* renamed from: b */
    public int m28972b(long j) {
        for (int a = Util.m25314a(this.f15563f, j, true, false); a < this.f15563f.length; a++) {
            if ((this.f15564g[a] & 1) != 0) {
                return a;
            }
        }
        return -1;
    }
}
