package com.google.android.exoplayer2.extractor.p188ts;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.audio.DtsUtil;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.extractor.p188ts.TsPayloadReader;
import com.google.android.exoplayer2.util.ParsableByteArray;

/* renamed from: com.google.android.exoplayer2.extractor.ts.e */
/* loaded from: classes.dex */
public final class DtsReader implements ElementaryStreamReader {

    /* renamed from: a */
    private static final int f16909a = 0;

    /* renamed from: b */
    private static final int f16910b = 1;

    /* renamed from: c */
    private static final int f16911c = 2;

    /* renamed from: d */
    private static final int f16912d = 18;

    /* renamed from: f */
    private final String f16914f;

    /* renamed from: g */
    private String f16915g;

    /* renamed from: h */
    private TrackOutput f16916h;

    /* renamed from: j */
    private int f16918j;

    /* renamed from: k */
    private int f16919k;

    /* renamed from: l */
    private long f16920l;

    /* renamed from: m */
    private Format f16921m;

    /* renamed from: n */
    private int f16922n;

    /* renamed from: o */
    private long f16923o;

    /* renamed from: e */
    private final ParsableByteArray f16913e = new ParsableByteArray(new byte[18]);

    /* renamed from: i */
    private int f16917i = 0;

    @Override // com.google.android.exoplayer2.extractor.p188ts.ElementaryStreamReader
    /* renamed from: b */
    public void mo25401b() {
    }

    public DtsReader(String str) {
        this.f16914f = str;
    }

    @Override // com.google.android.exoplayer2.extractor.p188ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo25405a() {
        this.f16917i = 0;
        this.f16918j = 0;
        this.f16919k = 0;
    }

    @Override // com.google.android.exoplayer2.extractor.p188ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo25403a(ExtractorOutput gVar, TsPayloadReader.C2563d dVar) {
        dVar.m25374a();
        this.f16915g = dVar.m25372c();
        this.f16916h = gVar.mo24200a(dVar.m25373b(), 1);
    }

    @Override // com.google.android.exoplayer2.extractor.p188ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo25404a(long j, boolean z) {
        this.f16923o = j;
    }

    @Override // com.google.android.exoplayer2.extractor.p188ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo25402a(ParsableByteArray qVar) {
        while (qVar.m22778b() > 0) {
            switch (this.f16917i) {
                case 0:
                    if (!m25448b(qVar)) {
                        break;
                    } else {
                        this.f16917i = 1;
                        break;
                    }
                case 1:
                    if (!m25449a(qVar, this.f16913e.f20508a, 18)) {
                        break;
                    } else {
                        m25447c();
                        this.f16913e.m22775c(0);
                        this.f16916h.mo23961a(this.f16913e, 18);
                        this.f16917i = 2;
                        break;
                    }
                case 2:
                    int min = Math.min(qVar.m22778b(), this.f16922n - this.f16918j);
                    this.f16916h.mo23961a(qVar, min);
                    this.f16918j += min;
                    int i = this.f16918j;
                    int i2 = this.f16922n;
                    if (i != i2) {
                        break;
                    } else {
                        this.f16916h.mo23972a(this.f16923o, 1, i2, 0, null);
                        this.f16923o += this.f16920l;
                        this.f16917i = 0;
                        break;
                    }
            }
        }
    }

    /* renamed from: a */
    private boolean m25449a(ParsableByteArray qVar, byte[] bArr, int i) {
        int min = Math.min(qVar.m22778b(), i - this.f16918j);
        qVar.m22779a(bArr, this.f16918j, min);
        this.f16918j += min;
        return this.f16918j == i;
    }

    /* renamed from: b */
    private boolean m25448b(ParsableByteArray qVar) {
        while (qVar.m22778b() > 0) {
            this.f16919k <<= 8;
            this.f16919k |= qVar.m22767h();
            if (DtsUtil.m26094a(this.f16919k)) {
                this.f16913e.f20508a[0] = (byte) ((this.f16919k >> 24) & 255);
                this.f16913e.f20508a[1] = (byte) ((this.f16919k >> 16) & 255);
                this.f16913e.f20508a[2] = (byte) ((this.f16919k >> 8) & 255);
                this.f16913e.f20508a[3] = (byte) (this.f16919k & 255);
                this.f16918j = 4;
                this.f16919k = 0;
                return true;
            }
        }
        return false;
    }

    /* renamed from: c */
    private void m25447c() {
        byte[] bArr = this.f16913e.f20508a;
        if (this.f16921m == null) {
            this.f16921m = DtsUtil.m26091a(bArr, this.f16915g, this.f16914f, null);
            this.f16916h.mo23968a(this.f16921m);
        }
        this.f16922n = DtsUtil.m26090b(bArr);
        this.f16920l = (int) ((DtsUtil.m26092a(bArr) * 1000000) / this.f16921m.f15227v);
    }
}
