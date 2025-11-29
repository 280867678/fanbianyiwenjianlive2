package com.google.android.exoplayer2.extractor.p188ts;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.MpegAudioHeader;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.extractor.p188ts.TsPayloadReader;
import com.google.android.exoplayer2.util.ParsableByteArray;

/* renamed from: com.google.android.exoplayer2.extractor.ts.m */
/* loaded from: classes.dex */
public final class MpegAudioReader implements ElementaryStreamReader {

    /* renamed from: a */
    private static final int f17083a = 0;

    /* renamed from: b */
    private static final int f17084b = 1;

    /* renamed from: c */
    private static final int f17085c = 2;

    /* renamed from: d */
    private static final int f17086d = 4;

    /* renamed from: e */
    private final ParsableByteArray f17087e;

    /* renamed from: f */
    private final MpegAudioHeader f17088f;

    /* renamed from: g */
    private final String f17089g;

    /* renamed from: h */
    private String f17090h;

    /* renamed from: i */
    private TrackOutput f17091i;

    /* renamed from: j */
    private int f17092j;

    /* renamed from: k */
    private int f17093k;

    /* renamed from: l */
    private boolean f17094l;

    /* renamed from: m */
    private boolean f17095m;

    /* renamed from: n */
    private long f17096n;

    /* renamed from: o */
    private int f17097o;

    /* renamed from: p */
    private long f17098p;

    @Override // com.google.android.exoplayer2.extractor.p188ts.ElementaryStreamReader
    /* renamed from: b */
    public void mo25401b() {
    }

    public MpegAudioReader() {
        this(null);
    }

    public MpegAudioReader(String str) {
        this.f17092j = 0;
        this.f17087e = new ParsableByteArray(4);
        this.f17087e.f20508a[0] = -1;
        this.f17088f = new MpegAudioHeader();
        this.f17089g = str;
    }

    @Override // com.google.android.exoplayer2.extractor.p188ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo25405a() {
        this.f17092j = 0;
        this.f17093k = 0;
        this.f17095m = false;
    }

    @Override // com.google.android.exoplayer2.extractor.p188ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo25403a(ExtractorOutput gVar, TsPayloadReader.C2563d dVar) {
        dVar.m25374a();
        this.f17090h = dVar.m25372c();
        this.f17091i = gVar.mo24200a(dVar.m25373b(), 1);
    }

    @Override // com.google.android.exoplayer2.extractor.p188ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo25404a(long j, boolean z) {
        this.f17098p = j;
    }

    @Override // com.google.android.exoplayer2.extractor.p188ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo25402a(ParsableByteArray qVar) {
        while (qVar.m22778b() > 0) {
            switch (this.f17092j) {
                case 0:
                    m25400b(qVar);
                    break;
                case 1:
                    m25399c(qVar);
                    break;
                case 2:
                    m25398d(qVar);
                    break;
            }
        }
    }

    /* renamed from: b */
    private void m25400b(ParsableByteArray qVar) {
        byte[] bArr = qVar.f20508a;
        int c = qVar.m22776c();
        for (int d = qVar.m22774d(); d < c; d++) {
            boolean z = (bArr[d] & 255) == 255;
            boolean z2 = this.f17095m && (bArr[d] & 224) == 224;
            this.f17095m = z;
            if (z2) {
                qVar.m22775c(d + 1);
                this.f17095m = false;
                this.f17087e.f20508a[1] = bArr[d];
                this.f17093k = 2;
                this.f17092j = 1;
                return;
            }
        }
        qVar.m22775c(c);
    }

    /* renamed from: c */
    private void m25399c(ParsableByteArray qVar) {
        int min = Math.min(qVar.m22778b(), 4 - this.f17093k);
        qVar.m22779a(this.f17087e.f20508a, this.f17093k, min);
        this.f17093k += min;
        if (this.f17093k >= 4) {
            this.f17087e.m22775c(0);
            if (!MpegAudioHeader.m25683a(this.f17087e.m22756s(), this.f17088f)) {
                this.f17093k = 0;
                this.f17092j = 1;
                return;
            }
            this.f17097o = this.f17088f.f16122d;
            if (!this.f17094l) {
                this.f17096n = (this.f17088f.f16126h * 1000000) / this.f17088f.f16123e;
                this.f17091i.mo23968a(Format.m26365a(this.f17090h, this.f17088f.f16121c, null, -1, 4096, this.f17088f.f16124f, this.f17088f.f16123e, null, null, 0, this.f17089g));
                this.f17094l = true;
            }
            this.f17087e.m22775c(0);
            this.f17091i.mo23961a(this.f17087e, 4);
            this.f17092j = 2;
        }
    }

    /* renamed from: d */
    private void m25398d(ParsableByteArray qVar) {
        int min = Math.min(qVar.m22778b(), this.f17097o - this.f17093k);
        this.f17091i.mo23961a(qVar, min);
        this.f17093k += min;
        int i = this.f17093k;
        int i2 = this.f17097o;
        if (i >= i2) {
            this.f17091i.mo23972a(this.f17098p, 1, i2, 0, null);
            this.f17098p += this.f17096n;
            this.f17093k = 0;
            this.f17092j = 0;
        }
    }
}
