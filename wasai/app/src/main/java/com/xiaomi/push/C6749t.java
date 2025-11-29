package com.xiaomi.push;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;

/* renamed from: com.xiaomi.push.t */
/* loaded from: classes2.dex */
public class C6749t {

    /* renamed from: a */
    private static Context f26111a;

    /* renamed from: a */
    private static String f26112a;

    /* renamed from: a */
    public static int m424a() {
        try {
            Class<?> a = m417a(null, "miui.os.Build");
            if (a.getField("IS_STABLE_VERSION").getBoolean(null)) {
                return 3;
            }
            return a.getField("IS_DEVELOPMENT_VERSION").getBoolean(null) ? 2 : 1;
        } catch (Exception unused) {
            return 0;
        }
    }

    /* renamed from: a */
    public static Context m423a() {
        return f26111a;
    }

    /* renamed from: a */
    public static Class<?> m417a(Context context, String str) {
        if (str == null || str.trim().length() == 0) {
            throw new ClassNotFoundException("class is empty");
        }
        boolean z = context != null;
        if (z && Build.VERSION.SDK_INT >= 29) {
            try {
                return context.getClassLoader().loadClass(str);
            } catch (ClassNotFoundException unused) {
            }
        }
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            AbstractC6188c.m3173a(String.format("loadClass fail hasContext= %s, errMsg = %s", Boolean.valueOf(z), e.getLocalizedMessage()));
            throw new ClassNotFoundException("loadClass fail ", e);
        }
    }

    /* renamed from: a */
    public static synchronized String m422a() {
        synchronized (C6749t.class) {
            if (f26112a != null) {
                return f26112a;
            }
            String str = Build.VERSION.INCREMENTAL;
            if (m424a() <= 0) {
                str = m416b();
                if (TextUtils.isEmpty(str)) {
                    str = m414c();
                    if (TextUtils.isEmpty(str)) {
                        str = m413d();
                        if (TextUtils.isEmpty(str)) {
                            str = String.valueOf(C6621s.m911a("ro.product.brand", "Android") + "_" + str);
                        }
                    }
                }
                f26112a = str;
                return str;
            }
            f26112a = str;
            return str;
        }
    }

    /* renamed from: a */
    public static String m420a(Context context) {
        if (C6613l.m928b()) {
            return "";
        }
        String str = (String) C6340bh.m2547a("com.xiaomi.xmsf.helper.MIIDAccountHelper", "getMIID", context);
        return TextUtils.isEmpty(str) ? "0" : str;
    }

    /* renamed from: a */
    public static void m419a(Context context) {
        f26111a = context.getApplicationContext();
    }

    /* renamed from: a */
    public static boolean m421a() {
        return TextUtils.equals((String) C6340bh.m2547a("android.os.SystemProperties", "get", "sys.boot_completed"), "1");
    }

    /* renamed from: a */
    public static boolean m418a(Context context) {
        try {
            return (context.getApplicationInfo().flags & 2) != 0;
        } catch (Exception e) {
            AbstractC6188c.m3170a(e);
            return false;
        }
    }

    /* renamed from: b */
    private static String m416b() {
        f26112a = C6621s.m911a("ro.build.version.emui", "");
        return f26112a;
    }

    /* renamed from: b */
    public static boolean m415b() {
        try {
            return m417a(null, "miui.os.Build").getField("IS_GLOBAL_BUILD").getBoolean(false);
        } catch (ClassNotFoundException unused) {
            AbstractC6188c.m3163d("miui.os.Build ClassNotFound");
            return false;
        } catch (Exception e) {
            AbstractC6188c.m3170a(e);
            return false;
        }
    }

    /* renamed from: c */
    private static String m414c() {
        String a = C6621s.m911a("ro.build.version.opporom", "");
        if (!TextUtils.isEmpty(a) && !a.startsWith("ColorOS_")) {
            f26112a = "ColorOS_" + a;
        }
        return f26112a;
    }

    /* renamed from: d */
    private static String m413d() {
        String a = C6621s.m911a("ro.vivo.os.version", "");
        if (!TextUtils.isEmpty(a) && !a.startsWith("FuntouchOS_")) {
            f26112a = "FuntouchOS_" + a;
        }
        return f26112a;
    }
}
