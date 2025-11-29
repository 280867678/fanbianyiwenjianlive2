package com.google.common.collect;

import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Objects;
import com.google.common.collect.Sets;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* loaded from: classes2.dex */
public final class LinkedHashMultimap<K, V> extends LinkedHashMultimapGwtSerializationDependencies<K, V> {
    @VisibleForTesting

    /* renamed from: g */
    public transient int f25157g;

    /* renamed from: h */
    public transient ValueEntry<K, V> f25158h;

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting
    /* loaded from: classes2.dex */
    public static final class ValueEntry<K, V> extends ImmutableEntry<K, V> implements ValueSetLink<K, V> {

        /* renamed from: c */
        public final int f25161c;

        /* renamed from: d */
        public ValueEntry<K, V> f25162d;

        /* renamed from: e */
        public ValueSetLink<K, V> f25163e;

        /* renamed from: f */
        public ValueSetLink<K, V> f25164f;

        /* renamed from: g */
        public ValueEntry<K, V> f25165g;

        /* renamed from: h */
        public ValueEntry<K, V> f25166h;

        public ValueEntry(K k, V v, int i, ValueEntry<K, V> valueEntry) {
            super(k, v);
            this.f25161c = i;
            this.f25162d = valueEntry;
        }

        /* renamed from: a */
        public boolean m18236a(Object obj, int i) {
            return this.f25161c == i && Objects.m19052a(getValue(), obj);
        }

        @Override // com.google.common.collect.LinkedHashMultimap.ValueSetLink
        /* renamed from: b */
        public void mo18226b(ValueSetLink<K, V> valueSetLink) {
            this.f25163e = valueSetLink;
        }

        /* renamed from: c */
        public ValueEntry<K, V> m18233c() {
            return this.f25166h;
        }

        @Override // com.google.common.collect.LinkedHashMultimap.ValueSetLink
        /* renamed from: e */
        public ValueSetLink<K, V> mo18225e() {
            return this.f25163e;
        }

        @Override // com.google.common.collect.LinkedHashMultimap.ValueSetLink
        /* renamed from: h */
        public ValueSetLink<K, V> mo18224h() {
            return this.f25164f;
        }

        @Override // com.google.common.collect.LinkedHashMultimap.ValueSetLink
        /* renamed from: a */
        public void mo18227a(ValueSetLink<K, V> valueSetLink) {
            this.f25164f = valueSetLink;
        }

        /* renamed from: b */
        public ValueEntry<K, V> m18235b() {
            return this.f25165g;
        }

        /* renamed from: a */
        public void m18237a(ValueEntry<K, V> valueEntry) {
            this.f25165g = valueEntry;
        }

