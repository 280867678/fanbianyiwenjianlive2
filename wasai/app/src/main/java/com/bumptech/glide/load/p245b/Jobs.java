package com.bumptech.glide.load.p245b;

import com.bumptech.glide.load.Key;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.bumptech.glide.load.b.s */
/* loaded from: classes.dex */
public final class Jobs {

    /* renamed from: a */
    private final Map<Key, EngineJob<?>> f14046a = new HashMap();

    /* renamed from: b */
    private final Map<Key, EngineJob<?>> f14047b = new HashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public EngineJob<?> m10816a(Key gVar, boolean z) {
        return m10815a(z).get(gVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m10817a(Key gVar, EngineJob<?> lVar) {
        m10815a(lVar.m10865a()).put(gVar, lVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m10814b(Key gVar, EngineJob<?> lVar) {
        Map<Key, EngineJob<?>> a = m10815a(lVar.m10865a());
        if (lVar.equals(a.get(gVar))) {
            a.remove(gVar);
        }
    }

    /* renamed from: a */
    private Map<Key, EngineJob<?>> m10815a(boolean z) {
        return z ? this.f14047b : this.f14046a;
    }
}
