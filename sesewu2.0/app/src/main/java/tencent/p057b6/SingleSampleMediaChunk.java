package tencent.p057b6;

import java.io.IOException;
import tencent.p120d5.DefaultExtractorInput;
import tencent.p120d5.TrackOutput;
import tencent.p679v4.Format;
import tencent.p681v6.C5817h0;
import tencent.p712w6.AbstractC6127k;
import tencent.p712w6.DataSpec;
import tencent.p712w6.StatsDataSource;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.b6.p */
/* loaded from: classes.dex */
public final class SingleSampleMediaChunk extends BaseMediaChunk {

    /* renamed from: o */
    public final int f5936o;

    /* renamed from: p */
    public final Format f5937p;

    /* renamed from: q */
    public long f5938q;

    /* renamed from: r */
    public boolean f5939r;

    public SingleSampleMediaChunk(AbstractC6127k kVar, DataSpec mVar, Format y0Var, int i, Object obj, long j, long j2, long j3, int i2, Format y0Var2) {
        super(kVar, mVar, y0Var, i, obj, j, j2, -9223372036854775807L, -9223372036854775807L, j3);
        this.f5936o = i2;
        this.f5937p = y0Var2;
    }

    @Override // tencent.p712w6.Loader.AbstractC6146e
    /* renamed from: a */
    public void mo321a() {
        BaseMediaChunkOutput dVar = this.f5860m;
        C5817h0.m2418v(dVar);
        dVar.m9734a(0L);
        TrackOutput b = dVar.m9733b(0, this.f5936o);
        b.mo297d(this.f5937p);
        try {
            long a = this.f5892i.mo226a(this.f5885b.m1881d(this.f5938q));
            if (a != -1) {
                a += this.f5938q;
            }
            DefaultExtractorInput dVar2 = new DefaultExtractorInput(this.f5892i, this.f5938q, a);
            for (int i = 0; i != -1; i = b.m9211f(dVar2, Integer.MAX_VALUE, true)) {
                this.f5938q += i;
            }
            b.mo298c(this.f5890g, 1, (int) this.f5938q, 0, null);
            this.f5939r = true;
        } finally {
            StatsDataSource b0Var = this.f5892i;
            int i2 = C6958m0.f26345a;
            if (b0Var != null) {
                try {
                    b0Var.f23431a.close();
                } catch (IOException unused) {
                }
            }
        }
    }

    @Override // tencent.p712w6.Loader.AbstractC6146e
    /* renamed from: b */
    public void mo320b() {
    }

    @Override // tencent.p057b6.MediaChunk
    /* renamed from: d */
    public boolean mo8929d() {
        return this.f5939r;
    }
}
