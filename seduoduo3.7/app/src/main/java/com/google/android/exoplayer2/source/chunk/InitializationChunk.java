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
public final class InitializationChunk extends Chunk {

    /* renamed from: j */
    public final ChunkExtractor f16994j;

    /* renamed from: k */
    public ChunkExtractor.TrackOutputProvider f16995k;

    /* renamed from: l */
    public long f16996l;

    /* renamed from: m */
    public volatile boolean f16997m;

    public InitializationChunk(DataSource dataSource, DataSpec dataSpec, Format format, int i, @Nullable Object obj, ChunkExtractor chunkExtractor) {
        super(dataSource, dataSpec, 2, format, i, obj, -9223372036854775807L, -9223372036854775807L);
        this.f16994j = chunkExtractor;
    }

    /* renamed from: a */
    public void m27865a(ChunkExtractor.TrackOutputProvider trackOutputProvider) {
        this.f16995k = trackOutputProvider;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Loadable
    /* renamed from: b */
    public void mo25425b() {
        this.f16997m = true;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Loadable
    /* renamed from: a */
    public void mo25426a() throws IOException {
        if (this.f16996l == 0) {
            this.f16994j.mo27860a(this.f16995k, -9223372036854775807L, -9223372036854775807L);
        }
        try {
            DataSpec a = this.f16949b.m26012a(this.f16996l);
            DefaultExtractorInput defaultExtractorInput = new DefaultExtractorInput(this.f16956i, a.f19112g, this.f16956i.mo12514a(a));
            while (!this.f16997m && this.f16994j.mo27861a(defaultExtractorInput)) {
            }
            this.f16996l = defaultExtractorInput.getPosition() - this.f16949b.f19112g;
        } finally {
            Util.m25341a((DataSource) this.f16956i);
        }
    }
}
