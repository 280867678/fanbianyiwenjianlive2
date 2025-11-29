package com.google.android.exoplayer2.source.p169a;

import com.google.android.exoplayer2.C2061C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.DefaultExtractorInput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.util.C2493ab;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.source.a.m */
/* loaded from: classes.dex */
public final class SingleSampleMediaChunk extends BaseMediaChunk {

    /* renamed from: k */
    private final int f15833k;

    /* renamed from: l */
    private final Format f15834l;

    /* renamed from: m */
    private volatile int f15835m;

    /* renamed from: n */
    private volatile boolean f15836n;

    @Override // com.google.android.exoplayer2.upstream.Loader.AbstractC2476c
    /* renamed from: a */
    public void mo20436a() {
    }

    public SingleSampleMediaChunk(DataSource hVar, DataSpec dataSpec, Format format, int i, Object obj, long j, long j2, long j3, int i2, Format format2) {
        super(hVar, dataSpec, format, i, obj, j, j2, C2061C.f13111b, j3);
        this.f15833k = i2;
        this.f15834l = format2;
    }

    @Override // com.google.android.exoplayer2.source.p169a.MediaChunk
    /* renamed from: g */
    public boolean mo21772g() {
        return this.f15836n;
    }

    @Override // com.google.android.exoplayer2.source.p169a.Chunk
    /* renamed from: e */
    public long mo21773e() {
        return this.f15835m;
    }

    /* JADX WARN: Finally extract failed */
    @Override // com.google.android.exoplayer2.upstream.Loader.AbstractC2476c
    /* renamed from: b */
    public void mo20434b() throws IOException, InterruptedException {
        try {
            long a = this.f15774i.mo9037a(this.f15767b.m20662a(this.f15835m));
            DefaultExtractorInput bVar = new DefaultExtractorInput(this.f15774i, this.f15835m, a != -1 ? a + this.f15835m : a);
            BaseMediaChunkOutput c = m22202c();
            c.m22200a(0L);
            TrackOutput a2 = c.mo22194a(0, this.f15833k);
            a2.mo21383a(this.f15834l);
            for (int i = 0; i != -1; i = a2.mo21380a(bVar, Integer.MAX_VALUE, true)) {
                this.f15835m += i;
            }
            a2.mo21387a(this.f15772g, 1, this.f15835m, 0, null);
            C2493ab.m20374a(this.f15774i);
            this.f15836n = true;
        } catch (Throwable th) {
            C2493ab.m20374a(this.f15774i);
            throw th;
        }
    }
}
