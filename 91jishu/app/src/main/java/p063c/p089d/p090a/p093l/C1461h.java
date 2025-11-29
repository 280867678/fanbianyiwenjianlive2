package p063c.p089d.p090a.p093l;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import com.umeng.analytics.pro.C6547d;
import p421f.p424c0.C7122p;
import p421f.p435x.p437c.C7261l;

/* renamed from: c.d.a.l.h */
/* loaded from: classes.dex */
public final class C1461h {

    /* renamed from: a */
    public static final C1461h f6863a = new C1461h();

    /* renamed from: b */
    private static String f6864b;

    private C1461h() {
    }

    /* renamed from: a */
    public static final String m20679a(Context context, String str) {
        boolean m2145m;
        C7261l.m1863e(context, C6547d.f26461R);
        if (!TextUtils.isEmpty(f6864b)) {
            return f6864b;
        }
        C1461h c1461h = f6863a;
        String m20678b = c1461h.m20678b(context);
        f6864b = m20678b;
        if (!TextUtils.isEmpty(m20678b)) {
            m2145m = C7122p.m2145m("null", f6864b, true);
            if (!m2145m) {
                return f6864b;
            }
        }
        String m20677c = c1461h.m20677c(context);
        f6864b = m20677c;
        if (TextUtils.isEmpty(m20677c)) {
            return str;
        }
        c1461h.m20673g(context, f6864b);
        return f6864b;
    }

    /* renamed from: b */
    private final String m20678b(Context context) {
        int i;
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        int m20675e = m20675e(context);
        return (m20675e == -1 || (i = defaultSharedPreferences.getInt("channel_version_V3", -1)) == -1 || m20675e != i) ? "" : defaultSharedPreferences.getString("channelV3", "");
    }

    /* renamed from: c */
    private final String m20677c(Context context) {
        String str = null;
        if (context == null) {
            return null;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null) {
                ApplicationInfo applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128);
                C7261l.m1864d(applicationInfo, "packageManager.getApplicationInfo(ctx.packageName, PackageManager.GET_META_DATA)");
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
    public static final String m20676d(String str) {
        return "62711006d024421570db18b1";
    }

    /* renamed from: e */
    public static final int m20675e(Context context) {
        C7261l.m1863e(context, C6547d.f26461R);
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return -1;
        }
    }

    /* renamed from: f */
    public static final String m20674f(Context context) {
        C7261l.m1863e(context, C6547d.f26461R);
        try {
            String str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            C7261l.m1864d(str, "context.packageManager.getPackageInfo(context.packageName, 0).versionName");
            return str;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return "1.0.0";
        }
    }

    /* renamed from: g */
    public final void m20673g(Context context, String str) {
        C7261l.m1863e(context, C6547d.f26461R);
        SharedPreferences.Editor edit = PreferenceManager.getDefaultSharedPreferences(context).edit();
        edit.putString("channelV3", str);
        edit.putInt("channel_version_V3", m20675e(context));
        edit.apply();
    }
}