        /* renamed from: b */
        public void m18234b(ValueEntry<K, V> valueEntry) {
            this.f25166h = valueEntry;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting
    /* loaded from: classes2.dex */
    public final class ValueSet extends Sets.ImprovedAbstractSet<V> implements ValueSetLink<K, V> {

        /* renamed from: a */
        public final K f25167a;
        @VisibleForTesting

        /* renamed from: b */
        public ValueEntry<K, V>[] f25168b;

        /* renamed from: c */
        public int f25169c = 0;

        /* renamed from: d */
        public int f25170d = 0;

        /* renamed from: e */
        public ValueSetLink<K, V> f25171e = this;

        /* renamed from: f */
        public ValueSetLink<K, V> f25172f = this;

        public ValueSet(K k, int i) {
            this.f25167a = k;
            this.f25168b = new ValueEntry[Hashing.m18433a(i, 1.0d)];
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean add(V v) {
            int a = Hashing.m18431a(v);
            int a2 = m18232a() & a;
            ValueEntry<K, V> valueEntry = this.f25168b[a2];
            for (ValueEntry<K, V> valueEntry2 = valueEntry; valueEntry2 != null; valueEntry2 = valueEntry2.f25162d) {
                if (valueEntry2.m18236a(v, a)) {
                    return false;
                }
            }
            ValueEntry<K, V> valueEntry3 = new ValueEntry<>(this.f25167a, v, a, valueEntry);
            LinkedHashMultimap.m18239b(this.f25172f, valueEntry3);
            LinkedHashMultimap.m18239b(valueEntry3, this);
            LinkedHashMultimap.m18241b((ValueEntry) LinkedHashMultimap.this.f25158h.m18235b(), (ValueEntry) valueEntry3);
            LinkedHashMultimap.m18241b((ValueEntry) valueEntry3, LinkedHashMultimap.this.f25158h);
            this.f25168b[a2] = valueEntry3;
            this.f25169c++;
            this.f25170d++;
            m18229i();
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            Arrays.fill(this.f25168b, (Object) null);
            this.f25169c = 0;
            for (ValueSetLink<K, V> valueSetLink = this.f25171e; valueSetLink != this; valueSetLink = valueSetLink.mo18224h()) {
                LinkedHashMultimap.m18242b((ValueEntry) valueSetLink);
            }
            LinkedHashMultimap.m18239b(this, this);
            this.f25170d++;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            int a = Hashing.m18431a(obj);
            for (ValueEntry<K, V> valueEntry = this.f25168b[m18232a() & a]; valueEntry != null; valueEntry = valueEntry.f25162d) {
                if (valueEntry.m18236a(obj, a)) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.common.collect.LinkedHashMultimap.ValueSetLink
        /* renamed from: e */
        public ValueSetLink<K, V> mo18225e() {
            return this.f25172f;
        }

        @Override // com.google.common.collect.LinkedHashMultimap.ValueSetLink
        /* renamed from: h */
        public ValueSetLink<K, V> mo18224h() {
            return this.f25171e;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: i */
        public final void m18229i() {
            if (Hashing.m18432a(this.f25169c, this.f25168b.length, 1.0d)) {
                ValueEntry<K, V>[] valueEntryArr = new ValueEntry[this.f25168b.length * 2];
                this.f25168b = valueEntryArr;
                int length = valueEntryArr.length - 1;
                for (ValueSetLink valueSetLink = (ValueSetLink<K, V>) this.f25171e; valueSetLink != this; valueSetLink = (ValueSetLink<K, V>) valueSetLink.mo18224h()) {
                    ValueEntry<K, V> valueEntry = (ValueEntry) valueSetLink;
                    int i = valueEntry.f25161c & length;
                    valueEntry.f25162d = valueEntryArr[i];
                    valueEntryArr[i] = valueEntry;
                }
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<V> iterator() {
            return new Iterator<V>() { // from class: com.google.common.collect.LinkedHashMultimap.ValueSet.1

                /* renamed from: a */
                public ValueSetLink<K, V> f25173a;

                /* renamed from: b */
                public ValueEntry<K, V> f25174b;

                /* renamed from: c */
                public int f25175c;

                {
                    this.f25173a = ValueSet.this.f25171e;
                    this.f25175c = ValueSet.this.f25170d;
                }

                /* renamed from: a */
                public final void m18228a() {
                    if (ValueSet.this.f25170d != this.f25175c) {
                        throw new ConcurrentModificationException();
                    }
                }

                @Override // java.util.Iterator
                public boolean hasNext() {
                    m18228a();
                    return this.f25173a != ValueSet.this;
                }

                @Override // java.util.Iterator
                public V next() {
                    if (hasNext()) {
                        ValueEntry<K, V> valueEntry = (ValueEntry) this.f25173a;
                        V value = valueEntry.getValue();
                        this.f25174b = valueEntry;
                        this.f25173a = valueEntry.mo18224h();
                        return value;
                    }
                    throw new NoSuchElementException();
                }

                @Override // java.util.Iterator
                public void remove() {
                    m18228a();
                    CollectPreconditions.m18681a(this.f25174b != null);
                    ValueSet.this.remove(this.f25174b.getValue());
                    this.f25175c = ValueSet.this.f25170d;
                    this.f25174b = null;
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            int a = Hashing.m18431a(obj);
            int a2 = m18232a() & a;
            ValueEntry<K, V> valueEntry = this.f25168b[a2];
            ValueEntry<K, V> valueEntry2 = null;
            while (true) {
                ValueEntry<K, V> valueEntry3 = valueEntry2;
                valueEntry2 = valueEntry;
                if (valueEntry2 == null) {
                    return false;
                }
                if (valueEntry2.m18236a(obj, a)) {
                    if (valueEntry3 == null) {
                        this.f25168b[a2] = valueEntry2.f25162d;
                    } else {
                        valueEntry3.f25162d = valueEntry2.f25162d;
                    }
                    LinkedHashMultimap.m18240b((ValueSetLink) valueEntry2);
                    LinkedHashMultimap.m18242b((ValueEntry) valueEntry2);
                    this.f25169c--;
                    this.f25170d++;
                    return true;
                }
                valueEntry = valueEntry2.f25162d;
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f25169c;
        }

        /* renamed from: a */
        public final int m18232a() {
            return this.f25168b.length - 1;
        }

        @Override // com.google.common.collect.LinkedHashMultimap.ValueSetLink
        /* renamed from: b */
        public void mo18226b(ValueSetLink<K, V> valueSetLink) {
            this.f25172f = valueSetLink;
        }

        @Override // com.google.common.collect.LinkedHashMultimap.ValueSetLink
        /* renamed from: a */
        public void mo18227a(ValueSetLink<K, V> valueSetLink) {
            this.f25171e = valueSetLink;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public interface ValueSetLink<K, V> {
        /* renamed from: a */
        void mo18227a(ValueSetLink<K, V> valueSetLink);

        /* renamed from: b */
        void mo18226b(ValueSetLink<K, V> valueSetLink);

        /* renamed from: e */
        ValueSetLink<K, V> mo18225e();

        /* renamed from: h */
        ValueSetLink<K, V> mo18224h();
    }

    /* renamed from: b */
    public static <K, V> void m18239b(ValueSetLink<K, V> valueSetLink, ValueSetLink<K, V> valueSetLink2) {
        valueSetLink.mo18227a(valueSetLink2);
        valueSetLink2.mo18226b(valueSetLink);
    }

    @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.Multimap
    public void clear() {
        super.clear();
        ValueEntry<K, V> valueEntry = this.f25158h;
        m18241b((ValueEntry) valueEntry, (ValueEntry) valueEntry);
    }

    @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.AbstractMultimap
    /* renamed from: f */
    public Iterator<Map.Entry<K, V>> mo17925f() {
        return new Iterator<Map.Entry<K, V>>() { // from class: com.google.common.collect.LinkedHashMultimap.1

            /* renamed from: a */
            public ValueEntry<K, V> f25159a;

            /* renamed from: b */
            public ValueEntry<K, V> f25160b;

            {
                this.f25159a = LinkedHashMultimap.this.f25158h.f25166h;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f25159a != LinkedHashMultimap.this.f25158h;
            }

            @Override // java.util.Iterator
            public void remove() {
                CollectPreconditions.m18681a(this.f25160b != null);
                LinkedHashMultimap.this.remove(this.f25160b.getKey(), this.f25160b.getValue());
                this.f25160b = null;
            }

            @Override // java.util.Iterator
            public Map.Entry<K, V> next() {
                if (hasNext()) {
                    ValueEntry<K, V> valueEntry = this.f25159a;
                    this.f25160b = valueEntry;
                    this.f25159a = valueEntry.f25166h;
                    return valueEntry;
                }
                throw new NoSuchElementException();
            }
        };
    }

    @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.AbstractMultimap
    /* renamed from: g */
    public Iterator<V> mo18238g() {
        return Maps.m18031c(mo17925f());
    }

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    public Set<K> keySet() {
        return super.keySet();
    }

    @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    public Collection<V> values() {
        return super.values();
    }

    @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    public Set<Map.Entry<K, V>> entries() {
        return super.entries();
    }

    @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap
    /* renamed from: h */
    public Set<V> mo17631h() {
        return Platform.m17831d(this.f25157g);
    }

    /* renamed from: b */
    public static <K, V> void m18241b(ValueEntry<K, V> valueEntry, ValueEntry<K, V> valueEntry2) {
        valueEntry.m18234b((ValueEntry) valueEntry2);
        valueEntry2.m18237a((ValueEntry) valueEntry);
    }

    /* renamed from: b */
    public static <K, V> void m18240b(ValueSetLink<K, V> valueSetLink) {
        m18239b(valueSetLink.mo18225e(), valueSetLink.mo18224h());
    }

    /* renamed from: b */
    public static <K, V> void m18242b(ValueEntry<K, V> valueEntry) {
        m18241b((ValueEntry) valueEntry.m18235b(), (ValueEntry) valueEntry.m18233c());
    }

    @Override // com.google.common.collect.AbstractMapBasedMultimap
    /* renamed from: a */
    public Collection<V> mo17633a(K k) {
        return new ValueSet(k, this.f25157g);
    }
}
