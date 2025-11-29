package cn.jpush.android.e;

import java.lang.reflect.Method;

/* loaded from: classes.dex */
public final class k {
    public static Object a(Object obj, String str, Class[] clsArr, Object[] objArr) {
        Exception e;
        if (objArr.length == clsArr.length) {
            Method method = obj.getClass().getMethod(str, clsArr);
            boolean isAccessible = method.isAccessible();
            if (!isAccessible) {
                method.setAccessible(true);
            }
            Object obj2 = null;
            try {
                obj2 = method.invoke(obj, objArr);
                e = null;
            } catch (Exception e2) {
                e = e2;
            }
            if (!isAccessible) {
                method.setAccessible(false);
            }
            if (e == null) {
                return obj2;
            }
            throw e;
        }
        throw new IllegalArgumentException("argClasses' size is not equal to args' size");
    }
}
