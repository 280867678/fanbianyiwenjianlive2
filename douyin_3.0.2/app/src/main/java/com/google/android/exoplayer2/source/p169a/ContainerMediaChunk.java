package com.google.android.exoplayer2.source.p169a;

import com.google.android.exoplayer2.C2061C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.DefaultExtractorInput;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2493ab;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.source.a.i */
/* loaded from: classes.dex */
public class ContainerMediaChunk extends BaseMediaChunk {

    /* renamed from: k */
    private final int f15819k;

    /* renamed from: l */
    private final long f15820l;

    /* renamed from: m */
    private final ChunkExtractorWrapper f15821m;

    /* renamed from: n */
    private volatile int f15822n;

    /* renamed from: o */
    private volatile boolean f15823o;

    /* renamed from: p */
    private volatile boolean f15824p;

    public ContainerMediaChunk(DataSource hVar, DataSpec dataSpec, Format format, int i, Object obj, long j, long j2, long j3, long j4, int i2, long j5, ChunkExtractorWrapper dVar) {
        super(hVar, dataSpec, format, i, obj, j, j2, j3, j4);
        this.f15819k = i2;
        this.f15820l = j5;
        this.f15821m = dVar;
    }

    @Override // com.google.android.exoplayer2.source.p169a.MediaChunk
    /* renamed from: f */
    public long mo22161f() {
        return this.f15832j + this.f15819k;
    }

    @Override // com.google.android.exoplayer2.source.p169a.MediaChunk
    /* renamed from: g */
    public boolean mo21772g() {
        return this.f15824p;
    }

    @Override // com.google.android.exoplayer2.source.p169a.Chunk
    /* renamed from: e */
    public final long mo21773e() {
        return this.f15822n;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.AbstractC2476c
    /* renamed from: a */
    public final void mo20436a() {
        this.f15823o = true;
    }

    /* JADX WARN: Finally extract failed */
    @Override // com.google.android.exoplayer2.upstream.Loader.AbstractC2476c
    /* renamed from: b */
    public final void mo20434b() throws IOException, InterruptedException {
        DataSpec a = this.f15767b.m20662a(this.f15822n);
        try {
            DefaultExtractorInput bVar = new DefaultExtractorInput(this.f15774i, a.f18004e, this.f15774i.mo9037a(a));
            if (this.f15822n == 0) {
                BaseMediaChunkOutput c = m22202c();
                c.m22200a(this.f15820l);
                this.f15821m.m22198a(c, this.f15761a == C2061C.f13111b ? 0L : this.f15761a - this.f15820l);
            }
            Extractor eVar = this.f15821m.f15775a;
            boolean z = false;
            int i = 0;
            while (i == 0 && !this.f15823o) {
                i = eVar.mo21706a(bVar, (PositionHolder) null);
            }
            if (i != 1) {
                z = true;
            }
            Assertions.m20400b(z);
            this.f15822n = (int) (bVar.mo23128c() - this.f15767b.f18004e);
            C2493ab.m20374a(this.f15774i);
            this.f15824p = true;
        } catch (Throwable th) {
            C2493ab.m20374a(this.f15774i);
            throw th;
        }
    }
}
