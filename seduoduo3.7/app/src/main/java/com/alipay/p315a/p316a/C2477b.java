package com.alipay.p315a.p316a;

import com.alipay.p315a.p317b.C2488a;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.TreeSet;
import org.json.alipay.C5369a;

/* renamed from: com.alipay.a.a.b */
/* loaded from: classes.dex */
public final class C2477b implements AbstractC2484i, AbstractC2485j {
    /* renamed from: a */
    public static Collection<Object> m35914a(Class<?> cls, Type type) {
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

    @Override // com.alipay.p315a.p316a.AbstractC2485j
    /* renamed from: a */
    public final Object mo35907a(Object obj) {
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : (Iterable) obj) {
            arrayList.add(C2481f.m35910b(obj2));
        }
        return arrayList;
    }

    @Override // com.alipay.p315a.p316a.AbstractC2484i
    /* renamed from: a */
    public final Object mo35906a(Object obj, Type type) {
        if (!obj.getClass().equals(C5369a.class)) {
            return null;
        }
        C5369a aVar = (C5369a) obj;
        Collection<Object> a = m35914a(C2488a.m35904a(type), type);
        if (type instanceof ParameterizedType) {
            Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
            for (int i = 0; i < aVar.m307a(); i++) {
                a.add(C2480e.m35913a(aVar.m306a(i), type2));
            }
            return a;
        }
        throw new IllegalArgumentException("Does not support the implement for generics.");
    }

    @Override // com.alipay.p315a.p316a.AbstractC2484i, com.alipay.p315a.p316a.AbstractC2485j
    /* renamed from: a */
    public final boolean mo35908a(Class<?> cls) {
        return Collection.class.isAssignableFrom(cls);
    }
}
