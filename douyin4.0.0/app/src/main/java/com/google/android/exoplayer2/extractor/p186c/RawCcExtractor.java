package com.google.android.exoplayer2.extractor.p186c;

import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.C2855ab;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.extractor.c.a */
/* loaded from: classes.dex */
public final class RawCcExtractor implements Extractor {

    /* renamed from: d */
    private static final int f16006d = 9;

    /* renamed from: e */
    private static final int f16007e = 8;

    /* renamed from: f */
    private static final int f16008f = C2855ab.m22906h("RCC\u0001");

    /* renamed from: g */
    private static final int f16009g = 4;

    /* renamed from: h */
    private static final int f16010h = 8;

    /* renamed from: i */
    private static final int f16011i = 0;

    /* renamed from: j */
    private static final int f16012j = 1;

    /* renamed from: k */
    private static final int f16013k = 2;

    /* renamed from: l */
    private final Format f16014l;

    /* renamed from: n */
    private TrackOutput f16016n;

    /* renamed from: p */
    private int f16018p;

    /* renamed from: q */
    private long f16019q;

    /* renamed from: r */
    private int f16020r;

    /* renamed from: s */
    private int f16021s;

    /* renamed from: m */
    private final ParsableByteArray f16015m = new ParsableByteArray(9);

    /* renamed from: o */
    private int f16017o = 0;

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: c */
    public void mo24289c() {
    }

    public RawCcExtractor(Format format) {
        this.f16014l = format;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo24290a(ExtractorOutput gVar) {
        gVar.mo24197a(new SeekMap.C2521b(C2423C.f15137b));
        this.f16016n = gVar.mo24200a(0, 3);
        gVar.mo24202a();
        this.f16016n.mo23968a(this.f16014l);
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public boolean mo24292a(ExtractorInput fVar) throws IOException, InterruptedException {
        this.f16015m.m22785a();
        fVar.mo25711c(this.f16015m.f20508a, 0, 8);
        return this.f16015m.m22756s() == f16008f;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public int mo24291a(ExtractorInput fVar, PositionHolder lVar) throws IOException, InterruptedException {
        while (true) {
            switch (this.f16017o) {
                case 0:
                    if (m25738b(fVar)) {
                        this.f16017o = 1;
                        break;
                    } else {
                        return -1;
                    }
                case 1:
                    if (m25737c(fVar)) {
                        this.f16017o = 2;
                        break;
                    } else {
                        this.f16017o = 0;
                        return -1;
                    }
                case 2:
                    m25736d(fVar);
                    this.f16017o = 1;
                    return 0;
                default:
                    throw new IllegalStateException();
            }
        }
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo24293a(long j, long j2) {
        this.f16017o = 0;
    }

    /* renamed from: b */
    private boolean m25738b(ExtractorInput fVar) throws IOException, InterruptedException {
        this.f16015m.m22785a();
        if (!fVar.mo25719a(this.f16015m.f20508a, 0, 8, true)) {
            return false;
        }
        if (this.f16015m.m22756s() == f16008f) {
            this.f16018p = this.f16015m.m22767h();
            return true;
        }
        throw new IOException("Input not RawCC");
    }

    /* renamed from: c */
    private boolean m25737c(ExtractorInput fVar) throws IOException, InterruptedException {
        this.f16015m.m22785a();
        int i = this.f16018p;
        if (i == 0) {
            if (!fVar.mo25719a(this.f16015m.f20508a, 0, 5, true)) {
                return false;
            }
            this.f16019q = (this.f16015m.m22758q() * 1000) / 45;
        } else if (i != 1) {
            throw new ParserException("Unsupported version number: " + this.f16018p);
        } else if (!fVar.mo25719a(this.f16015m.f20508a, 0, 9, true)) {
            return false;
        } else {
            this.f16019q = this.f16015m.m22754u();
        }
        this.f16020r = this.f16015m.m22767h();
        this.f16021s = 0;
        return true;
    }

    /* renamed from: d */
    private void m25736d(ExtractorInput fVar) throws IOException, InterruptedException {
        while (this.f16020r > 0) {
            this.f16015m.m22785a();
            fVar.mo25715b(this.f16015m.f20508a, 0, 3);
            this.f16016n.mo23961a(this.f16015m, 3);
            this.f16021s += 3;
            this.f16020r--;
        }
        int i = this.f16021s;
        if (i > 0) {
            this.f16016n.mo23972a(this.f16019q, 1, i, 0, null);
        }
    }
}
