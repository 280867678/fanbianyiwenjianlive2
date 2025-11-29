package com.google.android.exoplayer2.source.p189a;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.DefaultExtractorInput;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.source.p189a.ChunkExtractorWrapper;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2855ab;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.source.a.k */
/* loaded from: classes.dex */
public final class InitializationChunk extends Chunk {

    /* renamed from: a */
    private final ChunkExtractorWrapper f17855a;

    /* renamed from: j */
    private volatile int f17856j;

    /* renamed from: k */
    private volatile boolean f17857k;

    public InitializationChunk(DataSource hVar, DataSpec dataSpec, Format format, int i, @Nullable Object obj, ChunkExtractorWrapper dVar) {
        super(hVar, dataSpec, 2, format, i, obj, C2423C.f15137b, C2423C.f15137b);
        this.f17855a = dVar;
    }

    @Override // com.google.android.exoplayer2.source.p189a.Chunk
    /* renamed from: e */
    public long mo24358e() {
        return this.f17856j;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.AbstractC2838c
    /* renamed from: a */
    public void mo23021a() {
        this.f17857k = true;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.AbstractC2838c
    /* renamed from: b */
    public void mo23019b() throws IOException, InterruptedException {
        DataSpec a = this.f17793b.m23247a(this.f17856j);
        try {
            DefaultExtractorInput bVar = new DefaultExtractorInput(this.f17800i, a.f20030e, this.f17800i.mo11334a(a));
            if (this.f17856j == 0) {
                this.f17855a.m24783a((ChunkExtractorWrapper.AbstractC2635b) null, C2423C.f15137b);
            }
            Extractor eVar = this.f17855a.f17801a;
            int i = 0;
            while (i == 0 && !this.f17857k) {
                i = eVar.mo24291a(bVar, (PositionHolder) null);
            }
            boolean z = true;
            if (i == 1) {
                z = false;
            }
            Assertions.m22985b(z);
            this.f17856j = (int) (bVar.mo25713c() - this.f17793b.f20030e);
        } finally {
            C2855ab.m22959a(this.f17800i);
        }
    }
}
