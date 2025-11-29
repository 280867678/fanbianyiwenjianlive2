package com.bumptech.glide.p295q;

import com.bumptech.glide.p300t.C4028i;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import p006b.p020d.C0934a;

/* renamed from: com.bumptech.glide.q.d */
/* loaded from: classes.dex */
public class C3974d {

    /* renamed from: a */
    private final AtomicReference<C4028i> f15011a = new AtomicReference<>();

    /* renamed from: b */
    private final C0934a<C4028i, List<Class<?>>> f15012b = new C0934a<>();

    /* renamed from: a */
    public List<Class<?>> m14051a(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        List<Class<?>> list;
        C4028i andSet = this.f15011a.getAndSet(null);
        if (andSet == null) {
            andSet = new C4028i(cls, cls2, cls3);
        } else {
            andSet.m13876a(cls, cls2, cls3);
        }
        synchronized (this.f15012b) {
            list = this.f15012b.get(andSet);
        }
        this.f15011a.set(andSet);
        return list;
    }

    /* renamed from: b */
    public void m14050b(Class<?> cls, Class<?> cls2, Class<?> cls3, List<Class<?>> list) {
        synchronized (this.f15012b) {
            this.f15012b.put(new C4028i(cls, cls2, cls3), list);
        }
    }
}
