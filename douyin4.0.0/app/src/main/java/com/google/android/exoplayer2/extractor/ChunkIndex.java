package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.util.C2855ab;
import java.util.Arrays;

/* renamed from: com.google.android.exoplayer2.extractor.a */
/* loaded from: classes.dex */
public final class ChunkIndex implements SeekMap {

    /* renamed from: a */
    public final int f15848a;

    /* renamed from: b */
    public final int[] f15849b;

    /* renamed from: c */
    public final long[] f15850c;

    /* renamed from: d */
    public final long[] f15851d;

    /* renamed from: e */
    public final long[] f15852e;

    /* renamed from: f */
    private final long f15853f;

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    /* renamed from: a */
    public boolean mo25540a() {
        return true;
    }

    public ChunkIndex(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.f15849b = iArr;
        this.f15850c = jArr;
        this.f15851d = jArr2;
        this.f15852e = jArr3;
        this.f15848a = iArr.length;
        int i = this.f15848a;
        if (i > 0) {
            this.f15853f = jArr2[i - 1] + jArr3[i - 1];
        } else {
            this.f15853f = 0L;
        }
    }

    /* renamed from: a */
    public int m25834a(long j) {
        return C2855ab.m22939a(this.f15852e, j, true, true);
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    /* renamed from: b */
    public long mo25531b() {
        return this.f15853f;
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    /* renamed from: b */
    public SeekMap.C2520a mo25529b(long j) {
        int a = m25834a(j);
        SeekPoint nVar = new SeekPoint(this.f15852e[a], this.f15850c[a]);
        if (nVar.f16777b >= j || a == this.f15848a - 1) {
            return new SeekMap.C2520a(nVar);
        }
        int i = a + 1;
        return new SeekMap.C2520a(nVar, new SeekPoint(this.f15852e[i], this.f15850c[i]));
    }

    public String toString() {
        return "ChunkIndex(length=" + this.f15848a + ", sizes=" + Arrays.toString(this.f15849b) + ", offsets=" + Arrays.toString(this.f15850c) + ", timeUs=" + Arrays.toString(this.f15852e) + ", durationsUs=" + Arrays.toString(this.f15851d) + ")";
    }
}
