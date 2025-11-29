package p063c.p120j.p184b.p186b;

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
import p063c.p120j.p184b.p185a.AbstractC2667e;
import p063c.p120j.p184b.p185a.C2668f;
import p063c.p120j.p184b.p185a.C2669g;
import p063c.p120j.p184b.p186b.C2756p0;

/* renamed from: c.j.b.b.a0 */
/* loaded from: classes.dex */
public final class C2679a0 {

    /* renamed from: c.j.b.b.a0$a */
    /* loaded from: classes.dex */
    public static class C2680a extends AbstractC2765r0<Map.Entry<K, V>, V> {
        C2680a(Iterator it) {
            super(it);
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [V, java.lang.Object] */
        @Override // p063c.p120j.p184b.p186b.AbstractC2765r0
        /* renamed from: b */
        public V mo17186a(Map.Entry<K, V> entry) {
            return entry.getValue();
        }
    }

    /* renamed from: c.j.b.b.a0$b */
    /* loaded from: classes.dex */
    public static abstract class EnumC2681b extends Enum<EnumC2681b> implements AbstractC2667e<Map.Entry<?, ?>, Object> {
        private static final /* synthetic */ EnumC2681b[] $VALUES;
        public static final EnumC2681b KEY;
        public static final EnumC2681b VALUE;

        /* renamed from: c.j.b.b.a0$b$a */
        /* loaded from: classes.dex */
        static class C2682a extends EnumC2681b {
            C2682a(String str, int i) {
                super(str, i, null);
            }

            @Override // p063c.p120j.p184b.p186b.C2679a0.EnumC2681b, p063c.p120j.p184b.p185a.AbstractC2667e
            @NullableDecl
            public Object apply(Map.Entry<?, ?> entry) {
                return entry.getKey();
            }
        }

        /* renamed from: c.j.b.b.a0$b$b */
        /* loaded from: classes.dex */
        static class C2683b extends EnumC2681b {
            C2683b(String str, int i) {
                super(str, i, null);
            }

            @Override // p063c.p120j.p184b.p186b.C2679a0.EnumC2681b, p063c.p120j.p184b.p185a.AbstractC2667e
            @NullableDecl
            public Object apply(Map.Entry<?, ?> entry) {
                return entry.getValue();
            }
        }

        static {
            C2682a c2682a = new C2682a("KEY", 0);
            KEY = c2682a;
            C2683b c2683b = new C2683b("VALUE", 1);
            VALUE = c2683b;
            $VALUES = new EnumC2681b[]{c2682a, c2683b};
        }

        private EnumC2681b(String str, int i) {
            super(str, i);
        }

        /* synthetic */ EnumC2681b(String str, int i, C2782z c2782z) {
            this(str, i);
        }

        public static EnumC2681b valueOf(String str) {
            return (EnumC2681b) Enum.valueOf(EnumC2681b.class, str);
        }

        public static EnumC2681b[] values() {
            return (EnumC2681b[]) $VALUES.clone();
        }

        @Override // p063c.p120j.p184b.p185a.AbstractC2667e
        @CanIgnoreReturnValue
        @NullableDecl
        public abstract /* synthetic */ T apply(@NullableDecl F f);
    }

    /* renamed from: c.j.b.b.a0$c */
    /* loaded from: classes.dex */
    public static abstract class AbstractC2684c<K, V> extends C2756p0.AbstractC2757a<Map.Entry<K, V>> {
        /* renamed from: b */
        abstract Map<K, V> mo17338b();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            mo17338b().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public abstract boolean contains(Object obj);

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return mo17338b().isEmpty();
        }

        @Override // p063c.p120j.p184b.p186b.C2756p0.AbstractC2757a, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection<?> collection) {
            try {
                return super.removeAll((Collection) C2669g.m17393i(collection));
            } catch (UnsupportedOperationException unused) {
                return C2756p0.m17214g(this, collection.iterator());
            }
        }

