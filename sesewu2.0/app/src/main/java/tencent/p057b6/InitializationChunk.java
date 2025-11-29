package tencent.p057b6;

import java.io.IOException;
import tencent.p057b6.ChunkExtractor;
import tencent.p120d5.DefaultExtractorInput;
import tencent.p679v4.Format;
import tencent.p712w6.AbstractC6127k;
import tencent.p712w6.DataSpec;
import tencent.p712w6.StatsDataSource;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.b6.m */
/* loaded from: classes.dex */
public final class InitializationChunk extends Chunk {

    /* renamed from: j */
    public final ChunkExtractor f5930j;

    /* renamed from: k */
    public ChunkExtractor.AbstractC1037b f5931k;

    /* renamed from: l */
    public long f5932l;

    /* renamed from: m */
    public volatile boolean f5933m;

    public InitializationChunk(AbstractC6127k kVar, DataSpec mVar, Format y0Var, int i, Object obj, ChunkExtractor gVar) {
        super(kVar, mVar, 2, y0Var, i, obj, -9223372036854775807L, -9223372036854775807L);
        this.f5930j = gVar;
    }

    @Override // tencent.p712w6.Loader.AbstractC6146e
    /* renamed from: a */
    public void mo321a() {
        if (this.f5932l == 0) {
            ((BundledChunkExtractor) this.f5930j).m9732b(this.f5931k, -9223372036854775807L, -9223372036854775807L);
        }
        try {
            DataSpec d = this.f5885b.m1881d(this.f5932l);
            StatsDataSource b0Var = this.f5892i;
            DefaultExtractorInput dVar = new DefaultExtractorInput(b0Var, d.f23479f, b0Var.mo226a(d));
            while (!this.f5933m && ((BundledChunkExtractor) this.f5930j).m9731c(dVar)) {
            }
            this.f5932l = dVar.f7256d - this.f5885b.f23479f;
            StatsDataSource b0Var2 = this.f5892i;
            int i = C6958m0.f26345a;
            if (b0Var2 != null) {
                try {
                    b0Var2.close();
                } catch (IOException unused) {
                }
            }
        } catch (Throwable th) {
            StatsDataSource b0Var3 = this.f5892i;
            int i2 = C6958m0.f26345a;
            if (b0Var3 != null) {
                try {
                    b0Var3.close();
                } catch (IOException unused2) {
                }
            }
            throw th;
        }
    }

    @Override // tencent.p712w6.Loader.AbstractC6146e
    /* renamed from: b */
    public void mo320b() {
        this.f5933m = true;
    }
}
