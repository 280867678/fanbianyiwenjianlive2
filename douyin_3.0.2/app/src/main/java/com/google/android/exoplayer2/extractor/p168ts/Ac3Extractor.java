package com.google.android.exoplayer2.extractor.p168ts;

import com.google.android.exoplayer2.C2061C;
import com.google.android.exoplayer2.audio.Ac3Util;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.p168ts.TsPayloadReader;
import com.google.android.exoplayer2.util.C2493ab;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.extractor.ts.a */
/* loaded from: classes.dex */
public final class Ac3Extractor implements Extractor {

    /* renamed from: e */
    private static final int f14819e = 8192;

    /* renamed from: f */
    private static final int f14820f = 2935;

    /* renamed from: g */
    private static final int f14821g = 2786;

    /* renamed from: i */
    private final long f14823i;

    /* renamed from: j */
    private final Ac3Reader f14824j;

    /* renamed from: k */
    private final ParsableByteArray f14825k;

    /* renamed from: l */
    private boolean f14826l;

    /* renamed from: d */
    public static final ExtractorsFactory f14818d = new ExtractorsFactory() { // from class: com.google.android.exoplayer2.extractor.ts.a.1
        @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
        /* renamed from: a */
        public Extractor[] mo22803a() {
            return new Extractor[]{new Ac3Extractor()};
        }
    };

    /* renamed from: h */
    private static final int f14822h = C2493ab.m20321h("ID3");

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: c */
    public void mo21704c() {
    }

    public Ac3Extractor() {
        this(0L);
    }

    public Ac3Extractor(long j) {
        this.f14823i = j;
        this.f14824j = new Ac3Reader();
        this.f14825k = new ParsableByteArray((int) f14821g);
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public boolean mo21707a(ExtractorInput fVar) throws IOException, InterruptedException {
        ParsableByteArray qVar = new ParsableByteArray(10);
        int i = 0;
        while (true) {
            fVar.mo23126c(qVar.f18482a, 0, 10);
            qVar.m20190c(0);
            if (qVar.m20177m() != f14822h) {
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
        while (true) {
            fVar.mo23126c(qVar.f18482a, 0, 5);
            qVar.m20190c(0);
            if (qVar.m20181i() != f14820f) {
                fVar.mo23139a();
                i2++;
                if (i2 - i >= 8192) {
                    return false;
                }
                fVar.mo23127c(i2);
                i3 = 0;
            } else {
                i3++;
                if (i3 >= 4) {
                    return true;
                }
                int a = Ac3Util.m23627a(qVar.f18482a);
                if (a == -1) {
                    return false;
                }
                fVar.mo23127c(a - 5);
            }
        }
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo21705a(ExtractorOutput gVar) {
        this.f14824j.mo22818a(gVar, new TsPayloadReader.C2201d(0, 1));
        gVar.mo21617a();
        gVar.mo21612a(new SeekMap.C2159b(C2061C.f13111b));
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo21708a(long j, long j2) {
        this.f14826l = false;
        this.f14824j.mo22820a();
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public int mo21706a(ExtractorInput fVar, PositionHolder lVar) throws IOException, InterruptedException {
        int a = fVar.mo23135a(this.f14825k.f18482a, 0, f14821g);
        if (a == -1) {
            return -1;
        }
        this.f14825k.m20190c(0);
        this.f14825k.m20192b(a);
        if (!this.f14826l) {
            this.f14824j.mo22819a(this.f14823i, true);
            this.f14826l = true;
        }
        this.f14824j.mo22817a(this.f14825k);
        return 0;
    }
}
