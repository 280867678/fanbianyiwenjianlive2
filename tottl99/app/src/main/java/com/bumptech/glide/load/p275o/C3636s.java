package com.bumptech.glide.load.p275o;

import com.bumptech.glide.load.AbstractC3519g;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.bumptech.glide.load.o.s */
/* loaded from: classes.dex */
final class C3636s {

    /* renamed from: a */
    private final Map<AbstractC3519g, C3622l<?>> f14369a = new HashMap();

    /* renamed from: b */
    private final Map<AbstractC3519g, C3622l<?>> f14370b = new HashMap();

    /* renamed from: b */
    private Map<AbstractC3519g, C3622l<?>> m16396b(boolean z) {
        return z ? this.f14370b : this.f14369a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public C3622l<?> mo13242a(AbstractC3519g abstractC3519g, boolean z) {
        return m16396b(z).get(abstractC3519g);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void mo13243c(AbstractC3519g abstractC3519g, C3622l<?> c3622l) {
        m16396b(c3622l.mo13205p()).put(abstractC3519g, c3622l);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void mo13244d(AbstractC3519g abstractC3519g, C3622l<?> c3622l) {
        Map<AbstractC3519g, C3622l<?>> m16396b = m16396b(c3622l.mo13205p());
        if (c3622l.equals(m16396b.get(abstractC3519g))) {
            m16396b.remove(abstractC3519g);
        }
    }
}
