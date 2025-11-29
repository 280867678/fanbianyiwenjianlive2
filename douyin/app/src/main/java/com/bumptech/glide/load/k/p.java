package com.bumptech.glide.load.k;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.i.h;
import com.bumptech.glide.Registry;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: ModelLoaderRegistry.java */
/* loaded from: classes.dex */
public class p {

    /* renamed from: a  reason: collision with root package name */
    private final r f3968a;

    /* renamed from: b  reason: collision with root package name */
    private final a f3969b;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ModelLoaderRegistry.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private final Map<Class<?>, C0152a<?>> f3970a = new HashMap();

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: ModelLoaderRegistry.java */
        /* renamed from: com.bumptech.glide.load.k.p$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static class C0152a<Model> {

            /* renamed from: a  reason: collision with root package name */
            final List<n<Model, ?>> f3971a;

            public C0152a(List<n<Model, ?>> list) {
                this.f3971a = list;
            }
        }

        a() {
        }

        public void a() {
            this.f3970a.clear();
        }

        public <Model> void a(Class<Model> cls, List<n<Model, ?>> list) {
            if (this.f3970a.put(cls, new C0152a<>(list)) != null) {
                throw new IllegalStateException("Already cached loaders for model: " + cls);
            }
        }

        @Nullable
        public <Model> List<n<Model, ?>> a(Class<Model> cls) {
            C0152a<?> aVar = this.f3970a.get(cls);
            if (aVar == null) {
                return null;
            }
            return (List<n<Model, ?>>) aVar.f3971a;
        }
    }

    public p(@NonNull h.a<List<Throwable>> aVar) {
        this(new r(aVar));
    }

    public synchronized <Model, Data> void a(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull o<? extends Model, ? extends Data> oVar) {
        this.f3968a.a(cls, cls2, oVar);
        this.f3969b.a();
    }

    public synchronized <Model, Data> void b(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull o<? extends Model, ? extends Data> oVar) {
        this.f3968a.b(cls, cls2, oVar);
        this.f3969b.a();
    }

    public synchronized <Model, Data> void c(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull o<? extends Model, ? extends Data> oVar) {
        a((List) this.f3968a.c(cls, cls2, oVar));
        this.f3969b.a();
    }

    private p(@NonNull r rVar) {
        this.f3969b = new a();
        this.f3968a = rVar;
    }

    private <Model, Data> void a(@NonNull List<o<? extends Model, ? extends Data>> list) {
        for (o<? extends Model, ? extends Data> oVar : list) {
            oVar.a();
        }
    }

    public synchronized <Model, Data> void b(@NonNull Class<Model> cls, @NonNull Class<Data> cls2) {
        a((List) this.f3968a.b(cls, cls2));
        this.f3969b.a();
    }

    @NonNull
    public <A> List<n<A, ?>> a(@NonNull A a2) {
        List<n<A, ?>> b2 = b((Class) b(a2));
        if (!b2.isEmpty()) {
            int size = b2.size();
            List<n<A, ?>> emptyList = Collections.emptyList();
            boolean z = true;
            for (int i = 0; i < size; i++) {
                n<A, ?> nVar = b2.get(i);
                if (nVar.a(a2)) {
                    if (z) {
                        emptyList = new ArrayList<>(size - i);
                        z = false;
                    }
                    emptyList.add(nVar);
                }
            }
            if (!emptyList.isEmpty()) {
                return emptyList;
            }
            throw new Registry.NoModelLoaderAvailableException(a2, b2);
        }
        throw new Registry.NoModelLoaderAvailableException(a2);
    }

    @NonNull
    private synchronized <A> List<n<A, ?>> b(@NonNull Class<A> cls) {
        List<n<A, ?>> a2;
        a2 = this.f3969b.a(cls);
        if (a2 == null) {
            a2 = Collections.unmodifiableList(this.f3968a.a(cls));
            this.f3969b.a(cls, a2);
        }
        return a2;
    }

    @NonNull
    private static <A> Class<A> b(@NonNull A a2) {
        return (Class<A>) a2.getClass();
    }

    public synchronized <Model, Data> n<Model, Data> a(@NonNull Class<Model> cls, @NonNull Class<Data> cls2) {
        return this.f3968a.a(cls, cls2);
    }

    @NonNull
    public synchronized List<Class<?>> a(@NonNull Class<?> cls) {
        return this.f3968a.b(cls);
    }
}
