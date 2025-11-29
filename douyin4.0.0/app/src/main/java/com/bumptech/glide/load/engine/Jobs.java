package com.bumptech.glide.load.engine;

import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.AbstractC2119c;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.bumptech.glide.load.engine.r */
/* loaded from: classes.dex */
final class Jobs {

    /* renamed from: a */
    private final Map<AbstractC2119c, EngineJob<?>> f13779a = new HashMap();

    /* renamed from: b */
    private final Map<AbstractC2119c, EngineJob<?>> f13780b = new HashMap();

    @VisibleForTesting
    /* renamed from: a */
    Map<AbstractC2119c, EngineJob<?>> m27953a() {
        return Collections.unmodifiableMap(this.f13779a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public EngineJob<?> m27951a(AbstractC2119c cVar, boolean z) {
        return m27950a(z).get(cVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m27952a(AbstractC2119c cVar, EngineJob<?> lVar) {
        m27950a(lVar.m27989a()).put(cVar, lVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m27949b(AbstractC2119c cVar, EngineJob<?> lVar) {
        Map<AbstractC2119c, EngineJob<?>> a = m27950a(lVar.m27989a());
        if (lVar.equals(a.get(cVar))) {
            a.remove(cVar);
        }
    }

    /* renamed from: a */
    private Map<AbstractC2119c, EngineJob<?>> m27950a(boolean z) {
        return z ? this.f13780b : this.f13779a;
    }
}
