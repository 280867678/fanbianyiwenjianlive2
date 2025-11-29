package p063c.p258p.p259a.p263e;

import android.content.Context;
import android.os.Environment;
import android.provider.Settings;
import android.text.TextUtils;
import java.io.File;
import p063c.p258p.p259a.C3207b;
import p063c.p258p.p259a.p261c.C3214d;
import p063c.p258p.p259a.p264f.C3227c;
import p063c.p258p.p259a.p264f.C3234h;

/* renamed from: c.p.a.e.e */
/* loaded from: classes.dex */
public class C3221e {

    /* renamed from: a */
    private static final String f13277a = ".UTSystemConfig" + File.separator + "Global";

    /* renamed from: a */
    private static String m15853a(Context context) {
        String str = context.getFilesDir().getAbsolutePath() + File.separator + ".7934039a7252be16";
        C3234h.m15806g("", "UtdidAppRoot dir:" + str);
        C3227c.m15827c(str);
        return str;
    }

    /* renamed from: b */
    public static void m15852b(Context context, String str) {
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
    public static void m15851c(String str) {
        try {
            C3234h.m15804i();
            C3227c.m15829a(m15850d(), str);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: d */
    private static String m15850d() {
        Context m15871f = C3207b.m15875b().m15871f();
        String str = m15853a(m15871f) + File.separator + "4635b664f789000d";
        C3234h.m15806g("", str);
        return str;
    }

    /* renamed from: e */
    public static String m15849e(Context context) {
        try {
            return Settings.System.getString(context.getContentResolver(), "7934039a7252be16");
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: f */
    public static void m15848f(String str) {
        try {
            String m15841m = m15841m();
            if (TextUtils.isEmpty(m15841m)) {
                return;
            }
            C3227c.m15829a(m15841m, str);
        } catch (Exception unused) {
        }
    }

    /* renamed from: g */
    public static String m15847g() {
        Context m15871f = C3207b.m15875b().m15871f();
        return m15853a(m15871f) + File.separator + "9983c160aa044115";
    }

    /* renamed from: h */
    public static boolean m15846h(Context context) {
        try {
            return !context.getFileStreamPath("3c9b584e65e6c983").exists();
        } catch (Exception unused) {
            return true;
        }
    }

    /* renamed from: i */
    public static String m15845i() {
        Context m15871f = C3207b.m15875b().m15871f();
        return m15853a(m15871f) + File.separator + "a325712a39bd320a";
    }

    /* renamed from: j */
    public static String m15844j() {
        try {
            return C3227c.m15828b(m15850d());
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: k */
    private static String m15843k() {
        String str = Environment.getExternalStorageDirectory().getAbsolutePath() + File.separator + f13277a;
        C3234h.m15806g("", "SdcardRoot dir:" + str);
        C3227c.m15827c(str);
        return str;
    }

    /* renamed from: l */
    public static String m15842l() {
        try {
            String m15841m = m15841m();
            if (TextUtils.isEmpty(m15841m)) {
                return null;
            }
            return C3227c.m15828b(m15841m);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: m */
    private static String m15841m() {
        if (C3214d.m15862a(C3207b.m15875b().m15871f())) {
            return m15843k() + File.separator + "7934039a7252be16";
        }
        return null;
    }
}
