package com.google.android.exoplayer2.util;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.google.android.exoplayer2.util.mw */
/* loaded from: classes5.dex */
public final class C1655mw implements AbstractC1656mx<Object>, AbstractC1619lw {
    public static final HashMap<String, String> OooO0o;
    public static final Map<Class<? extends AbstractC1545js<?>>, Integer> OooO0o0;
    public static final HashMap<String, String> OooO0oO;
    public static final HashMap<String, String> OooO0oo;
    public final Class<?> OooO0Oo;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        int i = 0;
        List OooO0oO2 = C1546jt.OooO0oO(AbstractC1618lv.class, AbstractC2015wv.class, AbstractC1227aw.class, AbstractC1264bw.class, AbstractC1301cw.class, AbstractC1337dw.class, AbstractC1374ew.class, AbstractC1409fw.class, AbstractC1444gw.class, AbstractC1478hw.class, AbstractC1654mv.class, AbstractC1690nv.class, AbstractC1727ov.class, AbstractC1763pv.class, AbstractC1798qv.class, AbstractC1834rv.class, AbstractC1871sv.class, AbstractC1906tv.class, AbstractC1942uv.class, AbstractC1979vv.class, AbstractC2052xv.class, AbstractC2089yv.class, AbstractC2125zv.class);
        ArrayList arrayList = new ArrayList(C1581kt.OooOO0O(OooO0oO2, 10));
        for (Object obj : OooO0oO2) {
            i++;
            if (i >= 0) {
                arrayList.add(C1976vs.OooO00o((Class) obj, Integer.valueOf(i)));
            } else {
                C1546jt.OooOO0();
                throw null;
            }
        }
        OooO0o0 = C1225au.OooO(arrayList);
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("boolean", "kotlin.Boolean");
        hashMap.put("char", "kotlin.Char");
        hashMap.put("byte", "kotlin.Byte");
        hashMap.put("short", "kotlin.Short");
        hashMap.put("int", "kotlin.Int");
        hashMap.put("float", "kotlin.Float");
        hashMap.put("long", "kotlin.Long");
        hashMap.put("double", "kotlin.Double");
        OooO0o = hashMap;
        HashMap<String, String> hashMap2 = new HashMap<>();
        hashMap2.put("java.lang.Boolean", "kotlin.Boolean");
        hashMap2.put("java.lang.Character", "kotlin.Char");
        hashMap2.put("java.lang.Byte", "kotlin.Byte");
        hashMap2.put("java.lang.Short", "kotlin.Short");
        hashMap2.put("java.lang.Integer", "kotlin.Int");
        hashMap2.put("java.lang.Float", "kotlin.Float");
        hashMap2.put("java.lang.Long", "kotlin.Long");
        hashMap2.put("java.lang.Double", "kotlin.Double");
        OooO0oO = hashMap2;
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
        hashMap3.putAll(OooO0o);
        hashMap3.putAll(OooO0oO);
        Collection<String> values = OooO0o.values();
        C1907tw.OooO0Oo(values, "primitiveFqNames.values");
        for (String str : values) {
            StringBuilder sb = new StringBuilder();
            sb.append("kotlin.jvm.internal.");
            C1907tw.OooO0Oo(str, "kotlinName");
            sb.append(C1801qy.OoooOo0(str, '.', null, 2, null));
            sb.append("CompanionObject");
            String sb2 = sb.toString();
            C1795qs OooO00o = C1976vs.OooO00o(sb2, str + ".Companion");
            hashMap3.put(OooO00o.OooO0OO(), OooO00o.OooO0Oo());
        }
        for (Map.Entry<Class<? extends AbstractC1545js<?>>, Integer> entry : OooO0o0.entrySet()) {
            int intValue = entry.getValue().intValue();
            String name = entry.getKey().getName();
            hashMap3.put(name, "kotlin.Function" + intValue);
        }
        OooO0oo = hashMap3;
        LinkedHashMap linkedHashMap = new LinkedHashMap(C2123zt.OooO00o(hashMap3.size()));
        for (Map.Entry entry2 : hashMap3.entrySet()) {
            linkedHashMap.put(entry2.getKey(), C1801qy.OoooOo0((String) entry2.getValue(), '.', null, 2, null));
        }
    }

    public C1655mw(Class<?> cls) {
        C1907tw.OooO0o0(cls, "jClass");
        this.OooO0Oo = cls;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1619lw
    public Class<?> OooO00o() {
        return this.OooO0Oo;
    }

    public final Void OooO0O0() {
        throw new C1583kv();
    }

    public boolean equals(Object obj) {
        return (obj instanceof C1655mw) && C1907tw.OooO00o(C1548jv.OooO0O0(this), C1548jv.OooO0O0((AbstractC1656mx) obj));
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1585kx
    public List<Annotation> getAnnotations() {
        OooO0O0();
        throw null;
    }

    public int hashCode() {
        return C1548jv.OooO0O0(this).hashCode();
    }

    public String toString() {
        return OooO00o().toString() + " (Kotlin reflection is not available)";
    }
}
