package com.google.android.exoplayer2.extractor.p188ts;

import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.audio.Ac3Util;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.p188ts.TsPayloadReader;
import com.google.android.exoplayer2.util.C2855ab;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.extractor.ts.a */
/* loaded from: classes.dex */
public final class Ac3Extractor implements Extractor {

    /* renamed from: e */
    private static final int f16845e = 8192;

    /* renamed from: f */
    private static final int f16846f = 2935;

    /* renamed from: g */
    private static final int f16847g = 2786;

    /* renamed from: i */
    private final long f16849i;

    /* renamed from: j */
    private final Ac3Reader f16850j;

    /* renamed from: k */
    private final ParsableByteArray f16851k;

    /* renamed from: l */
    private boolean f16852l;

    /* renamed from: d */
    public static final ExtractorsFactory f16844d = new ExtractorsFactory() { // from class: com.google.android.exoplayer2.extractor.ts.a.1
        @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
        /* renamed from: a */
        public Extractor[] mo25388a() {
            return new Extractor[]{new Ac3Extractor()};
        }
    };

    /* renamed from: h */
    private static final int f16848h = C2855ab.m22906h("ID3");

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: c */
    public void mo24289c() {
    }

    public Ac3Extractor() {
        this(0L);
    }

    public Ac3Extractor(long j) {
        this.f16849i = j;
        this.f16850j = new Ac3Reader();
        this.f16851k = new ParsableByteArray((int) f16847g);
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public boolean mo24292a(ExtractorInput fVar) throws IOException, InterruptedException {
        ParsableByteArray qVar = new ParsableByteArray(10);
        int i = 0;
        while (true) {
            fVar.mo25711c(qVar.f20508a, 0, 10);
            qVar.m22775c(0);
            if (qVar.m22762m() != f16848h) {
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
        while (true) {
            fVar.mo25711c(qVar.f20508a, 0, 5);
            qVar.m22775c(0);
            if (qVar.m22766i() != f16846f) {
                fVar.mo25724a();
                i2++;
                if (i2 - i >= 8192) {
                    return false;
                }
                fVar.mo25712c(i2);
                i3 = 0;
            } else {
                i3++;
                if (i3 >= 4) {
                    return true;
                }
                int a = Ac3Util.m26212a(qVar.f20508a);
                if (a == -1) {
                    return false;
                }
                fVar.mo25712c(a - 5);
            }
        }
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo24290a(ExtractorOutput gVar) {
        this.f16850j.mo25403a(gVar, new TsPayloadReader.C2563d(0, 1));
        gVar.mo24202a();
        gVar.mo24197a(new SeekMap.C2521b(C2423C.f15137b));
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo24293a(long j, long j2) {
        this.f16852l = false;
        this.f16850j.mo25405a();
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public int mo24291a(ExtractorInput fVar, PositionHolder lVar) throws IOException, InterruptedException {
        int a = fVar.mo25720a(this.f16851k.f20508a, 0, f16847g);
        if (a == -1) {
            return -1;
        }
        this.f16851k.m22775c(0);
        this.f16851k.m22777b(a);
        if (!this.f16852l) {
            this.f16850j.mo25404a(this.f16849i, true);
            this.f16852l = true;
        }
        this.f16850j.mo25402a(this.f16851k);
        return 0;
    }
}
