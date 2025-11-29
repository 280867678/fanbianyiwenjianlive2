package com.bumptech.glide.load.p279o;

import com.bumptech.glide.load.AbstractC3610g;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.bumptech.glide.load.o.s */
/* loaded from: classes.dex */
final class C3727s {

    /* renamed from: a */
    private final Map<AbstractC3610g, C3713l<?>> f14548a = new HashMap();

    /* renamed from: b */
    private final Map<AbstractC3610g, C3713l<?>> f14549b = new HashMap();

    /* renamed from: b */
    private Map<AbstractC3610g, C3713l<?>> m14576b(boolean z) {
        return z ? this.f14549b : this.f14548a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public C3713l<?> m14577a(AbstractC3610g abstractC3610g, boolean z) {
        return m14576b(z).get(abstractC3610g);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m14575c(AbstractC3610g abstractC3610g, C3713l<?> c3713l) {
        m14576b(c3713l.m14607p()).put(abstractC3610g, c3713l);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void m14574d(AbstractC3610g abstractC3610g, C3713l<?> c3713l) {
        Map<AbstractC3610g, C3713l<?>> m14576b = m14576b(c3713l.m14607p());
        if (c3713l.equals(m14576b.get(abstractC3610g))) {
            m14576b.remove(abstractC3610g);
        }
    }
}
