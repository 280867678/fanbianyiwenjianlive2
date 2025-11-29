package com.bumptech.glide.load.p274o;

import com.bumptech.glide.load.AbstractC3537g;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.bumptech.glide.load.o.s */
/* loaded from: classes.dex */
final class C3654s {

    /* renamed from: a */
    private final Map<AbstractC3537g, C3640l<?>> f14375a = new HashMap();

    /* renamed from: b */
    private final Map<AbstractC3537g, C3640l<?>> f14376b = new HashMap();

    /* renamed from: b */
    private Map<AbstractC3537g, C3640l<?>> m13665b(boolean z) {
        return z ? this.f14376b : this.f14375a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public C3640l<?> m13666a(AbstractC3537g abstractC3537g, boolean z) {
        return m13665b(z).get(abstractC3537g);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m13664c(AbstractC3537g abstractC3537g, C3640l<?> c3640l) {
        m13665b(c3640l.m13696p()).put(abstractC3537g, c3640l);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void m13663d(AbstractC3537g abstractC3537g, C3640l<?> c3640l) {
        Map<AbstractC3537g, C3640l<?>> m13665b = m13665b(c3640l.m13696p());
        if (c3640l.equals(m13665b.get(abstractC3537g))) {
            m13665b.remove(abstractC3537g);
        }
    }
}
