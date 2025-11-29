package com.google.android.exoplayer2.source.p189a;

import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.DefaultExtractorInput;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2855ab;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.source.a.i */
/* loaded from: classes.dex */
public class ContainerMediaChunk extends BaseMediaChunk {

    /* renamed from: k */
    private final int f17845k;

    /* renamed from: l */
    private final long f17846l;

    /* renamed from: m */
    private final ChunkExtractorWrapper f17847m;

    /* renamed from: n */
    private volatile int f17848n;

    /* renamed from: o */
    private volatile boolean f17849o;

    /* renamed from: p */
    private volatile boolean f17850p;

    public ContainerMediaChunk(DataSource hVar, DataSpec dataSpec, Format format, int i, Object obj, long j, long j2, long j3, long j4, int i2, long j5, ChunkExtractorWrapper dVar) {
        super(hVar, dataSpec, format, i, obj, j, j2, j3, j4);
        this.f17845k = i2;
        this.f17846l = j5;
        this.f17847m = dVar;
    }

    @Override // com.google.android.exoplayer2.source.p189a.MediaChunk
    /* renamed from: f */
    public long mo24746f() {
        return this.f17858j + this.f17845k;
    }

    @Override // com.google.android.exoplayer2.source.p189a.MediaChunk
    /* renamed from: g */
    public boolean mo24357g() {
        return this.f17850p;
    }

    @Override // com.google.android.exoplayer2.source.p189a.Chunk
    /* renamed from: e */
    public final long mo24358e() {
        return this.f17848n;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.AbstractC2838c
    /* renamed from: a */
    public final void mo23021a() {
        this.f17849o = true;
    }

    /* JADX WARN: Finally extract failed */
    @Override // com.google.android.exoplayer2.upstream.Loader.AbstractC2838c
    /* renamed from: b */
    public final void mo23019b() throws IOException, InterruptedException {
        DataSpec a = this.f17793b.m23247a(this.f17848n);
        try {
            DefaultExtractorInput bVar = new DefaultExtractorInput(this.f17800i, a.f20030e, this.f17800i.mo11334a(a));
            if (this.f17848n == 0) {
                BaseMediaChunkOutput c = m24787c();
                c.m24785a(this.f17846l);
                this.f17847m.m24783a(c, this.f17787a == C2423C.f15137b ? 0L : this.f17787a - this.f17846l);
            }
            Extractor eVar = this.f17847m.f17801a;
            boolean z = false;
            int i = 0;
            while (i == 0 && !this.f17849o) {
                i = eVar.mo24291a(bVar, (PositionHolder) null);
            }
            if (i != 1) {
                z = true;
            }
            Assertions.m22985b(z);
            this.f17848n = (int) (bVar.mo25713c() - this.f17793b.f20030e);
            C2855ab.m22959a(this.f17800i);
            this.f17850p = true;
        } catch (Throwable th) {
            C2855ab.m22959a(this.f17800i);
            throw th;
        }
    }
}
