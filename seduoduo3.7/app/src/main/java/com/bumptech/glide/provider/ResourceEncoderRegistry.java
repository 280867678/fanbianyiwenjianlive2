package com.bumptech.glide.provider;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.ResourceEncoder;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class ResourceEncoderRegistry {

    /* renamed from: a */
    public final List<Entry<?>> f12168a = new ArrayList();

    /* loaded from: classes.dex */
    private static final class Entry<T> {

        /* renamed from: a */
        public final Class<T> f12169a;

        /* renamed from: b */
        public final ResourceEncoder<T> f12170b;

        public Entry(@NonNull Class<T> cls, @NonNull ResourceEncoder<T> resourceEncoder) {
            this.f12169a = cls;
            this.f12170b = resourceEncoder;
        }

        /* renamed from: a */
        public boolean m32275a(@NonNull Class<?> cls) {
            return this.f12169a.isAssignableFrom(cls);
        }
    }

    /* renamed from: a */
    public synchronized <Z> void m32276a(@NonNull Class<Z> cls, @NonNull ResourceEncoder<Z> resourceEncoder) {
        this.f12168a.add(new Entry<>(cls, resourceEncoder));
    }

    @Nullable
    /* renamed from: a */
    public synchronized <Z> ResourceEncoder<Z> m32277a(@NonNull Class<Z> cls) {
        int size = this.f12168a.size();
        for (int i = 0; i < size; i++) {
            Entry<?> entry = this.f12168a.get(i);
            if (entry.m32275a(cls)) {
                return (ResourceEncoder<Z>) entry.f12170b;
            }
        }
        return null;
    }
}
