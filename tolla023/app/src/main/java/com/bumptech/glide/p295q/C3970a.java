package com.bumptech.glide.p295q;

import com.bumptech.glide.load.AbstractC3571d;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.bumptech.glide.q.a */
/* loaded from: classes.dex */
public class C3970a {

    /* renamed from: a */
    private final List<C3971a<?>> f15004a = new ArrayList();

    /* renamed from: com.bumptech.glide.q.a$a */
    /* loaded from: classes.dex */
    private static final class C3971a<T> {

        /* renamed from: a */
        private final Class<T> f15005a;

        /* renamed from: b */
        final AbstractC3571d<T> f15006b;

        C3971a(Class<T> cls, AbstractC3571d<T> abstractC3571d) {
            this.f15005a = cls;
            this.f15006b = abstractC3571d;
        }

        /* renamed from: a */
        boolean m14058a(Class<?> cls) {
            return this.f15005a.isAssignableFrom(cls);
        }
    }

    /* renamed from: a */
    public synchronized <T> void m14060a(Class<T> cls, AbstractC3571d<T> abstractC3571d) {
        this.f15004a.add(new C3971a<>(cls, abstractC3571d));
    }

    /* renamed from: b */
    public synchronized <T> AbstractC3571d<T> m14059b(Class<T> cls) {
        for (C3971a<?> c3971a : this.f15004a) {
            if (c3971a.m14058a(cls)) {
                return (AbstractC3571d<T>) c3971a.f15006b;
            }
        }
        return null;
    }
}
