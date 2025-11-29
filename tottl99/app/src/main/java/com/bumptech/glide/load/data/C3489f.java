package com.bumptech.glide.load.data;

import com.bumptech.glide.load.data.AbstractC3487e;
import com.bumptech.glide.p296t.C3938j;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: com.bumptech.glide.load.data.f */
/* loaded from: classes.dex */
public class C3489f {

    /* renamed from: a */
    private static final AbstractC3487e.AbstractC3488a<?> f14038a = new C3490a();

    /* renamed from: b */
    private final Map<Class<?>, AbstractC3487e.AbstractC3488a<?>> f14039b = new HashMap();

    /* renamed from: com.bumptech.glide.load.data.f$a */
    /* loaded from: classes.dex */
    class C3490a implements AbstractC3487e.AbstractC3488a<Object> {
        C3490a() {
        }

        @Override // com.bumptech.glide.load.data.AbstractC3487e.AbstractC3488a
        /* renamed from: a */
        public Class<Object> mo12946a() {
            throw new UnsupportedOperationException("Not implemented");
        }

        @Override // com.bumptech.glide.load.data.AbstractC3487e.AbstractC3488a
        /* renamed from: b */
        public AbstractC3487e<Object> mo12947b(Object obj) {
            return new C3491b(obj);
        }
    }

    /* renamed from: com.bumptech.glide.load.data.f$b */
    /* loaded from: classes.dex */
    private static final class C3491b implements AbstractC3487e<Object> {

        /* renamed from: a */
        private final Object f14040a;

        C3491b(Object obj) {
            this.f14040a = obj;
        }

        @Override // com.bumptech.glide.load.data.AbstractC3487e
        /* renamed from: a */
        public Object mo12942a() {
            return this.f14040a;
        }

        @Override // com.bumptech.glide.load.data.AbstractC3487e
        /* renamed from: b */
        public void mo12943b() {
        }
    }

    /* renamed from: a */
    public synchronized <T> AbstractC3487e<T> mo12967a(T t) {
        AbstractC3487e.AbstractC3488a<?> abstractC3488a;
        C3938j.m17439d(t);
        abstractC3488a = this.f14039b.get(t.getClass());
        if (abstractC3488a == null) {
            Iterator<AbstractC3487e.AbstractC3488a<?>> it = this.f14039b.values().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                AbstractC3487e.AbstractC3488a<?> next = it.next();
                if (next.mo12946a().isAssignableFrom(t.getClass())) {
                    abstractC3488a = next;
                    break;
                }
            }
        }
        if (abstractC3488a == null) {
            abstractC3488a = f14038a;
        }
        return (AbstractC3487e<T>) abstractC3488a.mo12947b(t);
    }

    /* renamed from: b */
    public synchronized void mo12968b(AbstractC3487e.AbstractC3488a<?> abstractC3488a) {
        this.f14039b.put(abstractC3488a.mo12946a(), abstractC3488a);
    }
}
