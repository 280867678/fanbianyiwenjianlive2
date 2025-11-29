package p426f.p440x.p442c;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p426f.C7477j;
import p426f.C7484o;
import p426f.p427a0.AbstractC7427b;
import p426f.p429c0.C7465q;
import p426f.p430s.C7496b0;
import p426f.p430s.C7498c0;
import p426f.p430s.C7512l;
import p426f.p430s.C7513m;
import p426f.p440x.C7566a;
import p426f.p440x.p441b.AbstractC7567a;
import p426f.p440x.p441b.AbstractC7568b;
import p426f.p440x.p441b.AbstractC7569c;
import p426f.p440x.p441b.AbstractC7570d;
import p426f.p440x.p441b.AbstractC7571e;
import p426f.p440x.p441b.AbstractC7572f;
import p426f.p440x.p441b.AbstractC7573g;
import p426f.p440x.p441b.AbstractC7574h;
import p426f.p440x.p441b.AbstractC7575i;
import p426f.p440x.p441b.AbstractC7576j;
import p426f.p440x.p441b.AbstractC7577k;
import p426f.p440x.p441b.AbstractC7578l;
import p426f.p440x.p441b.AbstractC7579m;
import p426f.p440x.p441b.AbstractC7580n;
import p426f.p440x.p441b.AbstractC7581o;
import p426f.p440x.p441b.AbstractC7582p;
import p426f.p440x.p441b.AbstractC7583q;
import p426f.p440x.p441b.AbstractC7584r;
import p426f.p440x.p441b.AbstractC7585s;
import p426f.p440x.p441b.AbstractC7586t;
import p426f.p440x.p441b.AbstractC7587u;
import p426f.p440x.p441b.AbstractC7588v;
import p426f.p440x.p441b.AbstractC7589w;

/* renamed from: f.x.c.e */
/* loaded from: classes2.dex */
public final class C7595e implements AbstractC7427b<Object>, AbstractC7594d {

    /* renamed from: a */
    private static final Map<Class<?>, Integer> f29945a;

    /* renamed from: b */
    private static final HashMap<String, String> f29946b;

    /* renamed from: c */
    private static final HashMap<String, String> f29947c;

    /* renamed from: d */
    private static final HashMap<String, String> f29948d;

    /* renamed from: e */
    private static final Map<String, String> f29949e;

    /* renamed from: f */
    public static final C7596a f29950f = new C7596a(null);

    /* renamed from: g */
    private final Class<?> f29951g;

    /* renamed from: f.x.c.e$a */
    /* loaded from: classes2.dex */
    public static final class C7596a {
        private C7596a() {
        }

