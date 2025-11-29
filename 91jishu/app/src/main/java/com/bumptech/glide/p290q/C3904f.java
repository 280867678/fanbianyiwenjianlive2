package com.bumptech.glide.p290q;

import com.bumptech.glide.load.AbstractC3545m;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.bumptech.glide.q.f */
/* loaded from: classes.dex */
public class C3904f {

    /* renamed from: a */
    private final List<C3905a<?>> f14845a = new ArrayList();

    /* renamed from: com.bumptech.glide.q.f$a */
    /* loaded from: classes.dex */
    private static final class C3905a<T> {

        /* renamed from: a */
        private final Class<T> f14846a;

        /* renamed from: b */
        final AbstractC3545m<T> f14847b;

        C3905a(Class<T> cls, AbstractC3545m<T> abstractC3545m) {
            this.f14846a = cls;
            this.f14847b = abstractC3545m;
        }

        /* renamed from: a */
        boolean m13128a(Class<?> cls) {
            return this.f14846a.isAssignableFrom(cls);
        }
    }

    /* renamed from: a */
    public synchronized <Z> void m13131a(Class<Z> cls, AbstractC3545m<Z> abstractC3545m) {
        this.f14845a.add(new C3905a<>(cls, abstractC3545m));
    }

    /* renamed from: b */
    public synchronized <Z> AbstractC3545m<Z> m13130b(Class<Z> cls) {
        int size = this.f14845a.size();
        for (int i = 0; i < size; i++) {
            C3905a<?> c3905a = this.f14845a.get(i);
            if (c3905a.m13128a(cls)) {
                return (AbstractC3545m<Z>) c3905a.f14847b;
            }
        }
        return null;
    }

    /* renamed from: c */
    public synchronized <Z> void m13129c(Class<Z> cls, AbstractC3545m<Z> abstractC3545m) {
        this.f14845a.add(0, new C3905a<>(cls, abstractC3545m));
    }
}
