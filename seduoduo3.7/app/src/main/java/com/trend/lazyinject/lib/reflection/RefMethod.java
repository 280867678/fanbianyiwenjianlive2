package com.trend.lazyinject.lib.reflection;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes2.dex */
public class RefMethod<T> {

    /* renamed from: a */
    public Method f34008a;

    public RefMethod(Class cls, String str, Class... clsArr) {
        try {
            this.f34008a = cls.getDeclaredMethod(str, clsArr);
        } catch (NoSuchMethodException e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public T m7403a(Object obj, Object... objArr) {
        Method method = this.f34008a;
        if (method == null) {
            return null;
        }
        try {
            return (T) method.invoke(obj, objArr);
        } catch (InvocationTargetException e) {
            if (e.getCause() != null) {
                e.getCause().printStackTrace();
            } else {
                e.printStackTrace();
            }
            return null;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }
}
