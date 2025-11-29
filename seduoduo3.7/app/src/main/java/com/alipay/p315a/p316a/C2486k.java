package com.alipay.p315a.p316a;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.HashSet;
import java.util.Set;
import org.json.alipay.C5369a;

/* renamed from: com.alipay.a.a.k */
/* loaded from: classes.dex */
public final class C2486k implements AbstractC2484i {
    @Override // com.alipay.p315a.p316a.AbstractC2484i
    /* renamed from: a */
    public final Object mo35906a(Object obj, Type type) {
        if (!obj.getClass().equals(C5369a.class)) {
            return null;
        }
        C5369a aVar = (C5369a) obj;
        HashSet hashSet = new HashSet();
        Class cls = type instanceof ParameterizedType ? ((ParameterizedType) type).getActualTypeArguments()[0] : Object.class;
        for (int i = 0; i < aVar.m307a(); i++) {
            hashSet.add(C2480e.m35913a(aVar.m306a(i), cls));
        }
        return hashSet;
    }

    @Override // com.alipay.p315a.p316a.AbstractC2484i, com.alipay.p315a.p316a.AbstractC2485j
    /* renamed from: a */
    public final boolean mo35908a(Class<?> cls) {
        return Set.class.isAssignableFrom(cls);
    }
}