        public /* synthetic */ C7596a(C7598g c7598g) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        List m2097j;
        int m2090q;
        Map<Class<?>, Integer> m2177g;
        int m2184a;
        String m2213t0;
        String m2213t02;
        int i = 0;
        m2097j = C7512l.m2097j(AbstractC7567a.class, AbstractC7578l.class, AbstractC7582p.class, AbstractC7583q.class, AbstractC7584r.class, AbstractC7585s.class, AbstractC7586t.class, AbstractC7587u.class, AbstractC7588v.class, AbstractC7589w.class, AbstractC7568b.class, AbstractC7569c.class, AbstractC7570d.class, AbstractC7571e.class, AbstractC7572f.class, AbstractC7573g.class, AbstractC7574h.class, AbstractC7575i.class, AbstractC7576j.class, AbstractC7577k.class, AbstractC7579m.class, AbstractC7580n.class, AbstractC7581o.class);
        m2090q = C7513m.m2090q(m2097j, 10);
        ArrayList arrayList = new ArrayList(m2090q);
        for (Object obj : m2097j) {
            int i2 = i + 1;
            if (i < 0) {
                C7512l.m2091p();
            }
            arrayList.add(C7484o.m2193a((Class) obj, Integer.valueOf(i)));
            i = i2;
        }
        m2177g = C7498c0.m2177g(arrayList);
        f29945a = m2177g;
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("boolean", "kotlin.Boolean");
        hashMap.put("char", "kotlin.Char");
        hashMap.put("byte", "kotlin.Byte");
        hashMap.put("short", "kotlin.Short");
        hashMap.put("int", "kotlin.Int");
        hashMap.put("float", "kotlin.Float");
        hashMap.put("long", "kotlin.Long");
        hashMap.put("double", "kotlin.Double");
        f29946b = hashMap;
        HashMap<String, String> hashMap2 = new HashMap<>();
        hashMap2.put("java.lang.Boolean", "kotlin.Boolean");
        hashMap2.put("java.lang.Character", "kotlin.Char");
        hashMap2.put("java.lang.Byte", "kotlin.Byte");
        hashMap2.put("java.lang.Short", "kotlin.Short");
        hashMap2.put("java.lang.Integer", "kotlin.Int");
        hashMap2.put("java.lang.Float", "kotlin.Float");
        hashMap2.put("java.lang.Long", "kotlin.Long");
        hashMap2.put("java.lang.Double", "kotlin.Double");
        f29947c = hashMap2;
        HashMap<String, String> hashMap3 = new HashMap<>();
        hashMap3.put("java.lang.Object", "kotlin.Any");
        hashMap3.put("java.lang.String", "kotlin.String");
        hashMap3.put("java.lang.CharSequence", "kotlin.CharSequence");
        hashMap3.put("java.lang.Throwable", "kotlin.Throwable");
        hashMap3.put("java.lang.Cloneable", "kotlin.Cloneable");
        hashMap3.put("java.lang.Number", "kotlin.Number");
        hashMap3.put("java.lang.Comparable", "kotlin.Comparable");
        hashMap3.put("java.lang.Enum", "kotlin.Enum");
        hashMap3.put("java.lang.annotation.Annotation", "kotlin.Annotation");
        hashMap3.put("java.lang.Iterable", "kotlin.collections.Iterable");
        hashMap3.put("java.util.Iterator", "kotlin.collections.Iterator");
        hashMap3.put("java.util.Collection", "kotlin.collections.Collection");
        hashMap3.put("java.util.List", "kotlin.collections.List");
        hashMap3.put("java.util.Set", "kotlin.collections.Set");
        hashMap3.put("java.util.ListIterator", "kotlin.collections.ListIterator");
        hashMap3.put("java.util.Map", "kotlin.collections.Map");
        hashMap3.put("java.util.Map$Entry", "kotlin.collections.Map.Entry");
        hashMap3.put("kotlin.jvm.internal.StringCompanionObject", "kotlin.String.Companion");
        hashMap3.put("kotlin.jvm.internal.EnumCompanionObject", "kotlin.Enum.Companion");
        hashMap3.putAll(hashMap);
        hashMap3.putAll(hashMap2);
        Collection<String> values = hashMap.values();
        C7603l.m1981d(values, "primitiveFqNames.values");
        for (String str : values) {
            StringBuilder sb = new StringBuilder();
            sb.append("kotlin.jvm.internal.");
            C7603l.m1981d(str, "kotlinName");
            m2213t02 = C7465q.m2213t0(str, '.', null, 2, null);
            sb.append(m2213t02);
            sb.append("CompanionObject");
            C7477j m2193a = C7484o.m2193a(sb.toString(), str + ".Companion");
            hashMap3.put(m2193a.m2202c(), m2193a.m2201d());
        }
        for (Map.Entry<Class<?>, Integer> entry : f29945a.entrySet()) {
            int intValue = entry.getValue().intValue();
            hashMap3.put(entry.getKey().getName(), "kotlin.Function" + intValue);
        }
        f29948d = hashMap3;
        m2184a = C7496b0.m2184a(hashMap3.size());
        LinkedHashMap linkedHashMap = new LinkedHashMap(m2184a);
        for (Map.Entry entry2 : hashMap3.entrySet()) {
            Object key = entry2.getKey();
            m2213t0 = C7465q.m2213t0((String) entry2.getValue(), '.', null, 2, null);
            linkedHashMap.put(key, m2213t0);
        }
        f29949e = linkedHashMap;
    }

    public C7595e(Class<?> cls) {
        C7603l.m1980e(cls, "jClass");
        this.f29951g = cls;
    }

    @Override // p426f.p440x.p442c.AbstractC7594d
    /* renamed from: a */
    public Class<?> mo1967a() {
        return this.f29951g;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C7595e) && C7603l.m1984a(C7566a.m2000a(this), C7566a.m2000a((AbstractC7427b) obj));
    }

    public int hashCode() {
        return C7566a.m2000a(this).hashCode();
    }

    public String toString() {
        return mo1967a().toString() + " (Kotlin reflection is not available)";
    }
}
