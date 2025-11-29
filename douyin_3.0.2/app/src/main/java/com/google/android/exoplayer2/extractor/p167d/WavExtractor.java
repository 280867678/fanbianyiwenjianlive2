package com.google.android.exoplayer2.extractor.p167d;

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
    public static final ExtractorsFactory f13996d = new ExtractorsFactory() { // from class: com.google.android.exoplayer2.extractor.d.a.1
        @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
        /* renamed from: a */
        public Extractor[] mo22803a() {
            return new Extractor[]{new WavExtractor()};
        }
    };

    /* renamed from: e */
    private static final int f13997e = 32768;

    /* renamed from: f */
    private ExtractorOutput f13998f;

    /* renamed from: g */
    private TrackOutput f13999g;

    /* renamed from: h */
    private WavHeader f14000h;

    /* renamed from: i */
    private int f14001i;

    /* renamed from: j */
    private int f14002j;

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: c */
    public void mo21704c() {
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public boolean mo21707a(ExtractorInput fVar) throws IOException, InterruptedException {
        return WavHeaderReader.m23142a(fVar) != null;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo21705a(ExtractorOutput gVar) {
        this.f13998f = gVar;
        this.f13999g = gVar.mo21615a(0, 1);
        this.f14000h = null;
        gVar.mo21617a();
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo21708a(long j, long j2) {
        this.f14002j = 0;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public int mo21706a(ExtractorInput fVar, PositionHolder lVar) throws IOException, InterruptedException {
        if (this.f14000h == null) {
            this.f14000h = WavHeaderReader.m23142a(fVar);
            WavHeader bVar = this.f14000h;
            if (bVar != null) {
                this.f13999g.mo21383a(Format.m23782a((String) null, MimeTypes.f18449w, (String) null, bVar.m23146e(), 32768, this.f14000h.m23144g(), this.f14000h.m23145f(), this.f14000h.m23143h(), (List<byte[]>) null, (DrmInitData) null, 0, (String) null));
                this.f14001i = this.f14000h.m23147d();
            } else {
                throw new ParserException("Unsupported or unrecognized wav header.");
            }
        }
        if (!this.f14000h.m23148c()) {
            WavHeaderReader.m23141a(fVar, this.f14000h);
            this.f13998f.mo21612a(this.f14000h);
        }
        int a = this.f13999g.mo21380a(fVar, 32768 - this.f14002j, true);
        if (a != -1) {
            this.f14002j += a;
        }
        int i = this.f14002j / this.f14001i;
        if (i > 0) {
            long a2 = this.f14000h.m23150a(fVar.mo23128c() - this.f14002j);
            int i2 = i * this.f14001i;
            this.f14002j -= i2;
            this.f13999g.mo21387a(a2, 1, i2, this.f14002j, null);
        }
        return a == -1 ? -1 : 0;
    }
}
