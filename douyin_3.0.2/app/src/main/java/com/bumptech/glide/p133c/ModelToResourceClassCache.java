package com.bumptech.glide.p133c;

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
    private final AtomicReference<MultiClassKey> f11259a = new AtomicReference<>();

    /* renamed from: b */
    private final ArrayMap<MultiClassKey, List<Class<?>>> f11260b = new ArrayMap<>();

    @Nullable
    /* renamed from: a */
    public List<Class<?>> m25482a(@NonNull Class<?> cls, @NonNull Class<?> cls2, @NonNull Class<?> cls3) {
        List<Class<?>> list;
        MultiClassKey andSet = this.f11259a.getAndSet(null);
        if (andSet == null) {
            andSet = new MultiClassKey(cls, cls2, cls3);
        } else {
            andSet.m24190a(cls, cls2, cls3);
        }
        synchronized (this.f11260b) {
            list = this.f11260b.get(andSet);
        }
        this.f11259a.set(andSet);
        return list;
    }

    /* renamed from: a */
    public void m25481a(@NonNull Class<?> cls, @NonNull Class<?> cls2, @NonNull Class<?> cls3, @NonNull List<Class<?>> list) {
        synchronized (this.f11260b) {
            this.f11260b.put(new MultiClassKey(cls, cls2, cls3), list);
        }
    }

    /* renamed from: a */
    public void m25483a() {
        synchronized (this.f11260b) {
            this.f11260b.clear();
        }
    }
}
