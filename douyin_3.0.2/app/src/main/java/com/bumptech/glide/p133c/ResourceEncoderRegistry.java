package com.bumptech.glide.p133c;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.ResourceEncoder;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.bumptech.glide.c.f */
/* loaded from: classes.dex */
public class ResourceEncoderRegistry {

    /* renamed from: a */
    private final List<C1745a<?>> f11266a = new ArrayList();

    /* renamed from: a */
    public synchronized <Z> void m25472a(@NonNull Class<Z> cls, @NonNull ResourceEncoder<Z> hVar) {
        this.f11266a.add(new C1745a<>(cls, hVar));
    }

    /* renamed from: b */
    public synchronized <Z> void m25471b(@NonNull Class<Z> cls, @NonNull ResourceEncoder<Z> hVar) {
        this.f11266a.add(0, new C1745a<>(cls, hVar));
    }

    @Nullable
    /* renamed from: a */
    public synchronized <Z> ResourceEncoder<Z> m25473a(@NonNull Class<Z> cls) {
        int size = this.f11266a.size();
        for (int i = 0; i < size; i++) {
            C1745a<?> aVar = this.f11266a.get(i);
            if (aVar.m25470a(cls)) {
                return (ResourceEncoder<Z>) aVar.f11267a;
            }
        }
        return null;
    }

    /* compiled from: ResourceEncoderRegistry.java */
    /* renamed from: com.bumptech.glide.c.f$a */
    /* loaded from: classes.dex */
    private static final class C1745a<T> {

        /* renamed from: a */
        final ResourceEncoder<T> f11267a;

        /* renamed from: b */
        private final Class<T> f11268b;

        C1745a(@NonNull Class<T> cls, @NonNull ResourceEncoder<T> hVar) {
            this.f11268b = cls;
            this.f11267a = hVar;
        }

        /* renamed from: a */
        boolean m25470a(@NonNull Class<?> cls) {
            return this.f11268b.isAssignableFrom(cls);
        }
    }
}
