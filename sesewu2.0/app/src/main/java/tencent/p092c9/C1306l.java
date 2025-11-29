package tencent.p092c9;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import org.checkerframework.checker.nullness.compatqual.MonotonicNonNullDecl;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import tencent.p682v7.AnimatorSetCompat;

/* compiled from: CompactHashMap.java */
/* renamed from: tencent.c9.l */
/* loaded from: classes.dex */
public class C1306l<K, V> extends AbstractMap<K, V> implements Serializable {

    /* renamed from: l */
    public static final /* synthetic */ int f6694l = 0;
    @MonotonicNonNullDecl

    /* renamed from: a */
    public transient int[] f6695a;
    @MonotonicNonNullDecl

    /* renamed from: b */
    public transient long[] f6696b;
    @MonotonicNonNullDecl

    /* renamed from: c */
    public transient Object[] f6697c;
    @MonotonicNonNullDecl

    /* renamed from: d */
    public transient Object[] f6698d;

    /* renamed from: e */
    public transient float f6699e;

    /* renamed from: f */
    public transient int f6700f;

    /* renamed from: g */
    public transient int f6701g;

    /* renamed from: h */
    public transient int f6702h;
    @MonotonicNonNullDecl

    /* renamed from: i */
    public transient Set<K> f6703i;
    @MonotonicNonNullDecl

    /* renamed from: j */
    public transient Set<Map.Entry<K, V>> f6704j;
    @MonotonicNonNullDecl

    /* renamed from: k */
    public transient Collection<V> f6705k;

    /* compiled from: CompactHashMap.java */
    /* renamed from: tencent.c9.l$a */
    /* loaded from: classes.dex */
    public class C1307a extends AbstractSet<Map.Entry<K, V>> {
        public C1307a() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            C1306l.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@NullableDecl Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            C1306l lVar = C1306l.this;
            Object key = entry.getKey();
            int i = C1306l.f6694l;
            int f = lVar.m9445f(key);
            return f != -1 && AnimatorSetCompat.m2379B(C1306l.this.f6698d[f], entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            C1306l lVar = C1306l.this;
            Objects.requireNonNull(lVar);
            return new C1304j(lVar);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(@NullableDecl Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            C1306l lVar = C1306l.this;
            Object key = entry.getKey();
            int i = C1306l.f6694l;
            int f = lVar.m9445f(key);
            if (f == -1 || !AnimatorSetCompat.m2379B(C1306l.this.f6698d[f], entry.getValue())) {
                return false;
            }
            C1306l.m9450a(C1306l.this, f);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C1306l.this.f6702h;
        }
    }

    /* compiled from: CompactHashMap.java */
    /* renamed from: tencent.c9.l$b */
    /* loaded from: classes.dex */
    public abstract class AbstractC1308b<T> implements Iterator<T> {

        /* renamed from: a */
        public int f6706a;

        /* renamed from: b */
        public int f6707b;

        /* renamed from: c */
        public int f6708c;

        public AbstractC1308b(CompactHashMap iVar) {
            this.f6706a = C1306l.this.f6700f;
            this.f6707b = C1306l.this.isEmpty() ? -1 : 0;
            this.f6708c = -1;
        }

        /* renamed from: a */
        public abstract T mo9441a(int i);

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f6707b >= 0;
        }

        @Override // java.util.Iterator
        public T next() {
            if (C1306l.this.f6700f != this.f6706a) {
                throw new ConcurrentModificationException();
            } else if (hasNext()) {
                int i = this.f6707b;
                this.f6708c = i;
                T a = mo9441a(i);
                C1306l lVar = C1306l.this;
                int i2 = this.f6707b + 1;
                if (i2 >= lVar.f6702h) {
                    i2 = -1;
                }
                this.f6707b = i2;
                return a;
            } else {
                throw new NoSuchElementException();
            }
        }

        @Override // java.util.Iterator
        public void remove() {
            if (C1306l.this.f6700f == this.f6706a) {
                AnimatorSetCompat.m2328n(this.f6708c >= 0);
                this.f6706a++;
                C1306l.m9450a(C1306l.this, this.f6708c);
                this.f6707b = C1306l.this.m9448c(this.f6707b);
                this.f6708c = -1;
                return;
            }
            throw new ConcurrentModificationException();
        }
    }

