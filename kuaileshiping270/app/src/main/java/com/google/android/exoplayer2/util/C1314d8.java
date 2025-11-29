package com.google.android.exoplayer2.util;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

@RestrictTo({RestrictTo.Scope.LIBRARY})
/* renamed from: com.google.android.exoplayer2.util.d8 */
/* loaded from: classes6.dex */
public class C1314d8 {
    public static Object OooO00o(@NonNull Class<?> cls, @Nullable Object... objArr) {
        Constructor<?>[] constructors;
        if (objArr == null) {
            try {
                objArr = new Object[]{null};
            } catch (Exception e) {
                C1387f8.OooO0o0().OooO0OO("Reflect \"%s\" getInstance Exception: %s", cls, e);
            }
        }
        C1387f8.OooO0o0().OooO0oO("Reflect to create object \"%s\" with %s constructor params", cls.getSimpleName(), Integer.valueOf(objArr.length));
        if (objArr.length == 0) {
            return cls.newInstance();
        }
        for (Constructor<?> constructor : cls.getConstructors()) {
            if (OooO0OO(constructor.getParameterTypes(), objArr)) {
                return constructor.newInstance(objArr);
            }
        }
        C1387f8.OooO0o0().OooO0OO("Reflect \"%s\" getInstance no match and return \"null\"", cls);
        return null;
    }

    public static Object OooO0O0(Object obj, String str, @Nullable Object[] objArr) throws Exception {
        Method[] declaredMethods;
        C1387f8.OooO0o0().OooO0oO("Reflect to invoke method \"%s\"", str);
        if (objArr == null || objArr.length == 0) {
            Method declaredMethod = obj.getClass().getDeclaredMethod(str, new Class[0]);
            declaredMethod.setAccessible(true);
            return declaredMethod.invoke(obj, new Object[0]);
        }
        for (Method method : obj.getClass().getDeclaredMethods()) {
            if (method.getName().equals(str) && OooO0OO(method.getParameterTypes(), objArr)) {
                method.setAccessible(true);
                return method.invoke(obj, objArr);
            }
        }
        throw new Exception("Reflect invokeMethod no match");
    }

    public static boolean OooO0OO(@NonNull Class<?>[] clsArr, @NonNull Object[] objArr) {
        boolean z;
        if (clsArr.length != objArr.length) {
            return false;
        }
        int i = 0;
        while (true) {
            boolean z2 = true;
            if (i >= clsArr.length) {
                return true;
            }
            Class<?> cls = clsArr[i];
            Class<?> cls2 = objArr[i] != null ? objArr[i].getClass() : null;
            if (cls2 == null) {
                z = !cls.isPrimitive();
            } else {
                if (!(cls == cls2 || cls.isAssignableFrom(cls2) || OooO0Oo(cls) == OooO0Oo(cls2))) {
                    z2 = false;
                }
                z = z2;
            }
            if (!z) {
                return false;
            }
            i++;
        }
    }

    public static Class<?> OooO0Oo(Class<?> cls) {
        if (cls == Byte.class) {
            return Byte.TYPE;
        }
        if (cls == Short.class) {
            return Short.TYPE;
        }
        if (cls == Integer.class) {
            return Integer.TYPE;
        }
        if (cls == Long.class) {
            return Long.TYPE;
        }
        if (cls == Float.class) {
            return Float.TYPE;
        }
        if (cls == Double.class) {
            return Double.TYPE;
        }
        if (cls == Character.class) {
            return Character.TYPE;
        }
        return cls == Boolean.class ? Boolean.TYPE : cls;
    }
}
