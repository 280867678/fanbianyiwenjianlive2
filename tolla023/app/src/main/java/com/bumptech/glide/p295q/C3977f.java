package com.bumptech.glide.p295q;

import com.bumptech.glide.load.AbstractC3618m;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.bumptech.glide.q.f */
/* loaded from: classes.dex */
public class C3977f {

    /* renamed from: a */
    private final List<C3978a<?>> f15018a = new ArrayList();

    /* renamed from: com.bumptech.glide.q.f$a */
    /* loaded from: classes.dex */
    private static final class C3978a<T> {

        /* renamed from: a */
        private final Class<T> f15019a;

        /* renamed from: b */
        final AbstractC3618m<T> f15020b;

        C3978a(Class<T> cls, AbstractC3618m<T> abstractC3618m) {
            this.f15019a = cls;
            this.f15020b = abstractC3618m;
        }

        /* renamed from: a */
        boolean m14039a(Class<?> cls) {
            return this.f15019a.isAssignableFrom(cls);
        }
    }

    /* renamed from: a */
    public synchronized <Z> void m14042a(Class<Z> cls, AbstractC3618m<Z> abstractC3618m) {
        this.f15018a.add(new C3978a<>(cls, abstractC3618m));
    }

    /* renamed from: b */
    public synchronized <Z> AbstractC3618m<Z> m14041b(Class<Z> cls) {
        int size = this.f15018a.size();
        for (int i = 0; i < size; i++) {
            C3978a<?> c3978a = this.f15018a.get(i);
            if (c3978a.m14039a(cls)) {
                return (AbstractC3618m<Z>) c3978a.f15020b;
            }
        }
        return null;
    }

    /* renamed from: c */
    public synchronized <Z> void m14040c(Class<Z> cls, AbstractC3618m<Z> abstractC3618m) {
        this.f15018a.add(0, new C3978a<>(cls, abstractC3618m));
    }
}
