package com.google.android.exoplayer2.source.chunk;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.DefaultExtractorInput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.upstream.DataReader;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;

/* loaded from: classes.dex */
public final class SingleSampleMediaChunk extends BaseMediaChunk {

    /* renamed from: o */
    public final int f17009o;

    /* renamed from: p */
    public final Format f17010p;

    /* renamed from: q */
    public long f17011q;

    /* renamed from: r */
    public boolean f17012r;

    public SingleSampleMediaChunk(DataSource dataSource, DataSpec dataSpec, Format format, int i, @Nullable Object obj, long j, long j2, long j3, int i2, Format format2) {
        super(dataSource, dataSpec, format, i, obj, j, j2, -9223372036854775807L, -9223372036854775807L, j3);
        this.f17009o = i2;
        this.f17010p = format2;
    }

    /* JADX WARN: Finally extract failed */
    @Override // com.google.android.exoplayer2.upstream.Loader.Loadable
    /* renamed from: a */
    public void mo25426a() throws IOException {
        BaseMediaChunkOutput i = m27913i();
        i.m27907a(0L);
        TrackOutput a = i.mo27899a(0, this.f17009o);
        a.mo27492a(this.f17010p);
        try {
            long a2 = this.f16956i.mo12514a(this.f16949b.m26012a(this.f17011q));
            if (a2 != -1) {
                a2 += this.f17011q;
            }
            DefaultExtractorInput defaultExtractorInput = new DefaultExtractorInput(this.f16956i, this.f17011q, a2);
            for (int i2 = 0; i2 != -1; i2 = a.mo27490a((DataReader) defaultExtractorInput, Integer.MAX_VALUE, true)) {
                this.f17011q += i2;
            }
            a.mo27486a(this.f16954g, 1, (int) this.f17011q, 0, null);
            Util.m25341a((DataSource) this.f16956i);
            this.f17012r = true;
        } catch (Throwable th) {
            Util.m25341a((DataSource) this.f16956i);
            throw th;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Loadable
    /* renamed from: b */
    public void mo25425b() {
    }

    @Override // com.google.android.exoplayer2.source.chunk.MediaChunk
    /* renamed from: h */
    public boolean mo27570h() {
        return this.f17012r;
    }
}
