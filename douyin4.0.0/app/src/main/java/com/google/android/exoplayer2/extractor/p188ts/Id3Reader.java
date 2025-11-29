package com.google.android.exoplayer2.extractor.p188ts;

import android.util.Log;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.extractor.p188ts.TsPayloadReader;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.ParsableByteArray;

/* renamed from: com.google.android.exoplayer2.extractor.ts.k */
/* loaded from: classes.dex */
public final class Id3Reader implements ElementaryStreamReader {

    /* renamed from: a */
    private static final String f17048a = "Id3Reader";

    /* renamed from: b */
    private static final int f17049b = 10;

    /* renamed from: c */
    private final ParsableByteArray f17050c = new ParsableByteArray(10);

    /* renamed from: d */
    private TrackOutput f17051d;

    /* renamed from: e */
    private boolean f17052e;

    /* renamed from: f */
    private long f17053f;

    /* renamed from: g */
    private int f17054g;

    /* renamed from: h */
    private int f17055h;

    @Override // com.google.android.exoplayer2.extractor.p188ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo25405a() {
        this.f17052e = false;
    }

    @Override // com.google.android.exoplayer2.extractor.p188ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo25403a(ExtractorOutput gVar, TsPayloadReader.C2563d dVar) {
        dVar.m25374a();
        this.f17051d = gVar.mo24200a(dVar.m25373b(), 4);
        this.f17051d.mo23968a(Format.m26360a(dVar.m25372c(), MimeTypes.f20436V, (String) null, -1, (DrmInitData) null));
    }

    @Override // com.google.android.exoplayer2.extractor.p188ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo25404a(long j, boolean z) {
        if (z) {
            this.f17052e = true;
            this.f17053f = j;
            this.f17054g = 0;
            this.f17055h = 0;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.p188ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo25402a(ParsableByteArray qVar) {
        if (this.f17052e) {
            int b = qVar.m22778b();
            int i = this.f17055h;
            if (i < 10) {
                int min = Math.min(b, 10 - i);
                System.arraycopy(qVar.f20508a, qVar.m22774d(), this.f17050c.f20508a, this.f17055h, min);
                if (this.f17055h + min == 10) {
                    this.f17050c.m22775c(0);
                    if (73 == this.f17050c.m22767h() && 68 == this.f17050c.m22767h() && 51 == this.f17050c.m22767h()) {
                        this.f17050c.m22773d(3);
                        this.f17054g = this.f17050c.m22751x() + 10;
                    } else {
                        Log.w(f17048a, "Discarding invalid ID3 tag");
                        this.f17052e = false;
                        return;
                    }
                }
            }
            int min2 = Math.min(b, this.f17054g - this.f17055h);
            this.f17051d.mo23961a(qVar, min2);
            this.f17055h += min2;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.p188ts.ElementaryStreamReader
    /* renamed from: b */
    public void mo25401b() {
        int i;
        if (this.f17052e && (i = this.f17054g) != 0 && this.f17055h == i) {
            this.f17051d.mo23972a(this.f17053f, 1, i, 0, null);
            this.f17052e = false;
        }
    }
}
