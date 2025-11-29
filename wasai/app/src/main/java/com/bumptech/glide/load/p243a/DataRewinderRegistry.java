package com.bumptech.glide.load.p243a;

import com.bumptech.glide.load.p243a.DataRewinder;
import com.bumptech.glide.p241g.C2725j;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: com.bumptech.glide.load.a.f */
/* loaded from: classes.dex */
public class DataRewinderRegistry {

    /* renamed from: b */
    private static final DataRewinder.AbstractC2740a<?> f13736b = new DataRewinder.AbstractC2740a<Object>() { // from class: com.bumptech.glide.load.a.f.1
        @Override // com.bumptech.glide.load.p243a.DataRewinder.AbstractC2740a
        /* renamed from: a */
        public DataRewinder<Object> mo10584a(Object obj) {
            return new C2742a(obj);
        }

        @Override // com.bumptech.glide.load.p243a.DataRewinder.AbstractC2740a
        /* renamed from: a */
        public Class<Object> mo10585a() {
            throw new UnsupportedOperationException("Not implemented");
        }
    };

    /* renamed from: a */
    private final Map<Class<?>, DataRewinder.AbstractC2740a<?>> f13737a = new HashMap();

    /* renamed from: a */
    public synchronized void m11095a(DataRewinder.AbstractC2740a<?> aVar) {
        this.f13737a.put(aVar.mo10585a(), aVar);
    }

    /* renamed from: a */
    public synchronized <T> DataRewinder<T> m11094a(T t) {
        DataRewinder.AbstractC2740a<?> aVar;
        C2725j.m11214a(t);
        aVar = this.f13737a.get(t.getClass());
        if (aVar == null) {
            Iterator<DataRewinder.AbstractC2740a<?>> it2 = this.f13737a.values().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                DataRewinder.AbstractC2740a<?> next = it2.next();
                if (next.mo10585a().isAssignableFrom(t.getClass())) {
                    aVar = next;
                    break;
                }
            }
        }
        if (aVar == null) {
            aVar = f13736b;
        }
        return (DataRewinder<T>) aVar.mo10584a(t);
    }

    /* compiled from: DataRewinderRegistry.java */
    /* renamed from: com.bumptech.glide.load.a.f$a */
    /* loaded from: classes.dex */
    private static final class C2742a implements DataRewinder<Object> {

        /* renamed from: a */
        private final Object f13738a;

        @Override // com.bumptech.glide.load.p243a.DataRewinder
        /* renamed from: b */
        public void mo10587b() {
        }

        C2742a(Object obj) {
            this.f13738a = obj;
        }

        @Override // com.bumptech.glide.load.p243a.DataRewinder
        /* renamed from: a */
        public Object mo10588a() {
            return this.f13738a;
        }
    }
}
