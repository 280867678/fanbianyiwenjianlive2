package com;

import arm.di;
import arm.gj;
import arm.pg;
import java.lang.reflect.Constructor;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.EnumSet;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;

/* compiled from: ۖۖۢۖۖۢۖۖۢۖۢۖۢۖۖۖۢۖۖۖۢۖۖۢۖۖۖۢۖۢ */
/* renamed from: com.mD */
/* loaded from: classes6.dex */
public final class C8087mD {

    /* renamed from: a */
    public final Map<Type, pg<?>> f26300a;

    /* renamed from: b */
    public final AbstractC3959cZ f26301b = AbstractC3959cZ.f11637a;

    public C8087mD(Map<Type, pg<?>> map) {
        this.f26300a = map;
    }

    /* renamed from: a */
    public <T> di<T> m43469a(gj<T> gjVar) {
        C8559nt ntVar;
        Type type = gjVar.f15154b;
        Class<? super T> cls = gjVar.f15153a;
        AbstractC8046lP lPVar = this.f26300a.get(type);
        if (lPVar != null) {
            return new C8085mB(this, lPVar, type);
        }
        AbstractC8046lP lPVar2 = this.f26300a.get(cls);
        if (lPVar2 != null) {
            return new C8086mC(this, lPVar2, type);
        }
        di<T> diVar = null;
        try {
            Constructor<? super T> declaredConstructor = cls.getDeclaredConstructor(new Class[0]);
            if (!declaredConstructor.isAccessible()) {
                this.f26301b.mo55340a(declaredConstructor);
            }
            ntVar = new C8559nt(this, declaredConstructor);
        } catch (NoSuchMethodException unused) {
            ntVar = null;
        }
        if (ntVar != null) {
            return ntVar;
        }
        if (Collection.class.isAssignableFrom(cls)) {
            diVar = SortedSet.class.isAssignableFrom(cls) ? new C8593oa(this) : EnumSet.class.isAssignableFrom(cls) ? new C8582oP(this, type) : Set.class.isAssignableFrom(cls) ? new C11218pO(this) : Queue.class.isAssignableFrom(cls) ? new C11373qF(this) : new C11465rs(this);
        } else if (Map.class.isAssignableFrom(cls)) {
            if (ConcurrentNavigableMap.class.isAssignableFrom(cls)) {
                diVar = new C11444rX(this);
            } else if (ConcurrentMap.class.isAssignableFrom(cls)) {
                diVar = new C7657iW(this);
            } else if (SortedMap.class.isAssignableFrom(cls)) {
                diVar = new C7713jF(this);
            } else {
                if (type instanceof ParameterizedType) {
                    Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
                    if (type2 != null) {
                        Type a = C7692il.m44077a(type2);
                        Class<?> c = C7692il.m44070c(a);
                        a.hashCode();
                        if (!String.class.isAssignableFrom(c)) {
                            diVar = new C8023kt(this);
                        }
                    } else {
                        throw null;
                    }
                }
                diVar = new C8057la(this);
            }
        }
        return diVar != null ? diVar : new C8047lQ(this, cls, type);
    }

    public String toString() {
        return this.f26300a.toString();
    }
}
