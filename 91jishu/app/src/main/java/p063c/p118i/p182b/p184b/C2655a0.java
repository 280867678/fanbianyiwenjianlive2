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
import p063c.p118i.p182b.p183a.AbstractC2643e;
import p063c.p118i.p182b.p183a.C2644f;
import p063c.p118i.p182b.p183a.C2645g;
import p063c.p118i.p182b.p184b.C2732p0;

/* renamed from: c.i.b.b.a0 */
/* loaded from: classes.dex */
public final class C2655a0 {

    /* renamed from: c.i.b.b.a0$a */
    /* loaded from: classes.dex */
    public static class C2656a extends AbstractC2741r0<Map.Entry<K, V>, V> {
        C2656a(Iterator it) {
            super(it);
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [V, java.lang.Object] */
        @Override // p063c.p118i.p182b.p184b.AbstractC2741r0
        /* renamed from: b */
        public V mo16179a(Map.Entry<K, V> entry) {
            return entry.getValue();
        }
    }

    /* renamed from: c.i.b.b.a0$b */
    /* loaded from: classes.dex */
    public static abstract class EnumC2657b extends Enum<EnumC2657b> implements AbstractC2643e<Map.Entry<?, ?>, Object> {
        private static final /* synthetic */ EnumC2657b[] $VALUES;
        public static final EnumC2657b KEY;
        public static final EnumC2657b VALUE;

        /* renamed from: c.i.b.b.a0$b$a */
        /* loaded from: classes.dex */
        static class C2658a extends EnumC2657b {
            C2658a(String str, int i) {
                super(str, i, null);
            }

            @Override // p063c.p118i.p182b.p184b.C2655a0.EnumC2657b, p063c.p118i.p182b.p183a.AbstractC2643e
            @NullableDecl
            public Object apply(Map.Entry<?, ?> entry) {
                return entry.getKey();
            }
        }

        /* renamed from: c.i.b.b.a0$b$b */
        /* loaded from: classes.dex */
        static class C2659b extends EnumC2657b {
            C2659b(String str, int i) {
                super(str, i, null);
            }

            @Override // p063c.p118i.p182b.p184b.C2655a0.EnumC2657b, p063c.p118i.p182b.p183a.AbstractC2643e
            @NullableDecl
            public Object apply(Map.Entry<?, ?> entry) {
                return entry.getValue();
            }
        }

        static {
            C2658a c2658a = new C2658a("KEY", 0);
            KEY = c2658a;
            C2659b c2659b = new C2659b("VALUE", 1);
            VALUE = c2659b;
            $VALUES = new EnumC2657b[]{c2658a, c2659b};
        }

        private EnumC2657b(String str, int i) {
            super(str, i);
        }

        /* synthetic */ EnumC2657b(String str, int i, C2758z c2758z) {
            this(str, i);
        }

        public static EnumC2657b valueOf(String str) {
            return (EnumC2657b) Enum.valueOf(EnumC2657b.class, str);
        }

        public static EnumC2657b[] values() {
            return (EnumC2657b[]) $VALUES.clone();
        }

        @Override // p063c.p118i.p182b.p183a.AbstractC2643e
        @CanIgnoreReturnValue
        @NullableDecl
        public abstract /* synthetic */ T apply(@NullableDecl F f);
    }

    /* renamed from: c.i.b.b.a0$c */
    /* loaded from: classes.dex */
    public static abstract class AbstractC2660c<K, V> extends C2732p0.AbstractC2733a<Map.Entry<K, V>> {
        /* renamed from: b */
        abstract Map<K, V> mo16331b();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            mo16331b().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public abstract boolean contains(Object obj);

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return mo16331b().isEmpty();
        }

        @Override // p063c.p118i.p182b.p184b.C2732p0.AbstractC2733a, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection<?> collection) {
            try {
                return super.removeAll((Collection) C2645g.m16386i(collection));
            } catch (UnsupportedOperationException unused) {
                return C2732p0.m16207g(this, collection.iterator());
            }
        }

