package com.google.common.collect;

import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Preconditions;
import java.util.AbstractMap;
import java.util.Map;

/* loaded from: classes2.dex */
public final class RegularImmutableMap<K, V> extends ImmutableMap<K, V> {

    /* renamed from: e */
    public static final ImmutableMap<Object, Object> f25464e = new RegularImmutableMap(null, new Object[0], 0);

    /* renamed from: f */
    public final transient int[] f25465f;
    @VisibleForTesting

    /* renamed from: g */
    public final transient Object[] f25466g;

    /* renamed from: h */
    public final transient int f25467h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static class EntrySet<K, V> extends ImmutableSet<Map.Entry<K, V>> {

        /* renamed from: c */
        public final transient ImmutableMap<K, V> f25468c;

        /* renamed from: d */
        public final transient Object[] f25469d;

        /* renamed from: e */
        public final transient int f25470e;

        /* renamed from: f */
        public final transient int f25471f;

        public EntrySet(ImmutableMap<K, V> immutableMap, Object[] objArr, int i, int i2) {
            this.f25468c = immutableMap;
            this.f25469d = objArr;
            this.f25470e = i;
            this.f25471f = i2;
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            return value != null && value.equals(this.f25468c.get(key));
        }

        @Override // com.google.common.collect.ImmutableCollection
        /* renamed from: m */
        public boolean mo17728m() {
            return true;
        }

        @Override // com.google.common.collect.ImmutableSet
        /* renamed from: o */
        public ImmutableList<Map.Entry<K, V>> mo17727o() {
            return new ImmutableList<Map.Entry<K, V>>() { // from class: com.google.common.collect.RegularImmutableMap.EntrySet.1
                @Override // com.google.common.collect.ImmutableCollection
                /* renamed from: m */
                public boolean mo17728m() {
                    return true;
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
                public int size() {
                    return EntrySet.this.f25471f;
                }

                @Override // java.util.List
                public Map.Entry<K, V> get(int i) {
                    Preconditions.m19038a(i, EntrySet.this.f25471f);
                    int i2 = i * 2;
                    return new AbstractMap.SimpleImmutableEntry(EntrySet.this.f25469d[EntrySet.this.f25470e + i2], EntrySet.this.f25469d[i2 + (EntrySet.this.f25470e ^ 1)]);
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f25471f;
        }

        @Override // com.google.common.collect.ImmutableCollection
        /* renamed from: a */
        public int mo17729a(Object[] objArr, int i) {
            return mo17766e().mo17729a(objArr, i);
        }

        @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
        public UnmodifiableIterator<Map.Entry<K, V>> iterator() {
            return mo17766e().iterator();
        }
    }

    /* loaded from: classes2.dex */
    static final class KeySet<K> extends ImmutableSet<K> {

        /* renamed from: c */
        public final transient ImmutableMap<K, ?> f25472c;

        /* renamed from: d */
        public final transient ImmutableList<K> f25473d;

        public KeySet(ImmutableMap<K, ?> immutableMap, ImmutableList<K> immutableList) {
            this.f25472c = immutableMap;
            this.f25473d = immutableList;
        }

        @Override // com.google.common.collect.ImmutableCollection
        /* renamed from: a */
        public int mo17729a(Object[] objArr, int i) {
            return mo17766e().mo17729a(objArr, i);
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return this.f25472c.get(obj) != null;
        }

        @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
        /* renamed from: e */
        public ImmutableList<K> mo17766e() {
            return this.f25473d;
        }

        @Override // com.google.common.collect.ImmutableCollection
        /* renamed from: m */
        public boolean mo17728m() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f25472c.size();
        }

        @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
        public UnmodifiableIterator<K> iterator() {
            return mo17766e().iterator();
        }
    }

    /* loaded from: classes2.dex */
    static final class KeysOrValuesAsList extends ImmutableList<Object> {

        /* renamed from: c */
        public final transient Object[] f25474c;

        /* renamed from: d */
        public final transient int f25475d;

        /* renamed from: e */
        public final transient int f25476e;

        public KeysOrValuesAsList(Object[] objArr, int i, int i2) {
            this.f25474c = objArr;
            this.f25475d = i;
            this.f25476e = i2;
        }

        @Override // java.util.List
        public Object get(int i) {
            Preconditions.m19038a(i, this.f25476e);
            return this.f25474c[(i * 2) + this.f25475d];
        }

        @Override // com.google.common.collect.ImmutableCollection
        /* renamed from: m */
        public boolean mo17728m() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f25476e;
        }
    }

    public RegularImmutableMap(int[] iArr, Object[] objArr, int i) {
        this.f25465f = iArr;
        this.f25466g = objArr;
        this.f25467h = i;
    }

    /* renamed from: a */
    public static <K, V> RegularImmutableMap<K, V> m17786a(int i, Object[] objArr) {
        if (i == 0) {
            return (RegularImmutableMap) f25464e;
        }
        if (i == 1) {
            CollectPreconditions.m18682a(objArr[0], objArr[1]);
            return new RegularImmutableMap<>(null, objArr, 1);
        }
        Preconditions.m19022b(i, objArr.length >> 1);
        return new RegularImmutableMap<>(m17784a(objArr, i, ImmutableSet.m18358d(i), 0), objArr, i);
    }

    @Override // com.google.common.collect.ImmutableMap
    /* renamed from: c */
    public ImmutableSet<Map.Entry<K, V>> mo17783c() {
        return new EntrySet(this, this.f25466g, 0, this.f25467h);
    }

    @Override // com.google.common.collect.ImmutableMap
    /* renamed from: d */
    public ImmutableSet<K> mo17782d() {
        return new KeySet(this, new KeysOrValuesAsList(this.f25466g, 0, this.f25467h));
    }

    @Override // com.google.common.collect.ImmutableMap
    /* renamed from: e */
    public ImmutableCollection<V> mo17781e() {
        return new KeysOrValuesAsList(this.f25466g, 1, this.f25467h);
    }

    @Override // com.google.common.collect.ImmutableMap
    /* renamed from: g */
    public boolean mo17780g() {
        return false;
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    public V get(Object obj) {
        return (V) m17785a(this.f25465f, this.f25466g, this.f25467h, 0, obj);
    }

    @Override // java.util.Map
    public int size() {
        return this.f25467h;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0034, code lost:
        r12[r7] = r5;
        r3 = r3 + 1;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int[] m17784a(java.lang.Object[] r10, int r11, int r12, int r13) {
        /*
            r0 = 1
            if (r11 != r0) goto Le
            r11 = r10[r13]
            r12 = r13 ^ 1
            r10 = r10[r12]
            com.google.common.collect.CollectPreconditions.m18682a(r11, r10)
            r10 = 0
            return r10
        Le:
            int r1 = r12 + (-1)
            int[] r12 = new int[r12]
            r2 = -1
            java.util.Arrays.fill(r12, r2)
            r3 = 0
        L17:
            if (r3 >= r11) goto L77
            int r4 = r3 * 2
            int r5 = r4 + r13
            r6 = r10[r5]
            r7 = r13 ^ 1
            int r4 = r4 + r7
            r4 = r10[r4]
            com.google.common.collect.CollectPreconditions.m18682a(r6, r4)
            int r7 = r6.hashCode()
            int r7 = com.google.common.collect.Hashing.m18434a(r7)
        L2f:
            r7 = r7 & r1
            r8 = r12[r7]
            if (r8 != r2) goto L39
            r12[r7] = r5
            int r3 = r3 + 1
            goto L17
        L39:
            r9 = r10[r8]
            boolean r9 = r9.equals(r6)
            if (r9 != 0) goto L44
            int r7 = r7 + 1
            goto L2f
        L44:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            java.lang.String r13 = "Multiple entries with same key: "
            r12.append(r13)
            r12.append(r6)
            java.lang.String r13 = "="
            r12.append(r13)
            r12.append(r4)
            java.lang.String r1 = " and "
            r12.append(r1)
            r1 = r10[r8]
            r12.append(r1)
            r12.append(r13)
            r13 = r8 ^ 1
            r10 = r10[r13]
            r12.append(r10)
            java.lang.String r10 = r12.toString()
            r11.<init>(r10)
            throw r11
        L77:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.collect.RegularImmutableMap.m17784a(java.lang.Object[], int, int, int):int[]");
    }

    /* renamed from: a */
    public static Object m17785a(int[] iArr, Object[] objArr, int i, int i2, Object obj) {
        if (obj == null) {
            return null;
        }
        if (i == 1) {
            if (objArr[i2].equals(obj)) {
                return objArr[i2 ^ 1];
            }
            return null;
        } else if (iArr == null) {
            return null;
        } else {
            int length = iArr.length - 1;
            int a = Hashing.m18434a(obj.hashCode());
            while (true) {
                int i3 = a & length;
                int i4 = iArr[i3];
                if (i4 == -1) {
                    return null;
                }
                if (objArr[i4].equals(obj)) {
                    return objArr[i4 ^ 1];
                }
                a = i3 + 1;
            }
        }
    }
}
