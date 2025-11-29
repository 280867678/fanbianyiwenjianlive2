package com.bumptech.glide.p291q;

import com.bumptech.glide.load.AbstractC3480d;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.bumptech.glide.q.a */
/* loaded from: classes.dex */
public class C3879a {

    /* renamed from: a */
    private final List<C3880a<?>> f14825a = new ArrayList();

    /* renamed from: com.bumptech.glide.q.a$a */
    /* loaded from: classes.dex */
    private static final class C3880a<T> {

        /* renamed from: a */
        private final Class<T> f14826a;

        /* renamed from: b */
        final AbstractC3480d<T> f14827b;

        C3880a(Class<T> cls, AbstractC3480d<T> abstractC3480d) {
            this.f14826a = cls;
            this.f14827b = abstractC3480d;
        }

        /* renamed from: a */
        boolean mo13581a(Class<?> cls) {
            return this.f14826a.isAssignableFrom(cls);
        }
    }

    /* renamed from: a */
    public synchronized <T> void mo13579a(Class<T> cls, AbstractC3480d<T> abstractC3480d) {
        this.f14825a.add(new C3880a<>(cls, abstractC3480d));
    }

    /* renamed from: b */
    public synchronized <T> AbstractC3480d<T> mo13580b(Class<T> cls) {
        for (C3880a<?> c3880a : this.f14825a) {
            if (c3880a.mo13581a(cls)) {
                return (AbstractC3480d<T>) c3880a.f14827b;
            }
        }
        return null;
    }
}
