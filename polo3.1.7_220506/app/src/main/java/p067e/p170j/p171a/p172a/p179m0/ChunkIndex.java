package p067e.p170j.p171a.p172a.p179m0;

import java.util.Arrays;
import p067e.p170j.p171a.p172a.p179m0.SeekMap;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;

/* renamed from: e.j.a.a.m0.b */
/* loaded from: classes.dex */
public final class ChunkIndex implements SeekMap {

    /* renamed from: a */
    public final int f13826a;

    /* renamed from: b */
    public final int[] f13827b;

    /* renamed from: c */
    public final long[] f13828c;

    /* renamed from: d */
    public final long[] f13829d;

    /* renamed from: e */
    public final long[] f13830e;

    /* renamed from: f */
    public final long f13831f;

    public ChunkIndex(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.f13827b = iArr;
        this.f13828c = jArr;
        this.f13829d = jArr2;
        this.f13830e = jArr3;
        this.f13826a = iArr.length;
        int i = this.f13826a;
        if (i > 0) {
            this.f13831f = jArr2[i - 1] + jArr3[i - 1];
        } else {
            this.f13831f = 0L;
        }
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.SeekMap
    /* renamed from: b */
    public SeekMap.C4409a mo7801b(long j) {
        int c = m8309c(j);
        SeekPoint pVar = new SeekPoint(this.f13830e[c], this.f13828c[c]);
        if (pVar.f13879a >= j || c == this.f13826a - 1) {
            return new SeekMap.C4409a(pVar);
        }
        int i = c + 1;
        return new SeekMap.C4409a(pVar, new SeekPoint(this.f13830e[i], this.f13828c[i]));
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.SeekMap
    /* renamed from: b */
    public boolean mo7802b() {
        return true;
    }

    /* renamed from: c */
    public int m8309c(long j) {
        return C4643i0.m6235b(this.f13830e, j, true, true);
    }

    public String toString() {
        return "ChunkIndex(length=" + this.f13826a + ", sizes=" + Arrays.toString(this.f13827b) + ", offsets=" + Arrays.toString(this.f13828c) + ", timeUs=" + Arrays.toString(this.f13830e) + ", durationsUs=" + Arrays.toString(this.f13829d) + ")";
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.SeekMap
    /* renamed from: c */
    public long mo7800c() {
        return this.f13831f;
    }
}
