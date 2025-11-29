package com.google.android.exoplayer2.extractor.p187d;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.extractor.d.a */
/* loaded from: classes.dex */
public final class WavExtractor implements Extractor {

    /* renamed from: d */
    public static final ExtractorsFactory f16022d = new ExtractorsFactory() { // from class: com.google.android.exoplayer2.extractor.d.a.1
        @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
        /* renamed from: a */
        public Extractor[] mo25388a() {
            return new Extractor[]{new WavExtractor()};
        }
    };

    /* renamed from: e */
    private static final int f16023e = 32768;

    /* renamed from: f */
    private ExtractorOutput f16024f;

    /* renamed from: g */
    private TrackOutput f16025g;

    /* renamed from: h */
    private WavHeader f16026h;

    /* renamed from: i */
    private int f16027i;

    /* renamed from: j */
    private int f16028j;

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: c */
    public void mo24289c() {
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public boolean mo24292a(ExtractorInput fVar) throws IOException, InterruptedException {
        return WavHeaderReader.m25727a(fVar) != null;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo24290a(ExtractorOutput gVar) {
        this.f16024f = gVar;
        this.f16025g = gVar.mo24200a(0, 1);
        this.f16026h = null;
        gVar.mo24202a();
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo24293a(long j, long j2) {
        this.f16028j = 0;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public int mo24291a(ExtractorInput fVar, PositionHolder lVar) throws IOException, InterruptedException {
        if (this.f16026h == null) {
            this.f16026h = WavHeaderReader.m25727a(fVar);
            WavHeader bVar = this.f16026h;
            if (bVar != null) {
                this.f16025g.mo23968a(Format.m26367a((String) null, MimeTypes.f20475w, (String) null, bVar.m25731e(), 32768, this.f16026h.m25729g(), this.f16026h.m25730f(), this.f16026h.m25728h(), (List<byte[]>) null, (DrmInitData) null, 0, (String) null));
                this.f16027i = this.f16026h.m25732d();
            } else {
                throw new ParserException("Unsupported or unrecognized wav header.");
            }
        }
        if (!this.f16026h.m25733c()) {
            WavHeaderReader.m25726a(fVar, this.f16026h);
            this.f16024f.mo24197a(this.f16026h);
        }
        int a = this.f16025g.mo23965a(fVar, 32768 - this.f16028j, true);
        if (a != -1) {
            this.f16028j += a;
        }
        int i = this.f16028j / this.f16027i;
        if (i > 0) {
            long a2 = this.f16026h.m25735a(fVar.mo25713c() - this.f16028j);
            int i2 = i * this.f16027i;
            this.f16028j -= i2;
            this.f16025g.mo23972a(a2, 1, i2, this.f16028j, null);
        }
        return a == -1 ? -1 : 0;
    }
}
