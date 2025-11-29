package com.google.android.exoplayer2.extractor.p168ts;

import com.google.android.exoplayer2.C2061C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.extractor.p168ts.TsPayloadReader;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;

/* renamed from: com.google.android.exoplayer2.extractor.ts.t */
/* loaded from: classes.dex */
public final class SpliceInfoSectionReader implements SectionPayloadReader {

    /* renamed from: a */
    private TimestampAdjuster f15139a;

    /* renamed from: b */
    private TrackOutput f15140b;

    /* renamed from: c */
    private boolean f15141c;

    @Override // com.google.android.exoplayer2.extractor.p168ts.SectionPayloadReader
    /* renamed from: a */
    public void mo22795a(TimestampAdjuster yVar, ExtractorOutput gVar, TsPayloadReader.C2201d dVar) {
        this.f15139a = yVar;
        dVar.m22789a();
        this.f15140b = gVar.mo21615a(dVar.m22788b(), 4);
        this.f15140b.mo21383a(Format.m23775a(dVar.m22787c(), MimeTypes.f18422ag, (String) null, -1, (DrmInitData) null));
    }

    @Override // com.google.android.exoplayer2.extractor.p168ts.SectionPayloadReader
    /* renamed from: a */
    public void mo22796a(ParsableByteArray qVar) {
        if (!this.f15141c) {
            if (this.f15139a.m20118c() != C2061C.f13111b) {
                this.f15140b.mo21383a(Format.m23787a(null, MimeTypes.f18422ag, this.f15139a.m20118c()));
                this.f15141c = true;
            } else {
                return;
            }
        }
        int b = qVar.m20193b();
        this.f15140b.mo21376a(qVar, b);
        this.f15140b.mo21387a(this.f15139a.m20120b(), 1, b, 0, null);
    }
}
