package com.bumptech.glide.util.pool;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.util.Pools;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class FactoryPools {

    /* renamed from: a */
    public static final Resetter<Object> f12380a = new Resetter<Object>() { // from class: com.bumptech.glide.util.pool.FactoryPools.1
        @Override // com.bumptech.glide.util.pool.FactoryPools.Resetter
        /* renamed from: a */
        public void mo32036a(@NonNull Object obj) {
        }
    };

    /* loaded from: classes.dex */
    public interface Factory<T> {
        /* renamed from: a */
        T mo32040a();
    }

    /* loaded from: classes.dex */
    public interface Poolable {
        @NonNull
        /* renamed from: c */
        StateVerifier mo32037c();
    }

    /* loaded from: classes.dex */
    public interface Resetter<T> {
        /* renamed from: a */
        void mo32036a(@NonNull T t);
    }

    @NonNull
    /* renamed from: a */
    public static <T extends Poolable> Pools.Pool<T> m32045a(int i, @NonNull Factory<T> factory) {
        return m32044a(new Pools.SynchronizedPool(i), factory);
    }

    @NonNull
    /* renamed from: b */
    public static <T> Pools.Pool<List<T>> m32042b() {
        return m32046a(20);
    }

    @NonNull
    /* renamed from: a */
    public static <T> Pools.Pool<List<T>> m32046a(int i) {
        return m32043a(new Pools.SynchronizedPool(i), new Factory<List<T>>() { // from class: com.bumptech.glide.util.pool.FactoryPools.2
            @Override // com.bumptech.glide.util.pool.FactoryPools.Factory
            @NonNull
            /* renamed from: a */
            public List<T> mo32040a() {
                return new ArrayList();
            }
        }, new Resetter<List<T>>() { // from class: com.bumptech.glide.util.pool.FactoryPools.3
            /* renamed from: a */
            public void mo32036a(@NonNull List<T> list) {
                list.clear();
            }
        });
    }

    @NonNull
    /* renamed from: a */
    public static <T extends Poolable> Pools.Pool<T> m32044a(@NonNull Pools.Pool<T> pool, @NonNull Factory<T> factory) {
        return m32043a(pool, factory, m32047a());
    }

    @NonNull
    /* renamed from: a */
    public static <T> Pools.Pool<T> m32043a(@NonNull Pools.Pool<T> pool, @NonNull Factory<T> factory, @NonNull Resetter<T> resetter) {
        return new FactoryPool(pool, factory, resetter);
    }

    @NonNull
    /* renamed from: a */
    public static <T> Resetter<T> m32047a() {
        return (Resetter<T>) f12380a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class FactoryPool<T> implements Pools.Pool<T> {

        /* renamed from: a */
        public final Factory<T> f12381a;

        /* renamed from: b */
        public final Resetter<T> f12382b;

        /* renamed from: c */
        public final Pools.Pool<T> f12383c;

        public FactoryPool(@NonNull Pools.Pool<T> pool, @NonNull Factory<T> factory, @NonNull Resetter<T> resetter) {
            this.f12383c = pool;
            this.f12381a = factory;
            this.f12382b = resetter;
        }

        @Override // androidx.core.util.Pools.Pool
        /* renamed from: a */
        public T mo32039a() {
            T a = this.f12383c.mo32039a();
            if (a == null) {
                a = this.f12381a.mo32040a();
                if (Log.isLoggable("FactoryPools", 2)) {
                    Log.v("FactoryPools", "Created new " + a.getClass());
                }
            }
            if (a instanceof Poolable) {
                ((Poolable) a).mo32037c().mo32030a(false);
            }
            return a;
        }

        @Override // androidx.core.util.Pools.Pool
        /* renamed from: a */
        public boolean mo32038a(@NonNull T t) {
            if (t instanceof Poolable) {
                ((Poolable) t).mo32037c().mo32030a(true);
            }
            this.f12382b.mo32036a(t);
            return this.f12383c.mo32038a(t);
        }
    }
}
