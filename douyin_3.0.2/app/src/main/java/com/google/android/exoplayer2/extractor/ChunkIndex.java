package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.util.C2493ab;
import java.util.Arrays;

/* renamed from: com.google.android.exoplayer2.extractor.a */
/* loaded from: classes.dex */
public final class ChunkIndex implements SeekMap {

    /* renamed from: a */
    public final int f13822a;

    /* renamed from: b */
    public final int[] f13823b;

    /* renamed from: c */
    public final long[] f13824c;

    /* renamed from: d */
    public final long[] f13825d;

    /* renamed from: e */
    public final long[] f13826e;

    /* renamed from: f */
    private final long f13827f;

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    /* renamed from: a */
    public boolean mo22955a() {
        return true;
    }

    public ChunkIndex(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.f13823b = iArr;
        this.f13824c = jArr;
        this.f13825d = jArr2;
        this.f13826e = jArr3;
        this.f13822a = iArr.length;
        int i = this.f13822a;
        if (i > 0) {
            this.f13827f = jArr2[i - 1] + jArr3[i - 1];
        } else {
            this.f13827f = 0L;
        }
    }

    /* renamed from: a */
    public int m23249a(long j) {
        return C2493ab.m20354a(this.f13826e, j, true, true);
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    /* renamed from: b */
    public long mo22946b() {
        return this.f13827f;
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    /* renamed from: b */
    public SeekMap.C2158a mo22944b(long j) {
        int a = m23249a(j);
        SeekPoint nVar = new SeekPoint(this.f13826e[a], this.f13824c[a]);
        if (nVar.f14751b >= j || a == this.f13822a - 1) {
            return new SeekMap.C2158a(nVar);
        }
        int i = a + 1;
        return new SeekMap.C2158a(nVar, new SeekPoint(this.f13826e[i], this.f13824c[i]));
    }

    public String toString() {
        return "ChunkIndex(length=" + this.f13822a + ", sizes=" + Arrays.toString(this.f13823b) + ", offsets=" + Arrays.toString(this.f13824c) + ", timeUs=" + Arrays.toString(this.f13826e) + ", durationsUs=" + Arrays.toString(this.f13825d) + ")";
    }
}
