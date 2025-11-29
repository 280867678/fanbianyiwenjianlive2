package com.google.android.exoplayer2.extractor.p188ts;

import android.util.Log;
import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.p188ts.TsPayloadReader;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;

/* renamed from: com.google.android.exoplayer2.extractor.ts.o */
/* loaded from: classes.dex */
public final class PesReader implements TsPayloadReader {

    /* renamed from: a */
    private static final String f17104a = "PesReader";

    /* renamed from: b */
    private static final int f17105b = 0;

    /* renamed from: c */
    private static final int f17106c = 1;

    /* renamed from: d */
    private static final int f17107d = 2;

    /* renamed from: e */
    private static final int f17108e = 3;

    /* renamed from: f */
    private static final int f17109f = 9;

    /* renamed from: g */
    private static final int f17110g = 10;

    /* renamed from: h */
    private static final int f17111h = 10;

    /* renamed from: i */
    private final ElementaryStreamReader f17112i;

    /* renamed from: j */
    private final ParsableBitArray f17113j = new ParsableBitArray(new byte[10]);

    /* renamed from: k */
    private int f17114k = 0;

    /* renamed from: l */
    private int f17115l;

    /* renamed from: m */
    private TimestampAdjuster f17116m;

    /* renamed from: n */
    private boolean f17117n;

    /* renamed from: o */
    private boolean f17118o;

    /* renamed from: p */
    private boolean f17119p;

    /* renamed from: q */
    private int f17120q;

    /* renamed from: r */
    private int f17121r;

    /* renamed from: s */
    private boolean f17122s;

    /* renamed from: t */
    private long f17123t;

    public PesReader(ElementaryStreamReader gVar) {
        this.f17112i = gVar;
    }

    @Override // com.google.android.exoplayer2.extractor.p188ts.TsPayloadReader
    /* renamed from: a */
    public void mo25377a(TimestampAdjuster yVar, ExtractorOutput gVar, TsPayloadReader.C2563d dVar) {
        this.f17116m = yVar;
        this.f17112i.mo25403a(gVar, dVar);
    }

    @Override // com.google.android.exoplayer2.extractor.p188ts.TsPayloadReader
    /* renamed from: a */
    public final void mo25379a() {
        this.f17114k = 0;
        this.f17115l = 0;
        this.f17119p = false;
        this.f17112i.mo25405a();
    }

    @Override // com.google.android.exoplayer2.extractor.p188ts.TsPayloadReader
    /* renamed from: a */
    public final void mo25378a(ParsableByteArray qVar, boolean z) throws ParserException {
        if (z) {
            switch (this.f17114k) {
                case 2:
                    Log.w(f17104a, "Unexpected start indicator reading extended header");
                    break;
                case 3:
                    if (this.f17121r != -1) {
                        Log.w(f17104a, "Unexpected start indicator: expected " + this.f17121r + " more bytes");
                    }
                    this.f17112i.mo25401b();
                    break;
            }
            m25392a(1);
        }
        while (qVar.m22778b() > 0) {
            int i = 0;
            switch (this.f17114k) {
                case 0:
                    qVar.m22773d(qVar.m22778b());
                    break;
                case 1:
                    if (m25391a(qVar, this.f17113j.f20504a, 9)) {
                        if (m25390b()) {
                            i = 2;
                        }
                        m25392a(i);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (m25391a(qVar, this.f17113j.f20504a, Math.min(10, this.f17120q)) && m25391a(qVar, (byte[]) null, this.f17120q)) {
                        m25389c();
                        this.f17112i.mo25404a(this.f17123t, this.f17122s);
                        m25392a(3);
                        break;
                    }
                    break;
                case 3:
                    int b = qVar.m22778b();
                    int i2 = this.f17121r;
                    if (i2 != -1) {
                        i = b - i2;
                    }
                    if (i > 0) {
                        b -= i;
                        qVar.m22777b(qVar.m22774d() + b);
                    }
                    this.f17112i.mo25402a(qVar);
                    int i3 = this.f17121r;
                    if (i3 == -1) {
                        break;
                    } else {
                        this.f17121r = i3 - b;
                        if (this.f17121r != 0) {
                            break;
                        } else {
                            this.f17112i.mo25401b();
                            m25392a(1);
                            break;
                        }
                    }
            }
        }
    }

    /* renamed from: a */
    private void m25392a(int i) {
        this.f17114k = i;
        this.f17115l = 0;
    }

    /* renamed from: a */
    private boolean m25391a(ParsableByteArray qVar, byte[] bArr, int i) {
        int min = Math.min(qVar.m22778b(), i - this.f17115l);
        if (min <= 0) {
            return true;
        }
        if (bArr == null) {
            qVar.m22773d(min);
        } else {
            qVar.m22779a(bArr, this.f17115l, min);
        }
        this.f17115l += min;
        return this.f17115l == i;
    }

    /* renamed from: b */
    private boolean m25390b() {
        this.f17113j.m22807a(0);
        int c = this.f17113j.m22797c(24);
        if (c != 1) {
            Log.w(f17104a, "Unexpected start code prefix: " + c);
            this.f17121r = -1;
            return false;
        }
        this.f17113j.m22800b(8);
        int c2 = this.f17113j.m22797c(16);
        this.f17113j.m22800b(5);
        this.f17122s = this.f17113j.m22794e();
        this.f17113j.m22800b(2);
        this.f17117n = this.f17113j.m22794e();
        this.f17118o = this.f17113j.m22794e();
        this.f17113j.m22800b(6);
        this.f17120q = this.f17113j.m22797c(8);
        if (c2 == 0) {
            this.f17121r = -1;
        } else {
            this.f17121r = ((c2 + 6) - 9) - this.f17120q;
        }
        return true;
    }

    /* renamed from: c */
    private void m25389c() {
        this.f17113j.m22807a(0);
        this.f17123t = C2423C.f15137b;
        if (this.f17117n) {
            this.f17113j.m22800b(4);
            this.f17113j.m22800b(1);
            this.f17113j.m22800b(1);
            long c = (this.f17113j.m22797c(3) << 30) | (this.f17113j.m22797c(15) << 15) | this.f17113j.m22797c(15);
            this.f17113j.m22800b(1);
            if (!this.f17119p && this.f17118o) {
                this.f17113j.m22800b(4);
                this.f17113j.m22800b(1);
                this.f17113j.m22800b(1);
                this.f17113j.m22800b(1);
                this.f17116m.m22704b((this.f17113j.m22797c(3) << 30) | (this.f17113j.m22797c(15) << 15) | this.f17113j.m22797c(15));
                this.f17119p = true;
            }
            this.f17123t = this.f17116m.m22704b(c);
        }
    }
}
