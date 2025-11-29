package org.repackage.com.meizu.flyme.openidsdk;

import android.content.Context;
import android.util.Log;
import java.lang.reflect.Method;

/* loaded from: classes2.dex */
public class OpenIdHelper {

    /* renamed from: a */
    private static final String f31738a = "OpenIdHelper";

    /* renamed from: b */
    private static Method f31739b;

    /* renamed from: a */
    public static String m88a(Context context) {
        C8203b m78a = C8203b.m78a();
        return m78a.m76a(context.getApplicationContext(), m78a.f31747a);
    }

    /* renamed from: a */
    public static void m87a(boolean z) {
        C8203b.m78a();
        C8203b.m71a(z);
    }

    /* renamed from: a */
    public static final boolean m89a() {
        Context context = null;
        try {
            if (f31739b == null) {
                Method method = Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]);
                f31739b = method;
                method.setAccessible(true);
            }
            context = (Context) f31739b.invoke(null, new Object[0]);
        } catch (Exception e) {
            Log.e(f31738a, "ActivityThread:currentApplication --> " + e.toString());
        }
        if (context == null) {
            return false;
        }
        return C8203b.m78a().m75a(context, false);
    }

    /* renamed from: b */
    public static String m86b(Context context) {
        C8203b m78a = C8203b.m78a();
        return m78a.m76a(context.getApplicationContext(), m78a.f31748b);
    }

    /* renamed from: c */
    public static String m85c(Context context) {
        C8203b m78a = C8203b.m78a();
        return m78a.m76a(context.getApplicationContext(), m78a.f31750d);
    }

    /* renamed from: d */
    public static String m84d(Context context) {
        C8203b m78a = C8203b.m78a();
        return m78a.m76a(context.getApplicationContext(), m78a.f31749c);
    }
}
