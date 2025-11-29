package p063c.p254o.p255a.p259e;

import android.content.Context;
import android.os.Environment;
import android.provider.Settings;
import android.text.TextUtils;
import java.io.File;
import p063c.p254o.p255a.C3160b;
import p063c.p254o.p255a.p257c.C3167d;
import p063c.p254o.p255a.p260f.C3180c;
import p063c.p254o.p255a.p260f.C3187h;

/* renamed from: c.o.a.e.e */
/* loaded from: classes.dex */
public class C3174e {

    /* renamed from: a */
    private static final String f13216a = ".UTSystemConfig" + File.separator + "Global";

    /* renamed from: a */
    private static String m14914a(Context context) {
        String str = context.getFilesDir().getAbsolutePath() + File.separator + ".7934039a7252be16";
        C3187h.m14961g("", "UtdidAppRoot dir:" + str);
        C3180c.m14940c(str);
        return str;
    }

    /* renamed from: b */
    public static void m14915b(Context context, String str) {
        String str2;
        try {
            str2 = Settings.System.getString(context.getContentResolver(), "7934039a7252be16");
        } catch (Exception unused) {
            str2 = null;
        }
        if (!str.equals(str2)) {
            try {
                Settings.System.putString(context.getContentResolver(), "7934039a7252be16", str);
            } catch (Exception unused2) {
            }
        }
    }

    /* renamed from: c */
    public static void m14916c(String str) {
        try {
            C3187h.m14963i();
            C3180c.m14938a(m14917d(), str);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: d */
    private static String m14917d() {
        Context mo10644f = C3160b.m14889b().mo10644f();
        String str = m14914a(mo10644f) + File.separator + "4635b664f789000d";
        C3187h.m14961g("", str);
        return str;
    }

    /* renamed from: e */
    public static String m14918e(Context context) {
        try {
            return Settings.System.getString(context.getContentResolver(), "7934039a7252be16");
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: f */
    public static void m14919f(String str) {
        try {
            String m14926m = m14926m();
            if (TextUtils.isEmpty(m14926m)) {
                return;
            }
            C3180c.m14938a(m14926m, str);
        } catch (Exception unused) {
        }
    }

    /* renamed from: g */
    public static String m14920g() {
        Context mo10644f = C3160b.m14889b().mo10644f();
        return m14914a(mo10644f) + File.separator + "9983c160aa044115";
    }

    /* renamed from: h */
    public static boolean m14921h(Context context) {
        try {
            return !context.getFileStreamPath("3c9b584e65e6c983").exists();
        } catch (Exception unused) {
            return true;
        }
    }

    /* renamed from: i */
    public static String m14922i() {
        Context mo10644f = C3160b.m14889b().mo10644f();
        return m14914a(mo10644f) + File.separator + "a325712a39bd320a";
    }

    /* renamed from: j */
    public static String m14923j() {
        try {
            return C3180c.m14939b(m14917d());
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: k */
    private static String m14924k() {
        String str = Environment.getExternalStorageDirectory().getAbsolutePath() + File.separator + f13216a;
        C3187h.m14961g("", "SdcardRoot dir:" + str);
        C3180c.m14940c(str);
        return str;
    }

    /* renamed from: l */
    public static String m14925l() {
        try {
            String m14926m = m14926m();
            if (TextUtils.isEmpty(m14926m)) {
                return null;
            }
            return C3180c.m14939b(m14926m);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: m */
    private static String m14926m() {
        if (C3167d.m14905a(C3160b.m14889b().mo10644f())) {
            return m14924k() + File.separator + "7934039a7252be16";
        }
        return null;
    }
}
