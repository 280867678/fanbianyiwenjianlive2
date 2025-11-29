package cn.jpush.android.p141ad;

import java.lang.reflect.Method;

/* renamed from: cn.jpush.android.ad.g */
/* loaded from: classes.dex */
public class C1331g {
    /* renamed from: a */
    public static Object m18595a(Class<?> cls, String str, Object[] objArr, Class[] clsArr) {
        m18594a(cls);
        m18592a(clsArr, objArr);
        return cls.getMethod(str, clsArr).invoke(cls, objArr);
    }

    /* renamed from: a */
    public static Object m18593a(Object obj, String str, Class[] clsArr, Object[] objArr) {
        Exception e;
        if ((objArr != null ? objArr.length : 0) == (clsArr != null ? clsArr.length : 0)) {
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

    /* renamed from: a */
    private static void m18594a(Object obj) {
        if (obj == null) {
            throw new Exception("owner can not be null");
        }
    }

    /* renamed from: a */
    private static void m18592a(Class<?>[] clsArr, Object[] objArr) {
        int i = 0;
        int length = objArr != null ? objArr.length : 0;
        if (clsArr != null) {
            i = clsArr.length;
        }
        if (length != i) {
            throw new Exception("argClasses' size is not equal to args' size");
        }
    }
}
