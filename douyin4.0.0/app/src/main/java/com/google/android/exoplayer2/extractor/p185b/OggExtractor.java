package com.google.android.exoplayer2.extractor.p185b;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.extractor.b.c */
/* loaded from: classes.dex */
public class OggExtractor implements Extractor {

    /* renamed from: d */
    public static final ExtractorsFactory f15912d = new ExtractorsFactory() { // from class: com.google.android.exoplayer2.extractor.b.c.1
        @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
        /* renamed from: a */
        public Extractor[] mo25388a() {
            return new Extractor[]{new OggExtractor()};
        }
    };

    /* renamed from: e */
    private static final int f15913e = 8;

    /* renamed from: f */
    private ExtractorOutput f15914f;

    /* renamed from: g */
    private StreamReader f15915g;

    /* renamed from: h */
    private boolean f15916h;

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: c */
    public void mo24289c() {
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public boolean mo24292a(ExtractorInput fVar) throws IOException, InterruptedException {
        try {
            return m25795b(fVar);
        } catch (ParserException unused) {
            return false;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo24290a(ExtractorOutput gVar) {
        this.f15914f = gVar;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo24293a(long j, long j2) {
        StreamReader hVar = this.f15915g;
        if (hVar != null) {
            hVar.m25782a(j, j2);
        }
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public int mo24291a(ExtractorInput fVar, PositionHolder lVar) throws IOException, InterruptedException {
        if (this.f15915g == null) {
            if (m25795b(fVar)) {
                fVar.mo25724a();
            } else {
                throw new ParserException("Failed to determine bitstream type");
            }
        }
        if (!this.f15916h) {
            TrackOutput a = this.f15914f.mo24200a(0, 1);
            this.f15914f.mo24202a();
            this.f15915g.m25779a(this.f15914f, a);
            this.f15916h = true;
        }
        return this.f15915g.m25780a(fVar, lVar);
    }

    /* renamed from: b */
    private boolean m25795b(ExtractorInput fVar) throws IOException, InterruptedException {
        OggPageHeader eVar = new OggPageHeader();
        if (!eVar.m25787a(fVar, true) || (eVar.f15928f & 2) != 2) {
            return false;
        }
        int min = Math.min(eVar.f15935m, 8);
        ParsableByteArray qVar = new ParsableByteArray(min);
        fVar.mo25711c(qVar.f20508a, 0, min);
        if (FlacReader.m25801a(m25796a(qVar))) {
            this.f15915g = new FlacReader();
        } else if (VorbisReader.m25763a(m25796a(qVar))) {
            this.f15915g = new VorbisReader();
        } else if (!OpusReader.m25786a(m25796a(qVar))) {
            return false;
        } else {
            this.f15915g = new OpusReader();
        }
        return true;
    }

    /* renamed from: a */
    private static ParsableByteArray m25796a(ParsableByteArray qVar) {
        qVar.m22775c(0);
        return qVar;
    }
}
