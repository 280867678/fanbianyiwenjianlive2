package com.bumptech.glide.p291q;

import com.bumptech.glide.p296t.C3937i;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import p006b.p020d.C0908a;

/* renamed from: com.bumptech.glide.q.d */
/* loaded from: classes.dex */
public class C3883d {

    /* renamed from: a */
    private final AtomicReference<C3937i> f14832a = new AtomicReference<>();

    /* renamed from: b */
    private final C0908a<C3937i, List<Class<?>>> f14833b = new C0908a<>();

    /* renamed from: a */
    public List<Class<?>> mo13587a(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        List<Class<?>> list;
        C3937i andSet = this.f14832a.getAndSet(null);
        if (andSet == null) {
            andSet = new C3937i(cls, cls2, cls3);
        } else {
            andSet.mo13738a(cls, cls2, cls3);
        }
        synchronized (this.f14833b) {
            list = this.f14833b.get(andSet);
        }
        this.f14832a.set(andSet);
        return list;
    }

    /* renamed from: b */
    public void mo13588b(Class<?> cls, Class<?> cls2, Class<?> cls3, List<Class<?>> list) {
        synchronized (this.f14833b) {
            this.f14833b.put(new C3937i(cls, cls2, cls3), list);
        }
    }
}
