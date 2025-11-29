package com.google.android.exoplayer2.extractor.mp4;

import com.google.android.exoplayer2.util.a;
import com.google.android.exoplayer2.util.a0;

/* compiled from: TrackSampleTable.java */
/* loaded from: classes.dex */
final class l {
    public final i a;
    public final int b;
    public final long[] c;
    public final int[] d;
    public final int e;
    public final long[] f;
    public final int[] g;
    public final long h;

    public l(i iVar, long[] jArr, int[] iArr, int i, long[] jArr2, int[] iArr2, long j) {
        boolean z = true;
        a.a(iArr.length == jArr2.length);
        a.a(jArr.length == jArr2.length);
        a.a(iArr2.length != jArr2.length ? false : z);
        this.a = iVar;
        this.c = jArr;
        this.d = iArr;
        this.e = i;
        this.f = jArr2;
        this.g = iArr2;
        this.h = j;
        this.b = jArr.length;
    }

    public int a(long j) {
        for (int b = a0.b(this.f, j, true, false); b >= 0; b--) {
            if ((this.g[b] & 1) != 0) {
                return b;
            }
        }
        return -1;
    }

    public int b(long j) {
        for (int a = a0.a(this.f, j, true, false); a < this.f.length; a++) {
            if ((this.g[a] & 1) != 0) {
                return a;
            }
        }
        return -1;
    }
}
