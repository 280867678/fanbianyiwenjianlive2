package org.repackage.com.miui.deviceid;

import android.content.Context;
import android.util.Log;
import java.lang.reflect.Method;

/* loaded from: classes2.dex */
public class IdentifierManager {

    /* renamed from: a */
    private static final String f31759a = "IdentifierManager";

    /* renamed from: b */
    private static Object f31760b;

    /* renamed from: c */
    private static Class<?> f31761c;

    /* renamed from: d */
    private static Method f31762d;

    /* renamed from: e */
    private static Method f31763e;

    /* renamed from: f */
    private static Method f31764f;

    /* renamed from: g */
    private static Method f31765g;

    static {
        try {
            Class<?> cls = Class.forName("com.android.id.impl.IdProviderImpl");
            f31761c = cls;
            f31760b = cls.newInstance();
            f31762d = f31761c.getMethod("getUDID", Context.class);
            f31763e = f31761c.getMethod("getOAID", Context.class);
            f31764f = f31761c.getMethod("getVAID", Context.class);
            f31765g = f31761c.getMethod("getAAID", Context.class);
        } catch (Exception e) {
            Log.e(f31759a, "reflect exception!", e);
        }
    }

    /* renamed from: a */
    public static String m66a(Context context) {
        return m65a(context, f31762d);
    }

    /* renamed from: a */
    private static String m65a(Context context, Method method) {
        Object obj = f31760b;
        if (obj == null || method == null) {
            return null;
        }
        try {
            Object invoke = method.invoke(obj, context);
            if (invoke == null) {
                return null;
            }
            return (String) invoke;
        } catch (Exception e) {
            Log.e(f31759a, "invoke exception!", e);
            return null;
        }
    }

    /* renamed from: a */
    public static boolean m67a() {
        return (f31761c == null || f31760b == null) ? false : true;
    }

    /* renamed from: b */
    public static String m64b(Context context) {
        return m65a(context, f31763e);
    }

    /* renamed from: c */
    public static String m63c(Context context) {
        return m65a(context, f31764f);
    }

    /* renamed from: d */
    public static String m62d(Context context) {
        return m65a(context, f31765g);
    }
}
