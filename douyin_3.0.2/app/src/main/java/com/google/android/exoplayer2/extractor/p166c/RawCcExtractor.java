package com.google.android.exoplayer2.extractor.p166c;

import com.google.android.exoplayer2.C2061C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.C2493ab;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.extractor.c.a */
/* loaded from: classes.dex */
public final class RawCcExtractor implements Extractor {

    /* renamed from: d */
    private static final int f13980d = 9;

    /* renamed from: e */
    private static final int f13981e = 8;

    /* renamed from: f */
    private static final int f13982f = C2493ab.m20321h("RCC\u0001");

    /* renamed from: g */
    private static final int f13983g = 4;

    /* renamed from: h */
    private static final int f13984h = 8;

    /* renamed from: i */
    private static final int f13985i = 0;

    /* renamed from: j */
    private static final int f13986j = 1;

    /* renamed from: k */
    private static final int f13987k = 2;

    /* renamed from: l */
    private final Format f13988l;

    /* renamed from: n */
    private TrackOutput f13990n;

    /* renamed from: p */
    private int f13992p;

    /* renamed from: q */
    private long f13993q;

    /* renamed from: r */
    private int f13994r;

    /* renamed from: s */
    private int f13995s;

    /* renamed from: m */
    private final ParsableByteArray f13989m = new ParsableByteArray(9);

    /* renamed from: o */
    private int f13991o = 0;

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: c */
    public void mo21704c() {
    }

    public RawCcExtractor(Format format) {
        this.f13988l = format;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo21705a(ExtractorOutput gVar) {
        gVar.mo21612a(new SeekMap.C2159b(C2061C.f13111b));
        this.f13990n = gVar.mo21615a(0, 3);
        gVar.mo21617a();
        this.f13990n.mo21383a(this.f13988l);
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public boolean mo21707a(ExtractorInput fVar) throws IOException, InterruptedException {
        this.f13989m.m20200a();
        fVar.mo23126c(this.f13989m.f18482a, 0, 8);
        return this.f13989m.m20171s() == f13982f;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public int mo21706a(ExtractorInput fVar, PositionHolder lVar) throws IOException, InterruptedException {
        while (true) {
            switch (this.f13991o) {
                case 0:
                    if (m23153b(fVar)) {
                        this.f13991o = 1;
                        break;
                    } else {
                        return -1;
                    }
                case 1:
                    if (m23152c(fVar)) {
                        this.f13991o = 2;
                        break;
                    } else {
                        this.f13991o = 0;
                        return -1;
                    }
                case 2:
                    m23151d(fVar);
                    this.f13991o = 1;
                    return 0;
                default:
                    throw new IllegalStateException();
            }
        }
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo21708a(long j, long j2) {
        this.f13991o = 0;
    }

    /* renamed from: b */
    private boolean m23153b(ExtractorInput fVar) throws IOException, InterruptedException {
        this.f13989m.m20200a();
        if (!fVar.mo23134a(this.f13989m.f18482a, 0, 8, true)) {
            return false;
        }
        if (this.f13989m.m20171s() == f13982f) {
            this.f13992p = this.f13989m.m20182h();
            return true;
        }
        throw new IOException("Input not RawCC");
    }

    /* renamed from: c */
    private boolean m23152c(ExtractorInput fVar) throws IOException, InterruptedException {
        this.f13989m.m20200a();
        int i = this.f13992p;
        if (i == 0) {
            if (!fVar.mo23134a(this.f13989m.f18482a, 0, 5, true)) {
                return false;
            }
            this.f13993q = (this.f13989m.m20173q() * 1000) / 45;
        } else if (i != 1) {
            throw new ParserException("Unsupported version number: " + this.f13992p);
        } else if (!fVar.mo23134a(this.f13989m.f18482a, 0, 9, true)) {
            return false;
        } else {
            this.f13993q = this.f13989m.m20169u();
        }
        this.f13994r = this.f13989m.m20182h();
        this.f13995s = 0;
        return true;
    }

    /* renamed from: d */
    private void m23151d(ExtractorInput fVar) throws IOException, InterruptedException {
        while (this.f13994r > 0) {
            this.f13989m.m20200a();
            fVar.mo23130b(this.f13989m.f18482a, 0, 3);
            this.f13990n.mo21376a(this.f13989m, 3);
            this.f13995s += 3;
            this.f13994r--;
        }
        int i = this.f13995s;
        if (i > 0) {
            this.f13990n.mo21387a(this.f13993q, 1, i, 0, null);
        }
    }
}
