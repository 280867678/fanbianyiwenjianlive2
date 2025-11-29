package com.alipay.p084a.p085a;

import com.alipay.p084a.p086b.C1325a;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.TreeSet;
import org.json.alipay.C6545a;

/* renamed from: com.alipay.a.a.b */
/* loaded from: classes.dex */
public final class C1314b implements AbstractC1321i, AbstractC1322j {
    /* renamed from: a */
    private static Collection<Object> m29309a(Class<?> cls, Type type) {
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

    @Override // com.alipay.p084a.p085a.AbstractC1322j
    /* renamed from: a */
    public final Object mo29302a(Object obj) {
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : (Iterable) obj) {
            arrayList.add(C1318f.m29305b(obj2));
        }
        return arrayList;
    }

    @Override // com.alipay.p084a.p085a.AbstractC1321i
    /* renamed from: a */
    public final Object mo29301a(Object obj, Type type) {
        if (!obj.getClass().equals(C6545a.class)) {
            return null;
        }
        C6545a aVar = (C6545a) obj;
        Collection<Object> a = m29309a(C1325a.m29299a(type), type);
        if (type instanceof ParameterizedType) {
            Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
            for (int i = 0; i < aVar.m603a(); i++) {
                a.add(C1317e.m29308a(aVar.m602a(i), type2));
            }
            return a;
        }
        throw new IllegalArgumentException("Does not support the implement for generics.");
    }

    @Override // com.alipay.p084a.p085a.AbstractC1321i, com.alipay.p084a.p085a.AbstractC1322j
    /* renamed from: a */
    public final boolean mo29303a(Class<?> cls) {
        return Collection.class.isAssignableFrom(cls);
    }
}
