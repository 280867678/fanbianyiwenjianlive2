package p063c.p064a.p065a.p066a.p072f;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.alibaba.android.arouter.facade.template.ILogger;
import p063c.p064a.p065a.p066a.p070d.C1377a;

/* renamed from: c.a.a.a.f.d */
/* loaded from: classes.dex */
public class C1392d {

    /* renamed from: a */
    private static String f6495a;

    /* renamed from: b */
    private static int f6496b;

    /* renamed from: a */
    private static PackageInfo m20822a(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 16384);
        } catch (Exception unused) {
            C1377a.f6452c.error(ILogger.defaultTag, "Get package info error.");
            return null;
        }
    }

    /* renamed from: b */
    public static boolean m20821b(Context context) {
        PackageInfo m20822a = m20822a(context);
        if (m20822a != null) {
            String str = m20822a.versionName;
            int i = m20822a.versionCode;
            SharedPreferences sharedPreferences = context.getSharedPreferences("SP_AROUTER_CACHE", 0);
            if (str.equals(sharedPreferences.getString("LAST_VERSION_NAME", null)) && i == sharedPreferences.getInt("LAST_VERSION_CODE", -1)) {
                return false;
            }
            f6495a = str;
            f6496b = i;
        }
        return true;
    }

    /* renamed from: c */
    public static void m20820c(Context context) {
        if (TextUtils.isEmpty(f6495a) || f6496b == 0) {
            return;
        }
        context.getSharedPreferences("SP_AROUTER_CACHE", 0).edit().putString("LAST_VERSION_NAME", f6495a).putInt("LAST_VERSION_CODE", f6496b).apply();
    }
}
