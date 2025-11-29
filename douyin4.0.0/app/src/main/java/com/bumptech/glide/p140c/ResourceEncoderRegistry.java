package com.bumptech.glide.p140c;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.ResourceEncoder;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.bumptech.glide.c.f */
/* loaded from: classes.dex */
public class ResourceEncoderRegistry {

    /* renamed from: a */
    private final List<C2029a<?>> f13010a = new ArrayList();

    /* renamed from: a */
    public synchronized <Z> void m28605a(@NonNull Class<Z> cls, @NonNull ResourceEncoder<Z> hVar) {
        this.f13010a.add(new C2029a<>(cls, hVar));
    }

    /* renamed from: b */
    public synchronized <Z> void m28604b(@NonNull Class<Z> cls, @NonNull ResourceEncoder<Z> hVar) {
        this.f13010a.add(0, new C2029a<>(cls, hVar));
    }

    @Nullable
    /* renamed from: a */
    public synchronized <Z> ResourceEncoder<Z> m28606a(@NonNull Class<Z> cls) {
        int size = this.f13010a.size();
        for (int i = 0; i < size; i++) {
            C2029a<?> aVar = this.f13010a.get(i);
            if (aVar.m28603a(cls)) {
                return (ResourceEncoder<Z>) aVar.f13011a;
            }
        }
        return null;
    }

    /* compiled from: ResourceEncoderRegistry.java */
    /* renamed from: com.bumptech.glide.c.f$a */
    /* loaded from: classes.dex */
    private static final class C2029a<T> {

        /* renamed from: a */
        final ResourceEncoder<T> f13011a;

        /* renamed from: b */
        private final Class<T> f13012b;

        C2029a(@NonNull Class<T> cls, @NonNull ResourceEncoder<T> hVar) {
            this.f13012b = cls;
            this.f13011a = hVar;
        }

        /* renamed from: a */
        boolean m28603a(@NonNull Class<?> cls) {
            return this.f13012b.isAssignableFrom(cls);
        }
    }
}
