package com.google.android.exoplayer2.extractor.p168ts;

import android.util.Log;
import com.google.android.exoplayer2.C2061C;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.p168ts.TsPayloadReader;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;

/* renamed from: com.google.android.exoplayer2.extractor.ts.o */
/* loaded from: classes.dex */
public final class PesReader implements TsPayloadReader {

    /* renamed from: a */
    private static final String f15078a = "PesReader";

    /* renamed from: b */
    private static final int f15079b = 0;

    /* renamed from: c */
    private static final int f15080c = 1;

    /* renamed from: d */
    private static final int f15081d = 2;

    /* renamed from: e */
    private static final int f15082e = 3;

    /* renamed from: f */
    private static final int f15083f = 9;

    /* renamed from: g */
    private static final int f15084g = 10;

    /* renamed from: h */
    private static final int f15085h = 10;

    /* renamed from: i */
    private final ElementaryStreamReader f15086i;

    /* renamed from: j */
    private final ParsableBitArray f15087j = new ParsableBitArray(new byte[10]);

    /* renamed from: k */
    private int f15088k = 0;

    /* renamed from: l */
    private int f15089l;

    /* renamed from: m */
    private TimestampAdjuster f15090m;

    /* renamed from: n */
    private boolean f15091n;

    /* renamed from: o */
    private boolean f15092o;

    /* renamed from: p */
    private boolean f15093p;

    /* renamed from: q */
    private int f15094q;

    /* renamed from: r */
    private int f15095r;

    /* renamed from: s */
    private boolean f15096s;

    /* renamed from: t */
    private long f15097t;

    public PesReader(ElementaryStreamReader gVar) {
        this.f15086i = gVar;
    }

    @Override // com.google.android.exoplayer2.extractor.p168ts.TsPayloadReader
    /* renamed from: a */
    public void mo22792a(TimestampAdjuster yVar, ExtractorOutput gVar, TsPayloadReader.C2201d dVar) {
        this.f15090m = yVar;
        this.f15086i.mo22818a(gVar, dVar);
    }

    @Override // com.google.android.exoplayer2.extractor.p168ts.TsPayloadReader
    /* renamed from: a */
    public final void mo22794a() {
        this.f15088k = 0;
        this.f15089l = 0;
        this.f15093p = false;
        this.f15086i.mo22820a();
    }

    @Override // com.google.android.exoplayer2.extractor.p168ts.TsPayloadReader
    /* renamed from: a */
    public final void mo22793a(ParsableByteArray qVar, boolean z) throws ParserException {
        if (z) {
            switch (this.f15088k) {
                case 2:
                    Log.w(f15078a, "Unexpected start indicator reading extended header");
                    break;
                case 3:
                    if (this.f15095r != -1) {
                        Log.w(f15078a, "Unexpected start indicator: expected " + this.f15095r + " more bytes");
                    }
                    this.f15086i.mo22816b();
                    break;
            }
            m22807a(1);
        }
        while (qVar.m20193b() > 0) {
            int i = 0;
            switch (this.f15088k) {
                case 0:
                    qVar.m20188d(qVar.m20193b());
                    break;
                case 1:
                    if (m22806a(qVar, this.f15087j.f18478a, 9)) {
                        if (m22805b()) {
                            i = 2;
                        }
                        m22807a(i);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (m22806a(qVar, this.f15087j.f18478a, Math.min(10, this.f15094q)) && m22806a(qVar, (byte[]) null, this.f15094q)) {
                        m22804c();
                        this.f15086i.mo22819a(this.f15097t, this.f15096s);
                        m22807a(3);
                        break;
                    }
                    break;
                case 3:
                    int b = qVar.m20193b();
                    int i2 = this.f15095r;
                    if (i2 != -1) {
                        i = b - i2;
                    }
                    if (i > 0) {
                        b -= i;
                        qVar.m20192b(qVar.m20189d() + b);
                    }
                    this.f15086i.mo22817a(qVar);
                    int i3 = this.f15095r;
                    if (i3 == -1) {
                        break;
                    } else {
                        this.f15095r = i3 - b;
                        if (this.f15095r != 0) {
                            break;
                        } else {
                            this.f15086i.mo22816b();
                            m22807a(1);
                            break;
                        }
                    }
            }
        }
    }

    /* renamed from: a */
    private void m22807a(int i) {
        this.f15088k = i;
        this.f15089l = 0;
    }

    /* renamed from: a */
    private boolean m22806a(ParsableByteArray qVar, byte[] bArr, int i) {
        int min = Math.min(qVar.m20193b(), i - this.f15089l);
        if (min <= 0) {
            return true;
        }
        if (bArr == null) {
            qVar.m20188d(min);
        } else {
            qVar.m20194a(bArr, this.f15089l, min);
        }
        this.f15089l += min;
        return this.f15089l == i;
    }

    /* renamed from: b */
    private boolean m22805b() {
        this.f15087j.m20222a(0);
        int c = this.f15087j.m20212c(24);
        if (c != 1) {
            Log.w(f15078a, "Unexpected start code prefix: " + c);
            this.f15095r = -1;
            return false;
        }
        this.f15087j.m20215b(8);
        int c2 = this.f15087j.m20212c(16);
        this.f15087j.m20215b(5);
        this.f15096s = this.f15087j.m20209e();
        this.f15087j.m20215b(2);
        this.f15091n = this.f15087j.m20209e();
        this.f15092o = this.f15087j.m20209e();
        this.f15087j.m20215b(6);
        this.f15094q = this.f15087j.m20212c(8);
        if (c2 == 0) {
            this.f15095r = -1;
        } else {
            this.f15095r = ((c2 + 6) - 9) - this.f15094q;
        }
        return true;
    }

    /* renamed from: c */
    private void m22804c() {
        this.f15087j.m20222a(0);
        this.f15097t = C2061C.f13111b;
        if (this.f15091n) {
            this.f15087j.m20215b(4);
            this.f15087j.m20215b(1);
            this.f15087j.m20215b(1);
            long c = (this.f15087j.m20212c(3) << 30) | (this.f15087j.m20212c(15) << 15) | this.f15087j.m20212c(15);
            this.f15087j.m20215b(1);
            if (!this.f15093p && this.f15092o) {
                this.f15087j.m20215b(4);
                this.f15087j.m20215b(1);
                this.f15087j.m20215b(1);
                this.f15087j.m20215b(1);
                this.f15090m.m20119b((this.f15087j.m20212c(3) << 30) | (this.f15087j.m20212c(15) << 15) | this.f15087j.m20212c(15));
                this.f15093p = true;
            }
            this.f15097t = this.f15090m.m20119b(c);
        }
    }
}
