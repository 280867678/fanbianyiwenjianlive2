package com.google.android.exoplayer2.extractor.mp4;

import com.google.android.exoplayer2.util.a;
import com.google.android.exoplayer2.util.b0;

/* compiled from: TrackSampleTable.java */
/* loaded from: classes.dex */
final class i {

    /* renamed from: a  reason: collision with root package name */
    public final Track f4815a;

    /* renamed from: b  reason: collision with root package name */
    public final int f4816b;

    /* renamed from: c  reason: collision with root package name */
    public final long[] f4817c;

    /* renamed from: d  reason: collision with root package name */
    public final int[] f4818d;
    public final int e;
    public final long[] f;
    public final int[] g;
    public final long h;

    public i(Track track, long[] jArr, int[] iArr, int i, long[] jArr2, int[] iArr2, long j) {
        boolean z = true;
        a.a(iArr.length == jArr2.length);
        a.a(jArr.length == jArr2.length);
        a.a(iArr2.length != jArr2.length ? false : z);
        this.f4815a = track;
        this.f4817c = jArr;
        this.f4818d = iArr;
        this.e = i;
        this.f = jArr2;
        this.g = iArr2;
        this.h = j;
        this.f4816b = jArr.length;
    }

    public int a(long j) {
        for (int b2 = b0.b(this.f, j, true, false); b2 >= 0; b2--) {
            if ((this.g[b2] & 1) != 0) {
                return b2;
            }
        }
        return -1;
    }

    public int b(long j) {
        for (int a2 = b0.a(this.f, j, true, false); a2 < this.f.length; a2++) {
            if ((this.g[a2] & 1) != 0) {
                return a2;
            }
        }
        return -1;
    }
}
