package com.google.android.exoplayer2.extractor.p168ts;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.audio.Ac3Util;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.extractor.p168ts.TsPayloadReader;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.liulishuo.filedownloader.model.FileDownloadStatus;

/* renamed from: com.google.android.exoplayer2.extractor.ts.b */
/* loaded from: classes.dex */
public final class Ac3Reader implements ElementaryStreamReader {

    /* renamed from: a */
    private static final int f14827a = 0;

    /* renamed from: b */
    private static final int f14828b = 1;

    /* renamed from: c */
    private static final int f14829c = 2;

    /* renamed from: d */
    private static final int f14830d = 128;

    /* renamed from: e */
    private final ParsableBitArray f14831e;

    /* renamed from: f */
    private final ParsableByteArray f14832f;

    /* renamed from: g */
    private final String f14833g;

    /* renamed from: h */
    private String f14834h;

    /* renamed from: i */
    private TrackOutput f14835i;

    /* renamed from: j */
    private int f14836j;

    /* renamed from: k */
    private int f14837k;

    /* renamed from: l */
    private boolean f14838l;

    /* renamed from: m */
    private long f14839m;

    /* renamed from: n */
    private Format f14840n;

    /* renamed from: o */
    private int f14841o;

    /* renamed from: p */
    private long f14842p;

    @Override // com.google.android.exoplayer2.extractor.p168ts.ElementaryStreamReader
    /* renamed from: b */
    public void mo22816b() {
    }

    public Ac3Reader() {
        this(null);
    }

    public Ac3Reader(String str) {
        this.f14831e = new ParsableBitArray(new byte[128]);
        this.f14832f = new ParsableByteArray(this.f14831e.f18478a);
        this.f14836j = 0;
        this.f14833g = str;
    }

    @Override // com.google.android.exoplayer2.extractor.p168ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo22820a() {
        this.f14836j = 0;
        this.f14837k = 0;
        this.f14838l = false;
    }

    @Override // com.google.android.exoplayer2.extractor.p168ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo22818a(ExtractorOutput gVar, TsPayloadReader.C2201d dVar) {
        dVar.m22789a();
        this.f14834h = dVar.m22787c();
        this.f14835i = gVar.mo21615a(dVar.m22788b(), 1);
    }

    @Override // com.google.android.exoplayer2.extractor.p168ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo22819a(long j, boolean z) {
        this.f14842p = j;
    }

    @Override // com.google.android.exoplayer2.extractor.p168ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo22817a(ParsableByteArray qVar) {
        while (qVar.m20193b() > 0) {
            switch (this.f14836j) {
                case 0:
                    if (!m22875b(qVar)) {
                        break;
                    } else {
                        this.f14836j = 1;
                        this.f14832f.f18482a[0] = FileDownloadStatus.f25395b;
                        this.f14832f.f18482a[1] = 119;
                        this.f14837k = 2;
                        break;
                    }
                case 1:
                    if (!m22876a(qVar, this.f14832f.f18482a, 128)) {
                        break;
                    } else {
                        m22874c();
                        this.f14832f.m20190c(0);
                        this.f14835i.mo21376a(this.f14832f, 128);
                        this.f14836j = 2;
                        break;
                    }
                case 2:
                    int min = Math.min(qVar.m20193b(), this.f14841o - this.f14837k);
                    this.f14835i.mo21376a(qVar, min);
                    this.f14837k += min;
                    int i = this.f14837k;
                    int i2 = this.f14841o;
                    if (i != i2) {
                        break;
                    } else {
                        this.f14835i.mo21387a(this.f14842p, 1, i2, 0, null);
                        this.f14842p += this.f14839m;
                        this.f14836j = 0;
                        break;
                    }
            }
        }
    }

    /* renamed from: a */
    private boolean m22876a(ParsableByteArray qVar, byte[] bArr, int i) {
        int min = Math.min(qVar.m20193b(), i - this.f14837k);
        qVar.m20194a(bArr, this.f14837k, min);
        this.f14837k += min;
        return this.f14837k == i;
    }

    /* renamed from: b */
    private boolean m22875b(ParsableByteArray qVar) {
        while (true) {
            boolean z = false;
            if (qVar.m20193b() <= 0) {
                return false;
            }
            if (!this.f14838l) {
                if (qVar.m20182h() == 11) {
                    z = true;
                }
                this.f14838l = z;
            } else {
                int h = qVar.m20182h();
                if (h == 119) {
                    this.f14838l = false;
                    return true;
                }
                if (h == 11) {
                    z = true;
                }
                this.f14838l = z;
            }
        }
    }

    /* renamed from: c */
    private void m22874c() {
        this.f14831e.m20222a(0);
        Ac3Util.SyncFrameInfo a = Ac3Util.m23631a(this.f14831e);
        if (!(this.f14840n != null && a.f13320h == this.f14840n.f13200u && a.f13319g == this.f14840n.f13201v && a.f13317e == this.f14840n.f13187h)) {
            this.f14840n = Format.m23780a(this.f14834h, a.f13317e, null, -1, -1, a.f13320h, a.f13319g, null, null, 0, this.f14833g);
            this.f14835i.mo21383a(this.f14840n);
        }
        this.f14841o = a.f13321i;
        this.f14839m = (a.f13322j * 1000000) / this.f14840n.f13201v;
    }
}
