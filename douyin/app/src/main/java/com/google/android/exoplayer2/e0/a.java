package com.google.android.exoplayer2.e0;

import com.google.android.exoplayer2.e0.m;
import com.google.android.exoplayer2.util.b0;
import java.util.Arrays;

/* compiled from: ChunkIndex.java */
/* loaded from: classes.dex */
public final class a implements m {

    /* renamed from: d  reason: collision with root package name */
    public final int f4619d;
    public final int[] e;
    public final long[] f;
    public final long[] g;
    public final long[] h;
    private final long i;

    public a(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.e = iArr;
        this.f = jArr;
        this.g = jArr2;
        this.h = jArr3;
        this.f4619d = iArr.length;
        int i = this.f4619d;
        if (i > 0) {
            this.i = jArr2[i - 1] + jArr3[i - 1];
        } else {
            this.i = 0L;
        }
    }

    @Override // com.google.android.exoplayer2.e0.m
    public boolean a() {
        return true;
    }

    @Override // com.google.android.exoplayer2.e0.m
    public long b() {
        return this.i;
    }

    public int c(long j) {
        return b0.b(this.h, j, true, true);
    }

    public String toString() {
        return "ChunkIndex(length=" + this.f4619d + ", sizes=" + Arrays.toString(this.e) + ", offsets=" + Arrays.toString(this.f) + ", timeUs=" + Arrays.toString(this.h) + ", durationsUs=" + Arrays.toString(this.g) + ")";
    }

    @Override // com.google.android.exoplayer2.e0.m
    public m.a b(long j) {
        int c2 = c(j);
        n nVar = new n(this.h[c2], this.f[c2]);
        if (nVar.f4645a >= j || c2 == this.f4619d - 1) {
            return new m.a(nVar);
        }
        int i = c2 + 1;
        return new m.a(nVar, new n(this.h[i], this.f[i]));
    }
}
