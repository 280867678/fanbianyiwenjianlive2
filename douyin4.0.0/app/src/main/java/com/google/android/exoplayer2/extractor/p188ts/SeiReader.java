package com.google.android.exoplayer2.extractor.p188ts;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.extractor.p188ts.TsPayloadReader;
import com.google.android.exoplayer2.text.p194a.CeaUtil;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.extractor.ts.s */
/* loaded from: classes.dex */
final class SeiReader {

    /* renamed from: a */
    private final List<Format> f17163a;

    /* renamed from: b */
    private final TrackOutput[] f17164b;

    public SeiReader(List<Format> list) {
        this.f17163a = list;
        this.f17164b = new TrackOutput[list.size()];
    }

    /* renamed from: a */
    public void m25382a(ExtractorOutput gVar, TsPayloadReader.C2563d dVar) {
        for (int i = 0; i < this.f17164b.length; i++) {
            dVar.m25374a();
            TrackOutput a = gVar.mo24200a(dVar.m25373b(), 3);
            Format format = this.f17163a.get(i);
            String str = format.f15213h;
            boolean z = MimeTypes.f20437W.equals(str) || MimeTypes.f20438X.equals(str);
            Assertions.m22986a(z, "Invalid closed caption mime type provided: " + str);
            a.mo23968a(Format.m26364a(format.f15208c != null ? format.f15208c : dVar.m25372c(), str, (String) null, -1, format.f15231z, format.f15205A, format.f15206B, (DrmInitData) null));
            this.f17164b[i] = a;
        }
    }

    /* renamed from: a */
    public void m25383a(long j, ParsableByteArray qVar) {
        CeaUtil.m23812a(j, qVar, this.f17164b);
    }
}
