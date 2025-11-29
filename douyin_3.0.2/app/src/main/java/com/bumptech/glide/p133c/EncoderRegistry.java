package com.bumptech.glide.p133c;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.Encoder;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.bumptech.glide.c.a */
/* loaded from: classes.dex */
public class EncoderRegistry {

    /* renamed from: a */
    private final List<C1743a<?>> f11252a = new ArrayList();

    @Nullable
    /* renamed from: a */
    public synchronized <T> Encoder<T> m25493a(@NonNull Class<T> cls) {
        for (C1743a<?> aVar : this.f11252a) {
            if (aVar.m25490a(cls)) {
                return (Encoder<T>) aVar.f11253a;
            }
        }
        return null;
    }

    /* renamed from: a */
    public synchronized <T> void m25492a(@NonNull Class<T> cls, @NonNull Encoder<T> aVar) {
        this.f11252a.add(new C1743a<>(cls, aVar));
    }

    /* renamed from: b */
    public synchronized <T> void m25491b(@NonNull Class<T> cls, @NonNull Encoder<T> aVar) {
        this.f11252a.add(0, new C1743a<>(cls, aVar));
    }

    /* compiled from: EncoderRegistry.java */
    /* renamed from: com.bumptech.glide.c.a$a */
    /* loaded from: classes.dex */
    private static final class C1743a<T> {

        /* renamed from: a */
        final Encoder<T> f11253a;

        /* renamed from: b */
        private final Class<T> f11254b;

        C1743a(@NonNull Class<T> cls, @NonNull Encoder<T> aVar) {
            this.f11254b = cls;
            this.f11253a = aVar;
        }

        /* renamed from: a */
        boolean m25490a(@NonNull Class<?> cls) {
            return this.f11254b.isAssignableFrom(cls);
        }
    }
}
