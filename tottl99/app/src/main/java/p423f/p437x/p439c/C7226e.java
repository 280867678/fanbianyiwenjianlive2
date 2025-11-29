package p423f.p437x.p439c;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p423f.C7108j;
import p423f.C7115o;
import p423f.p424a0.AbstractC7058b;
import p423f.p426c0.C7096q;
import p423f.p427s.C7127b0;
import p423f.p427s.C7129c0;
import p423f.p427s.C7143l;
import p423f.p427s.C7144m;
import p423f.p437x.C7197a;
import p423f.p437x.p438b.AbstractC7198a;
import p423f.p437x.p438b.AbstractC7199b;
import p423f.p437x.p438b.AbstractC7200c;
import p423f.p437x.p438b.AbstractC7201d;
import p423f.p437x.p438b.AbstractC7202e;
import p423f.p437x.p438b.AbstractC7203f;
import p423f.p437x.p438b.AbstractC7204g;
import p423f.p437x.p438b.AbstractC7205h;
import p423f.p437x.p438b.AbstractC7206i;
import p423f.p437x.p438b.AbstractC7207j;
import p423f.p437x.p438b.AbstractC7208k;
import p423f.p437x.p438b.AbstractC7209l;
import p423f.p437x.p438b.AbstractC7210m;
import p423f.p437x.p438b.AbstractC7211n;
import p423f.p437x.p438b.AbstractC7212o;
import p423f.p437x.p438b.AbstractC7213p;
import p423f.p437x.p438b.AbstractC7214q;
import p423f.p437x.p438b.AbstractC7215r;
import p423f.p437x.p438b.AbstractC7216s;
import p423f.p437x.p438b.AbstractC7217t;
import p423f.p437x.p438b.AbstractC7218u;
import p423f.p437x.p438b.AbstractC7219v;
import p423f.p437x.p438b.AbstractC7220w;

/* renamed from: f.x.c.e */
/* loaded from: classes2.dex */
public final class C7226e implements AbstractC7058b<Object>, AbstractC7225d {

    /* renamed from: a */
    private static final Map<Class<?>, Integer> f26338a;

    /* renamed from: b */
    private static final HashMap<String, String> f26339b;

    /* renamed from: c */
    private static final HashMap<String, String> f26340c;

    /* renamed from: d */
    private static final HashMap<String, String> f26341d;

    /* renamed from: e */
    private static final Map<String, String> f26342e;

    /* renamed from: f */
    public static final C7227a f26343f = new C7227a(null);

    /* renamed from: g */
    private final Class<?> f26344g;

    /* renamed from: f.x.c.e$a */
    /* loaded from: classes2.dex */
    public static final class C7227a {
        private C7227a() {
        }

        public /* synthetic */ C7227a(C7229g c7229g) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        List m30488i;
        int m30495p;
        Map<Class<?>, Integer> m30413g;
        int m30406a;
        String m30371q0;
        String m30371q02;
        int i = 0;
        m30488i = C7143l.m30488i(AbstractC7198a.class, AbstractC7209l.class, AbstractC7213p.class, AbstractC7214q.class, AbstractC7215r.class, AbstractC7216s.class, AbstractC7217t.class, AbstractC7218u.class, AbstractC7219v.class, AbstractC7220w.class, AbstractC7199b.class, AbstractC7200c.class, AbstractC7201d.class, AbstractC7202e.class, AbstractC7203f.class, AbstractC7204g.class, AbstractC7205h.class, AbstractC7206i.class, AbstractC7207j.class, AbstractC7208k.class, AbstractC7210m.class, AbstractC7211n.class, AbstractC7212o.class);
        m30495p = C7144m.m30495p(m30488i, 10);
        ArrayList arrayList = new ArrayList(m30495p);
        for (Object obj : m30488i) {
            int i2 = i + 1;
            if (i < 0) {
                C7143l.m30494o();
            }
            arrayList.add(C7115o.m30394a((Class) obj, Integer.valueOf(i)));
            i = i2;
        }
        m30413g = C7129c0.m30413g(arrayList);
        f26338a = m30413g;
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("boolean", "kotlin.Boolean");
        hashMap.put("char", "kotlin.Char");
        hashMap.put("byte", "kotlin.Byte");
        hashMap.put("short", "kotlin.Short");
        hashMap.put("int", "kotlin.Int");
        hashMap.put("float", "kotlin.Float");
        hashMap.put("long", "kotlin.Long");
        hashMap.put("double", "kotlin.Double");
        f26339b = hashMap;
        HashMap<String, String> hashMap2 = new HashMap<>();
        hashMap2.put("java.lang.Boolean", "kotlin.Boolean");
        hashMap2.put("java.lang.Character", "kotlin.Char");
        hashMap2.put("java.lang.Byte", "kotlin.Byte");
        hashMap2.put("java.lang.Short", "kotlin.Short");
        hashMap2.put("java.lang.Integer", "kotlin.Int");
        hashMap2.put("java.lang.Float", "kotlin.Float");
        hashMap2.put("java.lang.Long", "kotlin.Long");
        hashMap2.put("java.lang.Double", "kotlin.Double");
        f26340c = hashMap2;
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
        C7234l.m30616d(values, "primitiveFqNames.values");
        for (String str : values) {
            StringBuilder sb = new StringBuilder();
            sb.append("kotlin.jvm.internal.");
            C7234l.m30616d(str, "kotlinName");
            m30371q02 = C7096q.m30371q0(str, '.', null, 2, null);
            sb.append(m30371q02);
            sb.append("CompanionObject");
            C7108j m30394a = C7115o.m30394a(sb.toString(), str + ".Companion");
            hashMap3.put(m30394a.mo24823c(), m30394a.mo24824d());
        }
        for (Map.Entry<Class<?>, Integer> entry : f26338a.entrySet()) {
            int intValue = entry.getValue().intValue();
            hashMap3.put(entry.getKey().getName(), "kotlin.Function" + intValue);
        }
        f26341d = hashMap3;
        m30406a = C7127b0.m30406a(hashMap3.size());
        LinkedHashMap linkedHashMap = new LinkedHashMap(m30406a);
        for (Map.Entry entry2 : hashMap3.entrySet()) {
            Object key = entry2.getKey();
            m30371q0 = C7096q.m30371q0((String) entry2.getValue(), '.', null, 2, null);
            linkedHashMap.put(key, m30371q0);
        }
        f26342e = linkedHashMap;
    }

    public C7226e(Class<?> cls) {
        C7234l.m30617e(cls, "jClass");
        this.f26344g = cls;
    }

    @Override // p423f.p437x.p439c.AbstractC7225d
    /* renamed from: a */
    public Class<?> mo25020a() {
        return this.f26344g;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C7226e) && C7234l.m30613a(C7197a.m30592a(this), C7197a.m30592a((AbstractC7058b) obj));
    }

    public int hashCode() {
        return C7197a.m30592a(this).hashCode();
    }

    public String toString() {
        return mo25020a().toString() + " (Kotlin reflection is not available)";
    }
}
