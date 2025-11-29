package d.l.c;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.ali.auth.third.login.LoginConstants;
import com.jg.bh.BH;
import com.stub.StubApp;
import d.l.a.a.a.c;

/* loaded from: classes.dex */
public class h9 {

    /* renamed from: a  reason: collision with root package name */
    private static Context f10323a;

    /* renamed from: b  reason: collision with root package name */
    private static String f10324b;

    public static int a() {
        try {
            Class<?> cls = Class.forName("miui.os.Build");
            if (cls.getField("IS_STABLE_VERSION").getBoolean(null)) {
                return 3;
            }
            return cls.getField("IS_DEVELOPMENT_VERSION").getBoolean(null) ? 2 : 1;
        } catch (Exception unused) {
            return 0;
        }
    }

    /* renamed from: a  reason: collision with other method in class */
    public static Context m5730a() {
        return f10323a;
    }

    /* renamed from: a  reason: collision with other method in class */
    public static synchronized String m5731a() {
        synchronized (h9.class) {
            if (f10324b != null) {
                return f10324b;
            }
            String str = Build.VERSION.INCREMENTAL;
            if (a() <= 0) {
                str = b();
                if (TextUtils.isEmpty(str)) {
                    str = d();
                    if (TextUtils.isEmpty(str)) {
                        str = e();
                        if (TextUtils.isEmpty(str)) {
                            str = String.valueOf(g9.a("ro.product.brand", "Android") + LoginConstants.UNDER_LINE + str);
                        }
                    }
                }
                f10324b = str;
                return str;
            }
            f10324b = str;
            return str;
        }
    }

    public static String a(Context context) {
        if (z8.m6019b()) {
            return "";
        }
        String str = (String) u.a("com.xiaomi.xmsf.helper.MIIDAccountHelper", "getMIID", context);
        return TextUtils.isEmpty(str) ? "0" : str;
    }

    /* renamed from: a  reason: collision with other method in class */
    public static void m5732a(Context context) {
        f10323a = StubApp.getOrigApplicationContext(context.getApplicationContext());
    }

    /* renamed from: a  reason: collision with other method in class */
    public static boolean m5733a() {
        return TextUtils.equals((String) u.a("android.os.SystemProperties", "get", "sys.boot_completed"), BH.BH_TAG);
    }

    /* renamed from: a  reason: collision with other method in class */
    public static boolean m5734a(Context context) {
        try {
            return (context.getApplicationInfo().flags & 2) != 0;
        } catch (Exception e2) {
            c.a(e2);
            return false;
        }
    }

    private static String b() {
        f10324b = g9.a("ro.build.version.emui", "");
        return f10324b;
    }

    public static boolean c() {
        try {
            return Class.forName("miui.os.Build").getField("IS_GLOBAL_BUILD").getBoolean(false);
        } catch (ClassNotFoundException unused) {
            c.d("miui.os.Build ClassNotFound");
            return false;
        } catch (Exception e2) {
            c.a(e2);
            return false;
        }
    }

    private static String d() {
        String a2 = g9.a("ro.build.version.opporom", "");
        if (!TextUtils.isEmpty(a2) && !a2.startsWith("ColorOS_")) {
            f10324b = "ColorOS_" + a2;
        }
        return f10324b;
    }

    private static String e() {
        String a2 = g9.a("ro.vivo.os.version", "");
        if (!TextUtils.isEmpty(a2) && !a2.startsWith("FuntouchOS_")) {
            f10324b = "FuntouchOS_" + a2;
        }
        return f10324b;
    }
}
