package com.bumptech.glide.load.data;

import com.bumptech.glide.load.data.AbstractC3578e;
import com.bumptech.glide.p300t.C4029j;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: com.bumptech.glide.load.data.f */
/* loaded from: classes.dex */
public class C3580f {

    /* renamed from: a */
    private static final AbstractC3578e.AbstractC3579a<?> f14217a = new C3581a();

    /* renamed from: b */
    private final Map<Class<?>, AbstractC3578e.AbstractC3579a<?>> f14218b = new HashMap();

    /* renamed from: com.bumptech.glide.load.data.f$a */
    /* loaded from: classes.dex */
    class C3581a implements AbstractC3578e.AbstractC3579a<Object> {
        C3581a() {
        }

        @Override // com.bumptech.glide.load.data.AbstractC3578e.AbstractC3579a
        /* renamed from: a */
        public Class<Object> mo14330a() {
            throw new UnsupportedOperationException("Not implemented");
        }

        @Override // com.bumptech.glide.load.data.AbstractC3578e.AbstractC3579a
        /* renamed from: b */
        public AbstractC3578e<Object> mo14329b(Object obj) {
            return new C3582b(obj);
        }
    }

    /* renamed from: com.bumptech.glide.load.data.f$b */
    /* loaded from: classes.dex */
    private static final class C3582b implements AbstractC3578e<Object> {

        /* renamed from: a */
        private final Object f14219a;

        C3582b(Object obj) {
            this.f14219a = obj;
        }

        @Override // com.bumptech.glide.load.data.AbstractC3578e
        /* renamed from: a */
        public Object mo14333a() {
            return this.f14219a;
        }

        @Override // com.bumptech.glide.load.data.AbstractC3578e
        /* renamed from: b */
        public void mo14332b() {
        }
    }

    /* renamed from: a */
    public synchronized <T> AbstractC3578e<T> m14896a(T t) {
        AbstractC3578e.AbstractC3579a<?> abstractC3579a;
        C4029j.m13872d(t);
        abstractC3579a = this.f14218b.get(t.getClass());
        if (abstractC3579a == null) {
            Iterator<AbstractC3578e.AbstractC3579a<?>> it = this.f14218b.values().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                AbstractC3578e.AbstractC3579a<?> next = it.next();
                if (next.mo14330a().isAssignableFrom(t.getClass())) {
                    abstractC3579a = next;
                    break;
                }
            }
        }
        if (abstractC3579a == null) {
            abstractC3579a = f14217a;
        }
        return (AbstractC3578e<T>) abstractC3579a.mo14329b(t);
    }

    /* renamed from: b */
    public synchronized void m14895b(AbstractC3578e.AbstractC3579a<?> abstractC3579a) {
        this.f14218b.put(abstractC3579a.mo14330a(), abstractC3579a);
    }
}
