package com.bumptech.glide.load.p142a;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.p142a.DataRewinder;
import com.bumptech.glide.util.C2280k;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: com.bumptech.glide.load.a.f */
/* loaded from: classes.dex */
public class DataRewinderRegistry {

    /* renamed from: b */
    private static final DataRewinder.AbstractC2045a<?> f13223b = new DataRewinder.AbstractC2045a<Object>() { // from class: com.bumptech.glide.load.a.f.1
        @Override // com.bumptech.glide.load.p142a.DataRewinder.AbstractC2045a
        @NonNull
        /* renamed from: a */
        public DataRewinder<Object> mo27914a(@NonNull Object obj) {
            return new C2047a(obj);
        }

        @Override // com.bumptech.glide.load.p142a.DataRewinder.AbstractC2045a
        @NonNull
        /* renamed from: a */
        public Class<Object> mo27915a() {
            throw new UnsupportedOperationException("Not implemented");
        }
    };

    /* renamed from: a */
    private final Map<Class<?>, DataRewinder.AbstractC2045a<?>> f13224a = new HashMap();

    /* renamed from: a */
    public synchronized void m28435a(@NonNull DataRewinder.AbstractC2045a<?> aVar) {
        this.f13224a.put(aVar.mo27915a(), aVar);
    }

    @NonNull
    /* renamed from: a */
    public synchronized <T> DataRewinder<T> m28434a(@NonNull T t) {
        DataRewinder.AbstractC2045a<?> aVar;
        C2280k.m27322a(t);
        aVar = this.f13224a.get(t.getClass());
        if (aVar == null) {
            Iterator<DataRewinder.AbstractC2045a<?>> it = this.f13224a.values().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                DataRewinder.AbstractC2045a<?> next = it.next();
                if (next.mo27915a().isAssignableFrom(t.getClass())) {
                    aVar = next;
                    break;
                }
            }
        }
        if (aVar == null) {
            aVar = f13223b;
        }
        return (DataRewinder<T>) aVar.mo27914a(t);
    }

    /* compiled from: DataRewinderRegistry.java */
    /* renamed from: com.bumptech.glide.load.a.f$a */
    /* loaded from: classes.dex */
    private static final class C2047a implements DataRewinder<Object> {

        /* renamed from: a */
        private final Object f13225a;

        @Override // com.bumptech.glide.load.p142a.DataRewinder
        /* renamed from: b */
        public void mo27917b() {
        }

        C2047a(@NonNull Object obj) {
            this.f13225a = obj;
        }

        @Override // com.bumptech.glide.load.p142a.DataRewinder
        @NonNull
        /* renamed from: a */
        public Object mo27918a() {
            return this.f13225a;
        }
    }
}
