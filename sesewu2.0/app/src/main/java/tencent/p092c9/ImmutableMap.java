package tencent.p092c9;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.concurrent.LazyInit;
import com.google.j2objc.annotations.RetainedWith;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import tencent.p092c9.ImmutableCollection;
import tencent.p682v7.AnimatorSetCompat;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: tencent.c9.t */
/* loaded from: classes.dex */
public abstract class ImmutableMap<K, V> implements Map<K, V>, Serializable {
    @LazyInit

    /* renamed from: a */
    public transient ImmutableSet<Map.Entry<K, V>> f6748a;
    @RetainedWith
    @LazyInit

    /* renamed from: b */
    public transient ImmutableSet<K> f6749b;
    @RetainedWith
    @LazyInit

    /* renamed from: c */
    public transient ImmutableCollection<V> f6750c;

    /* compiled from: ImmutableMap.java */
    /* renamed from: tencent.c9.t$a */
    /* loaded from: classes.dex */
    public static class C1326a<K, V> {

        /* renamed from: a */
        public Object[] f6751a;

        /* renamed from: b */
        public int f6752b = 0;

        /* renamed from: c */
        public boolean f6753c = false;

        public C1326a(int i) {
            this.f6751a = new Object[i * 2];
        }

        /* renamed from: a */
        public ImmutableMap<K, V> m9404a() {
            this.f6753c = true;
            return RegularImmutableMap.m9439h(this.f6752b, this.f6751a);
        }

        /* renamed from: b */
        public final void m9403b(int i) {
            int i2 = i * 2;
            Object[] objArr = this.f6751a;
            if (i2 > objArr.length) {
                this.f6751a = Arrays.copyOf(objArr, ImmutableCollection.AbstractC1319b.m9432a(objArr.length, i2));
                this.f6753c = false;
            }
        }

        @CanIgnoreReturnValue
        /* renamed from: c */
        public C1326a<K, V> m9402c(K k, V v) {
            m9403b(this.f6752b + 1);
            AnimatorSetCompat.m2336j(k, v);
            Object[] objArr = this.f6751a;
            int i = this.f6752b;
            objArr[i * 2] = k;
            objArr[(i * 2) + 1] = v;
            this.f6752b = i + 1;
            return this;
        }
    }

    /* compiled from: ImmutableMap.java */
    /* renamed from: tencent.c9.t$b */
    /* loaded from: classes.dex */
    public static class C1327b implements Serializable {
        private static final long serialVersionUID = 0;
        private final Object[] keys;
        private final Object[] values;

        public C1327b(ImmutableMap<?, ?> tVar) {
            this.keys = new Object[tVar.size()];
            this.values = new Object[tVar.size()];
            UnmodifiableIterator<Map.Entry<?, ?>> m = tVar.entrySet().iterator();
            int i = 0;
            while (m.hasNext()) {
                Map.Entry<?, ?> next = m.next();
                this.keys[i] = next.getKey();
                this.values[i] = next.getValue();
                i++;
            }
        }

        public Object readResolve() {
            Object[] objArr = new Object[this.keys.length * 2];
            int i = 0;
            int i2 = 0;
            while (true) {
                Object[] objArr2 = this.keys;
                if (i >= objArr2.length) {
                    return RegularImmutableMap.m9439h(i2, objArr);
                }
                Object obj = objArr2[i];
                Object obj2 = this.values[i];
                int i3 = (i2 + 1) * 2;
                if (i3 > objArr.length) {
                    objArr = Arrays.copyOf(objArr, ImmutableCollection.AbstractC1319b.m9432a(objArr.length, i3));
                }
                AnimatorSetCompat.m2336j(obj, obj2);
                objArr[i2 * 2] = obj;
                objArr[(i2 * 2) + 1] = obj2;
                i2++;
                i++;
            }
        }
    }

