package com.p168a.p169a;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* renamed from: com.a.a.m */
/* loaded from: classes.dex */
public class TypeReference<T> {

    /* renamed from: a */
    static ConcurrentMap<Type, Type> f7956a = new ConcurrentHashMap(16, 0.75f, 1);

    /* renamed from: c */
    public static final Type f7957c = new TypeReference<List<String>>() { // from class: com.a.a.m.1
    }.m16823a();

    /* renamed from: b */
    protected final Type f7958b;

    /* JADX INFO: Access modifiers changed from: protected */
    public TypeReference() {
        Type type = ((ParameterizedType) getClass().getGenericSuperclass()).getActualTypeArguments()[0];
        Type type2 = f7956a.get(type);
        if (type2 == null) {
            f7956a.putIfAbsent(type, type);
            type2 = f7956a.get(type);
        }
        this.f7958b = type2;
    }

    /* renamed from: a */
    public Type m16823a() {
        return this.f7958b;
    }
}
