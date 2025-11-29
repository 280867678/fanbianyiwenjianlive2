package com.bumptech.glide.load.engine;

import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.Key;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.bumptech.glide.load.engine.r */
/* loaded from: classes.dex */
final class Jobs {

    /* renamed from: a */
    private final Map<Key, EngineJob<?>> f12035a = new HashMap();

    /* renamed from: b */
    private final Map<Key, EngineJob<?>> f12036b = new HashMap();

    @VisibleForTesting
    /* renamed from: a */
    Map<Key, EngineJob<?>> m24820a() {
        return Collections.unmodifiableMap(this.f12035a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public EngineJob<?> m24818a(Key cVar, boolean z) {
        return m24817a(z).get(cVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m24819a(Key cVar, EngineJob<?> lVar) {
        m24817a(lVar.m24856a()).put(cVar, lVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m24816b(Key cVar, EngineJob<?> lVar) {
        Map<Key, EngineJob<?>> a = m24817a(lVar.m24856a());
        if (lVar.equals(a.get(cVar))) {
            a.remove(cVar);
        }
    }

    /* renamed from: a */
    private Map<Key, EngineJob<?>> m24817a(boolean z) {
        return z ? this.f12036b : this.f12035a;
    }
}
