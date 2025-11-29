package com.bumptech.glide.p291q;

import com.bumptech.glide.load.p275o.C3607i;
import com.bumptech.glide.load.p275o.C3637t;
import com.bumptech.glide.load.p281q.p287i.C3833g;
import com.bumptech.glide.p296t.C3937i;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;
import p006b.p020d.C0908a;

/* renamed from: com.bumptech.glide.q.c */
/* loaded from: classes.dex */
public class C3882c {

    /* renamed from: a */
    private static final C3637t<?, ?, ?> f14829a = new C3637t<>(Object.class, Object.class, Object.class, Collections.singletonList(new C3607i(Object.class, Object.class, Object.class, Collections.emptyList(), new C3833g(), null)), null);

    /* renamed from: b */
    private final C0908a<C3937i, C3637t<?, ?, ?>> f14830b = new C0908a<>();

    /* renamed from: c */
    private final AtomicReference<C3937i> f14831c = new AtomicReference<>();

    /* renamed from: b */
    private C3937i m17171b(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        C3937i andSet = this.f14831c.getAndSet(null);
        if (andSet == null) {
            andSet = new C3937i();
        }
        andSet.mo13738a(cls, cls2, cls3);
        return andSet;
    }

    /* renamed from: a */
    public <Data, TResource, Transcode> C3637t<Data, TResource, Transcode> mo13584a(Class<Data> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        C3637t<Data, TResource, Transcode> c3637t;
        C3937i m17171b = m17171b(cls, cls2, cls3);
        synchronized (this.f14830b) {
            c3637t = (C3637t<Data, TResource, Transcode>) this.f14830b.get(m17171b);
        }
        this.f14831c.set(m17171b);
        return c3637t;
    }

    /* renamed from: c */
    public boolean mo13585c(C3637t<?, ?, ?> c3637t) {
        return f14829a.equals(c3637t);
    }

    /* renamed from: d */
    public void mo13586d(Class<?> cls, Class<?> cls2, Class<?> cls3, C3637t<?, ?, ?> c3637t) {
        synchronized (this.f14830b) {
            C0908a<C3937i, C3637t<?, ?, ?>> c0908a = this.f14830b;
            C3937i c3937i = new C3937i(cls, cls2, cls3);
            if (c3637t == null) {
                c3637t = f14829a;
            }
            c0908a.put(c3937i, c3637t);
        }
    }
}
