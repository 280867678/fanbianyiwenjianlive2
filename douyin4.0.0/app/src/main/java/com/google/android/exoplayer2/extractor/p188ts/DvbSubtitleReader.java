package com.google.android.exoplayer2.extractor.p188ts;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.extractor.p188ts.TsPayloadReader;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.extractor.ts.f */
/* loaded from: classes.dex */
public final class DvbSubtitleReader implements ElementaryStreamReader {

    /* renamed from: a */
    private final List<TsPayloadReader.C2560a> f16924a;

    /* renamed from: b */
    private final TrackOutput[] f16925b;

    /* renamed from: c */
    private boolean f16926c;

    /* renamed from: d */
    private int f16927d;

    /* renamed from: e */
    private int f16928e;

    /* renamed from: f */
    private long f16929f;

    public DvbSubtitleReader(List<TsPayloadReader.C2560a> list) {
        this.f16924a = list;
        this.f16925b = new TrackOutput[list.size()];
    }

    @Override // com.google.android.exoplayer2.extractor.p188ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo25405a() {
        this.f16926c = false;
    }

    @Override // com.google.android.exoplayer2.extractor.p188ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo25403a(ExtractorOutput gVar, TsPayloadReader.C2563d dVar) {
        for (int i = 0; i < this.f16925b.length; i++) {
            TsPayloadReader.C2560a aVar = this.f16924a.get(i);
            dVar.m25374a();
            TrackOutput a = gVar.mo24200a(dVar.m25373b(), 3);
            a.mo23968a(Format.m26361a(dVar.m25372c(), MimeTypes.f20451aj, (String) null, -1, 0, Collections.singletonList(aVar.f17170c), aVar.f17168a, (DrmInitData) null));
            this.f16925b[i] = a;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.p188ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo25404a(long j, boolean z) {
        if (z) {
            this.f16926c = true;
            this.f16929f = j;
            this.f16928e = 0;
            this.f16927d = 2;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.p188ts.ElementaryStreamReader
    /* renamed from: b */
    public void mo25401b() {
        if (this.f16926c) {
            for (TrackOutput oVar : this.f16925b) {
                oVar.mo23972a(this.f16929f, 1, this.f16928e, 0, null);
            }
            this.f16926c = false;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.p188ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo25402a(ParsableByteArray qVar) {
        TrackOutput[] oVarArr;
        if (!this.f16926c) {
            return;
        }
        if (this.f16927d != 2 || m25446a(qVar, 32)) {
            if (this.f16927d != 1 || m25446a(qVar, 0)) {
                int d = qVar.m22774d();
                int b = qVar.m22778b();
                for (TrackOutput oVar : this.f16925b) {
                    qVar.m22775c(d);
                    oVar.mo23961a(qVar, b);
                }
                this.f16928e += b;
            }
        }
    }

    /* renamed from: a */
    private boolean m25446a(ParsableByteArray qVar, int i) {
        if (qVar.m22778b() == 0) {
            return false;
        }
        if (qVar.m22767h() != i) {
            this.f16926c = false;
        }
        this.f16927d--;
        return this.f16926c;
    }
}
