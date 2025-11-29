package e.j.a.a.r0.i0;

import com.google.android.exoplayer2.Format;
import e.j.a.a.v0.j;
import e.j.a.a.v0.l;

/* compiled from: BaseMediaChunk.java */
/* loaded from: classes.dex */
public abstract class a extends l {
    public final long j;
    public final long k;
    public c l;
    public int[] m;

    public a(j jVar, l lVar, Format format, int i2, Object obj, long j, long j2, long j3, long j4, long j5) {
        super(jVar, lVar, format, i2, obj, j, j2, j5);
        this.j = j3;
        this.k = j4;
    }

    public void a(c cVar) {
        this.l = cVar;
        this.m = cVar.a();
    }

    public final c i() {
        return this.l;
    }

    public final int a(int i2) {
        return this.m[i2];
    }
}
