package com.bumptech.glide.p140c;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.Encoder;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.bumptech.glide.c.a */
/* loaded from: classes.dex */
public class EncoderRegistry {

    /* renamed from: a */
    private final List<C2027a<?>> f12996a = new ArrayList();

    @Nullable
    /* renamed from: a */
    public synchronized <T> Encoder<T> m28626a(@NonNull Class<T> cls) {
        for (C2027a<?> aVar : this.f12996a) {
            if (aVar.m28623a(cls)) {
                return (Encoder<T>) aVar.f12997a;
            }
        }
        return null;
    }

    /* renamed from: a */
    public synchronized <T> void m28625a(@NonNull Class<T> cls, @NonNull Encoder<T> aVar) {
        this.f12996a.add(new C2027a<>(cls, aVar));
    }

    /* renamed from: b */
    public synchronized <T> void m28624b(@NonNull Class<T> cls, @NonNull Encoder<T> aVar) {
        this.f12996a.add(0, new C2027a<>(cls, aVar));
    }

    /* compiled from: EncoderRegistry.java */
    /* renamed from: com.bumptech.glide.c.a$a */
    /* loaded from: classes.dex */
    private static final class C2027a<T> {

        /* renamed from: a */
        final Encoder<T> f12997a;

        /* renamed from: b */
        private final Class<T> f12998b;

        C2027a(@NonNull Class<T> cls, @NonNull Encoder<T> aVar) {
            this.f12998b = cls;
            this.f12997a = aVar;
        }

        /* renamed from: a */
        boolean m28623a(@NonNull Class<?> cls) {
            return this.f12998b.isAssignableFrom(cls);
        }
    }
}
