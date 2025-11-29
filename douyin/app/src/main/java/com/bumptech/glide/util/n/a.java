package com.bumptech.glide.util.n;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.i.h;
import java.util.ArrayList;
import java.util.List;

/* compiled from: FactoryPools.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private static final String f4251a = "FactoryPools";

    /* renamed from: b  reason: collision with root package name */
    private static final int f4252b = 20;

    /* renamed from: c  reason: collision with root package name */
    private static final g<Object> f4253c = new C0160a();

    /* compiled from: FactoryPools.java */
    /* renamed from: com.bumptech.glide.util.n.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0160a implements g<Object> {
        C0160a() {
        }

        @Override // com.bumptech.glide.util.n.a.g
        public void a(@NonNull Object obj) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FactoryPools.java */
    /* loaded from: classes.dex */
    public class b implements d<List<T>> {
        b() {
        }

        @Override // com.bumptech.glide.util.n.a.d
        @NonNull
        public List<T> a() {
            return new ArrayList();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FactoryPools.java */
    /* loaded from: classes.dex */
    public class c implements g<List<T>> {
        c() {
        }

        public void a(@NonNull List<T> list) {
            list.clear();
        }
    }

    /* compiled from: FactoryPools.java */
    /* loaded from: classes.dex */
    public interface d<T> {
        T a();
    }

    /* compiled from: FactoryPools.java */
    /* loaded from: classes.dex */
    public interface f {
        @NonNull
        com.bumptech.glide.util.n.c f();
    }

    /* compiled from: FactoryPools.java */
    /* loaded from: classes.dex */
    public interface g<T> {
        void a(@NonNull T t);
    }

    private a() {
    }

    @NonNull
    public static <T extends f> h.a<T> a(int i, @NonNull d<T> dVar) {
        return a(new h.b(i), dVar);
    }

    @NonNull
    public static <T extends f> h.a<T> b(int i, @NonNull d<T> dVar) {
        return a(new h.c(i), dVar);
    }

    @NonNull
    public static <T> h.a<List<T>> a(int i) {
        return a(new h.c(i), new b(), new c());
    }

    @NonNull
    public static <T> h.a<List<T>> b() {
        return a(20);
    }

    @NonNull
    private static <T extends f> h.a<T> a(@NonNull h.a<T> aVar, @NonNull d<T> dVar) {
        return a(aVar, dVar, a());
    }

    @NonNull
    private static <T> h.a<T> a(@NonNull h.a<T> aVar, @NonNull d<T> dVar, @NonNull g<T> gVar) {
        return new e(aVar, dVar, gVar);
    }

    @NonNull
    private static <T> g<T> a() {
        return (g<T>) f4253c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FactoryPools.java */
    /* loaded from: classes.dex */
    public static final class e<T> implements h.a<T> {

        /* renamed from: a  reason: collision with root package name */
        private final d<T> f4254a;

        /* renamed from: b  reason: collision with root package name */
        private final g<T> f4255b;

        /* renamed from: c  reason: collision with root package name */
        private final h.a<T> f4256c;

        e(@NonNull h.a<T> aVar, @NonNull d<T> dVar, @NonNull g<T> gVar) {
            this.f4256c = aVar;
            this.f4254a = dVar;
            this.f4255b = gVar;
        }

        @Override // androidx.core.i.h.a
        public T a() {
            T a2 = this.f4256c.a();
            if (a2 == null) {
                a2 = this.f4254a.a();
                if (Log.isLoggable(a.f4251a, 2)) {
                    Log.v(a.f4251a, "Created new " + a2.getClass());
                }
            }
            if (a2 instanceof f) {
                ((f) a2).f().a(false);
            }
            return a2;
        }

        @Override // androidx.core.i.h.a
        public boolean a(@NonNull T t) {
            if (t instanceof f) {
                ((f) t).f().a(true);
            }
            this.f4255b.a(t);
            return this.f4256c.a(t);
        }
    }
}