    /* compiled from: CompactHashMap.java */
    /* renamed from: tencent.c9.l$c */
    /* loaded from: classes.dex */
    public class C1309c extends AbstractSet<K> {
        public C1309c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            C1306l.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return C1306l.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            C1306l lVar = C1306l.this;
            Objects.requireNonNull(lVar);
            return new CompactHashMap(lVar);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(@NullableDecl Object obj) {
            C1306l lVar = C1306l.this;
            int i = C1306l.f6694l;
            int f = lVar.m9445f(obj);
            if (f == -1) {
                return false;
            }
            C1306l.m9450a(C1306l.this, f);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C1306l.this.f6702h;
        }
    }

    /* compiled from: CompactHashMap.java */
    /* renamed from: tencent.c9.l$d */
    /* loaded from: classes.dex */
    public final class C1310d extends AbstractMapEntry<K, V> {
        @NullableDecl

        /* renamed from: a */
        public final K f6709a;

        /* renamed from: b */
        public int f6710b;

        public C1310d(int i) {
            this.f6709a = (K) C1306l.this.f6697c[i];
            this.f6710b = i;
        }

        /* renamed from: a */
        public final void m9440a() {
            int i = this.f6710b;
            if (i == -1 || i >= C1306l.this.size() || !AnimatorSetCompat.m2379B(this.f6709a, C1306l.this.f6697c[this.f6710b])) {
                C1306l lVar = C1306l.this;
                K k = this.f6709a;
                int i2 = C1306l.f6694l;
                this.f6710b = lVar.m9445f(k);
            }
        }

        @Override // tencent.p092c9.AbstractMapEntry, java.util.Map.Entry
        public K getKey() {
            return this.f6709a;
        }

        @Override // tencent.p092c9.AbstractMapEntry, java.util.Map.Entry
        public V getValue() {
            m9440a();
            int i = this.f6710b;
            if (i == -1) {
                return null;
            }
            return (V) C1306l.this.f6698d[i];
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            m9440a();
            int i = this.f6710b;
            if (i == -1) {
                C1306l.this.put(this.f6709a, v);
                return null;
            }
            Object[] objArr = C1306l.this.f6698d;
            V v2 = (V) objArr[i];
            objArr[i] = v;
            return v2;
        }
    }

