package com.google.android.exoplayer2.source.chunk;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.DefaultExtractorInput;
import com.google.android.exoplayer2.source.chunk.ChunkExtractor;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;

/* loaded from: classes.dex */
public class ContainerMediaChunk extends BaseMediaChunk {

    /* renamed from: o */
    public final int f16986o;

    /* renamed from: p */
    public final long f16987p;

    /* renamed from: q */
    public final ChunkExtractor f16988q;

    /* renamed from: r */
    public long f16989r;

    /* renamed from: s */
    public volatile boolean f16990s;

    /* renamed from: t */
    public boolean f16991t;

    public ContainerMediaChunk(DataSource dataSource, DataSpec dataSpec, Format format, int i, @Nullable Object obj, long j, long j2, long j3, long j4, long j5, int i2, long j6, ChunkExtractor chunkExtractor) {
        super(dataSource, dataSpec, format, i, obj, j, j2, j3, j4, j5);
        this.f16986o = i2;
        this.f16987p = j6;
        this.f16988q = chunkExtractor;
    }

    /* JADX WARN: Finally extract failed */
    @Override // com.google.android.exoplayer2.upstream.Loader.Loadable
    /* renamed from: a */
    public final void mo25426a() throws IOException {
        if (this.f16989r == 0) {
            BaseMediaChunkOutput i = m27913i();
            i.m27907a(this.f16987p);
            ChunkExtractor chunkExtractor = this.f16988q;
            ChunkExtractor.TrackOutputProvider b = m27868b(i);
            long j = this.f16921k;
            long j2 = j == -9223372036854775807L ? -9223372036854775807L : j - this.f16987p;
            long j3 = this.f16922l;
            chunkExtractor.mo27860a(b, j2, j3 == -9223372036854775807L ? -9223372036854775807L : j3 - this.f16987p);
        }
        try {
            DataSpec a = this.f16949b.m26012a(this.f16989r);
            DefaultExtractorInput defaultExtractorInput = new DefaultExtractorInput(this.f16956i, a.f19112g, this.f16956i.mo12514a(a));
            while (!this.f16990s && this.f16988q.mo27861a(defaultExtractorInput)) {
            }
            this.f16989r = defaultExtractorInput.getPosition() - this.f16949b.f19112g;
            Util.m25341a((DataSource) this.f16956i);
            this.f16991t = !this.f16990s;
        } catch (Throwable th) {
            Util.m25341a((DataSource) this.f16956i);
            throw th;
        }
    }

    /* renamed from: b */
    public ChunkExtractor.TrackOutputProvider m27868b(BaseMediaChunkOutput baseMediaChunkOutput) {
        return baseMediaChunkOutput;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Loadable
    /* renamed from: b */
    public final void mo25425b() {
        this.f16990s = true;
    }

    @Override // com.google.android.exoplayer2.source.chunk.MediaChunk
    /* renamed from: g */
    public long mo27864g() {
        return this.f16998j + this.f16986o;
    }

    @Override // com.google.android.exoplayer2.source.chunk.MediaChunk
    /* renamed from: h */
    public boolean mo27570h() {
        return this.f16991t;
    }
}
