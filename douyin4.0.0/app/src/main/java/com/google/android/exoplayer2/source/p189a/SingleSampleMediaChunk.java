package com.google.android.exoplayer2.source.p189a;

import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.DefaultExtractorInput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.util.C2855ab;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.source.a.m */
/* loaded from: classes.dex */
public final class SingleSampleMediaChunk extends BaseMediaChunk {

    /* renamed from: k */
    private final int f17859k;

    /* renamed from: l */
    private final Format f17860l;

    /* renamed from: m */
    private volatile int f17861m;

    /* renamed from: n */
    private volatile boolean f17862n;

    @Override // com.google.android.exoplayer2.upstream.Loader.AbstractC2838c
    /* renamed from: a */
    public void mo23021a() {
    }

    public SingleSampleMediaChunk(DataSource hVar, DataSpec dataSpec, Format format, int i, Object obj, long j, long j2, long j3, int i2, Format format2) {
        super(hVar, dataSpec, format, i, obj, j, j2, C2423C.f15137b, j3);
        this.f17859k = i2;
        this.f17860l = format2;
    }

    @Override // com.google.android.exoplayer2.source.p189a.MediaChunk
    /* renamed from: g */
    public boolean mo24357g() {
        return this.f17862n;
    }

    @Override // com.google.android.exoplayer2.source.p189a.Chunk
    /* renamed from: e */
    public long mo24358e() {
        return this.f17861m;
    }

    /* JADX WARN: Finally extract failed */
    @Override // com.google.android.exoplayer2.upstream.Loader.AbstractC2838c
    /* renamed from: b */
    public void mo23019b() throws IOException, InterruptedException {
        try {
            long a = this.f17800i.mo11334a(this.f17793b.m23247a(this.f17861m));
            DefaultExtractorInput bVar = new DefaultExtractorInput(this.f17800i, this.f17861m, a != -1 ? a + this.f17861m : a);
            BaseMediaChunkOutput c = m24787c();
            c.m24785a(0L);
            TrackOutput a2 = c.mo24779a(0, this.f17859k);
            a2.mo23968a(this.f17860l);
            for (int i = 0; i != -1; i = a2.mo23965a(bVar, Integer.MAX_VALUE, true)) {
                this.f17861m += i;
            }
            a2.mo23972a(this.f17798g, 1, this.f17861m, 0, null);
            C2855ab.m22959a(this.f17800i);
            this.f17862n = true;
        } catch (Throwable th) {
            C2855ab.m22959a(this.f17800i);
            throw th;
        }
    }
}
