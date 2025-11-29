package com.xiaomi.push;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import io.fabric.sdk.android.services.p462b.AbstractC17582d;

/* renamed from: com.xiaomi.push.je */
/* loaded from: classes3.dex */
public class C17076je {

    /* renamed from: a */
    private static Context f54411a;

    /* renamed from: b */
    private static String f54412b;

    /* renamed from: a */
    public static Context m19649a() {
        return f54411a;
    }

    /* renamed from: a */
    public static Class<?> m19647a(Context context, String str) {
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
            AbstractC16662c.m22023a(String.format("loadClass fail hasContext= %s, errMsg = %s", Boolean.valueOf(z), e.getLocalizedMessage()));
            throw new ClassNotFoundException("loadClass fail ", e);
        }
    }

    /* renamed from: a */
    public static void m19648a(Context context) {
        f54411a = context.getApplicationContext();
    }

    /* renamed from: b */
    public static int m19646b() {
        try {
            Class<?> a = m19647a(null, "miui.os.Build");
            if (a.getField("IS_STABLE_VERSION").getBoolean(null)) {
                return 3;
            }
            return a.getField("IS_DEVELOPMENT_VERSION").getBoolean(null) ? 2 : 1;
        } catch (Exception unused) {
            return 0;
        }
    }

    /* renamed from: b */
    public static boolean m19645b(Context context) {
        try {
            return (context.getApplicationInfo().flags & 2) != 0;
        } catch (Exception e) {
            AbstractC16662c.m22020a(e);
            return false;
        }
    }

    /* renamed from: c */
    public static String m19643c(Context context) {
        if (C17063it.m19708b()) {
            return "";
        }
        String str = (String) C16793an.m21380a("com.xiaomi.xmsf.helper.MIIDAccountHelper", "getMIID", context);
        return TextUtils.isEmpty(str) ? "0" : str;
    }

    /* renamed from: c */
    public static boolean m19644c() {
        return TextUtils.equals((String) C16793an.m21380a("android.os.SystemProperties", "get", "sys.boot_completed"), "1");
    }

    /* renamed from: d */
    public static boolean m19642d() {
        try {
            return m19647a(null, "miui.os.Build").getField("IS_GLOBAL_BUILD").getBoolean(false);
        } catch (ClassNotFoundException unused) {
            AbstractC16662c.m22013d("miui.os.Build ClassNotFound");
            return false;
        } catch (Exception e) {
            AbstractC16662c.m22020a(e);
            return false;
        }
    }

    /* renamed from: e */
    public static synchronized String m19641e() {
        String str;
        synchronized (C17076je.class) {
            if (f54412b != null) {
                return f54412b;
            }
            String str2 = Build.VERSION.INCREMENTAL;
            if (m19646b() <= 0) {
                str = m19640f();
                if (TextUtils.isEmpty(str)) {
                    str = m19639g();
                    if (TextUtils.isEmpty(str)) {
                        str = m19638h();
                        if (TextUtils.isEmpty(str)) {
                            str2 = String.valueOf(C17073jb.m19650a("ro.product.brand", "Android") + AbstractC17582d.f55805a + str2);
                        }
                    }
                }
                f54412b = str;
                return str;
            }
            str = str2;
            f54412b = str;
            return str;
        }
    }

    /* renamed from: f */
    private static String m19640f() {
        f54412b = C17073jb.m19650a("ro.build.version.emui", "");
        return f54412b;
    }

    /* renamed from: g */
    private static String m19639g() {
        String a = C17073jb.m19650a("ro.build.version.opporom", "");
        if (!TextUtils.isEmpty(a) && !a.startsWith("ColorOS_")) {
            f54412b = "ColorOS_" + a;
        }
        return f54412b;
    }

    /* renamed from: h */
    private static String m19638h() {
        String a = C17073jb.m19650a("ro.vivo.os.version", "");
        if (!TextUtils.isEmpty(a) && !a.startsWith("FuntouchOS_")) {
            f54412b = "FuntouchOS_" + a;
        }
        return f54412b;
    }
}
