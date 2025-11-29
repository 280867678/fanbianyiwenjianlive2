package com.alipay.p178a.p179a;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.HashSet;
import java.util.Set;
import org.json.alipay.C7055a;

/* renamed from: com.alipay.a.a.k */
/* loaded from: classes.dex */
public final class C1763k implements AbstractC1761i {
    @Override // com.alipay.p178a.p179a.AbstractC1761i
    /* renamed from: a */
    public final Object mo16814a(Object obj, Type type) {
        if (!obj.getClass().equals(C7055a.class)) {
            return null;
        }
        C7055a aVar = (C7055a) obj;
        HashSet hashSet = new HashSet();
        Class cls = type instanceof ParameterizedType ? ((ParameterizedType) type).getActualTypeArguments()[0] : Object.class;
        for (int i = 0; i < aVar.m62a(); i++) {
            hashSet.add(C1757e.m16821a(aVar.m61a(i), cls));
        }
        return hashSet;
    }

    @Override // com.alipay.p178a.p179a.AbstractC1761i, com.alipay.p178a.p179a.AbstractC1762j
    /* renamed from: a */
    public final boolean mo16816a(Class<?> cls) {
        return Set.class.isAssignableFrom(cls);
    }
}
