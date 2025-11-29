package com;

import arm.eh;
import arm.gj;
import arm.og;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Map;
import java.util.Properties;

/* compiled from: ۢۖۖۢۖۖۖۖۢۢۢۢۖۖۢۖۢۖۢۢۖۢۢۢۖۖۖۢۢۢ */
/* renamed from: com.lS */
/* loaded from: classes6.dex */
public final class C8049lS implements AbstractC2409ac {

    /* renamed from: a */
    public final C8087mD f26191a;

    /* renamed from: b */
    public final boolean f26192b;

    public C8049lS(C8087mD mDVar, boolean z) {
        this.f26191a = mDVar;
        this.f26192b = z;
    }

    @Override // com.AbstractC2409ac
    /* renamed from: a */
    public <T> eh<T> mo31479a(og ogVar, gj<T> gjVar) {
        Type[] typeArr;
        Type type = gjVar.f15154b;
        if (!Map.class.isAssignableFrom(gjVar.f15153a)) {
            return null;
        }
        Class<?> c = C7692il.m44070c(type);
        if (type == Properties.class) {
            typeArr = new Type[]{String.class, String.class};
        } else {
            Type b = C7692il.m44071b(type, c, Map.class);
            typeArr = b instanceof ParameterizedType ? ((ParameterizedType) b).getActualTypeArguments() : new Type[]{Object.class, Object.class};
        }
        Type type2 = typeArr[0];
        return new C8048lR(this, ogVar, typeArr[0], (type2 == Boolean.TYPE || type2 == Boolean.class) ? C11478sE.f39263f : ogVar.m43625a(new C5138fl(type2)), typeArr[1], ogVar.m43625a(new C5138fl(typeArr[1])), this.f26191a.m43469a(gjVar));
    }
}
