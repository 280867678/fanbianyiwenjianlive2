package p063c.p064a.p065a.p066a.p072f;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.alibaba.android.arouter.facade.template.ILogger;
import p063c.p064a.p065a.p066a.p070d.C1359a;

/* renamed from: c.a.a.a.f.d */
/* loaded from: classes.dex */
public class C1374d {

    /* renamed from: a */
    private static String f6489a;

    /* renamed from: b */
    private static int f6490b;

    /* renamed from: a */
    private static PackageInfo m7208a(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 16384);
        } catch (Exception unused) {
            C1359a.f6446c.error(ILogger.defaultTag, "Get package info error.");
            return null;
        }
    }

    /* renamed from: b */
    public static boolean m7209b(Context context) {
        PackageInfo m7208a = m7208a(context);
        if (m7208a != null) {
            String str = m7208a.versionName;
            int i = m7208a.versionCode;
            SharedPreferences sharedPreferences = context.getSharedPreferences("SP_AROUTER_CACHE", 0);
            if (str.equals(sharedPreferences.getString("LAST_VERSION_NAME", null)) && i == sharedPreferences.getInt("LAST_VERSION_CODE", -1)) {
                return false;
            }
            f6489a = str;
            f6490b = i;
        }
        return true;
    }

    /* renamed from: c */
    public static void m7210c(Context context) {
        if (TextUtils.isEmpty(f6489a) || f6490b == 0) {
            return;
        }
        context.getSharedPreferences("SP_AROUTER_CACHE", 0).edit().putString("LAST_VERSION_NAME", f6489a).putInt("LAST_VERSION_CODE", f6490b).apply();
    }
}
