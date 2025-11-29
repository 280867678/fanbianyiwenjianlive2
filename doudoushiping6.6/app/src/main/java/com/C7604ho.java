package com;

import arm.eh;
import arm.gj;
import arm.og;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;

/* compiled from: ۢۢۢۢۖۖۢۖۖۢۢۖۢۖۖۖۢۢۢۖۖۢۢۖۖۢۢۢۢۢ */
/* renamed from: com.ho */
/* loaded from: classes6.dex */
public class C7604ho implements AbstractC2409ac {
    @Override // com.AbstractC2409ac
    /* renamed from: a */
    public <T> eh<T> mo31479a(og ogVar, gj<T> gjVar) {
        Type type = gjVar.f15154b;
        boolean z = type instanceof GenericArrayType;
        if (!z && (!(type instanceof Class) || !((Class) type).isArray())) {
            return null;
        }
        Type genericComponentType = z ? ((GenericArrayType) type).getGenericComponentType() : ((Class) type).getComponentType();
        return new C7605hp(ogVar, ogVar.m43625a(new C5138fl(genericComponentType)), C7692il.m44070c(genericComponentType));
    }
}
