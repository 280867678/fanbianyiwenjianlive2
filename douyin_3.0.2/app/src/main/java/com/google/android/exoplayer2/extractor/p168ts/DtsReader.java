package com.google.android.exoplayer2.extractor.p168ts;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.audio.DtsUtil;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.extractor.p168ts.TsPayloadReader;
import com.google.android.exoplayer2.util.ParsableByteArray;

/* renamed from: com.google.android.exoplayer2.extractor.ts.e */
/* loaded from: classes.dex */
public final class DtsReader implements ElementaryStreamReader {

    /* renamed from: a */
    private static final int f14883a = 0;

    /* renamed from: b */
    private static final int f14884b = 1;

    /* renamed from: c */
    private static final int f14885c = 2;

    /* renamed from: d */
    private static final int f14886d = 18;

    /* renamed from: f */
    private final String f14888f;

    /* renamed from: g */
    private String f14889g;

    /* renamed from: h */
    private TrackOutput f14890h;

    /* renamed from: j */
    private int f14892j;

    /* renamed from: k */
    private int f14893k;

    /* renamed from: l */
    private long f14894l;

    /* renamed from: m */
    private Format f14895m;

    /* renamed from: n */
    private int f14896n;

    /* renamed from: o */
    private long f14897o;

    /* renamed from: e */
    private final ParsableByteArray f14887e = new ParsableByteArray(new byte[18]);

    /* renamed from: i */
    private int f14891i = 0;

    @Override // com.google.android.exoplayer2.extractor.p168ts.ElementaryStreamReader
    /* renamed from: b */
    public void mo22816b() {
    }

    public DtsReader(String str) {
        this.f14888f = str;
    }

    @Override // com.google.android.exoplayer2.extractor.p168ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo22820a() {
        this.f14891i = 0;
        this.f14892j = 0;
        this.f14893k = 0;
    }

    @Override // com.google.android.exoplayer2.extractor.p168ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo22818a(ExtractorOutput gVar, TsPayloadReader.C2201d dVar) {
        dVar.m22789a();
        this.f14889g = dVar.m22787c();
        this.f14890h = gVar.mo21615a(dVar.m22788b(), 1);
    }

    @Override // com.google.android.exoplayer2.extractor.p168ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo22819a(long j, boolean z) {
        this.f14897o = j;
    }

    @Override // com.google.android.exoplayer2.extractor.p168ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo22817a(ParsableByteArray qVar) {
        while (qVar.m20193b() > 0) {
            switch (this.f14891i) {
                case 0:
                    if (!m22863b(qVar)) {
                        break;
                    } else {
                        this.f14891i = 1;
                        break;
                    }
                case 1:
                    if (!m22864a(qVar, this.f14887e.f18482a, 18)) {
                        break;
                    } else {
                        m22862c();
                        this.f14887e.m20190c(0);
                        this.f14890h.mo21376a(this.f14887e, 18);
                        this.f14891i = 2;
                        break;
                    }
                case 2:
                    int min = Math.min(qVar.m20193b(), this.f14896n - this.f14892j);
                    this.f14890h.mo21376a(qVar, min);
                    this.f14892j += min;
                    int i = this.f14892j;
                    int i2 = this.f14896n;
                    if (i != i2) {
                        break;
                    } else {
                        this.f14890h.mo21387a(this.f14897o, 1, i2, 0, null);
                        this.f14897o += this.f14894l;
                        this.f14891i = 0;
                        break;
                    }
            }
        }
    }

    /* renamed from: a */
    private boolean m22864a(ParsableByteArray qVar, byte[] bArr, int i) {
        int min = Math.min(qVar.m20193b(), i - this.f14892j);
        qVar.m20194a(bArr, this.f14892j, min);
        this.f14892j += min;
        return this.f14892j == i;
    }

    /* renamed from: b */
    private boolean m22863b(ParsableByteArray qVar) {
        while (qVar.m20193b() > 0) {
            this.f14893k <<= 8;
            this.f14893k |= qVar.m20182h();
            if (DtsUtil.m23509a(this.f14893k)) {
                this.f14887e.f18482a[0] = (byte) ((this.f14893k >> 24) & 255);
                this.f14887e.f18482a[1] = (byte) ((this.f14893k >> 16) & 255);
                this.f14887e.f18482a[2] = (byte) ((this.f14893k >> 8) & 255);
                this.f14887e.f18482a[3] = (byte) (this.f14893k & 255);
                this.f14892j = 4;
                this.f14893k = 0;
                return true;
            }
        }
        return false;
    }

    /* renamed from: c */
    private void m22862c() {
        byte[] bArr = this.f14887e.f18482a;
        if (this.f14895m == null) {
            this.f14895m = DtsUtil.m23506a(bArr, this.f14889g, this.f14888f, null);
            this.f14890h.mo21383a(this.f14895m);
        }
        this.f14896n = DtsUtil.m23505b(bArr);
        this.f14894l = (int) ((DtsUtil.m23507a(bArr) * 1000000) / this.f14895m.f13201v);
    }
}
