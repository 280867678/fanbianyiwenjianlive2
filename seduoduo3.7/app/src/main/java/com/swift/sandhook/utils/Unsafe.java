package com.swift.sandhook.utils;

import android.util.Log;
import com.swift.sandhook.HookLog;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* loaded from: classes2.dex */
public final class Unsafe {
    public static final String TAG = "Unsafe";
    public static Method arrayBaseOffsetMethod;
    public static Method arrayIndexScaleMethod;
    public static Method getIntMethod;
    public static Method getLongMethod;
    public static Class objectArrayClass = Object[].class;
    public static volatile boolean supported;
    public static Object unsafe;
    public static Class unsafeClass;

    static {
        try {
            try {
                unsafeClass = Class.forName("sun.misc.Unsafe");
                Field declaredField = unsafeClass.getDeclaredField("theUnsafe");
                declaredField.setAccessible(true);
                unsafe = declaredField.get(null);
            } catch (Exception unused) {
                Field declaredField2 = unsafeClass.getDeclaredField("THE_ONE");
                declaredField2.setAccessible(true);
                unsafe = declaredField2.get(null);
            }
        } catch (Exception unused2) {
            Log.w(TAG, "Unsafe not found o.O");
        }
        if (unsafe != null) {
            try {
                arrayBaseOffsetMethod = unsafeClass.getDeclaredMethod("arrayBaseOffset", Class.class);
                arrayIndexScaleMethod = unsafeClass.getDeclaredMethod("arrayIndexScale", Class.class);
                getIntMethod = unsafeClass.getDeclaredMethod("getInt", Object.class, Long.TYPE);
                getLongMethod = unsafeClass.getDeclaredMethod("getLong", Object.class, Long.TYPE);
                supported = true;
            } catch (Exception unused3) {
            }
        }
    }

    public static int arrayBaseOffset(Class cls) {
        try {
            return ((Integer) arrayBaseOffsetMethod.invoke(unsafe, cls)).intValue();
        } catch (Exception unused) {
            return 0;
        }
    }

    public static int arrayIndexScale(Class cls) {
        try {
            return ((Integer) arrayIndexScaleMethod.invoke(unsafe, cls)).intValue();
        } catch (Exception unused) {
            return 0;
        }
    }

    public static int getInt(Object obj, long j) {
        try {
            return ((Integer) getIntMethod.invoke(unsafe, obj, Long.valueOf(j))).intValue();
        } catch (Exception unused) {
            return 0;
        }
    }

    public static long getLong(Object obj, long j) {
        try {
            return ((Long) getLongMethod.invoke(unsafe, obj, Long.valueOf(j))).longValue();
        } catch (Exception unused) {
            return 0L;
        }
    }

    public static long getObjectAddress(Object obj) {
        try {
            Object[] objArr = {obj};
            if (arrayIndexScale(objectArrayClass) == 8) {
                return getLong(objArr, arrayBaseOffset(objectArrayClass));
            }
            return getInt(objArr, arrayBaseOffset(objectArrayClass)) & 4294967295L;
        } catch (Exception e) {
            HookLog.m8333e("get object address error", e);
            return -1L;
        }
    }

    public static boolean support() {
        return supported;
    }
}
