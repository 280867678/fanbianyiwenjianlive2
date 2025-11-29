package com.bumptech.glide.m;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.h;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ResourceEncoderRegistry.java */
/* loaded from: classes.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    private final List<a<?>> f4156a = new ArrayList();

    /* compiled from: ResourceEncoderRegistry.java */
    /* loaded from: classes.dex */
    private static final class a<T> {

        /* renamed from: a  reason: collision with root package name */
        private final Class<T> f4157a;

        /* renamed from: b  reason: collision with root package name */
        final h<T> f4158b;

        a(@NonNull Class<T> cls, @NonNull h<T> hVar) {
            this.f4157a = cls;
            this.f4158b = hVar;
        }

        boolean a(@NonNull Class<?> cls) {
            return this.f4157a.isAssignableFrom(cls);
        }
    }

    public synchronized <Z> void a(@NonNull Class<Z> cls, @NonNull h<Z> hVar) {
        this.f4156a.add(new a<>(cls, hVar));
    }

    public synchronized <Z> void b(@NonNull Class<Z> cls, @NonNull h<Z> hVar) {
        this.f4156a.add(0, new a<>(cls, hVar));
    }

    @Nullable
    public synchronized <Z> h<Z> a(@NonNull Class<Z> cls) {
        int size = this.f4156a.size();
        for (int i = 0; i < size; i++) {
            a<?> aVar = this.f4156a.get(i);
            if (aVar.a(cls)) {
                return (h<Z>) aVar.f4158b;
            }
        }
        return null;
    }
}
