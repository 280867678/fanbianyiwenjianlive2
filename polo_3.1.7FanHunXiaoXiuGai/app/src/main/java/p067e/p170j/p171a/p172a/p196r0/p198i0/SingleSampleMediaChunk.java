package p067e.p170j.p171a.p172a.p196r0.p198i0;

import com.google.android.exoplayer2.Format;
import java.io.IOException;
import p067e.p170j.p171a.p172a.p179m0.DefaultExtractorInput;
import p067e.p170j.p171a.p172a.p179m0.TrackOutput;
import p067e.p170j.p171a.p172a.p217v0.AbstractC4625j;
import p067e.p170j.p171a.p172a.p217v0.DataSpec;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;

/* renamed from: e.j.a.a.r0.i0.n */
/* loaded from: classes.dex */
public final class SingleSampleMediaChunk extends BaseMediaChunk {

    /* renamed from: n */
    public final int f15048n;

    /* renamed from: o */
    public final Format f15049o;

    /* renamed from: p */
    public long f15050p;

    /* renamed from: q */
    public boolean f15051q;

    public SingleSampleMediaChunk(AbstractC4625j jVar, DataSpec lVar, Format format, int i, Object obj, long j, long j2, long j3, int i2, Format format2) {
        super(jVar, lVar, format, i, obj, j, j2, -9223372036854775807L, -9223372036854775807L, j3);
        this.f15048n = i2;
        this.f15049o = format2;
    }

    /* JADX WARN: Finally extract failed */
    @Override // com.google.android.exoplayer2.upstream.Loader.AbstractC1513e
    /* renamed from: a */
    public void mo6411a() throws IOException, InterruptedException {
        try {
            long a = this.f14987h.mo6398a(this.f14980a.m6460a(this.f15050p));
            if (a != -1) {
                a += this.f15050p;
            }
            DefaultExtractorInput dVar = new DefaultExtractorInput(this.f14987h, this.f15050p, a);
            BaseMediaChunkOutput i = m7568i();
            i.m7566a(0L);
            TrackOutput a2 = i.mo7557a(0, this.f15048n);
            a2.mo7242a(this.f15049o);
            for (int i2 = 0; i2 != -1; i2 = a2.mo7423a(dVar, Integer.MAX_VALUE, true)) {
                this.f15050p += i2;
            }
            a2.mo7426a(this.f14985f, 1, (int) this.f15050p, 0, null);
            C4643i0.m6268a((AbstractC4625j) this.f14987h);
            this.f15051q = true;
        } catch (Throwable th) {
            C4643i0.m6268a((AbstractC4625j) this.f14987h);
            throw th;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.AbstractC1513e
    /* renamed from: b */
    public void mo6410b() {
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.p198i0.MediaChunk
    /* renamed from: h */
    public boolean mo7296h() {
        return this.f15051q;
    }
}
