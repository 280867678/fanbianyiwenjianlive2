package com.bumptech.glide.load.data;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.data.DataRewinder;
import com.bumptech.glide.util.Preconditions;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public class DataRewinderRegistry {

    /* renamed from: a */
    public static final DataRewinder.Factory<?> f11422a = new DataRewinder.Factory<Object>() { // from class: com.bumptech.glide.load.data.DataRewinderRegistry.1
        @Override // com.bumptech.glide.load.data.DataRewinder.Factory
        @NonNull
        /* renamed from: a */
        public DataRewinder<Object> mo32452a(@NonNull Object obj) {
            return new DefaultRewinder(obj);
        }

        @Override // com.bumptech.glide.load.data.DataRewinder.Factory
        @NonNull
        /* renamed from: a */
        public Class<Object> mo32453a() {
            throw new UnsupportedOperationException("Not implemented");
        }
    };

    /* renamed from: b */
    public final Map<Class<?>, DataRewinder.Factory<?>> f11423b = new HashMap();

    /* loaded from: classes.dex */
    private static final class DefaultRewinder implements DataRewinder<Object> {

        /* renamed from: a */
        public final Object f11424a;

        public DefaultRewinder(@NonNull Object obj) {
            this.f11424a = obj;
        }

        @Override // com.bumptech.glide.load.data.DataRewinder
        @NonNull
        /* renamed from: a */
        public Object mo32455a() {
            return this.f11424a;
        }

        @Override // com.bumptech.glide.load.data.DataRewinder
        /* renamed from: b */
        public void mo32454b() {
        }
    }

    /* renamed from: a */
    public synchronized void m33011a(@NonNull DataRewinder.Factory<?> factory) {
        this.f11423b.put(factory.mo32453a(), factory);
    }

    @NonNull
    /* renamed from: a */
    public synchronized <T> DataRewinder<T> m33010a(@NonNull T t) {
        DataRewinder.Factory<?> factory;
        Preconditions.m32081a(t);
        factory = this.f11423b.get(t.getClass());
        if (factory == null) {
            Iterator<DataRewinder.Factory<?>> it = this.f11423b.values().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                DataRewinder.Factory<?> next = it.next();
                if (next.mo32453a().isAssignableFrom(t.getClass())) {
                    factory = next;
                    break;
                }
            }
        }
        if (factory == null) {
            factory = f11422a;
        }
        return (DataRewinder<T>) factory.mo32452a(t);
    }
}
