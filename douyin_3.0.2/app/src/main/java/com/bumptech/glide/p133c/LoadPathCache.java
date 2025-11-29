package com.bumptech.glide.p133c;

import androidx.annotation.Nullable;
import androidx.p013b.ArrayMap;
import com.bumptech.glide.load.engine.DecodePath;
import com.bumptech.glide.load.engine.LoadPath;
import com.bumptech.glide.load.resource.p147e.UnitTranscoder;
import com.bumptech.glide.util.MultiClassKey;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.bumptech.glide.c.c */
/* loaded from: classes.dex */
public class LoadPathCache {

    /* renamed from: a */
    private static final LoadPath<?, ?, ?> f11256a = new LoadPath<>(Object.class, Object.class, Object.class, Collections.singletonList(new DecodePath(Object.class, Object.class, Object.class, Collections.emptyList(), new UnitTranscoder(), null)), null);

    /* renamed from: b */
    private final ArrayMap<MultiClassKey, LoadPath<?, ?, ?>> f11257b = new ArrayMap<>();

    /* renamed from: c */
    private final AtomicReference<MultiClassKey> f11258c = new AtomicReference<>();

    /* renamed from: a */
    public boolean m25487a(@Nullable LoadPath<?, ?, ?> sVar) {
        return f11256a.equals(sVar);
    }

    @Nullable
    /* renamed from: a */
    public <Data, TResource, Transcode> LoadPath<Data, TResource, Transcode> m25486a(Class<Data> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        LoadPath<Data, TResource, Transcode> sVar;
        MultiClassKey b = m25484b(cls, cls2, cls3);
        synchronized (this.f11257b) {
            sVar = (LoadPath<Data, TResource, Transcode>) this.f11257b.get(b);
        }
        this.f11258c.set(b);
        return sVar;
    }

    /* renamed from: a */
    public void m25485a(Class<?> cls, Class<?> cls2, Class<?> cls3, @Nullable LoadPath<?, ?, ?> sVar) {
        synchronized (this.f11257b) {
            ArrayMap<MultiClassKey, LoadPath<?, ?, ?>> aVar = this.f11257b;
            MultiClassKey jVar = new MultiClassKey(cls, cls2, cls3);
            if (sVar == null) {
                sVar = f11256a;
            }
            aVar.put(jVar, sVar);
        }
    }

    /* renamed from: b */
    private MultiClassKey m25484b(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        MultiClassKey andSet = this.f11258c.getAndSet(null);
        if (andSet == null) {
            andSet = new MultiClassKey();
        }
        andSet.m24190a(cls, cls2, cls3);
        return andSet;
    }
}
