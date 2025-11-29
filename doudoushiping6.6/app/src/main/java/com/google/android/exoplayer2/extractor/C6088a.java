package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.extractor.AbstractC6199m;
import com.google.android.exoplayer2.util.C6812ad;
import java.util.Arrays;

/* renamed from: com.google.android.exoplayer2.extractor.a */
/* loaded from: classes4.dex */
public final class C6088a implements AbstractC6199m {

    /* renamed from: a */
    public final int f17966a;

    /* renamed from: b */
    public final int[] f17967b;

    /* renamed from: c */
    public final long[] f17968c;

    /* renamed from: d */
    public final long[] f17969d;

    /* renamed from: e */
    public final long[] f17970e;

    /* renamed from: f */
    private final long f17971f;

    @Override // com.google.android.exoplayer2.extractor.AbstractC6199m
    /* renamed from: a */
    public boolean mo50192a() {
        return true;
    }

    public C6088a(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.f17967b = iArr;
        this.f17968c = jArr;
        this.f17969d = jArr2;
        this.f17970e = jArr3;
        this.f17966a = iArr.length;
        int i = this.f17966a;
        if (i > 0) {
            this.f17971f = jArr2[i - 1] + jArr3[i - 1];
        } else {
            this.f17971f = 0L;
        }
    }

    /* renamed from: a */
    public int m50614a(long j) {
        return C6812ad.m47762a(this.f17970e, j, true, true);
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6199m
    /* renamed from: b */
    public long mo50183b() {
        return this.f17971f;
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6199m
    /* renamed from: b */
    public AbstractC6199m.C6200a mo50181b(long j) {
        int a = m50614a(j);
        C6233n nVar = new C6233n(this.f17970e[a], this.f17968c[a]);
        if (nVar.f19293b >= j || a == this.f17966a - 1) {
            return new AbstractC6199m.C6200a(nVar);
        }
        int i = a + 1;
        return new AbstractC6199m.C6200a(nVar, new C6233n(this.f17970e[i], this.f17968c[i]));
    }

    public String toString() {
        return "ChunkIndex(length=" + this.f17966a + ", sizes=" + Arrays.toString(this.f17967b) + ", offsets=" + Arrays.toString(this.f17968c) + ", timeUs=" + Arrays.toString(this.f17970e) + ", durationsUs=" + Arrays.toString(this.f17969d) + ")";
    }
}
