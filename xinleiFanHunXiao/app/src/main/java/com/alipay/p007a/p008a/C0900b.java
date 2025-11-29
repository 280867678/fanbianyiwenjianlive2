package com.alipay.p007a.p008a;

import com.alipay.p007a.p009b.C0911a;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.TreeSet;
import org.json.alipay.C10222a;

/* renamed from: com.alipay.a.a.b */
/* loaded from: classes.dex */
public final class C0900b implements AbstractC0907i, AbstractC0908j {
    /* renamed from: a */
    private static Collection<Object> m2632a(Class<?> cls, Type type) {
        if (cls == AbstractCollection.class) {
            return new ArrayList();
        }
        if (cls.isAssignableFrom(HashSet.class)) {
            return new HashSet();
        }
        if (cls.isAssignableFrom(LinkedHashSet.class)) {
            return new LinkedHashSet();
        }
        if (cls.isAssignableFrom(TreeSet.class)) {
            return new TreeSet();
        }
        if (cls.isAssignableFrom(ArrayList.class)) {
            return new ArrayList();
        }
        if (cls.isAssignableFrom(EnumSet.class)) {
            return EnumSet.noneOf(type instanceof ParameterizedType ? ((ParameterizedType) type).getActualTypeArguments()[0] : Object.class);
        }
        try {
            return (Collection) cls.newInstance();
        } catch (Exception unused) {
            throw new IllegalArgumentException("create instane error, class " + cls.getName());
        }
    }

    @Override // com.alipay.p007a.p008a.AbstractC0908j
    /* renamed from: a */
    public final Object mo2625a(Object obj) {
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : (Iterable) obj) {
            arrayList.add(C0904f.m2628b(obj2));
        }
        return arrayList;
    }

    @Override // com.alipay.p007a.p008a.AbstractC0907i
    /* renamed from: a */
    public final Object mo2624a(Object obj, Type type) {
        if (!obj.getClass().equals(C10222a.class)) {
            return null;
        }
        C10222a aVar = (C10222a) obj;
        Collection<Object> a = m2632a(C0911a.m2622a(type), type);
        if (type instanceof ParameterizedType) {
            Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
            for (int i = 0; i < aVar.m60a(); i++) {
                a.add(C0903e.m2631a(aVar.m59a(i), type2));
            }
            return a;
        }
        throw new IllegalArgumentException("Does not support the implement for generics.");
    }

    @Override // com.alipay.p007a.p008a.AbstractC0907i, com.alipay.p007a.p008a.AbstractC0908j
    /* renamed from: a */
    public final boolean mo2626a(Class<?> cls) {
        return Collection.class.isAssignableFrom(cls);
    }
}
