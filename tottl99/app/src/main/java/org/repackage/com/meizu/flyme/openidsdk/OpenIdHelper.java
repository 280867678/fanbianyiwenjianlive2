package org.repackage.com.meizu.flyme.openidsdk;

import android.content.Context;
import android.util.Log;
import java.lang.reflect.Method;

/* loaded from: classes2.dex */
public class OpenIdHelper {

    /* renamed from: a */
    private static final String f27991a = "OpenIdHelper";

    /* renamed from: b */
    private static Method f27992b;

    /* renamed from: a */
    public static String m32806a(Context context) {
        C7799b m32819a = C7799b.m32819a();
        return m32819a.mo26504a(context.getApplicationContext(), m32819a.f28000a);
    }

    /* renamed from: a */
    public static void m32807a(boolean z) {
        C7799b.m32819a();
        C7799b.m32821a(z);
    }

    /* renamed from: a */
    public static final boolean m32808a() {
        Context context = null;
        try {
            if (f27992b == null) {
                Method method = Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]);
                f27992b = method;
                method.setAccessible(true);
            }
            context = (Context) f27992b.invoke(null, new Object[0]);
        } catch (Exception e) {
            Log.e(f27991a, "ActivityThread:currentApplication --> " + e.toString());
        }
        if (context == null) {
            return false;
        }
        return C7799b.m32819a().mo26505a(context, false);
    }

    /* renamed from: b */
    public static String m32809b(Context context) {
        C7799b m32819a = C7799b.m32819a();
        return m32819a.mo26504a(context.getApplicationContext(), m32819a.f28001b);
    }

    /* renamed from: c */
    public static String m32810c(Context context) {
        C7799b m32819a = C7799b.m32819a();
        return m32819a.mo26504a(context.getApplicationContext(), m32819a.f28003d);
    }

    /* renamed from: d */
    public static String m32811d(Context context) {
        C7799b m32819a = C7799b.m32819a();
        return m32819a.mo26504a(context.getApplicationContext(), m32819a.f28002c);
    }
}
