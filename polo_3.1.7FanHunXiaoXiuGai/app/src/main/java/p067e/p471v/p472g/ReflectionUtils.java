package p067e.p471v.p472g;

import android.text.TextUtils;
import android.util.Log;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* renamed from: e.v.g.g */
/* loaded from: classes2.dex */
public class ReflectionUtils {

    /* renamed from: a */
    public static final String f20447a = "g";

    /* renamed from: b */
    public static final Object[] f20448b = new Object[0];

    /* renamed from: c */
    public static final Object[] f20449c = new Object[1];

    /* renamed from: d */
    public static final Object[] f20450d = new Object[4];

    /* renamed from: a */
    public static Class<?> m881a(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static Method m880b(Class<?> cls, String str, Class<?>... clsArr) {
        if (cls != null && !TextUtils.isEmpty(str)) {
            try {
                Method declaredMethod = cls.getDeclaredMethod(str, clsArr);
                declaredMethod.setAccessible(true);
                return declaredMethod;
            } catch (NoSuchMethodException | SecurityException unused) {
            }
        }
        return null;
    }

    /* renamed from: a */
    public static Method m888a(Class<?> cls, String str, Class<?>... clsArr) {
        if (cls != null && !TextUtils.isEmpty(str)) {
            try {
                return cls.getMethod(str, clsArr);
            } catch (NoSuchMethodException | SecurityException unused) {
            }
        }
        return null;
    }

    /* renamed from: a */
    public static Object m883a(Object obj, Object obj2, Method method, Object... objArr) {
        if (method == null) {
            return obj2;
        }
        try {
            return method.invoke(obj, objArr);
        } catch (Exception e) {
            Log.e(f20447a, "Exception in invoke", e);
            return obj2;
        }
    }

    /* renamed from: a */
    public static Field m889a(Class<?> cls, String str) {
        if (cls != null && !TextUtils.isEmpty(str)) {
            try {
                Field declaredField = cls.getDeclaredField(str);
                declaredField.setAccessible(true);
                return declaredField;
            } catch (NoSuchFieldException e) {
                e.printStackTrace();
            } catch (SecurityException e2) {
                e2.printStackTrace();
            }
        }
        return null;
    }

    /* renamed from: a */
    public static void m882a(Object obj, Field field, Object obj2) {
        if (field != null) {
            try {
                field.set(obj, obj2);
            } catch (Exception e) {
                Log.e(f20447a, "Exception in setFieldValue", e);
            }
        }
    }

    /* renamed from: a */
    public static Object m887a(Object obj, Object obj2, Field field) {
        if (field == null) {
            return obj2;
        }
        try {
            return field.get(obj);
        } catch (Exception e) {
            Log.e(f20447a, "Exception in getFieldValue", e);
            return obj2;
        }
    }

    /* renamed from: a */
    public static Object m886a(Object obj, Object obj2, Method method) {
        return m883a(obj, obj2, method, f20448b);
    }

    /* renamed from: a */
    public static Object m885a(Object obj, Object obj2, Method method, Object obj3) {
        Object[] objArr = f20449c;
        objArr[0] = obj3;
        Object a = m883a(obj, obj2, method, objArr);
        f20449c[0] = null;
        return a;
    }

    /* renamed from: a */
    public static Object m884a(Object obj, Object obj2, Method method, Object obj3, Object obj4, Object obj5, Object obj6) {
        Object[] objArr = f20450d;
        objArr[0] = obj3;
        objArr[1] = obj4;
        objArr[2] = obj5;
        objArr[3] = obj6;
        Object a = m883a(obj, obj2, method, objArr);
        Object[] objArr2 = f20450d;
        objArr2[0] = null;
        objArr2[1] = null;
        objArr2[2] = null;
        objArr2[3] = null;
        return a;
    }
}
