package p063c.p089d.p090a.p093l;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import com.umeng.analytics.pro.C6520d;
import p423f.p426c0.C7095p;
import p423f.p437x.p439c.C7234l;

/* renamed from: c.d.a.l.h */
/* loaded from: classes.dex */
public final class C1443h {

    /* renamed from: a */
    public static final C1443h f6857a = new C1443h();

    /* renamed from: b */
    private static String f6858b;

    private C1443h() {
    }

    /* renamed from: a */
    public static final String m7361a(Context context, String str) {
        boolean m30315m;
        C7234l.m30617e(context, C6520d.f24300R);
        if (!TextUtils.isEmpty(f6858b)) {
            return f6858b;
        }
        C1443h c1443h = f6857a;
        String m7362b = c1443h.m7362b(context);
        f6858b = m7362b;
        if (!TextUtils.isEmpty(m7362b)) {
            m30315m = C7095p.m30315m("null", f6858b, true);
            if (!m30315m) {
                return f6858b;
            }
        }
        String m7363c = c1443h.m7363c(context);
        f6858b = m7363c;
        if (TextUtils.isEmpty(m7363c)) {
            return str;
        }
        c1443h.mo6769g(context, f6858b);
        return f6858b;
    }

    /* renamed from: b */
    private final String m7362b(Context context) {
        int i;
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        int m7365e = m7365e(context);
        return (m7365e == -1 || (i = defaultSharedPreferences.getInt("channel_version_V3", -1)) == -1 || m7365e != i) ? "" : defaultSharedPreferences.getString("channelV3", "");
    }

    /* renamed from: c */
    private final String m7363c(Context context) {
        String str = null;
        if (context == null) {
            return null;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null) {
                ApplicationInfo applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128);
                C7234l.m30616d(applicationInfo, "packageManager.getApplicationInfo(ctx.packageName, PackageManager.GET_META_DATA)");
                if (applicationInfo.metaData != null) {
                    str = applicationInfo.metaData.get("UMENG_CHANNEL") + "";
                }
            }
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
        }
        return TextUtils.isEmpty(str) ? "Unknown" : str;
    }

    /* renamed from: d */
    public static final String m7364d(String str) {
        return "62710feed024421570db18af";
    }

    /* renamed from: e */
    public static final int m7365e(Context context) {
        C7234l.m30617e(context, C6520d.f24300R);
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return -1;
        }
    }

    /* renamed from: f */
    public static final String m7366f(Context context) {
        C7234l.m30617e(context, C6520d.f24300R);
        try {
            String str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            C7234l.m30616d(str, "context.packageManager.getPackageInfo(context.packageName, 0).versionName");
            return str;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return "1.0.0";
        }
    }

    /* renamed from: g */
    public final void mo6769g(Context context, String str) {
        C7234l.m30617e(context, C6520d.f24300R);
        SharedPreferences.Editor edit = PreferenceManager.getDefaultSharedPreferences(context).edit();
        edit.putString("channelV3", str);
        edit.putInt("channel_version_V3", m7365e(context));
        edit.apply();
    }
}
