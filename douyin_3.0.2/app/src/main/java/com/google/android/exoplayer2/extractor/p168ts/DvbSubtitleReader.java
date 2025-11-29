package com.google.android.exoplayer2.extractor.p168ts;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.extractor.p168ts.TsPayloadReader;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.extractor.ts.f */
/* loaded from: classes.dex */
public final class DvbSubtitleReader implements ElementaryStreamReader {

    /* renamed from: a */
    private final List<TsPayloadReader.C2198a> f14898a;

    /* renamed from: b */
    private final TrackOutput[] f14899b;

    /* renamed from: c */
    private boolean f14900c;

    /* renamed from: d */
    private int f14901d;

    /* renamed from: e */
    private int f14902e;

    /* renamed from: f */
    private long f14903f;

    public DvbSubtitleReader(List<TsPayloadReader.C2198a> list) {
        this.f14898a = list;
        this.f14899b = new TrackOutput[list.size()];
    }

    @Override // com.google.android.exoplayer2.extractor.p168ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo22820a() {
        this.f14900c = false;
    }

    @Override // com.google.android.exoplayer2.extractor.p168ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo22818a(ExtractorOutput gVar, TsPayloadReader.C2201d dVar) {
        for (int i = 0; i < this.f14899b.length; i++) {
            TsPayloadReader.C2198a aVar = this.f14898a.get(i);
            dVar.m22789a();
            TrackOutput a = gVar.mo21615a(dVar.m22788b(), 3);
            a.mo21383a(Format.m23776a(dVar.m22787c(), MimeTypes.f18425aj, (String) null, -1, 0, Collections.singletonList(aVar.f15144c), aVar.f15142a, (DrmInitData) null));
            this.f14899b[i] = a;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.p168ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo22819a(long j, boolean z) {
        if (z) {
            this.f14900c = true;
            this.f14903f = j;
            this.f14902e = 0;
            this.f14901d = 2;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.p168ts.ElementaryStreamReader
    /* renamed from: b */
    public void mo22816b() {
        if (this.f14900c) {
            for (TrackOutput oVar : this.f14899b) {
                oVar.mo21387a(this.f14903f, 1, this.f14902e, 0, null);
            }
            this.f14900c = false;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.p168ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo22817a(ParsableByteArray qVar) {
        TrackOutput[] oVarArr;
        if (!this.f14900c) {
            return;
        }
        if (this.f14901d != 2 || m22861a(qVar, 32)) {
            if (this.f14901d != 1 || m22861a(qVar, 0)) {
                int d = qVar.m20189d();
                int b = qVar.m20193b();
                for (TrackOutput oVar : this.f14899b) {
                    qVar.m20190c(d);
                    oVar.mo21376a(qVar, b);
                }
                this.f14902e += b;
            }
        }
    }

    /* renamed from: a */
    private boolean m22861a(ParsableByteArray qVar, int i) {
        if (qVar.m20193b() == 0) {
            return false;
        }
        if (qVar.m20182h() != i) {
            this.f14900c = false;
        }
        this.f14901d--;
        return this.f14900c;
    }
}
