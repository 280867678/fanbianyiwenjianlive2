package com.google.common.cache;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.base.Supplier;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.ListenableFutureTask;
import java.io.Serializable;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public abstract class CacheLoader<K, V> {

    /* renamed from: com.google.common.cache.CacheLoader$1 */
    /* loaded from: classes.dex */
    public final class C34931 extends CacheLoader<K, V> {

        /* renamed from: a */
        public final /* synthetic */ CacheLoader f24601a;

        /* renamed from: b */
        public final /* synthetic */ Executor f24602b;

        @Override // com.google.common.cache.CacheLoader
        /* renamed from: a */
        public V mo17481a(K k) throws Exception {
            return (V) this.f24601a.mo17481a(k);
        }

        @Override // com.google.common.cache.CacheLoader
        /* renamed from: a */
        public ListenableFuture<V> mo18907a(final K k, final V v) throws Exception {
            ListenableFutureTask a = ListenableFutureTask.m16791a(new Callable<V>() { // from class: com.google.common.cache.CacheLoader.1.1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.concurrent.Callable
                public V call() throws Exception {
                    return C34931.this.f24601a.mo18907a(k, v).get();
                }
            });
            this.f24602b.execute(a);
            return a;
        }
    }

    /* loaded from: classes.dex */
    private static final class FunctionToCacheLoader<K, V> extends CacheLoader<K, V> implements Serializable {

        /* renamed from: a */
        public final Function<K, V> f24605a;

        @Override // com.google.common.cache.CacheLoader
        /* renamed from: a */
        public V mo17481a(K k) {
            Function<K, V> function = this.f24605a;
            Preconditions.m19035a(k);
            return function.apply(k);
        }
    }

    /* loaded from: classes.dex */
    public static final class InvalidCacheLoadException extends RuntimeException {
        public InvalidCacheLoadException(String str) {
            super(str);
        }
    }

    /* loaded from: classes.dex */
    private static final class SupplierToCacheLoader<V> extends CacheLoader<Object, V> implements Serializable {

        /* renamed from: a */
        public final Supplier<V> f24606a;

        @Override // com.google.common.cache.CacheLoader
        /* renamed from: a */
        public V mo17481a(Object obj) {
            Preconditions.m19035a(obj);
            return this.f24606a.get();
        }
    }

    /* loaded from: classes.dex */
    public static final class UnsupportedLoadingOperationException extends UnsupportedOperationException {
    }

    @GwtIncompatible
    /* renamed from: a */
    public ListenableFuture<V> mo18907a(K k, V v) throws Exception {
        Preconditions.m19035a(k);
        Preconditions.m19035a(v);
        return Futures.m16810a(mo17481a(k));
    }

    /* renamed from: a */
    public abstract V mo17481a(K k) throws Exception;
}
