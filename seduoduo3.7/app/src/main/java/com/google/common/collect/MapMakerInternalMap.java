package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Equivalence;
import com.google.common.base.Preconditions;
import com.google.common.collect.MapMaker;
import com.google.common.collect.MapMakerInternalMap.InternalEntry;
import com.google.common.collect.MapMakerInternalMap.Segment;
import com.google.common.primitives.Ints;
import com.lody.virtual.remote.InstalledAppInfo;
import java.io.Serializable;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;

@GwtIncompatible
/* loaded from: classes2.dex */
public class MapMakerInternalMap<K, V, E extends InternalEntry<K, V, E>, S extends Segment<K, V, E, S>> extends AbstractMap<K, V> implements ConcurrentMap<K, V>, Serializable {

    /* renamed from: a */
    public static final WeakValueReference<Object, Object, DummyInternalEntry> f25231a = new WeakValueReference<Object, Object, DummyInternalEntry>() { // from class: com.google.common.collect.MapMakerInternalMap.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.common.collect.MapMakerInternalMap.WeakValueReference
        /* renamed from: a */
        public DummyInternalEntry mo18076a() {
            return null;
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public WeakValueReference<Object, Object, DummyInternalEntry> mo18075a(ReferenceQueue<Object> referenceQueue, DummyInternalEntry dummyInternalEntry) {
            return this;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.WeakValueReference
        public void clear() {
        }

        @Override // com.google.common.collect.MapMakerInternalMap.WeakValueReference
        public Object get() {
            return null;
        }
    };

    /* renamed from: b */
    public final transient int f25232b;

    /* renamed from: c */
    public final transient int f25233c;

    /* renamed from: d */
    public final transient Segment<K, V, E, S>[] f25234d;

    /* renamed from: e */
    public final int f25235e;

    /* renamed from: f */
    public final Equivalence<Object> f25236f;

    /* renamed from: g */
    public final transient InternalEntryHelper<K, V, E, S> f25237g;

    /* renamed from: h */
    public transient Set<K> f25238h;

    /* renamed from: i */
    public transient Collection<V> f25239i;

    /* renamed from: j */
    public transient Set<Map.Entry<K, V>> f25240j;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static abstract class AbstractStrongKeyEntry<K, V, E extends InternalEntry<K, V, E>> implements InternalEntry<K, V, E> {

        /* renamed from: a */
        public final K f25242a;

        /* renamed from: b */
        public final int f25243b;

        /* renamed from: c */
        public final E f25244c;

        public AbstractStrongKeyEntry(K k, int i, E e) {
            this.f25242a = k;
            this.f25243b = i;
            this.f25244c = e;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InternalEntry
        /* renamed from: c */
        public int mo18154c() {
            return this.f25243b;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InternalEntry
        /* renamed from: d */
        public E mo18153d() {
            return this.f25244c;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InternalEntry
        public K getKey() {
            return this.f25242a;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static abstract class AbstractWeakKeyEntry<K, V, E extends InternalEntry<K, V, E>> extends WeakReference<K> implements InternalEntry<K, V, E> {

        /* renamed from: a */
        public final int f25245a;

        /* renamed from: b */
        public final E f25246b;

        public AbstractWeakKeyEntry(ReferenceQueue<K> referenceQueue, K k, int i, E e) {
            super(k, referenceQueue);
            this.f25245a = i;
            this.f25246b = e;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InternalEntry
        /* renamed from: c */
        public int mo18154c() {
            return this.f25245a;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InternalEntry
        /* renamed from: d */
        public E mo18153d() {
            return this.f25246b;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InternalEntry
        public K getKey() {
            return get();
        }
    }

    /* loaded from: classes2.dex */
    static final class CleanupMapTask implements Runnable {

        /* renamed from: a */
        public final WeakReference<MapMakerInternalMap<?, ?, ?, ?>> f25247a;

        @Override // java.lang.Runnable
        public void run() {
            MapMakerInternalMap<?, ?, ?, ?> mapMakerInternalMap = this.f25247a.get();
            if (mapMakerInternalMap != null) {
                for (Segment<?, ?, ?, ?> segment : mapMakerInternalMap.f25234d) {
                    segment.m18126h();
                }
                return;
            }
            throw new CancellationException();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class DummyInternalEntry implements InternalEntry<Object, Object, DummyInternalEntry> {
        public DummyInternalEntry() {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InternalEntry
        /* renamed from: c */
        public int mo18154c() {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InternalEntry
        public Object getKey() {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InternalEntry
        public Object getValue() {
            throw new AssertionError();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.common.collect.MapMakerInternalMap.InternalEntry
        /* renamed from: d */
        public DummyInternalEntry mo18153d() {
            throw new AssertionError();
        }
    }

    /* loaded from: classes2.dex */
    final class EntryIterator extends MapMakerInternalMap<K, V, E, S>.HashIterator<Map.Entry<K, V>> {
        public EntryIterator() {
            super();
        }

        @Override // java.util.Iterator
        public Map.Entry<K, V> next() {
            return m18157c();
        }
    }

    /* loaded from: classes2.dex */
    final class EntrySet extends SafeToArraySet<Map.Entry<K, V>> {
        public EntrySet() {
            super();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            MapMakerInternalMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map.Entry entry;
            Object key;
            Object obj2;
            return (obj instanceof Map.Entry) && (key = (entry = (Map.Entry) obj).getKey()) != null && (obj2 = MapMakerInternalMap.this.get(key)) != null && MapMakerInternalMap.this.m18162c().m19096b(entry.getValue(), obj2);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return MapMakerInternalMap.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new EntryIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map.Entry entry;
            Object key;
            return (obj instanceof Map.Entry) && (key = (entry = (Map.Entry) obj).getKey()) != null && MapMakerInternalMap.this.remove(key, entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return MapMakerInternalMap.this.size();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public interface InternalEntry<K, V, E extends InternalEntry<K, V, E>> {
        /* renamed from: c */
        int mo18154c();

        /* renamed from: d */
        E mo18153d();

        K getKey();

        V getValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public interface InternalEntryHelper<K, V, E extends InternalEntry<K, V, E>, S extends Segment<K, V, E, S>> {
        /* renamed from: a */
        E mo18090a(S s, E e, E e2);

        /* renamed from: a */
        E mo18088a(S s, K k, int i, E e);

        /* renamed from: a */
        S mo18084a(MapMakerInternalMap<K, V, E, S> mapMakerInternalMap, int i, int i2);

        /* renamed from: a */
        Strength mo18091a();

        /* renamed from: a */
        void mo18089a(S s, E e, V v);
    }

    /* loaded from: classes2.dex */
    final class KeyIterator extends MapMakerInternalMap<K, V, E, S>.HashIterator<K> {
        public KeyIterator() {
            super();
        }

        @Override // java.util.Iterator
        public K next() {
            return m18157c().getKey();
        }
    }

    /* loaded from: classes2.dex */
    final class KeySet extends SafeToArraySet<K> {
        public KeySet() {
            super();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            MapMakerInternalMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return MapMakerInternalMap.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return MapMakerInternalMap.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new KeyIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return MapMakerInternalMap.this.remove(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return MapMakerInternalMap.this.size();
        }
    }

    /* loaded from: classes2.dex */
    private static abstract class SafeToArraySet<E> extends AbstractSet<E> {
        public SafeToArraySet() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public Object[] toArray() {
            return MapMakerInternalMap.m18163b((Collection) this).toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public <T> T[] toArray(T[] tArr) {
            return (T[]) MapMakerInternalMap.m18163b((Collection) this).toArray(tArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static abstract class Segment<K, V, E extends InternalEntry<K, V, E>, S extends Segment<K, V, E, S>> extends ReentrantLock {

        /* renamed from: a */
        public final MapMakerInternalMap<K, V, E, S> f25255a;

        /* renamed from: b */
        public volatile int f25256b;

        /* renamed from: c */
        public int f25257c;

        /* renamed from: d */
        public int f25258d;

        /* renamed from: e */
        public volatile AtomicReferenceArray<E> f25259e;

        /* renamed from: f */
        public final int f25260f;

        /* renamed from: g */
        public final AtomicInteger f25261g = new AtomicInteger();

        public Segment(MapMakerInternalMap<K, V, E, S> mapMakerInternalMap, int i, int i2) {
            this.f25255a = mapMakerInternalMap;
            this.f25260f = i2;
            m18141a(m18139b(i));
        }

        /* renamed from: a */
        public void m18148a(E e, V v) {
            this.f25255a.f25237g.mo18089a((InternalEntryHelper<K, V, E, S>) mo18078j(), (S) e, (E) v);
        }

        /* renamed from: b */
        public AtomicReferenceArray<E> m18139b(int i) {
            return new AtomicReferenceArray<>(i);
        }

        /* renamed from: c */
        public void m18131c(ReferenceQueue<V> referenceQueue) {
            int i = 0;
            do {
                Reference<? extends V> poll = referenceQueue.poll();
                if (poll != null) {
                    this.f25255a.m18170a((WeakValueReference) ((WeakValueReference) poll));
                    i++;
                } else {
                    return;
                }
            } while (i != 16);
        }

        /* renamed from: d */
        public E m18130d(Object obj, int i) {
            return m18132c(obj, i);
        }

        /* renamed from: d */
        public void mo18080d() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: e */
        public V m18129e(Object obj, int i) {
            lock();
            try {
                m18127g();
                int i2 = this.f25256b;
                AtomicReferenceArray<E> atomicReferenceArray = this.f25259e;
                int length = (atomicReferenceArray.length() - 1) & i;
                E e = atomicReferenceArray.get(length);
                for (InternalEntry internalEntry = e; internalEntry != null; internalEntry = internalEntry.mo18153d()) {
                    Object key = internalEntry.getKey();
                    if (internalEntry.mo18154c() == i && key != null && this.f25255a.f25236f.m19096b(obj, key)) {
                        V v = (V) internalEntry.getValue();
                        if (v == null && !m18138b(internalEntry)) {
                            return null;
                        }
                        this.f25257c++;
                        atomicReferenceArray.set(length, m18137b(e, internalEntry));
                        this.f25256b--;
                        return v;
                    }
                }
                return null;
            } finally {
                unlock();
            }
        }

        /* renamed from: e */
        public void mo18079e() {
        }

        /* renamed from: f */
        public void m18128f() {
            if ((this.f25261g.incrementAndGet() & 63) == 0) {
                m18126h();
            }
        }

        /* renamed from: g */
        public void m18127g() {
            m18125i();
        }

        /* renamed from: h */
        public void m18126h() {
            m18125i();
        }

        /* renamed from: i */
        public void m18125i() {
            if (tryLock()) {
                try {
                    mo18079e();
                    this.f25261g.set(0);
                } finally {
                    unlock();
                }
            }
        }

        /* renamed from: j */
        public abstract S mo18078j();

        /* renamed from: l */
        public void m18124l() {
            if (tryLock()) {
                try {
                    mo18079e();
                } finally {
                    unlock();
                }
            }
        }

        /* renamed from: a */
        public E m18149a(E e, E e2) {
            return this.f25255a.f25237g.mo18090a((InternalEntryHelper<K, V, E, S>) mo18078j(), (InternalEntry) e, (InternalEntry) e2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: b */
        public void m18134b(ReferenceQueue<K> referenceQueue) {
            int i = 0;
            do {
                Reference<? extends K> poll = referenceQueue.poll();
                if (poll != null) {
                    this.f25255a.m18165b((MapMakerInternalMap<K, V, E, S>) ((InternalEntry) poll));
                    i++;
                } else {
                    return;
                }
            } while (i != 16);
        }

        /* renamed from: a */
        public void m18141a(AtomicReferenceArray<E> atomicReferenceArray) {
            this.f25258d = (atomicReferenceArray.length() * 3) / 4;
            int i = this.f25258d;
            if (i == this.f25260f) {
                this.f25258d = i + 1;
            }
            this.f25259e = atomicReferenceArray;
        }

        /* renamed from: c */
        public E m18132c(Object obj, int i) {
            if (this.f25256b == 0) {
                return null;
            }
            for (E a = m18152a(i); a != null; a = (E) a.mo18153d()) {
                if (a.mo18154c() == i) {
                    Object key = a.getKey();
                    if (key == null) {
                        m18124l();
                    } else if (this.f25255a.f25236f.m19096b(obj, key)) {
                        return a;
                    }
                }
            }
            return null;
        }

        /* renamed from: b */
        public V m18136b(Object obj, int i) {
            try {
                E d = m18130d(obj, i);
                if (d == null) {
                    return null;
                }
                V v = (V) d.getValue();
                if (v == null) {
                    m18124l();
                }
                return v;
            } finally {
                m18128f();
            }
        }

        /* renamed from: a */
        public <T> void m18142a(ReferenceQueue<T> referenceQueue) {
            do {
            } while (referenceQueue.poll() != null);
        }

        /* renamed from: a */
        public E m18152a(int i) {
            AtomicReferenceArray<E> atomicReferenceArray = this.f25259e;
            return atomicReferenceArray.get(i & (atomicReferenceArray.length() - 1));
        }

        /* renamed from: a */
        public boolean m18147a(Object obj, int i) {
            try {
                boolean z = false;
                if (this.f25256b == 0) {
                    return false;
                }
                E d = m18130d(obj, i);
                if (d != null) {
                    if (d.getValue() != null) {
                        z = true;
                    }
                }
                return z;
            } finally {
                m18128f();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: b */
        public V m18135b(K k, int i, V v) {
            lock();
            try {
                m18127g();
                AtomicReferenceArray<E> atomicReferenceArray = this.f25259e;
                int length = (atomicReferenceArray.length() - 1) & i;
                E e = atomicReferenceArray.get(length);
                for (InternalEntry internalEntry = e; internalEntry != null; internalEntry = internalEntry.mo18153d()) {
                    Object key = internalEntry.getKey();
                    if (internalEntry.mo18154c() == i && key != null && this.f25255a.f25236f.m19096b(k, key)) {
                        V v2 = (V) internalEntry.getValue();
                        if (v2 == null) {
                            if (m18138b(internalEntry)) {
                                int i2 = this.f25256b;
                                this.f25257c++;
                                atomicReferenceArray.set(length, m18137b(e, internalEntry));
                                this.f25256b--;
                            }
                            return null;
                        }
                        this.f25257c++;
                        m18148a((Segment<K, V, E, S>) internalEntry, (InternalEntry) v);
                        return v2;
                    }
                }
                return null;
            } finally {
                unlock();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: c */
        public void m18133c() {
            AtomicReferenceArray<E> atomicReferenceArray = this.f25259e;
            int length = atomicReferenceArray.length();
            if (length < 1073741824) {
                int i = this.f25256b;
                AtomicReferenceArray<E> atomicReferenceArray2 = (AtomicReferenceArray<E>) m18139b(length << 1);
                this.f25258d = (atomicReferenceArray2.length() * 3) / 4;
                int length2 = atomicReferenceArray2.length() - 1;
                for (int i2 = 0; i2 < length; i2++) {
                    E e = atomicReferenceArray.get(i2);
                    if (e != null) {
                        InternalEntry d = e.mo18153d();
                        int c = e.mo18154c() & length2;
                        if (d == null) {
                            atomicReferenceArray2.set(c, e);
                        } else {
                            InternalEntry internalEntry = e;
                            while (d != null) {
                                int c2 = d.mo18154c() & length2;
                                if (c2 != c) {
                                    internalEntry = d;
                                    c = c2;
                                }
                                d = d.mo18153d();
                            }
                            atomicReferenceArray2.set(c, internalEntry);
                            while (e != internalEntry) {
                                int c3 = e.mo18154c() & length2;
                                InternalEntry a = m18149a(e, (InternalEntry) atomicReferenceArray2.get(c3));
                                if (a != null) {
                                    atomicReferenceArray2.set(c3, a);
                                } else {
                                    i--;
                                }
                                e = e.mo18153d();
                            }
                        }
                    }
                }
                this.f25259e = atomicReferenceArray2;
                this.f25256b = i;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public V m18143a(K k, int i, V v, boolean z) {
            lock();
            try {
                m18127g();
                int i2 = this.f25256b + 1;
                if (i2 > this.f25258d) {
                    m18133c();
                    i2 = this.f25256b + 1;
                }
                AtomicReferenceArray<E> atomicReferenceArray = this.f25259e;
                int length = (atomicReferenceArray.length() - 1) & i;
                E e = atomicReferenceArray.get(length);
                for (InternalEntry internalEntry = e; internalEntry != null; internalEntry = internalEntry.mo18153d()) {
                    Object key = internalEntry.getKey();
                    if (internalEntry.mo18154c() == i && key != null && this.f25255a.f25236f.m19096b(k, key)) {
                        V v2 = (V) internalEntry.getValue();
                        if (v2 == null) {
                            this.f25257c++;
                            m18148a((Segment<K, V, E, S>) internalEntry, (InternalEntry) v);
                            this.f25256b = this.f25256b;
                            return null;
                        } else if (z) {
                            return v2;
                        } else {
                            this.f25257c++;
                            m18148a((Segment<K, V, E, S>) internalEntry, (InternalEntry) v);
                            return v2;
                        }
                    }
                }
                this.f25257c++;
                E a = this.f25255a.f25237g.mo18088a(mo18078j(), k, i, e);
                m18148a((Segment<K, V, E, S>) a, (E) v);
                atomicReferenceArray.set(length, a);
                this.f25256b = i2;
                return null;
            } finally {
                unlock();
            }
        }

        /* renamed from: b */
        public void m18140b() {
            if (this.f25256b != 0) {
                lock();
                try {
                    AtomicReferenceArray<E> atomicReferenceArray = this.f25259e;
                    for (int i = 0; i < atomicReferenceArray.length(); i++) {
                        atomicReferenceArray.set(i, null);
                    }
                    mo18080d();
                    this.f25261g.set(0);
                    this.f25257c++;
                    this.f25256b = 0;
                } finally {
                    unlock();
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public boolean m18144a(K k, int i, V v, V v2) {
            lock();
            try {
                m18127g();
                AtomicReferenceArray<E> atomicReferenceArray = this.f25259e;
                int length = (atomicReferenceArray.length() - 1) & i;
                E e = atomicReferenceArray.get(length);
                for (InternalEntry internalEntry = e; internalEntry != null; internalEntry = internalEntry.mo18153d()) {
                    Object key = internalEntry.getKey();
                    if (internalEntry.mo18154c() == i && key != null && this.f25255a.f25236f.m19096b(k, key)) {
                        Object value = internalEntry.getValue();
                        if (value == null) {
                            if (m18138b(internalEntry)) {
                                int i2 = this.f25256b;
                                this.f25257c++;
                                atomicReferenceArray.set(length, m18137b(e, internalEntry));
                                this.f25256b--;
                            }
                            return false;
                        } else if (!this.f25255a.m18162c().m19096b(v, value)) {
                            return false;
                        } else {
                            this.f25257c++;
                            m18148a((Segment<K, V, E, S>) internalEntry, (InternalEntry) v2);
                            return true;
                        }
                    }
                }
                return false;
            } finally {
                unlock();
            }
        }

        /* renamed from: b */
        public E m18137b(E e, E e2) {
            int i = this.f25256b;
            E e3 = (E) e2.mo18153d();
            while (e != e2) {
                E a = m18149a((InternalEntry) e, (InternalEntry) e3);
                if (a != null) {
                    e3 = a;
                } else {
                    i--;
                }
                e = (E) e.mo18153d();
            }
            this.f25256b = i;
            return e3;
        }

        /* renamed from: b */
        public static <K, V, E extends InternalEntry<K, V, E>> boolean m18138b(E e) {
            return e.getValue() == null;
        }

        /* JADX WARN: Code restructure failed: missing block: B:12:0x003f, code lost:
            if (r8.f25255a.m18162c().m19096b(r11, r4.getValue()) == false) goto L14;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0041, code lost:
            r5 = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0047, code lost:
            if (m18138b(r4) == false) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0049, code lost:
            r8.f25257c++;
            r0.set(r1, m18137b(r3, r4));
            r8.f25256b--;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x005d, code lost:
            return r5;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0061, code lost:
            return false;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean m18145a(java.lang.Object r9, int r10, java.lang.Object r11) {
            /*
                r8 = this;
                r8.lock()
                r8.m18127g()     // Catch: java.lang.Throwable -> L6b
                int r0 = r8.f25256b     // Catch: java.lang.Throwable -> L6b
                java.util.concurrent.atomic.AtomicReferenceArray<E extends com.google.common.collect.MapMakerInternalMap$InternalEntry<K, V, E>> r0 = r8.f25259e     // Catch: java.lang.Throwable -> L6b
                int r1 = r0.length()     // Catch: java.lang.Throwable -> L6b
                r2 = 1
                int r1 = r1 - r2
                r1 = r1 & r10
                java.lang.Object r3 = r0.get(r1)     // Catch: java.lang.Throwable -> L6b
                com.google.common.collect.MapMakerInternalMap$InternalEntry r3 = (com.google.common.collect.MapMakerInternalMap.InternalEntry) r3     // Catch: java.lang.Throwable -> L6b
                r4 = r3
            L18:
                r5 = 0
                if (r4 == 0) goto L67
                java.lang.Object r6 = r4.getKey()     // Catch: java.lang.Throwable -> L6b
                int r7 = r4.mo18154c()     // Catch: java.lang.Throwable -> L6b
                if (r7 != r10) goto L62
                if (r6 == 0) goto L62
                com.google.common.collect.MapMakerInternalMap<K, V, E extends com.google.common.collect.MapMakerInternalMap$InternalEntry<K, V, E>, S extends com.google.common.collect.MapMakerInternalMap$Segment<K, V, E, S>> r7 = r8.f25255a     // Catch: java.lang.Throwable -> L6b
                com.google.common.base.Equivalence<java.lang.Object> r7 = r7.f25236f     // Catch: java.lang.Throwable -> L6b
                boolean r6 = r7.m19096b(r9, r6)     // Catch: java.lang.Throwable -> L6b
                if (r6 == 0) goto L62
                java.lang.Object r9 = r4.getValue()     // Catch: java.lang.Throwable -> L6b
                com.google.common.collect.MapMakerInternalMap<K, V, E extends com.google.common.collect.MapMakerInternalMap$InternalEntry<K, V, E>, S extends com.google.common.collect.MapMakerInternalMap$Segment<K, V, E, S>> r10 = r8.f25255a     // Catch: java.lang.Throwable -> L6b
                com.google.common.base.Equivalence r10 = r10.m18162c()     // Catch: java.lang.Throwable -> L6b
                boolean r9 = r10.m19096b(r11, r9)     // Catch: java.lang.Throwable -> L6b
                if (r9 == 0) goto L43
                r5 = 1
                goto L49
            L43:
                boolean r9 = m18138b(r4)     // Catch: java.lang.Throwable -> L6b
                if (r9 == 0) goto L5e
            L49:
                int r9 = r8.f25257c     // Catch: java.lang.Throwable -> L6b
                int r9 = r9 + r2
                r8.f25257c = r9     // Catch: java.lang.Throwable -> L6b
                com.google.common.collect.MapMakerInternalMap$InternalEntry r9 = r8.m18137b(r3, r4)     // Catch: java.lang.Throwable -> L6b
                int r10 = r8.f25256b     // Catch: java.lang.Throwable -> L6b
                int r10 = r10 - r2
                r0.set(r1, r9)     // Catch: java.lang.Throwable -> L6b
                r8.f25256b = r10     // Catch: java.lang.Throwable -> L6b
                r8.unlock()
                return r5
            L5e:
                r8.unlock()
                return r5
            L62:
                com.google.common.collect.MapMakerInternalMap$InternalEntry r4 = r4.mo18153d()     // Catch: java.lang.Throwable -> L6b
                goto L18
            L67:
                r8.unlock()
                return r5
            L6b:
                r9 = move-exception
                r8.unlock()
                throw r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.common.collect.MapMakerInternalMap.Segment.m18145a(java.lang.Object, int, java.lang.Object):boolean");
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public boolean m18150a(E e, int i) {
            lock();
            try {
                int i2 = this.f25256b;
                AtomicReferenceArray<E> atomicReferenceArray = this.f25259e;
                int length = i & (atomicReferenceArray.length() - 1);
                E e2 = atomicReferenceArray.get(length);
                for (InternalEntry internalEntry = e2; internalEntry != null; internalEntry = internalEntry.mo18153d()) {
                    if (internalEntry == e) {
                        this.f25257c++;
                        atomicReferenceArray.set(length, m18137b(e2, internalEntry));
                        this.f25256b--;
                        return true;
                    }
                }
                return false;
            } finally {
                unlock();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public boolean m18146a(K k, int i, WeakValueReference<K, V, E> weakValueReference) {
            lock();
            try {
                int i2 = this.f25256b;
                AtomicReferenceArray<E> atomicReferenceArray = this.f25259e;
                int length = (atomicReferenceArray.length() - 1) & i;
                E e = atomicReferenceArray.get(length);
                for (InternalEntry internalEntry = e; internalEntry != null; internalEntry = internalEntry.mo18153d()) {
                    Object key = internalEntry.getKey();
                    if (internalEntry.mo18154c() == i && key != null && this.f25255a.f25236f.m19096b(k, key)) {
                        if (((WeakValueEntry) internalEntry).mo18077e() != weakValueReference) {
                            return false;
                        } else {
                            this.f25257c++;
                            atomicReferenceArray.set(length, m18137b(e, internalEntry));
                            this.f25256b--;
                            return true;
                        }
                    }
                }
                return false;
            } finally {
                unlock();
            }
        }

        /* renamed from: a */
        public V m18151a(E e) {
            if (e.getKey() == null) {
                m18124l();
                return null;
            }
            V v = (V) e.getValue();
            if (v != null) {
                return v;
            }
            m18124l();
            return null;
        }
    }

    /* loaded from: classes2.dex */
    private static final class SerializationProxy<K, V> extends AbstractSerializationProxy<K, V> {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public enum Strength {
        STRONG { // from class: com.google.common.collect.MapMakerInternalMap.Strength.1
            @Override // com.google.common.collect.MapMakerInternalMap.Strength
            /* renamed from: c */
            public Equivalence<Object> mo18123c() {
                return Equivalence.m19098b();
            }
        },
        WEAK { // from class: com.google.common.collect.MapMakerInternalMap.Strength.2
            @Override // com.google.common.collect.MapMakerInternalMap.Strength
            /* renamed from: c */
            public Equivalence<Object> mo18123c() {
                return Equivalence.m19095c();
            }
        };

        /* renamed from: c */
        public abstract Equivalence<Object> mo18123c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class StrongKeyDummyValueEntry<K> extends AbstractStrongKeyEntry<K, MapMaker.Dummy, StrongKeyDummyValueEntry<K>> implements StrongValueEntry<K, MapMaker.Dummy, StrongKeyDummyValueEntry<K>> {

        /* loaded from: classes2.dex */
        static final class Helper<K> implements InternalEntryHelper<K, MapMaker.Dummy, StrongKeyDummyValueEntry<K>, StrongKeyDummyValueSegment<K>> {

            /* renamed from: a */
            public static final Helper<?> f25265a = new Helper<>();

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            /* renamed from: a */
            public /* bridge */ /* synthetic */ InternalEntry mo18090a(Segment segment, InternalEntry internalEntry, InternalEntry internalEntry2) {
                return m18120a((StrongKeyDummyValueSegment) ((StrongKeyDummyValueSegment) segment), (StrongKeyDummyValueEntry) ((StrongKeyDummyValueEntry) internalEntry), (StrongKeyDummyValueEntry) ((StrongKeyDummyValueEntry) internalEntry2));
            }

            /* renamed from: a */
            public void m18121a(StrongKeyDummyValueSegment<K> strongKeyDummyValueSegment, StrongKeyDummyValueEntry<K> strongKeyDummyValueEntry, MapMaker.Dummy dummy) {
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            /* renamed from: a */
            public /* bridge */ /* synthetic */ InternalEntry mo18088a(Segment segment, Object obj, int i, InternalEntry internalEntry) {
                return m18119a((StrongKeyDummyValueSegment<StrongKeyDummyValueSegment<K>>) segment, (StrongKeyDummyValueSegment<K>) obj, i, (StrongKeyDummyValueEntry<StrongKeyDummyValueSegment<K>>) internalEntry);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            /* renamed from: a */
            public /* bridge */ /* synthetic */ void mo18089a(Segment segment, InternalEntry internalEntry, MapMaker.Dummy dummy) {
                m18121a((StrongKeyDummyValueSegment) ((StrongKeyDummyValueSegment) segment), (StrongKeyDummyValueEntry) ((StrongKeyDummyValueEntry) internalEntry), dummy);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            /* renamed from: a */
            public Strength mo18091a() {
                return Strength.STRONG;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            /* renamed from: a */
            public StrongKeyDummyValueSegment<K> mo18084a(MapMakerInternalMap<K, MapMaker.Dummy, StrongKeyDummyValueEntry<K>, StrongKeyDummyValueSegment<K>> mapMakerInternalMap, int i, int i2) {
                return new StrongKeyDummyValueSegment<>(mapMakerInternalMap, i, i2);
            }

            /* renamed from: a */
            public StrongKeyDummyValueEntry<K> m18120a(StrongKeyDummyValueSegment<K> strongKeyDummyValueSegment, StrongKeyDummyValueEntry<K> strongKeyDummyValueEntry, StrongKeyDummyValueEntry<K> strongKeyDummyValueEntry2) {
                return strongKeyDummyValueEntry.m18122a(strongKeyDummyValueEntry2);
            }

            /* renamed from: a */
            public StrongKeyDummyValueEntry<K> m18119a(StrongKeyDummyValueSegment<K> strongKeyDummyValueSegment, K k, int i, StrongKeyDummyValueEntry<K> strongKeyDummyValueEntry) {
                return new StrongKeyDummyValueEntry<>(k, i, strongKeyDummyValueEntry);
            }
        }

        public StrongKeyDummyValueEntry(K k, int i, StrongKeyDummyValueEntry<K> strongKeyDummyValueEntry) {
            super(k, i, strongKeyDummyValueEntry);
        }

        /* renamed from: a */
        public StrongKeyDummyValueEntry<K> m18122a(StrongKeyDummyValueEntry<K> strongKeyDummyValueEntry) {
            return new StrongKeyDummyValueEntry<>(this.f25242a, this.f25243b, strongKeyDummyValueEntry);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InternalEntry
        public MapMaker.Dummy getValue() {
            return MapMaker.Dummy.VALUE;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class StrongKeyDummyValueSegment<K> extends Segment<K, MapMaker.Dummy, StrongKeyDummyValueEntry<K>, StrongKeyDummyValueSegment<K>> {
        public StrongKeyDummyValueSegment(MapMakerInternalMap<K, MapMaker.Dummy, StrongKeyDummyValueEntry<K>, StrongKeyDummyValueSegment<K>> mapMakerInternalMap, int i, int i2) {
            super(mapMakerInternalMap, i, i2);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        /* renamed from: j */
        public StrongKeyDummyValueSegment<K> mo18078j() {
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class StrongKeyStrongValueEntry<K, V> extends AbstractStrongKeyEntry<K, V, StrongKeyStrongValueEntry<K, V>> implements StrongValueEntry<K, V, StrongKeyStrongValueEntry<K, V>> {

        /* renamed from: d */
        public volatile V f25266d = null;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes2.dex */
        public static final class Helper<K, V> implements InternalEntryHelper<K, V, StrongKeyStrongValueEntry<K, V>, StrongKeyStrongValueSegment<K, V>> {

            /* renamed from: a */
            public static final Helper<?, ?> f25267a = new Helper<>();

            /* renamed from: b */
            public static <K, V> Helper<K, V> m18113b() {
                return (Helper<K, V>) f25267a;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            /* renamed from: a */
            public /* bridge */ /* synthetic */ InternalEntry mo18090a(Segment segment, InternalEntry internalEntry, InternalEntry internalEntry2) {
                return m18116a((StrongKeyStrongValueSegment) ((StrongKeyStrongValueSegment) segment), (StrongKeyStrongValueEntry) ((StrongKeyStrongValueEntry) internalEntry), (StrongKeyStrongValueEntry) ((StrongKeyStrongValueEntry) internalEntry2));
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            /* renamed from: a */
            public /* bridge */ /* synthetic */ InternalEntry mo18088a(Segment segment, Object obj, int i, InternalEntry internalEntry) {
                return m18114a((StrongKeyStrongValueSegment<StrongKeyStrongValueSegment<K, V>, V>) segment, (StrongKeyStrongValueSegment<K, V>) obj, i, (StrongKeyStrongValueEntry<StrongKeyStrongValueSegment<K, V>, V>) internalEntry);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            /* renamed from: a */
            public /* bridge */ /* synthetic */ void mo18089a(Segment segment, InternalEntry internalEntry, Object obj) {
                m18115a((StrongKeyStrongValueSegment<K, StrongKeyStrongValueEntry<K, V>>) segment, (StrongKeyStrongValueEntry<K, StrongKeyStrongValueEntry<K, V>>) internalEntry, (StrongKeyStrongValueEntry<K, V>) obj);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            /* renamed from: a */
            public Strength mo18091a() {
                return Strength.STRONG;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            /* renamed from: a */
            public StrongKeyStrongValueSegment<K, V> mo18084a(MapMakerInternalMap<K, V, StrongKeyStrongValueEntry<K, V>, StrongKeyStrongValueSegment<K, V>> mapMakerInternalMap, int i, int i2) {
                return new StrongKeyStrongValueSegment<>(mapMakerInternalMap, i, i2);
            }

            /* renamed from: a */
            public StrongKeyStrongValueEntry<K, V> m18116a(StrongKeyStrongValueSegment<K, V> strongKeyStrongValueSegment, StrongKeyStrongValueEntry<K, V> strongKeyStrongValueEntry, StrongKeyStrongValueEntry<K, V> strongKeyStrongValueEntry2) {
                return strongKeyStrongValueEntry.m18118a((StrongKeyStrongValueEntry) strongKeyStrongValueEntry2);
            }

            /* renamed from: a */
            public void m18115a(StrongKeyStrongValueSegment<K, V> strongKeyStrongValueSegment, StrongKeyStrongValueEntry<K, V> strongKeyStrongValueEntry, V v) {
                strongKeyStrongValueEntry.m18117a((StrongKeyStrongValueEntry<K, V>) v);
            }

            /* renamed from: a */
            public StrongKeyStrongValueEntry<K, V> m18114a(StrongKeyStrongValueSegment<K, V> strongKeyStrongValueSegment, K k, int i, StrongKeyStrongValueEntry<K, V> strongKeyStrongValueEntry) {
                return new StrongKeyStrongValueEntry<>(k, i, strongKeyStrongValueEntry);
            }
        }

        public StrongKeyStrongValueEntry(K k, int i, StrongKeyStrongValueEntry<K, V> strongKeyStrongValueEntry) {
            super(k, i, strongKeyStrongValueEntry);
        }

        /* renamed from: a */
        public void m18117a(V v) {
            this.f25266d = v;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InternalEntry
        public V getValue() {
            return this.f25266d;
        }

        /* renamed from: a */
        public StrongKeyStrongValueEntry<K, V> m18118a(StrongKeyStrongValueEntry<K, V> strongKeyStrongValueEntry) {
            StrongKeyStrongValueEntry<K, V> strongKeyStrongValueEntry2 = new StrongKeyStrongValueEntry<>(this.f25242a, this.f25243b, strongKeyStrongValueEntry);
            strongKeyStrongValueEntry2.f25266d = this.f25266d;
            return strongKeyStrongValueEntry2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class StrongKeyStrongValueSegment<K, V> extends Segment<K, V, StrongKeyStrongValueEntry<K, V>, StrongKeyStrongValueSegment<K, V>> {
        public StrongKeyStrongValueSegment(MapMakerInternalMap<K, V, StrongKeyStrongValueEntry<K, V>, StrongKeyStrongValueSegment<K, V>> mapMakerInternalMap, int i, int i2) {
            super(mapMakerInternalMap, i, i2);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        /* renamed from: j */
        public StrongKeyStrongValueSegment<K, V> mo18078j() {
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class StrongKeyWeakValueSegment<K, V> extends Segment<K, V, StrongKeyWeakValueEntry<K, V>, StrongKeyWeakValueSegment<K, V>> {

        /* renamed from: h */
        public final ReferenceQueue<V> f25270h = new ReferenceQueue<>();

        public StrongKeyWeakValueSegment(MapMakerInternalMap<K, V, StrongKeyWeakValueEntry<K, V>, StrongKeyWeakValueSegment<K, V>> mapMakerInternalMap, int i, int i2) {
            super(mapMakerInternalMap, i, i2);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        /* renamed from: d */
        public void mo18080d() {
            m18142a((ReferenceQueue<V>) this.f25270h);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        /* renamed from: e */
        public void mo18079e() {
            m18131c(this.f25270h);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        /* renamed from: j */
        public StrongKeyWeakValueSegment<K, V> mo18078j() {
            return this;
        }
    }

    /* loaded from: classes2.dex */
    interface StrongValueEntry<K, V, E extends InternalEntry<K, V, E>> extends InternalEntry<K, V, E> {
    }

    /* loaded from: classes2.dex */
    final class ValueIterator extends MapMakerInternalMap<K, V, E, S>.HashIterator<V> {
        public ValueIterator() {
            super();
        }

        @Override // java.util.Iterator
        public V next() {
            return m18157c().getValue();
        }
    }

    /* loaded from: classes2.dex */
    final class Values extends AbstractCollection<V> {
        public Values() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            MapMakerInternalMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return MapMakerInternalMap.this.containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return MapMakerInternalMap.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return new ValueIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return MapMakerInternalMap.this.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public Object[] toArray() {
            return MapMakerInternalMap.m18163b((Collection) this).toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) MapMakerInternalMap.m18163b((Collection) this).toArray(tArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class WeakKeyDummyValueEntry<K> extends AbstractWeakKeyEntry<K, MapMaker.Dummy, WeakKeyDummyValueEntry<K>> implements StrongValueEntry<K, MapMaker.Dummy, WeakKeyDummyValueEntry<K>> {

        /* loaded from: classes2.dex */
        static final class Helper<K> implements InternalEntryHelper<K, MapMaker.Dummy, WeakKeyDummyValueEntry<K>, WeakKeyDummyValueSegment<K>> {

            /* renamed from: a */
            public static final Helper<?> f25271a = new Helper<>();

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            /* renamed from: a */
            public /* bridge */ /* synthetic */ InternalEntry mo18090a(Segment segment, InternalEntry internalEntry, InternalEntry internalEntry2) {
                return m18103a((WeakKeyDummyValueSegment) ((WeakKeyDummyValueSegment) segment), (WeakKeyDummyValueEntry) ((WeakKeyDummyValueEntry) internalEntry), (WeakKeyDummyValueEntry) ((WeakKeyDummyValueEntry) internalEntry2));
            }

            /* renamed from: a */
            public void m18104a(WeakKeyDummyValueSegment<K> weakKeyDummyValueSegment, WeakKeyDummyValueEntry<K> weakKeyDummyValueEntry, MapMaker.Dummy dummy) {
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            /* renamed from: a */
            public /* bridge */ /* synthetic */ InternalEntry mo18088a(Segment segment, Object obj, int i, InternalEntry internalEntry) {
                return m18102a((WeakKeyDummyValueSegment<WeakKeyDummyValueSegment<K>>) segment, (WeakKeyDummyValueSegment<K>) obj, i, (WeakKeyDummyValueEntry<WeakKeyDummyValueSegment<K>>) internalEntry);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            /* renamed from: a */
            public /* bridge */ /* synthetic */ void mo18089a(Segment segment, InternalEntry internalEntry, MapMaker.Dummy dummy) {
                m18104a((WeakKeyDummyValueSegment) ((WeakKeyDummyValueSegment) segment), (WeakKeyDummyValueEntry) ((WeakKeyDummyValueEntry) internalEntry), dummy);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            /* renamed from: a */
            public Strength mo18091a() {
                return Strength.STRONG;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            /* renamed from: a */
            public WeakKeyDummyValueSegment<K> mo18084a(MapMakerInternalMap<K, MapMaker.Dummy, WeakKeyDummyValueEntry<K>, WeakKeyDummyValueSegment<K>> mapMakerInternalMap, int i, int i2) {
                return new WeakKeyDummyValueSegment<>(mapMakerInternalMap, i, i2);
            }

            /* renamed from: a */
            public WeakKeyDummyValueEntry<K> m18103a(WeakKeyDummyValueSegment<K> weakKeyDummyValueSegment, WeakKeyDummyValueEntry<K> weakKeyDummyValueEntry, WeakKeyDummyValueEntry<K> weakKeyDummyValueEntry2) {
                if (weakKeyDummyValueEntry.getKey() == null) {
                    return null;
                }
                return weakKeyDummyValueEntry.m18105a(weakKeyDummyValueSegment.f25272h, weakKeyDummyValueEntry2);
            }

            /* renamed from: a */
            public WeakKeyDummyValueEntry<K> m18102a(WeakKeyDummyValueSegment<K> weakKeyDummyValueSegment, K k, int i, WeakKeyDummyValueEntry<K> weakKeyDummyValueEntry) {
                return new WeakKeyDummyValueEntry<>(weakKeyDummyValueSegment.f25272h, k, i, weakKeyDummyValueEntry);
            }
        }

        public WeakKeyDummyValueEntry(ReferenceQueue<K> referenceQueue, K k, int i, WeakKeyDummyValueEntry<K> weakKeyDummyValueEntry) {
            super(referenceQueue, k, i, weakKeyDummyValueEntry);
        }

        /* renamed from: a */
        public WeakKeyDummyValueEntry<K> m18105a(ReferenceQueue<K> referenceQueue, WeakKeyDummyValueEntry<K> weakKeyDummyValueEntry) {
            return new WeakKeyDummyValueEntry<>(referenceQueue, getKey(), this.f25245a, weakKeyDummyValueEntry);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InternalEntry
        public MapMaker.Dummy getValue() {
            return MapMaker.Dummy.VALUE;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class WeakKeyDummyValueSegment<K> extends Segment<K, MapMaker.Dummy, WeakKeyDummyValueEntry<K>, WeakKeyDummyValueSegment<K>> {

        /* renamed from: h */
        public final ReferenceQueue<K> f25272h = new ReferenceQueue<>();

        public WeakKeyDummyValueSegment(MapMakerInternalMap<K, MapMaker.Dummy, WeakKeyDummyValueEntry<K>, WeakKeyDummyValueSegment<K>> mapMakerInternalMap, int i, int i2) {
            super(mapMakerInternalMap, i, i2);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        /* renamed from: d */
        public void mo18080d() {
            m18142a((ReferenceQueue<K>) this.f25272h);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        /* renamed from: e */
        public void mo18079e() {
            m18134b(this.f25272h);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        /* renamed from: j */
        public WeakKeyDummyValueSegment<K> mo18078j() {
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class WeakKeyStrongValueEntry<K, V> extends AbstractWeakKeyEntry<K, V, WeakKeyStrongValueEntry<K, V>> implements StrongValueEntry<K, V, WeakKeyStrongValueEntry<K, V>> {

        /* renamed from: c */
        public volatile V f25273c = null;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes2.dex */
        public static final class Helper<K, V> implements InternalEntryHelper<K, V, WeakKeyStrongValueEntry<K, V>, WeakKeyStrongValueSegment<K, V>> {

            /* renamed from: a */
            public static final Helper<?, ?> f25274a = new Helper<>();

            /* renamed from: b */
            public static <K, V> Helper<K, V> m18095b() {
                return (Helper<K, V>) f25274a;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            /* renamed from: a */
            public /* bridge */ /* synthetic */ InternalEntry mo18090a(Segment segment, InternalEntry internalEntry, InternalEntry internalEntry2) {
                return m18098a((WeakKeyStrongValueSegment) ((WeakKeyStrongValueSegment) segment), (WeakKeyStrongValueEntry) ((WeakKeyStrongValueEntry) internalEntry), (WeakKeyStrongValueEntry) ((WeakKeyStrongValueEntry) internalEntry2));
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            /* renamed from: a */
            public /* bridge */ /* synthetic */ InternalEntry mo18088a(Segment segment, Object obj, int i, InternalEntry internalEntry) {
                return m18096a((WeakKeyStrongValueSegment<WeakKeyStrongValueSegment<K, V>, V>) segment, (WeakKeyStrongValueSegment<K, V>) obj, i, (WeakKeyStrongValueEntry<WeakKeyStrongValueSegment<K, V>, V>) internalEntry);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            /* renamed from: a */
            public /* bridge */ /* synthetic */ void mo18089a(Segment segment, InternalEntry internalEntry, Object obj) {
                m18097a((WeakKeyStrongValueSegment<K, WeakKeyStrongValueEntry<K, V>>) segment, (WeakKeyStrongValueEntry<K, WeakKeyStrongValueEntry<K, V>>) internalEntry, (WeakKeyStrongValueEntry<K, V>) obj);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            /* renamed from: a */
            public Strength mo18091a() {
                return Strength.STRONG;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            /* renamed from: a */
            public WeakKeyStrongValueSegment<K, V> mo18084a(MapMakerInternalMap<K, V, WeakKeyStrongValueEntry<K, V>, WeakKeyStrongValueSegment<K, V>> mapMakerInternalMap, int i, int i2) {
                return new WeakKeyStrongValueSegment<>(mapMakerInternalMap, i, i2);
            }

            /* renamed from: a */
            public WeakKeyStrongValueEntry<K, V> m18098a(WeakKeyStrongValueSegment<K, V> weakKeyStrongValueSegment, WeakKeyStrongValueEntry<K, V> weakKeyStrongValueEntry, WeakKeyStrongValueEntry<K, V> weakKeyStrongValueEntry2) {
                if (weakKeyStrongValueEntry.getKey() == null) {
                    return null;
                }
                return weakKeyStrongValueEntry.m18099a(weakKeyStrongValueSegment.f25275h, weakKeyStrongValueEntry2);
            }

            /* renamed from: a */
            public void m18097a(WeakKeyStrongValueSegment<K, V> weakKeyStrongValueSegment, WeakKeyStrongValueEntry<K, V> weakKeyStrongValueEntry, V v) {
                weakKeyStrongValueEntry.m18100a(v);
            }

            /* renamed from: a */
            public WeakKeyStrongValueEntry<K, V> m18096a(WeakKeyStrongValueSegment<K, V> weakKeyStrongValueSegment, K k, int i, WeakKeyStrongValueEntry<K, V> weakKeyStrongValueEntry) {
                return new WeakKeyStrongValueEntry<>(weakKeyStrongValueSegment.f25275h, k, i, weakKeyStrongValueEntry);
            }
        }

        public WeakKeyStrongValueEntry(ReferenceQueue<K> referenceQueue, K k, int i, WeakKeyStrongValueEntry<K, V> weakKeyStrongValueEntry) {
            super(referenceQueue, k, i, weakKeyStrongValueEntry);
        }

        /* renamed from: a */
        public void m18100a(V v) {
            this.f25273c = v;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InternalEntry
        public V getValue() {
            return this.f25273c;
        }

        /* renamed from: a */
        public WeakKeyStrongValueEntry<K, V> m18099a(ReferenceQueue<K> referenceQueue, WeakKeyStrongValueEntry<K, V> weakKeyStrongValueEntry) {
            WeakKeyStrongValueEntry<K, V> weakKeyStrongValueEntry2 = new WeakKeyStrongValueEntry<>(referenceQueue, getKey(), this.f25245a, weakKeyStrongValueEntry);
            weakKeyStrongValueEntry2.m18100a(this.f25273c);
            return weakKeyStrongValueEntry2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class WeakKeyStrongValueSegment<K, V> extends Segment<K, V, WeakKeyStrongValueEntry<K, V>, WeakKeyStrongValueSegment<K, V>> {

        /* renamed from: h */
        public final ReferenceQueue<K> f25275h = new ReferenceQueue<>();

        public WeakKeyStrongValueSegment(MapMakerInternalMap<K, V, WeakKeyStrongValueEntry<K, V>, WeakKeyStrongValueSegment<K, V>> mapMakerInternalMap, int i, int i2) {
            super(mapMakerInternalMap, i, i2);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        /* renamed from: d */
        public void mo18080d() {
            m18142a((ReferenceQueue<K>) this.f25275h);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        /* renamed from: e */
        public void mo18079e() {
            m18134b(this.f25275h);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        /* renamed from: j */
        public WeakKeyStrongValueSegment<K, V> mo18078j() {
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class WeakKeyWeakValueSegment<K, V> extends Segment<K, V, WeakKeyWeakValueEntry<K, V>, WeakKeyWeakValueSegment<K, V>> {

        /* renamed from: h */
        public final ReferenceQueue<K> f25278h = new ReferenceQueue<>();

        /* renamed from: i */
        public final ReferenceQueue<V> f25279i = new ReferenceQueue<>();

        public WeakKeyWeakValueSegment(MapMakerInternalMap<K, V, WeakKeyWeakValueEntry<K, V>, WeakKeyWeakValueSegment<K, V>> mapMakerInternalMap, int i, int i2) {
            super(mapMakerInternalMap, i, i2);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        /* renamed from: d */
        public void mo18080d() {
            m18142a((ReferenceQueue<K>) this.f25278h);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        /* renamed from: e */
        public void mo18079e() {
            m18134b(this.f25278h);
            m18131c(this.f25279i);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        /* renamed from: j */
        public WeakKeyWeakValueSegment<K, V> mo18078j() {
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public interface WeakValueEntry<K, V, E extends InternalEntry<K, V, E>> extends InternalEntry<K, V, E> {
        /* renamed from: e */
        WeakValueReference<K, V, E> mo18077e();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public interface WeakValueReference<K, V, E extends InternalEntry<K, V, E>> {
        /* renamed from: a */
        E mo18076a();

        /* renamed from: a */
        WeakValueReference<K, V, E> mo18075a(ReferenceQueue<V> referenceQueue, E e);

        void clear();

        V get();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class WeakValueReferenceImpl<K, V, E extends InternalEntry<K, V, E>> extends WeakReference<V> implements WeakValueReference<K, V, E> {

        /* renamed from: a */
        public final E f25280a;

        public WeakValueReferenceImpl(ReferenceQueue<V> referenceQueue, V v, E e) {
            super(v, referenceQueue);
            this.f25280a = e;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.WeakValueReference
        /* renamed from: a */
        public E mo18076a() {
            return this.f25280a;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.WeakValueReference
        /* renamed from: a */
        public WeakValueReference<K, V, E> mo18075a(ReferenceQueue<V> referenceQueue, E e) {
            return new WeakValueReferenceImpl(referenceQueue, get(), e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public final class WriteThroughEntry extends AbstractMapEntry<K, V> {

        /* renamed from: a */
        public final K f25281a;

        /* renamed from: b */
        public V f25282b;

        public WriteThroughEntry(K k, V v) {
            this.f25281a = k;
            this.f25282b = v;
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return this.f25281a.equals(entry.getKey()) && this.f25282b.equals(entry.getValue());
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        public K getKey() {
            return this.f25281a;
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        public V getValue() {
            return this.f25282b;
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        public int hashCode() {
            return this.f25281a.hashCode() ^ this.f25282b.hashCode();
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        public V setValue(V v) {
            V v2 = (V) MapMakerInternalMap.this.put(this.f25281a, v);
            this.f25282b = v;
            return v2;
        }
    }

    public MapMakerInternalMap(MapMaker mapMaker, InternalEntryHelper<K, V, E, S> internalEntryHelper) {
        this.f25235e = Math.min(mapMaker.m18182a(), 65536);
        this.f25236f = mapMaker.m18179c();
        this.f25237g = internalEntryHelper;
        int min = Math.min(mapMaker.m18180b(), (int) InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE);
        int i = 0;
        int i2 = 1;
        int i3 = 1;
        int i4 = 0;
        while (i3 < this.f25235e) {
            i4++;
            i3 <<= 1;
        }
        this.f25233c = 32 - i4;
        this.f25232b = i3 - 1;
        this.f25234d = m18174a(i3);
        int i5 = min / i3;
        while (i2 < (i3 * i5 < min ? i5 + 1 : i5)) {
            i2 <<= 1;
        }
        while (true) {
            Segment<K, V, E, S>[] segmentArr = this.f25234d;
            if (i < segmentArr.length) {
                segmentArr[i] = m18173a(i2, -1);
                i++;
            } else {
                return;
            }
        }
    }

    /* renamed from: b */
    public static int m18166b(int i) {
        int i2 = i + ((i << 15) ^ (-12931));
        int i3 = i2 ^ (i2 >>> 10);
        int i4 = i3 + (i3 << 3);
        int i5 = i4 ^ (i4 >>> 6);
        int i6 = i5 + (i5 << 2) + (i5 << 14);
        return i6 ^ (i6 >>> 16);
    }

    /* renamed from: b */
    public static <K, V, E extends InternalEntry<K, V, E>> WeakValueReference<K, V, E> m18167b() {
        return (WeakValueReference<K, V, E>) f25231a;
    }

    /* renamed from: c */
    public Segment<K, V, E, S> m18161c(int i) {
        return this.f25234d[(i >>> this.f25233c) & this.f25232b];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        for (Segment<K, V, E, S> segment : this.f25234d) {
            segment.m18140b();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        if (obj == null) {
            return false;
        }
        int b = m18164b(obj);
        return m18161c(b).m18147a(obj, b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        if (obj == null) {
            return false;
        }
        Segment<K, V, E, S>[] segmentArr = this.f25234d;
        long j = -1;
        int i = 0;
        while (i < 3) {
            long j2 = 0;
            for (WeakKeyWeakValueSegment weakKeyWeakValueSegment : segmentArr) {
                int i2 = weakKeyWeakValueSegment.f25256b;
                AtomicReferenceArray<E> atomicReferenceArray = weakKeyWeakValueSegment.f25259e;
                for (int i3 = 0; i3 < atomicReferenceArray.length(); i3++) {
                    for (E e = atomicReferenceArray.get(i3); e != null; e = e.mo18153d()) {
                        Object a = weakKeyWeakValueSegment.m18151a((WeakKeyWeakValueSegment) e);
                        if (a != null && m18162c().m19096b(obj, a)) {
                            return true;
                        }
                    }
                }
                j2 += weakKeyWeakValueSegment.f25257c;
            }
            if (j2 == j) {
                return false;
            }
            i++;
            j = j2;
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.f25240j;
        if (set != null) {
            return set;
        }
        EntrySet entrySet = new EntrySet();
        this.f25240j = entrySet;
        return entrySet;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        if (obj == null) {
            return null;
        }
        int b = m18164b(obj);
        return m18161c(b).m18136b(obj, b);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        Segment<K, V, E, S>[] segmentArr = this.f25234d;
        long j = 0;
        for (int i = 0; i < segmentArr.length; i++) {
            if (segmentArr[i].f25256b != 0) {
                return false;
            }
            j += segmentArr[i].f25257c;
        }
        if (j == 0) {
            return true;
        }
        for (int i2 = 0; i2 < segmentArr.length; i2++) {
            if (segmentArr[i2].f25256b != 0) {
                return false;
            }
            j -= segmentArr[i2].f25257c;
        }
        return j == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        Set<K> set = this.f25238h;
        if (set != null) {
            return set;
        }
        KeySet keySet = new KeySet();
        this.f25238h = keySet;
        return keySet;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k, V v) {
        Preconditions.m19035a(k);
        Preconditions.m19035a(v);
        int b = m18164b(k);
        return m18161c(b).m18143a((Segment<K, V, E, S>) k, b, (int) v, false);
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
        int b = m18164b(k);
        return m18161c(b).m18143a((Segment<K, V, E, S>) k, b, (int) v, true);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        if (obj == null) {
            return null;
        }
        int b = m18164b(obj);
        return m18161c(b).m18129e(obj, b);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean replace(K k, V v, V v2) {
        Preconditions.m19035a(k);
        Preconditions.m19035a(v2);
        if (v == null) {
            return false;
        }
        int b = m18164b(k);
        return m18161c(b).m18144a((Segment<K, V, E, S>) k, b, v, v2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        long j = 0;
        for (Segment<K, V, E, S> segment : this.f25234d) {
            j += segment.f25256b;
        }
        return Ints.m17124b(j);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<V> values() {
        Collection<V> collection = this.f25239i;
        if (collection != null) {
            return collection;
        }
        Values values = new Values();
        this.f25239i = values;
        return values;
    }

    /* loaded from: classes2.dex */
    static abstract class AbstractSerializationProxy<K, V> extends ForwardingConcurrentMap<K, V> implements Serializable {

        /* renamed from: a */
        public transient ConcurrentMap<K, V> f25241a;

        @Override // com.google.common.collect.ForwardingConcurrentMap, com.google.common.collect.ForwardingMap, com.google.common.collect.ForwardingObject
        /* renamed from: q */
        public ConcurrentMap<K, V> mo16793q() {
            return this.f25241a;
        }
    }

    /* renamed from: a */
    public static <K, V> MapMakerInternalMap<K, V, ? extends InternalEntry<K, V, ?>, ?> m18172a(MapMaker mapMaker) {
        if (mapMaker.m18178d() == Strength.STRONG && mapMaker.m18177e() == Strength.STRONG) {
            return new MapMakerInternalMap<>(mapMaker, StrongKeyStrongValueEntry.Helper.m18113b());
        }
        if (mapMaker.m18178d() == Strength.STRONG && mapMaker.m18177e() == Strength.WEAK) {
            return new MapMakerInternalMap<>(mapMaker, StrongKeyWeakValueEntry.Helper.m18107b());
        }
        if (mapMaker.m18178d() == Strength.WEAK && mapMaker.m18177e() == Strength.STRONG) {
            return new MapMakerInternalMap<>(mapMaker, WeakKeyStrongValueEntry.Helper.m18095b());
        }
        if (mapMaker.m18178d() == Strength.WEAK && mapMaker.m18177e() == Strength.WEAK) {
            return new MapMakerInternalMap<>(mapMaker, WeakKeyWeakValueEntry.Helper.m18083b());
        }
        throw new AssertionError();
    }

    /* renamed from: b */
    public int m18164b(Object obj) {
        return m18166b(this.f25236f.m19097b(obj));
    }

    @VisibleForTesting
    /* renamed from: c */
    public Equivalence<Object> m18162c() {
        return this.f25237g.mo18091a().mo18123c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class StrongKeyWeakValueEntry<K, V> extends AbstractStrongKeyEntry<K, V, StrongKeyWeakValueEntry<K, V>> implements WeakValueEntry<K, V, StrongKeyWeakValueEntry<K, V>> {

        /* renamed from: d */
        public volatile WeakValueReference<K, V, StrongKeyWeakValueEntry<K, V>> f25268d = MapMakerInternalMap.m18167b();

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes2.dex */
        public static final class Helper<K, V> implements InternalEntryHelper<K, V, StrongKeyWeakValueEntry<K, V>, StrongKeyWeakValueSegment<K, V>> {

            /* renamed from: a */
            public static final Helper<?, ?> f25269a = new Helper<>();

            /* renamed from: b */
            public static <K, V> Helper<K, V> m18107b() {
                return (Helper<K, V>) f25269a;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            /* renamed from: a */
            public /* bridge */ /* synthetic */ InternalEntry mo18090a(Segment segment, InternalEntry internalEntry, InternalEntry internalEntry2) {
                return m18110a((StrongKeyWeakValueSegment) ((StrongKeyWeakValueSegment) segment), (StrongKeyWeakValueEntry) ((StrongKeyWeakValueEntry) internalEntry), (StrongKeyWeakValueEntry) ((StrongKeyWeakValueEntry) internalEntry2));
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            /* renamed from: a */
            public /* bridge */ /* synthetic */ InternalEntry mo18088a(Segment segment, Object obj, int i, InternalEntry internalEntry) {
                return m18108a((StrongKeyWeakValueSegment<StrongKeyWeakValueSegment<K, V>, V>) segment, (StrongKeyWeakValueSegment<K, V>) obj, i, (StrongKeyWeakValueEntry<StrongKeyWeakValueSegment<K, V>, V>) internalEntry);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            /* renamed from: a */
            public /* bridge */ /* synthetic */ void mo18089a(Segment segment, InternalEntry internalEntry, Object obj) {
                m18109a((StrongKeyWeakValueSegment<K, StrongKeyWeakValueEntry<K, V>>) segment, (StrongKeyWeakValueEntry<K, StrongKeyWeakValueEntry<K, V>>) internalEntry, (StrongKeyWeakValueEntry<K, V>) obj);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            /* renamed from: a */
            public Strength mo18091a() {
                return Strength.WEAK;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            /* renamed from: a */
            public StrongKeyWeakValueSegment<K, V> mo18084a(MapMakerInternalMap<K, V, StrongKeyWeakValueEntry<K, V>, StrongKeyWeakValueSegment<K, V>> mapMakerInternalMap, int i, int i2) {
                return new StrongKeyWeakValueSegment<>(mapMakerInternalMap, i, i2);
            }

            /* renamed from: a */
            public StrongKeyWeakValueEntry<K, V> m18110a(StrongKeyWeakValueSegment<K, V> strongKeyWeakValueSegment, StrongKeyWeakValueEntry<K, V> strongKeyWeakValueEntry, StrongKeyWeakValueEntry<K, V> strongKeyWeakValueEntry2) {
                if (Segment.m18138b(strongKeyWeakValueEntry)) {
                    return null;
                }
                return strongKeyWeakValueEntry.m18111a(strongKeyWeakValueSegment.f25270h, strongKeyWeakValueEntry2);
            }

            /* renamed from: a */
            public void m18109a(StrongKeyWeakValueSegment<K, V> strongKeyWeakValueSegment, StrongKeyWeakValueEntry<K, V> strongKeyWeakValueEntry, V v) {
                strongKeyWeakValueEntry.m18112a((StrongKeyWeakValueEntry<K, V>) v, (ReferenceQueue<StrongKeyWeakValueEntry<K, V>>) strongKeyWeakValueSegment.f25270h);
            }

            /* renamed from: a */
            public StrongKeyWeakValueEntry<K, V> m18108a(StrongKeyWeakValueSegment<K, V> strongKeyWeakValueSegment, K k, int i, StrongKeyWeakValueEntry<K, V> strongKeyWeakValueEntry) {
                return new StrongKeyWeakValueEntry<>(k, i, strongKeyWeakValueEntry);
            }
        }

        public StrongKeyWeakValueEntry(K k, int i, StrongKeyWeakValueEntry<K, V> strongKeyWeakValueEntry) {
            super(k, i, strongKeyWeakValueEntry);
        }

        /* renamed from: a */
        public void m18112a(V v, ReferenceQueue<V> referenceQueue) {
            WeakValueReference<K, V, StrongKeyWeakValueEntry<K, V>> weakValueReference = this.f25268d;
            this.f25268d = new WeakValueReferenceImpl(referenceQueue, v, this);
            weakValueReference.clear();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.WeakValueEntry
        /* renamed from: e */
        public WeakValueReference<K, V, StrongKeyWeakValueEntry<K, V>> mo18077e() {
            return this.f25268d;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InternalEntry
        public V getValue() {
            return this.f25268d.get();
        }

        /* renamed from: a */
        public StrongKeyWeakValueEntry<K, V> m18111a(ReferenceQueue<V> referenceQueue, StrongKeyWeakValueEntry<K, V> strongKeyWeakValueEntry) {
            StrongKeyWeakValueEntry<K, V> strongKeyWeakValueEntry2 = new StrongKeyWeakValueEntry<>(this.f25242a, this.f25243b, strongKeyWeakValueEntry);
            strongKeyWeakValueEntry2.f25268d = this.f25268d.mo18075a(referenceQueue, strongKeyWeakValueEntry2);
            return strongKeyWeakValueEntry2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class WeakKeyWeakValueEntry<K, V> extends AbstractWeakKeyEntry<K, V, WeakKeyWeakValueEntry<K, V>> implements WeakValueEntry<K, V, WeakKeyWeakValueEntry<K, V>> {

        /* renamed from: c */
        public volatile WeakValueReference<K, V, WeakKeyWeakValueEntry<K, V>> f25276c = MapMakerInternalMap.m18167b();

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes2.dex */
        public static final class Helper<K, V> implements InternalEntryHelper<K, V, WeakKeyWeakValueEntry<K, V>, WeakKeyWeakValueSegment<K, V>> {

            /* renamed from: a */
            public static final Helper<?, ?> f25277a = new Helper<>();

            /* renamed from: b */
            public static <K, V> Helper<K, V> m18083b() {
                return (Helper<K, V>) f25277a;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            /* renamed from: a */
            public /* bridge */ /* synthetic */ InternalEntry mo18090a(Segment segment, InternalEntry internalEntry, InternalEntry internalEntry2) {
                return m18087a((WeakKeyWeakValueSegment) ((WeakKeyWeakValueSegment) segment), (WeakKeyWeakValueEntry) ((WeakKeyWeakValueEntry) internalEntry), (WeakKeyWeakValueEntry) ((WeakKeyWeakValueEntry) internalEntry2));
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            /* renamed from: a */
            public /* bridge */ /* synthetic */ InternalEntry mo18088a(Segment segment, Object obj, int i, InternalEntry internalEntry) {
                return m18085a((WeakKeyWeakValueSegment<WeakKeyWeakValueSegment<K, V>, V>) segment, (WeakKeyWeakValueSegment<K, V>) obj, i, (WeakKeyWeakValueEntry<WeakKeyWeakValueSegment<K, V>, V>) internalEntry);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            /* renamed from: a */
            public /* bridge */ /* synthetic */ void mo18089a(Segment segment, InternalEntry internalEntry, Object obj) {
                m18086a((WeakKeyWeakValueSegment<K, WeakKeyWeakValueEntry<K, V>>) segment, (WeakKeyWeakValueEntry<K, WeakKeyWeakValueEntry<K, V>>) internalEntry, (WeakKeyWeakValueEntry<K, V>) obj);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            /* renamed from: a */
            public Strength mo18091a() {
                return Strength.WEAK;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            /* renamed from: a */
            public WeakKeyWeakValueSegment<K, V> mo18084a(MapMakerInternalMap<K, V, WeakKeyWeakValueEntry<K, V>, WeakKeyWeakValueSegment<K, V>> mapMakerInternalMap, int i, int i2) {
                return new WeakKeyWeakValueSegment<>(mapMakerInternalMap, i, i2);
            }

            /* renamed from: a */
            public WeakKeyWeakValueEntry<K, V> m18087a(WeakKeyWeakValueSegment<K, V> weakKeyWeakValueSegment, WeakKeyWeakValueEntry<K, V> weakKeyWeakValueEntry, WeakKeyWeakValueEntry<K, V> weakKeyWeakValueEntry2) {
                if (weakKeyWeakValueEntry.getKey() != null && !Segment.m18138b(weakKeyWeakValueEntry)) {
                    return weakKeyWeakValueEntry.m18092a(weakKeyWeakValueSegment.f25278h, weakKeyWeakValueSegment.f25279i, weakKeyWeakValueEntry2);
                }
                return null;
            }

            /* renamed from: a */
            public void m18086a(WeakKeyWeakValueSegment<K, V> weakKeyWeakValueSegment, WeakKeyWeakValueEntry<K, V> weakKeyWeakValueEntry, V v) {
                weakKeyWeakValueEntry.m18093a(v, weakKeyWeakValueSegment.f25279i);
            }

            /* renamed from: a */
            public WeakKeyWeakValueEntry<K, V> m18085a(WeakKeyWeakValueSegment<K, V> weakKeyWeakValueSegment, K k, int i, WeakKeyWeakValueEntry<K, V> weakKeyWeakValueEntry) {
                return new WeakKeyWeakValueEntry<>(weakKeyWeakValueSegment.f25278h, k, i, weakKeyWeakValueEntry);
            }
        }

        public WeakKeyWeakValueEntry(ReferenceQueue<K> referenceQueue, K k, int i, WeakKeyWeakValueEntry<K, V> weakKeyWeakValueEntry) {
            super(referenceQueue, k, i, weakKeyWeakValueEntry);
        }

        /* renamed from: a */
        public WeakKeyWeakValueEntry<K, V> m18092a(ReferenceQueue<K> referenceQueue, ReferenceQueue<V> referenceQueue2, WeakKeyWeakValueEntry<K, V> weakKeyWeakValueEntry) {
            WeakKeyWeakValueEntry<K, V> weakKeyWeakValueEntry2 = new WeakKeyWeakValueEntry<>(referenceQueue, getKey(), this.f25245a, weakKeyWeakValueEntry);
            weakKeyWeakValueEntry2.f25276c = this.f25276c.mo18075a(referenceQueue2, weakKeyWeakValueEntry2);
            return weakKeyWeakValueEntry2;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.WeakValueEntry
        /* renamed from: e */
        public WeakValueReference<K, V, WeakKeyWeakValueEntry<K, V>> mo18077e() {
            return this.f25276c;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InternalEntry
        public V getValue() {
            return this.f25276c.get();
        }

        /* renamed from: a */
        public void m18093a(V v, ReferenceQueue<V> referenceQueue) {
            WeakValueReference<K, V, WeakKeyWeakValueEntry<K, V>> weakValueReference = this.f25276c;
            this.f25276c = new WeakValueReferenceImpl(referenceQueue, v, this);
            weakValueReference.clear();
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean remove(Object obj, Object obj2) {
        if (obj == null || obj2 == null) {
            return false;
        }
        int b = m18164b(obj);
        return m18161c(b).m18145a(obj, b, obj2);
    }

    /* renamed from: b */
    public void m18165b(E e) {
        int c = e.mo18154c();
        m18161c(c).m18150a((Segment<K, V, E, S>) e, c);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public V replace(K k, V v) {
        Preconditions.m19035a(k);
        Preconditions.m19035a(v);
        int b = m18164b(k);
        return m18161c(b).m18135b(k, b, v);
    }

    /* renamed from: b */
    public static <E> ArrayList<E> m18163b(Collection<E> collection) {
        ArrayList<E> arrayList = new ArrayList<>(collection.size());
        Iterators.m18285a(arrayList, collection.iterator());
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public abstract class HashIterator<T> implements Iterator<T> {

        /* renamed from: a */
        public int f25248a;

        /* renamed from: b */
        public int f25249b = -1;

        /* renamed from: c */
        public Segment<K, V, E, S> f25250c;

        /* renamed from: d */
        public AtomicReferenceArray<E> f25251d;

        /* renamed from: e */
        public E f25252e;

        /* renamed from: f */
        public MapMakerInternalMap<K, V, E, S>.WriteThroughEntry f25253f;

        /* renamed from: g */
        public MapMakerInternalMap<K, V, E, S>.WriteThroughEntry f25254g;

        public HashIterator() {
            this.f25248a = MapMakerInternalMap.this.f25234d.length - 1;
            m18159a();
        }

        /* renamed from: a */
        public final void m18159a() {
            this.f25253f = null;
            if (!m18156d() && !m18155f()) {
                while (true) {
                    int i = this.f25248a;
                    if (i >= 0) {
                        Segment<K, V, E, S>[] segmentArr = MapMakerInternalMap.this.f25234d;
                        this.f25248a = i - 1;
                        this.f25250c = segmentArr[i];
                        if (this.f25250c.f25256b != 0) {
                            this.f25251d = this.f25250c.f25259e;
                            this.f25249b = this.f25251d.length() - 1;
                            if (m18155f()) {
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
        public MapMakerInternalMap<K, V, E, S>.WriteThroughEntry m18157c() {
            MapMakerInternalMap<K, V, E, S>.WriteThroughEntry writeThroughEntry = this.f25253f;
            if (writeThroughEntry != null) {
                this.f25254g = writeThroughEntry;
                m18159a();
                return this.f25254g;
            }
            throw new NoSuchElementException();
        }

        /* renamed from: d */
        public boolean m18156d() {
            E e = this.f25252e;
            if (e == null) {
                return false;
            }
            while (true) {
                this.f25252e = (E) e.mo18153d();
                E e2 = this.f25252e;
                if (e2 == null) {
                    return false;
                }
                if (m18158a(e2)) {
                    return true;
                }
                e = this.f25252e;
            }
        }

        /* renamed from: f */
        public boolean m18155f() {
            while (true) {
                int i = this.f25249b;
                if (i < 0) {
                    return false;
                }
                AtomicReferenceArray<E> atomicReferenceArray = this.f25251d;
                this.f25249b = i - 1;
                E e = atomicReferenceArray.get(i);
                this.f25252e = e;
                if (e != null && (m18158a(this.f25252e) || m18156d())) {
                    return true;
                }
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f25253f != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            CollectPreconditions.m18681a(this.f25254g != null);
            MapMakerInternalMap.this.remove(this.f25254g.getKey());
            this.f25254g = null;
        }

        /* renamed from: a */
        public boolean m18158a(E e) {
            boolean z;
            try {
                Object key = e.getKey();
                Object a = MapMakerInternalMap.this.m18171a((MapMakerInternalMap) e);
                if (a != null) {
                    this.f25253f = new WriteThroughEntry(key, a);
                    z = true;
                } else {
                    z = false;
                }
                return z;
            } finally {
                this.f25250c.m18128f();
            }
        }
    }

    /* renamed from: a */
    public void m18170a(WeakValueReference<K, V, E> weakValueReference) {
        E a = weakValueReference.mo18076a();
        int c = a.mo18154c();
        m18161c(c).m18146a((Segment<K, V, E, S>) ((K) a.getKey()), c, (WeakValueReference<Segment<K, V, E, S>, V, E>) weakValueReference);
    }

    /* renamed from: a */
    public Segment<K, V, E, S> m18173a(int i, int i2) {
        return (S) this.f25237g.mo18084a(this, i, i2);
    }

    /* renamed from: a */
    public V m18171a(E e) {
        V v;
        if (e.getKey() == null || (v = (V) e.getValue()) == null) {
            return null;
        }
        return v;
    }

    /* renamed from: a */
    public final Segment<K, V, E, S>[] m18174a(int i) {
        return new Segment[i];
    }

    /* renamed from: a */
    public E m18169a(Object obj) {
        if (obj == null) {
            return null;
        }
        int b = m18164b(obj);
        return m18161c(b).m18132c(obj, b);
    }
}
