package tencent.p057b6;

import tencent.p679v4.Format;
import tencent.p681v6.C5817h0;
import tencent.p712w6.AbstractC6127k;
import tencent.p712w6.DataSpec;

/* renamed from: tencent.b6.b */
/* loaded from: classes.dex */
public abstract class BaseMediaChunk extends MediaChunk {

    /* renamed from: k */
    public final long f5858k;

    /* renamed from: l */
    public final long f5859l;

    /* renamed from: m */
    public BaseMediaChunkOutput f5860m;

    /* renamed from: n */
    public int[] f5861n;

    public BaseMediaChunk(AbstractC6127k kVar, DataSpec mVar, Format y0Var, int i, Object obj, long j, long j2, long j3, long j4, long j5) {
        super(kVar, mVar, y0Var, i, obj, j, j2, j5);
        this.f5858k = j3;
        this.f5859l = j4;
    }

    /* renamed from: e */
    public final int m9736e(int i) {
        int[] iArr = this.f5861n;
        C5817h0.m2418v(iArr);
        return iArr[i];
    }
}
