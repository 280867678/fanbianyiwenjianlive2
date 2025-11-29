package com.google.android.exoplayer2.extractor.p202f;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.audio.C5970a;
import com.google.android.exoplayer2.extractor.AbstractC6187g;
import com.google.android.exoplayer2.extractor.AbstractC6234o;
import com.google.android.exoplayer2.extractor.p202f.AbstractC6177w;
import com.google.android.exoplayer2.util.C6835q;
import com.google.android.exoplayer2.util.C6836r;

/* renamed from: com.google.android.exoplayer2.extractor.f.b */
/* loaded from: classes4.dex */
public final class C6143b implements AbstractC6151h {

    /* renamed from: a */
    private static final int f18473a = 0;

    /* renamed from: b */
    private static final int f18474b = 1;

    /* renamed from: c */
    private static final int f18475c = 2;

    /* renamed from: d */
    private static final int f18476d = 128;

    /* renamed from: e */
    private final C6835q f18477e;

    /* renamed from: f */
    private final C6836r f18478f;

    /* renamed from: g */
    private final String f18479g;

    /* renamed from: h */
    private String f18480h;

    /* renamed from: i */
    private AbstractC6234o f18481i;

    /* renamed from: j */
    private int f18482j;

    /* renamed from: k */
    private int f18483k;

    /* renamed from: l */
    private boolean f18484l;

    /* renamed from: m */
    private long f18485m;

    /* renamed from: n */
    private Format f18486n;

    /* renamed from: o */
    private int f18487o;

    /* renamed from: p */
    private long f18488p;

    @Override // com.google.android.exoplayer2.extractor.p202f.AbstractC6151h
    /* renamed from: b */
    public void mo50370b() {
    }

    public C6143b() {
        this(null);
    }

    public C6143b(String str) {
        this.f18477e = new C6835q(new byte[128]);
        this.f18478f = new C6836r(this.f18477e.f22629a);
        this.f18482j = 0;
        this.f18479g = str;
    }

    @Override // com.google.android.exoplayer2.extractor.p202f.AbstractC6151h
    /* renamed from: a */
    public void mo50374a() {
        this.f18482j = 0;
        this.f18483k = 0;
        this.f18484l = false;
    }

    @Override // com.google.android.exoplayer2.extractor.p202f.AbstractC6151h
    /* renamed from: a */
    public void mo50372a(AbstractC6187g gVar, AbstractC6177w.C6181d dVar) {
        dVar.m50326a();
        this.f18480h = dVar.m50324c();
        this.f18481i = gVar.mo49039a(dVar.m50325b(), 1);
    }

    @Override // com.google.android.exoplayer2.extractor.p202f.AbstractC6151h
    /* renamed from: a */
    public void mo50373a(long j, boolean z) {
        this.f18488p = j;
    }

    @Override // com.google.android.exoplayer2.extractor.p202f.AbstractC6151h
    /* renamed from: a */
    public void mo50371a(C6836r rVar) {
        while (rVar.m47599b() > 0) {
            int i = this.f18482j;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        int min = Math.min(rVar.m47599b(), this.f18487o - this.f18483k);
                        this.f18481i.mo48801a(rVar, min);
                        this.f18483k += min;
                        int i2 = this.f18483k;
                        int i3 = this.f18487o;
                        if (i2 == i3) {
                            this.f18481i.mo48812a(this.f18488p, 1, i3, 0, null);
                            this.f18488p += this.f18485m;
                            this.f18482j = 0;
                        }
                    }
                } else if (m50432a(rVar, this.f18478f.f22633a, 128)) {
                    m50430c();
                    this.f18478f.m47596c(0);
                    this.f18481i.mo48801a(this.f18478f, 128);
                    this.f18482j = 2;
                }
            } else if (m50431b(rVar)) {
                this.f18482j = 1;
                this.f18478f.f22633a[0] = 11;
                this.f18478f.f22633a[1] = 119;
                this.f18483k = 2;
            }
        }
    }

    /* renamed from: a */
    private boolean m50432a(C6836r rVar, byte[] bArr, int i) {
        int min = Math.min(rVar.m47599b(), i - this.f18483k);
        rVar.m47600a(bArr, this.f18483k, min);
        this.f18483k += min;
        return this.f18483k == i;
    }

    /* renamed from: b */
    private boolean m50431b(C6836r rVar) {
        while (true) {
            boolean z = false;
            if (rVar.m47599b() <= 0) {
                return false;
            }
            if (!this.f18484l) {
                if (rVar.m47588h() == 11) {
                    z = true;
                }
                this.f18484l = z;
            } else {
                int h = rVar.m47588h();
                if (h == 119) {
                    this.f18484l = false;
                    return true;
                }
                if (h == 11) {
                    z = true;
                }
                this.f18484l = z;
            }
        }
    }

    /* renamed from: c */
    private void m50430c() {
        this.f18477e.m47628a(0);
        C5970a.C5972a a = C5970a.m50940a(this.f18477e);
        if (!(this.f18486n != null && a.f17408h == this.f18486n.f17212u && a.f17407g == this.f18486n.f17213v && a.f17405e == this.f18486n.f17199h)) {
            this.f18486n = Format.m51130a(this.f18480h, a.f17405e, null, -1, -1, a.f17408h, a.f17407g, null, null, 0, this.f18479g);
            this.f18481i.mo48808a(this.f18486n);
        }
        this.f18487o = a.f17409i;
        this.f18485m = (a.f17410j * 1000000) / this.f18486n.f17213v;
    }
}
