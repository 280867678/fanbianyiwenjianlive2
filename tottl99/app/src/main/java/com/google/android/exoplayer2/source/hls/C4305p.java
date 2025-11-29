package com.google.android.exoplayer2.source.hls;

import p063c.p118i.p119a.p120a.C2508w0;
import p063c.p118i.p119a.p120a.p124e2.C1748f;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2231n0;
import p063c.p118i.p119a.p120a.p165p2.C2427f;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.exoplayer2.source.hls.p */
/* loaded from: classes.dex */
public final class C4305p implements AbstractC2231n0 {

    /* renamed from: a */
    private final int f16255a;

    /* renamed from: b */
    private final C4306q f16256b;

    /* renamed from: c */
    private int f16257c = -1;

    public C4305p(C4306q c4306q, int i) {
        this.f16256b = c4306q;
        this.f16255a = i;
    }

    /* renamed from: c */
    private boolean m18650c() {
        int i = this.f16257c;
        return (i == -1 || i == -3 || i == -2) ? false : true;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2231n0
    /* renamed from: a */
    public void mo8371a() {
        int i = this.f16257c;
        if (i != -2) {
            if (i == -1) {
                this.f16256b.mo15224T();
                return;
            } else if (i == -3) {
                return;
            } else {
                this.f16256b.mo15225U(i);
                return;
            }
        }
        throw new C4315s(this.f16256b.mo15243s().mo8468l(this.f16255a).mo8457l(0).f10662l);
    }

    /* renamed from: b */
    public void mo15221b() {
        C2427f.m11762a(this.f16257c == -1);
        this.f16257c = this.f16256b.mo15245w(this.f16255a);
    }

    /* renamed from: d */
    public void mo15222d() {
        if (this.f16257c != -1) {
            this.f16256b.mo15242o0(this.f16255a);
            this.f16257c = -1;
        }
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2231n0
    /* renamed from: f */
    public int mo8372f(C2508w0 c2508w0, C1748f c1748f, boolean z) {
        if (this.f16257c == -3) {
            c1748f.mo7376e(4);
            return -4;
        } else if (!m18650c()) {
            return -3;
        } else {
            return this.f16256b.mo15233d0(this.f16257c, c2508w0, c1748f, z);
        }
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2231n0
    /* renamed from: i */
    public int mo8373i(long j) {
        if (m18650c()) {
            return this.f16256b.mo15241n0(this.f16257c, j);
        }
        return 0;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2231n0
    public boolean isReady() {
        return this.f16257c == -3 || (m18650c() && this.f16256b.mo15223O(this.f16257c));
    }
}
