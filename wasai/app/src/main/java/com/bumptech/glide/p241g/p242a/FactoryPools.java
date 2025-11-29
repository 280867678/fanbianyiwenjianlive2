package com.bumptech.glide.p241g.p242a;

import android.support.p025v4.p033f.C0357k;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.bumptech.glide.g.a.a */
/* loaded from: classes.dex */
public final class FactoryPools {

    /* renamed from: a */
    private static final AbstractC2719d<Object> f13638a = new AbstractC2719d<Object>() { // from class: com.bumptech.glide.g.a.a.1
        @Override // com.bumptech.glide.p241g.p242a.FactoryPools.AbstractC2719d
        /* renamed from: a */
        public void mo11245a(Object obj) {
        }
    };

    /* compiled from: FactoryPools.java */
    /* renamed from: com.bumptech.glide.g.a.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC2716a<T> {
        /* renamed from: b */
        T mo10805b();
    }

    /* compiled from: FactoryPools.java */
    /* renamed from: com.bumptech.glide.g.a.a$c */
    /* loaded from: classes.dex */
    public interface AbstractC2718c {
        /* renamed from: e_ */
        StateVerifier mo10807e_();
    }

    /* compiled from: FactoryPools.java */
    /* renamed from: com.bumptech.glide.g.a.a$d */
    /* loaded from: classes.dex */
    public interface AbstractC2719d<T> {
        /* renamed from: a */
        void mo11245a(T t);
    }

    /* renamed from: a */
    public static <T extends AbstractC2718c> C0357k.AbstractC0358a<T> m11253a(int i, AbstractC2716a<T> aVar) {
        return m11252a(new C0357k.C0360c(i), aVar);
    }

    /* renamed from: a */
    public static <T> C0357k.AbstractC0358a<List<T>> m11255a() {
        return m11254a(20);
    }

    /* renamed from: a */
    public static <T> C0357k.AbstractC0358a<List<T>> m11254a(int i) {
        return m11251a(new C0357k.C0360c(i), new AbstractC2716a<List<T>>() { // from class: com.bumptech.glide.g.a.a.2
            /* renamed from: a */
            public List<T> mo10805b() {
                return new ArrayList();
            }
        }, new AbstractC2719d<List<T>>() { // from class: com.bumptech.glide.g.a.a.3
            /* renamed from: a */
            public void mo11245a(List<T> list) {
                list.clear();
            }
        });
    }

    /* renamed from: a */
    private static <T extends AbstractC2718c> C0357k.AbstractC0358a<T> m11252a(C0357k.AbstractC0358a<T> aVar, AbstractC2716a<T> aVar2) {
        return m11251a(aVar, aVar2, m11250b());
    }

    /* renamed from: a */
    private static <T> C0357k.AbstractC0358a<T> m11251a(C0357k.AbstractC0358a<T> aVar, AbstractC2716a<T> aVar2, AbstractC2719d<T> dVar) {
        return new C2717b(aVar, aVar2, dVar);
    }

    /* renamed from: b */
    private static <T> AbstractC2719d<T> m11250b() {
        return (AbstractC2719d<T>) f13638a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FactoryPools.java */
    /* renamed from: com.bumptech.glide.g.a.a$b */
    /* loaded from: classes.dex */
    public static final class C2717b<T> implements C0357k.AbstractC0358a<T> {

        /* renamed from: a */
        private final AbstractC2716a<T> f13639a;

        /* renamed from: b */
        private final AbstractC2719d<T> f13640b;

        /* renamed from: c */
        private final C0357k.AbstractC0358a<T> f13641c;

        C2717b(C0357k.AbstractC0358a<T> aVar, AbstractC2716a<T> aVar2, AbstractC2719d<T> dVar) {
            this.f13641c = aVar;
            this.f13639a = aVar2;
            this.f13640b = dVar;
        }

        @Override // android.support.p025v4.p033f.C0357k.AbstractC0358a
        /* renamed from: a */
        public T mo11247a() {
            T a = this.f13641c.mo11247a();
            if (a == null) {
                a = this.f13639a.mo10805b();
                if (Log.isLoggable("FactoryPools", 2)) {
                    Log.v("FactoryPools", "Created new " + a.getClass());
                }
            }
            if (a instanceof AbstractC2718c) {
                ((AbstractC2718c) a).mo10807e_().mo11239a(false);
            }
            return a;
        }

        @Override // android.support.p025v4.p033f.C0357k.AbstractC0358a
        /* renamed from: a */
        public boolean mo11246a(T t) {
            if (t instanceof AbstractC2718c) {
                ((AbstractC2718c) t).mo10807e_().mo11239a(true);
            }
            this.f13640b.mo11245a(t);
            return this.f13641c.mo11246a(t);
        }
    }
}