    /* compiled from: CompactHashMap.java */
    /* renamed from: tencent.c9.l$e */
    /* loaded from: classes.dex */
    public class C1311e extends AbstractCollection<V> {
        public C1311e() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            C1306l.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            C1306l lVar = C1306l.this;
            Objects.requireNonNull(lVar);
            return new C1305k(lVar);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return C1306l.this.f6702h;
        }
    }

    public C1306l() {
        m9444g(3, 1.0f);
    }

    /* renamed from: a */
    public static Object m9450a(C1306l lVar, int i) {
        return lVar.m9443h(lVar.f6697c[i], m9447d(lVar.f6696b[i]));
    }

    /* renamed from: d */
    public static int m9447d(long j) {
        return (int) (j >>> 32);
    }

    /* renamed from: i */
    public static long m9442i(long j, int i) {
        return (j & (-4294967296L)) | (i & 4294967295L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void readObject(ObjectInputStream objectInputStream) {
        objectInputStream.defaultReadObject();
        m9444g(3, 1.0f);
        int readInt = objectInputStream.readInt();
        while (true) {
            readInt--;
            if (readInt >= 0) {
                put(objectInputStream.readObject(), objectInputStream.readObject());
            } else {
                return;
            }
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(this.f6702h);
        for (int i = 0; i < this.f6702h; i++) {
            objectOutputStream.writeObject(this.f6697c[i]);
            objectOutputStream.writeObject(this.f6698d[i]);
        }
    }

    /* renamed from: b */
    public void m9449b() {
    }

    /* renamed from: c */
    public int m9448c(int i) {
        return i - 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.f6700f++;
        Arrays.fill(this.f6697c, 0, this.f6702h, (Object) null);
        Arrays.fill(this.f6698d, 0, this.f6702h, (Object) null);
        Arrays.fill(this.f6695a, -1);
        Arrays.fill(this.f6696b, -1L);
        this.f6702h = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(@NullableDecl Object obj) {
        return m9445f(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(@NullableDecl Object obj) {
        for (int i = 0; i < this.f6702h; i++) {
            if (AnimatorSetCompat.m2379B(obj, this.f6698d[i])) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: e */
    public final int m9446e() {
        return this.f6695a.length - 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.f6704j;
        if (set != null) {
            return set;
        }
        C1307a aVar = new C1307a();
        this.f6704j = aVar;
        return aVar;
    }

    /* renamed from: f */
    public final int m9445f(@NullableDecl Object obj) {
        int u0 = AnimatorSetCompat.m2313u0(obj);
        int i = this.f6695a[m9446e() & u0];
        while (i != -1) {
            long j = this.f6696b[i];
            if (m9447d(j) == u0 && AnimatorSetCompat.m2379B(obj, this.f6697c[i])) {
                return i;
            }
            i = (int) j;
        }
        return -1;
    }

    /* renamed from: g */
    public void m9444g(int i, float f) {
        boolean z = false;
        AnimatorSetCompat.m2344f(i >= 0, "Initial capacity must be non-negative");
        if (f > 0.0f) {
            z = true;
        }
        AnimatorSetCompat.m2344f(z, "Illegal load factor");
        int max = Math.max(i, 2);
        int highestOneBit = Integer.highestOneBit(max);
        if (max > ((int) (f * highestOneBit))) {
            int i2 = highestOneBit << 1;
            if (i2 <= 0) {
                i2 = 1073741824;
            }
            highestOneBit = i2;
        }
        int[] iArr = new int[highestOneBit];
        Arrays.fill(iArr, -1);
        this.f6695a = iArr;
        this.f6699e = f;
        this.f6697c = new Object[i];
        this.f6698d = new Object[i];
        long[] jArr = new long[i];
        Arrays.fill(jArr, -1L);
        this.f6696b = jArr;
        this.f6701g = Math.max(1, (int) (highestOneBit * f));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(@NullableDecl Object obj) {
        int f = m9445f(obj);
        m9449b();
        if (f == -1) {
            return null;
        }
        return (V) this.f6698d[f];
    }

    @NullableDecl
    /* renamed from: h */
    public final V m9443h(@NullableDecl Object obj, int i) {
        long[] jArr;
        long j;
        int e = m9446e() & i;
        int i2 = this.f6695a[e];
        if (i2 == -1) {
            return null;
        }
        int i3 = -1;
        while (true) {
            if (m9447d(this.f6696b[i2]) != i || !AnimatorSetCompat.m2379B(obj, this.f6697c[i2])) {
                int i4 = (int) this.f6696b[i2];
                if (i4 == -1) {
                    return null;
                }
                i3 = i2;
                i2 = i4;
            } else {
                V v = (V) this.f6698d[i2];
                if (i3 == -1) {
                    this.f6695a[e] = (int) this.f6696b[i2];
                } else {
                    long[] jArr2 = this.f6696b;
                    jArr2[i3] = m9442i(jArr2[i3], (int) jArr2[i2]);
                }
                int size = size() - 1;
                if (i2 < size) {
                    Object[] objArr = this.f6697c;
                    objArr[i2] = objArr[size];
                    Object[] objArr2 = this.f6698d;
                    objArr2[i2] = objArr2[size];
                    objArr[size] = null;
                    objArr2[size] = null;
                    long[] jArr3 = this.f6696b;
                    long j2 = jArr3[size];
                    jArr3[i2] = j2;
                    jArr3[size] = -1;
                    int d = m9447d(j2) & m9446e();
                    int[] iArr = this.f6695a;
                    int i5 = iArr[d];
                    if (i5 == size) {
                        iArr[d] = i2;
                    } else {
                        while (true) {
                            jArr = this.f6696b;
                            j = jArr[i5];
                            int i6 = (int) j;
                            if (i6 == size) {
                                break;
                            }
                            i5 = i6;
                        }
                        jArr[i5] = m9442i(j, i2);
                    }
                } else {
                    this.f6697c[i2] = null;
                    this.f6698d[i2] = null;
                    this.f6696b[i2] = -1;
                }
                this.f6702h--;
                this.f6700f++;
                return v;
            }
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        return this.f6702h == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        Set<K> set = this.f6703i;
        if (set != null) {
            return set;
        }
        C1309c cVar = new C1309c();
        this.f6703i = cVar;
        return cVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    @CanIgnoreReturnValue
    @NullableDecl
    public V put(@NullableDecl K k, @NullableDecl V v) {
        long[] jArr = this.f6696b;
        Object[] objArr = this.f6697c;
        Object[] objArr2 = this.f6698d;
        int u0 = AnimatorSetCompat.m2313u0(k);
        int e = m9446e() & u0;
        int i = this.f6702h;
        int[] iArr = this.f6695a;
        int i2 = iArr[e];
        if (i2 == -1) {
            iArr[e] = i;
        } else {
            while (true) {
                long j = jArr[i2];
                if (m9447d(j) != u0 || !AnimatorSetCompat.m2379B(k, objArr[i2])) {
                    int i3 = (int) j;
                    if (i3 == -1) {
                        jArr[i2] = m9442i(j, i);
                        break;
                    }
                    i2 = i3;
                } else {
                    V v2 = (V) objArr2[i2];
                    objArr2[i2] = v;
                    m9449b();
                    return v2;
                }
            }
        }
        if (i != Integer.MAX_VALUE) {
            int i4 = i + 1;
            int length = this.f6696b.length;
            if (i4 > length) {
                int max = Math.max(1, length >>> 1) + length;
                if (max < 0) {
                    max = Integer.MAX_VALUE;
                }
                if (max != length) {
                    this.f6697c = Arrays.copyOf(this.f6697c, max);
                    this.f6698d = Arrays.copyOf(this.f6698d, max);
                    long[] jArr2 = this.f6696b;
                    int length2 = jArr2.length;
                    long[] copyOf = Arrays.copyOf(jArr2, max);
                    if (max > length2) {
                        Arrays.fill(copyOf, length2, max, -1L);
                    }
                    this.f6696b = copyOf;
                }
            }
            this.f6696b[i] = (u0 << 32) | 4294967295L;
            this.f6697c[i] = k;
            this.f6698d[i] = v;
            this.f6702h = i4;
            if (i >= this.f6701g) {
                int[] iArr2 = this.f6695a;
                int length3 = iArr2.length * 2;
                if (iArr2.length >= 1073741824) {
                    this.f6701g = Integer.MAX_VALUE;
                } else {
                    int i5 = ((int) (length3 * this.f6699e)) + 1;
                    int[] iArr3 = new int[length3];
                    Arrays.fill(iArr3, -1);
                    long[] jArr3 = this.f6696b;
                    int i6 = length3 - 1;
                    for (int i7 = 0; i7 < this.f6702h; i7++) {
                        int d = m9447d(jArr3[i7]);
                        int i8 = d & i6;
                        int i9 = iArr3[i8];
                        iArr3[i8] = i7;
                        jArr3[i7] = (d << 32) | (i9 & 4294967295L);
                    }
                    this.f6701g = i5;
                    this.f6695a = iArr3;
                }
            }
            this.f6700f++;
            return null;
        }
        throw new IllegalStateException("Cannot contain more than Integer.MAX_VALUE elements!");
    }

    @Override // java.util.AbstractMap, java.util.Map
    @CanIgnoreReturnValue
    @NullableDecl
    public V remove(@NullableDecl Object obj) {
        return m9443h(obj, AnimatorSetCompat.m2313u0(obj));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f6702h;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<V> values() {
        Collection<V> collection = this.f6705k;
        if (collection != null) {
            return collection;
        }
        C1311e eVar = new C1311e();
        this.f6705k = eVar;
        return eVar;
    }
}
