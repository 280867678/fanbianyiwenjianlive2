package p063c.p064a.p065a.p066a.p072f;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.alibaba.android.arouter.facade.template.ILogger;
import p063c.p064a.p065a.p066a.p070d.C1385a;

/* renamed from: c.a.a.a.f.d */
/* loaded from: classes.dex */
public class C1400d {

    /* renamed from: a */
    private static String f6482a;

    /* renamed from: b */
    private static int f6483b;

    /* renamed from: a */
    private static PackageInfo m21867a(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 16384);
        } catch (Exception unused) {
            C1385a.f6439c.error(ILogger.defaultTag, "Get package info error.");
            return null;
        }
    }

    /* renamed from: b */
    public static boolean m21866b(Context context) {
        PackageInfo m21867a = m21867a(context);
        if (m21867a != null) {
            String str = m21867a.versionName;
            int i = m21867a.versionCode;
            SharedPreferences sharedPreferences = context.getSharedPreferences("SP_AROUTER_CACHE", 0);
            if (str.equals(sharedPreferences.getString("LAST_VERSION_NAME", null)) && i == sharedPreferences.getInt("LAST_VERSION_CODE", -1)) {
                return false;
            }
            f6482a = str;
            f6483b = i;
        }
        return true;
    }

    /* renamed from: c */
    public static void m21865c(Context context) {
        if (TextUtils.isEmpty(f6482a) || f6483b == 0) {
            return;
        }
        context.getSharedPreferences("SP_AROUTER_CACHE", 0).edit().putString("LAST_VERSION_NAME", f6482a).putInt("LAST_VERSION_CODE", f6483b).apply();
    }
}
