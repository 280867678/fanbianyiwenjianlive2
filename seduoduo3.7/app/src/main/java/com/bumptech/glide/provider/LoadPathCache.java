package com.bumptech.glide.provider;

import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import com.bumptech.glide.load.engine.DecodePath;
import com.bumptech.glide.load.engine.LoadPath;
import com.bumptech.glide.load.resource.transcode.UnitTranscoder;
import com.bumptech.glide.util.MultiClassKey;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public class LoadPathCache {

    /* renamed from: a */
    public static final LoadPath<?, ?, ?> f12158a = new LoadPath<>(Object.class, Object.class, Object.class, Collections.singletonList(new DecodePath(Object.class, Object.class, Object.class, Collections.emptyList(), new UnitTranscoder(), null)), null);

    /* renamed from: b */
    public final ArrayMap<MultiClassKey, LoadPath<?, ?, ?>> f12159b = new ArrayMap<>();

    /* renamed from: c */
    public final AtomicReference<MultiClassKey> f12160c = new AtomicReference<>();

    /* renamed from: a */
    public boolean m32289a(@Nullable LoadPath<?, ?, ?> loadPath) {
        return f12158a.equals(loadPath);
    }

    /* renamed from: b */
    public final MultiClassKey m32286b(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        MultiClassKey andSet = this.f12160c.getAndSet(null);
        if (andSet == null) {
            andSet = new MultiClassKey();
        }
        andSet.m32082a(cls, cls2, cls3);
        return andSet;
    }

    @Nullable
    /* renamed from: a */
    public <Data, TResource, Transcode> LoadPath<Data, TResource, Transcode> m32288a(Class<Data> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        LoadPath<Data, TResource, Transcode> loadPath;
        MultiClassKey b = m32286b(cls, cls2, cls3);
        synchronized (this.f12159b) {
            loadPath = (LoadPath<Data, TResource, Transcode>) this.f12159b.get(b);
        }
        this.f12160c.set(b);
        return loadPath;
    }

    /* renamed from: a */
    public void m32287a(Class<?> cls, Class<?> cls2, Class<?> cls3, @Nullable LoadPath<?, ?, ?> loadPath) {
        synchronized (this.f12159b) {
            ArrayMap<MultiClassKey, LoadPath<?, ?, ?>> arrayMap = this.f12159b;
            MultiClassKey multiClassKey = new MultiClassKey(cls, cls2, cls3);
            if (loadPath == null) {
                loadPath = f12158a;
            }
            arrayMap.put(multiClassKey, loadPath);
        }
    }
}
