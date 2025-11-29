package com.google.android.exoplayer2.source.hls;

import p063c.p118i.p119a.p120a.C2526w0;
import p063c.p118i.p119a.p120a.p124e2.C1766f;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2249n0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.exoplayer2.source.hls.p */
/* loaded from: classes.dex */
public final class C4327p implements AbstractC2249n0 {

    /* renamed from: a */
    private final int f16268a;

    /* renamed from: b */
    private final C4328q f16269b;

    /* renamed from: c */
    private int f16270c = -1;

    public C4327p(C4328q c4328q, int i) {
        this.f16269b = c4328q;
        this.f16268a = i;
    }

    /* renamed from: c */
    private boolean m11942c() {
        int i = this.f16270c;
        return (i == -1 || i == -3 || i == -2) ? false : true;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2249n0
    /* renamed from: a */
    public void mo11944a() {
        int i = this.f16270c;
        if (i != -2) {
            if (i == -1) {
                this.f16269b.m11919T();
                return;
            } else if (i == -3) {
                return;
            } else {
                this.f16269b.m11918U(i);
                return;
            }
        }
        throw new C4337s(this.f16269b.m11891s().m18258l(this.f16268a).m18264l(0).f10668l);
    }

    /* renamed from: b */
    public void m11943b() {
        C2445f.m17564a(this.f16270c == -1);
        this.f16270c = this.f16269b.m11888w(this.f16268a);
    }

    /* renamed from: d */
    public void m11941d() {
        if (this.f16270c != -1) {
            this.f16269b.m11893o0(this.f16268a);
            this.f16270c = -1;
        }
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2249n0
    /* renamed from: f */
    public int mo11940f(C2526w0 c2526w0, C1766f c1766f, boolean z) {
        if (this.f16270c == -3) {
            c1766f.m19848e(4);
            return -4;
        } else if (!m11942c()) {
            return -3;
        } else {
            return this.f16269b.m11908d0(this.f16270c, c2526w0, c1766f, z);
        }
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2249n0
    /* renamed from: i */
    public int mo11939i(long j) {
        if (m11942c()) {
            return this.f16269b.m11895n0(this.f16270c, j);
        }
        return 0;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2249n0
    public boolean isReady() {
        return this.f16270c == -3 || (m11942c() && this.f16269b.m11924O(this.f16270c));
    }
}
