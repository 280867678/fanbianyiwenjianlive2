package com.bumptech.glide.util.p157a;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.p032h.C0534h;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.bumptech.glide.util.a.a */
/* loaded from: classes.dex */
public final class FactoryPools {

    /* renamed from: a */
    private static final String f14331a = "FactoryPools";

    /* renamed from: b */
    private static final int f14332b = 20;

    /* renamed from: c */
    private static final AbstractC2273d<Object> f14333c = new AbstractC2273d<Object>() { // from class: com.bumptech.glide.util.a.a.1
        @Override // com.bumptech.glide.util.p157a.FactoryPools.AbstractC2273d
        /* renamed from: a */
        public void mo27366a(@NonNull Object obj) {
        }
    };

    /* compiled from: FactoryPools.java */
    /* renamed from: com.bumptech.glide.util.a.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC2270a<T> {
        /* renamed from: b */
        T mo27370b();
    }

    /* compiled from: FactoryPools.java */
    /* renamed from: com.bumptech.glide.util.a.a$c */
    /* loaded from: classes.dex */
    public interface AbstractC2272c {
        @NonNull
        /* renamed from: d_ */
        StateVerifier mo27367d_();
    }

    /* compiled from: FactoryPools.java */
    /* renamed from: com.bumptech.glide.util.a.a$d */
    /* loaded from: classes.dex */
    public interface AbstractC2273d<T> {
        /* renamed from: a */
        void mo27366a(@NonNull T t);
    }

    private FactoryPools() {
    }

    @NonNull
    /* renamed from: a */
    public static <T extends AbstractC2272c> C0534h.AbstractC0535a<T> m27377a(int i, @NonNull AbstractC2270a<T> aVar) {
        return m27376a(new C0534h.C0536b(i), aVar);
    }

    @NonNull
    /* renamed from: b */
    public static <T extends AbstractC2272c> C0534h.AbstractC0535a<T> m27373b(int i, @NonNull AbstractC2270a<T> aVar) {
        return m27376a(new C0534h.C0537c(i), aVar);
    }

    @NonNull
    /* renamed from: a */
    public static <T> C0534h.AbstractC0535a<List<T>> m27379a() {
        return m27378a(20);
    }

    @NonNull
    /* renamed from: a */
    public static <T> C0534h.AbstractC0535a<List<T>> m27378a(int i) {
        return m27375a(new C0534h.C0537c(i), new AbstractC2270a<List<T>>() { // from class: com.bumptech.glide.util.a.a.2
            @NonNull
            /* renamed from: a */
            public List<T> mo27370b() {
                return new ArrayList();
            }
        }, new AbstractC2273d<List<T>>() { // from class: com.bumptech.glide.util.a.a.3
            /* renamed from: a */
            public void mo27366a(@NonNull List<T> list) {
                list.clear();
            }
        });
    }

    @NonNull
    /* renamed from: a */
    private static <T extends AbstractC2272c> C0534h.AbstractC0535a<T> m27376a(@NonNull C0534h.AbstractC0535a<T> aVar, @NonNull AbstractC2270a<T> aVar2) {
        return m27375a(aVar, aVar2, m27374b());
    }

    @NonNull
    /* renamed from: a */
    private static <T> C0534h.AbstractC0535a<T> m27375a(@NonNull C0534h.AbstractC0535a<T> aVar, @NonNull AbstractC2270a<T> aVar2, @NonNull AbstractC2273d<T> dVar) {
        return new C2271b(aVar, aVar2, dVar);
    }

    @NonNull
    /* renamed from: b */
    private static <T> AbstractC2273d<T> m27374b() {
        return (AbstractC2273d<T>) f14333c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FactoryPools.java */
    /* renamed from: com.bumptech.glide.util.a.a$b */
    /* loaded from: classes.dex */
    public static final class C2271b<T> implements C0534h.AbstractC0535a<T> {

        /* renamed from: a */
        private final AbstractC2270a<T> f14334a;

        /* renamed from: b */
        private final AbstractC2273d<T> f14335b;

        /* renamed from: c */
        private final C0534h.AbstractC0535a<T> f14336c;

        C2271b(@NonNull C0534h.AbstractC0535a<T> aVar, @NonNull AbstractC2270a<T> aVar2, @NonNull AbstractC2273d<T> dVar) {
            this.f14336c = aVar;
            this.f14334a = aVar2;
            this.f14335b = dVar;
        }

        @Override // androidx.core.p032h.C0534h.AbstractC0535a
        /* renamed from: a */
        public T mo27369a() {
            T a = this.f14336c.mo27369a();
            if (a == null) {
                a = this.f14334a.mo27370b();
                if (Log.isLoggable(FactoryPools.f14331a, 2)) {
                    Log.v(FactoryPools.f14331a, "Created new " + a.getClass());
                }
            }
            if (a instanceof AbstractC2272c) {
                ((AbstractC2272c) a).mo27367d_().mo27358a(false);
            }
            return a;
        }

        @Override // androidx.core.p032h.C0534h.AbstractC0535a
        /* renamed from: a */
        public boolean mo27368a(@NonNull T t) {
            if (t instanceof AbstractC2272c) {
                ((AbstractC2272c) t).mo27367d_().mo27358a(true);
            }
            this.f14335b.mo27366a(t);
            return this.f14336c.mo27368a(t);
        }
    }
}