        @Override // p063c.p120j.p184b.p186b.C2756p0.AbstractC2757a, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection<?> collection) {
            try {
                return super.retainAll((Collection) C2669g.m17393i(collection));
            } catch (UnsupportedOperationException unused) {
                HashSet m17217d = C2756p0.m17217d(collection.size());
                for (Object obj : collection) {
                    if (contains(obj)) {
                        m17217d.add(((Map.Entry) obj).getKey());
                    }
                }
                return mo17338b().keySet().retainAll(m17217d);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return mo17338b().size();
        }
    }

    /* renamed from: c.j.b.b.a0$d */
    /* loaded from: classes.dex */
    public static class C2685d<K, V> extends C2756p0.AbstractC2757a<K> {
        @Weak

        /* renamed from: a */
        final Map<K, V> f12033a;

        public C2685d(Map<K, V> map) {
            this.f12033a = (Map) C2669g.m17393i(map);
        }

        /* renamed from: b */
        public Map<K, V> m17360b() {
            return this.f12033a;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return m17360b().containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return m17360b().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return m17360b().size();
        }
    }

    /* renamed from: c.j.b.b.a0$e */
    /* loaded from: classes.dex */
    public static class C2686e<K, V> extends AbstractCollection<V> {
        @Weak

        /* renamed from: a */
        final Map<K, V> f12034a;

        C2686e(Map<K, V> map) {
            this.f12034a = (Map) C2669g.m17393i(map);
        }

        /* renamed from: b */
        final Map<K, V> m17359b() {
            return this.f12034a;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            m17359b().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(@NullableDecl Object obj) {
            return m17359b().containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return m17359b().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return C2679a0.m17362k(m17359b().entrySet().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            try {
                return super.remove(obj);
            } catch (UnsupportedOperationException unused) {
                for (Map.Entry<K, V> entry : m17359b().entrySet()) {
                    if (C2668f.m17403a(obj, entry.getValue())) {
                        m17359b().remove(entry.getKey());
                        return true;
                    }
                }
                return false;
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            try {
                return super.removeAll((Collection) C2669g.m17393i(collection));
            } catch (UnsupportedOperationException unused) {
                HashSet m17218c = C2756p0.m17218c();
                for (Map.Entry<K, V> entry : m17359b().entrySet()) {
                    if (collection.contains(entry.getValue())) {
                        m17218c.add(entry.getKey());
                    }
                }
                return m17359b().keySet().removeAll(m17218c);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            try {
                return super.retainAll((Collection) C2669g.m17393i(collection));
            } catch (UnsupportedOperationException unused) {
                HashSet m17218c = C2756p0.m17218c();
                for (Map.Entry<K, V> entry : m17359b().entrySet()) {
                    if (collection.contains(entry.getValue())) {
                        m17218c.add(entry.getKey());
                    }
                }
                return m17359b().keySet().retainAll(m17218c);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return m17359b().size();
        }
    }

    /* renamed from: c.j.b.b.a0$f */
    /* loaded from: classes.dex */
    public static abstract class AbstractC2687f<K, V> extends AbstractMap<K, V> {
        @MonotonicNonNullDecl

        /* renamed from: a */
        private transient Set<Map.Entry<K, V>> f12035a;
        @MonotonicNonNullDecl

        /* renamed from: b */
        private transient Collection<V> f12036b;

        /* renamed from: a */
        abstract Set<Map.Entry<K, V>> mo17342a();

        /* renamed from: b */
        Collection<V> m17358b() {
            return new C2686e(this);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<Map.Entry<K, V>> entrySet() {
            Set<Map.Entry<K, V>> set = this.f12035a;
            if (set == null) {
                Set<Map.Entry<K, V>> mo17342a = mo17342a();
                this.f12035a = mo17342a;
                return mo17342a;
            }
            return set;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Collection<V> values() {
            Collection<V> collection = this.f12036b;
            if (collection == null) {
                Collection<V> m17358b = m17358b();
                this.f12036b = m17358b;
                return m17358b;
            }
            return collection;
        }
    }

    /* renamed from: a */
    public static int m17372a(int i) {
        if (i >= 3) {
            return i < 1073741824 ? (int) ((i / 0.75f) + 1.0f) : SubsamplingScaleImageView.TILE_SIZE_AUTO;
        }
        C2723h.m17295b(i, "expectedSize");
        return i + 1;
    }

    /* renamed from: b */
    public static boolean m17371b(Map<?, ?> map, Object obj) {
        if (map == obj) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        return map.entrySet().equals(((Map) obj).entrySet());
    }

    /* renamed from: c */
    public static <K, V> Map.Entry<K, V> m17370c(@NullableDecl K k, @NullableDecl V v) {
        return new C2755p(k, v);
    }

    /* renamed from: d */
    public static <K> AbstractC2667e<Map.Entry<K, ?>, K> m17369d() {
        return EnumC2681b.KEY;
    }

    /* renamed from: e */
    public static <K, V> IdentityHashMap<K, V> m17368e() {
        return new IdentityHashMap<>();
    }

    /* renamed from: f */
    public static boolean m17367f(Map<?, ?> map, Object obj) {
        C2669g.m17393i(map);
        try {
            return map.containsKey(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    /* renamed from: g */
    public static <V> V m17366g(Map<?, V> map, @NullableDecl Object obj) {
        C2669g.m17393i(map);
        try {
            return map.get(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return null;
        }
    }

    /* renamed from: h */
    public static <V> V m17365h(Map<?, V> map, Object obj) {
        C2669g.m17393i(map);
        try {
            return map.remove(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return null;
        }
    }

    /* renamed from: i */
    public static String m17364i(Map<?, ?> map) {
        StringBuilder m17289a = C2725i.m17289a(map.size());
        m17289a.append('{');
        boolean z = true;
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            if (!z) {
                m17289a.append(", ");
            }
            z = false;
            m17289a.append(entry.getKey());
            m17289a.append('=');
            m17289a.append(entry.getValue());
        }
        m17289a.append('}');
        return m17289a.toString();
    }

    /* renamed from: j */
    public static <V> AbstractC2667e<Map.Entry<?, V>, V> m17363j() {
        return EnumC2681b.VALUE;
    }

    /* renamed from: k */
    static <K, V> Iterator<V> m17362k(Iterator<Map.Entry<K, V>> it) {
        return new C2680a(it);
    }
}
