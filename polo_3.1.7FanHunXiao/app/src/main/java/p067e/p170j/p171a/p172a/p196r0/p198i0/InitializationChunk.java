package p067e.p170j.p171a.p172a.p196r0.p198i0;

import android.support.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import java.io.IOException;
import p067e.p170j.p171a.p172a.p179m0.DefaultExtractorInput;
import p067e.p170j.p171a.p172a.p179m0.Extractor;
import p067e.p170j.p171a.p172a.p179m0.PositionHolder;
import p067e.p170j.p171a.p172a.p217v0.AbstractC4625j;
import p067e.p170j.p171a.p172a.p217v0.DataSpec;
import p067e.p170j.p171a.p172a.p219w0.Assertions;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;

/* renamed from: e.j.a.a.r0.i0.k */
/* loaded from: classes.dex */
public final class InitializationChunk extends Chunk {

    /* renamed from: l */
    public static final PositionHolder f15042l = new PositionHolder();

    /* renamed from: i */
    public final ChunkExtractorWrapper f15043i;

    /* renamed from: j */
    public long f15044j;

    /* renamed from: k */
    public volatile boolean f15045k;

    public InitializationChunk(AbstractC4625j jVar, DataSpec lVar, Format format, int i, @Nullable Object obj, ChunkExtractorWrapper eVar) {
        super(jVar, lVar, 2, format, i, obj, -9223372036854775807L, -9223372036854775807L);
        this.f15043i = eVar;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.AbstractC1513e
    /* renamed from: a */
    public void mo6411a() throws IOException, InterruptedException {
        DataSpec a = this.f14980a.m6460a(this.f15044j);
        try {
            DefaultExtractorInput dVar = new DefaultExtractorInput(this.f14987h, a.f16298d, this.f14987h.mo6398a(a));
            if (this.f15044j == 0) {
                this.f15043i.m7561a(null, -9223372036854775807L, -9223372036854775807L);
            }
            Extractor gVar = this.f15043i.f14988b;
            int i = 0;
            while (i == 0 && !this.f15045k) {
                i = gVar.mo7234a(dVar, f15042l);
            }
            boolean z = true;
            if (i == 1) {
                z = false;
            }
            Assertions.m6341b(z);
            this.f15044j = dVar.getPosition() - this.f14980a.f16298d;
        } finally {
            C4643i0.m6268a((AbstractC4625j) this.f14987h);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.AbstractC1513e
    /* renamed from: b */
    public void mo6410b() {
        this.f15045k = true;
    }
}
