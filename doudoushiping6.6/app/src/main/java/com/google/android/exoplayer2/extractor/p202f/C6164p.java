package com.google.android.exoplayer2.extractor.p202f;

import android.util.Log;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.AbstractC6187g;
import com.google.android.exoplayer2.extractor.p202f.AbstractC6177w;
import com.google.android.exoplayer2.util.C6809aa;
import com.google.android.exoplayer2.util.C6835q;
import com.google.android.exoplayer2.util.C6836r;

/* renamed from: com.google.android.exoplayer2.extractor.f.p */
/* loaded from: classes4.dex */
public final class C6164p implements AbstractC6177w {

    /* renamed from: a */
    private static final String f18733a = "PesReader";

    /* renamed from: b */
    private static final int f18734b = 0;

    /* renamed from: c */
    private static final int f18735c = 1;

    /* renamed from: d */
    private static final int f18736d = 2;

    /* renamed from: e */
    private static final int f18737e = 3;

    /* renamed from: f */
    private static final int f18738f = 9;

    /* renamed from: g */
    private static final int f18739g = 10;

    /* renamed from: h */
    private static final int f18740h = 10;

    /* renamed from: i */
    private final AbstractC6151h f18741i;

    /* renamed from: j */
    private final C6835q f18742j = new C6835q(new byte[10]);

    /* renamed from: k */
    private int f18743k = 0;

    /* renamed from: l */
    private int f18744l;

    /* renamed from: m */
    private C6809aa f18745m;

    /* renamed from: n */
    private boolean f18746n;

    /* renamed from: o */
    private boolean f18747o;

    /* renamed from: p */
    private boolean f18748p;

    /* renamed from: q */
    private int f18749q;

    /* renamed from: r */
    private int f18750r;

    /* renamed from: s */
    private boolean f18751s;

    /* renamed from: t */
    private long f18752t;

    public C6164p(AbstractC6151h hVar) {
        this.f18741i = hVar;
    }

    @Override // com.google.android.exoplayer2.extractor.p202f.AbstractC6177w
    /* renamed from: a */
    public void mo50330a(C6809aa aaVar, AbstractC6187g gVar, AbstractC6177w.C6181d dVar) {
        this.f18745m = aaVar;
        this.f18741i.mo50372a(gVar, dVar);
    }

    @Override // com.google.android.exoplayer2.extractor.p202f.AbstractC6177w
    /* renamed from: a */
    public final void mo50331a() {
        this.f18743k = 0;
        this.f18744l = 0;
        this.f18748p = false;
        this.f18741i.mo50374a();
    }

    @Override // com.google.android.exoplayer2.extractor.p202f.AbstractC6177w
    /* renamed from: a */
    public final void mo50329a(C6836r rVar, boolean z) throws ParserException {
        if (z) {
            int i = this.f18743k;
            if (!(i == 0 || i == 1)) {
                if (i == 2) {
                    Log.w(f18733a, "Unexpected start indicator reading extended header");
                } else if (i == 3) {
                    if (this.f18750r != -1) {
                        Log.w(f18733a, "Unexpected start indicator: expected " + this.f18750r + " more bytes");
                    }
                    this.f18741i.mo50370b();
                }
            }
            m50361a(1);
        }
        while (rVar.m47599b() > 0) {
            int i2 = this.f18743k;
            if (i2 != 0) {
                int i3 = 0;
                if (i2 != 1) {
                    if (i2 == 2) {
                        if (m50360a(rVar, this.f18742j.f22629a, Math.min(10, this.f18749q)) && m50360a(rVar, (byte[]) null, this.f18749q)) {
                            m50358c();
                            this.f18741i.mo50373a(this.f18752t, this.f18751s);
                            m50361a(3);
                        }
                    } else if (i2 == 3) {
                        int b = rVar.m47599b();
                        int i4 = this.f18750r;
                        if (i4 != -1) {
                            i3 = b - i4;
                        }
                        if (i3 > 0) {
                            b -= i3;
                            rVar.m47598b(rVar.m47595d() + b);
                        }
                        this.f18741i.mo50371a(rVar);
                        int i5 = this.f18750r;
                        if (i5 != -1) {
                            this.f18750r = i5 - b;
                            if (this.f18750r == 0) {
                                this.f18741i.mo50370b();
                                m50361a(1);
                            }
                        }
                    }
                } else if (m50360a(rVar, this.f18742j.f22629a, 9)) {
                    if (m50359b()) {
                        i3 = 2;
                    }
                    m50361a(i3);
                }
            } else {
                rVar.m47594d(rVar.m47599b());
            }
        }
    }

    /* renamed from: a */
    private void m50361a(int i) {
        this.f18743k = i;
        this.f18744l = 0;
    }

    /* renamed from: a */
    private boolean m50360a(C6836r rVar, byte[] bArr, int i) {
        int min = Math.min(rVar.m47599b(), i - this.f18744l);
        if (min <= 0) {
            return true;
        }
        if (bArr == null) {
            rVar.m47594d(min);
        } else {
            rVar.m47600a(bArr, this.f18744l, min);
        }
        this.f18744l += min;
        return this.f18744l == i;
    }

    /* renamed from: b */
    private boolean m50359b() {
        this.f18742j.m47628a(0);
        int c = this.f18742j.m47618c(24);
        if (c != 1) {
            Log.w(f18733a, "Unexpected start code prefix: " + c);
            this.f18750r = -1;
            return false;
        }
        this.f18742j.m47621b(8);
        int c2 = this.f18742j.m47618c(16);
        this.f18742j.m47621b(5);
        this.f18751s = this.f18742j.m47615e();
        this.f18742j.m47621b(2);
        this.f18746n = this.f18742j.m47615e();
        this.f18747o = this.f18742j.m47615e();
        this.f18742j.m47621b(6);
        this.f18749q = this.f18742j.m47618c(8);
        if (c2 == 0) {
            this.f18750r = -1;
        } else {
            this.f18750r = ((c2 + 6) - 9) - this.f18749q;
        }
        return true;
    }

    /* renamed from: c */
    private void m50358c() {
        this.f18742j.m47628a(0);
        this.f18752t = C6011c.f17743b;
        if (this.f18746n) {
            this.f18742j.m47621b(4);
            this.f18742j.m47621b(1);
            this.f18742j.m47621b(1);
            long c = (this.f18742j.m47618c(3) << 30) | (this.f18742j.m47618c(15) << 15) | this.f18742j.m47618c(15);
            this.f18742j.m47621b(1);
            if (!this.f18748p && this.f18747o) {
                this.f18742j.m47621b(4);
                this.f18742j.m47621b(1);
                this.f18742j.m47621b(1);
                this.f18742j.m47621b(1);
                this.f18745m.m47817b((this.f18742j.m47618c(3) << 30) | (this.f18742j.m47618c(15) << 15) | this.f18742j.m47618c(15));
                this.f18748p = true;
            }
            this.f18752t = this.f18745m.m47817b(c);
        }
    }
}
