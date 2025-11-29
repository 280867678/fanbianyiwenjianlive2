package com;

import arm.di;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.EnumSet;

/* compiled from: ۢۢۢۢۖۖۖۖۖۖۢۖۖۖۖۢۖۖۖۖۢۖۖۢۢۖۖۢۖۢ */
/* renamed from: com.oP */
/* loaded from: classes6.dex */
public class C8582oP implements di<T> {

    /* renamed from: a */
    public final /* synthetic */ Type f27670a;

    public C8582oP(C8087mD mDVar, Type type) {
        this.f27670a = type;
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.util.EnumSet] */
    /* renamed from: a */
    public T m42099a() {
        Type type = this.f27670a;
        if (type instanceof ParameterizedType) {
            Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
            if (type2 instanceof Class) {
                return EnumSet.noneOf((Class) type2);
            }
            StringBuilder a = C7565hQ.m44562a("Invalid EnumSet type: ");
            a.append(this.f27670a.toString());
            throw new C11217pN(a.toString());
        }
        StringBuilder a2 = C7565hQ.m44562a("Invalid EnumSet type: ");
        a2.append(this.f27670a.toString());
        throw new C11217pN(a2.toString());
    }
}
