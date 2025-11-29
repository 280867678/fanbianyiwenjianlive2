package tencent.p703vs;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import tencent.p049at.C0969e;
import tencent.p331js.RxJavaPlugins;
import tencent.p455ns.AbstractC3558a;
import tencent.p455ns.Tuples;
import tencent.p486os.C4211b;
import tencent.p486os.C4214e;
import tencent.p672us.AbstractC5665b;
import tencent.p672us.AbstractC5666c;
import tencent.p672us.AbstractC5667d;
import tencent.p672us.AbstractC5668e;
import tencent.p672us.AbstractC5669f;
import tencent.p672us.AbstractC5670g;
import tencent.p672us.AbstractC5671h;
import tencent.p672us.AbstractC5672i;
import tencent.p672us.AbstractC5673j;
import tencent.p672us.AbstractC5674k;
import tencent.p672us.AbstractC5675l;
import tencent.p672us.AbstractC5676m;
import tencent.p672us.AbstractC5677n;
import tencent.p672us.AbstractC5678o;
import tencent.p672us.AbstractC5679p;
import tencent.p672us.AbstractC5680q;
import tencent.p672us.AbstractC5681r;
import tencent.p672us.AbstractC5682s;
import tencent.p672us.AbstractC5683t;
import tencent.p672us.AbstractC5684u;
import tencent.p672us.AbstractC5685v;
import tencent.p672us.AbstractC5686w;
import tencent.p672us.Functions;
import tencent.p796ys.KClass;

/* renamed from: tencent.vs.d */
/* loaded from: classes.dex */
public final class ClassReference implements KClass<Object>, ClassBasedDeclarationContainer {

    /* renamed from: b */
    public static final Map<Class<? extends AbstractC3558a<?>>, Integer> f22770b;

    /* renamed from: c */
    public static final HashMap<String, String> f22771c;

    /* renamed from: d */
    public static final HashMap<String, String> f22772d;

    /* renamed from: e */
    public static final HashMap<String, String> f22773e;

    /* renamed from: a */
    public final Class<?> f22774a;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Map<Class<? extends AbstractC3558a<?>>, Integer> map;
        List e = C4211b.m5266e(Functions.class, AbstractC5675l.class, AbstractC5679p.class, AbstractC5680q.class, AbstractC5681r.class, AbstractC5682s.class, AbstractC5683t.class, AbstractC5684u.class, AbstractC5685v.class, AbstractC5686w.class, AbstractC5665b.class, AbstractC5666c.class, AbstractC5667d.class, AbstractC5668e.class, AbstractC5669f.class, AbstractC5670g.class, AbstractC5671h.class, AbstractC5672i.class, AbstractC5673j.class, AbstractC5674k.class, AbstractC5676m.class, AbstractC5677n.class, AbstractC5678o.class);
        ArrayList arrayList = new ArrayList(RxJavaPlugins.m7689b(e, 10));
        int i = 0;
        for (Object obj : e) {
            i++;
            if (i >= 0) {
                arrayList.add(new Tuples((Class) obj, Integer.valueOf(i)));
            } else {
                C4211b.m5260k();
                throw null;
            }
        }
        C5964j.m2153e(arrayList, "<this>");
        int size = arrayList.size();
        if (size == 0) {
            map = C4214e.f16602a;
        } else if (size != 1) {
            map = new LinkedHashMap<>(RxJavaPlugins.m7680k(arrayList.size()));
            C4211b.m5258m(arrayList, map);
        } else {
            Tuples fVar = (Tuples) arrayList.get(0);
            C5964j.m2153e(fVar, "pair");
            map = Collections.singletonMap(fVar.m6700c(), fVar.m6699d());
            C5964j.m2154d(map, "singletonMap(pair.first, pair.second)");
        }
        f22770b = map;
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("boolean", "kotlin.Boolean");
        hashMap.put("char", "kotlin.Char");
        hashMap.put("byte", "kotlin.Byte");
        hashMap.put("short", "kotlin.Short");
        hashMap.put("int", "kotlin.Int");
        hashMap.put("float", "kotlin.Float");
        hashMap.put("long", "kotlin.Long");
        hashMap.put("double", "kotlin.Double");
        f22771c = hashMap;
        HashMap<String, String> hashMap2 = new HashMap<>();
        hashMap2.put("java.lang.Boolean", "kotlin.Boolean");
        hashMap2.put("java.lang.Character", "kotlin.Char");
        hashMap2.put("java.lang.Byte", "kotlin.Byte");
        hashMap2.put("java.lang.Short", "kotlin.Short");
        hashMap2.put("java.lang.Integer", "kotlin.Int");
        hashMap2.put("java.lang.Float", "kotlin.Float");
        hashMap2.put("java.lang.Long", "kotlin.Long");
        hashMap2.put("java.lang.Double", "kotlin.Double");
        f22772d = hashMap2;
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
        C5964j.m2154d(values, "primitiveFqNames.values");
        for (String str : values) {
            StringBuilder sb = new StringBuilder();
            sb.append("kotlin.jvm.internal.");
            C5964j.m2154d(str, "kotlinName");
            sb.append(C0969e.m9834r(str, '.', null, 2));
            sb.append("CompanionObject");
            Tuples fVar2 = new Tuples(sb.toString(), C5964j.m2149i(str, ".Companion"));
            hashMap3.put(fVar2.m6700c(), fVar2.m6699d());
        }
        for (Map.Entry<Class<? extends AbstractC3558a<?>>, Integer> entry : f22770b.entrySet()) {
            hashMap3.put(entry.getKey().getName(), C5964j.m2149i("kotlin.Function", Integer.valueOf(entry.getValue().intValue())));
        }
        f22773e = hashMap3;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RxJavaPlugins.m7680k(hashMap3.size()));
        for (Map.Entry entry2 : hashMap3.entrySet()) {
            linkedHashMap.put(entry2.getKey(), C0969e.m9834r((String) entry2.getValue(), '.', null, 2));
        }
    }

    public ClassReference(Class<?> cls) {
        C5964j.m2153e(cls, "jClass");
        this.f22774a = cls;
    }

    @Override // tencent.p703vs.ClassBasedDeclarationContainer
    /* renamed from: a */
    public Class<?> mo2145a() {
        return this.f22774a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof ClassReference) && C5964j.m2157a(RxJavaPlugins.m7685f(this), RxJavaPlugins.m7685f((KClass) obj));
    }

    public int hashCode() {
        return RxJavaPlugins.m7685f(this).hashCode();
    }

    public String toString() {
        return C5964j.m2149i(this.f22774a.toString(), " (Kotlin reflection is not available)");
    }
}
