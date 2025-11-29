package com.alipay.p056a.p057a;

import com.alipay.p056a.p058b.C2622a;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.TreeSet;
import org.json.alipay.C21190a;

/* renamed from: com.alipay.a.a.b */
/* loaded from: classes2.dex */
public final class C2611b implements AbstractC2618i, AbstractC2619j {
    /* renamed from: a */
    private static Collection<Object> m67199a(Class<?> cls, Type type) {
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

    @Override // com.alipay.p056a.p057a.AbstractC2619j
    /* renamed from: a */
    public final Object mo67192a(Object obj) {
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : (Iterable) obj) {
            arrayList.add(C2615f.m67195b(obj2));
        }
        return arrayList;
    }

    @Override // com.alipay.p056a.p057a.AbstractC2618i
    /* renamed from: a */
    public final Object mo67191a(Object obj, Type type) {
        if (!obj.getClass().equals(C21190a.class)) {
            return null;
        }
        C21190a aVar = (C21190a) obj;
        Collection<Object> a = m67199a(C2622a.m67189a(type), type);
        if (type instanceof ParameterizedType) {
            Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
            for (int i = 0; i < aVar.m2565a(); i++) {
                a.add(C2614e.m67198a(aVar.m2564a(i), type2));
            }
            return a;
        }
        throw new IllegalArgumentException("Does not support the implement for generics.");
    }

    @Override // com.alipay.p056a.p057a.AbstractC2618i, com.alipay.p056a.p057a.AbstractC2619j
    /* renamed from: a */
    public final boolean mo67193a(Class<?> cls) {
        return Collection.class.isAssignableFrom(cls);
    }
}
