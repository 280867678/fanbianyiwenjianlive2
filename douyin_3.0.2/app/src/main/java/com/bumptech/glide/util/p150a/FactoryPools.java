package com.bumptech.glide.util.p150a;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.p029h.C0414h;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.bumptech.glide.util.a.a */
/* loaded from: classes.dex */
public final class FactoryPools {

    /* renamed from: a */
    private static final String f12587a = "FactoryPools";

    /* renamed from: b */
    private static final int f12588b = 20;

    /* renamed from: c */
    private static final AbstractC1988d<Object> f12589c = new AbstractC1988d<Object>() { // from class: com.bumptech.glide.util.a.a.1
        @Override // com.bumptech.glide.util.p150a.FactoryPools.AbstractC1988d
        /* renamed from: a */
        public void mo24233a(@NonNull Object obj) {
        }
    };

    /* compiled from: FactoryPools.java */
    /* renamed from: com.bumptech.glide.util.a.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC1985a<T> {
        /* renamed from: b */
        T mo24237b();
    }

    /* compiled from: FactoryPools.java */
    /* renamed from: com.bumptech.glide.util.a.a$c */
    /* loaded from: classes.dex */
    public interface AbstractC1987c {
        @NonNull
        /* renamed from: e_ */
        StateVerifier mo24234e_();
    }

    /* compiled from: FactoryPools.java */
    /* renamed from: com.bumptech.glide.util.a.a$d */
    /* loaded from: classes.dex */
    public interface AbstractC1988d<T> {
        /* renamed from: a */
        void mo24233a(@NonNull T t);
    }

    private FactoryPools() {
    }

    @NonNull
    /* renamed from: a */
    public static <T extends AbstractC1987c> C0414h.AbstractC0415a<T> m24244a(int i, @NonNull AbstractC1985a<T> aVar) {
        return m24243a(new C0414h.C0416b(i), aVar);
    }

    @NonNull
    /* renamed from: b */
    public static <T extends AbstractC1987c> C0414h.AbstractC0415a<T> m24240b(int i, @NonNull AbstractC1985a<T> aVar) {
        return m24243a(new C0414h.C0417c(i), aVar);
    }

    @NonNull
    /* renamed from: a */
    public static <T> C0414h.AbstractC0415a<List<T>> m24246a() {
        return m24245a(20);
    }

    @NonNull
    /* renamed from: a */
    public static <T> C0414h.AbstractC0415a<List<T>> m24245a(int i) {
        return m24242a(new C0414h.C0417c(i), new AbstractC1985a<List<T>>() { // from class: com.bumptech.glide.util.a.a.2
            @NonNull
            /* renamed from: a */
            public List<T> mo24237b() {
                return new ArrayList();
            }
        }, new AbstractC1988d<List<T>>() { // from class: com.bumptech.glide.util.a.a.3
            /* renamed from: a */
            public void mo24233a(@NonNull List<T> list) {
                list.clear();
            }
        });
    }

    @NonNull
    /* renamed from: a */
    private static <T extends AbstractC1987c> C0414h.AbstractC0415a<T> m24243a(@NonNull C0414h.AbstractC0415a<T> aVar, @NonNull AbstractC1985a<T> aVar2) {
        return m24242a(aVar, aVar2, m24241b());
    }

    @NonNull
    /* renamed from: a */
    private static <T> C0414h.AbstractC0415a<T> m24242a(@NonNull C0414h.AbstractC0415a<T> aVar, @NonNull AbstractC1985a<T> aVar2, @NonNull AbstractC1988d<T> dVar) {
        return new C1986b(aVar, aVar2, dVar);
    }

    @NonNull
    /* renamed from: b */
    private static <T> AbstractC1988d<T> m24241b() {
        return (AbstractC1988d<T>) f12589c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FactoryPools.java */
    /* renamed from: com.bumptech.glide.util.a.a$b */
    /* loaded from: classes.dex */
    public static final class C1986b<T> implements C0414h.AbstractC0415a<T> {

        /* renamed from: a */
        private final AbstractC1985a<T> f12590a;

        /* renamed from: b */
        private final AbstractC1988d<T> f12591b;

        /* renamed from: c */
        private final C0414h.AbstractC0415a<T> f12592c;

        C1986b(@NonNull C0414h.AbstractC0415a<T> aVar, @NonNull AbstractC1985a<T> aVar2, @NonNull AbstractC1988d<T> dVar) {
            this.f12592c = aVar;
            this.f12590a = aVar2;
            this.f12591b = dVar;
        }

        @Override // androidx.core.p029h.C0414h.AbstractC0415a
        /* renamed from: a */
        public T mo24236a() {
            T a = this.f12592c.mo24236a();
            if (a == null) {
                a = this.f12590a.mo24237b();
                if (Log.isLoggable(FactoryPools.f12587a, 2)) {
                    Log.v(FactoryPools.f12587a, "Created new " + a.getClass());
                }
            }
            if (a instanceof AbstractC1987c) {
                ((AbstractC1987c) a).mo24234e_().mo24225a(false);
            }
            return a;
        }

        @Override // androidx.core.p029h.C0414h.AbstractC0415a
        /* renamed from: a */
        public boolean mo24235a(@NonNull T t) {
            if (t instanceof AbstractC1987c) {
                ((AbstractC1987c) t).mo24234e_().mo24225a(true);
            }
            this.f12591b.mo24233a(t);
            return this.f12592c.mo24235a(t);
        }
    }
}
