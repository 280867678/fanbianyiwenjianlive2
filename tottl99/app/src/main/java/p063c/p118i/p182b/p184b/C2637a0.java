package p063c.p118i.p182b.p184b;

import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.j2objc.annotations.Weak;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.checkerframework.checker.nullness.compatqual.MonotonicNonNullDecl;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import p063c.p118i.p182b.p183a.AbstractC2625e;
import p063c.p118i.p182b.p183a.C2626f;
import p063c.p118i.p182b.p183a.C2627g;
import p063c.p118i.p182b.p184b.C2714p0;

/* renamed from: c.i.b.b.a0 */
/* loaded from: classes.dex */
public final class C2637a0 {

    /* renamed from: c.i.b.b.a0$a */
    /* loaded from: classes.dex */
    public static class C2638a extends AbstractC2723r0<Map.Entry<K, V>, V> {
        C2638a(Iterator it) {
            super(it);
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [V, java.lang.Object] */
        @Override // p063c.p118i.p182b.p184b.AbstractC2723r0
        /* renamed from: b */
        public V mo9432a(Map.Entry<K, V> entry) {
            return entry.getValue();
        }
    }

    /* renamed from: c.i.b.b.a0$b */
    /* loaded from: classes.dex */
    public static abstract class EnumC2639b extends Enum<EnumC2639b> implements AbstractC2625e<Map.Entry<?, ?>, Object> {
        private static final /* synthetic */ EnumC2639b[] $VALUES;
        public static final EnumC2639b KEY;
        public static final EnumC2639b VALUE;

        /* renamed from: c.i.b.b.a0$b$a */
        /* loaded from: classes.dex */
        static class C2640a extends EnumC2639b {
            C2640a(String str, int i) {
                super(str, i, null);
            }

            @Override // p063c.p118i.p182b.p184b.C2637a0.EnumC2639b, p063c.p118i.p182b.p183a.AbstractC2625e
            @NullableDecl
            public Object apply(Map.Entry<?, ?> entry) {
                return entry.getKey();
            }
        }

        /* renamed from: c.i.b.b.a0$b$b */
        /* loaded from: classes.dex */
        static class C2641b extends EnumC2639b {
            C2641b(String str, int i) {
                super(str, i, null);
            }

            @Override // p063c.p118i.p182b.p184b.C2637a0.EnumC2639b, p063c.p118i.p182b.p183a.AbstractC2625e
            @NullableDecl
            public Object apply(Map.Entry<?, ?> entry) {
                return entry.getValue();
            }
        }

        static {
            C2640a c2640a = new C2640a("KEY", 0);
            KEY = c2640a;
            C2641b c2641b = new C2641b("VALUE", 1);
            VALUE = c2641b;
            $VALUES = new EnumC2639b[]{c2640a, c2641b};
        }

        private EnumC2639b(String str, int i) {
            super(str, i);
        }

        /* synthetic */ EnumC2639b(String str, int i, C2740z c2740z) {
            this(str, i);
        }

        public static EnumC2639b valueOf(String str) {
            return (EnumC2639b) Enum.valueOf(EnumC2639b.class, str);
        }

        public static EnumC2639b[] values() {
            return (EnumC2639b[]) $VALUES.clone();
        }

        @Override // p063c.p118i.p182b.p183a.AbstractC2625e
        @CanIgnoreReturnValue
        @NullableDecl
        public abstract /* synthetic */ T apply(@NullableDecl F f);
    }

    /* renamed from: c.i.b.b.a0$c */
    /* loaded from: classes.dex */
    public static abstract class AbstractC2642c<K, V> extends C2714p0.AbstractC2715a<Map.Entry<K, V>> {
        /* renamed from: b */
        abstract Map<K, V> mo9436b();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            mo9436b().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public abstract boolean contains(Object obj);

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return mo9436b().isEmpty();
        }

        @Override // p063c.p118i.p182b.p184b.C2714p0.AbstractC2715a, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection<?> collection) {
            try {
                return super.removeAll((Collection) C2627g.m13062i(collection));
            } catch (UnsupportedOperationException unused) {
                return C2714p0.m13322g(this, collection.iterator());
            }
        }

