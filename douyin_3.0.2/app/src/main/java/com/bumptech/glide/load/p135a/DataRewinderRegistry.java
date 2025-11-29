package com.bumptech.glide.load.p135a;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.p135a.DataRewinder;
import com.bumptech.glide.util.C1995k;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: com.bumptech.glide.load.a.f */
/* loaded from: classes.dex */
public class DataRewinderRegistry {

    /* renamed from: b */
    private static final DataRewinder.AbstractC1761a<?> f11479b = new DataRewinder.AbstractC1761a<Object>() { // from class: com.bumptech.glide.load.a.f.1
        @Override // com.bumptech.glide.load.p135a.DataRewinder.AbstractC1761a
        @NonNull
        /* renamed from: a */
        public DataRewinder<Object> mo24781a(@NonNull Object obj) {
            return new C1763a(obj);
        }

        @Override // com.bumptech.glide.load.p135a.DataRewinder.AbstractC1761a
        @NonNull
        /* renamed from: a */
        public Class<Object> mo24782a() {
            throw new UnsupportedOperationException("Not implemented");
        }
    };

    /* renamed from: a */
    private final Map<Class<?>, DataRewinder.AbstractC1761a<?>> f11480a = new HashMap();

    /* renamed from: a */
    public synchronized void m25302a(@NonNull DataRewinder.AbstractC1761a<?> aVar) {
        this.f11480a.put(aVar.mo24782a(), aVar);
    }

    @NonNull
    /* renamed from: a */
    public synchronized <T> DataRewinder<T> m25301a(@NonNull T t) {
        DataRewinder.AbstractC1761a<?> aVar;
        C1995k.m24189a(t);
        aVar = this.f11480a.get(t.getClass());
        if (aVar == null) {
            Iterator<DataRewinder.AbstractC1761a<?>> it = this.f11480a.values().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                DataRewinder.AbstractC1761a<?> next = it.next();
                if (next.mo24782a().isAssignableFrom(t.getClass())) {
                    aVar = next;
                    break;
                }
            }
        }
        if (aVar == null) {
            aVar = f11479b;
        }
        return (DataRewinder<T>) aVar.mo24781a(t);
    }

    /* compiled from: DataRewinderRegistry.java */
    /* renamed from: com.bumptech.glide.load.a.f$a */
    /* loaded from: classes.dex */
    private static final class C1763a implements DataRewinder<Object> {

        /* renamed from: a */
        private final Object f11481a;

        @Override // com.bumptech.glide.load.p135a.DataRewinder
        /* renamed from: b */
        public void mo24784b() {
        }

        C1763a(@NonNull Object obj) {
            this.f11481a = obj;
        }

        @Override // com.bumptech.glide.load.p135a.DataRewinder
        @NonNull
        /* renamed from: a */
        public Object mo24785a() {
            return this.f11481a;
        }
    }
}
