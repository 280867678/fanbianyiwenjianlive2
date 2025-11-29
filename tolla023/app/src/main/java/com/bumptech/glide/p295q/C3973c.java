package com.bumptech.glide.p295q;

import com.bumptech.glide.load.p279o.C3698i;
import com.bumptech.glide.load.p279o.C3728t;
import com.bumptech.glide.load.p285q.p291i.C3924g;
import com.bumptech.glide.p300t.C4028i;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;
import p006b.p020d.C0934a;

/* renamed from: com.bumptech.glide.q.c */
/* loaded from: classes.dex */
public class C3973c {

    /* renamed from: a */
    private static final C3728t<?, ?, ?> f15008a = new C3728t<>(Object.class, Object.class, Object.class, Collections.singletonList(new C3698i(Object.class, Object.class, Object.class, Collections.emptyList(), new C3924g(), null)), null);

    /* renamed from: b */
    private final C0934a<C4028i, C3728t<?, ?, ?>> f15009b = new C0934a<>();

    /* renamed from: c */
    private final AtomicReference<C4028i> f15010c = new AtomicReference<>();

    /* renamed from: b */
    private C4028i m14054b(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        C4028i andSet = this.f15010c.getAndSet(null);
        if (andSet == null) {
            andSet = new C4028i();
        }
        andSet.m13876a(cls, cls2, cls3);
        return andSet;
    }

    /* renamed from: a */
    public <Data, TResource, Transcode> C3728t<Data, TResource, Transcode> m14055a(Class<Data> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        C3728t<Data, TResource, Transcode> c3728t;
        C4028i m14054b = m14054b(cls, cls2, cls3);
        synchronized (this.f15009b) {
            c3728t = (C3728t<Data, TResource, Transcode>) this.f15009b.get(m14054b);
        }
        this.f15010c.set(m14054b);
        return c3728t;
    }

    /* renamed from: c */
    public boolean m14053c(C3728t<?, ?, ?> c3728t) {
        return f15008a.equals(c3728t);
    }

    /* renamed from: d */
    public void m14052d(Class<?> cls, Class<?> cls2, Class<?> cls3, C3728t<?, ?, ?> c3728t) {
        synchronized (this.f15009b) {
            C0934a<C4028i, C3728t<?, ?, ?>> c0934a = this.f15009b;
            C4028i c4028i = new C4028i(cls, cls2, cls3);
            if (c3728t == null) {
                c3728t = f15008a;
            }
            c0934a.put(c4028i, c3728t);
        }
    }
}
