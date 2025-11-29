package tencent.p057b6;

import java.util.Objects;
import tencent.p679v4.Format;
import tencent.p712w6.AbstractC6127k;
import tencent.p712w6.DataSpec;

/* renamed from: tencent.b6.n */
/* loaded from: classes.dex */
public abstract class MediaChunk extends Chunk {

    /* renamed from: j */
    public final long f5934j;

    public MediaChunk(AbstractC6127k kVar, DataSpec mVar, Format y0Var, int i, Object obj, long j, long j2, long j3) {
        super(kVar, mVar, 1, y0Var, i, obj, j, j2);
        Objects.requireNonNull(y0Var);
        this.f5934j = j3;
    }

    /* renamed from: c */
    public long mo9717c() {
        long j = this.f5934j;
        if (j != -1) {
            return 1 + j;
        }
        return -1L;
    }

    /* renamed from: d */
    public abstract boolean mo8929d();
}
