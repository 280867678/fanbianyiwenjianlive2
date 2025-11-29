package tencent.p057b6;

import java.io.IOException;
import tencent.p120d5.DefaultExtractorInput;
import tencent.p679v4.Format;
import tencent.p681v6.C5817h0;
import tencent.p712w6.AbstractC6127k;
import tencent.p712w6.DataSpec;
import tencent.p712w6.StatsDataSource;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.b6.k */
/* loaded from: classes.dex */
public class ContainerMediaChunk extends BaseMediaChunk {

    /* renamed from: o */
    public final int f5922o;

    /* renamed from: p */
    public final long f5923p;

    /* renamed from: q */
    public final ChunkExtractor f5924q;

    /* renamed from: r */
    public long f5925r;

    /* renamed from: s */
    public volatile boolean f5926s;

    /* renamed from: t */
    public boolean f5927t;

    public ContainerMediaChunk(AbstractC6127k kVar, DataSpec mVar, Format y0Var, int i, Object obj, long j, long j2, long j3, long j4, long j5, int i2, long j6, ChunkExtractor gVar) {
        super(kVar, mVar, y0Var, i, obj, j, j2, j3, j4, j5);
        this.f5922o = i2;
        this.f5923p = j6;
        this.f5924q = gVar;
    }

    @Override // tencent.p712w6.Loader.AbstractC6146e
    /* renamed from: a */
    public final void mo321a() {
        if (this.f5925r == 0) {
            BaseMediaChunkOutput dVar = this.f5860m;
            C5817h0.m2418v(dVar);
            dVar.m9734a(this.f5923p);
            ChunkExtractor gVar = this.f5924q;
            long j = this.f5858k;
            long j2 = -9223372036854775807L;
            long j3 = j == -9223372036854775807L ? -9223372036854775807L : j - this.f5923p;
            long j4 = this.f5859l;
            if (j4 != -9223372036854775807L) {
                j2 = j4 - this.f5923p;
            }
            ((BundledChunkExtractor) gVar).m9732b(dVar, j3, j2);
        }
        try {
            DataSpec d = this.f5885b.m1881d(this.f5925r);
            StatsDataSource b0Var = this.f5892i;
            DefaultExtractorInput dVar2 = new DefaultExtractorInput(b0Var, d.f23479f, b0Var.mo226a(d));
            while (!this.f5926s && ((BundledChunkExtractor) this.f5924q).m9731c(dVar2)) {
            }
            this.f5925r = dVar2.f7256d - this.f5885b.f23479f;
            this.f5927t = !this.f5926s;
        } finally {
            StatsDataSource b0Var2 = this.f5892i;
            int i = C6958m0.f26345a;
            if (b0Var2 != null) {
                try {
                    b0Var2.f23431a.close();
                } catch (IOException unused) {
                }
            }
        }
    }

    @Override // tencent.p712w6.Loader.AbstractC6146e
    /* renamed from: b */
    public final void mo320b() {
        this.f5926s = true;
    }

    @Override // tencent.p057b6.MediaChunk
    /* renamed from: c */
    public long mo9717c() {
        return this.f5934j + this.f5922o;
    }

    @Override // tencent.p057b6.MediaChunk
    /* renamed from: d */
    public boolean mo8929d() {
        return this.f5927t;
    }
}
