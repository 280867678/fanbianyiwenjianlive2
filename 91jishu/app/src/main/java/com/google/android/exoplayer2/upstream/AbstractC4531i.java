package com.google.android.exoplayer2.upstream;

import java.util.ArrayList;
import java.util.Map;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: com.google.android.exoplayer2.upstream.i */
/* loaded from: classes.dex */
public abstract class AbstractC4531i implements AbstractC4576o {

    /* renamed from: b */
    private final boolean f17395b;

    /* renamed from: c */
    private final ArrayList<AbstractC4539l0> f17396c = new ArrayList<>(1);

    /* renamed from: d */
    private int f17397d;

    /* renamed from: e */
    private C4580r f17398e;

    public AbstractC4531i(boolean z) {
        this.f17395b = z;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4576o
    /* renamed from: d */
    public final void mo10947d(AbstractC4539l0 abstractC4539l0) {
        C2445f.m17560e(abstractC4539l0);
        if (!this.f17396c.contains(abstractC4539l0)) {
            this.f17396c.add(abstractC4539l0);
            this.f17397d++;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4576o
    /* renamed from: j */
    public /* synthetic */ Map mo7224j() {
        return C4544n.m11184a(this);
    }

    /* renamed from: p */
    public final void m11192p(int i) {
        C4580r c4580r = (C4580r) C2476p0.m17387i(this.f17398e);
        for (int i2 = 0; i2 < this.f17397d; i2++) {
            this.f17396c.get(i2).mo10994f(this, c4580r, this.f17395b, i);
        }
    }

    /* renamed from: q */
    public final void m11191q() {
        C4580r c4580r = (C4580r) C2476p0.m17387i(this.f17398e);
        for (int i = 0; i < this.f17397d; i++) {
            this.f17396c.get(i).mo10999a(this, c4580r, this.f17395b);
        }
        this.f17398e = null;
    }

    /* renamed from: r */
    public final void m11190r(C4580r c4580r) {
        for (int i = 0; i < this.f17397d; i++) {
            this.f17396c.get(i).mo10992h(this, c4580r, this.f17395b);
        }
    }

    /* renamed from: s */
    public final void m11189s(C4580r c4580r) {
        this.f17398e = c4580r;
        for (int i = 0; i < this.f17397d; i++) {
            this.f17396c.get(i).mo10998b(this, c4580r, this.f17395b);
        }
    }
}
