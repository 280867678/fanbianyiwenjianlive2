package com.google.android.exoplayer2.source.p169a;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2061C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.DefaultExtractorInput;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.source.p169a.ChunkExtractorWrapper;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2493ab;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.source.a.k */
/* loaded from: classes.dex */
public final class InitializationChunk extends Chunk {

    /* renamed from: a */
    private final ChunkExtractorWrapper f15829a;

    /* renamed from: j */
    private volatile int f15830j;

    /* renamed from: k */
    private volatile boolean f15831k;

    public InitializationChunk(DataSource hVar, DataSpec dataSpec, Format format, int i, @Nullable Object obj, ChunkExtractorWrapper dVar) {
        super(hVar, dataSpec, 2, format, i, obj, C2061C.f13111b, C2061C.f13111b);
        this.f15829a = dVar;
    }

    @Override // com.google.android.exoplayer2.source.p169a.Chunk
    /* renamed from: e */
    public long mo21773e() {
        return this.f15830j;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.AbstractC2476c
    /* renamed from: a */
    public void mo20436a() {
        this.f15831k = true;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.AbstractC2476c
    /* renamed from: b */
    public void mo20434b() throws IOException, InterruptedException {
        DataSpec a = this.f15767b.m20662a(this.f15830j);
        try {
            DefaultExtractorInput bVar = new DefaultExtractorInput(this.f15774i, a.f18004e, this.f15774i.mo9037a(a));
            if (this.f15830j == 0) {
                this.f15829a.m22198a((ChunkExtractorWrapper.AbstractC2273b) null, C2061C.f13111b);
            }
            Extractor eVar = this.f15829a.f15775a;
            int i = 0;
            while (i == 0 && !this.f15831k) {
                i = eVar.mo21706a(bVar, (PositionHolder) null);
            }
            boolean z = true;
            if (i == 1) {
                z = false;
            }
            Assertions.m20400b(z);
            this.f15830j = (int) (bVar.mo23128c() - this.f15767b.f18004e);
        } finally {
            C2493ab.m20374a(this.f15774i);
        }
    }
}
