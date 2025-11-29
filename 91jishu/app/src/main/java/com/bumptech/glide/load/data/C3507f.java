package com.bumptech.glide.load.data;

import com.bumptech.glide.load.data.AbstractC3505e;
import com.bumptech.glide.p295t.C3956j;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: com.bumptech.glide.load.data.f */
/* loaded from: classes.dex */
public class C3507f {

    /* renamed from: a */
    private static final AbstractC3505e.AbstractC3506a<?> f14044a = new C3508a();

    /* renamed from: b */
    private final Map<Class<?>, AbstractC3505e.AbstractC3506a<?>> f14045b = new HashMap();

    /* renamed from: com.bumptech.glide.load.data.f$a */
    /* loaded from: classes.dex */
    class C3508a implements AbstractC3505e.AbstractC3506a<Object> {
        C3508a() {
        }

        @Override // com.bumptech.glide.load.data.AbstractC3505e.AbstractC3506a
        /* renamed from: a */
        public Class<Object> mo13419a() {
            throw new UnsupportedOperationException("Not implemented");
        }

        @Override // com.bumptech.glide.load.data.AbstractC3505e.AbstractC3506a
        /* renamed from: b */
        public AbstractC3505e<Object> mo13418b(Object obj) {
            return new C3509b(obj);
        }
    }

    /* renamed from: com.bumptech.glide.load.data.f$b */
    /* loaded from: classes.dex */
    private static final class C3509b implements AbstractC3505e<Object> {

        /* renamed from: a */
        private final Object f14046a;

        C3509b(Object obj) {
            this.f14046a = obj;
        }

        @Override // com.bumptech.glide.load.data.AbstractC3505e
        /* renamed from: a */
        public Object mo13422a() {
            return this.f14046a;
        }

        @Override // com.bumptech.glide.load.data.AbstractC3505e
        /* renamed from: b */
        public void mo13421b() {
        }
    }

    /* renamed from: a */
    public synchronized <T> AbstractC3505e<T> m13985a(T t) {
        AbstractC3505e.AbstractC3506a<?> abstractC3506a;
        C3956j.m12961d(t);
        abstractC3506a = this.f14045b.get(t.getClass());
        if (abstractC3506a == null) {
            Iterator<AbstractC3505e.AbstractC3506a<?>> it = this.f14045b.values().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                AbstractC3505e.AbstractC3506a<?> next = it.next();
                if (next.mo13419a().isAssignableFrom(t.getClass())) {
                    abstractC3506a = next;
                    break;
                }
            }
        }
        if (abstractC3506a == null) {
            abstractC3506a = f14044a;
        }
        return (AbstractC3505e<T>) abstractC3506a.mo13418b(t);
    }

    /* renamed from: b */
    public synchronized void m13984b(AbstractC3505e.AbstractC3506a<?> abstractC3506a) {
        this.f14045b.put(abstractC3506a.mo13419a(), abstractC3506a);
    }
}
