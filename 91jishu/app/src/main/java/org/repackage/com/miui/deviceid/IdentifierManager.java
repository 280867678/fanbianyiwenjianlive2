package org.repackage.com.miui.deviceid;

import android.content.Context;
import android.util.Log;
import java.lang.reflect.Method;

/* loaded from: classes2.dex */
public class IdentifierManager {

    /* renamed from: a */
    private static final String f30861a = "IdentifierManager";

    /* renamed from: b */
    private static Object f30862b;

    /* renamed from: c */
    private static Class<?> f30863c;

    /* renamed from: d */
    private static Method f30864d;

    /* renamed from: e */
    private static Method f30865e;

    /* renamed from: f */
    private static Method f30866f;

    /* renamed from: g */
    private static Method f30867g;

    static {
        try {
            Class<?> cls = Class.forName("com.android.id.impl.IdProviderImpl");
            f30863c = cls;
            f30862b = cls.newInstance();
            f30864d = f30863c.getMethod("getUDID", Context.class);
            f30865e = f30863c.getMethod("getOAID", Context.class);
            f30866f = f30863c.getMethod("getVAID", Context.class);
            f30867g = f30863c.getMethod("getAAID", Context.class);
        } catch (Exception e) {
            Log.e(f30861a, "reflect exception!", e);
        }
    }

    /* renamed from: a */
    public static String m66a(Context context) {
        return m65a(context, f30864d);
    }

    /* renamed from: a */
    private static String m65a(Context context, Method method) {
        Object obj = f30862b;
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
            Log.e(f30861a, "invoke exception!", e);
            return null;
        }
    }

    /* renamed from: a */
    public static boolean m67a() {
        return (f30863c == null || f30862b == null) ? false : true;
    }

    /* renamed from: b */
    public static String m64b(Context context) {
        return m65a(context, f30865e);
    }

    /* renamed from: c */
    public static String m63c(Context context) {
        return m65a(context, f30866f);
    }

    /* renamed from: d */
    public static String m62d(Context context) {
        return m65a(context, f30867g);
    }
}
