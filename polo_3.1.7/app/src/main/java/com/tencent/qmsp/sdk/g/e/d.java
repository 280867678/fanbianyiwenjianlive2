package com.tencent.qmsp.sdk.g.e;

import android.content.Context;
import android.util.Log;
import java.lang.reflect.Method;

/* loaded from: classes2.dex */
public class d {
    public static String a(Context context) {
        c a2 = c.a();
        return a2.a(context.getApplicationContext(), a2.f6674c);
    }

    public static final boolean a() {
        Context context;
        try {
            Method method = Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]);
            method.setAccessible(true);
            context = (Context) method.invoke(null, new Object[0]);
        } catch (Exception e2) {
            Log.e("OpenIdHelper", "ActivityThread:currentApplication --> " + e2.toString());
            context = null;
        }
        if (context == null) {
            return false;
        }
        return c.a().a(context, false);
    }

    public static String b(Context context) {
        c a2 = c.a();
        return a2.a(context.getApplicationContext(), a2.f6673b);
    }
}
