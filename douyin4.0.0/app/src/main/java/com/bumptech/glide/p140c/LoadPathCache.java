package com.bumptech.glide.p140c;

import androidx.annotation.Nullable;
import androidx.p013b.ArrayMap;
import com.bumptech.glide.load.engine.DecodePath;
import com.bumptech.glide.load.engine.LoadPath;
import com.bumptech.glide.load.resource.p154e.UnitTranscoder;
import com.bumptech.glide.util.MultiClassKey;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.bumptech.glide.c.c */
/* loaded from: classes.dex */
public class LoadPathCache {

    /* renamed from: a */
    private static final LoadPath<?, ?, ?> f13000a = new LoadPath<>(Object.class, Object.class, Object.class, Collections.singletonList(new DecodePath(Object.class, Object.class, Object.class, Collections.emptyList(), new UnitTranscoder(), null)), null);

    /* renamed from: b */
    private final ArrayMap<MultiClassKey, LoadPath<?, ?, ?>> f13001b = new ArrayMap<>();

    /* renamed from: c */
    private final AtomicReference<MultiClassKey> f13002c = new AtomicReference<>();

    /* renamed from: a */
    public boolean m28620a(@Nullable LoadPath<?, ?, ?> sVar) {
        return f13000a.equals(sVar);
    }

    @Nullable
    /* renamed from: a */
    public <Data, TResource, Transcode> LoadPath<Data, TResource, Transcode> m28619a(Class<Data> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        LoadPath<Data, TResource, Transcode> sVar;
        MultiClassKey b = m28617b(cls, cls2, cls3);
        synchronized (this.f13001b) {
            sVar = (LoadPath<Data, TResource, Transcode>) this.f13001b.get(b);
        }
        this.f13002c.set(b);
        return sVar;
    }

    /* renamed from: a */
    public void m28618a(Class<?> cls, Class<?> cls2, Class<?> cls3, @Nullable LoadPath<?, ?, ?> sVar) {
        synchronized (this.f13001b) {
            ArrayMap<MultiClassKey, LoadPath<?, ?, ?>> aVar = this.f13001b;
            MultiClassKey jVar = new MultiClassKey(cls, cls2, cls3);
            if (sVar == null) {
                sVar = f13000a;
            }
            aVar.put(jVar, sVar);
        }
    }

    /* renamed from: b */
    private MultiClassKey m28617b(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        MultiClassKey andSet = this.f13002c.getAndSet(null);
        if (andSet == null) {
            andSet = new MultiClassKey();
        }
        andSet.m27323a(cls, cls2, cls3);
        return andSet;
    }
}
