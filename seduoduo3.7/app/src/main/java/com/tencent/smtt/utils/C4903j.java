package com.tencent.smtt.utils;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.tencent.smtt.sdk.TbsConfig;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.sdk.WebView;

/* renamed from: com.tencent.smtt.utils.j */
/* loaded from: classes2.dex */
public class C4903j {

    /* renamed from: a */
    public static String f33860a = null;

    /* renamed from: b */
    public static String f33861b = "GA";

    /* renamed from: c */
    public static String f33862c = "GE";

    /* renamed from: d */
    public static String f33863d = "9422";

    /* renamed from: e */
    public static String f33864e = "0";

    /* renamed from: f */
    public static String f33865f = "";

    /* renamed from: g */
    public static boolean f33866g;

    /* renamed from: h */
    public static boolean f33867h;

    /* renamed from: i */
    public static boolean f33868i;

    /* renamed from: a */
    public static String m7516a() {
        return " " + Build.MODEL.replaceAll("[ |\\/|\\_|\\&|\\|]", "") + " ";
    }

    /* renamed from: a */
    public static String m7515a(Context context) {
        if (!TextUtils.isEmpty(f33860a)) {
            return f33860a;
        }
        f33860a = m7514a(context, String.valueOf(WebView.getTbsSDKVersion(context)), "0", f33861b, f33862c, f33863d, f33864e, f33865f, f33866g);
        return f33860a;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(24:2|(2:46|3)|(3:48|4|(1:6)(1:7))|12|(1:17)|18|(1:20)|21|(1:23)|24|(1:26)(1:27)|28|(3:50|29|30)|31|(1:33)|34|44|35|36|37|(1:39)|40|41|(1:(0))) */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0106  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m7514a(android.content.Context r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, java.lang.String r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 294
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.utils.C4903j.m7514a(android.content.Context, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean):java.lang.String");
    }

    /* renamed from: a */
    public static String m7513a(String str) {
        return TbsConfig.APP_WX.equals(str) ? "WX" : TbsConfig.APP_QQ.equals(str) ? "QQ" : TbsConfig.APP_QZONE.equals(str) ? "QZ" : TbsConfig.APP_QB.equals(str) ? "QB" : "TRD";
    }

    /* renamed from: a */
    public static void m7512a(StringBuilder sb, String str, String str2) {
        sb.append("&");
        sb.append(str);
        sb.append("=");
        sb.append(str2);
    }

    /* renamed from: b */
    public static int m7511b(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        if (defaultDisplay != null) {
            return defaultDisplay.getWidth();
        }
        return -1;
    }

    /* renamed from: c */
    public static int m7510c(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        if (defaultDisplay != null) {
            return defaultDisplay.getHeight();
        }
        return -1;
    }

    /* renamed from: d */
    public static boolean m7509d(Context context) {
        if (f33867h) {
            return f33868i;
        }
        try {
            f33868i = (Math.min(m7511b(context), m7510c(context)) * TbsListener.ErrorCode.STARTDOWNLOAD_1) / m7508e(context) >= 700;
            f33867h = true;
            return f33868i;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: e */
    public static int m7508e(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        if (defaultDisplay == null) {
            return TbsListener.ErrorCode.STARTDOWNLOAD_1;
        }
        defaultDisplay.getMetrics(displayMetrics);
        return displayMetrics.densityDpi;
    }
}
