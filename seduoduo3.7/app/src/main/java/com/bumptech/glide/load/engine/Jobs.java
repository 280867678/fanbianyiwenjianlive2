package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.Key;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class Jobs {

    /* renamed from: a */
    public final Map<Key, EngineJob<?>> f11643a = new HashMap();

    /* renamed from: b */
    public final Map<Key, EngineJob<?>> f11644b = new HashMap();

    /* renamed from: a */
    public EngineJob<?> m32839a(Key key, boolean z) {
        return m32838a(z).get(key);
    }

    /* renamed from: b */
    public void m32837b(Key key, EngineJob<?> engineJob) {
        Map<Key, EngineJob<?>> a = m32838a(engineJob.m32868h());
        if (engineJob.equals(a.get(key))) {
            a.remove(key);
        }
    }

    /* renamed from: a */
    public void m32840a(Key key, EngineJob<?> engineJob) {
        m32838a(engineJob.m32868h()).put(key, engineJob);
    }

    /* renamed from: a */
    public final Map<Key, EngineJob<?>> m32838a(boolean z) {
        return z ? this.f11644b : this.f11643a;
    }
}
