package p421f.p435x.p437c;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p421f.C7135j;
import p421f.C7142o;
import p421f.p422a0.AbstractC7085b;
import p421f.p424c0.C7123q;
import p421f.p425s.C7154b0;
import p421f.p425s.C7156c0;
import p421f.p425s.C7170l;
import p421f.p425s.C7171m;
import p421f.p435x.C7224a;
import p421f.p435x.p436b.AbstractC7225a;
import p421f.p435x.p436b.AbstractC7226b;
import p421f.p435x.p436b.AbstractC7227c;
import p421f.p435x.p436b.AbstractC7228d;
import p421f.p435x.p436b.AbstractC7229e;
import p421f.p435x.p436b.AbstractC7230f;
import p421f.p435x.p436b.AbstractC7231g;
import p421f.p435x.p436b.AbstractC7232h;
import p421f.p435x.p436b.AbstractC7233i;
import p421f.p435x.p436b.AbstractC7234j;
import p421f.p435x.p436b.AbstractC7235k;
import p421f.p435x.p436b.AbstractC7236l;
import p421f.p435x.p436b.AbstractC7237m;
import p421f.p435x.p436b.AbstractC7238n;
import p421f.p435x.p436b.AbstractC7239o;
import p421f.p435x.p436b.AbstractC7240p;
import p421f.p435x.p436b.AbstractC7241q;
import p421f.p435x.p436b.AbstractC7242r;
import p421f.p435x.p436b.AbstractC7243s;
import p421f.p435x.p436b.AbstractC7244t;
import p421f.p435x.p436b.AbstractC7245u;
import p421f.p435x.p436b.AbstractC7246v;
import p421f.p435x.p436b.AbstractC7247w;

/* renamed from: f.x.c.e */
/* loaded from: classes2.dex */
public final class C7253e implements AbstractC7085b<Object>, AbstractC7252d {

    /* renamed from: a */
    private static final Map<Class<?>, Integer> f29187a;

    /* renamed from: b */
    private static final HashMap<String, String> f29188b;

    /* renamed from: c */
    private static final HashMap<String, String> f29189c;

    /* renamed from: d */
    private static final HashMap<String, String> f29190d;

    /* renamed from: e */
    private static final Map<String, String> f29191e;

    /* renamed from: f */
    public static final C7254a f29192f = new C7254a(null);

    /* renamed from: g */
    private final Class<?> f29193g;

    /* renamed from: f.x.c.e$a */
    /* loaded from: classes2.dex */
    public static final class C7254a {
        private C7254a() {
        }

        public /* synthetic */ C7254a(C7256g c7256g) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        List m1978i;
        int m1971p;
        Map<Class<?>, Integer> m2053g;
        int m2060a;
        String m2089q0;
        String m2089q02;
        int i = 0;
        m1978i = C7170l.m1978i(AbstractC7225a.class, AbstractC7236l.class, AbstractC7240p.class, AbstractC7241q.class, AbstractC7242r.class, AbstractC7243s.class, AbstractC7244t.class, AbstractC7245u.class, AbstractC7246v.class, AbstractC7247w.class, AbstractC7226b.class, AbstractC7227c.class, AbstractC7228d.class, AbstractC7229e.class, AbstractC7230f.class, AbstractC7231g.class, AbstractC7232h.class, AbstractC7233i.class, AbstractC7234j.class, AbstractC7235k.class, AbstractC7237m.class, AbstractC7238n.class, AbstractC7239o.class);
        m1971p = C7171m.m1971p(m1978i, 10);
        ArrayList arrayList = new ArrayList(m1971p);
        for (Object obj : m1978i) {
            int i2 = i + 1;
            if (i < 0) {
                C7170l.m1972o();
            }
            arrayList.add(C7142o.m2069a((Class) obj, Integer.valueOf(i)));
            i = i2;
        }
        m2053g = C7156c0.m2053g(arrayList);
        f29187a = m2053g;
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("boolean", "kotlin.Boolean");
        hashMap.put("char", "kotlin.Char");
        hashMap.put("byte", "kotlin.Byte");
        hashMap.put("short", "kotlin.Short");
        hashMap.put("int", "kotlin.Int");
        hashMap.put("float", "kotlin.Float");
        hashMap.put("long", "kotlin.Long");
        hashMap.put("double", "kotlin.Double");
        f29188b = hashMap;
        HashMap<String, String> hashMap2 = new HashMap<>();
        hashMap2.put("java.lang.Boolean", "kotlin.Boolean");
        hashMap2.put("java.lang.Character", "kotlin.Char");
        hashMap2.put("java.lang.Byte", "kotlin.Byte");
        hashMap2.put("java.lang.Short", "kotlin.Short");
        hashMap2.put("java.lang.Integer", "kotlin.Int");
        hashMap2.put("java.lang.Float", "kotlin.Float");
        hashMap2.put("java.lang.Long", "kotlin.Long");
        hashMap2.put("java.lang.Double", "kotlin.Double");
        f29189c = hashMap2;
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
        C7261l.m1864d(values, "primitiveFqNames.values");
        for (String str : values) {
            StringBuilder sb = new StringBuilder();
            sb.append("kotlin.jvm.internal.");
            C7261l.m1864d(str, "kotlinName");
            m2089q02 = C7123q.m2089q0(str, '.', null, 2, null);
            sb.append(m2089q02);
            sb.append("CompanionObject");
            C7135j m2069a = C7142o.m2069a(sb.toString(), str + ".Companion");
            hashMap3.put(m2069a.m2078c(), m2069a.m2077d());
        }
        for (Map.Entry<Class<?>, Integer> entry : f29187a.entrySet()) {
            int intValue = entry.getValue().intValue();
            hashMap3.put(entry.getKey().getName(), "kotlin.Function" + intValue);
        }
        f29190d = hashMap3;
        m2060a = C7154b0.m2060a(hashMap3.size());
        LinkedHashMap linkedHashMap = new LinkedHashMap(m2060a);
        for (Map.Entry entry2 : hashMap3.entrySet()) {
            Object key = entry2.getKey();
            m2089q0 = C7123q.m2089q0((String) entry2.getValue(), '.', null, 2, null);
            linkedHashMap.put(key, m2089q0);
        }
        f29191e = linkedHashMap;
    }

    public C7253e(Class<?> cls) {
        C7261l.m1863e(cls, "jClass");
        this.f29193g = cls;
    }

    @Override // p421f.p435x.p437c.AbstractC7252d
    /* renamed from: a */
    public Class<?> mo1850a() {
        return this.f29193g;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C7253e) && C7261l.m1867a(C7224a.m1883a(this), C7224a.m1883a((AbstractC7085b) obj));
    }

    public int hashCode() {
        return C7224a.m1883a(this).hashCode();
    }

    public String toString() {
        return mo1850a().toString() + " (Kotlin reflection is not available)";
    }
}
