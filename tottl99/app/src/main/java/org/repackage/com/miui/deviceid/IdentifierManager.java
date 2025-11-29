package org.repackage.com.miui.deviceid;

import android.content.Context;
import android.util.Log;
import java.lang.reflect.Method;

/* loaded from: classes2.dex */
public class IdentifierManager {

    /* renamed from: a */
    private static final String f28012a = "IdentifierManager";

    /* renamed from: b */
    private static Object f28013b;

    /* renamed from: c */
    private static Class<?> f28014c;

    /* renamed from: d */
    private static Method f28015d;

    /* renamed from: e */
    private static Method f28016e;

    /* renamed from: f */
    private static Method f28017f;

    /* renamed from: g */
    private static Method f28018g;

    static {
        try {
            Class<?> cls = Class.forName("com.android.id.impl.IdProviderImpl");
            f28014c = cls;
            f28013b = cls.newInstance();
            f28015d = f28014c.getMethod("getUDID", Context.class);
            f28016e = f28014c.getMethod("getOAID", Context.class);
            f28017f = f28014c.getMethod("getVAID", Context.class);
            f28018g = f28014c.getMethod("getAAID", Context.class);
        } catch (Exception e) {
            Log.e(f28012a, "reflect exception!", e);
        }
    }

    /* renamed from: a */
    public static String m32828a(Context context) {
        return m32829a(context, f28015d);
    }

    /* renamed from: a */
    private static String m32829a(Context context, Method method) {
        Object obj = f28013b;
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
            Log.e(f28012a, "invoke exception!", e);
            return null;
        }
    }

    /* renamed from: a */
    public static boolean m32830a() {
        return (f28014c == null || f28013b == null) ? false : true;
    }

    /* renamed from: b */
    public static String m32831b(Context context) {
        return m32829a(context, f28016e);
    }

    /* renamed from: c */
    public static String m32832c(Context context) {
        return m32829a(context, f28017f);
    }

    /* renamed from: d */
    public static String m32833d(Context context) {
        return m32829a(context, f28018g);
    }
}
