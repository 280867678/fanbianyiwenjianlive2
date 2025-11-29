package p067e.p170j.p171a.p172a.p196r0.p198i0;

import com.google.android.exoplayer2.Format;
import p067e.p170j.p171a.p172a.p217v0.AbstractC4625j;
import p067e.p170j.p171a.p172a.p217v0.DataSpec;

/* renamed from: e.j.a.a.r0.i0.a */
/* loaded from: classes.dex */
public abstract class BaseMediaChunk extends MediaChunk {

    /* renamed from: j */
    public final long f14974j;

    /* renamed from: k */
    public final long f14975k;

    /* renamed from: l */
    public BaseMediaChunkOutput f14976l;

    /* renamed from: m */
    public int[] f14977m;

    public BaseMediaChunk(AbstractC4625j jVar, DataSpec lVar, Format format, int i, Object obj, long j, long j2, long j3, long j4, long j5) {
        super(jVar, lVar, format, i, obj, j, j2, j5);
        this.f14974j = j3;
        this.f14975k = j4;
    }

    /* renamed from: a */
    public void m7569a(BaseMediaChunkOutput cVar) {
        this.f14976l = cVar;
        this.f14977m = cVar.m7567a();
    }

    /* renamed from: i */
    public final BaseMediaChunkOutput m7568i() {
        return this.f14976l;
    }

    /* renamed from: a */
    public final int m7570a(int i) {
        return this.f14977m[i];
    }
}
