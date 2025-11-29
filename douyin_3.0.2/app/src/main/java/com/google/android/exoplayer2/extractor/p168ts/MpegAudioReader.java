package com.google.android.exoplayer2.extractor.p168ts;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.MpegAudioHeader;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.extractor.p168ts.TsPayloadReader;
import com.google.android.exoplayer2.util.ParsableByteArray;

/* renamed from: com.google.android.exoplayer2.extractor.ts.m */
/* loaded from: classes.dex */
public final class MpegAudioReader implements ElementaryStreamReader {

    /* renamed from: a */
    private static final int f15057a = 0;

    /* renamed from: b */
    private static final int f15058b = 1;

    /* renamed from: c */
    private static final int f15059c = 2;

    /* renamed from: d */
    private static final int f15060d = 4;

    /* renamed from: e */
    private final ParsableByteArray f15061e;

    /* renamed from: f */
    private final MpegAudioHeader f15062f;

    /* renamed from: g */
    private final String f15063g;

    /* renamed from: h */
    private String f15064h;

    /* renamed from: i */
    private TrackOutput f15065i;

    /* renamed from: j */
    private int f15066j;

    /* renamed from: k */
    private int f15067k;

    /* renamed from: l */
    private boolean f15068l;

    /* renamed from: m */
    private boolean f15069m;

    /* renamed from: n */
    private long f15070n;

    /* renamed from: o */
    private int f15071o;

    /* renamed from: p */
    private long f15072p;

    @Override // com.google.android.exoplayer2.extractor.p168ts.ElementaryStreamReader
    /* renamed from: b */
    public void mo22816b() {
    }

    public MpegAudioReader() {
        this(null);
    }

    public MpegAudioReader(String str) {
        this.f15066j = 0;
        this.f15061e = new ParsableByteArray(4);
        this.f15061e.f18482a[0] = -1;
        this.f15062f = new MpegAudioHeader();
        this.f15063g = str;
    }

    @Override // com.google.android.exoplayer2.extractor.p168ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo22820a() {
        this.f15066j = 0;
        this.f15067k = 0;
        this.f15069m = false;
    }

    @Override // com.google.android.exoplayer2.extractor.p168ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo22818a(ExtractorOutput gVar, TsPayloadReader.C2201d dVar) {
        dVar.m22789a();
        this.f15064h = dVar.m22787c();
        this.f15065i = gVar.mo21615a(dVar.m22788b(), 1);
    }

    @Override // com.google.android.exoplayer2.extractor.p168ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo22819a(long j, boolean z) {
        this.f15072p = j;
    }

    @Override // com.google.android.exoplayer2.extractor.p168ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo22817a(ParsableByteArray qVar) {
        while (qVar.m20193b() > 0) {
            switch (this.f15066j) {
                case 0:
                    m22815b(qVar);
                    break;
                case 1:
                    m22814c(qVar);
                    break;
                case 2:
                    m22813d(qVar);
                    break;
            }
        }
    }

    /* renamed from: b */
    private void m22815b(ParsableByteArray qVar) {
        byte[] bArr = qVar.f18482a;
        int c = qVar.m20191c();
        for (int d = qVar.m20189d(); d < c; d++) {
            boolean z = (bArr[d] & 255) == 255;
            boolean z2 = this.f15069m && (bArr[d] & 224) == 224;
            this.f15069m = z;
            if (z2) {
                qVar.m20190c(d + 1);
                this.f15069m = false;
                this.f15061e.f18482a[1] = bArr[d];
                this.f15067k = 2;
                this.f15066j = 1;
                return;
            }
        }
        qVar.m20190c(c);
    }

    /* renamed from: c */
    private void m22814c(ParsableByteArray qVar) {
        int min = Math.min(qVar.m20193b(), 4 - this.f15067k);
        qVar.m20194a(this.f15061e.f18482a, this.f15067k, min);
        this.f15067k += min;
        if (this.f15067k >= 4) {
            this.f15061e.m20190c(0);
            if (!MpegAudioHeader.m23098a(this.f15061e.m20171s(), this.f15062f)) {
                this.f15067k = 0;
                this.f15066j = 1;
                return;
            }
            this.f15071o = this.f15062f.f14096d;
            if (!this.f15068l) {
                this.f15070n = (this.f15062f.f14100h * 1000000) / this.f15062f.f14097e;
                this.f15065i.mo21383a(Format.m23780a(this.f15064h, this.f15062f.f14095c, null, -1, 4096, this.f15062f.f14098f, this.f15062f.f14097e, null, null, 0, this.f15063g));
                this.f15068l = true;
            }
            this.f15061e.m20190c(0);
            this.f15065i.mo21376a(this.f15061e, 4);
            this.f15066j = 2;
        }
    }

    /* renamed from: d */
    private void m22813d(ParsableByteArray qVar) {
        int min = Math.min(qVar.m20193b(), this.f15071o - this.f15067k);
        this.f15065i.mo21376a(qVar, min);
        this.f15067k += min;
        int i = this.f15067k;
        int i2 = this.f15071o;
        if (i >= i2) {
            this.f15065i.mo21387a(this.f15072p, 1, i2, 0, null);
            this.f15072p += this.f15070n;
            this.f15067k = 0;
            this.f15066j = 0;
        }
    }
}
