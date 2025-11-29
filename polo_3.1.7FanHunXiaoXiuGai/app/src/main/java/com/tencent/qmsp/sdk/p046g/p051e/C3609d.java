package com.tencent.qmsp.sdk.p046g.p051e;

import android.content.Context;
import android.util.Log;
import java.lang.reflect.Method;

/* renamed from: com.tencent.qmsp.sdk.g.e.d */
/* loaded from: classes2.dex */
public class C3609d {
    /* renamed from: a */
    public static String m12037a(Context context) {
        C3608c a = C3608c.m12045a();
        return a.m12043a(context.getApplicationContext(), a.f10691c);
    }

    /* renamed from: a */
    public static final boolean m12038a() {
        Context context;
        try {
            Method method = Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]);
            method.setAccessible(true);
            context = (Context) method.invoke(null, new Object[0]);
        } catch (Exception e) {
            Log.e("OpenIdHelper", "ActivityThread:currentApplication --> " + e.toString());
            context = null;
        }
        if (context == null) {
            return false;
        }
        return C3608c.m12045a().m12042a(context, false);
    }

    /* renamed from: b */
    public static String m12036b(Context context) {
        C3608c a = C3608c.m12045a();
        return a.m12043a(context.getApplicationContext(), a.f10690b);
    }
}
