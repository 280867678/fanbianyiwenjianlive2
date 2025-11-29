package com.bumptech.glide.load.k;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.i.h;
import com.bumptech.glide.Registry;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.k.n;
import com.bumptech.glide.util.k;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: MultiModelLoaderFactory.java */
/* loaded from: classes.dex */
public class r {
    private static final c e = new c();
    private static final n<Object, Object> f = new a();

    /* renamed from: a  reason: collision with root package name */
    private final List<b<?, ?>> f3974a;

    /* renamed from: b  reason: collision with root package name */
    private final c f3975b;

    /* renamed from: c  reason: collision with root package name */
    private final Set<b<?, ?>> f3976c;

    /* renamed from: d  reason: collision with root package name */
    private final h.a<List<Throwable>> f3977d;

    /* compiled from: MultiModelLoaderFactory.java */
    /* loaded from: classes.dex */
    private static class a implements n<Object, Object> {
        a() {
        }

        @Override // com.bumptech.glide.load.k.n
        @Nullable
        public n.a<Object> a(@NonNull Object obj, int i, int i2, @NonNull f fVar) {
            return null;
        }

        @Override // com.bumptech.glide.load.k.n
        public boolean a(@NonNull Object obj) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: MultiModelLoaderFactory.java */
    /* loaded from: classes.dex */
    public static class b<Model, Data> {

        /* renamed from: a  reason: collision with root package name */
        private final Class<Model> f3978a;

        /* renamed from: b  reason: collision with root package name */
        final Class<Data> f3979b;

        /* renamed from: c  reason: collision with root package name */
        final o<? extends Model, ? extends Data> f3980c;

        public b(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull o<? extends Model, ? extends Data> oVar) {
            this.f3978a = cls;
            this.f3979b = cls2;
            this.f3980c = oVar;
        }

        public boolean a(@NonNull Class<?> cls, @NonNull Class<?> cls2) {
            return a(cls) && this.f3979b.isAssignableFrom(cls2);
        }

        public boolean a(@NonNull Class<?> cls) {
            return this.f3978a.isAssignableFrom(cls);
        }
    }

    /* compiled from: MultiModelLoaderFactory.java */
    /* loaded from: classes.dex */
    static class c {
        c() {
        }

        @NonNull
        public <Model, Data> q<Model, Data> a(@NonNull List<n<Model, Data>> list, @NonNull h.a<List<Throwable>> aVar) {
            return new q<>(list, aVar);
        }
    }

    public r(@NonNull h.a<List<Throwable>> aVar) {
        this(aVar, e);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized <Model, Data> void a(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull o<? extends Model, ? extends Data> oVar) {
        a(cls, cls2, oVar, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized <Model, Data> void b(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull o<? extends Model, ? extends Data> oVar) {
        a(cls, cls2, oVar, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    public synchronized <Model, Data> List<o<? extends Model, ? extends Data>> c(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull o<? extends Model, ? extends Data> oVar) {
        List<o<? extends Model, ? extends Data>> b2;
        b2 = b(cls, cls2);
        a(cls, cls2, oVar);
        return b2;
    }

    @VisibleForTesting
    r(@NonNull h.a<List<Throwable>> aVar, @NonNull c cVar) {
        this.f3974a = new ArrayList();
        this.f3976c = new HashSet();
        this.f3977d = aVar;
        this.f3975b = cVar;
    }

    private <Model, Data> void a(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull o<? extends Model, ? extends Data> oVar, boolean z) {
        b<?, ?> bVar = new b<>(cls, cls2, oVar);
        List<b<?, ?>> list = this.f3974a;
        list.add(z ? list.size() : 0, bVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    public synchronized <Model, Data> List<o<? extends Model, ? extends Data>> b(@NonNull Class<Model> cls, @NonNull Class<Data> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<b<?, ?>> it = this.f3974a.iterator();
        while (it.hasNext()) {
            b<?, ?> next = it.next();
            if (next.a(cls, cls2)) {
                it.remove();
                arrayList.add(b(next));
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    public synchronized <Model> List<n<Model, ?>> a(@NonNull Class<Model> cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (b<?, ?> bVar : this.f3974a) {
                if (!this.f3976c.contains(bVar) && bVar.a(cls)) {
                    this.f3976c.add(bVar);
                    arrayList.add(a(bVar));
                    this.f3976c.remove(bVar);
                }
            }
        } catch (Throwable th) {
            this.f3976c.clear();
            throw th;
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    public synchronized List<Class<?>> b(@NonNull Class<?> cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (b<?, ?> bVar : this.f3974a) {
            if (!arrayList.contains(bVar.f3979b) && bVar.a(cls)) {
                arrayList.add(bVar.f3979b);
            }
        }
        return arrayList;
    }

    @NonNull
    private <Model, Data> o<Model, Data> b(@NonNull b<?, ?> bVar) {
        return (o<Model, Data>) bVar.f3980c;
    }

    @NonNull
    public synchronized <Model, Data> n<Model, Data> a(@NonNull Class<Model> cls, @NonNull Class<Data> cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            boolean z = false;
            for (b<?, ?> bVar : this.f3974a) {
                if (this.f3976c.contains(bVar)) {
                    z = true;
                } else if (bVar.a(cls, cls2)) {
                    this.f3976c.add(bVar);
                    arrayList.add(a(bVar));
                    this.f3976c.remove(bVar);
                }
            }
            if (arrayList.size() > 1) {
                return this.f3975b.a(arrayList, this.f3977d);
            } else if (arrayList.size() == 1) {
                return (n) arrayList.get(0);
            } else if (z) {
                return a();
            } else {
                throw new Registry.NoModelLoaderAvailableException((Class<?>) cls, (Class<?>) cls2);
            }
        } catch (Throwable th) {
            this.f3976c.clear();
            throw th;
        }
    }

    @NonNull
    private <Model, Data> n<Model, Data> a(@NonNull b<?, ?> bVar) {
        return (n) k.a(bVar.f3980c.a(this));
    }

    @NonNull
    private static <Model, Data> n<Model, Data> a() {
        return (n<Model, Data>) f;
    }
}
