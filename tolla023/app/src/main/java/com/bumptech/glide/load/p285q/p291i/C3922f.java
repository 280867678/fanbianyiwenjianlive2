package com.bumptech.glide.load.p285q.p291i;

import java.util.ArrayList;
import java.util.List;

/* renamed from: com.bumptech.glide.load.q.i.f */
/* loaded from: classes.dex */
public class C3922f {

    /* renamed from: a */
    private final List<C3923a<?, ?>> f14871a = new ArrayList();

    /* renamed from: com.bumptech.glide.load.q.i.f$a */
    /* loaded from: classes.dex */
    private static final class C3923a<Z, R> {

        /* renamed from: a */
        private final Class<Z> f14872a;

        /* renamed from: b */
        private final Class<R> f14873b;

        /* renamed from: c */
        final AbstractC3921e<Z, R> f14874c;

        C3923a(Class<Z> cls, Class<R> cls2, AbstractC3921e<Z, R> abstractC3921e) {
            this.f14872a = cls;
            this.f14873b = cls2;
            this.f14874c = abstractC3921e;
        }

        /* renamed from: a */
        public boolean m14245a(Class<?> cls, Class<?> cls2) {
            return this.f14872a.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f14873b);
        }
    }

    /* renamed from: a */
    public synchronized <Z, R> AbstractC3921e<Z, R> m14248a(Class<Z> cls, Class<R> cls2) {
        if (cls2.isAssignableFrom(cls)) {
            return C3924g.m14243b();
        }
        for (C3923a<?, ?> c3923a : this.f14871a) {
            if (c3923a.m14245a(cls, cls2)) {
                return (AbstractC3921e<Z, R>) c3923a.f14874c;
            }
        }
        throw new IllegalArgumentException("No transcoder registered to transcode from " + cls + " to " + cls2);
    }

    /* renamed from: b */
    public synchronized <Z, R> List<Class<R>> m14247b(Class<Z> cls, Class<R> cls2) {
        ArrayList arrayList = new ArrayList();
        if (cls2.isAssignableFrom(cls)) {
            arrayList.add(cls2);
            return arrayList;
        }
        for (C3923a<?, ?> c3923a : this.f14871a) {
            if (c3923a.m14245a(cls, cls2)) {
                arrayList.add(cls2);
            }
        }
        return arrayList;
    }

    /* renamed from: c */
    public synchronized <Z, R> void m14246c(Class<Z> cls, Class<R> cls2, AbstractC3921e<Z, R> abstractC3921e) {
        this.f14871a.add(new C3923a<>(cls, cls2, abstractC3921e));
    }
}
