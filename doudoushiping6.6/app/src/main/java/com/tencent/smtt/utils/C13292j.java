package com.tencent.smtt.utils;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.alipay.sdk.p086g.C2773a;
import com.tencent.smtt.sdk.TbsConfig;
import com.tencent.smtt.sdk.WebView;
import com.tomatolive.library.utils.ConstantUtils;

/* renamed from: com.tencent.smtt.utils.j */
/* loaded from: classes2.dex */
public class C13292j {

    /* renamed from: a */
    private static String f46550a = null;

    /* renamed from: b */
    private static String f46551b = "GA";

    /* renamed from: c */
    private static String f46552c = "GE";

    /* renamed from: d */
    private static String f46553d = "9422";

    /* renamed from: e */
    private static String f46554e = "0";

    /* renamed from: f */
    private static String f46555f = "";

    /* renamed from: g */
    private static boolean f46556g;

    /* renamed from: h */
    private static boolean f46557h;

    /* renamed from: i */
    private static boolean f46558i;

    /* renamed from: a */
    private static String m26496a() {
        return ConstantUtils.PLACEHOLDER_STR_ONE + Build.MODEL.replaceAll("[ |\\/|\\_|\\&|\\|]", "") + ConstantUtils.PLACEHOLDER_STR_ONE;
    }

    /* renamed from: a */
    public static String m26495a(Context context) {
        if (!TextUtils.isEmpty(f46550a)) {
            return f46550a;
        }
        f46550a = m26494a(context, String.valueOf(WebView.getTbsSDKVersion(context)), "0", f46551b, f46552c, f46553d, f46554e, f46555f, f46556g);
        return f46550a;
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
    private static java.lang.String m26494a(android.content.Context r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, java.lang.String r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 294
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.utils.C13292j.m26494a(android.content.Context, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean):java.lang.String");
    }

    /* renamed from: a */
    private static String m26493a(String str) {
        return "com.tencent.mm".equals(str) ? "WX" : TbsConfig.APP_QQ.equals(str) ? "QQ" : TbsConfig.APP_QZONE.equals(str) ? "QZ" : TbsConfig.APP_QB.equals(str) ? "QB" : "TRD";
    }

    /* renamed from: a */
    private static void m26492a(StringBuilder sb, String str, String str2) {
        sb.append(C2773a.f5664b);
        sb.append(str);
        sb.append("=");
        sb.append(str2);
    }

    /* renamed from: b */
    private static int m26491b(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        if (defaultDisplay != null) {
            return defaultDisplay.getWidth();
        }
        return -1;
    }

    /* renamed from: c */
    private static int m26490c(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        if (defaultDisplay != null) {
            return defaultDisplay.getHeight();
        }
        return -1;
    }

    /* renamed from: d */
    private static boolean m26489d(Context context) {
        if (f46557h) {
            return f46558i;
        }
        try {
            f46558i = (Math.min(m26491b(context), m26490c(context)) * 160) / m26488e(context) >= 700;
            f46557h = true;
            return f46558i;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: e */
    private static int m26488e(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        if (defaultDisplay == null) {
            return 160;
        }
        defaultDisplay.getMetrics(displayMetrics);
        return displayMetrics.densityDpi;
    }
}
