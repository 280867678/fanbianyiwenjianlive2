package com.google.android.exoplayer2.extractor.p188ts;

import android.util.Log;
import android.util.Pair;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.DummyTrackOutput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.extractor.p188ts.TsPayloadReader;
import com.google.android.exoplayer2.util.CodecSpecificDataUtil;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.Arrays;
import java.util.Collections;

/* renamed from: com.google.android.exoplayer2.extractor.ts.d */
/* loaded from: classes.dex */
public final class AdtsReader implements ElementaryStreamReader {

    /* renamed from: a */
    private static final String f16877a = "AdtsReader";

    /* renamed from: b */
    private static final int f16878b = 0;

    /* renamed from: c */
    private static final int f16879c = 1;

    /* renamed from: d */
    private static final int f16880d = 2;

    /* renamed from: e */
    private static final int f16881e = 3;

    /* renamed from: f */
    private static final int f16882f = 5;

    /* renamed from: g */
    private static final int f16883g = 2;

    /* renamed from: h */
    private static final int f16884h = 8;

    /* renamed from: i */
    private static final int f16885i = 256;

    /* renamed from: j */
    private static final int f16886j = 512;

    /* renamed from: k */
    private static final int f16887k = 768;

    /* renamed from: l */
    private static final int f16888l = 1024;

    /* renamed from: m */
    private static final int f16889m = 10;

    /* renamed from: n */
    private static final int f16890n = 6;

    /* renamed from: o */
    private static final byte[] f16891o = {73, 68, 51};

    /* renamed from: A */
    private boolean f16892A;

    /* renamed from: B */
    private long f16893B;

    /* renamed from: C */
    private int f16894C;

    /* renamed from: D */
    private long f16895D;

    /* renamed from: E */
    private TrackOutput f16896E;

    /* renamed from: F */
    private long f16897F;

    /* renamed from: p */
    private final boolean f16898p;

    /* renamed from: q */
    private final ParsableBitArray f16899q;

    /* renamed from: r */
    private final ParsableByteArray f16900r;

    /* renamed from: s */
    private final String f16901s;

    /* renamed from: t */
    private String f16902t;

    /* renamed from: u */
    private TrackOutput f16903u;

    /* renamed from: v */
    private TrackOutput f16904v;

    /* renamed from: w */
    private int f16905w;

    /* renamed from: x */
    private int f16906x;

    /* renamed from: y */
    private int f16907y;

    /* renamed from: z */
    private boolean f16908z;

    @Override // com.google.android.exoplayer2.extractor.p188ts.ElementaryStreamReader
    /* renamed from: b */
    public void mo25401b() {
    }

    public AdtsReader(boolean z) {
        this(z, null);
    }

    public AdtsReader(boolean z, String str) {
        this.f16899q = new ParsableBitArray(new byte[7]);
        this.f16900r = new ParsableByteArray(Arrays.copyOf(f16891o, 10));
        m25455c();
        this.f16898p = z;
        this.f16901s = str;
    }

