package com.google.android.exoplayer2.extractor.p188ts;

import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.extractor.p188ts.TsPayloadReader;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;

/* renamed from: com.google.android.exoplayer2.extractor.ts.t */
/* loaded from: classes.dex */
public final class SpliceInfoSectionReader implements SectionPayloadReader {

    /* renamed from: a */
    private TimestampAdjuster f17165a;

    /* renamed from: b */
    private TrackOutput f17166b;

    /* renamed from: c */
    private boolean f17167c;

    @Override // com.google.android.exoplayer2.extractor.p188ts.SectionPayloadReader
    /* renamed from: a */
    public void mo25380a(TimestampAdjuster yVar, ExtractorOutput gVar, TsPayloadReader.C2563d dVar) {
        this.f17165a = yVar;
        dVar.m25374a();
        this.f17166b = gVar.mo24200a(dVar.m25373b(), 4);
        this.f17166b.mo23968a(Format.m26360a(dVar.m25372c(), MimeTypes.f20448ag, (String) null, -1, (DrmInitData) null));
    }

    @Override // com.google.android.exoplayer2.extractor.p188ts.SectionPayloadReader
    /* renamed from: a */
    public void mo25381a(ParsableByteArray qVar) {
        if (!this.f17167c) {
            if (this.f17165a.m22703c() != C2423C.f15137b) {
                this.f17166b.mo23968a(Format.m26372a(null, MimeTypes.f20448ag, this.f17165a.m22703c()));
                this.f17167c = true;
            } else {
                return;
            }
        }
        int b = qVar.m22778b();
        this.f17166b.mo23961a(qVar, b);
        this.f17166b.mo23972a(this.f17165a.m22705b(), 1, b, 0, null);
    }
}
