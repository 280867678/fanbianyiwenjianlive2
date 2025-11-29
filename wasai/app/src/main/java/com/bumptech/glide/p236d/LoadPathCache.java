package com.bumptech.glide.p236d;

import android.support.p025v4.p033f.ArrayMap;
import com.bumptech.glide.load.p245b.DecodePath;
import com.bumptech.glide.load.p245b.LoadPath;
import com.bumptech.glide.load.p252d.p258f.UnitTranscoder;
import com.bumptech.glide.p241g.MultiClassKey;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.bumptech.glide.d.c */
/* loaded from: classes.dex */
public class LoadPathCache {

    /* renamed from: a */
    private static final LoadPath<?, ?, ?> f13487a = new LoadPath<>(Object.class, Object.class, Object.class, Collections.singletonList(new DecodePath(Object.class, Object.class, Object.class, Collections.emptyList(), new UnitTranscoder(), null)), null);

    /* renamed from: b */
    private final ArrayMap<MultiClassKey, LoadPath<?, ?, ?>> f13488b = new ArrayMap<>();

    /* renamed from: c */
    private final AtomicReference<MultiClassKey> f13489c = new AtomicReference<>();

    /* renamed from: a */
    public boolean m11445a(LoadPath<?, ?, ?> tVar) {
        return f13487a.equals(tVar);
    }

    /* renamed from: a */
    public <Data, TResource, Transcode> LoadPath<Data, TResource, Transcode> m11444a(Class<Data> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        LoadPath<Data, TResource, Transcode> tVar;
        MultiClassKey b = m11442b(cls, cls2, cls3);
        synchronized (this.f13488b) {
            tVar = (LoadPath<Data, TResource, Transcode>) this.f13488b.get(b);
        }
        this.f13489c.set(b);
        return tVar;
    }

    /* renamed from: a */
    public void m11443a(Class<?> cls, Class<?> cls2, Class<?> cls3, LoadPath<?, ?, ?> tVar) {
        synchronized (this.f13488b) {
            ArrayMap<MultiClassKey, LoadPath<?, ?, ?>> aVar = this.f13488b;
            MultiClassKey iVar = new MultiClassKey(cls, cls2, cls3);
            if (tVar == null) {
                tVar = f13487a;
            }
            aVar.put(iVar, tVar);
        }
    }

    /* renamed from: b */
    private MultiClassKey m11442b(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        MultiClassKey andSet = this.f13489c.getAndSet(null);
        if (andSet == null) {
            andSet = new MultiClassKey();
        }
        andSet.m11215a(cls, cls2, cls3);
        return andSet;
    }
}
