package com.google.android.exoplayer2.extractor.p202f;

import com.google.android.exoplayer2.extractor.AbstractC6187g;
import com.google.android.exoplayer2.extractor.p202f.AbstractC6177w;
import com.google.android.exoplayer2.util.C6809aa;
import com.google.android.exoplayer2.util.C6812ad;
import com.google.android.exoplayer2.util.C6836r;

/* renamed from: com.google.android.exoplayer2.extractor.f.s */
/* loaded from: classes4.dex */
public final class C6169s implements AbstractC6177w {

    /* renamed from: a */
    private static final int f18783a = 3;

    /* renamed from: b */
    private static final int f18784b = 32;

    /* renamed from: c */
    private static final int f18785c = 4098;

    /* renamed from: d */
    private final AbstractC6168r f18786d;

    /* renamed from: e */
    private final C6836r f18787e = new C6836r(32);

    /* renamed from: f */
    private int f18788f;

    /* renamed from: g */
    private int f18789g;

    /* renamed from: h */
    private boolean f18790h;

    /* renamed from: i */
    private boolean f18791i;

    public C6169s(AbstractC6168r rVar) {
        this.f18786d = rVar;
    }

    @Override // com.google.android.exoplayer2.extractor.p202f.AbstractC6177w
    /* renamed from: a */
    public void mo50330a(C6809aa aaVar, AbstractC6187g gVar, AbstractC6177w.C6181d dVar) {
        this.f18786d.mo50334a(aaVar, gVar, dVar);
        this.f18791i = true;
    }

    @Override // com.google.android.exoplayer2.extractor.p202f.AbstractC6177w
    /* renamed from: a */
    public void mo50331a() {
        this.f18791i = true;
    }

    @Override // com.google.android.exoplayer2.extractor.p202f.AbstractC6177w
    /* renamed from: a */
    public void mo50329a(C6836r rVar, boolean z) {
        int h = z ? rVar.m47588h() + rVar.m47595d() : -1;
        if (this.f18791i) {
            if (z) {
                this.f18791i = false;
                rVar.m47596c(h);
                this.f18789g = 0;
            } else {
                return;
            }
        }
        while (rVar.m47599b() > 0) {
            int i = this.f18789g;
            boolean z2 = true;
            if (i < 3) {
                if (i == 0) {
                    int h2 = rVar.m47588h();
                    rVar.m47596c(rVar.m47595d() - 1);
                    if (h2 == 255) {
                        this.f18791i = true;
                        return;
                    }
                }
                int min = Math.min(rVar.m47599b(), 3 - this.f18789g);
                rVar.m47600a(this.f18787e.f22633a, this.f18789g, min);
                this.f18789g += min;
                if (this.f18789g == 3) {
                    this.f18787e.m47605a(3);
                    this.f18787e.m47594d(1);
                    int h3 = this.f18787e.m47588h();
                    int h4 = this.f18787e.m47588h();
                    if ((h3 & 128) == 0) {
                        z2 = false;
                    }
                    this.f18790h = z2;
                    this.f18788f = (((h3 & 15) << 8) | h4) + 3;
                    if (this.f18787e.m47593e() < this.f18788f) {
                        byte[] bArr = this.f18787e.f22633a;
                        this.f18787e.m47605a(Math.min(4098, Math.max(this.f18788f, bArr.length * 2)));
                        System.arraycopy(bArr, 0, this.f18787e.f22633a, 0, 3);
                    }
                }
            } else {
                int min2 = Math.min(rVar.m47599b(), this.f18788f - this.f18789g);
                rVar.m47600a(this.f18787e.f22633a, this.f18789g, min2);
                this.f18789g += min2;
                int i2 = this.f18789g;
                int i3 = this.f18788f;
                if (i2 != i3) {
                    continue;
                } else {
                    if (!this.f18790h) {
                        this.f18787e.m47605a(i3);
                    } else if (C6812ad.m47765a(this.f18787e.f22633a, 0, this.f18788f, -1) != 0) {
                        this.f18791i = true;
                        return;
                    } else {
                        this.f18787e.m47605a(this.f18788f - 4);
                    }
                    this.f18786d.mo50333a(this.f18787e);
                    this.f18789g = 0;
                }
            }
        }
    }
}
