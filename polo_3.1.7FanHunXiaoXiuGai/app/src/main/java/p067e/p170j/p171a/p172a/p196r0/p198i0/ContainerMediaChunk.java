package p067e.p170j.p171a.p172a.p196r0.p198i0;

import com.google.android.exoplayer2.Format;
import java.io.IOException;
import p067e.p170j.p171a.p172a.p179m0.DefaultExtractorInput;
import p067e.p170j.p171a.p172a.p179m0.Extractor;
import p067e.p170j.p171a.p172a.p179m0.PositionHolder;
import p067e.p170j.p171a.p172a.p217v0.AbstractC4625j;
import p067e.p170j.p171a.p172a.p217v0.DataSpec;
import p067e.p170j.p171a.p172a.p219w0.Assertions;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;

/* renamed from: e.j.a.a.r0.i0.i */
/* loaded from: classes.dex */
public class ContainerMediaChunk extends BaseMediaChunk {

    /* renamed from: t */
    public static final PositionHolder f15033t = new PositionHolder();

    /* renamed from: n */
    public final int f15034n;

    /* renamed from: o */
    public final long f15035o;

    /* renamed from: p */
    public final ChunkExtractorWrapper f15036p;

    /* renamed from: q */
    public long f15037q;

    /* renamed from: r */
    public volatile boolean f15038r;

    /* renamed from: s */
    public boolean f15039s;

    public ContainerMediaChunk(AbstractC4625j jVar, DataSpec lVar, Format format, int i, Object obj, long j, long j2, long j3, long j4, long j5, int i2, long j6, ChunkExtractorWrapper eVar) {
        super(jVar, lVar, format, i, obj, j, j2, j3, j4, j5);
        this.f15034n = i2;
        this.f15035o = j6;
        this.f15036p = eVar;
    }

    /* JADX WARN: Finally extract failed */
    @Override // com.google.android.exoplayer2.upstream.Loader.AbstractC1513e
    /* renamed from: a */
    public final void mo6411a() throws IOException, InterruptedException {
        DataSpec a = this.f14980a.m6460a(this.f15037q);
        try {
            DefaultExtractorInput dVar = new DefaultExtractorInput(this.f14987h, a.f16298d, this.f14987h.mo6398a(a));
            if (this.f15037q == 0) {
                BaseMediaChunkOutput i = m7568i();
                i.m7566a(this.f15035o);
                this.f15036p.m7561a(i, this.f14974j == -9223372036854775807L ? -9223372036854775807L : this.f14974j - this.f15035o, this.f14975k == -9223372036854775807L ? -9223372036854775807L : this.f14975k - this.f15035o);
            }
            Extractor gVar = this.f15036p.f14988b;
            boolean z = false;
            int i2 = 0;
            while (i2 == 0 && !this.f15038r) {
                i2 = gVar.mo7234a(dVar, f15033t);
            }
            if (i2 != 1) {
                z = true;
            }
            Assertions.m6341b(z);
            this.f15037q = dVar.getPosition() - this.f14980a.f16298d;
            C4643i0.m6268a((AbstractC4625j) this.f14987h);
            this.f15039s = true;
        } catch (Throwable th) {
            C4643i0.m6268a((AbstractC4625j) this.f14987h);
            throw th;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.AbstractC1513e
    /* renamed from: b */
    public final void mo6410b() {
        this.f15038r = true;
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.p198i0.MediaChunk
    /* renamed from: g */
    public long mo7527g() {
        return this.f15046i + this.f15034n;
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.p198i0.MediaChunk
    /* renamed from: h */
    public boolean mo7296h() {
        return this.f15039s;
    }
}
