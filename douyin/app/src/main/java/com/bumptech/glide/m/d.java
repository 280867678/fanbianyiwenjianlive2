package com.bumptech.glide.m;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import b.b.a;
import com.bumptech.glide.util.j;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: ModelToResourceClassCache.java */
/* loaded from: classes.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    private final AtomicReference<j> f4149a = new AtomicReference<>();

    /* renamed from: b  reason: collision with root package name */
    private final a<j, List<Class<?>>> f4150b = new a<>();

    @Nullable
    public List<Class<?>> a(@NonNull Class<?> cls, @NonNull Class<?> cls2, @NonNull Class<?> cls3) {
        List<Class<?>> list;
        j andSet = this.f4149a.getAndSet(null);
        if (andSet == null) {
            andSet = new j(cls, cls2, cls3);
        } else {
            andSet.a(cls, cls2, cls3);
        }
        synchronized (this.f4150b) {
            list = this.f4150b.get(andSet);
        }
        this.f4149a.set(andSet);
        return list;
    }

    public void a(@NonNull Class<?> cls, @NonNull Class<?> cls2, @NonNull Class<?> cls3, @NonNull List<Class<?>> list) {
        synchronized (this.f4150b) {
            this.f4150b.put(new j(cls, cls2, cls3), list);
        }
    }

    public void a() {
        synchronized (this.f4150b) {
            this.f4150b.clear();
        }
    }
}
