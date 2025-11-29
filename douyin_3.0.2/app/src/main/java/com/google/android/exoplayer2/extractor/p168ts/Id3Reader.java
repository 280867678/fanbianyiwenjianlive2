package com.google.android.exoplayer2.extractor.p168ts;

import android.util.Log;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.extractor.p168ts.TsPayloadReader;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.ParsableByteArray;

/* renamed from: com.google.android.exoplayer2.extractor.ts.k */
/* loaded from: classes.dex */
public final class Id3Reader implements ElementaryStreamReader {

    /* renamed from: a */
    private static final String f15022a = "Id3Reader";

    /* renamed from: b */
    private static final int f15023b = 10;

    /* renamed from: c */
    private final ParsableByteArray f15024c = new ParsableByteArray(10);

    /* renamed from: d */
    private TrackOutput f15025d;

    /* renamed from: e */
    private boolean f15026e;

    /* renamed from: f */
    private long f15027f;

    /* renamed from: g */
    private int f15028g;

    /* renamed from: h */
    private int f15029h;

    @Override // com.google.android.exoplayer2.extractor.p168ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo22820a() {
        this.f15026e = false;
    }

    @Override // com.google.android.exoplayer2.extractor.p168ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo22818a(ExtractorOutput gVar, TsPayloadReader.C2201d dVar) {
        dVar.m22789a();
        this.f15025d = gVar.mo21615a(dVar.m22788b(), 4);
        this.f15025d.mo21383a(Format.m23775a(dVar.m22787c(), MimeTypes.f18410V, (String) null, -1, (DrmInitData) null));
    }

    @Override // com.google.android.exoplayer2.extractor.p168ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo22819a(long j, boolean z) {
        if (z) {
            this.f15026e = true;
            this.f15027f = j;
            this.f15028g = 0;
            this.f15029h = 0;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.p168ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo22817a(ParsableByteArray qVar) {
        if (this.f15026e) {
            int b = qVar.m20193b();
            int i = this.f15029h;
            if (i < 10) {
                int min = Math.min(b, 10 - i);
                System.arraycopy(qVar.f18482a, qVar.m20189d(), this.f15024c.f18482a, this.f15029h, min);
                if (this.f15029h + min == 10) {
                    this.f15024c.m20190c(0);
                    if (73 == this.f15024c.m20182h() && 68 == this.f15024c.m20182h() && 51 == this.f15024c.m20182h()) {
                        this.f15024c.m20188d(3);
                        this.f15028g = this.f15024c.m20166x() + 10;
                    } else {
                        Log.w(f15022a, "Discarding invalid ID3 tag");
                        this.f15026e = false;
                        return;
                    }
                }
            }
            int min2 = Math.min(b, this.f15028g - this.f15029h);
            this.f15025d.mo21376a(qVar, min2);
            this.f15029h += min2;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.p168ts.ElementaryStreamReader
    /* renamed from: b */
    public void mo22816b() {
        int i;
        if (this.f15026e && (i = this.f15028g) != 0 && this.f15029h == i) {
            this.f15025d.mo21387a(this.f15027f, 1, i, 0, null);
            this.f15026e = false;
        }
    }
}
