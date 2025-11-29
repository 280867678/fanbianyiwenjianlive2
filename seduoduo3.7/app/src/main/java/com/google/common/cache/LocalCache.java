package com.google.common.cache;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Equivalence;
import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.base.Stopwatch;
import com.google.common.base.Ticker;
import com.google.common.cache.AbstractCache;
import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.collect.AbstractSequentialIterator;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Iterators;
import com.google.common.primitives.Ints;
import com.google.common.util.concurrent.ExecutionError;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.MoreExecutors;
import com.google.common.util.concurrent.SettableFuture;
import com.google.common.util.concurrent.UncheckedExecutionException;
import com.google.common.util.concurrent.Uninterruptibles;
import com.lody.virtual.remote.InstalledAppInfo;
import java.io.Serializable;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractQueue;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public class LocalCache<K, V> extends AbstractMap<K, V> implements ConcurrentMap<K, V> {

    /* renamed from: a */
    public static final Logger f24615a = Logger.getLogger(LocalCache.class.getName());

    /* renamed from: b */
    public static final ValueReference<Object, Object> f24616b = new ValueReference<Object, Object>() { // from class: com.google.common.cache.LocalCache.1
        @Override // com.google.common.cache.LocalCache.ValueReference
        /* renamed from: a */
        public ValueReference<Object, Object> mo18789a(ReferenceQueue<Object> referenceQueue, Object obj, ReferenceEntry<Object, Object> referenceEntry) {
            return this;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        /* renamed from: a */
        public ReferenceEntry<Object, Object> mo18792a() {
            return null;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        /* renamed from: a */
        public void mo18791a(Object obj) {
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        /* renamed from: b */
        public int mo18788b() {
            return 0;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        /* renamed from: c */
        public Object mo18790c() {
            return null;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public Object get() {
            return null;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public boolean isActive() {
            return false;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public boolean isLoading() {
            return false;
        }
    };

    /* renamed from: c */
    public static final Queue<?> f24617c = new AbstractQueue<Object>() { // from class: com.google.common.cache.LocalCache.2
        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<Object> iterator() {
            return ImmutableSet.m18356q().iterator();
        }

        @Override // java.util.Queue
        public boolean offer(Object obj) {
            return true;
        }

        @Override // java.util.Queue
        public Object peek() {
            return null;
        }

        @Override // java.util.Queue
        public Object poll() {
            return null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return 0;
        }
    };

    /* renamed from: d */
    public final int f24618d;

    /* renamed from: e */
    public final int f24619e;

    /* renamed from: f */
    public final Segment<K, V>[] f24620f;

    /* renamed from: g */
    public final int f24621g;

    /* renamed from: h */
    public final Equivalence<Object> f24622h;

    /* renamed from: i */
    public final Equivalence<Object> f24623i;

    /* renamed from: j */
    public final Strength f24624j;

    /* renamed from: k */
    public final Strength f24625k;

    /* renamed from: l */
    public final long f24626l;

    /* renamed from: m */
    public final Weigher<K, V> f24627m;

    /* renamed from: n */
    public final long f24628n;

    /* renamed from: o */
    public final long f24629o;

    /* renamed from: p */
    public final long f24630p;

    /* renamed from: q */
    public final Queue<RemovalNotification<K, V>> f24631q;

    /* renamed from: r */
    public final RemovalListener<K, V> f24632r;

    /* renamed from: s */
    public final Ticker f24633s;

    /* renamed from: t */
    public final EntryFactory f24634t;

    /* renamed from: u */
    public final AbstractCache.StatsCounter f24635u;

    /* renamed from: v */
    public final CacheLoader<? super K, V> f24636v;

    /* renamed from: w */
    public Set<K> f24637w;

    /* renamed from: x */
    public Collection<V> f24638x;

    /* renamed from: y */
    public Set<Map.Entry<K, V>> f24639y;

    /* loaded from: classes.dex */
    abstract class AbstractCacheSet<T> extends AbstractSet<T> {

        /* renamed from: a */
        public final ConcurrentMap<?, ?> f24640a;

        public AbstractCacheSet(ConcurrentMap<?, ?> concurrentMap) {
            this.f24640a = concurrentMap;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            this.f24640a.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return this.f24640a.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f24640a.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public Object[] toArray() {
            return LocalCache.m18890b((Collection) this).toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public <E> E[] toArray(E[] eArr) {
            return (E[]) LocalCache.m18890b((Collection) this).toArray(eArr);
        }
    }

    /* loaded from: classes.dex */
    static abstract class AbstractReferenceEntry<K, V> implements ReferenceEntry<K, V> {
        @Override // com.google.common.cache.ReferenceEntry
        /* renamed from: a */
        public void mo18781a(ValueReference<K, V> valueReference) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        /* renamed from: b */
        public void mo18778b(ReferenceEntry<K, V> referenceEntry) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        /* renamed from: c */
        public int mo18777c() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        /* renamed from: d */
        public ReferenceEntry<K, V> mo18775d() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        /* renamed from: e */
        public ValueReference<K, V> mo18773e() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        /* renamed from: f */
        public ReferenceEntry<K, V> mo18772f() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        /* renamed from: g */
        public ReferenceEntry<K, V> mo18771g() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public K getKey() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        /* renamed from: h */
        public ReferenceEntry<K, V> mo18770h() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        /* renamed from: i */
        public ReferenceEntry<K, V> mo18769i() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        /* renamed from: j */
        public long mo18768j() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        /* renamed from: p */
        public long mo18767p() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        /* renamed from: a */
        public void mo18782a(long j) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        /* renamed from: b */
        public void mo18779b(long j) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        /* renamed from: c */
        public void mo18776c(ReferenceEntry<K, V> referenceEntry) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        /* renamed from: d */
        public void mo18774d(ReferenceEntry<K, V> referenceEntry) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        /* renamed from: a */
        public void mo18780a(ReferenceEntry<K, V> referenceEntry) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class AccessQueue<K, V> extends AbstractQueue<ReferenceEntry<K, V>> {

        /* renamed from: a */
        public final ReferenceEntry<K, V> f24641a = new AbstractReferenceEntry<K, V>() { // from class: com.google.common.cache.LocalCache.AccessQueue.1

            /* renamed from: a */
            public ReferenceEntry<K, V> f24642a = this;

            /* renamed from: b */
            public ReferenceEntry<K, V> f24643b = this;

            @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
            /* renamed from: a */
            public void mo18782a(long j) {
            }

            @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
            /* renamed from: a */
            public void mo18780a(ReferenceEntry<K, V> referenceEntry) {
                this.f24643b = referenceEntry;
            }

            @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
            /* renamed from: b */
            public void mo18778b(ReferenceEntry<K, V> referenceEntry) {
                this.f24642a = referenceEntry;
            }

            @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
            /* renamed from: f */
            public ReferenceEntry<K, V> mo18772f() {
                return this.f24643b;
            }

            @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
            /* renamed from: h */
            public ReferenceEntry<K, V> mo18770h() {
                return this.f24642a;
            }

            @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
            /* renamed from: p */
            public long mo18767p() {
                return Long.MAX_VALUE;
            }
        };

        /* renamed from: a */
        public boolean offer(ReferenceEntry<K, V> referenceEntry) {
            LocalCache.m18900a(referenceEntry.mo18772f(), referenceEntry.mo18770h());
            LocalCache.m18900a(this.f24641a.mo18772f(), referenceEntry);
            LocalCache.m18900a(referenceEntry, this.f24641a);
            return true;
        }

        @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
        public void clear() {
            ReferenceEntry<K, V> h = this.f24641a.mo18770h();
            while (true) {
                ReferenceEntry<K, V> referenceEntry = this.f24641a;
                if (h != referenceEntry) {
                    ReferenceEntry<K, V> h2 = h.mo18770h();
                    LocalCache.m18902a((ReferenceEntry) h);
                    h = h2;
                } else {
                    referenceEntry.mo18778b(referenceEntry);
                    ReferenceEntry<K, V> referenceEntry2 = this.f24641a;
                    referenceEntry2.mo18780a(referenceEntry2);
                    return;
                }
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return ((ReferenceEntry) obj).mo18770h() != NullEntry.INSTANCE;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return this.f24641a.mo18770h() == this.f24641a;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<ReferenceEntry<K, V>> iterator() {
            return new AbstractSequentialIterator<ReferenceEntry<K, V>>(peek()) { // from class: com.google.common.cache.LocalCache.AccessQueue.2
                @Override // com.google.common.collect.AbstractSequentialIterator
                /* renamed from: a */
                public /* bridge */ /* synthetic */ Object mo17788a(Object obj) {
                    return m18869a((ReferenceEntry) ((ReferenceEntry) obj));
                }

                /* renamed from: a */
                public ReferenceEntry<K, V> m18869a(ReferenceEntry<K, V> referenceEntry) {
                    ReferenceEntry<K, V> h = referenceEntry.mo18770h();
                    if (h == AccessQueue.this.f24641a) {
                        return null;
                    }
                    return h;
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            ReferenceEntry referenceEntry = (ReferenceEntry) obj;
            ReferenceEntry<K, V> f = referenceEntry.mo18772f();
            ReferenceEntry<K, V> h = referenceEntry.mo18770h();
            LocalCache.m18900a(f, h);
            LocalCache.m18902a(referenceEntry);
            return h != NullEntry.INSTANCE;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            int i = 0;
            for (ReferenceEntry<K, V> h = this.f24641a.mo18770h(); h != this.f24641a; h = h.mo18770h()) {
                i++;
            }
            return i;
        }

        @Override // java.util.Queue
        public ReferenceEntry<K, V> peek() {
            ReferenceEntry<K, V> h = this.f24641a.mo18770h();
            if (h == this.f24641a) {
                return null;
            }
            return h;
        }

        @Override // java.util.Queue
        public ReferenceEntry<K, V> poll() {
            ReferenceEntry<K, V> h = this.f24641a.mo18770h();
            if (h == this.f24641a) {
                return null;
            }
            remove(h);
            return h;
        }
    }

    /* loaded from: classes.dex */
    final class EntryIterator extends LocalCache<K, V>.HashIterator<Map.Entry<K, V>> {
        public EntryIterator() {
            super();
        }

        @Override // java.util.Iterator
        public Map.Entry<K, V> next() {
            return m18861c();
        }
    }

    /* loaded from: classes.dex */
    final class EntrySet extends LocalCache<K, V>.AbstractCacheSet<Map.Entry<K, V>> {
        public EntrySet(ConcurrentMap<?, ?> concurrentMap) {
            super(concurrentMap);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map.Entry entry;
            Object key;
            Object obj2;
            return (obj instanceof Map.Entry) && (key = (entry = (Map.Entry) obj).getKey()) != null && (obj2 = LocalCache.this.get(key)) != null && LocalCache.this.f24623i.m19096b(entry.getValue(), obj2);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new EntryIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map.Entry entry;
            Object key;
            return (obj instanceof Map.Entry) && (key = (entry = (Map.Entry) obj).getKey()) != null && LocalCache.this.remove(key, entry.getValue());
        }
    }

    /* loaded from: classes.dex */
    final class KeyIterator extends LocalCache<K, V>.HashIterator<K> {
        public KeyIterator() {
            super();
        }

        @Override // java.util.Iterator
        public K next() {
            return m18861c().getKey();
        }
    }

    /* loaded from: classes.dex */
    final class KeySet extends LocalCache<K, V>.AbstractCacheSet<K> {
        public KeySet(ConcurrentMap<?, ?> concurrentMap) {
            super(concurrentMap);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return this.f24640a.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new KeyIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return this.f24640a.remove(obj) != null;
        }
    }

    /* loaded from: classes.dex */
    static final class LoadingSerializationProxy<K, V> extends ManualSerializationProxy<K, V> implements LoadingCache<K, V>, Serializable {

        /* renamed from: b */
        public transient LoadingCache<K, V> f24661b;

        @Override // com.google.common.cache.LoadingCache, com.google.common.base.Function
        public final V apply(K k) {
            return this.f24661b.apply(k);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class LoadingValueReference<K, V> implements ValueReference<K, V> {

        /* renamed from: a */
        public volatile ValueReference<K, V> f24662a;

        /* renamed from: b */
        public final SettableFuture<V> f24663b;

        /* renamed from: c */
        public final Stopwatch f24664c;

        public LoadingValueReference() {
            this(LocalCache.m18877n());
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        /* renamed from: a */
        public ValueReference<K, V> mo18789a(ReferenceQueue<V> referenceQueue, V v, ReferenceEntry<K, V> referenceEntry) {
            return this;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        /* renamed from: a */
        public ReferenceEntry<K, V> mo18792a() {
            return null;
        }

        /* renamed from: a */
        public final ListenableFuture<V> m18857a(Throwable th) {
            return Futures.m16809a(th);
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        /* renamed from: b */
        public int mo18788b() {
            return this.f24662a.mo18788b();
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        /* renamed from: c */
        public V mo18790c() throws ExecutionException {
            return (V) Uninterruptibles.m16704a(this.f24663b);
        }

        /* renamed from: d */
        public long m18854d() {
            return this.f24664c.m18965b(TimeUnit.NANOSECONDS);
        }

        /* renamed from: e */
        public ValueReference<K, V> m18853e() {
            return this.f24662a;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public V get() {
            return this.f24662a.get();
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public boolean isActive() {
            return this.f24662a.isActive();
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public boolean isLoading() {
            return true;
        }

        public LoadingValueReference(ValueReference<K, V> valueReference) {
            this.f24663b = SettableFuture.m16731i();
            this.f24664c = Stopwatch.m18966b();
            this.f24662a = valueReference;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        /* renamed from: a */
        public void mo18791a(V v) {
            if (v != null) {
                m18856b((LoadingValueReference<K, V>) v);
            } else {
                this.f24662a = LocalCache.m18877n();
            }
        }

        /* renamed from: b */
        public boolean m18856b(V v) {
            return this.f24663b.mo16733b((SettableFuture<V>) v);
        }

        /* renamed from: b */
        public boolean m18855b(Throwable th) {
            return this.f24663b.mo16734a(th);
        }

        /* renamed from: a */
        public ListenableFuture<V> m18858a(K k, CacheLoader<? super K, V> cacheLoader) {
            try {
                this.f24664c.m18962e();
                V v = this.f24662a.get();
                if (v == null) {
                    V a = cacheLoader.mo17481a(k);
                    return m18856b((LoadingValueReference<K, V>) a) ? this.f24663b : Futures.m16810a(a);
                }
                ListenableFuture<V> a2 = cacheLoader.mo18907a(k, v);
                if (a2 == null) {
                    return Futures.m16810a((Object) null);
                }
                return Futures.m16811a(a2, new Function<V, V>() { // from class: com.google.common.cache.LocalCache.LoadingValueReference.1
                    @Override // com.google.common.base.Function
                    public V apply(V v2) {
                        LoadingValueReference.this.m18856b((LoadingValueReference) v2);
                        return v2;
                    }
                }, MoreExecutors.m16777a());
            } catch (Throwable th) {
                ListenableFuture<V> a3 = m18855b(th) ? this.f24663b : m18857a(th);
                if (th instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                return a3;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class LocalLoadingCache<K, V> extends LocalManualCache<K, V> implements LoadingCache<K, V> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LocalLoadingCache(CacheBuilder<? super K, ? super V> cacheBuilder, CacheLoader<? super K, V> cacheLoader) {
            super();
            Preconditions.m19035a(cacheLoader);
        }

        /* renamed from: a */
        public V m18852a(K k) {
            try {
                return get(k);
            } catch (ExecutionException e) {
                throw new UncheckedExecutionException(e.getCause());
            }
        }

        @Override // com.google.common.cache.LoadingCache, com.google.common.base.Function
        public final V apply(K k) {
            return m18852a(k);
        }

        @Override // com.google.common.cache.LoadingCache
        public V get(K k) throws ExecutionException {
            return this.f24665a.m18899a((LocalCache<K, V>) k);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class LocalManualCache<K, V> implements Cache<K, V>, Serializable {

        /* renamed from: a */
        public final LocalCache<K, V> f24665a;

        /* renamed from: com.google.common.cache.LocalCache$LocalManualCache$1 */
        /* loaded from: classes.dex */
        public class C35081 extends CacheLoader<Object, V> {

            /* renamed from: a */
            public final /* synthetic */ Callable f24666a;

            @Override // com.google.common.cache.CacheLoader
            /* renamed from: a */
            public V mo17481a(Object obj) throws Exception {
                return (V) this.f24666a.call();
            }
        }

        public LocalManualCache(LocalCache<K, V> localCache) {
            this.f24665a = localCache;
        }
    }

    /* loaded from: classes.dex */
    static class ManualSerializationProxy<K, V> extends ForwardingCache<K, V> implements Serializable {

        /* renamed from: a */
        public transient Cache<K, V> f24667a;

        @Override // com.google.common.cache.ForwardingCache, com.google.common.collect.ForwardingObject
        /* renamed from: q */
        public Cache<K, V> mo16793q() {
            return this.f24667a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public enum NullEntry implements ReferenceEntry<Object, Object> {
        INSTANCE;

        @Override // com.google.common.cache.ReferenceEntry
        /* renamed from: a */
        public void mo18782a(long j) {
        }

        @Override // com.google.common.cache.ReferenceEntry
        /* renamed from: a */
        public void mo18781a(ValueReference<Object, Object> valueReference) {
        }

        @Override // com.google.common.cache.ReferenceEntry
        /* renamed from: a */
        public void mo18780a(ReferenceEntry<Object, Object> referenceEntry) {
        }

        @Override // com.google.common.cache.ReferenceEntry
        /* renamed from: b */
        public void mo18779b(long j) {
        }

        @Override // com.google.common.cache.ReferenceEntry
        /* renamed from: b */
        public void mo18778b(ReferenceEntry<Object, Object> referenceEntry) {
        }

        @Override // com.google.common.cache.ReferenceEntry
        /* renamed from: c */
        public int mo18777c() {
            return 0;
        }

        @Override // com.google.common.cache.ReferenceEntry
        /* renamed from: c */
        public void mo18776c(ReferenceEntry<Object, Object> referenceEntry) {
        }

        @Override // com.google.common.cache.ReferenceEntry
        /* renamed from: d */
        public ReferenceEntry<Object, Object> mo18775d() {
            return null;
        }

        @Override // com.google.common.cache.ReferenceEntry
        /* renamed from: d */
        public void mo18774d(ReferenceEntry<Object, Object> referenceEntry) {
        }

        @Override // com.google.common.cache.ReferenceEntry
        /* renamed from: e */
        public ValueReference<Object, Object> mo18773e() {
            return null;
        }

        @Override // com.google.common.cache.ReferenceEntry
        /* renamed from: f */
        public ReferenceEntry<Object, Object> mo18772f() {
            return this;
        }

        @Override // com.google.common.cache.ReferenceEntry
        /* renamed from: g */
        public ReferenceEntry<Object, Object> mo18771g() {
            return this;
        }

        @Override // com.google.common.cache.ReferenceEntry
        public Object getKey() {
            return null;
        }

        @Override // com.google.common.cache.ReferenceEntry
        /* renamed from: h */
        public ReferenceEntry<Object, Object> mo18770h() {
            return this;
        }

        @Override // com.google.common.cache.ReferenceEntry
        /* renamed from: i */
        public ReferenceEntry<Object, Object> mo18769i() {
            return this;
        }

        @Override // com.google.common.cache.ReferenceEntry
        /* renamed from: j */
        public long mo18768j() {
            return 0L;
        }

        @Override // com.google.common.cache.ReferenceEntry
        /* renamed from: p */
        public long mo18767p() {
            return 0L;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class Segment<K, V> extends ReentrantLock {

        /* renamed from: a */
        public final LocalCache<K, V> f24670a;

        /* renamed from: b */
        public volatile int f24671b;

        /* renamed from: c */
        public long f24672c;

        /* renamed from: d */
        public int f24673d;

        /* renamed from: e */
        public int f24674e;

        /* renamed from: f */
        public volatile AtomicReferenceArray<ReferenceEntry<K, V>> f24675f;

        /* renamed from: g */
        public final long f24676g;

        /* renamed from: h */
        public final ReferenceQueue<K> f24677h;

        /* renamed from: i */
        public final ReferenceQueue<V> f24678i;

        /* renamed from: j */
        public final Queue<ReferenceEntry<K, V>> f24679j;

        /* renamed from: k */
        public final AtomicInteger f24680k = new AtomicInteger();

        /* renamed from: l */
        public final Queue<ReferenceEntry<K, V>> f24681l;

        /* renamed from: m */
        public final Queue<ReferenceEntry<K, V>> f24682m;

        /* renamed from: n */
        public final AbstractCache.StatsCounter f24683n;

        public Segment(LocalCache<K, V> localCache, int i, long j, AbstractCache.StatsCounter statsCounter) {
            this.f24670a = localCache;
            this.f24676g = j;
            Preconditions.m19035a(statsCounter);
            this.f24683n = statsCounter;
            m18824a(m18822b(i));
            ReferenceQueue<V> referenceQueue = null;
            this.f24677h = localCache.m18874q() ? new ReferenceQueue<>() : null;
            this.f24678i = localCache.m18873r() ? new ReferenceQueue<>() : referenceQueue;
            this.f24679j = localCache.m18875p() ? new ConcurrentLinkedQueue<>() : LocalCache.m18896b();
            this.f24681l = localCache.m18871t() ? new WriteQueue<>() : LocalCache.m18896b();
            this.f24682m = localCache.m18875p() ? new AccessQueue<>() : LocalCache.m18896b();
        }

        /* renamed from: a */
        public void m18824a(AtomicReferenceArray<ReferenceEntry<K, V>> atomicReferenceArray) {
            this.f24674e = (atomicReferenceArray.length() * 3) / 4;
            if (!this.f24670a.m18906a()) {
                int i = this.f24674e;
                if (i == this.f24676g) {
                    this.f24674e = i + 1;
                }
            }
            this.f24675f = atomicReferenceArray;
        }

        /* renamed from: b */
        public AtomicReferenceArray<ReferenceEntry<K, V>> m18822b(int i) {
            return new AtomicReferenceArray<>(i);
        }

        /* renamed from: c */
        public void m18811c(ReferenceEntry<K, V> referenceEntry, long j) {
            if (this.f24670a.m18881j()) {
                referenceEntry.mo18782a(j);
            }
            this.f24679j.add(referenceEntry);
        }

        /* renamed from: d */
        public void m18809d() {
            do {
            } while (this.f24677h.poll() != null);
        }

        /* renamed from: e */
        public void m18806e() {
            if (this.f24670a.m18874q()) {
                m18809d();
            }
            if (this.f24670a.m18873r()) {
                m18805f();
            }
        }

        /* renamed from: f */
        public void m18805f() {
            do {
            } while (this.f24678i.poll() != null);
        }

        /* renamed from: g */
        public void m18804g() {
            int i = 0;
            do {
                Reference<? extends K> poll = this.f24677h.poll();
                if (poll != null) {
                    this.f24670a.m18887c((ReferenceEntry) poll);
                    i++;
                } else {
                    return;
                }
            } while (i != 16);
        }

        /* renamed from: h */
        public void m18803h() {
            while (true) {
                ReferenceEntry<K, V> poll = this.f24679j.poll();
                if (poll == null) {
                    return;
                }
                if (this.f24682m.contains(poll)) {
                    this.f24682m.add(poll);
                }
            }
        }

        /* renamed from: i */
        public void m18802i() {
            if (this.f24670a.m18874q()) {
                m18804g();
            }
            if (this.f24670a.m18873r()) {
                m18801j();
            }
        }

        /* renamed from: j */
        public void m18801j() {
            int i = 0;
            do {
                Reference<? extends V> poll = this.f24678i.poll();
                if (poll != null) {
                    this.f24670a.m18903a((ValueReference) ((ValueReference) poll));
                    i++;
                } else {
                    return;
                }
            } while (i != 16);
        }

        /* renamed from: l */
        public void m18800l() {
            AtomicReferenceArray<ReferenceEntry<K, V>> atomicReferenceArray = this.f24675f;
            int length = atomicReferenceArray.length();
            if (length < 1073741824) {
                int i = this.f24671b;
                AtomicReferenceArray<ReferenceEntry<K, V>> b = m18822b(length << 1);
                this.f24674e = (b.length() * 3) / 4;
                int length2 = b.length() - 1;
                for (int i2 = 0; i2 < length; i2++) {
                    ReferenceEntry<K, V> referenceEntry = atomicReferenceArray.get(i2);
                    if (referenceEntry != null) {
                        ReferenceEntry<K, V> d = referenceEntry.mo18775d();
                        int c = referenceEntry.mo18777c() & length2;
                        if (d == null) {
                            b.set(c, referenceEntry);
                        } else {
                            ReferenceEntry<K, V> referenceEntry2 = referenceEntry;
                            while (d != null) {
                                int c2 = d.mo18777c() & length2;
                                if (c2 != c) {
                                    referenceEntry2 = d;
                                    c = c2;
                                }
                                d = d.mo18775d();
                            }
                            b.set(c, referenceEntry2);
                            while (referenceEntry != referenceEntry2) {
                                int c3 = referenceEntry.mo18777c() & length2;
                                ReferenceEntry<K, V> a = m18844a(referenceEntry, b.get(c3));
                                if (a != null) {
                                    b.set(c3, a);
                                } else {
                                    m18820b(referenceEntry);
                                    i--;
                                }
                                referenceEntry = referenceEntry.mo18775d();
                            }
                        }
                    }
                }
                this.f24675f = b;
                this.f24671b = i;
            }
        }

        /* renamed from: m */
        public ReferenceEntry<K, V> m18799m() {
            for (ReferenceEntry<K, V> referenceEntry : this.f24682m) {
                if (referenceEntry.mo18773e().mo18788b() > 0) {
                    return referenceEntry;
                }
            }
            throw new AssertionError();
        }

        /* renamed from: n */
        public void m18798n() {
            if ((this.f24680k.incrementAndGet() & 63) == 0) {
                m18823b();
            }
        }

        /* renamed from: o */
        public void m18797o() {
            m18796p();
        }

        /* renamed from: p */
        public void m18796p() {
            if (!isHeldByCurrentThread()) {
                this.f24670a.m18882i();
            }
        }

        /* renamed from: q */
        public void m18795q() {
            if (tryLock()) {
                try {
                    m18802i();
                } finally {
                    unlock();
                }
            }
        }

        /* renamed from: b */
        public V m18817b(Object obj, int i) {
            try {
                if (this.f24671b != 0) {
                    long a = this.f24670a.f24633s.mo18910a();
                    ReferenceEntry<K, V> a2 = m18838a(obj, i, a);
                    if (a2 == null) {
                        return null;
                    }
                    V v = a2.mo18773e().get();
                    if (v != null) {
                        m18811c(a2, a);
                        return m18842a(a2, a2.getKey(), i, v, a, this.f24670a.f24636v);
                    }
                    m18795q();
                }
                return null;
            } finally {
                m18798n();
            }
        }

        /* renamed from: d */
        public void m18808d(long j) {
            if (tryLock()) {
                try {
                    m18850a(j);
                } finally {
                    unlock();
                }
            }
        }

        /* renamed from: c */
        public ReferenceEntry<K, V> m18810c(Object obj, int i) {
            for (ReferenceEntry<K, V> a = m18851a(i); a != null; a = a.mo18775d()) {
                if (a.mo18777c() == i) {
                    K key = a.getKey();
                    if (key == null) {
                        m18795q();
                    } else if (this.f24670a.f24622h.m19096b(obj, key)) {
                        return a;
                    }
                }
            }
            return null;
        }

        /* renamed from: a */
        public ReferenceEntry<K, V> m18830a(K k, int i, ReferenceEntry<K, V> referenceEntry) {
            EntryFactory entryFactory = this.f24670a.f24634t;
            Preconditions.m19035a(k);
            return entryFactory.mo18864a(this, k, i, referenceEntry);
        }

        /* renamed from: a */
        public ReferenceEntry<K, V> m18844a(ReferenceEntry<K, V> referenceEntry, ReferenceEntry<K, V> referenceEntry2) {
            if (referenceEntry.getKey() == null) {
                return null;
            }
            ValueReference<K, V> e = referenceEntry.mo18773e();
            V v = e.get();
            if (v == null && e.isActive()) {
                return null;
            }
            ReferenceEntry<K, V> a = this.f24670a.f24634t.mo18865a(this, referenceEntry, referenceEntry2);
            a.mo18781a(e.mo18789a(this.f24678i, v, a));
            return a;
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x003a, code lost:
            r9 = r5.mo18773e();
            r12 = r9.get();
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0042, code lost:
            if (r12 == null) goto L15;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0044, code lost:
            r2 = com.google.common.cache.RemovalCause.EXPLICIT;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x0046, code lost:
            r10 = r2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x004c, code lost:
            if (r9.isActive() == false) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x004e, code lost:
            r2 = com.google.common.cache.RemovalCause.COLLECTED;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0051, code lost:
            r11.f24673d++;
            r0.set(r1, m18843a(r4, r5, r6, r13, r12, r9, r10));
            r11.f24671b--;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x006d, code lost:
            return r12;
         */
        /* renamed from: d */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public V m18807d(java.lang.Object r12, int r13) {
            /*
                r11 = this;
                r11.lock()
                com.google.common.cache.LocalCache<K, V> r0 = r11.f24670a     // Catch: java.lang.Throwable -> L7a
                com.google.common.base.Ticker r0 = r0.f24633s     // Catch: java.lang.Throwable -> L7a
                long r0 = r0.mo18910a()     // Catch: java.lang.Throwable -> L7a
                r11.m18821b(r0)     // Catch: java.lang.Throwable -> L7a
                int r0 = r11.f24671b     // Catch: java.lang.Throwable -> L7a
                java.util.concurrent.atomic.AtomicReferenceArray<com.google.common.cache.ReferenceEntry<K, V>> r0 = r11.f24675f     // Catch: java.lang.Throwable -> L7a
                int r1 = r0.length()     // Catch: java.lang.Throwable -> L7a
                int r1 = r1 + (-1)
                r1 = r1 & r13
                java.lang.Object r2 = r0.get(r1)     // Catch: java.lang.Throwable -> L7a
                r4 = r2
                com.google.common.cache.ReferenceEntry r4 = (com.google.common.cache.ReferenceEntry) r4     // Catch: java.lang.Throwable -> L7a
                r5 = r4
            L21:
                r2 = 0
                if (r5 == 0) goto L6e
                java.lang.Object r6 = r5.getKey()     // Catch: java.lang.Throwable -> L7a
                int r3 = r5.mo18777c()     // Catch: java.lang.Throwable -> L7a
                if (r3 != r13) goto L75
                if (r6 == 0) goto L75
                com.google.common.cache.LocalCache<K, V> r3 = r11.f24670a     // Catch: java.lang.Throwable -> L7a
                com.google.common.base.Equivalence<java.lang.Object> r3 = r3.f24622h     // Catch: java.lang.Throwable -> L7a
                boolean r3 = r3.m19096b(r12, r6)     // Catch: java.lang.Throwable -> L7a
                if (r3 == 0) goto L75
                com.google.common.cache.LocalCache$ValueReference r9 = r5.mo18773e()     // Catch: java.lang.Throwable -> L7a
                java.lang.Object r12 = r9.get()     // Catch: java.lang.Throwable -> L7a
                if (r12 == 0) goto L48
                com.google.common.cache.RemovalCause r2 = com.google.common.cache.RemovalCause.EXPLICIT     // Catch: java.lang.Throwable -> L7a
            L46:
                r10 = r2
                goto L51
            L48:
                boolean r3 = r9.isActive()     // Catch: java.lang.Throwable -> L7a
                if (r3 == 0) goto L6e
                com.google.common.cache.RemovalCause r2 = com.google.common.cache.RemovalCause.COLLECTED     // Catch: java.lang.Throwable -> L7a
                goto L46
            L51:
                int r2 = r11.f24673d     // Catch: java.lang.Throwable -> L7a
                int r2 = r2 + 1
                r11.f24673d = r2     // Catch: java.lang.Throwable -> L7a
                r3 = r11
                r7 = r13
                r8 = r12
                com.google.common.cache.ReferenceEntry r13 = r3.m18843a(r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L7a
                int r2 = r11.f24671b     // Catch: java.lang.Throwable -> L7a
                int r2 = r2 + (-1)
                r0.set(r1, r13)     // Catch: java.lang.Throwable -> L7a
                r11.f24671b = r2     // Catch: java.lang.Throwable -> L7a
                r11.unlock()
                r11.m18797o()
                return r12
            L6e:
                r11.unlock()
                r11.m18797o()
                return r2
            L75:
                com.google.common.cache.ReferenceEntry r5 = r5.mo18775d()     // Catch: java.lang.Throwable -> L7a
                goto L21
            L7a:
                r12 = move-exception
                r11.unlock()
                r11.m18797o()
                throw r12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.common.cache.LocalCache.Segment.m18807d(java.lang.Object, int):java.lang.Object");
        }

        /* renamed from: c */
        public void m18813c() {
            RemovalCause removalCause;
            if (this.f24671b != 0) {
                lock();
                try {
                    m18821b(this.f24670a.f24633s.mo18910a());
                    AtomicReferenceArray<ReferenceEntry<K, V>> atomicReferenceArray = this.f24675f;
                    for (int i = 0; i < atomicReferenceArray.length(); i++) {
                        for (ReferenceEntry<K, V> referenceEntry = atomicReferenceArray.get(i); referenceEntry != null; referenceEntry = referenceEntry.mo18775d()) {
                            if (referenceEntry.mo18773e().isActive()) {
                                K key = referenceEntry.getKey();
                                V v = referenceEntry.mo18773e().get();
                                if (!(key == null || v == null)) {
                                    removalCause = RemovalCause.EXPLICIT;
                                    m18828a(key, referenceEntry.mo18777c(), v, referenceEntry.mo18773e().mo18788b(), removalCause);
                                }
                                removalCause = RemovalCause.COLLECTED;
                                m18828a(key, referenceEntry.mo18777c(), v, referenceEntry.mo18773e().mo18788b(), removalCause);
                            }
                        }
                    }
                    for (int i2 = 0; i2 < atomicReferenceArray.length(); i2++) {
                        atomicReferenceArray.set(i2, null);
                    }
                    m18806e();
                    this.f24681l.clear();
                    this.f24682m.clear();
                    this.f24680k.set(0);
                    this.f24673d++;
                    this.f24671b = 0;
                } finally {
                    unlock();
                    m18797o();
                }
            }
        }

        /* renamed from: a */
        public void m18840a(ReferenceEntry<K, V> referenceEntry, K k, V v, long j) {
            ValueReference<K, V> e = referenceEntry.mo18773e();
            int a = this.f24670a.f24627m.mo18756a(k, v);
            Preconditions.m19018b(a >= 0, "Weights must be non-negative");
            referenceEntry.mo18781a(this.f24670a.f24625k.mo18794a(this, referenceEntry, v, a));
            m18847a((ReferenceEntry) referenceEntry, a, j);
            e.mo18791a(v);
        }

        /* renamed from: b */
        public V m18816b(K k, int i, CacheLoader<? super K, V> cacheLoader) throws ExecutionException {
            LoadingValueReference<K, V> loadingValueReference;
            ValueReference<K, V> valueReference;
            boolean z;
            V b;
            lock();
            try {
                long a = this.f24670a.f24633s.mo18910a();
                m18821b(a);
                int i2 = this.f24671b - 1;
                AtomicReferenceArray<ReferenceEntry<K, V>> atomicReferenceArray = this.f24675f;
                int length = i & (atomicReferenceArray.length() - 1);
                ReferenceEntry<K, V> referenceEntry = atomicReferenceArray.get(length);
                ReferenceEntry<K, V> referenceEntry2 = referenceEntry;
                while (true) {
                    loadingValueReference = null;
                    if (referenceEntry2 == null) {
                        valueReference = null;
                        break;
                    }
                    K key = referenceEntry2.getKey();
                    if (referenceEntry2.mo18777c() != i || key == null || !this.f24670a.f24622h.m19096b(k, key)) {
                        referenceEntry2 = referenceEntry2.mo18775d();
                    } else {
                        ValueReference<K, V> e = referenceEntry2.mo18773e();
                        if (e.isLoading()) {
                            z = false;
                            valueReference = e;
                        } else {
                            V v = e.get();
                            if (v == null) {
                                m18828a(key, i, v, e.mo18788b(), RemovalCause.COLLECTED);
                            } else if (this.f24670a.m18893b(referenceEntry2, a)) {
                                m18828a(key, i, v, e.mo18788b(), RemovalCause.EXPIRED);
                            } else {
                                m18819b(referenceEntry2, a);
                                this.f24683n.mo18914a(1);
                                return v;
                            }
                            this.f24681l.remove(referenceEntry2);
                            this.f24682m.remove(referenceEntry2);
                            this.f24671b = i2;
                            valueReference = e;
                        }
                    }
                }
                z = true;
                if (z) {
                    loadingValueReference = new LoadingValueReference<>();
                    if (referenceEntry2 == null) {
                        referenceEntry2 = m18830a((Segment<K, V>) k, i, (ReferenceEntry<Segment<K, V>, V>) referenceEntry);
                        referenceEntry2.mo18781a(loadingValueReference);
                        atomicReferenceArray.set(length, referenceEntry2);
                    } else {
                        referenceEntry2.mo18781a(loadingValueReference);
                    }
                }
                if (!z) {
                    return m18841a((ReferenceEntry<ReferenceEntry<K, V>, V>) referenceEntry2, (ReferenceEntry<K, V>) k, (ValueReference<ReferenceEntry<K, V>, V>) valueReference);
                }
                try {
                    synchronized (referenceEntry2) {
                        b = m18815b(k, i, loadingValueReference, cacheLoader);
                    }
                    return b;
                } finally {
                    this.f24683n.mo18912b(1);
                }
            } finally {
                unlock();
                m18797o();
            }
        }

        /* renamed from: a */
        public V m18837a(K k, int i, CacheLoader<? super K, V> cacheLoader) throws ExecutionException {
            ReferenceEntry<K, V> c;
            Preconditions.m19035a(k);
            Preconditions.m19035a(cacheLoader);
            try {
                try {
                    if (!(this.f24671b == 0 || (c = m18810c(k, i)) == null)) {
                        long a = this.f24670a.f24633s.mo18910a();
                        V a2 = m18845a(c, a);
                        if (a2 != null) {
                            m18811c(c, a);
                            this.f24683n.mo18914a(1);
                            return m18842a(c, k, i, a2, a, cacheLoader);
                        }
                        ValueReference<K, V> e = c.mo18773e();
                        if (e.isLoading()) {
                            return m18841a((ReferenceEntry<ReferenceEntry<K, V>, V>) c, (ReferenceEntry<K, V>) k, (ValueReference<ReferenceEntry<K, V>, V>) e);
                        }
                    }
                    return m18816b((Segment<K, V>) k, i, (CacheLoader<? super Segment<K, V>, V>) cacheLoader);
                } catch (ExecutionException e2) {
                    Throwable cause = e2.getCause();
                    if (cause instanceof Error) {
                        throw new ExecutionError((Error) cause);
                    } else if (cause instanceof RuntimeException) {
                        throw new UncheckedExecutionException(cause);
                    } else {
                        throw e2;
                    }
                }
            } finally {
                m18798n();
            }
        }

        /* renamed from: c */
        public void m18812c(long j) {
            if (tryLock()) {
                try {
                    m18802i();
                    m18850a(j);
                    this.f24680k.set(0);
                } finally {
                    unlock();
                }
            }
        }

        /* renamed from: a */
        public V m18841a(ReferenceEntry<K, V> referenceEntry, K k, ValueReference<K, V> valueReference) throws ExecutionException {
            if (valueReference.isLoading()) {
                Preconditions.m19016b(!Thread.holdsLock(referenceEntry), "Recursive load of: %s", k);
                try {
                    V c = valueReference.mo18790c();
                    if (c != null) {
                        m18811c(referenceEntry, this.f24670a.f24633s.mo18910a());
                        return c;
                    }
                    throw new CacheLoader.InvalidCacheLoadException("CacheLoader returned null for key " + k + ".");
                } finally {
                    this.f24683n.mo18912b(1);
                }
            } else {
                throw new AssertionError();
            }
        }

        /* renamed from: a */
        public ListenableFuture<V> m18834a(final K k, final int i, final LoadingValueReference<K, V> loadingValueReference, CacheLoader<? super K, V> cacheLoader) {
            final ListenableFuture<V> a = loadingValueReference.m18858a(k, cacheLoader);
            a.mo16792a(new Runnable() { // from class: com.google.common.cache.LocalCache.Segment.1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Segment.this.m18833a((Segment) k, i, (LoadingValueReference<Segment, V>) loadingValueReference, a);
                    } catch (Throwable th) {
                        LocalCache.f24615a.log(Level.WARNING, "Exception thrown during refresh", th);
                        loadingValueReference.m18855b(th);
                    }
                }
            }, MoreExecutors.m16777a());
            return a;
        }

        /* renamed from: b */
        public V m18815b(K k, int i, LoadingValueReference<K, V> loadingValueReference, CacheLoader<? super K, V> cacheLoader) throws ExecutionException {
            return m18833a((Segment<K, V>) k, i, (LoadingValueReference<Segment<K, V>, V>) loadingValueReference, (ListenableFuture) loadingValueReference.m18858a(k, cacheLoader));
        }

        /* renamed from: a */
        public V m18833a(K k, int i, LoadingValueReference<K, V> loadingValueReference, ListenableFuture<V> listenableFuture) throws ExecutionException {
            V v;
            Throwable th;
            try {
                v = (V) Uninterruptibles.m16704a(listenableFuture);
                try {
                    if (v != null) {
                        this.f24683n.mo18911b(loadingValueReference.m18854d());
                        m18832a((Segment<K, V>) k, i, (LoadingValueReference<Segment<K, V>, LoadingValueReference<K, V>>) loadingValueReference, (LoadingValueReference<K, V>) v);
                        if (v == null) {
                            this.f24683n.mo18913a(loadingValueReference.m18854d());
                            m18835a((Segment<K, V>) k, i, (LoadingValueReference<Segment<K, V>, V>) loadingValueReference);
                        }
                        return v;
                    }
                    throw new CacheLoader.InvalidCacheLoadException("CacheLoader returned null for key " + k + ".");
                } catch (Throwable th2) {
                    th = th2;
                    if (v == null) {
                        this.f24683n.mo18913a(loadingValueReference.m18854d());
                        m18835a((Segment<K, V>) k, i, (LoadingValueReference<Segment<K, V>, V>) loadingValueReference);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                v = null;
            }
        }

        /* renamed from: b */
        public void m18819b(ReferenceEntry<K, V> referenceEntry, long j) {
            if (this.f24670a.m18881j()) {
                referenceEntry.mo18782a(j);
            }
            this.f24682m.add(referenceEntry);
        }

        /* renamed from: b */
        public V m18814b(K k, int i, V v) {
            lock();
            try {
                long a = this.f24670a.f24633s.mo18910a();
                m18821b(a);
                AtomicReferenceArray<ReferenceEntry<K, V>> atomicReferenceArray = this.f24675f;
                int length = i & (atomicReferenceArray.length() - 1);
                ReferenceEntry<K, V> referenceEntry = atomicReferenceArray.get(length);
                ReferenceEntry<K, V> referenceEntry2 = referenceEntry;
                while (true) {
                    if (referenceEntry2 == null) {
                        break;
                    }
                    K key = referenceEntry2.getKey();
                    if (referenceEntry2.mo18777c() == i && key != null) {
                        if (this.f24670a.f24622h.m19096b(k, key)) {
                            ValueReference<K, V> e = referenceEntry2.mo18773e();
                            V v2 = e.get();
                            if (v2 != null) {
                                this.f24673d++;
                                m18828a(k, i, v2, e.mo18788b(), RemovalCause.REPLACED);
                                m18840a((ReferenceEntry<ReferenceEntry<K, V>, K>) referenceEntry2, (ReferenceEntry<K, V>) k, (K) v, a);
                                m18849a(referenceEntry2);
                                return v2;
                            } else if (e.isActive()) {
                                int i2 = this.f24671b;
                                this.f24673d++;
                                atomicReferenceArray.set(length, m18843a(referenceEntry, referenceEntry2, key, i, v2, e, RemovalCause.COLLECTED));
                                this.f24671b--;
                            }
                        }
                    }
                    referenceEntry2 = referenceEntry2.mo18775d();
                }
                return null;
            } finally {
                unlock();
                m18797o();
            }
        }

        /* renamed from: a */
        public V m18842a(ReferenceEntry<K, V> referenceEntry, K k, int i, V v, long j, CacheLoader<? super K, V> cacheLoader) {
            V a;
            return (!this.f24670a.m18878m() || j - referenceEntry.mo18768j() <= this.f24670a.f24630p || referenceEntry.mo18773e().isLoading() || (a = m18836a((Segment<K, V>) k, i, (CacheLoader<? super Segment<K, V>, V>) cacheLoader, true)) == null) ? v : a;
        }

        /* renamed from: a */
        public V m18836a(K k, int i, CacheLoader<? super K, V> cacheLoader, boolean z) {
            LoadingValueReference<K, V> a = m18825a((Segment<K, V>) k, i, z);
            if (a == null) {
                return null;
            }
            ListenableFuture<V> a2 = m18834a((Segment<K, V>) k, i, (LoadingValueReference<Segment<K, V>, V>) a, (CacheLoader<? super Segment<K, V>, V>) cacheLoader);
            if (a2.isDone()) {
                try {
                    return (V) Uninterruptibles.m16704a(a2);
                } catch (Throwable unused) {
                }
            }
            return null;
        }

        /* renamed from: a */
        public LoadingValueReference<K, V> m18825a(K k, int i, boolean z) {
            lock();
            try {
                long a = this.f24670a.f24633s.mo18910a();
                m18821b(a);
                AtomicReferenceArray<ReferenceEntry<K, V>> atomicReferenceArray = this.f24675f;
                int length = (atomicReferenceArray.length() - 1) & i;
                ReferenceEntry<K, V> referenceEntry = atomicReferenceArray.get(length);
                for (ReferenceEntry<K, V> referenceEntry2 = referenceEntry; referenceEntry2 != null; referenceEntry2 = referenceEntry2.mo18775d()) {
                    K key = referenceEntry2.getKey();
                    if (referenceEntry2.mo18777c() == i && key != null && this.f24670a.f24622h.m19096b(k, key)) {
                        ValueReference<K, V> e = referenceEntry2.mo18773e();
                        if (!e.isLoading() && (!z || a - referenceEntry2.mo18768j() >= this.f24670a.f24630p)) {
                            this.f24673d++;
                            LoadingValueReference<K, V> loadingValueReference = new LoadingValueReference<>(e);
                            referenceEntry2.mo18781a(loadingValueReference);
                            return loadingValueReference;
                        }
                        return null;
                    }
                }
                this.f24673d++;
                LoadingValueReference<K, V> loadingValueReference2 = new LoadingValueReference<>();
                ReferenceEntry<K, V> a2 = m18830a((Segment<K, V>) k, i, (ReferenceEntry<Segment<K, V>, V>) referenceEntry);
                a2.mo18781a(loadingValueReference2);
                atomicReferenceArray.set(length, a2);
                return loadingValueReference2;
            } finally {
                unlock();
                m18797o();
            }
        }

        /* renamed from: b */
        public ReferenceEntry<K, V> m18818b(ReferenceEntry<K, V> referenceEntry, ReferenceEntry<K, V> referenceEntry2) {
            int i = this.f24671b;
            ReferenceEntry<K, V> d = referenceEntry2.mo18775d();
            while (referenceEntry != referenceEntry2) {
                ReferenceEntry<K, V> a = m18844a(referenceEntry, d);
                if (a != null) {
                    d = a;
                } else {
                    m18820b(referenceEntry);
                    i--;
                }
                referenceEntry = referenceEntry.mo18775d();
            }
            this.f24671b = i;
            return d;
        }

        /* renamed from: b */
        public void m18820b(ReferenceEntry<K, V> referenceEntry) {
            m18828a(referenceEntry.getKey(), referenceEntry.mo18777c(), referenceEntry.mo18773e().get(), referenceEntry.mo18773e().mo18788b(), RemovalCause.COLLECTED);
            this.f24681l.remove(referenceEntry);
            this.f24682m.remove(referenceEntry);
        }

        /* renamed from: a */
        public void m18847a(ReferenceEntry<K, V> referenceEntry, int i, long j) {
            m18803h();
            this.f24672c += i;
            if (this.f24670a.m18881j()) {
                referenceEntry.mo18782a(j);
            }
            if (this.f24670a.m18879l()) {
                referenceEntry.mo18779b(j);
            }
            this.f24682m.add(referenceEntry);
            this.f24681l.add(referenceEntry);
        }

        /* renamed from: b */
        public void m18821b(long j) {
            m18812c(j);
        }

        /* renamed from: b */
        public void m18823b() {
            m18812c(this.f24670a.f24633s.mo18910a());
            m18796p();
        }

        /* renamed from: a */
        public void m18850a(long j) {
            ReferenceEntry<K, V> peek;
            ReferenceEntry<K, V> peek2;
            m18803h();
            do {
                peek = this.f24681l.peek();
                if (peek == null || !this.f24670a.m18893b(peek, j)) {
                    do {
                        peek2 = this.f24682m.peek();
                        if (peek2 == null || !this.f24670a.m18893b(peek2, j)) {
                            return;
                        }
                    } while (m18846a((ReferenceEntry) peek2, peek2.mo18777c(), RemovalCause.EXPIRED));
                    throw new AssertionError();
                }
            } while (m18846a((ReferenceEntry) peek, peek.mo18777c(), RemovalCause.EXPIRED));
            throw new AssertionError();
        }

        /* renamed from: a */
        public void m18828a(K k, int i, V v, int i2, RemovalCause removalCause) {
            this.f24672c -= i2;
            if (removalCause.mo18766c()) {
                this.f24683n.mo18915a();
            }
            if (this.f24670a.f24631q != LocalCache.f24617c) {
                this.f24670a.f24631q.offer(RemovalNotification.m18764a(k, v, removalCause));
            }
        }

        /* renamed from: a */
        public void m18849a(ReferenceEntry<K, V> referenceEntry) {
            if (this.f24670a.m18889c()) {
                m18803h();
                if (referenceEntry.mo18773e().mo18788b() <= this.f24676g || m18846a((ReferenceEntry) referenceEntry, referenceEntry.mo18777c(), RemovalCause.SIZE)) {
                    while (this.f24672c > this.f24676g) {
                        ReferenceEntry<K, V> m = m18799m();
                        if (!m18846a((ReferenceEntry) m, m.mo18777c(), RemovalCause.SIZE)) {
                            throw new AssertionError();
                        }
                    }
                    return;
                }
                throw new AssertionError();
            }
        }

        /* renamed from: a */
        public ReferenceEntry<K, V> m18851a(int i) {
            AtomicReferenceArray<ReferenceEntry<K, V>> atomicReferenceArray = this.f24675f;
            return atomicReferenceArray.get(i & (atomicReferenceArray.length() - 1));
        }

        /* renamed from: a */
        public ReferenceEntry<K, V> m18838a(Object obj, int i, long j) {
            ReferenceEntry<K, V> c = m18810c(obj, i);
            if (c == null) {
                return null;
            }
            if (!this.f24670a.m18893b(c, j)) {
                return c;
            }
            m18808d(j);
            return null;
        }

        /* renamed from: a */
        public V m18845a(ReferenceEntry<K, V> referenceEntry, long j) {
            if (referenceEntry.getKey() == null) {
                m18795q();
                return null;
            }
            V v = referenceEntry.mo18773e().get();
            if (v == null) {
                m18795q();
                return null;
            } else if (!this.f24670a.m18893b(referenceEntry, j)) {
                return v;
            } else {
                m18808d(j);
                return null;
            }
        }

        /* renamed from: a */
        public boolean m18839a(Object obj, int i) {
            try {
                boolean z = false;
                if (this.f24671b == 0) {
                    return false;
                }
                ReferenceEntry<K, V> a = m18838a(obj, i, this.f24670a.f24633s.mo18910a());
                if (a == null) {
                    return false;
                }
                if (a.mo18773e().get() != null) {
                    z = true;
                }
                return z;
            } finally {
                m18798n();
            }
        }

        /* renamed from: a */
        public V m18826a(K k, int i, V v, boolean z) {
            int i2;
            lock();
            try {
                long a = this.f24670a.f24633s.mo18910a();
                m18821b(a);
                if (this.f24671b + 1 > this.f24674e) {
                    m18800l();
                    int i3 = this.f24671b;
                }
                AtomicReferenceArray<ReferenceEntry<K, V>> atomicReferenceArray = this.f24675f;
                int length = i & (atomicReferenceArray.length() - 1);
                ReferenceEntry<K, V> referenceEntry = atomicReferenceArray.get(length);
                ReferenceEntry<K, V> referenceEntry2 = referenceEntry;
                while (true) {
                    if (referenceEntry2 == null) {
                        this.f24673d++;
                        ReferenceEntry<K, V> a2 = m18830a((Segment<K, V>) k, i, (ReferenceEntry<Segment<K, V>, V>) referenceEntry);
                        m18840a((ReferenceEntry<ReferenceEntry<K, V>, K>) a2, (ReferenceEntry<K, V>) k, (K) v, a);
                        atomicReferenceArray.set(length, a2);
                        this.f24671b++;
                        m18849a(a2);
                        break;
                    }
                    K key = referenceEntry2.getKey();
                    if (referenceEntry2.mo18777c() != i || key == null || !this.f24670a.f24622h.m19096b(k, key)) {
                        referenceEntry2 = referenceEntry2.mo18775d();
                    } else {
                        ValueReference<K, V> e = referenceEntry2.mo18773e();
                        V v2 = e.get();
                        if (v2 == null) {
                            this.f24673d++;
                            if (e.isActive()) {
                                m18828a(k, i, v2, e.mo18788b(), RemovalCause.COLLECTED);
                                m18840a((ReferenceEntry<ReferenceEntry<K, V>, K>) referenceEntry2, (ReferenceEntry<K, V>) k, (K) v, a);
                                i2 = this.f24671b;
                            } else {
                                m18840a((ReferenceEntry<ReferenceEntry<K, V>, K>) referenceEntry2, (ReferenceEntry<K, V>) k, (K) v, a);
                                i2 = this.f24671b + 1;
                            }
                            this.f24671b = i2;
                            m18849a(referenceEntry2);
                        } else {
                            if (z) {
                                m18819b(referenceEntry2, a);
                            } else {
                                this.f24673d++;
                                m18828a(k, i, v2, e.mo18788b(), RemovalCause.REPLACED);
                                m18840a((ReferenceEntry<ReferenceEntry<K, V>, K>) referenceEntry2, (ReferenceEntry<K, V>) k, (K) v, a);
                                m18849a(referenceEntry2);
                            }
                            return v2;
                        }
                    }
                }
                return null;
            } finally {
                unlock();
                m18797o();
            }
        }

        /* renamed from: a */
        public boolean m18827a(K k, int i, V v, V v2) {
            lock();
            try {
                long a = this.f24670a.f24633s.mo18910a();
                m18821b(a);
                AtomicReferenceArray<ReferenceEntry<K, V>> atomicReferenceArray = this.f24675f;
                int length = i & (atomicReferenceArray.length() - 1);
                ReferenceEntry<K, V> referenceEntry = atomicReferenceArray.get(length);
                ReferenceEntry<K, V> referenceEntry2 = referenceEntry;
                while (true) {
                    if (referenceEntry2 == null) {
                        break;
                    }
                    K key = referenceEntry2.getKey();
                    if (referenceEntry2.mo18777c() == i && key != null) {
                        if (this.f24670a.f24622h.m19096b(k, key)) {
                            ValueReference<K, V> e = referenceEntry2.mo18773e();
                            V v3 = e.get();
                            if (v3 == null) {
                                if (e.isActive()) {
                                    int i2 = this.f24671b;
                                    this.f24673d++;
                                    atomicReferenceArray.set(length, m18843a(referenceEntry, referenceEntry2, key, i, v3, e, RemovalCause.COLLECTED));
                                    this.f24671b--;
                                }
                            } else if (this.f24670a.f24623i.m19096b(v, v3)) {
                                this.f24673d++;
                                m18828a(k, i, v3, e.mo18788b(), RemovalCause.REPLACED);
                                m18840a((ReferenceEntry<ReferenceEntry<K, V>, K>) referenceEntry2, (ReferenceEntry<K, V>) k, (K) v2, a);
                                m18849a(referenceEntry2);
                                return true;
                            } else {
                                m18819b(referenceEntry2, a);
                            }
                        }
                    }
                    referenceEntry2 = referenceEntry2.mo18775d();
                }
                return false;
            } finally {
                unlock();
                m18797o();
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x003a, code lost:
            r10 = r6.mo18773e();
            r9 = r10.get();
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x004a, code lost:
            if (r12.f24670a.f24623i.m19096b(r15, r9) == false) goto L14;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x004c, code lost:
            r13 = com.google.common.cache.RemovalCause.EXPLICIT;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x004f, code lost:
            if (r9 != null) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0055, code lost:
            if (r10.isActive() == false) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0057, code lost:
            r13 = com.google.common.cache.RemovalCause.COLLECTED;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0059, code lost:
            r12.f24673d++;
            r0.set(r1, m18843a(r5, r6, r7, r14, r9, r10, r13));
            r12.f24671b--;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x006f, code lost:
            if (r13 != com.google.common.cache.RemovalCause.EXPLICIT) goto L20;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0072, code lost:
            r2 = false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0079, code lost:
            return r2;
         */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean m18829a(java.lang.Object r13, int r14, java.lang.Object r15) {
            /*
                r12 = this;
                r12.lock()
                com.google.common.cache.LocalCache<K, V> r0 = r12.f24670a     // Catch: java.lang.Throwable -> L86
                com.google.common.base.Ticker r0 = r0.f24633s     // Catch: java.lang.Throwable -> L86
                long r0 = r0.mo18910a()     // Catch: java.lang.Throwable -> L86
                r12.m18821b(r0)     // Catch: java.lang.Throwable -> L86
                int r0 = r12.f24671b     // Catch: java.lang.Throwable -> L86
                java.util.concurrent.atomic.AtomicReferenceArray<com.google.common.cache.ReferenceEntry<K, V>> r0 = r12.f24675f     // Catch: java.lang.Throwable -> L86
                int r1 = r0.length()     // Catch: java.lang.Throwable -> L86
                r2 = 1
                int r1 = r1 - r2
                r1 = r1 & r14
                java.lang.Object r3 = r0.get(r1)     // Catch: java.lang.Throwable -> L86
                r5 = r3
                com.google.common.cache.ReferenceEntry r5 = (com.google.common.cache.ReferenceEntry) r5     // Catch: java.lang.Throwable -> L86
                r6 = r5
            L21:
                r3 = 0
                if (r6 == 0) goto L7a
                java.lang.Object r7 = r6.getKey()     // Catch: java.lang.Throwable -> L86
                int r4 = r6.mo18777c()     // Catch: java.lang.Throwable -> L86
                if (r4 != r14) goto L81
                if (r7 == 0) goto L81
                com.google.common.cache.LocalCache<K, V> r4 = r12.f24670a     // Catch: java.lang.Throwable -> L86
                com.google.common.base.Equivalence<java.lang.Object> r4 = r4.f24622h     // Catch: java.lang.Throwable -> L86
                boolean r4 = r4.m19096b(r13, r7)     // Catch: java.lang.Throwable -> L86
                if (r4 == 0) goto L81
                com.google.common.cache.LocalCache$ValueReference r10 = r6.mo18773e()     // Catch: java.lang.Throwable -> L86
                java.lang.Object r9 = r10.get()     // Catch: java.lang.Throwable -> L86
                com.google.common.cache.LocalCache<K, V> r13 = r12.f24670a     // Catch: java.lang.Throwable -> L86
                com.google.common.base.Equivalence<java.lang.Object> r13 = r13.f24623i     // Catch: java.lang.Throwable -> L86
                boolean r13 = r13.m19096b(r15, r9)     // Catch: java.lang.Throwable -> L86
                if (r13 == 0) goto L4f
                com.google.common.cache.RemovalCause r13 = com.google.common.cache.RemovalCause.EXPLICIT     // Catch: java.lang.Throwable -> L86
                goto L59
            L4f:
                if (r9 != 0) goto L7a
                boolean r13 = r10.isActive()     // Catch: java.lang.Throwable -> L86
                if (r13 == 0) goto L7a
                com.google.common.cache.RemovalCause r13 = com.google.common.cache.RemovalCause.COLLECTED     // Catch: java.lang.Throwable -> L86
            L59:
                int r15 = r12.f24673d     // Catch: java.lang.Throwable -> L86
                int r15 = r15 + r2
                r12.f24673d = r15     // Catch: java.lang.Throwable -> L86
                r4 = r12
                r8 = r14
                r11 = r13
                com.google.common.cache.ReferenceEntry r14 = r4.m18843a(r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L86
                int r15 = r12.f24671b     // Catch: java.lang.Throwable -> L86
                int r15 = r15 - r2
                r0.set(r1, r14)     // Catch: java.lang.Throwable -> L86
                r12.f24671b = r15     // Catch: java.lang.Throwable -> L86
                com.google.common.cache.RemovalCause r14 = com.google.common.cache.RemovalCause.EXPLICIT     // Catch: java.lang.Throwable -> L86
                if (r13 != r14) goto L72
                goto L73
            L72:
                r2 = 0
            L73:
                r12.unlock()
                r12.m18797o()
                return r2
            L7a:
                r12.unlock()
                r12.m18797o()
                return r3
            L81:
                com.google.common.cache.ReferenceEntry r6 = r6.mo18775d()     // Catch: java.lang.Throwable -> L86
                goto L21
            L86:
                r13 = move-exception
                r12.unlock()
                r12.m18797o()
                throw r13
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.common.cache.LocalCache.Segment.m18829a(java.lang.Object, int, java.lang.Object):boolean");
        }

        /* renamed from: a */
        public boolean m18832a(K k, int i, LoadingValueReference<K, V> loadingValueReference, V v) {
            lock();
            try {
                long a = this.f24670a.f24633s.mo18910a();
                m18821b(a);
                int i2 = this.f24671b + 1;
                if (i2 > this.f24674e) {
                    m18800l();
                    i2 = this.f24671b + 1;
                }
                int i3 = i2;
                AtomicReferenceArray<ReferenceEntry<K, V>> atomicReferenceArray = this.f24675f;
                int length = i & (atomicReferenceArray.length() - 1);
                ReferenceEntry<K, V> referenceEntry = atomicReferenceArray.get(length);
                ReferenceEntry<K, V> referenceEntry2 = referenceEntry;
                while (true) {
                    if (referenceEntry2 == null) {
                        this.f24673d++;
                        ReferenceEntry<K, V> a2 = m18830a((Segment<K, V>) k, i, (ReferenceEntry<Segment<K, V>, V>) referenceEntry);
                        m18840a((ReferenceEntry<ReferenceEntry<K, V>, K>) a2, (ReferenceEntry<K, V>) k, (K) v, a);
                        atomicReferenceArray.set(length, a2);
                        this.f24671b = i3;
                        m18849a(a2);
                        break;
                    }
                    K key = referenceEntry2.getKey();
                    if (referenceEntry2.mo18777c() != i || key == null || !this.f24670a.f24622h.m19096b(k, key)) {
                        referenceEntry2 = referenceEntry2.mo18775d();
                    } else {
                        ValueReference<K, V> e = referenceEntry2.mo18773e();
                        V v2 = e.get();
                        if (loadingValueReference != e && (v2 != null || e == LocalCache.f24616b)) {
                            m18828a(k, i, v, 0, RemovalCause.REPLACED);
                            return false;
                        }
                        this.f24673d++;
                        if (loadingValueReference.isActive()) {
                            m18828a(k, i, v2, loadingValueReference.mo18788b(), v2 == null ? RemovalCause.COLLECTED : RemovalCause.REPLACED);
                            i3--;
                        }
                        m18840a((ReferenceEntry<ReferenceEntry<K, V>, K>) referenceEntry2, (ReferenceEntry<K, V>) k, (K) v, a);
                        this.f24671b = i3;
                        m18849a(referenceEntry2);
                    }
                }
                return true;
            } finally {
                unlock();
                m18797o();
            }
        }

        /* renamed from: a */
        public ReferenceEntry<K, V> m18843a(ReferenceEntry<K, V> referenceEntry, ReferenceEntry<K, V> referenceEntry2, K k, int i, V v, ValueReference<K, V> valueReference, RemovalCause removalCause) {
            m18828a(k, i, v, valueReference.mo18788b(), removalCause);
            this.f24681l.remove(referenceEntry2);
            this.f24682m.remove(referenceEntry2);
            if (!valueReference.isLoading()) {
                return m18818b(referenceEntry, referenceEntry2);
            }
            valueReference.mo18791a(null);
            return referenceEntry;
        }

        /* renamed from: a */
        public boolean m18848a(ReferenceEntry<K, V> referenceEntry, int i) {
            lock();
            try {
                int i2 = this.f24671b;
                AtomicReferenceArray<ReferenceEntry<K, V>> atomicReferenceArray = this.f24675f;
                int length = (atomicReferenceArray.length() - 1) & i;
                ReferenceEntry<K, V> referenceEntry2 = atomicReferenceArray.get(length);
                for (ReferenceEntry<K, V> referenceEntry3 = referenceEntry2; referenceEntry3 != null; referenceEntry3 = referenceEntry3.mo18775d()) {
                    if (referenceEntry3 == referenceEntry) {
                        this.f24673d++;
                        atomicReferenceArray.set(length, m18843a(referenceEntry2, referenceEntry3, referenceEntry3.getKey(), i, referenceEntry3.mo18773e().get(), referenceEntry3.mo18773e(), RemovalCause.COLLECTED));
                        this.f24671b--;
                        return true;
                    }
                }
                return false;
            } finally {
                unlock();
                m18797o();
            }
        }

        /* renamed from: a */
        public boolean m18831a(K k, int i, ValueReference<K, V> valueReference) {
            lock();
            try {
                int i2 = this.f24671b;
                AtomicReferenceArray<ReferenceEntry<K, V>> atomicReferenceArray = this.f24675f;
                int length = (atomicReferenceArray.length() - 1) & i;
                ReferenceEntry<K, V> referenceEntry = atomicReferenceArray.get(length);
                for (ReferenceEntry<K, V> referenceEntry2 = referenceEntry; referenceEntry2 != null; referenceEntry2 = referenceEntry2.mo18775d()) {
                    K key = referenceEntry2.getKey();
                    if (referenceEntry2.mo18777c() == i && key != null && this.f24670a.f24622h.m19096b(k, key)) {
                        if (referenceEntry2.mo18773e() == valueReference) {
                            this.f24673d++;
                            atomicReferenceArray.set(length, m18843a(referenceEntry, referenceEntry2, key, i, valueReference.get(), valueReference, RemovalCause.COLLECTED));
                            this.f24671b--;
                            return true;
                        } else {
                            unlock();
                            if (!isHeldByCurrentThread()) {
                                m18797o();
                            }
                            return false;
                        }
                    }
                }
                unlock();
                if (!isHeldByCurrentThread()) {
                    m18797o();
                }
                return false;
            } finally {
                unlock();
                if (!isHeldByCurrentThread()) {
                    m18797o();
                }
            }
        }

        /* renamed from: a */
        public boolean m18835a(K k, int i, LoadingValueReference<K, V> loadingValueReference) {
            lock();
            try {
                AtomicReferenceArray<ReferenceEntry<K, V>> atomicReferenceArray = this.f24675f;
                int length = (atomicReferenceArray.length() - 1) & i;
                ReferenceEntry<K, V> referenceEntry = atomicReferenceArray.get(length);
                ReferenceEntry<K, V> referenceEntry2 = referenceEntry;
                while (true) {
                    if (referenceEntry2 == null) {
                        break;
                    }
                    K key = referenceEntry2.getKey();
                    if (referenceEntry2.mo18777c() != i || key == null || !this.f24670a.f24622h.m19096b(k, key)) {
                        referenceEntry2 = referenceEntry2.mo18775d();
                    } else if (referenceEntry2.mo18773e() == loadingValueReference) {
                        if (loadingValueReference.isActive()) {
                            referenceEntry2.mo18781a(loadingValueReference.m18853e());
                        } else {
                            atomicReferenceArray.set(length, m18818b(referenceEntry, referenceEntry2));
                        }
                        return true;
                    }
                }
                return false;
            } finally {
                unlock();
                m18797o();
            }
        }

        @VisibleForTesting
        /* renamed from: a */
        public boolean m18846a(ReferenceEntry<K, V> referenceEntry, int i, RemovalCause removalCause) {
            int i2 = this.f24671b;
            AtomicReferenceArray<ReferenceEntry<K, V>> atomicReferenceArray = this.f24675f;
            int length = (atomicReferenceArray.length() - 1) & i;
            ReferenceEntry<K, V> referenceEntry2 = atomicReferenceArray.get(length);
            for (ReferenceEntry<K, V> referenceEntry3 = referenceEntry2; referenceEntry3 != null; referenceEntry3 = referenceEntry3.mo18775d()) {
                if (referenceEntry3 == referenceEntry) {
                    this.f24673d++;
                    atomicReferenceArray.set(length, m18843a(referenceEntry2, referenceEntry3, referenceEntry3.getKey(), i, referenceEntry3.mo18773e().get(), referenceEntry3.mo18773e(), removalCause));
                    this.f24671b--;
                    return true;
                }
            }
            return false;
        }
    }

    /* loaded from: classes.dex */
    static class SoftValueReference<K, V> extends SoftReference<V> implements ValueReference<K, V> {

        /* renamed from: a */
        public final ReferenceEntry<K, V> f24688a;

        public SoftValueReference(ReferenceQueue<V> referenceQueue, V v, ReferenceEntry<K, V> referenceEntry) {
            super(v, referenceQueue);
            this.f24688a = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        /* renamed from: a */
        public ReferenceEntry<K, V> mo18792a() {
            return this.f24688a;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        /* renamed from: a */
        public void mo18791a(V v) {
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        /* renamed from: b */
        public int mo18788b() {
            return 1;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        /* renamed from: c */
        public V mo18790c() {
            return get();
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public boolean isActive() {
            return true;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public boolean isLoading() {
            return false;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        /* renamed from: a */
        public ValueReference<K, V> mo18789a(ReferenceQueue<V> referenceQueue, V v, ReferenceEntry<K, V> referenceEntry) {
            return new SoftValueReference(referenceQueue, v, referenceEntry);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public enum Strength {
        STRONG { // from class: com.google.common.cache.LocalCache.Strength.1
            @Override // com.google.common.cache.LocalCache.Strength
            /* renamed from: a */
            public <K, V> ValueReference<K, V> mo18794a(Segment<K, V> segment, ReferenceEntry<K, V> referenceEntry, V v, int i) {
                return i == 1 ? new StrongValueReference(v) : new WeightedStrongValueReference(v, i);
            }

            @Override // com.google.common.cache.LocalCache.Strength
            /* renamed from: c */
            public Equivalence<Object> mo18793c() {
                return Equivalence.m19098b();
            }
        },
        SOFT { // from class: com.google.common.cache.LocalCache.Strength.2
            @Override // com.google.common.cache.LocalCache.Strength
            /* renamed from: a */
            public <K, V> ValueReference<K, V> mo18794a(Segment<K, V> segment, ReferenceEntry<K, V> referenceEntry, V v, int i) {
                return i == 1 ? new SoftValueReference(segment.f24678i, v, referenceEntry) : new WeightedSoftValueReference(segment.f24678i, v, referenceEntry, i);
            }

            @Override // com.google.common.cache.LocalCache.Strength
            /* renamed from: c */
            public Equivalence<Object> mo18793c() {
                return Equivalence.m19095c();
            }
        },
        WEAK { // from class: com.google.common.cache.LocalCache.Strength.3
            @Override // com.google.common.cache.LocalCache.Strength
            /* renamed from: a */
            public <K, V> ValueReference<K, V> mo18794a(Segment<K, V> segment, ReferenceEntry<K, V> referenceEntry, V v, int i) {
                return i == 1 ? new WeakValueReference(segment.f24678i, v, referenceEntry) : new WeightedWeakValueReference(segment.f24678i, v, referenceEntry, i);
            }

            @Override // com.google.common.cache.LocalCache.Strength
            /* renamed from: c */
            public Equivalence<Object> mo18793c() {
                return Equivalence.m19095c();
            }
        };

        /* renamed from: a */
        public abstract <K, V> ValueReference<K, V> mo18794a(Segment<K, V> segment, ReferenceEntry<K, V> referenceEntry, V v, int i);

        /* renamed from: c */
        public abstract Equivalence<Object> mo18793c();
    }

    /* loaded from: classes.dex */
    static final class StrongAccessEntry<K, V> extends StrongEntry<K, V> {

        /* renamed from: e */
        public volatile long f24693e = Long.MAX_VALUE;

        /* renamed from: f */
        public ReferenceEntry<K, V> f24694f = LocalCache.m18883g();

        /* renamed from: g */
        public ReferenceEntry<K, V> f24695g = LocalCache.m18883g();

        public StrongAccessEntry(K k, int i, ReferenceEntry<K, V> referenceEntry) {
            super(k, i, referenceEntry);
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        /* renamed from: a */
        public void mo18782a(long j) {
            this.f24693e = j;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        /* renamed from: b */
        public void mo18778b(ReferenceEntry<K, V> referenceEntry) {
            this.f24694f = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        /* renamed from: f */
        public ReferenceEntry<K, V> mo18772f() {
            return this.f24695g;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        /* renamed from: h */
        public ReferenceEntry<K, V> mo18770h() {
            return this.f24694f;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        /* renamed from: p */
        public long mo18767p() {
            return this.f24693e;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        /* renamed from: a */
        public void mo18780a(ReferenceEntry<K, V> referenceEntry) {
            this.f24695g = referenceEntry;
        }
    }

    /* loaded from: classes.dex */
    static final class StrongAccessWriteEntry<K, V> extends StrongEntry<K, V> {

        /* renamed from: e */
        public volatile long f24696e = Long.MAX_VALUE;

        /* renamed from: f */
        public ReferenceEntry<K, V> f24697f = LocalCache.m18883g();

        /* renamed from: g */
        public ReferenceEntry<K, V> f24698g = LocalCache.m18883g();

        /* renamed from: h */
        public volatile long f24699h = Long.MAX_VALUE;

        /* renamed from: i */
        public ReferenceEntry<K, V> f24700i = LocalCache.m18883g();

        /* renamed from: j */
        public ReferenceEntry<K, V> f24701j = LocalCache.m18883g();

        public StrongAccessWriteEntry(K k, int i, ReferenceEntry<K, V> referenceEntry) {
            super(k, i, referenceEntry);
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        /* renamed from: a */
        public void mo18782a(long j) {
            this.f24696e = j;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        /* renamed from: b */
        public void mo18778b(ReferenceEntry<K, V> referenceEntry) {
            this.f24697f = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        /* renamed from: c */
        public void mo18776c(ReferenceEntry<K, V> referenceEntry) {
            this.f24700i = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        /* renamed from: d */
        public void mo18774d(ReferenceEntry<K, V> referenceEntry) {
            this.f24701j = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        /* renamed from: f */
        public ReferenceEntry<K, V> mo18772f() {
            return this.f24698g;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        /* renamed from: g */
        public ReferenceEntry<K, V> mo18771g() {
            return this.f24700i;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        /* renamed from: h */
        public ReferenceEntry<K, V> mo18770h() {
            return this.f24697f;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        /* renamed from: i */
        public ReferenceEntry<K, V> mo18769i() {
            return this.f24701j;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        /* renamed from: j */
        public long mo18768j() {
            return this.f24699h;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        /* renamed from: p */
        public long mo18767p() {
            return this.f24696e;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        /* renamed from: a */
        public void mo18780a(ReferenceEntry<K, V> referenceEntry) {
            this.f24698g = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        /* renamed from: b */
        public void mo18779b(long j) {
            this.f24699h = j;
        }
    }

    /* loaded from: classes.dex */
    static class StrongEntry<K, V> extends AbstractReferenceEntry<K, V> {

        /* renamed from: a */
        public final K f24702a;

        /* renamed from: b */
        public final int f24703b;

        /* renamed from: c */
        public final ReferenceEntry<K, V> f24704c;

        /* renamed from: d */
        public volatile ValueReference<K, V> f24705d = LocalCache.m18877n();

        public StrongEntry(K k, int i, ReferenceEntry<K, V> referenceEntry) {
            this.f24702a = k;
            this.f24703b = i;
            this.f24704c = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        /* renamed from: a */
        public void mo18781a(ValueReference<K, V> valueReference) {
            this.f24705d = valueReference;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        /* renamed from: c */
        public int mo18777c() {
            return this.f24703b;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        /* renamed from: d */
        public ReferenceEntry<K, V> mo18775d() {
            return this.f24704c;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        /* renamed from: e */
        public ValueReference<K, V> mo18773e() {
            return this.f24705d;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public K getKey() {
            return this.f24702a;
        }
    }

    /* loaded from: classes.dex */
    static class StrongValueReference<K, V> implements ValueReference<K, V> {

        /* renamed from: a */
        public final V f24706a;

        public StrongValueReference(V v) {
            this.f24706a = v;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        /* renamed from: a */
        public ValueReference<K, V> mo18789a(ReferenceQueue<V> referenceQueue, V v, ReferenceEntry<K, V> referenceEntry) {
            return this;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        /* renamed from: a */
        public ReferenceEntry<K, V> mo18792a() {
            return null;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        /* renamed from: a */
        public void mo18791a(V v) {
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        /* renamed from: b */
        public int mo18788b() {
            return 1;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        /* renamed from: c */
        public V mo18790c() {
            return get();
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public V get() {
            return this.f24706a;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public boolean isActive() {
            return true;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public boolean isLoading() {
            return false;
        }
    }

    /* loaded from: classes.dex */
    static final class StrongWriteEntry<K, V> extends StrongEntry<K, V> {

        /* renamed from: e */
        public volatile long f24707e = Long.MAX_VALUE;

        /* renamed from: f */
        public ReferenceEntry<K, V> f24708f = LocalCache.m18883g();

        /* renamed from: g */
        public ReferenceEntry<K, V> f24709g = LocalCache.m18883g();

        public StrongWriteEntry(K k, int i, ReferenceEntry<K, V> referenceEntry) {
            super(k, i, referenceEntry);
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        /* renamed from: b */
        public void mo18779b(long j) {
            this.f24707e = j;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        /* renamed from: c */
        public void mo18776c(ReferenceEntry<K, V> referenceEntry) {
            this.f24708f = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        /* renamed from: d */
        public void mo18774d(ReferenceEntry<K, V> referenceEntry) {
            this.f24709g = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        /* renamed from: g */
        public ReferenceEntry<K, V> mo18771g() {
            return this.f24708f;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        /* renamed from: i */
        public ReferenceEntry<K, V> mo18769i() {
            return this.f24709g;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        /* renamed from: j */
        public long mo18768j() {
            return this.f24707e;
        }
    }

    /* loaded from: classes.dex */
    final class ValueIterator extends LocalCache<K, V>.HashIterator<V> {
        public ValueIterator() {
            super();
        }

        @Override // java.util.Iterator
        public V next() {
            return m18861c().getValue();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface ValueReference<K, V> {
        /* renamed from: a */
        ValueReference<K, V> mo18789a(ReferenceQueue<V> referenceQueue, V v, ReferenceEntry<K, V> referenceEntry);

        /* renamed from: a */
        ReferenceEntry<K, V> mo18792a();

        /* renamed from: a */
        void mo18791a(V v);

        /* renamed from: b */
        int mo18788b();

        /* renamed from: c */
        V mo18790c() throws ExecutionException;

        V get();

        boolean isActive();

        boolean isLoading();
    }

    /* loaded from: classes.dex */
    final class Values extends AbstractCollection<V> {

        /* renamed from: a */
        public final ConcurrentMap<?, ?> f24710a;

        public Values(ConcurrentMap<?, ?> concurrentMap) {
            this.f24710a = concurrentMap;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            this.f24710a.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return this.f24710a.containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return this.f24710a.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return new ValueIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.f24710a.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public Object[] toArray() {
            return LocalCache.m18890b((Collection) this).toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public <E> E[] toArray(E[] eArr) {
            return (E[]) LocalCache.m18890b((Collection) this).toArray(eArr);
        }
    }

    /* loaded from: classes.dex */
    static final class WeakAccessEntry<K, V> extends WeakEntry<K, V> {

        /* renamed from: d */
        public volatile long f24711d = Long.MAX_VALUE;

        /* renamed from: e */
        public ReferenceEntry<K, V> f24712e = LocalCache.m18883g();

        /* renamed from: f */
        public ReferenceEntry<K, V> f24713f = LocalCache.m18883g();

        public WeakAccessEntry(ReferenceQueue<K> referenceQueue, K k, int i, ReferenceEntry<K, V> referenceEntry) {
            super(referenceQueue, k, i, referenceEntry);
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        /* renamed from: a */
        public void mo18782a(long j) {
            this.f24711d = j;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        /* renamed from: b */
        public void mo18778b(ReferenceEntry<K, V> referenceEntry) {
            this.f24712e = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        /* renamed from: f */
        public ReferenceEntry<K, V> mo18772f() {
            return this.f24713f;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        /* renamed from: h */
        public ReferenceEntry<K, V> mo18770h() {
            return this.f24712e;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        /* renamed from: p */
        public long mo18767p() {
            return this.f24711d;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        /* renamed from: a */
        public void mo18780a(ReferenceEntry<K, V> referenceEntry) {
            this.f24713f = referenceEntry;
        }
    }

    /* loaded from: classes.dex */
    static final class WeakAccessWriteEntry<K, V> extends WeakEntry<K, V> {

        /* renamed from: d */
        public volatile long f24714d = Long.MAX_VALUE;

        /* renamed from: e */
        public ReferenceEntry<K, V> f24715e = LocalCache.m18883g();

        /* renamed from: f */
        public ReferenceEntry<K, V> f24716f = LocalCache.m18883g();

        /* renamed from: g */
        public volatile long f24717g = Long.MAX_VALUE;

        /* renamed from: h */
        public ReferenceEntry<K, V> f24718h = LocalCache.m18883g();

        /* renamed from: i */
        public ReferenceEntry<K, V> f24719i = LocalCache.m18883g();

        public WeakAccessWriteEntry(ReferenceQueue<K> referenceQueue, K k, int i, ReferenceEntry<K, V> referenceEntry) {
            super(referenceQueue, k, i, referenceEntry);
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        /* renamed from: a */
        public void mo18782a(long j) {
            this.f24714d = j;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        /* renamed from: b */
        public void mo18778b(ReferenceEntry<K, V> referenceEntry) {
            this.f24715e = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        /* renamed from: c */
        public void mo18776c(ReferenceEntry<K, V> referenceEntry) {
            this.f24718h = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        /* renamed from: d */
        public void mo18774d(ReferenceEntry<K, V> referenceEntry) {
            this.f24719i = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        /* renamed from: f */
        public ReferenceEntry<K, V> mo18772f() {
            return this.f24716f;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        /* renamed from: g */
        public ReferenceEntry<K, V> mo18771g() {
            return this.f24718h;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        /* renamed from: h */
        public ReferenceEntry<K, V> mo18770h() {
            return this.f24715e;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        /* renamed from: i */
        public ReferenceEntry<K, V> mo18769i() {
            return this.f24719i;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        /* renamed from: j */
        public long mo18768j() {
            return this.f24717g;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        /* renamed from: p */
        public long mo18767p() {
            return this.f24714d;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        /* renamed from: a */
        public void mo18780a(ReferenceEntry<K, V> referenceEntry) {
            this.f24716f = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        /* renamed from: b */
        public void mo18779b(long j) {
            this.f24717g = j;
        }
    }

    /* loaded from: classes.dex */
    static class WeakEntry<K, V> extends WeakReference<K> implements ReferenceEntry<K, V> {

        /* renamed from: a */
        public final int f24720a;

        /* renamed from: b */
        public final ReferenceEntry<K, V> f24721b;

        /* renamed from: c */
        public volatile ValueReference<K, V> f24722c = LocalCache.m18877n();

        public WeakEntry(ReferenceQueue<K> referenceQueue, K k, int i, ReferenceEntry<K, V> referenceEntry) {
            super(k, referenceQueue);
            this.f24720a = i;
            this.f24721b = referenceEntry;
        }

        /* renamed from: a */
        public void mo18782a(long j) {
            throw new UnsupportedOperationException();
        }

        /* renamed from: b */
        public void mo18778b(ReferenceEntry<K, V> referenceEntry) {
            throw new UnsupportedOperationException();
        }

        /* renamed from: c */
        public void mo18776c(ReferenceEntry<K, V> referenceEntry) {
            throw new UnsupportedOperationException();
        }

        /* renamed from: d */
        public void mo18774d(ReferenceEntry<K, V> referenceEntry) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        /* renamed from: e */
        public ValueReference<K, V> mo18773e() {
            return this.f24722c;
        }

        /* renamed from: f */
        public ReferenceEntry<K, V> mo18772f() {
            throw new UnsupportedOperationException();
        }

        /* renamed from: g */
        public ReferenceEntry<K, V> mo18771g() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public K getKey() {
            return get();
        }

        /* renamed from: h */
        public ReferenceEntry<K, V> mo18770h() {
            throw new UnsupportedOperationException();
        }

        /* renamed from: i */
        public ReferenceEntry<K, V> mo18769i() {
            throw new UnsupportedOperationException();
        }

        /* renamed from: j */
        public long mo18768j() {
            throw new UnsupportedOperationException();
        }

        /* renamed from: p */
        public long mo18767p() {
            throw new UnsupportedOperationException();
        }

        /* renamed from: a */
        public void mo18780a(ReferenceEntry<K, V> referenceEntry) {
            throw new UnsupportedOperationException();
        }

        /* renamed from: b */
        public void mo18779b(long j) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        /* renamed from: c */
        public int mo18777c() {
            return this.f24720a;
        }

        @Override // com.google.common.cache.ReferenceEntry
        /* renamed from: d */
        public ReferenceEntry<K, V> mo18775d() {
            return this.f24721b;
        }

        @Override // com.google.common.cache.ReferenceEntry
        /* renamed from: a */
        public void mo18781a(ValueReference<K, V> valueReference) {
            this.f24722c = valueReference;
        }
    }

    /* loaded from: classes.dex */
    static class WeakValueReference<K, V> extends WeakReference<V> implements ValueReference<K, V> {

        /* renamed from: a */
        public final ReferenceEntry<K, V> f24723a;

        public WeakValueReference(ReferenceQueue<V> referenceQueue, V v, ReferenceEntry<K, V> referenceEntry) {
            super(v, referenceQueue);
            this.f24723a = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        /* renamed from: a */
        public ReferenceEntry<K, V> mo18792a() {
            return this.f24723a;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        /* renamed from: a */
        public void mo18791a(V v) {
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        /* renamed from: b */
        public int mo18788b() {
            return 1;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        /* renamed from: c */
        public V mo18790c() {
            return get();
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public boolean isActive() {
            return true;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public boolean isLoading() {
            return false;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        /* renamed from: a */
        public ValueReference<K, V> mo18789a(ReferenceQueue<V> referenceQueue, V v, ReferenceEntry<K, V> referenceEntry) {
            return new WeakValueReference(referenceQueue, v, referenceEntry);
        }
    }

    /* loaded from: classes.dex */
    static final class WeakWriteEntry<K, V> extends WeakEntry<K, V> {

        /* renamed from: d */
        public volatile long f24724d = Long.MAX_VALUE;

        /* renamed from: e */
        public ReferenceEntry<K, V> f24725e = LocalCache.m18883g();

        /* renamed from: f */
        public ReferenceEntry<K, V> f24726f = LocalCache.m18883g();

        public WeakWriteEntry(ReferenceQueue<K> referenceQueue, K k, int i, ReferenceEntry<K, V> referenceEntry) {
            super(referenceQueue, k, i, referenceEntry);
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        /* renamed from: b */
        public void mo18779b(long j) {
            this.f24724d = j;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        /* renamed from: c */
        public void mo18776c(ReferenceEntry<K, V> referenceEntry) {
            this.f24725e = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        /* renamed from: d */
        public void mo18774d(ReferenceEntry<K, V> referenceEntry) {
            this.f24726f = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        /* renamed from: g */
        public ReferenceEntry<K, V> mo18771g() {
            return this.f24725e;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        /* renamed from: i */
        public ReferenceEntry<K, V> mo18769i() {
            return this.f24726f;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        /* renamed from: j */
        public long mo18768j() {
            return this.f24724d;
        }
    }

    /* loaded from: classes.dex */
    static final class WeightedSoftValueReference<K, V> extends SoftValueReference<K, V> {

        /* renamed from: b */
        public final int f24727b;

        public WeightedSoftValueReference(ReferenceQueue<V> referenceQueue, V v, ReferenceEntry<K, V> referenceEntry, int i) {
            super(referenceQueue, v, referenceEntry);
            this.f24727b = i;
        }

        @Override // com.google.common.cache.LocalCache.SoftValueReference, com.google.common.cache.LocalCache.ValueReference
        /* renamed from: a */
        public ValueReference<K, V> mo18789a(ReferenceQueue<V> referenceQueue, V v, ReferenceEntry<K, V> referenceEntry) {
            return new WeightedSoftValueReference(referenceQueue, v, referenceEntry, this.f24727b);
        }

        @Override // com.google.common.cache.LocalCache.SoftValueReference, com.google.common.cache.LocalCache.ValueReference
        /* renamed from: b */
        public int mo18788b() {
            return this.f24727b;
        }
    }

    /* loaded from: classes.dex */
    static final class WeightedStrongValueReference<K, V> extends StrongValueReference<K, V> {

        /* renamed from: b */
        public final int f24728b;

        public WeightedStrongValueReference(V v, int i) {
            super(v);
            this.f24728b = i;
        }

        @Override // com.google.common.cache.LocalCache.StrongValueReference, com.google.common.cache.LocalCache.ValueReference
        /* renamed from: b */
        public int mo18788b() {
            return this.f24728b;
        }
    }

    /* loaded from: classes.dex */
    static final class WeightedWeakValueReference<K, V> extends WeakValueReference<K, V> {

        /* renamed from: b */
        public final int f24729b;

        public WeightedWeakValueReference(ReferenceQueue<V> referenceQueue, V v, ReferenceEntry<K, V> referenceEntry, int i) {
            super(referenceQueue, v, referenceEntry);
            this.f24729b = i;
        }

        @Override // com.google.common.cache.LocalCache.WeakValueReference, com.google.common.cache.LocalCache.ValueReference
        /* renamed from: a */
        public ValueReference<K, V> mo18789a(ReferenceQueue<V> referenceQueue, V v, ReferenceEntry<K, V> referenceEntry) {
            return new WeightedWeakValueReference(referenceQueue, v, referenceEntry, this.f24729b);
        }

        @Override // com.google.common.cache.LocalCache.WeakValueReference, com.google.common.cache.LocalCache.ValueReference
        /* renamed from: b */
        public int mo18788b() {
            return this.f24729b;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class WriteQueue<K, V> extends AbstractQueue<ReferenceEntry<K, V>> {

        /* renamed from: a */
        public final ReferenceEntry<K, V> f24730a = new AbstractReferenceEntry<K, V>() { // from class: com.google.common.cache.LocalCache.WriteQueue.1

            /* renamed from: a */
            public ReferenceEntry<K, V> f24731a = this;

            /* renamed from: b */
            public ReferenceEntry<K, V> f24732b = this;

            @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
            /* renamed from: b */
            public void mo18779b(long j) {
            }

            @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
            /* renamed from: c */
            public void mo18776c(ReferenceEntry<K, V> referenceEntry) {
                this.f24731a = referenceEntry;
            }

            @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
            /* renamed from: d */
            public void mo18774d(ReferenceEntry<K, V> referenceEntry) {
                this.f24732b = referenceEntry;
            }

            @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
            /* renamed from: g */
            public ReferenceEntry<K, V> mo18771g() {
                return this.f24731a;
            }

            @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
            /* renamed from: i */
            public ReferenceEntry<K, V> mo18769i() {
                return this.f24732b;
            }

            @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
            /* renamed from: j */
            public long mo18768j() {
                return Long.MAX_VALUE;
            }
        };

        /* renamed from: a */
        public boolean offer(ReferenceEntry<K, V> referenceEntry) {
            LocalCache.m18892b(referenceEntry.mo18769i(), referenceEntry.mo18771g());
            LocalCache.m18892b(this.f24730a.mo18769i(), referenceEntry);
            LocalCache.m18892b(referenceEntry, this.f24730a);
            return true;
        }

        @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
        public void clear() {
            ReferenceEntry<K, V> g = this.f24730a.mo18771g();
            while (true) {
                ReferenceEntry<K, V> referenceEntry = this.f24730a;
                if (g != referenceEntry) {
                    ReferenceEntry<K, V> g2 = g.mo18771g();
                    LocalCache.m18894b((ReferenceEntry) g);
                    g = g2;
                } else {
                    referenceEntry.mo18776c(referenceEntry);
                    ReferenceEntry<K, V> referenceEntry2 = this.f24730a;
                    referenceEntry2.mo18774d(referenceEntry2);
                    return;
                }
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return ((ReferenceEntry) obj).mo18771g() != NullEntry.INSTANCE;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return this.f24730a.mo18771g() == this.f24730a;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<ReferenceEntry<K, V>> iterator() {
            return new AbstractSequentialIterator<ReferenceEntry<K, V>>(peek()) { // from class: com.google.common.cache.LocalCache.WriteQueue.2
                @Override // com.google.common.collect.AbstractSequentialIterator
                /* renamed from: a */
                public /* bridge */ /* synthetic */ Object mo17788a(Object obj) {
                    return m18786a((ReferenceEntry) ((ReferenceEntry) obj));
                }

                /* renamed from: a */
                public ReferenceEntry<K, V> m18786a(ReferenceEntry<K, V> referenceEntry) {
                    ReferenceEntry<K, V> g = referenceEntry.mo18771g();
                    if (g == WriteQueue.this.f24730a) {
                        return null;
                    }
                    return g;
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            ReferenceEntry referenceEntry = (ReferenceEntry) obj;
            ReferenceEntry<K, V> i = referenceEntry.mo18769i();
            ReferenceEntry<K, V> g = referenceEntry.mo18771g();
            LocalCache.m18892b(i, g);
            LocalCache.m18894b(referenceEntry);
            return g != NullEntry.INSTANCE;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            int i = 0;
            for (ReferenceEntry<K, V> g = this.f24730a.mo18771g(); g != this.f24730a; g = g.mo18771g()) {
                i++;
            }
            return i;
        }

        @Override // java.util.Queue
        public ReferenceEntry<K, V> peek() {
            ReferenceEntry<K, V> g = this.f24730a.mo18771g();
            if (g == this.f24730a) {
                return null;
            }
            return g;
        }

        @Override // java.util.Queue
        public ReferenceEntry<K, V> poll() {
            ReferenceEntry<K, V> g = this.f24730a.mo18771g();
            if (g == this.f24730a) {
                return null;
            }
            remove(g);
            return g;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public final class WriteThroughEntry implements Map.Entry<K, V> {

        /* renamed from: a */
        public final K f24733a;

        /* renamed from: b */
        public V f24734b;

        public WriteThroughEntry(K k, V v) {
            this.f24733a = k;
            this.f24734b = v;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return this.f24733a.equals(entry.getKey()) && this.f24734b.equals(entry.getValue());
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f24733a;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f24734b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.f24733a.hashCode() ^ this.f24734b.hashCode();
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            V v2 = (V) LocalCache.this.put(this.f24733a, v);
            this.f24734b = v;
            return v2;
        }

        public String toString() {
            return getKey() + "=" + getValue();
        }
    }

    public LocalCache(CacheBuilder<? super K, ? super V> cacheBuilder, CacheLoader<? super K, V> cacheLoader) {
        this.f24621g = Math.min(cacheBuilder.m18930b(), 65536);
        this.f24624j = cacheBuilder.m18925g();
        this.f24625k = cacheBuilder.m18919m();
        this.f24622h = cacheBuilder.m18926f();
        this.f24623i = cacheBuilder.m18920l();
        this.f24626l = cacheBuilder.m18924h();
        this.f24627m = (Weigher<K, V>) cacheBuilder.m18918n();
        this.f24628n = cacheBuilder.m18929c();
        this.f24629o = cacheBuilder.m18928d();
        this.f24630p = cacheBuilder.m18923i();
        this.f24632r = (RemovalListener<K, V>) cacheBuilder.m18922j();
        this.f24631q = this.f24632r == CacheBuilder.NullListener.INSTANCE ? m18896b() : new ConcurrentLinkedQueue<>();
        this.f24633s = cacheBuilder.m18931a(m18880k());
        this.f24634t = EntryFactory.m18868a(this.f24624j, m18876o(), m18872s());
        this.f24635u = cacheBuilder.m18921k().get();
        this.f24636v = cacheLoader;
        int min = Math.min(cacheBuilder.m18927e(), (int) InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE);
        if (m18889c() && !m18906a()) {
            min = (int) Math.min(min, this.f24626l);
        }
        int i = 0;
        int i2 = 1;
        int i3 = 1;
        int i4 = 0;
        while (i3 < this.f24621g && (!m18889c() || i3 * 20 <= this.f24626l)) {
            i4++;
            i3 <<= 1;
        }
        this.f24619e = 32 - i4;
        this.f24618d = i3 - 1;
        this.f24620f = m18905a(i3);
        int i5 = min / i3;
        while (i2 < (i5 * i3 < min ? i5 + 1 : i5)) {
            i2 <<= 1;
        }
        if (m18889c()) {
            long j = this.f24626l;
            long j2 = i3;
            long j3 = (j / j2) + 1;
            long j4 = j % j2;
            while (i < this.f24620f.length) {
                if (i == j4) {
                    j3--;
                }
                this.f24620f[i] = m18904a(i2, j3, cacheBuilder.m18921k().get());
                i++;
            }
            return;
        }
        while (true) {
            Segment<K, V>[] segmentArr = this.f24620f;
            if (i < segmentArr.length) {
                segmentArr[i] = m18904a(i2, -1L, cacheBuilder.m18921k().get());
                i++;
            } else {
                return;
            }
        }
    }

    /* renamed from: b */
    public static int m18895b(int i) {
        int i2 = i + ((i << 15) ^ (-12931));
        int i3 = i2 ^ (i2 >>> 10);
        int i4 = i3 + (i3 << 3);
        int i5 = i4 ^ (i4 >>> 6);
        int i6 = i5 + (i5 << 2) + (i5 << 14);
        return i6 ^ (i6 >>> 16);
    }

    /* renamed from: b */
    public static <E> Queue<E> m18896b() {
        return (Queue<E>) f24617c;
    }

    /* renamed from: g */
    public static <K, V> ReferenceEntry<K, V> m18883g() {
        return NullEntry.INSTANCE;
    }

    /* renamed from: n */
    public static <K, V> ValueReference<K, V> m18877n() {
        return (ValueReference<K, V>) f24616b;
    }

    /* renamed from: c */
    public boolean m18889c() {
        return this.f24626l >= 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        for (Segment<K, V> segment : this.f24620f) {
            segment.m18813c();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        if (obj == null) {
            return false;
        }
        int b = m18891b(obj);
        return m18888c(b).m18839a(obj, b);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        long j;
        if (obj == null) {
            return false;
        }
        long a = this.f24633s.mo18910a();
        Segment<K, V>[] segmentArr = this.f24620f;
        long j2 = -1;
        int i = 0;
        while (i < 3) {
            long j3 = 0;
            int length = segmentArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                Segment<K, V> segment = segmentArr[i2];
                int i3 = segment.f24671b;
                AtomicReferenceArray<ReferenceEntry<K, V>> atomicReferenceArray = segment.f24675f;
                for (int i4 = 0; i4 < atomicReferenceArray.length(); i4++) {
                    ReferenceEntry<K, V> referenceEntry = atomicReferenceArray.get(i4);
                    while (referenceEntry != null) {
                        segmentArr = segmentArr;
                        V a2 = segment.m18845a(referenceEntry, a);
                        if (a2 != null) {
                            j = a;
                            if (this.f24623i.m19096b(obj, a2)) {
                                return true;
                            }
                        } else {
                            j = a;
                        }
                        referenceEntry = referenceEntry.mo18775d();
                        a = j;
                    }
                }
                a = a;
                j3 += segment.f24673d;
            }
            a = a;
            segmentArr = segmentArr;
            if (j3 == j2) {
                return false;
            }
            i++;
            j2 = j3;
        }
        return false;
    }

    /* renamed from: d */
    public boolean m18886d() {
        return this.f24628n > 0;
    }

    /* renamed from: e */
    public boolean m18885e() {
        return this.f24629o > 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    @GwtIncompatible
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.f24639y;
        if (set != null) {
            return set;
        }
        EntrySet entrySet = new EntrySet(this);
        this.f24639y = entrySet;
        return entrySet;
    }

    /* renamed from: f */
    public long m18884f() {
        long j = 0;
        for (Segment<K, V> segment : this.f24620f) {
            j += Math.max(0, segment.f24671b);
        }
        return j;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        if (obj == null) {
            return null;
        }
        int b = m18891b(obj);
        return m18888c(b).m18817b(obj, b);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public V getOrDefault(Object obj, V v) {
        V v2 = get(obj);
        return v2 != null ? v2 : v;
    }

    /* renamed from: i */
    public void m18882i() {
        while (true) {
            RemovalNotification<K, V> poll = this.f24631q.poll();
            if (poll != null) {
                try {
                    this.f24632r.mo18765a(poll);
                } catch (Throwable th) {
                    f24615a.log(Level.WARNING, "Exception thrown by removal listener", th);
                }
            } else {
                return;
            }
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        Segment<K, V>[] segmentArr = this.f24620f;
        long j = 0;
        for (int i = 0; i < segmentArr.length; i++) {
            if (segmentArr[i].f24671b != 0) {
                return false;
            }
            j += segmentArr[i].f24673d;
        }
        if (j == 0) {
            return true;
        }
        for (int i2 = 0; i2 < segmentArr.length; i2++) {
            if (segmentArr[i2].f24671b != 0) {
                return false;
            }
            j -= segmentArr[i2].f24673d;
        }
        return j == 0;
    }

    /* renamed from: j */
    public boolean m18881j() {
        return m18886d();
    }

    /* renamed from: k */
    public boolean m18880k() {
        return m18879l() || m18881j();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        Set<K> set = this.f24637w;
        if (set != null) {
            return set;
        }
        KeySet keySet = new KeySet(this);
        this.f24637w = keySet;
        return keySet;
    }

    /* renamed from: l */
    public boolean m18879l() {
        return m18885e() || m18878m();
    }

    /* renamed from: m */
    public boolean m18878m() {
        return this.f24630p > 0;
    }

    /* renamed from: o */
    public boolean m18876o() {
        return m18875p() || m18881j();
    }

    /* renamed from: p */
    public boolean m18875p() {
        return m18886d() || m18889c();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k, V v) {
        Preconditions.m19035a(k);
        Preconditions.m19035a(v);
        int b = m18891b(k);
        return m18888c(b).m18826a((Segment<K, V>) k, b, (int) v, false);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public V putIfAbsent(K k, V v) {
        Preconditions.m19035a(k);
        Preconditions.m19035a(v);
        int b = m18891b(k);
        return m18888c(b).m18826a((Segment<K, V>) k, b, (int) v, true);
    }

    /* renamed from: q */
    public boolean m18874q() {
        return this.f24624j != Strength.STRONG;
    }

    /* renamed from: r */
    public boolean m18873r() {
        return this.f24625k != Strength.STRONG;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        if (obj == null) {
            return null;
        }
        int b = m18891b(obj);
        return m18888c(b).m18807d(obj, b);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean replace(K k, V v, V v2) {
        Preconditions.m19035a(k);
        Preconditions.m19035a(v2);
        if (v == null) {
            return false;
        }
        int b = m18891b(k);
        return m18888c(b).m18827a((Segment<K, V>) k, b, v, v2);
    }

    /* renamed from: s */
    public boolean m18872s() {
        return m18871t() || m18879l();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return Ints.m17124b(m18884f());
    }

    /* renamed from: t */
    public boolean m18871t() {
        return m18885e();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<V> values() {
        Collection<V> collection = this.f24638x;
        if (collection != null) {
            return collection;
        }
        Values values = new Values(this);
        this.f24638x = values;
        return values;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public enum EntryFactory {
        STRONG { // from class: com.google.common.cache.LocalCache.EntryFactory.1
            @Override // com.google.common.cache.LocalCache.EntryFactory
            /* renamed from: a */
            public <K, V> ReferenceEntry<K, V> mo18864a(Segment<K, V> segment, K k, int i, ReferenceEntry<K, V> referenceEntry) {
                return new StrongEntry(k, i, referenceEntry);
            }
        },
        STRONG_ACCESS { // from class: com.google.common.cache.LocalCache.EntryFactory.2
            @Override // com.google.common.cache.LocalCache.EntryFactory
            /* renamed from: a */
            public <K, V> ReferenceEntry<K, V> mo18864a(Segment<K, V> segment, K k, int i, ReferenceEntry<K, V> referenceEntry) {
                return new StrongAccessEntry(k, i, referenceEntry);
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            /* renamed from: a */
            public <K, V> ReferenceEntry<K, V> mo18865a(Segment<K, V> segment, ReferenceEntry<K, V> referenceEntry, ReferenceEntry<K, V> referenceEntry2) {
                ReferenceEntry<K, V> a = super.mo18865a(segment, referenceEntry, referenceEntry2);
                m18867a(referenceEntry, a);
                return a;
            }
        },
        STRONG_WRITE { // from class: com.google.common.cache.LocalCache.EntryFactory.3
            @Override // com.google.common.cache.LocalCache.EntryFactory
            /* renamed from: a */
            public <K, V> ReferenceEntry<K, V> mo18864a(Segment<K, V> segment, K k, int i, ReferenceEntry<K, V> referenceEntry) {
                return new StrongWriteEntry(k, i, referenceEntry);
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            /* renamed from: a */
            public <K, V> ReferenceEntry<K, V> mo18865a(Segment<K, V> segment, ReferenceEntry<K, V> referenceEntry, ReferenceEntry<K, V> referenceEntry2) {
                ReferenceEntry<K, V> a = super.mo18865a(segment, referenceEntry, referenceEntry2);
                m18866b(referenceEntry, a);
                return a;
            }
        },
        STRONG_ACCESS_WRITE { // from class: com.google.common.cache.LocalCache.EntryFactory.4
            @Override // com.google.common.cache.LocalCache.EntryFactory
            /* renamed from: a */
            public <K, V> ReferenceEntry<K, V> mo18864a(Segment<K, V> segment, K k, int i, ReferenceEntry<K, V> referenceEntry) {
                return new StrongAccessWriteEntry(k, i, referenceEntry);
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            /* renamed from: a */
            public <K, V> ReferenceEntry<K, V> mo18865a(Segment<K, V> segment, ReferenceEntry<K, V> referenceEntry, ReferenceEntry<K, V> referenceEntry2) {
                ReferenceEntry<K, V> a = super.mo18865a(segment, referenceEntry, referenceEntry2);
                m18867a(referenceEntry, a);
                m18866b(referenceEntry, a);
                return a;
            }
        },
        WEAK { // from class: com.google.common.cache.LocalCache.EntryFactory.5
            @Override // com.google.common.cache.LocalCache.EntryFactory
            /* renamed from: a */
            public <K, V> ReferenceEntry<K, V> mo18864a(Segment<K, V> segment, K k, int i, ReferenceEntry<K, V> referenceEntry) {
                return new WeakEntry(segment.f24677h, k, i, referenceEntry);
            }
        },
        WEAK_ACCESS { // from class: com.google.common.cache.LocalCache.EntryFactory.6
            @Override // com.google.common.cache.LocalCache.EntryFactory
            /* renamed from: a */
            public <K, V> ReferenceEntry<K, V> mo18864a(Segment<K, V> segment, K k, int i, ReferenceEntry<K, V> referenceEntry) {
                return new WeakAccessEntry(segment.f24677h, k, i, referenceEntry);
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            /* renamed from: a */
            public <K, V> ReferenceEntry<K, V> mo18865a(Segment<K, V> segment, ReferenceEntry<K, V> referenceEntry, ReferenceEntry<K, V> referenceEntry2) {
                ReferenceEntry<K, V> a = super.mo18865a(segment, referenceEntry, referenceEntry2);
                m18867a(referenceEntry, a);
                return a;
            }
        },
        WEAK_WRITE { // from class: com.google.common.cache.LocalCache.EntryFactory.7
            @Override // com.google.common.cache.LocalCache.EntryFactory
            /* renamed from: a */
            public <K, V> ReferenceEntry<K, V> mo18864a(Segment<K, V> segment, K k, int i, ReferenceEntry<K, V> referenceEntry) {
                return new WeakWriteEntry(segment.f24677h, k, i, referenceEntry);
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            /* renamed from: a */
            public <K, V> ReferenceEntry<K, V> mo18865a(Segment<K, V> segment, ReferenceEntry<K, V> referenceEntry, ReferenceEntry<K, V> referenceEntry2) {
                ReferenceEntry<K, V> a = super.mo18865a(segment, referenceEntry, referenceEntry2);
                m18866b(referenceEntry, a);
                return a;
            }
        },
        WEAK_ACCESS_WRITE { // from class: com.google.common.cache.LocalCache.EntryFactory.8
            @Override // com.google.common.cache.LocalCache.EntryFactory
            /* renamed from: a */
            public <K, V> ReferenceEntry<K, V> mo18864a(Segment<K, V> segment, K k, int i, ReferenceEntry<K, V> referenceEntry) {
                return new WeakAccessWriteEntry(segment.f24677h, k, i, referenceEntry);
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            /* renamed from: a */
            public <K, V> ReferenceEntry<K, V> mo18865a(Segment<K, V> segment, ReferenceEntry<K, V> referenceEntry, ReferenceEntry<K, V> referenceEntry2) {
                ReferenceEntry<K, V> a = super.mo18865a(segment, referenceEntry, referenceEntry2);
                m18867a(referenceEntry, a);
                m18866b(referenceEntry, a);
                return a;
            }
        };
        

        /* renamed from: i */
        public static final EntryFactory[] f24652i = {STRONG, STRONG_ACCESS, STRONG_WRITE, STRONG_ACCESS_WRITE, WEAK, WEAK_ACCESS, WEAK_WRITE, WEAK_ACCESS_WRITE};

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public static EntryFactory m18868a(Strength strength, boolean z, boolean z2) {
            int i = 0;
            int i2 = (strength == Strength.WEAK ? 4 : 0) | (z ? 1 : 0);
            if (z2) {
                i = 2;
            }
            return f24652i[i2 | i];
        }

        /* renamed from: a */
        public abstract <K, V> ReferenceEntry<K, V> mo18864a(Segment<K, V> segment, K k, int i, ReferenceEntry<K, V> referenceEntry);

        /* renamed from: b */
        public <K, V> void m18866b(ReferenceEntry<K, V> referenceEntry, ReferenceEntry<K, V> referenceEntry2) {
            referenceEntry2.mo18779b(referenceEntry.mo18768j());
            LocalCache.m18892b(referenceEntry.mo18769i(), referenceEntry2);
            LocalCache.m18892b(referenceEntry2, referenceEntry.mo18771g());
            LocalCache.m18894b((ReferenceEntry) referenceEntry);
        }

        /* renamed from: a */
        public <K, V> ReferenceEntry<K, V> mo18865a(Segment<K, V> segment, ReferenceEntry<K, V> referenceEntry, ReferenceEntry<K, V> referenceEntry2) {
            return mo18864a(segment, referenceEntry.getKey(), referenceEntry.mo18777c(), referenceEntry2);
        }

        /* renamed from: a */
        public <K, V> void m18867a(ReferenceEntry<K, V> referenceEntry, ReferenceEntry<K, V> referenceEntry2) {
            referenceEntry2.mo18782a(referenceEntry.mo18767p());
            LocalCache.m18900a(referenceEntry.mo18772f(), referenceEntry2);
            LocalCache.m18900a(referenceEntry2, referenceEntry.mo18770h());
            LocalCache.m18902a((ReferenceEntry) referenceEntry);
        }
    }

    /* renamed from: a */
    public boolean m18906a() {
        return this.f24627m != CacheBuilder.OneWeigher.INSTANCE;
    }

    /* renamed from: b */
    public int m18891b(Object obj) {
        return m18895b(this.f24622h.m19097b(obj));
    }

    /* renamed from: c */
    public void m18887c(ReferenceEntry<K, V> referenceEntry) {
        int c = referenceEntry.mo18777c();
        m18888c(c).m18848a((ReferenceEntry) referenceEntry, c);
    }

    /* renamed from: a */
    public void m18903a(ValueReference<K, V> valueReference) {
        ReferenceEntry<K, V> a = valueReference.mo18792a();
        int c = a.mo18777c();
        m18888c(c).m18831a((Segment<K, V>) a.getKey(), c, (ValueReference<Segment<K, V>, V>) valueReference);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean remove(Object obj, Object obj2) {
        if (obj == null || obj2 == null) {
            return false;
        }
        int b = m18891b(obj);
        return m18888c(b).m18829a(obj, b, obj2);
    }

    /* renamed from: b */
    public boolean m18893b(ReferenceEntry<K, V> referenceEntry, long j) {
        Preconditions.m19035a(referenceEntry);
        if (!m18886d() || j - referenceEntry.mo18767p() < this.f24628n) {
            return m18885e() && j - referenceEntry.mo18768j() >= this.f24629o;
        }
        return true;
    }

    /* renamed from: c */
    public Segment<K, V> m18888c(int i) {
        return this.f24620f[(i >>> this.f24619e) & this.f24618d];
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public V replace(K k, V v) {
        Preconditions.m19035a(k);
        Preconditions.m19035a(v);
        int b = m18891b(k);
        return m18888c(b).m18814b((Segment<K, V>) k, b, (int) v);
    }

    /* renamed from: a */
    public Segment<K, V> m18904a(int i, long j, AbstractCache.StatsCounter statsCounter) {
        return new Segment<>(this, i, j, statsCounter);
    }

    /* renamed from: b */
    public static <K, V> void m18892b(ReferenceEntry<K, V> referenceEntry, ReferenceEntry<K, V> referenceEntry2) {
        referenceEntry.mo18776c(referenceEntry2);
        referenceEntry2.mo18774d(referenceEntry);
    }

    /* renamed from: a */
    public V m18901a(ReferenceEntry<K, V> referenceEntry, long j) {
        V v;
        if (referenceEntry.getKey() == null || (v = referenceEntry.mo18773e().get()) == null || m18893b(referenceEntry, j)) {
            return null;
        }
        return v;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public abstract class HashIterator<T> implements Iterator<T> {

        /* renamed from: a */
        public int f24654a;

        /* renamed from: b */
        public int f24655b = -1;

        /* renamed from: c */
        public Segment<K, V> f24656c;

        /* renamed from: d */
        public AtomicReferenceArray<ReferenceEntry<K, V>> f24657d;

        /* renamed from: e */
        public ReferenceEntry<K, V> f24658e;

        /* renamed from: f */
        public LocalCache<K, V>.WriteThroughEntry f24659f;

        /* renamed from: g */
        public LocalCache<K, V>.WriteThroughEntry f24660g;

        public HashIterator() {
            this.f24654a = LocalCache.this.f24620f.length - 1;
            m18863a();
        }

        /* renamed from: a */
        public final void m18863a() {
            this.f24659f = null;
            if (!m18860d() && !m18859f()) {
                while (true) {
                    int i = this.f24654a;
                    if (i >= 0) {
                        Segment<K, V>[] segmentArr = LocalCache.this.f24620f;
                        this.f24654a = i - 1;
                        this.f24656c = segmentArr[i];
                        if (this.f24656c.f24671b != 0) {
                            this.f24657d = this.f24656c.f24675f;
                            this.f24655b = this.f24657d.length() - 1;
                            if (m18859f()) {
                                return;
                            }
                        }
                    } else {
                        return;
                    }
                }
            }
        }

        /* renamed from: c */
        public LocalCache<K, V>.WriteThroughEntry m18861c() {
            LocalCache<K, V>.WriteThroughEntry writeThroughEntry = this.f24659f;
            if (writeThroughEntry != null) {
                this.f24660g = writeThroughEntry;
                m18863a();
                return this.f24660g;
            }
            throw new NoSuchElementException();
        }

        /* renamed from: d */
        public boolean m18860d() {
            ReferenceEntry<K, V> referenceEntry = this.f24658e;
            if (referenceEntry == null) {
                return false;
            }
            while (true) {
                this.f24658e = referenceEntry.mo18775d();
                ReferenceEntry<K, V> referenceEntry2 = this.f24658e;
                if (referenceEntry2 == null) {
                    return false;
                }
                if (m18862a(referenceEntry2)) {
                    return true;
                }
                referenceEntry = this.f24658e;
            }
        }

        /* renamed from: f */
        public boolean m18859f() {
            while (true) {
                int i = this.f24655b;
                if (i < 0) {
                    return false;
                }
                AtomicReferenceArray<ReferenceEntry<K, V>> atomicReferenceArray = this.f24657d;
                this.f24655b = i - 1;
                ReferenceEntry<K, V> referenceEntry = atomicReferenceArray.get(i);
                this.f24658e = referenceEntry;
                if (referenceEntry != null && (m18862a(this.f24658e) || m18860d())) {
                    return true;
                }
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f24659f != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            Preconditions.m19019b(this.f24660g != null);
            LocalCache.this.remove(this.f24660g.getKey());
            this.f24660g = null;
        }

        /* renamed from: a */
        public boolean m18862a(ReferenceEntry<K, V> referenceEntry) {
            boolean z;
            try {
                long a = LocalCache.this.f24633s.mo18910a();
                K key = referenceEntry.getKey();
                Object a2 = LocalCache.this.m18901a(referenceEntry, a);
                if (a2 != null) {
                    this.f24659f = new WriteThroughEntry(key, a2);
                    z = true;
                } else {
                    z = false;
                }
                return z;
            } finally {
                this.f24656c.m18798n();
            }
        }
    }

    /* renamed from: b */
    public static <K, V> void m18894b(ReferenceEntry<K, V> referenceEntry) {
        ReferenceEntry<K, V> g = m18883g();
        referenceEntry.mo18776c(g);
        referenceEntry.mo18774d(g);
    }

    /* renamed from: a */
    public static <K, V> void m18900a(ReferenceEntry<K, V> referenceEntry, ReferenceEntry<K, V> referenceEntry2) {
        referenceEntry.mo18778b(referenceEntry2);
        referenceEntry2.mo18780a(referenceEntry);
    }

    /* renamed from: a */
    public static <K, V> void m18902a(ReferenceEntry<K, V> referenceEntry) {
        ReferenceEntry<K, V> g = m18883g();
        referenceEntry.mo18778b(g);
        referenceEntry.mo18780a(g);
    }

    /* renamed from: b */
    public static <E> ArrayList<E> m18890b(Collection<E> collection) {
        ArrayList<E> arrayList = new ArrayList<>(collection.size());
        Iterators.m18285a(arrayList, collection.iterator());
        return arrayList;
    }

    /* renamed from: a */
    public final Segment<K, V>[] m18905a(int i) {
        return new Segment[i];
    }

    /* renamed from: a */
    public V m18898a(K k, CacheLoader<? super K, V> cacheLoader) throws ExecutionException {
        Preconditions.m19035a(k);
        int b = m18891b(k);
        return m18888c(b).m18837a((Segment<K, V>) k, b, (CacheLoader<? super Segment<K, V>, V>) cacheLoader);
    }

    /* renamed from: a */
    public V m18899a(K k) throws ExecutionException {
        return m18898a((LocalCache<K, V>) k, (CacheLoader<? super LocalCache<K, V>, V>) this.f24636v);
    }
}
