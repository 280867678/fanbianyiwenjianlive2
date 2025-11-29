package kotlin.collections.builders;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.collections._ArraysJvm;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableIterator;
import kotlin.jvm.internal.markers.KMutableMap;
import kotlin.ranges._Ranges;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: MapBuilder.kt */
/* loaded from: classes.dex */
public final class MapBuilder<K, V> implements Map<K, V>, KMutableMap {
    @NotNull

    /* renamed from: a */
    public static final Companion f40359a = new Companion(null);

    /* renamed from: b */
    public int f40360b;

    /* renamed from: c */
    public int f40361c;

    /* renamed from: d */
    public MapBuilderKeys<K> f40362d;

    /* renamed from: e */
    public MapBuilderValues<V> f40363e;

    /* renamed from: f */
    public MapBuilderEntries<K, V> f40364f;

    /* renamed from: g */
    public boolean f40365g;

    /* renamed from: h */
    public K[] f40366h;

    /* renamed from: i */
    public V[] f40367i;

    /* renamed from: j */
    public int[] f40368j;

    /* renamed from: k */
    public int[] f40369k;

    /* renamed from: l */
    public int f40370l;

    /* renamed from: m */
    public int f40371m;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: MapBuilder.kt */
    /* loaded from: classes.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final int m4068a(int i) {
            return Integer.highestOneBit(_Ranges.m3845a(i, 1) * 3);
        }

        /* renamed from: b */
        public final int m4066b(int i) {
            return Integer.numberOfLeadingZeros(i) + 1;
        }
    }

    /* compiled from: MapBuilder.kt */
    /* loaded from: classes.dex */
    public static final class EntriesItr<K, V> extends Itr<K, V> implements Iterator<Map.Entry<K, V>>, KMutableIterator {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EntriesItr(@NotNull MapBuilder<K, V> map) {
            super(map);
            Intrinsics.m3923c(map, "map");
        }

        /* renamed from: a */
        public final void m4064a(@NotNull StringBuilder sb) {
            Intrinsics.m3923c(sb, "sb");
            if (m4062a() < m4058d().f40371m) {
                int a = m4062a();
                m4061a(a + 1);
                m4060b(a);
                Object obj = m4058d().f40366h[m4059c()];
                if (Intrinsics.m3933a(obj, m4058d())) {
                    sb.append("(this Map)");
                } else {
                    sb.append(obj);
                }
                sb.append('=');
                Object[] objArr = m4058d().f40367i;
                Intrinsics.m3934a(objArr);
                Object obj2 = objArr[m4059c()];
                if (Intrinsics.m3933a(obj2, m4058d())) {
                    sb.append("(this Map)");
                } else {
                    sb.append(obj2);
                }
                m4057f();
                return;
            }
            throw new NoSuchElementException();
        }

        /* renamed from: g */
        public final int m4063g() {
            if (m4062a() < m4058d().f40371m) {
                int a = m4062a();
                m4061a(a + 1);
                m4060b(a);
                Object obj = m4058d().f40366h[m4059c()];
                int i = 0;
                int hashCode = obj != null ? obj.hashCode() : 0;
                Object[] objArr = m4058d().f40367i;
                Intrinsics.m3934a(objArr);
                Object obj2 = objArr[m4059c()];
                if (obj2 != null) {
                    i = obj2.hashCode();
                }
                int i2 = hashCode ^ i;
                m4057f();
                return i2;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        @NotNull
        public EntryRef<K, V> next() {
            if (m4062a() < m4058d().f40371m) {
                int a = m4062a();
                m4061a(a + 1);
                m4060b(a);
                EntryRef<K, V> entryRef = new EntryRef<>(m4058d(), m4059c());
                m4057f();
                return entryRef;
            }
            throw new NoSuchElementException();
        }
    }

    /* compiled from: MapBuilder.kt */
    /* loaded from: classes.dex */
    public static final class EntryRef<K, V> implements Map.Entry<K, V>, KMutableMap.Entry {

        /* renamed from: a */
        public final MapBuilder<K, V> f40372a;

        /* renamed from: b */
        public final int f40373b;

        public EntryRef(@NotNull MapBuilder<K, V> map, int i) {
            Intrinsics.m3923c(map, "map");
            this.f40372a = map;
            this.f40373b = i;
        }

        @Override // java.util.Map.Entry
        public boolean equals(@Nullable Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                if (Intrinsics.m3933a(entry.getKey(), getKey()) && Intrinsics.m3933a(entry.getValue(), getValue())) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return (K) this.f40372a.f40366h[this.f40373b];
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            Object[] objArr = this.f40372a.f40367i;
            Intrinsics.m3934a(objArr);
            return (V) objArr[this.f40373b];
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K key = getKey();
            int i = 0;
            int hashCode = key != null ? key.hashCode() : 0;
            V value = getValue();
            if (value != null) {
                i = value.hashCode();
            }
            return hashCode ^ i;
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            this.f40372a.m4096b();
            Object[] a = this.f40372a.m4104a();
            int i = this.f40373b;
            V v2 = (V) a[i];
            a[i] = v;
            return v2;
        }

        @NotNull
        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(getKey());
            sb.append('=');
            sb.append(getValue());
            return sb.toString();
        }
    }

    /* compiled from: MapBuilder.kt */
    /* loaded from: classes.dex */
    public static class Itr<K, V> {

        /* renamed from: a */
        public int f40374a;

        /* renamed from: b */
        public int f40375b = -1;
        @NotNull

        /* renamed from: c */
        public final MapBuilder<K, V> f40376c;

        public Itr(@NotNull MapBuilder<K, V> map) {
            Intrinsics.m3923c(map, "map");
            this.f40376c = map;
            m4057f();
        }

        /* renamed from: a */
        public final int m4062a() {
            return this.f40374a;
        }

        /* renamed from: b */
        public final void m4060b(int i) {
            this.f40375b = i;
        }

        /* renamed from: c */
        public final int m4059c() {
            return this.f40375b;
        }

        @NotNull
        /* renamed from: d */
        public final MapBuilder<K, V> m4058d() {
            return this.f40376c;
        }

        /* renamed from: f */
        public final void m4057f() {
            while (this.f40374a < this.f40376c.f40371m) {
                int[] iArr = this.f40376c.f40368j;
                int i = this.f40374a;
                if (iArr[i] < 0) {
                    this.f40374a = i + 1;
                } else {
                    return;
                }
            }
        }

        public final boolean hasNext() {
            return this.f40374a < this.f40376c.f40371m;
        }

        public final void remove() {
            this.f40376c.m4096b();
            this.f40376c.m4076f(this.f40375b);
            this.f40375b = -1;
        }

        /* renamed from: a */
        public final void m4061a(int i) {
            this.f40374a = i;
        }
    }

    /* compiled from: MapBuilder.kt */
    /* loaded from: classes.dex */
    public static final class KeysItr<K, V> extends Itr<K, V> implements Iterator<K>, KMutableIterator {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public KeysItr(@NotNull MapBuilder<K, V> map) {
            super(map);
            Intrinsics.m3923c(map, "map");
        }

        @Override // java.util.Iterator
        public K next() {
            if (m4062a() < m4058d().f40371m) {
                int a = m4062a();
                m4061a(a + 1);
                m4060b(a);
                K k = (K) m4058d().f40366h[m4059c()];
                m4057f();
                return k;
            }
            throw new NoSuchElementException();
        }
    }

    /* compiled from: MapBuilder.kt */
    /* loaded from: classes.dex */
    public static final class ValuesItr<K, V> extends Itr<K, V> implements Iterator<V>, KMutableIterator {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ValuesItr(@NotNull MapBuilder<K, V> map) {
            super(map);
            Intrinsics.m3923c(map, "map");
        }

        @Override // java.util.Iterator
        public V next() {
            if (m4062a() < m4058d().f40371m) {
                int a = m4062a();
                m4061a(a + 1);
                m4060b(a);
                Object[] objArr = m4058d().f40367i;
                Intrinsics.m3934a(objArr);
                V v = (V) objArr[m4059c()];
                m4057f();
                return v;
            }
            throw new NoSuchElementException();
        }
    }

    public MapBuilder(K[] kArr, V[] vArr, int[] iArr, int[] iArr2, int i, int i2) {
        this.f40366h = kArr;
        this.f40367i = vArr;
        this.f40368j = iArr;
        this.f40369k = iArr2;
        this.f40370l = i;
        this.f40371m = i2;
        this.f40360b = f40359a.m4066b(m4074g());
    }

    @Override // java.util.Map
    public void clear() {
        m4096b();
        int i = this.f40371m - 1;
        if (i >= 0) {
            int i2 = 0;
            while (true) {
                int[] iArr = this.f40368j;
                int i3 = iArr[i2];
                if (i3 >= 0) {
                    this.f40369k[i3] = 0;
                    iArr[i2] = -1;
                }
                if (i2 == i) {
                    break;
                }
                i2++;
            }
        }
        ListBuilderKt.m4107c(this.f40366h, 0, this.f40371m);
        V[] vArr = this.f40367i;
        if (vArr != null) {
            ListBuilderKt.m4107c(vArr, 0, this.f40371m);
        }
        this.f40361c = 0;
        this.f40371m = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return m4094b((MapBuilder<K, V>) obj) >= 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return m4088c((MapBuilder<K, V>) obj) >= 0;
    }

    @Override // java.util.Map
    public final /* bridge */ Set<Map.Entry<K, V>> entrySet() {
        return m4077f();
    }

    @Override // java.util.Map
    public boolean equals(@Nullable Object obj) {
        return obj == this || ((obj instanceof Map) && m4099a((Map) obj));
    }

    @NotNull
    /* renamed from: f */
    public Set<Map.Entry<K, V>> m4077f() {
        MapBuilderEntries<K, V> mapBuilderEntries = this.f40364f;
        if (mapBuilderEntries != null) {
            return mapBuilderEntries;
        }
        MapBuilderEntries<K, V> mapBuilderEntries2 = new MapBuilderEntries<>(this);
        this.f40364f = mapBuilderEntries2;
        return mapBuilderEntries2;
    }

    /* renamed from: g */
    public final int m4074g() {
        return this.f40369k.length;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    @Nullable
    public V get(Object obj) {
        int b = m4094b((MapBuilder<K, V>) obj);
        if (b < 0) {
            return null;
        }
        V[] vArr = this.f40367i;
        Intrinsics.m3934a(vArr);
        return vArr[b];
    }

    @Override // java.util.Map
    public int hashCode() {
        EntriesItr<K, V> d = m4085d();
        int i = 0;
        while (d.hasNext()) {
            i += d.m4063g();
        }
        return i;
    }

    @NotNull
    /* renamed from: i */
    public Set<K> m4073i() {
        MapBuilderKeys<K> mapBuilderKeys = this.f40362d;
        if (mapBuilderKeys != null) {
            return mapBuilderKeys;
        }
        MapBuilderKeys<K> mapBuilderKeys2 = new MapBuilderKeys<>(this);
        this.f40362d = mapBuilderKeys2;
        return mapBuilderKeys2;
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    /* renamed from: j */
    public int m4072j() {
        return this.f40361c;
    }

    @NotNull
    /* renamed from: k */
    public Collection<V> m4071k() {
        MapBuilderValues<V> mapBuilderValues = this.f40363e;
        if (mapBuilderValues != null) {
            return mapBuilderValues;
        }
        MapBuilderValues<V> mapBuilderValues2 = new MapBuilderValues<>(this);
        this.f40363e = mapBuilderValues2;
        return mapBuilderValues2;
    }

    @Override // java.util.Map
    public final /* bridge */ Set<K> keySet() {
        return m4073i();
    }

    @NotNull
    /* renamed from: l */
    public final KeysItr<K, V> m4070l() {
        return new KeysItr<>(this);
    }

    @NotNull
    /* renamed from: m */
    public final ValuesItr<K, V> m4069m() {
        return new ValuesItr<>(this);
    }

    @Override // java.util.Map
    @Nullable
    public V put(K k, V v) {
        m4096b();
        int a = m4102a((MapBuilder<K, V>) k);
        V[] a2 = m4104a();
        if (a < 0) {
            int i = (-a) - 1;
            V v2 = a2[i];
            a2[i] = v;
            return v2;
        }
        a2[a] = v;
        return null;
    }

    @Override // java.util.Map
    public void putAll(@NotNull Map<? extends K, ? extends V> from) {
        Intrinsics.m3923c(from, "from");
        m4096b();
        m4093b((Collection) from.entrySet());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    @Nullable
    public V remove(Object obj) {
        int e = m4079e((MapBuilder<K, V>) obj);
        if (e < 0) {
            return null;
        }
        V[] vArr = this.f40367i;
        Intrinsics.m3934a(vArr);
        V v = vArr[e];
        ListBuilderKt.m4110b(vArr, e);
        return v;
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return m4072j();
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder((size() * 3) + 2);
        sb.append("{");
        EntriesItr<K, V> d = m4085d();
        int i = 0;
        while (d.hasNext()) {
            if (i > 0) {
                sb.append(", ");
            }
            d.m4064a(sb);
            i++;
        }
        sb.append("}");
        String sb2 = sb.toString();
        Intrinsics.m3926b(sb2, "sb.toString()");
        return sb2;
    }

    @Override // java.util.Map
    public final /* bridge */ Collection<V> values() {
        return m4071k();
    }

    /* renamed from: b */
    public final void m4096b() {
        if (this.f40365g) {
            throw new UnsupportedOperationException();
        }
    }

    /* renamed from: c */
    public final void m4090c() {
        int i;
        V[] vArr = this.f40367i;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            i = this.f40371m;
            if (i2 >= i) {
                break;
            }
            if (this.f40368j[i2] >= 0) {
                K[] kArr = this.f40366h;
                kArr[i3] = kArr[i2];
                if (vArr != null) {
                    vArr[i3] = vArr[i2];
                }
                i3++;
            }
            i2++;
        }
        ListBuilderKt.m4107c(this.f40366h, i3, i);
        if (vArr != null) {
            ListBuilderKt.m4107c(vArr, i3, this.f40371m);
        }
        this.f40371m = i3;
    }

    /* renamed from: d */
    public final int m4083d(K k) {
        return ((k != null ? k.hashCode() : 0) * (-1640531527)) >>> this.f40360b;
    }

    /* renamed from: e */
    public final int m4081e() {
        return this.f40366h.length;
    }

    public MapBuilder() {
        this(8);
    }

    /* renamed from: a */
    public final void m4103a(int i) {
        if (i > m4081e()) {
            int e = (m4081e() * 3) / 2;
            if (i <= e) {
                i = e;
            }
            this.f40366h = (K[]) ListBuilderKt.m4113a(this.f40366h, i);
            V[] vArr = this.f40367i;
            this.f40367i = vArr != null ? (V[]) ListBuilderKt.m4113a(vArr, i) : null;
            int[] copyOf = Arrays.copyOf(this.f40368j, i);
            Intrinsics.m3926b(copyOf, "java.util.Arrays.copyOf(this, newSize)");
            this.f40368j = copyOf;
            int a = f40359a.m4068a(i);
            if (a > m4074g()) {
                m4084d(a);
            }
        } else if ((this.f40371m + i) - size() > m4081e()) {
            m4084d(m4074g());
        }
    }

    /* renamed from: b */
    public final void m4095b(int i) {
        m4103a(this.f40371m + i);
    }

    /* renamed from: d */
    public final void m4084d(int i) {
        if (this.f40371m > size()) {
            m4090c();
        }
        int i2 = 0;
        if (i != m4074g()) {
            this.f40369k = new int[i];
            this.f40360b = f40359a.m4066b(i);
        } else {
            _ArraysJvm.m4274a(this.f40369k, 0, 0, m4074g());
        }
        while (i2 < this.f40371m) {
            i2++;
            if (!m4089c(i2)) {
                throw new IllegalStateException("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
            }
        }
    }

    /* renamed from: e */
    public final int m4079e(K k) {
        m4096b();
        int b = m4094b((MapBuilder<K, V>) k);
        if (b < 0) {
            return -1;
        }
        m4076f(b);
        return b;
    }

    public MapBuilder(int i) {
        this(ListBuilderKt.m4114a(i), null, new int[i], new int[f40359a.m4068a(i)], 2, 0);
    }

    /* renamed from: b */
    public final int m4094b(K k) {
        int d = m4083d((MapBuilder<K, V>) k);
        int i = this.f40370l;
        while (true) {
            int i2 = this.f40369k[d];
            if (i2 == 0) {
                return -1;
            }
            if (i2 > 0) {
                int i3 = i2 - 1;
                if (Intrinsics.m3933a(this.f40366h[i3], k)) {
                    return i3;
                }
            }
            i--;
            if (i < 0) {
                return -1;
            }
            d--;
            if (d == 0) {
                d = m4074g() - 1;
            }
        }
    }

    /* renamed from: f */
    public final void m4076f(int i) {
        ListBuilderKt.m4110b(this.f40366h, i);
        m4080e(this.f40368j[i]);
        this.f40368j[i] = -1;
        this.f40361c = size() - 1;
    }

    /* renamed from: e */
    public final void m4080e(int i) {
        int b = _Ranges.m3843b(this.f40370l * 2, m4074g() / 2);
        int i2 = i;
        int i3 = 0;
        do {
            i--;
            if (i == 0) {
                i = m4074g() - 1;
            }
            i3++;
            if (i3 > this.f40370l) {
                this.f40369k[i2] = 0;
                return;
            }
            int[] iArr = this.f40369k;
            int i4 = iArr[i];
            if (i4 == 0) {
                iArr[i2] = 0;
                return;
            }
            if (i4 < 0) {
                iArr[i2] = -1;
            } else {
                int i5 = i4 - 1;
                if (((m4083d((MapBuilder<K, V>) this.f40366h[i5]) - i) & (m4074g() - 1)) >= i3) {
                    this.f40369k[i2] = i4;
                    this.f40368j[i5] = i2;
                }
                b--;
            }
            i2 = i;
            i3 = 0;
            b--;
        } while (b >= 0);
        this.f40369k[i2] = -1;
    }

    /* renamed from: f */
    public final boolean m4075f(V v) {
        m4096b();
        int c = m4088c((MapBuilder<K, V>) v);
        if (c < 0) {
            return false;
        }
        m4076f(c);
        return true;
    }

    /* renamed from: b */
    public final boolean m4092b(Map.Entry<? extends K, ? extends V> entry) {
        int a = m4102a((MapBuilder<K, V>) entry.getKey());
        V[] a2 = m4104a();
        if (a >= 0) {
            a2[a] = entry.getValue();
            return true;
        }
        int i = (-a) - 1;
        if (!(!Intrinsics.m3933a(entry.getValue(), a2[i]))) {
            return false;
        }
        a2[i] = entry.getValue();
        return true;
    }

    /* renamed from: c */
    public final boolean m4089c(int i) {
        int d = m4083d((MapBuilder<K, V>) this.f40366h[i]);
        int i2 = this.f40370l;
        while (true) {
            int[] iArr = this.f40369k;
            if (iArr[d] == 0) {
                iArr[d] = i + 1;
                this.f40368j[i] = d;
                return true;
            }
            i2--;
            if (i2 < 0) {
                return false;
            }
            d--;
            if (d == 0) {
                d = m4074g() - 1;
            }
        }
    }

    @NotNull
    /* renamed from: d */
    public final EntriesItr<K, V> m4085d() {
        return new EntriesItr<>(this);
    }

    /* renamed from: a */
    public final V[] m4104a() {
        V[] vArr = this.f40367i;
        if (vArr != null) {
            return vArr;
        }
        V[] vArr2 = (V[]) ListBuilderKt.m4114a(m4081e());
        this.f40367i = vArr2;
        return vArr2;
    }

    /* renamed from: a */
    public final int m4102a(K k) {
        m4096b();
        while (true) {
            int d = m4083d((MapBuilder<K, V>) k);
            int b = _Ranges.m3843b(this.f40370l * 2, m4074g() / 2);
            int i = 0;
            while (true) {
                int i2 = this.f40369k[d];
                if (i2 <= 0) {
                    if (this.f40371m >= m4081e()) {
                        m4095b(1);
                    } else {
                        int i3 = this.f40371m;
                        int i4 = i3 + 1;
                        this.f40371m = i4;
                        this.f40366h[i3] = k;
                        this.f40368j[i3] = d;
                        this.f40369k[d] = i4;
                        this.f40361c = size() + 1;
                        if (i > this.f40370l) {
                            this.f40370l = i;
                        }
                        return i3;
                    }
                } else if (Intrinsics.m3933a(this.f40366h[i2 - 1], k)) {
                    return -i2;
                } else {
                    i++;
                    if (i > b) {
                        m4084d(m4074g() * 2);
                        break;
                    }
                    d--;
                    if (d == 0) {
                        d = m4074g() - 1;
                    }
                }
            }
        }
    }

    /* renamed from: b */
    public final boolean m4093b(Collection<? extends Map.Entry<? extends K, ? extends V>> collection) {
        boolean z = false;
        if (collection.isEmpty()) {
            return false;
        }
        m4095b(collection.size());
        for (Map.Entry<? extends K, ? extends V> entry : collection) {
            if (m4092b((Map.Entry) entry)) {
                z = true;
            }
        }
        return z;
    }

    /* renamed from: c */
    public final int m4088c(V v) {
        int i = this.f40371m;
        while (true) {
            i--;
            if (i < 0) {
                return -1;
            }
            if (this.f40368j[i] >= 0) {
                V[] vArr = this.f40367i;
                Intrinsics.m3934a(vArr);
                if (Intrinsics.m3933a(vArr[i], v)) {
                    return i;
                }
            }
        }
    }

    /* renamed from: c */
    public final boolean m4087c(@NotNull Map.Entry<? extends K, ? extends V> entry) {
        Intrinsics.m3923c(entry, "entry");
        m4096b();
        int b = m4094b((MapBuilder<K, V>) entry.getKey());
        if (b < 0) {
            return false;
        }
        V[] vArr = this.f40367i;
        Intrinsics.m3934a(vArr);
        if (!Intrinsics.m3933a(vArr[b], entry.getValue())) {
            return false;
        }
        m4076f(b);
        return true;
    }

    /* renamed from: a */
    public final boolean m4100a(@NotNull Map.Entry<? extends K, ? extends V> entry) {
        Intrinsics.m3923c(entry, "entry");
        int b = m4094b((MapBuilder<K, V>) entry.getKey());
        if (b < 0) {
            return false;
        }
        V[] vArr = this.f40367i;
        Intrinsics.m3934a(vArr);
        return Intrinsics.m3933a(vArr[b], entry.getValue());
    }

    /* renamed from: a */
    public final boolean m4099a(Map<?, ?> map) {
        return size() == map.size() && m4101a((Collection<?>) map.entrySet());
    }

    /* renamed from: a */
    public final boolean m4101a(@NotNull Collection<?> m) {
        Intrinsics.m3923c(m, "m");
        for (Object obj : m) {
            if (obj != null) {
                try {
                    if (!m4100a((Map.Entry) ((Map.Entry) obj))) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }
}
