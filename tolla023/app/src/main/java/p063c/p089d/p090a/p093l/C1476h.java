package p063c.p089d.p090a.p093l;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import com.umeng.analytics.pro.C6817am;
import com.umeng.analytics.pro.C6889d;
import p426f.p429c0.C7464p;
import p426f.p440x.p442c.C7603l;

/* renamed from: c.d.a.l.h */
/* loaded from: classes.dex */
public final class C1476h {

    /* renamed from: a */
    public static final C1476h f6867a = new C1476h();

    /* renamed from: b */
    private static String f6868b;

    private C1476h() {
    }

    /* renamed from: a */
    public static final String m21700a(Context context, String str) {
        boolean m2271m;
        C7603l.m1980e(context, C6889d.f27219R);
        if (!TextUtils.isEmpty(f6868b)) {
            return f6868b;
        }
        C1476h c1476h = f6867a;
        String m21699b = c1476h.m21699b(context);
        f6868b = m21699b;
        if (!TextUtils.isEmpty(m21699b)) {
            m2271m = C7464p.m2271m("null", f6868b, true);
            if (!m2271m) {
                return f6868b;
            }
        }
        String m21698c = c1476h.m21698c(context);
        f6868b = m21698c;
        if (TextUtils.isEmpty(m21698c)) {
            return str;
        }
        c1476h.m21694g(context, f6868b);
        return f6868b;
    }

    /* renamed from: b */
    private final String m21699b(Context context) {
        int i;
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        int m21696e = m21696e(context);
        return (m21696e == -1 || (i = defaultSharedPreferences.getInt("channel_version_V3", -1)) == -1 || m21696e != i) ? "" : defaultSharedPreferences.getString("channelV3", "");
    }

    /* renamed from: c */
    private final String m21698c(Context context) {
        String str = null;
        if (context == null) {
            return null;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null) {
                ApplicationInfo applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128);
                C7603l.m1981d(applicationInfo, "packageManager.getApplicationInfo(ctx.packageName, PackageManager.GET_META_DATA)");
                if (applicationInfo.metaData != null) {
                    str = applicationInfo.metaData.get("UMENG_CHANNEL") + "";
                }
            }
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
        }
        return TextUtils.isEmpty(str) ? "Unknown" : str;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:5:0x0014  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String m21697d(String str) {
        boolean m2274A;
        boolean z;
        boolean m2274A2;
        boolean z2;
        boolean m2274A3;
        if (str != null) {
            m2274A = C7464p.m2274A(str, "x", false, 2, null);
            if (m2274A) {
                z = true;
                if (!z) {
                    return "6242a8946adb343c47e205b3";
                }
                if (str != null) {
                    m2274A2 = C7464p.m2274A(str, C6817am.f26938av, false, 2, null);
                    if (m2274A2) {
                        z2 = true;
                        if (!z2) {
                            return "6242a8946adb343c47e205b3";
                        }
                        if (str != null) {
                            m2274A3 = C7464p.m2274A(str, C6817am.f26892aB, false, 2, null);
                            if (m2274A3) {
                                return "6242a8946adb343c47e205b3";
                            }
                        }
                        return "6242a8946adb343c47e205b3";
                    }
                }
                z2 = false;
                if (!z2) {
                }
            }
        }
        z = false;
        if (!z) {
        }
    }

    /* renamed from: e */
    public static final int m21696e(Context context) {
        C7603l.m1980e(context, C6889d.f27219R);
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return -1;
        }
    }

    /* renamed from: f */
    public static final String m21695f(Context context) {
        C7603l.m1980e(context, C6889d.f27219R);
        try {
            String str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            C7603l.m1981d(str, "context.packageManager.getPackageInfo(context.packageName, 0).versionName");
            return str;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return "1.0.1";
        }
    }

    /* renamed from: g */
    public final void m21694g(Context context, String str) {
        C7603l.m1980e(context, C6889d.f27219R);
        SharedPreferences.Editor edit = PreferenceManager.getDefaultSharedPreferences(context).edit();
        edit.putString("channelV3", str);
        edit.putInt("channel_version_V3", m21696e(context));
        edit.apply();
    }
}
