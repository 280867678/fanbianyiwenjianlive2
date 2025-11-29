package com.google.android.exoplayer2.extractor.flv;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.AbstractC6234o;
import com.google.android.exoplayer2.extractor.flv.TagPayloadReader;
import com.google.android.exoplayer2.util.C6830o;
import com.google.android.exoplayer2.util.C6836r;
import com.google.android.exoplayer2.video.C6853a;

/* renamed from: com.google.android.exoplayer2.extractor.flv.d */
/* loaded from: classes4.dex */
final class C6186d extends TagPayloadReader {

    /* renamed from: b */
    private static final int f18910b = 7;

    /* renamed from: c */
    private static final int f18911c = 1;

    /* renamed from: d */
    private static final int f18912d = 5;

    /* renamed from: e */
    private static final int f18913e = 0;

    /* renamed from: f */
    private static final int f18914f = 1;

    /* renamed from: g */
    private final C6836r f18915g = new C6836r(C6830o.f22601a);

    /* renamed from: h */
    private final C6836r f18916h = new C6836r(4);

    /* renamed from: i */
    private int f18917i;

    /* renamed from: j */
    private boolean f18918j;

    /* renamed from: k */
    private int f18919k;

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    /* renamed from: a */
    public void mo50305a() {
    }

    public C6186d(AbstractC6234o oVar) {
        super(oVar);
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    /* renamed from: a */
    protected boolean mo50304a(C6836r rVar) throws TagPayloadReader.UnsupportedFormatException {
        int h = rVar.m47588h();
        int i = (h >> 4) & 15;
        int i2 = h & 15;
        if (i2 == 7) {
            this.f18919k = i;
            return i != 5;
        }
        throw new TagPayloadReader.UnsupportedFormatException("Video format not supported: " + i2);
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    /* renamed from: a */
    protected void mo50303a(C6836r rVar, long j) throws ParserException {
        int h = rVar.m47588h();
        long n = j + (rVar.m47582n() * 1000);
        if (h == 0 && !this.f18918j) {
            C6836r rVar2 = new C6836r(new byte[rVar.m47599b()]);
            rVar.m47600a(rVar2.f22633a, 0, rVar.m47599b());
            C6853a a = C6853a.m47515a(rVar2);
            this.f18917i = a.f22692b;
            this.f18862a.mo48808a(Format.m51136a((String) null, "video/avc", (String) null, -1, -1, a.f22693c, a.f22694d, -1.0f, a.f22691a, -1, a.f22695e, (DrmInitData) null));
            this.f18918j = true;
        } else if (h == 1 && this.f18918j) {
            byte[] bArr = this.f18916h.f22633a;
            bArr[0] = 0;
            bArr[1] = 0;
            bArr[2] = 0;
            int i = 4 - this.f18917i;
            int i2 = 0;
            while (rVar.m47599b() > 0) {
                rVar.m47600a(this.f18916h.f22633a, i, this.f18917i);
                this.f18916h.m47596c(0);
                int y = this.f18916h.m47571y();
                this.f18915g.m47596c(0);
                this.f18862a.mo48801a(this.f18915g, 4);
                this.f18862a.mo48801a(rVar, y);
                i2 = i2 + 4 + y;
            }
            this.f18862a.mo48812a(n, this.f18919k == 1 ? 1 : 0, i2, 0, null);
        }
    }
}
