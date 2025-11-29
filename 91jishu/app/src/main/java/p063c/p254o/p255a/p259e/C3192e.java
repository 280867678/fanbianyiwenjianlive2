package p063c.p254o.p255a.p259e;

import android.content.Context;
import android.os.Environment;
import android.provider.Settings;
import android.text.TextUtils;
import java.io.File;
import p063c.p254o.p255a.C3178b;
import p063c.p254o.p255a.p257c.C3185d;
import p063c.p254o.p255a.p260f.C3198c;
import p063c.p254o.p255a.p260f.C3205h;

/* renamed from: c.o.a.e.e */
/* loaded from: classes.dex */
public class C3192e {

    /* renamed from: a */
    private static final String f13222a = ".UTSystemConfig" + File.separator + "Global";

    /* renamed from: a */
    private static String m14866a(Context context) {
        String str = context.getFilesDir().getAbsolutePath() + File.separator + ".7934039a7252be16";
        C3205h.m14819g("", "UtdidAppRoot dir:" + str);
        C3198c.m14840c(str);
        return str;
    }

    /* renamed from: b */
    public static void m14865b(Context context, String str) {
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
    public static void m14864c(String str) {
        try {
            C3205h.m14817i();
            C3198c.m14842a(m14863d(), str);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: d */
    private static String m14863d() {
        Context m14884f = C3178b.m14888b().m14884f();
        String str = m14866a(m14884f) + File.separator + "4635b664f789000d";
        C3205h.m14819g("", str);
        return str;
    }

    /* renamed from: e */
    public static String m14862e(Context context) {
        try {
            return Settings.System.getString(context.getContentResolver(), "7934039a7252be16");
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: f */
    public static void m14861f(String str) {
        try {
            String m14854m = m14854m();
            if (TextUtils.isEmpty(m14854m)) {
                return;
            }
            C3198c.m14842a(m14854m, str);
        } catch (Exception unused) {
        }
    }

    /* renamed from: g */
    public static String m14860g() {
        Context m14884f = C3178b.m14888b().m14884f();
        return m14866a(m14884f) + File.separator + "9983c160aa044115";
    }

    /* renamed from: h */
    public static boolean m14859h(Context context) {
        try {
            return !context.getFileStreamPath("3c9b584e65e6c983").exists();
        } catch (Exception unused) {
            return true;
        }
    }

    /* renamed from: i */
    public static String m14858i() {
        Context m14884f = C3178b.m14888b().m14884f();
        return m14866a(m14884f) + File.separator + "a325712a39bd320a";
    }

    /* renamed from: j */
    public static String m14857j() {
        try {
            return C3198c.m14841b(m14863d());
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: k */
    private static String m14856k() {
        String str = Environment.getExternalStorageDirectory().getAbsolutePath() + File.separator + f13222a;
        C3205h.m14819g("", "SdcardRoot dir:" + str);
        C3198c.m14840c(str);
        return str;
    }

    /* renamed from: l */
    public static String m14855l() {
        try {
            String m14854m = m14854m();
            if (TextUtils.isEmpty(m14854m)) {
                return null;
            }
            return C3198c.m14841b(m14854m);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: m */
    private static String m14854m() {
        if (C3185d.m14875a(C3178b.m14888b().m14884f())) {
            return m14856k() + File.separator + "7934039a7252be16";
        }
        return null;
    }
}
