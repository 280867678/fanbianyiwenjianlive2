package com.google.android.exoplayer2.extractor.p188ts;

import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.p188ts.TsPayloadReader;
import com.google.android.exoplayer2.util.C2855ab;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.extractor.ts.c */
/* loaded from: classes.dex */
public final class AdtsExtractor implements Extractor {

    /* renamed from: e */
    private static final int f16870e = 200;

    /* renamed from: g */
    private static final int f16872g = 8192;

    /* renamed from: h */
    private final long f16873h;

    /* renamed from: i */
    private final AdtsReader f16874i;

    /* renamed from: j */
    private final ParsableByteArray f16875j;

    /* renamed from: k */
    private boolean f16876k;

    /* renamed from: d */
    public static final ExtractorsFactory f16869d = new ExtractorsFactory() { // from class: com.google.android.exoplayer2.extractor.ts.c.1
        @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
        /* renamed from: a */
        public Extractor[] mo25388a() {
            return new Extractor[]{new AdtsExtractor()};
        }
    };

    /* renamed from: f */
    private static final int f16871f = C2855ab.m22906h("ID3");

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: c */
    public void mo24289c() {
    }

    public AdtsExtractor() {
        this(0L);
    }

    public AdtsExtractor(long j) {
        this.f16873h = j;
        this.f16874i = new AdtsReader(true);
        this.f16875j = new ParsableByteArray(200);
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public boolean mo24292a(ExtractorInput fVar) throws IOException, InterruptedException {
        ParsableByteArray qVar = new ParsableByteArray(10);
        ParsableBitArray pVar = new ParsableBitArray(qVar.f20508a);
        int i = 0;
        while (true) {
            fVar.mo25711c(qVar.f20508a, 0, 10);
            qVar.m22775c(0);
            if (qVar.m22762m() != f16871f) {
                break;
            }
            qVar.m22773d(3);
            int x = qVar.m22751x();
            i += x + 10;
            fVar.mo25712c(x);
        }
        fVar.mo25724a();
        fVar.mo25712c(i);
        int i2 = i;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            fVar.mo25711c(qVar.f20508a, 0, 2);
            qVar.m22775c(0);
            if ((qVar.m22766i() & 65526) != 65520) {
                fVar.mo25724a();
                i2++;
                if (i2 - i >= 8192) {
                    return false;
                }
                fVar.mo25712c(i2);
                i3 = 0;
                i4 = 0;
            } else {
                i3++;
                if (i3 >= 4 && i4 > 188) {
                    return true;
                }
                fVar.mo25711c(qVar.f20508a, 0, 4);
                pVar.m22807a(14);
                int c = pVar.m22797c(13);
                if (c <= 6) {
                    return false;
                }
                fVar.mo25712c(c - 6);
                i4 += c;
            }
        }
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo24290a(ExtractorOutput gVar) {
        this.f16874i.mo25403a(gVar, new TsPayloadReader.C2563d(0, 1));
        gVar.mo24202a();
        gVar.mo24197a(new SeekMap.C2521b(C2423C.f15137b));
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo24293a(long j, long j2) {
        this.f16876k = false;
        this.f16874i.mo25405a();
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public int mo24291a(ExtractorInput fVar, PositionHolder lVar) throws IOException, InterruptedException {
        int a = fVar.mo25720a(this.f16875j.f20508a, 0, 200);
        if (a == -1) {
            return -1;
        }
        this.f16875j.m22775c(0);
        this.f16875j.m22777b(a);
        if (!this.f16876k) {
            this.f16874i.mo25404a(this.f16873h, true);
            this.f16876k = true;
        }
        this.f16874i.mo25402a(this.f16875j);
        return 0;
    }
}
