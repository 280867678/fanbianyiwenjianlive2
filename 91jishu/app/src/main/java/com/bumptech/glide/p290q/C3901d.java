package com.bumptech.glide.p290q;

import com.bumptech.glide.p295t.C3955i;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import p006b.p020d.C0926a;

/* renamed from: com.bumptech.glide.q.d */
/* loaded from: classes.dex */
public class C3901d {

    /* renamed from: a */
    private final AtomicReference<C3955i> f14838a = new AtomicReference<>();

    /* renamed from: b */
    private final C0926a<C3955i, List<Class<?>>> f14839b = new C0926a<>();

    /* renamed from: a */
    public List<Class<?>> m13140a(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        List<Class<?>> list;
        C3955i andSet = this.f14838a.getAndSet(null);
        if (andSet == null) {
            andSet = new C3955i(cls, cls2, cls3);
        } else {
            andSet.m12965a(cls, cls2, cls3);
        }
        synchronized (this.f14839b) {
            list = this.f14839b.get(andSet);
        }
        this.f14838a.set(andSet);
        return list;
    }

    /* renamed from: b */
    public void m13139b(Class<?> cls, Class<?> cls2, Class<?> cls3, List<Class<?>> list) {
        synchronized (this.f14839b) {
            this.f14839b.put(new C3955i(cls, cls2, cls3), list);
        }
    }
}
