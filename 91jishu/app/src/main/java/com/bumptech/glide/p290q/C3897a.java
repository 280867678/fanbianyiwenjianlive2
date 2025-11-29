package com.bumptech.glide.p290q;

import com.bumptech.glide.load.AbstractC3498d;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.bumptech.glide.q.a */
/* loaded from: classes.dex */
public class C3897a {

    /* renamed from: a */
    private final List<C3898a<?>> f14831a = new ArrayList();

    /* renamed from: com.bumptech.glide.q.a$a */
    /* loaded from: classes.dex */
    private static final class C3898a<T> {

        /* renamed from: a */
        private final Class<T> f14832a;

        /* renamed from: b */
        final AbstractC3498d<T> f14833b;

        C3898a(Class<T> cls, AbstractC3498d<T> abstractC3498d) {
            this.f14832a = cls;
            this.f14833b = abstractC3498d;
        }

        /* renamed from: a */
        boolean m13147a(Class<?> cls) {
            return this.f14832a.isAssignableFrom(cls);
        }
    }

    /* renamed from: a */
    public synchronized <T> void m13149a(Class<T> cls, AbstractC3498d<T> abstractC3498d) {
        this.f14831a.add(new C3898a<>(cls, abstractC3498d));
    }

    /* renamed from: b */
    public synchronized <T> AbstractC3498d<T> m13148b(Class<T> cls) {
        for (C3898a<?> c3898a : this.f14831a) {
            if (c3898a.m13147a(cls)) {
                return (AbstractC3498d<T>) c3898a.f14833b;
            }
        }
        return null;
    }
}
