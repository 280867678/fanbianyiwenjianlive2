package com.google.android.exoplayer2.extractor.p202f;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.AbstractC6187g;
import com.google.android.exoplayer2.extractor.AbstractC6234o;
import com.google.android.exoplayer2.extractor.C6197k;
import com.google.android.exoplayer2.extractor.p202f.AbstractC6177w;
import com.google.android.exoplayer2.util.C6836r;

/* renamed from: com.google.android.exoplayer2.extractor.f.n */
/* loaded from: classes4.dex */
public final class C6162n implements AbstractC6151h {

    /* renamed from: a */
    private static final int f18712a = 0;

    /* renamed from: b */
    private static final int f18713b = 1;

    /* renamed from: c */
    private static final int f18714c = 2;

    /* renamed from: d */
    private static final int f18715d = 4;

    /* renamed from: e */
    private final C6836r f18716e;

    /* renamed from: f */
    private final C6197k f18717f;

    /* renamed from: g */
    private final String f18718g;

    /* renamed from: h */
    private String f18719h;

    /* renamed from: i */
    private AbstractC6234o f18720i;

    /* renamed from: j */
    private int f18721j;

    /* renamed from: k */
    private int f18722k;

    /* renamed from: l */
    private boolean f18723l;

    /* renamed from: m */
    private boolean f18724m;

    /* renamed from: n */
    private long f18725n;

    /* renamed from: o */
    private int f18726o;

    /* renamed from: p */
    private long f18727p;

    @Override // com.google.android.exoplayer2.extractor.p202f.AbstractC6151h
    /* renamed from: b */
    public void mo50370b() {
    }

    public C6162n() {
        this(null);
    }

    public C6162n(String str) {
        this.f18721j = 0;
        this.f18716e = new C6836r(4);
        this.f18716e.f22633a[0] = -1;
        this.f18717f = new C6197k();
        this.f18718g = str;
    }

    @Override // com.google.android.exoplayer2.extractor.p202f.AbstractC6151h
    /* renamed from: a */
    public void mo50374a() {
        this.f18721j = 0;
        this.f18722k = 0;
        this.f18724m = false;
    }

    @Override // com.google.android.exoplayer2.extractor.p202f.AbstractC6151h
    /* renamed from: a */
    public void mo50372a(AbstractC6187g gVar, AbstractC6177w.C6181d dVar) {
        dVar.m50326a();
        this.f18719h = dVar.m50324c();
        this.f18720i = gVar.mo49039a(dVar.m50325b(), 1);
    }

    @Override // com.google.android.exoplayer2.extractor.p202f.AbstractC6151h
    /* renamed from: a */
    public void mo50373a(long j, boolean z) {
        this.f18727p = j;
    }

    @Override // com.google.android.exoplayer2.extractor.p202f.AbstractC6151h
    /* renamed from: a */
    public void mo50371a(C6836r rVar) {
        while (rVar.m47599b() > 0) {
            int i = this.f18721j;
            if (i == 0) {
                m50369b(rVar);
            } else if (i == 1) {
                m50368c(rVar);
            } else if (i == 2) {
                m50367d(rVar);
            }
        }
    }

    /* renamed from: b */
    private void m50369b(C6836r rVar) {
        byte[] bArr = rVar.f22633a;
        int c = rVar.m47597c();
        for (int d = rVar.m47595d(); d < c; d++) {
            boolean z = (bArr[d] & 255) == 255;
            boolean z2 = this.f18724m && (bArr[d] & 224) == 224;
            this.f18724m = z;
            if (z2) {
                rVar.m47596c(d + 1);
                this.f18724m = false;
                this.f18716e.f22633a[1] = bArr[d];
                this.f18722k = 2;
                this.f18721j = 1;
                return;
            }
        }
        rVar.m47596c(c);
    }

    /* renamed from: c */
    private void m50368c(C6836r rVar) {
        int min = Math.min(rVar.m47599b(), 4 - this.f18722k);
        rVar.m47600a(this.f18716e.f22633a, this.f18722k, min);
        this.f18722k += min;
        if (this.f18722k >= 4) {
            this.f18716e.m47596c(0);
            if (!C6197k.m50285a(this.f18716e.m47577s(), this.f18717f)) {
                this.f18722k = 0;
                this.f18721j = 1;
                return;
            }
            this.f18726o = this.f18717f.f18959d;
            if (!this.f18723l) {
                this.f18725n = (this.f18717f.f18963h * 1000000) / this.f18717f.f18960e;
                this.f18720i.mo48808a(Format.m51130a(this.f18719h, this.f18717f.f18958c, null, -1, 4096, this.f18717f.f18961f, this.f18717f.f18960e, null, null, 0, this.f18718g));
                this.f18723l = true;
            }
            this.f18716e.m47596c(0);
            this.f18720i.mo48801a(this.f18716e, 4);
            this.f18721j = 2;
        }
    }

    /* renamed from: d */
    private void m50367d(C6836r rVar) {
        int min = Math.min(rVar.m47599b(), this.f18726o - this.f18722k);
        this.f18720i.mo48801a(rVar, min);
        this.f18722k += min;
        int i = this.f18722k;
        int i2 = this.f18726o;
        if (i >= i2) {
            this.f18720i.mo48812a(this.f18727p, 1, i2, 0, null);
            this.f18727p += this.f18725n;
            this.f18722k = 0;
            this.f18721j = 0;
        }
    }
}
