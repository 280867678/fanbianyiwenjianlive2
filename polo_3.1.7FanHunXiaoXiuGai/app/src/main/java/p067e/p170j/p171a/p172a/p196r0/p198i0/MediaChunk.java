package p067e.p170j.p171a.p172a.p196r0.p198i0;

import com.google.android.exoplayer2.Format;
import p067e.p170j.p171a.p172a.p217v0.AbstractC4625j;
import p067e.p170j.p171a.p172a.p217v0.DataSpec;
import p067e.p170j.p171a.p172a.p219w0.Assertions;

/* renamed from: e.j.a.a.r0.i0.l */
/* loaded from: classes.dex */
public abstract class MediaChunk extends Chunk {

    /* renamed from: i */
    public final long f15046i;

    public MediaChunk(AbstractC4625j jVar, DataSpec lVar, Format format, int i, Object obj, long j, long j2, long j3) {
        super(jVar, lVar, 1, format, i, obj, j, j2);
        Assertions.m6345a(format);
        this.f15046i = j3;
    }

    /* renamed from: g */
    public long mo7527g() {
        long j = this.f15046i;
        if (j != -1) {
            return 1 + j;
        }
        return -1L;
    }

    /* renamed from: h */
    public abstract boolean mo7296h();
}
