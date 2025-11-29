package com.bumptech.glide.p291q;

import com.bumptech.glide.load.AbstractC3527m;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.bumptech.glide.q.f */
/* loaded from: classes.dex */
public class C3886f {

    /* renamed from: a */
    private final List<C3887a<?>> f14839a = new ArrayList();

    /* renamed from: com.bumptech.glide.q.f$a */
    /* loaded from: classes.dex */
    private static final class C3887a<T> {

        /* renamed from: a */
        private final Class<T> f14840a;

        /* renamed from: b */
        final AbstractC3527m<T> f14841b;

        C3887a(Class<T> cls, AbstractC3527m<T> abstractC3527m) {
            this.f14840a = cls;
            this.f14841b = abstractC3527m;
        }

        /* renamed from: a */
        boolean mo13598a(Class<?> cls) {
            return this.f14840a.isAssignableFrom(cls);
        }
    }

    /* renamed from: a */
    public synchronized <Z> void mo13595a(Class<Z> cls, AbstractC3527m<Z> abstractC3527m) {
        this.f14839a.add(new C3887a<>(cls, abstractC3527m));
    }

    /* renamed from: b */
    public synchronized <Z> AbstractC3527m<Z> mo13596b(Class<Z> cls) {
        int size = this.f14839a.size();
        for (int i = 0; i < size; i++) {
            C3887a<?> c3887a = this.f14839a.get(i);
            if (c3887a.mo13598a(cls)) {
                return (AbstractC3527m<Z>) c3887a.f14841b;
            }
        }
        return null;
    }

    /* renamed from: c */
    public synchronized <Z> void mo13597c(Class<Z> cls, AbstractC3527m<Z> abstractC3527m) {
        this.f14839a.add(0, new C3887a<>(cls, abstractC3527m));
    }
}