    @Override // com.google.android.exoplayer2.extractor.p188ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo25405a() {
        m25455c();
    }

    @Override // com.google.android.exoplayer2.extractor.p188ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo25403a(ExtractorOutput gVar, TsPayloadReader.C2563d dVar) {
        dVar.m25374a();
        this.f16902t = dVar.m25372c();
        this.f16903u = gVar.mo24200a(dVar.m25373b(), 1);
        if (this.f16898p) {
            dVar.m25374a();
            this.f16904v = gVar.mo24200a(dVar.m25373b(), 4);
            this.f16904v.mo23968a(Format.m26360a(dVar.m25372c(), MimeTypes.f20436V, (String) null, -1, (DrmInitData) null));
            return;
        }
        this.f16904v = new DummyTrackOutput();
    }

    @Override // com.google.android.exoplayer2.extractor.p188ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo25404a(long j, boolean z) {
        this.f16895D = j;
    }

    @Override // com.google.android.exoplayer2.extractor.p188ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo25402a(ParsableByteArray qVar) throws ParserException {
        while (qVar.m22778b() > 0) {
            switch (this.f16905w) {
                case 0:
                    m25456b(qVar);
                    break;
                case 1:
                    if (!m25457a(qVar, this.f16900r.f20508a, 10)) {
                        break;
                    } else {
                        m25451f();
                        break;
                    }
                case 2:
                    if (!m25457a(qVar, this.f16899q.f20504a, this.f16908z ? 7 : 5)) {
                        break;
                    } else {
                        m25450g();
                        break;
                    }
                case 3:
                    m25454c(qVar);
                    break;
            }
        }
    }

    /* renamed from: a */
    private boolean m25457a(ParsableByteArray qVar, byte[] bArr, int i) {
        int min = Math.min(qVar.m22778b(), i - this.f16906x);
        qVar.m22779a(bArr, this.f16906x, min);
        this.f16906x += min;
        return this.f16906x == i;
    }

    /* renamed from: c */
    private void m25455c() {
        this.f16905w = 0;
        this.f16906x = 0;
        this.f16907y = 256;
    }

    /* renamed from: d */
    private void m25453d() {
        this.f16905w = 1;
        this.f16906x = f16891o.length;
        this.f16894C = 0;
        this.f16900r.m22775c(0);
    }

    /* renamed from: a */
    private void m25458a(TrackOutput oVar, long j, int i, int i2) {
        this.f16905w = 3;
        this.f16906x = i;
        this.f16896E = oVar;
        this.f16897F = j;
        this.f16894C = i2;
    }

    /* renamed from: e */
    private void m25452e() {
        this.f16905w = 2;
        this.f16906x = 0;
    }

    /* renamed from: b */
    private void m25456b(ParsableByteArray qVar) {
        byte[] bArr = qVar.f20508a;
        int d = qVar.m22774d();
        int c = qVar.m22776c();
        while (d < c) {
            int i = d + 1;
            int i2 = bArr[d] & 255;
            if (this.f16907y != 512 || i2 < 240 || i2 == 255) {
                int i3 = this.f16907y;
                int i4 = i2 | i3;
                if (i4 == 329) {
                    this.f16907y = f16887k;
                } else if (i4 == 511) {
                    this.f16907y = 512;
                } else if (i4 == 836) {
                    this.f16907y = 1024;
                } else if (i4 == 1075) {
                    m25453d();
                    qVar.m22775c(i);
                    return;
                } else if (i3 != 256) {
                    this.f16907y = 256;
                    d = i - 1;
                }
                d = i;
            } else {
                boolean z = true;
                if ((i2 & 1) != 0) {
                    z = false;
                }
                this.f16908z = z;
                m25452e();
                qVar.m22775c(i);
                return;
            }
        }
        qVar.m22775c(d);
    }

    /* renamed from: f */
    private void m25451f() {
        this.f16904v.mo23961a(this.f16900r, 10);
        this.f16900r.m22775c(6);
        m25458a(this.f16904v, 0L, 10, this.f16900r.m22751x() + 10);
    }

    /* renamed from: g */
    private void m25450g() throws ParserException {
        this.f16899q.m22807a(0);
        if (!this.f16892A) {
            int c = this.f16899q.m22797c(2) + 1;
            if (c != 2) {
                Log.w(f16877a, "Detected audio object type: " + c + ", but assuming AAC LC.");
                c = 2;
            }
            int c2 = this.f16899q.m22797c(4);
            this.f16899q.m22800b(1);
            byte[] a = CodecSpecificDataUtil.m22886a(c, c2, this.f16899q.m22797c(3));
            Pair<Integer, Integer> a2 = CodecSpecificDataUtil.m22882a(a);
            Format a3 = Format.m26365a(this.f16902t, MimeTypes.f20470r, null, -1, -1, ((Integer) a2.second).intValue(), ((Integer) a2.first).intValue(), Collections.singletonList(a), null, 0, this.f16901s);
            this.f16893B = 1024000000 / a3.f15227v;
            this.f16903u.mo23968a(a3);
            this.f16892A = true;
        } else {
            this.f16899q.m22800b(10);
        }
        this.f16899q.m22800b(4);
        int c3 = (this.f16899q.m22797c(13) - 2) - 5;
        m25458a(this.f16903u, this.f16893B, 0, this.f16908z ? c3 - 2 : c3);
    }

    /* renamed from: c */
    private void m25454c(ParsableByteArray qVar) {
        int min = Math.min(qVar.m22778b(), this.f16894C - this.f16906x);
        this.f16896E.mo23961a(qVar, min);
        this.f16906x += min;
        int i = this.f16906x;
        int i2 = this.f16894C;
        if (i == i2) {
            this.f16896E.mo23972a(this.f16895D, 1, i2, 0, null);
            this.f16895D += this.f16897F;
            m25455c();
        }
    }
}