    /* renamed from: a */
    public static <K, V> ImmutableMap<K, V> m9411a(Map<? extends K, ? extends V> map) {
        int size;
        if ((map instanceof ImmutableMap) && !(map instanceof SortedMap)) {
            ImmutableMap<K, V> tVar = (ImmutableMap) map;
            if (!tVar.mo9406f()) {
                return tVar;
            }
        }
        Set<Map.Entry<? extends K, ? extends V>> entrySet = map.entrySet();
        boolean z = entrySet instanceof Collection;
        int size2 = (z ? entrySet.size() : 4) * 2;
        Object[] objArr = new Object[size2];
        int i = 0;
        if (z && (size = (entrySet.size() + 0) * 2) > size2) {
            objArr = Arrays.copyOf(objArr, ImmutableCollection.AbstractC1319b.m9432a(size2, size));
        }
        Iterator<T> it = entrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i2 = i + 1;
            int i3 = i2 * 2;
            if (i3 > objArr.length) {
                objArr = Arrays.copyOf(objArr, ImmutableCollection.AbstractC1319b.m9432a(objArr.length, i3));
            }
            AnimatorSetCompat.m2336j(key, value);
            int i4 = i * 2;
            objArr[i4] = key;
            objArr[i4 + 1] = value;
            i = i2;
        }
        return RegularImmutableMap.m9439h(i, objArr);
    }

    /* renamed from: b */
    public abstract ImmutableSet<Map.Entry<K, V>> mo9410b();

    /* renamed from: c */
    public abstract ImmutableSet<K> mo9409c();

    @Override // java.util.Map
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public boolean containsKey(@NullableDecl Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public boolean containsValue(@NullableDecl Object obj) {
        return values().contains(obj);
    }

    /* renamed from: d */
    public abstract ImmutableCollection<V> mo9408d();

    /* renamed from: e */
    public ImmutableSet<Map.Entry<K, V>> entrySet() {
        ImmutableSet<Map.Entry<K, V>> wVar = this.f6748a;
        if (wVar != null) {
            return wVar;
        }
        ImmutableSet<Map.Entry<K, V>> b = mo9410b();
        this.f6748a = b;
        return b;
    }

    @Override // java.util.Map
    public boolean equals(@NullableDecl Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    /* renamed from: f */
    public abstract boolean mo9406f();

    /* renamed from: g */
    public ImmutableCollection<V> values() {
        ImmutableCollection<V> pVar = this.f6750c;
        if (pVar != null) {
            return pVar;
        }
        ImmutableCollection<V> d = mo9408d();
        this.f6750c = d;
        return d;
    }

    @Override // java.util.Map
    public abstract V get(@NullableDecl Object obj);

    @Override // java.util.Map
    public final V getOrDefault(@NullableDecl Object obj, @NullableDecl V v) {
        V v2 = get(obj);
        return v2 != null ? v2 : v;
    }

    @Override // java.util.Map
    public int hashCode() {
        return Collections2.m9456a(entrySet());
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public Set keySet() {
        ImmutableSet<K> wVar = this.f6749b;
        if (wVar != null) {
            return wVar;
        }
        ImmutableSet<K> c = mo9409c();
        this.f6749b = c;
        return c;
    }

    @Override // java.util.Map
    @CanIgnoreReturnValue
    @Deprecated
    public final V put(K k, V v) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final void putAll(Map<? extends K, ? extends V> map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @CanIgnoreReturnValue
    @Deprecated
    public final V remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public String toString() {
        int size = size();
        AnimatorSetCompat.m2334k(size, "size");
        StringBuilder sb = new StringBuilder((int) Math.min(size * 8, (long) IjkMediaMeta.AV_CH_STEREO_RIGHT));
        sb.append('{');
        boolean z = true;
        for (Map.Entry<K, V> entry : entrySet()) {
            if (!z) {
                sb.append(", ");
            }
            z = false;
            sb.append(entry.getKey());
            sb.append('=');
            sb.append(entry.getValue());
        }
        sb.append('}');
        return sb.toString();
    }

    public Object writeReplace() {
        return new C1327b(this);
    }
}
