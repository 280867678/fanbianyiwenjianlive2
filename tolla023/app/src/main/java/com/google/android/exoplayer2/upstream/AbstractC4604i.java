package com.google.android.exoplayer2.upstream;

import java.util.ArrayList;
import java.util.Map;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: com.google.android.exoplayer2.upstream.i */
/* loaded from: classes.dex */
public abstract class AbstractC4604i implements AbstractC4649o {

    /* renamed from: b */
    private final boolean f17568b;

    /* renamed from: c */
    private final ArrayList<AbstractC4612l0> f17569c = new ArrayList<>(1);

    /* renamed from: d */
    private int f17570d;

    /* renamed from: e */
    private C4653r f17571e;

    public AbstractC4604i(boolean z) {
        this.f17568b = z;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4649o
    /* renamed from: d */
    public final void mo11857d(AbstractC4612l0 abstractC4612l0) {
        C2469f.m18567e(abstractC4612l0);
        if (!this.f17569c.contains(abstractC4612l0)) {
            this.f17569c.add(abstractC4612l0);
            this.f17570d++;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4649o
    /* renamed from: j */
    public /* synthetic */ Map mo7985j() {
        return C4617n.m12094a(this);
    }

    /* renamed from: p */
    public final void m12102p(int i) {
        C4653r c4653r = (C4653r) C2500p0.m18394i(this.f17571e);
        for (int i2 = 0; i2 < this.f17570d; i2++) {
            this.f17569c.get(i2).mo11904f(this, c4653r, this.f17568b, i);
        }
    }

    /* renamed from: q */
    public final void m12101q() {
        C4653r c4653r = (C4653r) C2500p0.m18394i(this.f17571e);
        for (int i = 0; i < this.f17570d; i++) {
            this.f17569c.get(i).mo11909a(this, c4653r, this.f17568b);
        }
        this.f17571e = null;
    }

    /* renamed from: r */
    public final void m12100r(C4653r c4653r) {
        for (int i = 0; i < this.f17570d; i++) {
            this.f17569c.get(i).mo11902h(this, c4653r, this.f17568b);
        }
    }

    /* renamed from: s */
    public final void m12099s(C4653r c4653r) {
        this.f17571e = c4653r;
        for (int i = 0; i < this.f17570d; i++) {
            this.f17569c.get(i).mo11908b(this, c4653r, this.f17568b);
        }
    }
}
