package com.alipay.p091a.p092a;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.HashSet;
import java.util.Set;
import org.json.alipay.C7613a;

/* renamed from: com.alipay.a.a.k */
/* loaded from: classes.dex */
public final class C1535k implements AbstractC1533i {
    @Override // com.alipay.p091a.p092a.AbstractC1533i
    /* renamed from: a */
    public final Object mo33145a(Object obj, Type type) {
        if (!obj.getClass().equals(C7613a.class)) {
            return null;
        }
        C7613a aVar = (C7613a) obj;
        HashSet hashSet = new HashSet();
        Class cls = type instanceof ParameterizedType ? ((ParameterizedType) type).getActualTypeArguments()[0] : Object.class;
        for (int i = 0; i < aVar.m603a(); i++) {
            hashSet.add(C1529e.m33152a(aVar.m602a(i), cls));
        }
        return hashSet;
    }

    @Override // com.alipay.p091a.p092a.AbstractC1533i, com.alipay.p091a.p092a.AbstractC1534j
    /* renamed from: a */
    public final boolean mo33147a(Class<?> cls) {
        return Set.class.isAssignableFrom(cls);
    }
}
