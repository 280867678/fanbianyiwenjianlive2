package e.j.a.a.m0;

import e.j.a.a.m0.o;
import e.j.a.a.w0.i0;
import java.util.Arrays;

/* compiled from: ChunkIndex.java */
/* loaded from: classes.dex */
public final class b implements o {

    /* renamed from: a  reason: collision with root package name */
    public final int f9198a;

    /* renamed from: b  reason: collision with root package name */
    public final int[] f9199b;

    /* renamed from: c  reason: collision with root package name */
    public final long[] f9200c;

    /* renamed from: d  reason: collision with root package name */
    public final long[] f9201d;

    /* renamed from: e  reason: collision with root package name */
    public final long[] f9202e;

    /* renamed from: f  reason: collision with root package name */
    public final long f9203f;

    public b(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.f9199b = iArr;
        this.f9200c = jArr;
        this.f9201d = jArr2;
        this.f9202e = jArr3;
        this.f9198a = iArr.length;
        int i2 = this.f9198a;
        if (i2 > 0) {
            this.f9203f = jArr2[i2 - 1] + jArr3[i2 - 1];
        } else {
            this.f9203f = 0L;
        }
    }

    @Override // e.j.a.a.m0.o
    public o.a b(long j) {
        int c2 = c(j);
        p pVar = new p(this.f9202e[c2], this.f9200c[c2]);
        if (pVar.f9245a >= j || c2 == this.f9198a - 1) {
            return new o.a(pVar);
        }
        int i2 = c2 + 1;
        return new o.a(pVar, new p(this.f9202e[i2], this.f9200c[i2]));
    }

    @Override // e.j.a.a.m0.o
    public boolean b() {
        return true;
    }

    public int c(long j) {
        return i0.b(this.f9202e, j, true, true);
    }

    public String toString() {
        return "ChunkIndex(length=" + this.f9198a + ", sizes=" + Arrays.toString(this.f9199b) + ", offsets=" + Arrays.toString(this.f9200c) + ", timeUs=" + Arrays.toString(this.f9202e) + ", durationsUs=" + Arrays.toString(this.f9201d) + ")";
    }

    @Override // e.j.a.a.m0.o
    public long c() {
        return this.f9203f;
    }
}
