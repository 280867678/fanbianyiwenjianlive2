package com.google.android.exoplayer2.extractor.p202f;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.audio.C5995i;
import com.google.android.exoplayer2.extractor.AbstractC6187g;
import com.google.android.exoplayer2.extractor.AbstractC6234o;
import com.google.android.exoplayer2.extractor.p202f.AbstractC6177w;
import com.google.android.exoplayer2.util.C6836r;

/* renamed from: com.google.android.exoplayer2.extractor.f.f */
/* loaded from: classes4.dex */
public final class C6149f implements AbstractC6151h {

    /* renamed from: a */
    private static final int f18538a = 0;

    /* renamed from: b */
    private static final int f18539b = 1;

    /* renamed from: c */
    private static final int f18540c = 2;

    /* renamed from: d */
    private static final int f18541d = 18;

    /* renamed from: f */
    private final String f18543f;

    /* renamed from: g */
    private String f18544g;

    /* renamed from: h */
    private AbstractC6234o f18545h;

    /* renamed from: j */
    private int f18547j;

    /* renamed from: k */
    private int f18548k;

    /* renamed from: l */
    private long f18549l;

    /* renamed from: m */
    private Format f18550m;

    /* renamed from: n */
    private int f18551n;

    /* renamed from: o */
    private long f18552o;

    /* renamed from: e */
    private final C6836r f18542e = new C6836r(new byte[18]);

    /* renamed from: i */
    private int f18546i = 0;

    @Override // com.google.android.exoplayer2.extractor.p202f.AbstractC6151h
    /* renamed from: b */
    public void mo50370b() {
    }

    public C6149f(String str) {
        this.f18543f = str;
    }

    @Override // com.google.android.exoplayer2.extractor.p202f.AbstractC6151h
    /* renamed from: a */
    public void mo50374a() {
        this.f18546i = 0;
        this.f18547j = 0;
        this.f18548k = 0;
    }

    @Override // com.google.android.exoplayer2.extractor.p202f.AbstractC6151h
    /* renamed from: a */
    public void mo50372a(AbstractC6187g gVar, AbstractC6177w.C6181d dVar) {
        dVar.m50326a();
        this.f18544g = dVar.m50324c();
        this.f18545h = gVar.mo49039a(dVar.m50325b(), 1);
    }

    @Override // com.google.android.exoplayer2.extractor.p202f.AbstractC6151h
    /* renamed from: a */
    public void mo50373a(long j, boolean z) {
        this.f18552o = j;
    }

    @Override // com.google.android.exoplayer2.extractor.p202f.AbstractC6151h
    /* renamed from: a */
    public void mo50371a(C6836r rVar) {
        while (rVar.m47599b() > 0) {
            int i = this.f18546i;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        int min = Math.min(rVar.m47599b(), this.f18551n - this.f18547j);
                        this.f18545h.mo48801a(rVar, min);
                        this.f18547j += min;
                        int i2 = this.f18547j;
                        int i3 = this.f18551n;
                        if (i2 == i3) {
                            this.f18545h.mo48812a(this.f18552o, 1, i3, 0, null);
                            this.f18552o += this.f18549l;
                            this.f18546i = 0;
                        }
                    }
                } else if (m50418a(rVar, this.f18542e.f22633a, 18)) {
                    m50416c();
                    this.f18542e.m47596c(0);
                    this.f18545h.mo48801a(this.f18542e, 18);
                    this.f18546i = 2;
                }
            } else if (m50417b(rVar)) {
                this.f18546i = 1;
            }
        }
    }

    /* renamed from: a */
    private boolean m50418a(C6836r rVar, byte[] bArr, int i) {
        int min = Math.min(rVar.m47599b(), i - this.f18547j);
        rVar.m47600a(bArr, this.f18547j, min);
        this.f18547j += min;
        return this.f18547j == i;
    }

    /* renamed from: b */
    private boolean m50417b(C6836r rVar) {
        while (rVar.m47599b() > 0) {
            this.f18548k <<= 8;
            this.f18548k |= rVar.m47588h();
            if (C5995i.m50875a(this.f18548k)) {
                this.f18542e.f22633a[0] = (byte) ((this.f18548k >> 24) & 255);
                this.f18542e.f22633a[1] = (byte) ((this.f18548k >> 16) & 255);
                this.f18542e.f22633a[2] = (byte) ((this.f18548k >> 8) & 255);
                this.f18542e.f22633a[3] = (byte) (this.f18548k & 255);
                this.f18547j = 4;
                this.f18548k = 0;
                return true;
            }
        }
        return false;
    }

    /* renamed from: c */
    private void m50416c() {
        byte[] bArr = this.f18542e.f22633a;
        if (this.f18550m == null) {
            this.f18550m = C5995i.m50872a(bArr, this.f18544g, this.f18543f, null);
            this.f18545h.mo48808a(this.f18550m);
        }
        this.f18551n = C5995i.m50871b(bArr);
        this.f18549l = (int) ((C5995i.m50873a(bArr) * 1000000) / this.f18550m.f17213v);
    }
}
