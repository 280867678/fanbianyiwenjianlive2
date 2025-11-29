package com.google.android.exoplayer2.upstream;

import java.util.ArrayList;
import java.util.Map;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: com.google.android.exoplayer2.upstream.i */
/* loaded from: classes.dex */
public abstract class AbstractC4509i implements AbstractC4554o {

    /* renamed from: b */
    private final boolean f17382b;

    /* renamed from: c */
    private final ArrayList<AbstractC4517l0> f17383c = new ArrayList<>(1);

    /* renamed from: d */
    private int f17384d;

    /* renamed from: e */
    private C4558r f17385e;

    public AbstractC4509i(boolean z) {
        this.f17382b = z;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4554o
    /* renamed from: d */
    public final void mo8484d(AbstractC4517l0 abstractC4517l0) {
        C2427f.m11766e(abstractC4517l0);
        if (!this.f17383c.contains(abstractC4517l0)) {
            this.f17383c.add(abstractC4517l0);
            this.f17384d++;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4554o
    /* renamed from: j */
    public /* synthetic */ Map mo8485j() {
        return C4522n.m19540a(this);
    }

    /* renamed from: p */
    public final void mo15753p(int i) {
        C4558r c4558r = (C4558r) C2458p0.m11962i(this.f17385e);
        for (int i2 = 0; i2 < this.f17384d; i2++) {
            this.f17383c.get(i2).mo15763f(this, c4558r, this.f17382b, i);
        }
    }

    /* renamed from: q */
    public final void mo15754q() {
        C4558r c4558r = (C4558r) C2458p0.m11962i(this.f17385e);
        for (int i = 0; i < this.f17384d; i++) {
            this.f17383c.get(i).mo15761a(this, c4558r, this.f17382b);
        }
        this.f17385e = null;
    }

    /* renamed from: r */
    public final void mo15755r(C4558r c4558r) {
        for (int i = 0; i < this.f17384d; i++) {
            this.f17383c.get(i).mo15764h(this, c4558r, this.f17382b);
        }
    }

    /* renamed from: s */
    public final void mo15756s(C4558r c4558r) {
        this.f17385e = c4558r;
        for (int i = 0; i < this.f17384d; i++) {
            this.f17383c.get(i).mo15762b(this, c4558r, this.f17382b);
        }
    }
}
