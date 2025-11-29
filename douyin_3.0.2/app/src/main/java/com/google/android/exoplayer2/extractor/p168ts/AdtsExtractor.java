package com.google.android.exoplayer2.extractor.p168ts;

import com.google.android.exoplayer2.C2061C;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.p168ts.TsPayloadReader;
import com.google.android.exoplayer2.util.C2493ab;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.extractor.ts.c */
/* loaded from: classes.dex */
public final class AdtsExtractor implements Extractor {

    /* renamed from: e */
    private static final int f14844e = 200;

    /* renamed from: g */
    private static final int f14846g = 8192;

    /* renamed from: h */
    private final long f14847h;

    /* renamed from: i */
    private final AdtsReader f14848i;

    /* renamed from: j */
    private final ParsableByteArray f14849j;

    /* renamed from: k */
    private boolean f14850k;

    /* renamed from: d */
    public static final ExtractorsFactory f14843d = new ExtractorsFactory() { // from class: com.google.android.exoplayer2.extractor.ts.c.1
        @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
        /* renamed from: a */
        public Extractor[] mo22803a() {
            return new Extractor[]{new AdtsExtractor()};
        }
    };

    /* renamed from: f */
    private static final int f14845f = C2493ab.m20321h("ID3");

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: c */
    public void mo21704c() {
    }

    public AdtsExtractor() {
        this(0L);
    }

    public AdtsExtractor(long j) {
        this.f14847h = j;
        this.f14848i = new AdtsReader(true);
        this.f14849j = new ParsableByteArray(200);
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public boolean mo21707a(ExtractorInput fVar) throws IOException, InterruptedException {
        ParsableByteArray qVar = new ParsableByteArray(10);
        ParsableBitArray pVar = new ParsableBitArray(qVar.f18482a);
        int i = 0;
        while (true) {
            fVar.mo23126c(qVar.f18482a, 0, 10);
            qVar.m20190c(0);
            if (qVar.m20177m() != f14845f) {
                break;
            }
            qVar.m20188d(3);
            int x = qVar.m20166x();
            i += x + 10;
            fVar.mo23127c(x);
        }
        fVar.mo23139a();
        fVar.mo23127c(i);
        int i2 = i;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            fVar.mo23126c(qVar.f18482a, 0, 2);
            qVar.m20190c(0);
            if ((qVar.m20181i() & 65526) != 65520) {
                fVar.mo23139a();
                i2++;
                if (i2 - i >= 8192) {
                    return false;
                }
                fVar.mo23127c(i2);
                i3 = 0;
                i4 = 0;
            } else {
                i3++;
                if (i3 >= 4 && i4 > 188) {
                    return true;
                }
                fVar.mo23126c(qVar.f18482a, 0, 4);
                pVar.m20222a(14);
                int c = pVar.m20212c(13);
                if (c <= 6) {
                    return false;
                }
                fVar.mo23127c(c - 6);
                i4 += c;
            }
        }
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo21705a(ExtractorOutput gVar) {
        this.f14848i.mo22818a(gVar, new TsPayloadReader.C2201d(0, 1));
        gVar.mo21617a();
        gVar.mo21612a(new SeekMap.C2159b(C2061C.f13111b));
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo21708a(long j, long j2) {
        this.f14850k = false;
        this.f14848i.mo22820a();
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public int mo21706a(ExtractorInput fVar, PositionHolder lVar) throws IOException, InterruptedException {
        int a = fVar.mo23135a(this.f14849j.f18482a, 0, 200);
        if (a == -1) {
            return -1;
        }
        this.f14849j.m20190c(0);
        this.f14849j.m20192b(a);
        if (!this.f14850k) {
            this.f14848i.mo22819a(this.f14847h, true);
            this.f14850k = true;
        }
        this.f14848i.mo22817a(this.f14849j);
        return 0;
    }
}
