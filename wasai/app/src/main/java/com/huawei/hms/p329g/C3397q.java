package com.huawei.hms.p329g;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.Map;

@SuppressLint({"ApplySharedPref"})
/* renamed from: com.huawei.hms.g.q */
/* loaded from: classes.dex */
public class C3397q {
    /* renamed from: a */
    public static String m8366a(Context context, String str) {
        String packageName = context.getPackageName();
        String m = AbstractC3353ax.m8613m("_hms_config_tag", "oper");
        if (TextUtils.isEmpty(m)) {
            return "hms_" + str + "_" + packageName;
        }
        return "hms_" + str + "_" + packageName + "_" + m;
    }

    /* renamed from: a */
    public static void m8365a(Context context, String str, String str2, long j) {
        if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            C3385g.m8413c("SharedPreUtils", "context is null or spName empty or spkey is empty");
            return;
        }
        SharedPreferences c = m8359c(context, str);
        if (c != null) {
            SharedPreferences.Editor edit = c.edit();
            edit.putLong(str2, j);
            edit.commit();
        }
    }

    /* renamed from: a */
    public static void m8364a(Context context, String str, String str2, String str3) {
        if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            C3385g.m8413c("SharedPreUtils", "context is null or spName empty or spkey is empty");
            return;
        }
        SharedPreferences c = m8359c(context, str);
        if (c != null) {
            SharedPreferences.Editor edit = c.edit();
            edit.putString(str2, str3);
            edit.commit();
        }
    }

    /* renamed from: a */
    public static void m8363a(Context context, String str, String... strArr) {
        String str2;
        String str3;
        if (context == null || TextUtils.isEmpty(str)) {
            str2 = "SharedPreUtils";
            str3 = "clearData(): parameter error.context,spname";
        } else if (strArr == null) {
            str2 = "SharedPreUtils";
            str3 = "clearData(): No data need to be deleted,keys is null";
        } else {
            SharedPreferences c = m8359c(context, str);
            if (c != null) {
                SharedPreferences.Editor edit = c.edit();
                if (strArr.length == 0) {
                    edit.clear();
                    edit.commit();
                    return;
                }
                for (String str4 : strArr) {
                    if (c.contains(str4)) {
                        edit.remove(str4);
                        edit.commit();
                    }
                }
                return;
            }
            return;
        }
        C3385g.m8413c(str2, str3);
    }

    /* renamed from: b */
    public static long m8361b(Context context, String str, String str2, long j) {
        if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            C3385g.m8413c("SharedPreUtils", "context is null or spName empty or spkey is empty");
            return j;
        }
        SharedPreferences c = m8359c(context, str);
        return c != null ? c.getLong(str2, j) : j;
    }

    /* renamed from: b */
    public static String m8360b(Context context, String str, String str2, String str3) {
        if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            C3385g.m8413c("SharedPreUtils", "context is null or spName empty or spkey is empty");
            return str3;
        }
        SharedPreferences c = m8359c(context, str);
        return c != null ? c.getString(str2, str3) : str3;
    }

    /* renamed from: b */
    public static Map<String, ?> m8362b(Context context, String str) {
        return m8359c(context, str).getAll();
    }

    /* renamed from: c */
    private static SharedPreferences m8359c(Context context, String str) {
        return context.getSharedPreferences(m8366a(context, str), 0);
    }
}
