package com.alipay.p036a.p037a;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.HashSet;
import java.util.Set;
import org.json.alipay.C5023a;

/* renamed from: com.alipay.a.a.k */
public final class C0863k implements AbstractC0861i {
    @Override // com.alipay.p036a.p037a.AbstractC0861i
    /* renamed from: a */
    public final Object mo12490a(Object obj, Type type) {
        if (!obj.getClass().equals(C5023a.class)) {
            return null;
        }
        C5023a aVar = (C5023a) obj;
        HashSet hashSet = new HashSet();
        Class cls = type instanceof ParameterizedType ? ((ParameterizedType) type).getActualTypeArguments()[0] : Object.class;
        for (int i = 0; i < aVar.mo58947a(); i++) {
            hashSet.add(C0857e.m828a(aVar.mo58948a(i), cls));
        }
        return hashSet;
    }

    @Override // com.alipay.p036a.p037a.AbstractC0861i
    /* renamed from: a */
    public final boolean mo12491a(Class<?> cls) {
        return Set.class.isAssignableFrom(cls);
    }
}
