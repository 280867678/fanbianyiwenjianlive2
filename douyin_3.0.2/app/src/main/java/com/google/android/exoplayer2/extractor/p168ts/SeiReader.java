package com.google.android.exoplayer2.extractor.p168ts;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.extractor.p168ts.TsPayloadReader;
import com.google.android.exoplayer2.text.p174a.CeaUtil;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.extractor.ts.s */
/* loaded from: classes.dex */
final class SeiReader {

    /* renamed from: a */
    private final List<Format> f15137a;

    /* renamed from: b */
    private final TrackOutput[] f15138b;

    public SeiReader(List<Format> list) {
        this.f15137a = list;
        this.f15138b = new TrackOutput[list.size()];
    }

    /* renamed from: a */
    public void m22797a(ExtractorOutput gVar, TsPayloadReader.C2201d dVar) {
        for (int i = 0; i < this.f15138b.length; i++) {
            dVar.m22789a();
            TrackOutput a = gVar.mo21615a(dVar.m22788b(), 3);
            Format format = this.f15137a.get(i);
            String str = format.f13187h;
            boolean z = MimeTypes.f18411W.equals(str) || MimeTypes.f18412X.equals(str);
            Assertions.m20401a(z, "Invalid closed caption mime type provided: " + str);
            a.mo21383a(Format.m23779a(format.f13182c != null ? format.f13182c : dVar.m22787c(), str, (String) null, -1, format.f13205z, format.f13179A, format.f13180B, (DrmInitData) null));
            this.f15138b[i] = a;
        }
    }

    /* renamed from: a */
    public void m22798a(long j, ParsableByteArray qVar) {
        CeaUtil.m21227a(j, qVar, this.f15138b);
    }
}
