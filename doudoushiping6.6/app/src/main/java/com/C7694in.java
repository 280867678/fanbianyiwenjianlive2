package com;

import arm.eh;
import arm.gj;
import arm.og;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Collection;

/* compiled from: ۖۢۖۖۖۖۢۖۢۖۢۖۖۖۖۢۖۢۢۖۢۢۖۖۢۖۖۖۢۖ */
/* renamed from: com.in */
/* loaded from: classes6.dex */
public final class C7694in implements AbstractC2409ac {

    /* renamed from: a */
    public final C8087mD f25620a;

    public C7694in(C8087mD mDVar) {
        this.f25620a = mDVar;
    }

    @Override // com.AbstractC2409ac
    /* renamed from: a */
    public <T> eh<T> mo31479a(og ogVar, gj<T> gjVar) {
        Type type = gjVar.f15154b;
        Class<? super T> cls = gjVar.f15153a;
        if (!Collection.class.isAssignableFrom(cls)) {
            return null;
        }
        Type b = C7692il.m44071b(type, cls, Collection.class);
        if (b instanceof WildcardType) {
            b = ((WildcardType) b).getUpperBounds()[0];
        }
        Class cls2 = b instanceof ParameterizedType ? ((ParameterizedType) b).getActualTypeArguments()[0] : Object.class;
        return new C7693im(ogVar, cls2, ogVar.m43625a(new C5138fl(cls2)), this.f25620a.m43469a(gjVar));
    }
}
