package com.kuaishou.weapon.p0;

import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;

/* renamed from: com.kuaishou.weapon.p0.ʻⁱ  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C0085 {

    /* renamed from: ʻ  reason: contains not printable characters */
    public static String f56 = C0217.m2290("Y29tLmt3YWkud2VhcG9uLmNvbmp1cmU=\n", 2);

    /* renamed from: ʼ  reason: contains not printable characters */
    public static String f57 = C0217.m2290(f57, 2);

    /* renamed from: ʼ  reason: contains not printable characters */
    public static String f57 = C0217.m2290(f57, 2);

    /* renamed from: ʻ  reason: contains not printable characters */
    public static String m1529(Context context) {
        String str = TextUtils.isEmpty(m1533(context)) ? "0" : "1";
        String m1531 = m1531(context);
        if (TextUtils.isEmpty(m1531)) {
            return "0" + str;
        }
        String str2 = "1" + str;
        m1532(context, m1531);
        return str2;
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public static void m1530(Context context, String str) {
        try {
            if (Build.VERSION.SDK_INT >= 23 && !Settings.System.canWrite(context.getApplicationContext())) {
                return;
            }
            Settings.System.putString(context.getContentResolver(), f56, str);
        } catch (Exception unused) {
        }
    }

    /* renamed from: ʼ  reason: contains not printable characters */
    public static String m1531(Context context) {
        try {
            return Settings.System.getString(context.getContentResolver(), f56);
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: ʼ  reason: contains not printable characters */
    public static void m1532(Context context, String str) {
        C0145.m1703(context).m1736(str);
    }

    /* renamed from: ʽ  reason: contains not printable characters */
    public static String m1533(Context context) {
        try {
            return C0145.m1703(context).m1708();
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: ʾ  reason: contains not printable characters */
    public static String m1534(Context context) {
        String m1531 = m1531(context);
        String m1533 = m1533(context);
        if (TextUtils.isEmpty(m1531) || !TextUtils.equals(m1531, m1533)) {
            if (!TextUtils.isEmpty(m1531)) {
                m1532(context, m1531);
                return m1531;
            } else if (TextUtils.isEmpty(m1533)) {
                return "";
            } else {
                m1530(context, m1533);
                return m1533;
            }
        }
        return m1531;
    }
}
