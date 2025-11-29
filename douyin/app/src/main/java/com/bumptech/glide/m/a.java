package com.bumptech.glide.m;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/* compiled from: EncoderRegistry.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private final List<C0157a<?>> f4142a = new ArrayList();

    /* compiled from: EncoderRegistry.java */
    /* renamed from: com.bumptech.glide.m.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private static final class C0157a<T> {

        /* renamed from: a  reason: collision with root package name */
        private final Class<T> f4143a;

        /* renamed from: b  reason: collision with root package name */
        final com.bumptech.glide.load.a<T> f4144b;

        C0157a(@NonNull Class<T> cls, @NonNull com.bumptech.glide.load.a<T> aVar) {
            this.f4143a = cls;
            this.f4144b = aVar;
        }

        boolean a(@NonNull Class<?> cls) {
            return this.f4143a.isAssignableFrom(cls);
        }
    }

    @Nullable
    public synchronized <T> com.bumptech.glide.load.a<T> a(@NonNull Class<T> cls) {
        for (C0157a<?> aVar : this.f4142a) {
            if (aVar.a(cls)) {
                return (com.bumptech.glide.load.a<T>) aVar.f4144b;
            }
        }
        return null;
    }

    public synchronized <T> void b(@NonNull Class<T> cls, @NonNull com.bumptech.glide.load.a<T> aVar) {
        this.f4142a.add(0, new C0157a<>(cls, aVar));
    }

    public synchronized <T> void a(@NonNull Class<T> cls, @NonNull com.bumptech.glide.load.a<T> aVar) {
        this.f4142a.add(new C0157a<>(cls, aVar));
    }
}