        @Override // p063c.p118i.p182b.p184b.C2732p0.AbstractC2733a, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection<?> collection) {
            try {
                return super.retainAll((Collection) C2645g.m16386i(collection));
            } catch (UnsupportedOperationException unused) {
                HashSet m16210d = C2732p0.m16210d(collection.size());
                for (Object obj : collection) {
                    if (contains(obj)) {
                        m16210d.add(((Map.Entry) obj).getKey());
                    }
                }
                return mo16331b().keySet().retainAll(m16210d);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return mo16331b().size();
        }
    }

    /* renamed from: c.i.b.b.a0$d */
    /* loaded from: classes.dex */
    public static class C2661d<K, V> extends C2732p0.AbstractC2733a<K> {
        @Weak

        /* renamed from: a */
        final Map<K, V> f12005a;

        public C2661d(Map<K, V> map) {
            this.f12005a = (Map) C2645g.m16386i(map);
        }

        /* renamed from: b */
        public Map<K, V> m16353b() {
            return this.f12005a;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return m16353b().containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return m16353b().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return m16353b().size();
        }
    }

    /* renamed from: c.i.b.b.a0$e */
    /* loaded from: classes.dex */
    public static class C2662e<K, V> extends AbstractCollection<V> {
        @Weak

        /* renamed from: a */
        final Map<K, V> f12006a;

        C2662e(Map<K, V> map) {
            this.f12006a = (Map) C2645g.m16386i(map);
        }

        /* renamed from: b */
        final Map<K, V> m16352b() {
            return this.f12006a;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            m16352b().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(@NullableDecl Object obj) {
            return m16352b().containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return m16352b().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return C2655a0.m16355k(m16352b().entrySet().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            try {
                return super.remove(obj);
            } catch (UnsupportedOperationException unused) {
                for (Map.Entry<K, V> entry : m16352b().entrySet()) {
                    if (C2644f.m16396a(obj, entry.getValue())) {
                        m16352b().remove(entry.getKey());
                        return true;
                    }
                }
                return false;
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            try {
                return super.removeAll((Collection) C2645g.m16386i(collection));
            } catch (UnsupportedOperationException unused) {
                HashSet m16211c = C2732p0.m16211c();
                for (Map.Entry<K, V> entry : m16352b().entrySet()) {
                    if (collection.contains(entry.getValue())) {
                        m16211c.add(entry.getKey());
                    }
                }
                return m16352b().keySet().removeAll(m16211c);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            try {
                return super.retainAll((Collection) C2645g.m16386i(collection));
            } catch (UnsupportedOperationException unused) {
                HashSet m16211c = C2732p0.m16211c();
                for (Map.Entry<K, V> entry : m16352b().entrySet()) {
                    if (collection.contains(entry.getValue())) {
                        m16211c.add(entry.getKey());
                    }
                }
                return m16352b().keySet().retainAll(m16211c);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return m16352b().size();
        }
    }

    /* renamed from: c.i.b.b.a0$f */
    /* loaded from: classes.dex */
    public static abstract class AbstractC2663f<K, V> extends AbstractMap<K, V> {
        @MonotonicNonNullDecl

        /* renamed from: a */
        private transient Set<Map.Entry<K, V>> f12007a;
        @MonotonicNonNullDecl

        /* renamed from: b */
        private transient Collection<V> f12008b;

        /* renamed from: a */
        abstract Set<Map.Entry<K, V>> mo16335a();

        /* renamed from: b */
        Collection<V> m16351b() {
            return new C2662e(this);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<Map.Entry<K, V>> entrySet() {
            Set<Map.Entry<K, V>> set = this.f12007a;
            if (set == null) {
                Set<Map.Entry<K, V>> mo16335a = mo16335a();
                this.f12007a = mo16335a;
                return mo16335a;
            }
            return set;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Collection<V> values() {
            Collection<V> collection = this.f12008b;
            if (collection == null) {
                Collection<V> m16351b = m16351b();
                this.f12008b = m16351b;
                return m16351b;
            }
            return collection;
        }
    }

    /* renamed from: a */
    public static int m16365a(int i) {
        if (i >= 3) {
            return i < 1073741824 ? (int) ((i / 0.75f) + 1.0f) : SubsamplingScaleImageView.TILE_SIZE_AUTO;
        }
        C2699h.m16288b(i, "expectedSize");
        return i + 1;
    }

    /* renamed from: b */
    public static boolean m16364b(Map<?, ?> map, Object obj) {
        if (map == obj) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        return map.entrySet().equals(((Map) obj).entrySet());
    }

    /* renamed from: c */
    public static <K, V> Map.Entry<K, V> m16363c(@NullableDecl K k, @NullableDecl V v) {
        return new C2731p(k, v);
    }

    /* renamed from: d */
    public static <K> AbstractC2643e<Map.Entry<K, ?>, K> m16362d() {
        return EnumC2657b.KEY;
    }

    /* renamed from: e */
    public static <K, V> IdentityHashMap<K, V> m16361e() {
        return new IdentityHashMap<>();
    }

    /* renamed from: f */
    public static boolean m16360f(Map<?, ?> map, Object obj) {
        C2645g.m16386i(map);
        try {
            return map.containsKey(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    /* renamed from: g */
    public static <V> V m16359g(Map<?, V> map, @NullableDecl Object obj) {
        C2645g.m16386i(map);
        try {
            return map.get(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return null;
        }
    }

    /* renamed from: h */
    public static <V> V m16358h(Map<?, V> map, Object obj) {
        C2645g.m16386i(map);
        try {
            return map.remove(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return null;
        }
    }

    /* renamed from: i */
    public static String m16357i(Map<?, ?> map) {
        StringBuilder m16282a = C2701i.m16282a(map.size());
        m16282a.append('{');
        boolean z = true;
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            if (!z) {
                m16282a.append(", ");
            }
            z = false;
            m16282a.append(entry.getKey());
            m16282a.append('=');
            m16282a.append(entry.getValue());
        }
        m16282a.append('}');
        return m16282a.toString();
    }

    /* renamed from: j */
    public static <V> AbstractC2643e<Map.Entry<?, V>, V> m16356j() {
        return EnumC2657b.VALUE;
    }

    /* renamed from: k */
    static <K, V> Iterator<V> m16355k(Iterator<Map.Entry<K, V>> it) {
        return new C2656a(it);
    }
}
