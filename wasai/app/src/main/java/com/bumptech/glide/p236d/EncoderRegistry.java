package com.bumptech.glide.p236d;

import com.bumptech.glide.load.Encoder;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.bumptech.glide.d.a */
/* loaded from: classes.dex */
public class EncoderRegistry {

    /* renamed from: a */
    private final List<C2698a<?>> f13483a = new ArrayList();

    /* renamed from: a */
    public synchronized <T> Encoder<T> m11450a(Class<T> cls) {
        for (C2698a<?> aVar : this.f13483a) {
            if (aVar.m11448a(cls)) {
                return (Encoder<T>) aVar.f13484a;
            }
        }
        return null;
    }

    /* renamed from: a */
    public synchronized <T> void m11449a(Class<T> cls, Encoder<T> dVar) {
        this.f13483a.add(new C2698a<>(cls, dVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: EncoderRegistry.java */
    /* renamed from: com.bumptech.glide.d.a$a */
    /* loaded from: classes.dex */
    public static final class C2698a<T> {

        /* renamed from: a */
        final Encoder<T> f13484a;

        /* renamed from: b */
        private final Class<T> f13485b;

        C2698a(Class<T> cls, Encoder<T> dVar) {
            this.f13485b = cls;
            this.f13484a = dVar;
        }

        /* renamed from: a */
        boolean m11448a(Class<?> cls) {
            return this.f13485b.isAssignableFrom(cls);
        }
    }
}
