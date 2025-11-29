package com.google.android.exoplayer2.extractor.p188ts;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.audio.Ac3Util;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.extractor.p188ts.TsPayloadReader;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.liulishuo.filedownloader.model.FileDownloadStatus;

/* renamed from: com.google.android.exoplayer2.extractor.ts.b */
/* loaded from: classes.dex */
public final class Ac3Reader implements ElementaryStreamReader {

    /* renamed from: a */
    private static final int f16853a = 0;

    /* renamed from: b */
    private static final int f16854b = 1;

    /* renamed from: c */
    private static final int f16855c = 2;

    /* renamed from: d */
    private static final int f16856d = 128;

    /* renamed from: e */
    private final ParsableBitArray f16857e;

    /* renamed from: f */
    private final ParsableByteArray f16858f;

    /* renamed from: g */
    private final String f16859g;

    /* renamed from: h */
    private String f16860h;

    /* renamed from: i */
    private TrackOutput f16861i;

    /* renamed from: j */
    private int f16862j;

    /* renamed from: k */
    private int f16863k;

    /* renamed from: l */
    private boolean f16864l;

    /* renamed from: m */
    private long f16865m;

    /* renamed from: n */
    private Format f16866n;

    /* renamed from: o */
    private int f16867o;

    /* renamed from: p */
    private long f16868p;

    @Override // com.google.android.exoplayer2.extractor.p188ts.ElementaryStreamReader
    /* renamed from: b */
    public void mo25401b() {
    }

    public Ac3Reader() {
        this(null);
    }

    public Ac3Reader(String str) {
        this.f16857e = new ParsableBitArray(new byte[128]);
        this.f16858f = new ParsableByteArray(this.f16857e.f20504a);
        this.f16862j = 0;
        this.f16859g = str;
    }

    @Override // com.google.android.exoplayer2.extractor.p188ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo25405a() {
        this.f16862j = 0;
        this.f16863k = 0;
        this.f16864l = false;
    }

    @Override // com.google.android.exoplayer2.extractor.p188ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo25403a(ExtractorOutput gVar, TsPayloadReader.C2563d dVar) {
        dVar.m25374a();
        this.f16860h = dVar.m25372c();
        this.f16861i = gVar.mo24200a(dVar.m25373b(), 1);
    }

    @Override // com.google.android.exoplayer2.extractor.p188ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo25404a(long j, boolean z) {
        this.f16868p = j;
    }

    @Override // com.google.android.exoplayer2.extractor.p188ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo25402a(ParsableByteArray qVar) {
        while (qVar.m22778b() > 0) {
            switch (this.f16862j) {
                case 0:
                    if (!m25460b(qVar)) {
                        break;
                    } else {
                        this.f16862j = 1;
                        this.f16858f.f20508a[0] = FileDownloadStatus.f27579b;
                        this.f16858f.f20508a[1] = 119;
                        this.f16863k = 2;
                        break;
                    }
                case 1:
                    if (!m25461a(qVar, this.f16858f.f20508a, 128)) {
                        break;
                    } else {
                        m25459c();
                        this.f16858f.m22775c(0);
                        this.f16861i.mo23961a(this.f16858f, 128);
                        this.f16862j = 2;
                        break;
                    }
                case 2:
                    int min = Math.min(qVar.m22778b(), this.f16867o - this.f16863k);
                    this.f16861i.mo23961a(qVar, min);
                    this.f16863k += min;
                    int i = this.f16863k;
                    int i2 = this.f16867o;
                    if (i != i2) {
                        break;
                    } else {
                        this.f16861i.mo23972a(this.f16868p, 1, i2, 0, null);
                        this.f16868p += this.f16865m;
                        this.f16862j = 0;
                        break;
                    }
            }
        }
    }

    /* renamed from: a */
    private boolean m25461a(ParsableByteArray qVar, byte[] bArr, int i) {
        int min = Math.min(qVar.m22778b(), i - this.f16863k);
        qVar.m22779a(bArr, this.f16863k, min);
        this.f16863k += min;
        return this.f16863k == i;
    }

    /* renamed from: b */
    private boolean m25460b(ParsableByteArray qVar) {
        while (true) {
            boolean z = false;
            if (qVar.m22778b() <= 0) {
                return false;
            }
            if (!this.f16864l) {
                if (qVar.m22767h() == 11) {
                    z = true;
                }
                this.f16864l = z;
            } else {
                int h = qVar.m22767h();
                if (h == 119) {
                    this.f16864l = false;
                    return true;
                }
                if (h == 11) {
                    z = true;
                }
                this.f16864l = z;
            }
        }
    }

    /* renamed from: c */
    private void m25459c() {
        this.f16857e.m22807a(0);
        Ac3Util.SyncFrameInfo a = Ac3Util.m26216a(this.f16857e);
        if (!(this.f16866n != null && a.f15346h == this.f16866n.f15226u && a.f15345g == this.f16866n.f15227v && a.f15343e == this.f16866n.f15213h)) {
            this.f16866n = Format.m26365a(this.f16860h, a.f15343e, null, -1, -1, a.f15346h, a.f15345g, null, null, 0, this.f16859g);
            this.f16861i.mo23968a(this.f16866n);
        }
        this.f16867o = a.f15347i;
        this.f16865m = (a.f15348j * 1000000) / this.f16866n.f15227v;
    }
}
