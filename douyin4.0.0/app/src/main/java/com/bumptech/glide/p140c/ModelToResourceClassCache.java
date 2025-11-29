package com.bumptech.glide.p140c;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.p013b.ArrayMap;
import com.bumptech.glide.util.MultiClassKey;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.bumptech.glide.c.d */
/* loaded from: classes.dex */
public class ModelToResourceClassCache {

    /* renamed from: a */
    private final AtomicReference<MultiClassKey> f13003a = new AtomicReference<>();

    /* renamed from: b */
    private final ArrayMap<MultiClassKey, List<Class<?>>> f13004b = new ArrayMap<>();

    @Nullable
    /* renamed from: a */
    public List<Class<?>> m28615a(@NonNull Class<?> cls, @NonNull Class<?> cls2, @NonNull Class<?> cls3) {
        List<Class<?>> list;
        MultiClassKey andSet = this.f13003a.getAndSet(null);
        if (andSet == null) {
            andSet = new MultiClassKey(cls, cls2, cls3);
        } else {
            andSet.m27323a(cls, cls2, cls3);
        }
        synchronized (this.f13004b) {
            list = this.f13004b.get(andSet);
        }
        this.f13003a.set(andSet);
        return list;
    }

    /* renamed from: a */
    public void m28614a(@NonNull Class<?> cls, @NonNull Class<?> cls2, @NonNull Class<?> cls3, @NonNull List<Class<?>> list) {
        synchronized (this.f13004b) {
            this.f13004b.put(new MultiClassKey(cls, cls2, cls3), list);
        }
    }

    /* renamed from: a */
    public void m28616a() {
        synchronized (this.f13004b) {
            this.f13004b.clear();
        }
    }
}
