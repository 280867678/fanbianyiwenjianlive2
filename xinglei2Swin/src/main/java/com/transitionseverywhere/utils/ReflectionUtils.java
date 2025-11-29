package com.transitionseverywhere.utils;

import android.text.TextUtils;
import android.util.Log;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class ReflectionUtils {
    private static final Object[] EMPTY_ARRAY = new Object[0];
    private static final Object[] FOUR_OBJECTS_ARRAY = new Object[4];
    private static final Object[] ONE_OBJECT_ARRAY = new Object[1];
    private static final String TAG = "ReflectionUtils";
    private static final Object[] THREE_OBJECTS_ARRAY = new Object[3];
    private static final Object[] TWO_OBJECTS_ARRAY = new Object[2];

    private ReflectionUtils() {
    }

    public static java.lang.Class<?> getClass(java.lang.String r0) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = java.lang.Class.forName(r0);	 Catch:{ ClassNotFoundException -> 0x0005 }
        return r0;
    L_0x0005:
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transitionseverywhere.utils.ReflectionUtils.getClass(java.lang.String):java.lang.Class<?>");
    }

    public static java.lang.reflect.Method getMethod(java.lang.Class<?> r2, java.lang.String r3, java.lang.Class<?>... r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = 0;
        if (r2 == 0) goto L_0x000f;
    L_0x0003:
        r1 = android.text.TextUtils.isEmpty(r3);
        if (r1 == 0) goto L_0x000a;
    L_0x0009:
        goto L_0x000f;
    L_0x000a:
        r2 = r2.getMethod(r3, r4);	 Catch:{ SecurityException -> 0x000f, SecurityException -> 0x000f }
        return r2;
    L_0x000f:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transitionseverywhere.utils.ReflectionUtils.getMethod(java.lang.Class, java.lang.String, java.lang.Class[]):java.lang.reflect.Method");
    }

    public static java.lang.reflect.Method getPrivateMethod(java.lang.Class<?> r2, java.lang.String r3, java.lang.Class<?>... r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = 0;
        if (r2 == 0) goto L_0x0013;
    L_0x0003:
        r1 = android.text.TextUtils.isEmpty(r3);
        if (r1 == 0) goto L_0x000a;
    L_0x0009:
        goto L_0x0013;
    L_0x000a:
        r2 = r2.getDeclaredMethod(r3, r4);	 Catch:{ SecurityException -> 0x0013, SecurityException -> 0x0013 }
        r3 = 1;	 Catch:{ SecurityException -> 0x0013, SecurityException -> 0x0013 }
        r2.setAccessible(r3);	 Catch:{ SecurityException -> 0x0013, SecurityException -> 0x0013 }
        return r2;
    L_0x0013:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transitionseverywhere.utils.ReflectionUtils.getPrivateMethod(java.lang.Class, java.lang.String, java.lang.Class[]):java.lang.reflect.Method");
    }

    public static Object invoke(Object obj, Object obj2, Method method, Object... objArr) {
        if (method == null) {
            return obj2;
        }
        try {
            return method.invoke(obj, objArr);
        } catch (Object obj3) {
            Log.e(TAG, "Exception in invoke", obj3);
            return obj2;
        }
    }

    public static Field getPrivateField(Class<?> cls, String str) {
        if (cls != null) {
            if (!TextUtils.isEmpty(str)) {
                try {
                    cls = cls.getDeclaredField(str);
                    cls.setAccessible(true);
                    return cls;
                } catch (Class<?> cls2) {
                    cls2.printStackTrace();
                } catch (Class<?> cls22) {
                    cls22.printStackTrace();
                }
            }
        }
        return null;
    }

    public static void setFieldValue(Object obj, Field field, Object obj2) {
        if (field != null) {
            try {
                field.set(obj, obj2);
            } catch (Object obj3) {
                Log.e(TAG, "Exception in setFieldValue", obj3);
            }
        }
    }

    public static Object getFieldValue(Object obj, Object obj2, Field field) {
        if (field == null) {
            return obj2;
        }
        try {
            return field.get(obj);
        } catch (Object obj3) {
            Log.e(TAG, "Exception in getFieldValue", obj3);
            return obj2;
        }
    }

    public static Object invoke(Object obj, Object obj2, Method method) {
        return invoke(obj, obj2, method, EMPTY_ARRAY);
    }

    public static Object invoke(Object obj, Object obj2, Method method, Object obj3) {
        Object[] objArr = ONE_OBJECT_ARRAY;
        objArr[0] = obj3;
        obj = invoke(obj, obj2, method, objArr);
        ONE_OBJECT_ARRAY[0] = null;
        return obj;
    }

    public static Object invoke(Object obj, Object obj2, Method method, Object obj3, Object obj4) {
        Object[] objArr = TWO_OBJECTS_ARRAY;
        objArr[0] = obj3;
        objArr[1] = obj4;
        obj = invoke(obj, obj2, method, objArr);
        obj2 = TWO_OBJECTS_ARRAY;
        obj2[0] = null;
        obj2[1] = null;
        return obj;
    }

    public static Object invoke(Object obj, Object obj2, Method method, Object obj3, Object obj4, Object obj5) {
        Object[] objArr = THREE_OBJECTS_ARRAY;
        objArr[0] = obj3;
        objArr[1] = obj4;
        objArr[2] = obj5;
        obj = invoke(obj, obj2, method, objArr);
        obj2 = THREE_OBJECTS_ARRAY;
        obj2[0] = null;
        obj2[1] = null;
        obj2[2] = null;
        return obj;
    }

    public static Object invoke(Object obj, Object obj2, Method method, Object obj3, Object obj4, Object obj5, Object obj6) {
        Object[] objArr = FOUR_OBJECTS_ARRAY;
        objArr[0] = obj3;
        objArr[1] = obj4;
        objArr[2] = obj5;
        objArr[3] = obj6;
        obj = invoke(obj, obj2, method, objArr);
        obj2 = FOUR_OBJECTS_ARRAY;
        obj2[0] = null;
        obj2[1] = null;
        obj2[2] = null;
        obj2[3] = null;
        return obj;
    }
}
