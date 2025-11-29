package org.repackage.com.heytap.openid.sdk;

import android.content.Context;
import org.repackage.a.a.a.a.a;
import org.repackage.a.a.a.a.c;

/* loaded from: classes5.dex */
public class OpenIDSDK {
    public static void a(Context context) {
        a.f5325b = c.a.f5330a.a(context.getApplicationContext());
        a.f5324a = true;
    }

    public static boolean a() {
        if (a.f5324a) {
            return a.f5325b;
        }
        throw new RuntimeException("SDK Need Init First!");
    }

    public static String b(Context context) {
        if (a.f5324a) {
            return c.a.f5330a.a(context.getApplicationContext(), "GUID");
        }
        throw new RuntimeException("SDK Need Init First!");
    }

    public static String c(Context context) {
        if (a.f5324a) {
            return c.a.f5330a.a(context.getApplicationContext(), "OUID");
        }
        throw new RuntimeException("SDK Need Init First!");
    }

    public static String d(Context context) {
        if (a.f5324a) {
            return c.a.f5330a.a(context.getApplicationContext(), "DUID");
        }
        throw new RuntimeException("SDK Need Init First!");
    }

    public static String e(Context context) {
        if (a.f5324a) {
            return c.a.f5330a.a(context.getApplicationContext(), "AUID");
        }
        throw new RuntimeException("SDK Need Init First!");
    }
}
