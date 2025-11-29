package com.bumptech.glide.provider;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.Encoder;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class EncoderRegistry {

    /* renamed from: a */
    public final List<Entry<?>> f12154a = new ArrayList();

    /* loaded from: classes.dex */
    private static final class Entry<T> {

        /* renamed from: a */
        public final Class<T> f12155a;

        /* renamed from: b */
        public final Encoder<T> f12156b;

        public Entry(@NonNull Class<T> cls, @NonNull Encoder<T> encoder) {
            this.f12155a = cls;
            this.f12156b = encoder;
        }

        /* renamed from: a */
        public boolean m32292a(@NonNull Class<?> cls) {
            return this.f12155a.isAssignableFrom(cls);
        }
    }

    @Nullable
    /* renamed from: a */
    public synchronized <T> Encoder<T> m32294a(@NonNull Class<T> cls) {
        for (Entry<?> entry : this.f12154a) {
            if (entry.m32292a(cls)) {
                return (Encoder<T>) entry.f12156b;
            }
        }
        return null;
    }

    /* renamed from: a */
    public synchronized <T> void m32293a(@NonNull Class<T> cls, @NonNull Encoder<T> encoder) {
        this.f12154a.add(new Entry<>(cls, encoder));
    }
}