        @Override // p063c.p118i.p182b.p184b.C2714p0.AbstractC2715a, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection<?> collection) {
            try {
                return super.retainAll((Collection) C2627g.m13062i(collection));
            } catch (UnsupportedOperationException unused) {
                HashSet m13319d = C2714p0.m13319d(collection.size());
                for (Object obj : collection) {
                    if (contains(obj)) {
                        m13319d.add(((Map.Entry) obj).getKey());
                    }
                }
                return mo9436b().keySet().retainAll(m13319d);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return mo9436b().size();
        }
    }

    /* renamed from: c.i.b.b.a0$d */
    /* loaded from: classes.dex */
    public static class C2643d<K, V> extends C2714p0.AbstractC2715a<K> {
        @Weak

        /* renamed from: a */
        final Map<K, V> f11999a;

        public C2643d(Map<K, V> map) {
            this.f11999a = (Map) C2627g.m13062i(map);
        }

        /* renamed from: b */
        public Map<K, V> mo9443b() {
            return this.f11999a;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return mo9443b().containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return mo9443b().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return mo9443b().size();
        }
    }

    /* renamed from: c.i.b.b.a0$e */
    /* loaded from: classes.dex */
    public static class C2644e<K, V> extends AbstractCollection<V> {
        @Weak

        /* renamed from: a */
        final Map<K, V> f12000a;

        C2644e(Map<K, V> map) {
            this.f12000a = (Map) C2627g.m13062i(map);
        }

        /* renamed from: b */
        final Map<K, V> mo9447b() {
            return this.f12000a;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            mo9447b().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(@NullableDecl Object obj) {
            return mo9447b().containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return mo9447b().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return C2637a0.m13097k(mo9447b().entrySet().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            try {
                return super.remove(obj);
            } catch (UnsupportedOperationException unused) {
                for (Map.Entry<K, V> entry : mo9447b().entrySet()) {
                    if (C2626f.m13052a(obj, entry.getValue())) {
                        mo9447b().remove(entry.getKey());
                        return true;
                    }
                }
                return false;
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            try {
                return super.removeAll((Collection) C2627g.m13062i(collection));
            } catch (UnsupportedOperationException unused) {
                HashSet m13318c = C2714p0.m13318c();
                for (Map.Entry<K, V> entry : mo9447b().entrySet()) {
                    if (collection.contains(entry.getValue())) {
                        m13318c.add(entry.getKey());
                    }
                }
                return mo9447b().keySet().removeAll(m13318c);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            try {
                return super.retainAll((Collection) C2627g.m13062i(collection));
            } catch (UnsupportedOperationException unused) {
                HashSet m13318c = C2714p0.m13318c();
                for (Map.Entry<K, V> entry : mo9447b().entrySet()) {
                    if (collection.contains(entry.getValue())) {
                        m13318c.add(entry.getKey());
                    }
                }
                return mo9447b().keySet().retainAll(m13318c);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return mo9447b().size();
        }
    }

    /* renamed from: c.i.b.b.a0$f */
    /* loaded from: classes.dex */
    public static abstract class AbstractC2645f<K, V> extends AbstractMap<K, V> {
        @MonotonicNonNullDecl

        /* renamed from: a */
        private transient Set<Map.Entry<K, V>> f12001a;
        @MonotonicNonNullDecl

        /* renamed from: b */
        private transient Collection<V> f12002b;

        /* renamed from: a */
        abstract Set<Map.Entry<K, V>> mo9456a();

        /* renamed from: b */
        Collection<V> mo9457b() {
            return new C2644e(this);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<Map.Entry<K, V>> entrySet() {
            Set<Map.Entry<K, V>> set = this.f12001a;
            if (set == null) {
                Set<Map.Entry<K, V>> mo9456a = mo9456a();
                this.f12001a = mo9456a;
                return mo9456a;
            }
            return set;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Collection<V> values() {
            Collection<V> collection = this.f12002b;
            if (collection == null) {
                Collection<V> mo9457b = mo9457b();
                this.f12002b = mo9457b;
                return mo9457b;
            }
            return collection;
        }
    }

    /* renamed from: a */
    public static int m13087a(int i) {
        if (i >= 3) {
            return i < 1073741824 ? (int) ((i / 0.75f) + 1.0f) : SubsamplingScaleImageView.TILE_SIZE_AUTO;
        }
        C2681h.m13190b(i, "expectedSize");
        return i + 1;
    }

    /* renamed from: b */
    public static boolean m13088b(Map<?, ?> map, Object obj) {
        if (map == obj) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        return map.entrySet().equals(((Map) obj).entrySet());
    }

    /* renamed from: c */
    public static <K, V> Map.Entry<K, V> m13089c(@NullableDecl K k, @NullableDecl V v) {
        return new C2713p(k, v);
    }

    /* renamed from: d */
    public static <K> AbstractC2625e<Map.Entry<K, ?>, K> m13090d() {
        return EnumC2639b.KEY;
    }

    /* renamed from: e */
    public static <K, V> IdentityHashMap<K, V> m13091e() {
        return new IdentityHashMap<>();
    }

    /* renamed from: f */
    public static boolean m13092f(Map<?, ?> map, Object obj) {
        C2627g.m13062i(map);
        try {
            return map.containsKey(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    /* renamed from: g */
    public static <V> V m13093g(Map<?, V> map, @NullableDecl Object obj) {
        C2627g.m13062i(map);
        try {
            return map.get(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return null;
        }
    }

    /* renamed from: h */
    public static <V> V m13094h(Map<?, V> map, Object obj) {
        C2627g.m13062i(map);
        try {
            return map.remove(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return null;
        }
    }

    /* renamed from: i */
    public static String m13095i(Map<?, ?> map) {
        StringBuilder m13196a = C2683i.m13196a(map.size());
        m13196a.append('{');
        boolean z = true;
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            if (!z) {
                m13196a.append(", ");
            }
            z = false;
            m13196a.append(entry.getKey());
            m13196a.append('=');
            m13196a.append(entry.getValue());
        }
        m13196a.append('}');
        return m13196a.toString();
    }

    /* renamed from: j */
    public static <V> AbstractC2625e<Map.Entry<?, V>, V> m13096j() {
        return EnumC2639b.VALUE;
    }

    /* renamed from: k */
    static <K, V> Iterator<V> m13097k(Iterator<Map.Entry<K, V>> it) {
        return new C2638a(it);
    }
}
