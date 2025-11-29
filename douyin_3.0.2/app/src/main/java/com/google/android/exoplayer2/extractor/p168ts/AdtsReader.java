package com.google.android.exoplayer2.extractor.p168ts;

import android.util.Log;
import android.util.Pair;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.DummyTrackOutput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.extractor.p168ts.TsPayloadReader;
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
    private static final String f14851a = "AdtsReader";

    /* renamed from: b */
    private static final int f14852b = 0;

    /* renamed from: c */
    private static final int f14853c = 1;

    /* renamed from: d */
    private static final int f14854d = 2;

    /* renamed from: e */
    private static final int f14855e = 3;

    /* renamed from: f */
    private static final int f14856f = 5;

    /* renamed from: g */
    private static final int f14857g = 2;

    /* renamed from: h */
    private static final int f14858h = 8;

    /* renamed from: i */
    private static final int f14859i = 256;

    /* renamed from: j */
    private static final int f14860j = 512;

    /* renamed from: k */
    private static final int f14861k = 768;

    /* renamed from: l */
    private static final int f14862l = 1024;

    /* renamed from: m */
    private static final int f14863m = 10;

    /* renamed from: n */
    private static final int f14864n = 6;

    /* renamed from: o */
    private static final byte[] f14865o = {73, 68, 51};

    /* renamed from: A */
    private boolean f14866A;

    /* renamed from: B */
    private long f14867B;

    /* renamed from: C */
    private int f14868C;

    /* renamed from: D */
    private long f14869D;

    /* renamed from: E */
    private TrackOutput f14870E;

    /* renamed from: F */
    private long f14871F;

    /* renamed from: p */
    private final boolean f14872p;

    /* renamed from: q */
    private final ParsableBitArray f14873q;

    /* renamed from: r */
    private final ParsableByteArray f14874r;

    /* renamed from: s */
    private final String f14875s;

    /* renamed from: t */
    private String f14876t;

    /* renamed from: u */
    private TrackOutput f14877u;

    /* renamed from: v */
    private TrackOutput f14878v;

    /* renamed from: w */
    private int f14879w;

    /* renamed from: x */
    private int f14880x;

    /* renamed from: y */
    private int f14881y;

    /* renamed from: z */
    private boolean f14882z;

    @Override // com.google.android.exoplayer2.extractor.p168ts.ElementaryStreamReader
    /* renamed from: b */
    public void mo22816b() {
    }

    public AdtsReader(boolean z) {
        this(z, null);
    }

    public AdtsReader(boolean z, String str) {
        this.f14873q = new ParsableBitArray(new byte[7]);
        this.f14874r = new ParsableByteArray(Arrays.copyOf(f14865o, 10));
        m22870c();
        this.f14872p = z;
        this.f14875s = str;
    }

    @Override // com.google.android.exoplayer2.extractor.p168ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo22820a() {
        m22870c();
    }

    @Override // com.google.android.exoplayer2.extractor.p168ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo22818a(ExtractorOutput gVar, TsPayloadReader.C2201d dVar) {
        dVar.m22789a();
        this.f14876t = dVar.m22787c();
        this.f14877u = gVar.mo21615a(dVar.m22788b(), 1);
        if (this.f14872p) {
            dVar.m22789a();
            this.f14878v = gVar.mo21615a(dVar.m22788b(), 4);
            this.f14878v.mo21383a(Format.m23775a(dVar.m22787c(), MimeTypes.f18410V, (String) null, -1, (DrmInitData) null));
            return;
        }
        this.f14878v = new DummyTrackOutput();
    }

    @Override // com.google.android.exoplayer2.extractor.p168ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo22819a(long j, boolean z) {
        this.f14869D = j;
    }

    @Override // com.google.android.exoplayer2.extractor.p168ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo22817a(ParsableByteArray qVar) throws ParserException {
        while (qVar.m20193b() > 0) {
            switch (this.f14879w) {
                case 0:
                    m22871b(qVar);
                    break;
                case 1:
                    if (!m22872a(qVar, this.f14874r.f18482a, 10)) {
                        break;
                    } else {
                        m22866f();
                        break;
                    }
                case 2:
                    if (!m22872a(qVar, this.f14873q.f18478a, this.f14882z ? 7 : 5)) {
                        break;
                    } else {
                        m22865g();
                        break;
                    }
                case 3:
                    m22869c(qVar);
                    break;
            }
        }
    }

    /* renamed from: a */
    private boolean m22872a(ParsableByteArray qVar, byte[] bArr, int i) {
        int min = Math.min(qVar.m20193b(), i - this.f14880x);
        qVar.m20194a(bArr, this.f14880x, min);
        this.f14880x += min;
        return this.f14880x == i;
    }

    /* renamed from: c */
    private void m22870c() {
        this.f14879w = 0;
        this.f14880x = 0;
        this.f14881y = 256;
    }

    /* renamed from: d */
    private void m22868d() {
        this.f14879w = 1;
        this.f14880x = f14865o.length;
        this.f14868C = 0;
        this.f14874r.m20190c(0);
    }

    /* renamed from: a */
    private void m22873a(TrackOutput oVar, long j, int i, int i2) {
        this.f14879w = 3;
        this.f14880x = i;
        this.f14870E = oVar;
        this.f14871F = j;
        this.f14868C = i2;
    }

    /* renamed from: e */
    private void m22867e() {
        this.f14879w = 2;
        this.f14880x = 0;
    }

    /* renamed from: b */
    private void m22871b(ParsableByteArray qVar) {
        byte[] bArr = qVar.f18482a;
        int d = qVar.m20189d();
        int c = qVar.m20191c();
        while (d < c) {
            int i = d + 1;
            int i2 = bArr[d] & 255;
            if (this.f14881y != 512 || i2 < 240 || i2 == 255) {
                int i3 = this.f14881y;
                int i4 = i2 | i3;
                if (i4 == 329) {
                    this.f14881y = f14861k;
                } else if (i4 == 511) {
                    this.f14881y = 512;
                } else if (i4 == 836) {
                    this.f14881y = 1024;
                } else if (i4 == 1075) {
                    m22868d();
                    qVar.m20190c(i);
                    return;
                } else if (i3 != 256) {
                    this.f14881y = 256;
                    d = i - 1;
                }
                d = i;
            } else {
                boolean z = true;
                if ((i2 & 1) != 0) {
                    z = false;
                }
                this.f14882z = z;
                m22867e();
                qVar.m20190c(i);
                return;
            }
        }
        qVar.m20190c(d);
    }

    /* renamed from: f */
    private void m22866f() {
        this.f14878v.mo21376a(this.f14874r, 10);
        this.f14874r.m20190c(6);
        m22873a(this.f14878v, 0L, 10, this.f14874r.m20166x() + 10);
    }

    /* renamed from: g */
    private void m22865g() throws ParserException {
        this.f14873q.m20222a(0);
        if (!this.f14866A) {
            int c = this.f14873q.m20212c(2) + 1;
            if (c != 2) {
                Log.w(f14851a, "Detected audio object type: " + c + ", but assuming AAC LC.");
                c = 2;
            }
            int c2 = this.f14873q.m20212c(4);
            this.f14873q.m20215b(1);
            byte[] a = CodecSpecificDataUtil.m20301a(c, c2, this.f14873q.m20212c(3));
            Pair<Integer, Integer> a2 = CodecSpecificDataUtil.m20297a(a);
            Format a3 = Format.m23780a(this.f14876t, MimeTypes.f18444r, null, -1, -1, ((Integer) a2.second).intValue(), ((Integer) a2.first).intValue(), Collections.singletonList(a), null, 0, this.f14875s);
            this.f14867B = 1024000000 / a3.f13201v;
            this.f14877u.mo21383a(a3);
            this.f14866A = true;
        } else {
            this.f14873q.m20215b(10);
        }
        this.f14873q.m20215b(4);
        int c3 = (this.f14873q.m20212c(13) - 2) - 5;
        m22873a(this.f14877u, this.f14867B, 0, this.f14882z ? c3 - 2 : c3);
    }

    /* renamed from: c */
    private void m22869c(ParsableByteArray qVar) {
        int min = Math.min(qVar.m20193b(), this.f14868C - this.f14880x);
        this.f14870E.mo21376a(qVar, min);
        this.f14880x += min;
        int i = this.f14880x;
        int i2 = this.f14868C;
        if (i == i2) {
            this.f14870E.mo21387a(this.f14869D, 1, i2, 0, null);
            this.f14869D += this.f14871F;
            m22870c();
        }
    }
}
