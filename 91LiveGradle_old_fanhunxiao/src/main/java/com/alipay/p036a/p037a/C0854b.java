package com.alipay.p036a.p037a;

import com.alipay.p036a.p038b.C0865a;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.TreeSet;
import org.json.alipay.C5023a;

/* renamed from: com.alipay.a.a.b */
public final class C0854b implements AbstractC0861i, AbstractC0862j {
    /* renamed from: a */
    private static Collection<Object> m818a(Class<?> cls, Type type) {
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

    @Override // com.alipay.p036a.p037a.AbstractC0862j
    /* renamed from: a */
    public final Object mo12489a(Object obj) {
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : (Iterable) obj) {
            arrayList.add(C0858f.m831b(obj2));
        }
        return arrayList;
    }

    @Override // com.alipay.p036a.p037a.AbstractC0861i
    /* renamed from: a */
    public final Object mo12490a(Object obj, Type type) {
        if (!obj.getClass().equals(C5023a.class)) {
            return null;
        }
        C5023a aVar = (C5023a) obj;
        Collection<Object> a = m818a(C0865a.m848a(type), type);
        if (type instanceof ParameterizedType) {
            Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
            for (int i = 0; i < aVar.mo58947a(); i++) {
                a.add(C0857e.m828a(aVar.mo58948a(i), type2));
            }
            return a;
        }
        throw new IllegalArgumentException("Does not support the implement for generics.");
    }

    @Override // com.alipay.p036a.p037a.AbstractC0862j, com.alipay.p036a.p037a.AbstractC0861i
    /* renamed from: a */
    public final boolean mo12491a(Class<?> cls) {
        return Collection.class.isAssignableFrom(cls);
    }
}
