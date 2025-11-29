package org.repackage.com.meizu.flyme.openidsdk;

import android.content.Context;
import android.util.Log;
import java.lang.reflect.Method;

/* loaded from: classes2.dex */
public class OpenIdHelper {

    /* renamed from: a */
    private static final String f30840a = "OpenIdHelper";

    /* renamed from: b */
    private static Method f30841b;

    /* renamed from: a */
    public static String m88a(Context context) {
        C7827b m78a = C7827b.m78a();
        return m78a.m76a(context.getApplicationContext(), m78a.f30849a);
    }

    /* renamed from: a */
    public static void m87a(boolean z) {
        C7827b.m78a();
        C7827b.m71a(z);
    }

    /* renamed from: a */
    public static final boolean m89a() {
        Context context = null;
        try {
            if (f30841b == null) {
                Method method = Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]);
                f30841b = method;
                method.setAccessible(true);
            }
            context = (Context) f30841b.invoke(null, new Object[0]);
        } catch (Exception e) {
            Log.e(f30840a, "ActivityThread:currentApplication --> " + e.toString());
        }
        if (context == null) {
            return false;
        }
        return C7827b.m78a().m75a(context, false);
    }

    /* renamed from: b */
    public static String m86b(Context context) {
        C7827b m78a = C7827b.m78a();
        return m78a.m76a(context.getApplicationContext(), m78a.f30850b);
    }

    /* renamed from: c */
    public static String m85c(Context context) {
        C7827b m78a = C7827b.m78a();
        return m78a.m76a(context.getApplicationContext(), m78a.f30852d);
    }

    /* renamed from: d */
    public static String m84d(Context context) {
        C7827b m78a = C7827b.m78a();
        return m78a.m76a(context.getApplicationContext(), m78a.f30851c);
    }
}
