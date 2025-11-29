package com.bumptech.glide.p236d;

import android.support.p025v4.p033f.ArrayMap;
import com.bumptech.glide.p241g.MultiClassKey;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.bumptech.glide.d.d */
/* loaded from: classes.dex */
public class ModelToResourceClassCache {

    /* renamed from: a */
    private final AtomicReference<MultiClassKey> f13490a = new AtomicReference<>();

    /* renamed from: b */
    private final ArrayMap<MultiClassKey, List<Class<?>>> f13491b = new ArrayMap<>();

    /* renamed from: a */
    public List<Class<?>> m11441a(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        List<Class<?>> list;
        MultiClassKey andSet = this.f13490a.getAndSet(null);
        if (andSet == null) {
            andSet = new MultiClassKey(cls, cls2, cls3);
        } else {
            andSet.m11215a(cls, cls2, cls3);
        }
        synchronized (this.f13491b) {
            list = this.f13491b.get(andSet);
        }
        this.f13490a.set(andSet);
        return list;
    }

    /* renamed from: a */
    public void m11440a(Class<?> cls, Class<?> cls2, Class<?> cls3, List<Class<?>> list) {
        synchronized (this.f13491b) {
            this.f13491b.put(new MultiClassKey(cls, cls2, cls3), list);
        }
    }
}
