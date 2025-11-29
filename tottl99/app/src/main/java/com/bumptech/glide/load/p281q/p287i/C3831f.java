package com.bumptech.glide.load.p281q.p287i;

import java.util.ArrayList;
import java.util.List;

/* renamed from: com.bumptech.glide.load.q.i.f */
/* loaded from: classes.dex */
public class C3831f {

    /* renamed from: a */
    private final List<C3832a<?, ?>> f14692a = new ArrayList();

    /* renamed from: com.bumptech.glide.load.q.i.f$a */
    /* loaded from: classes.dex */
    private static final class C3832a<Z, R> {

        /* renamed from: a */
        private final Class<Z> f14693a;

        /* renamed from: b */
        private final Class<R> f14694b;

        /* renamed from: c */
        final AbstractC3830e<Z, R> f14695c;

        C3832a(Class<Z> cls, Class<R> cls2, AbstractC3830e<Z, R> abstractC3830e) {
            this.f14693a = cls;
            this.f14694b = cls2;
            this.f14695c = abstractC3830e;
        }

        /* renamed from: a */
        public boolean mo13489a(Class<?> cls, Class<?> cls2) {
            return this.f14693a.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f14694b);
        }
    }

    /* renamed from: a */
    public synchronized <Z, R> AbstractC3830e<Z, R> mo13486a(Class<Z> cls, Class<R> cls2) {
        if (cls2.isAssignableFrom(cls)) {
            return C3833g.m16950b();
        }
        for (C3832a<?, ?> c3832a : this.f14692a) {
            if (c3832a.mo13489a(cls, cls2)) {
                return (AbstractC3830e<Z, R>) c3832a.f14695c;
            }
        }
        throw new IllegalArgumentException("No transcoder registered to transcode from " + cls + " to " + cls2);
    }

    /* renamed from: b */
    public synchronized <Z, R> List<Class<R>> mo13487b(Class<Z> cls, Class<R> cls2) {
        ArrayList arrayList = new ArrayList();
        if (cls2.isAssignableFrom(cls)) {
            arrayList.add(cls2);
            return arrayList;
        }
        for (C3832a<?, ?> c3832a : this.f14692a) {
            if (c3832a.mo13489a(cls, cls2)) {
                arrayList.add(cls2);
            }
        }
        return arrayList;
    }

    /* renamed from: c */
    public synchronized <Z, R> void mo13488c(Class<Z> cls, Class<R> cls2, AbstractC3830e<Z, R> abstractC3830e) {
        this.f14692a.add(new C3832a<>(cls, cls2, abstractC3830e));
    }
}
