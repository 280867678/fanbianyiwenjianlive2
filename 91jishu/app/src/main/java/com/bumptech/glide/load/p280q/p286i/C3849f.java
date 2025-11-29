package com.bumptech.glide.load.p280q.p286i;

import java.util.ArrayList;
import java.util.List;

/* renamed from: com.bumptech.glide.load.q.i.f */
/* loaded from: classes.dex */
public class C3849f {

    /* renamed from: a */
    private final List<C3850a<?, ?>> f14698a = new ArrayList();

    /* renamed from: com.bumptech.glide.load.q.i.f$a */
    /* loaded from: classes.dex */
    private static final class C3850a<Z, R> {

        /* renamed from: a */
        private final Class<Z> f14699a;

        /* renamed from: b */
        private final Class<R> f14700b;

        /* renamed from: c */
        final AbstractC3848e<Z, R> f14701c;

        C3850a(Class<Z> cls, Class<R> cls2, AbstractC3848e<Z, R> abstractC3848e) {
            this.f14699a = cls;
            this.f14700b = cls2;
            this.f14701c = abstractC3848e;
        }

        /* renamed from: a */
        public boolean m13334a(Class<?> cls, Class<?> cls2) {
            return this.f14699a.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f14700b);
        }
    }

    /* renamed from: a */
    public synchronized <Z, R> AbstractC3848e<Z, R> m13337a(Class<Z> cls, Class<R> cls2) {
        if (cls2.isAssignableFrom(cls)) {
            return C3851g.m13332b();
        }
        for (C3850a<?, ?> c3850a : this.f14698a) {
            if (c3850a.m13334a(cls, cls2)) {
                return (AbstractC3848e<Z, R>) c3850a.f14701c;
            }
        }
        throw new IllegalArgumentException("No transcoder registered to transcode from " + cls + " to " + cls2);
    }

    /* renamed from: b */
    public synchronized <Z, R> List<Class<R>> m13336b(Class<Z> cls, Class<R> cls2) {
        ArrayList arrayList = new ArrayList();
        if (cls2.isAssignableFrom(cls)) {
            arrayList.add(cls2);
            return arrayList;
        }
        for (C3850a<?, ?> c3850a : this.f14698a) {
            if (c3850a.m13334a(cls, cls2)) {
                arrayList.add(cls2);
            }
        }
        return arrayList;
    }

    /* renamed from: c */
    public synchronized <Z, R> void m13335c(Class<Z> cls, Class<R> cls2, AbstractC3848e<Z, R> abstractC3848e) {
        this.f14698a.add(new C3850a<>(cls, cls2, abstractC3848e));
    }
}
