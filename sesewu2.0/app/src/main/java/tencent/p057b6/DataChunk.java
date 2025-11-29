package tencent.p057b6;

import java.io.IOException;
import java.util.Arrays;
import tencent.p153e6.HlsChunkSource;
import tencent.p679v4.Format;
import tencent.p712w6.AbstractC6127k;
import tencent.p712w6.DataSpec;
import tencent.p712w6.StatsDataSource;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.b6.l */
/* loaded from: classes.dex */
public abstract class DataChunk extends Chunk {

    /* renamed from: j */
    public byte[] f5928j;

    /* renamed from: k */
    public volatile boolean f5929k;

    public DataChunk(AbstractC6127k kVar, DataSpec mVar, int i, Format y0Var, int i2, Object obj, byte[] bArr) {
        super(kVar, mVar, i, y0Var, i2, obj, -9223372036854775807L, -9223372036854775807L);
        DataChunk lVar;
        byte[] bArr2;
        if (bArr == null) {
            bArr2 = C6958m0.f26350f;
            lVar = this;
        } else {
            lVar = this;
            bArr2 = bArr;
        }
        lVar.f5928j = bArr2;
    }

    @Override // tencent.p712w6.Loader.AbstractC6146e
    /* renamed from: a */
    public final void mo321a() {
        try {
            this.f5892i.mo226a(this.f5885b);
            int i = 0;
            int i2 = 0;
            while (i != -1 && !this.f5929k) {
                byte[] bArr = this.f5928j;
                if (bArr.length < i2 + 16384) {
                    this.f5928j = Arrays.copyOf(bArr, bArr.length + 16384);
                }
                i = this.f5892i.mo225c(this.f5928j, i2, 16384);
                if (i != -1) {
                    i2 += i;
                }
            }
            if (!this.f5929k) {
                ((HlsChunkSource.C1713a) this).f8290l = Arrays.copyOf(this.f5928j, i2);
            }
            StatsDataSource b0Var = this.f5892i;
            int i3 = C6958m0.f26345a;
            if (b0Var != null) {
                try {
                    b0Var.close();
                } catch (IOException unused) {
                }
            }
        } catch (Throwable th) {
            StatsDataSource b0Var2 = this.f5892i;
            int i4 = C6958m0.f26345a;
            if (b0Var2 != null) {
                try {
                    b0Var2.close();
                } catch (IOException unused2) {
                }
            }
            throw th;
        }
    }

    @Override // tencent.p712w6.Loader.AbstractC6146e
    /* renamed from: b */
    public final void mo320b() {
        this.f5929k = true;
    }
}
