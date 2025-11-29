package com.bumptech.glide.provider;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import com.bumptech.glide.util.MultiClassKey;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public class ModelToResourceClassCache {

    /* renamed from: a */
    public final AtomicReference<MultiClassKey> f12161a = new AtomicReference<>();

    /* renamed from: b */
    public final ArrayMap<MultiClassKey, List<Class<?>>> f12162b = new ArrayMap<>();

    @Nullable
    /* renamed from: a */
    public List<Class<?>> m32285a(@NonNull Class<?> cls, @NonNull Class<?> cls2, @NonNull Class<?> cls3) {
        List<Class<?>> list;
        MultiClassKey andSet = this.f12161a.getAndSet(null);
        if (andSet == null) {
            andSet = new MultiClassKey(cls, cls2, cls3);
        } else {
            andSet.m32082a(cls, cls2, cls3);
        }
        synchronized (this.f12162b) {
            list = this.f12162b.get(andSet);
        }
        this.f12161a.set(andSet);
        return list;
    }

    /* renamed from: a */
    public void m32284a(@NonNull Class<?> cls, @NonNull Class<?> cls2, @NonNull Class<?> cls3, @NonNull List<Class<?>> list) {
        synchronized (this.f12162b) {
            this.f12162b.put(new MultiClassKey(cls, cls2, cls3), list);
        }
    }
}
