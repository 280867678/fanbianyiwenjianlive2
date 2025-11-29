package com.alipay.p084a.p085a;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.HashSet;
import java.util.Set;
import org.json.alipay.C6545a;

/* renamed from: com.alipay.a.a.k */
/* loaded from: classes.dex */
public final class C1323k implements AbstractC1321i {
    @Override // com.alipay.p084a.p085a.AbstractC1321i
    /* renamed from: a */
    public final Object mo29301a(Object obj, Type type) {
        if (!obj.getClass().equals(C6545a.class)) {
            return null;
        }
        C6545a aVar = (C6545a) obj;
        HashSet hashSet = new HashSet();
        Class cls = type instanceof ParameterizedType ? ((ParameterizedType) type).getActualTypeArguments()[0] : Object.class;
        for (int i = 0; i < aVar.m603a(); i++) {
            hashSet.add(C1317e.m29308a(aVar.m602a(i), cls));
        }
        return hashSet;
    }

    @Override // com.alipay.p084a.p085a.AbstractC1321i, com.alipay.p084a.p085a.AbstractC1322j
    /* renamed from: a */
    public final boolean mo29303a(Class<?> cls) {
        return Set.class.isAssignableFrom(cls);
    }
}
