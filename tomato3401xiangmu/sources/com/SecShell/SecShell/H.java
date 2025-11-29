package com.SecShell.SecShell;

import android.app.Application;
import android.content.Context;
import com.SecShell.SecShell.r.b;
import java.io.IOException;
import java.util.List;

/* loaded from: classes5.dex */
public class H {
    public static String APPNAME = "com.one.tomato.mvp.base.BaseApplication";
    public static String ISMPASS = "###MPASS###";
    public static String PKGNAME = "com.broccoli.bh";
    public static ClassLoader cl;

    public static native void attach(Application application, Context context);

    public static native void b(Context context, Application application);

    public static native void c();

    public static native String d(String str);

    public static native Object[] e(Object obj, List<IOException> list, String str);

    public static void f(ClassLoader classLoader, String str, String str2) {
        a.a(classLoader, str, str2);
    }

    public static final native String[] f();

    public static void g(Object obj) {
        a.a(obj);
    }

    public static final native String[] g();

    public static Object h(ClassLoader classLoader) {
        return new b(":", classLoader);
    }

    public static final native String[] h();

    public static native void i();

    public static boolean j(Context context) {
        return new b(context).h();
    }

    public static final native String[] j();

    public static final native String k();

    public static final native String l();

    public static final native String m();

    public static final native String[] n();

    public static void stub() {
    }
}
