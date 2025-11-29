package com.google.android.exoplayer2.extractor.p165b;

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
    public static final ExtractorsFactory f13886d = new ExtractorsFactory() { // from class: com.google.android.exoplayer2.extractor.b.c.1
        @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
        /* renamed from: a */
        public Extractor[] mo22803a() {
            return new Extractor[]{new OggExtractor()};
        }
    };

    /* renamed from: e */
    private static final int f13887e = 8;

    /* renamed from: f */
    private ExtractorOutput f13888f;

    /* renamed from: g */
    private StreamReader f13889g;

    /* renamed from: h */
    private boolean f13890h;

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: c */
    public void mo21704c() {
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public boolean mo21707a(ExtractorInput fVar) throws IOException, InterruptedException {
        try {
            return m23210b(fVar);
        } catch (ParserException unused) {
            return false;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo21705a(ExtractorOutput gVar) {
        this.f13888f = gVar;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo21708a(long j, long j2) {
        StreamReader hVar = this.f13889g;
        if (hVar != null) {
            hVar.m23197a(j, j2);
        }
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public int mo21706a(ExtractorInput fVar, PositionHolder lVar) throws IOException, InterruptedException {
        if (this.f13889g == null) {
            if (m23210b(fVar)) {
                fVar.mo23139a();
            } else {
                throw new ParserException("Failed to determine bitstream type");
            }
        }
        if (!this.f13890h) {
            TrackOutput a = this.f13888f.mo21615a(0, 1);
            this.f13888f.mo21617a();
            this.f13889g.m23194a(this.f13888f, a);
            this.f13890h = true;
        }
        return this.f13889g.m23195a(fVar, lVar);
    }

    /* renamed from: b */
    private boolean m23210b(ExtractorInput fVar) throws IOException, InterruptedException {
        OggPageHeader eVar = new OggPageHeader();
        if (!eVar.m23202a(fVar, true) || (eVar.f13902f & 2) != 2) {
            return false;
        }
        int min = Math.min(eVar.f13909m, 8);
        ParsableByteArray qVar = new ParsableByteArray(min);
        fVar.mo23126c(qVar.f18482a, 0, min);
        if (FlacReader.m23216a(m23211a(qVar))) {
            this.f13889g = new FlacReader();
        } else if (VorbisReader.m23178a(m23211a(qVar))) {
            this.f13889g = new VorbisReader();
        } else if (!OpusReader.m23201a(m23211a(qVar))) {
            return false;
        } else {
            this.f13889g = new OpusReader();
        }
        return true;
    }

    /* renamed from: a */
    private static ParsableByteArray m23211a(ParsableByteArray qVar) {
        qVar.m20190c(0);
        return qVar;
    }
}
