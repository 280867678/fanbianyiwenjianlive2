package com.tencent.smtt.utils;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.slzhibo.library.utils.ConstantUtils;
import com.tencent.smtt.sdk.TbsConfig;
import com.tencent.smtt.sdk.WebView;

/* renamed from: com.tencent.smtt.utils.j */
/* loaded from: classes2.dex */
public class C3816j {

    /* renamed from: a */
    public static String f11498a = null;

    /* renamed from: b */
    public static String f11499b = "GA";

    /* renamed from: c */
    public static String f11500c = "GE";

    /* renamed from: d */
    public static String f11501d = "9422";

    /* renamed from: e */
    public static String f11502e = "0";

    /* renamed from: f */
    public static String f11503f = "";

    /* renamed from: g */
    public static boolean f11504g = false;

    /* renamed from: h */
    public static boolean f11505h = false;

    /* renamed from: i */
    public static boolean f11506i = false;

    /* renamed from: a */
    public static String m11235a() {
        return ConstantUtils.PLACEHOLDER_STR_ONE + Build.MODEL.replaceAll("[ |\\/|\\_|\\&|\\|]", "") + ConstantUtils.PLACEHOLDER_STR_ONE;
    }

    /* renamed from: a */
    public static String m11234a(Context context) {
        if (!TextUtils.isEmpty(f11498a)) {
            return f11498a;
        }
        f11498a = m11233a(context, String.valueOf(WebView.getTbsSDKVersion(context)), "0", f11499b, f11500c, f11501d, f11502e, f11503f, f11504g);
        return f11498a;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x010a  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m11233a(android.content.Context r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, java.lang.String r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 298
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.utils.C3816j.m11233a(android.content.Context, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean):java.lang.String");
    }

    /* renamed from: a */
    public static String m11232a(String str) {
        return TbsConfig.APP_WX.equals(str) ? "WX" : TbsConfig.APP_QQ.equals(str) ? "QQ" : TbsConfig.APP_QZONE.equals(str) ? "QZ" : TbsConfig.APP_QB.equals(str) ? "QB" : "TRD";
    }

    /* renamed from: a */
    public static void m11231a(StringBuilder sb, String str, String str2) {
        sb.append("&");
        sb.append(str);
        sb.append("=");
        sb.append(str2);
    }

    /* renamed from: b */
    public static int m11230b(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        if (defaultDisplay != null) {
            return defaultDisplay.getWidth();
        }
        return -1;
    }

    /* renamed from: c */
    public static int m11229c(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        if (defaultDisplay != null) {
            return defaultDisplay.getHeight();
        }
        return -1;
    }

    /* renamed from: d */
    public static boolean m11228d(Context context) {
        if (f11505h) {
            return f11506i;
        }
        try {
            f11506i = (Math.min(m11230b(context), m11229c(context)) * 160) / m11227e(context) >= 700;
            f11505h = true;
            return f11506i;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: e */
    public static int m11227e(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        if (defaultDisplay == null) {
            return 160;
        }
        defaultDisplay.getMetrics(displayMetrics);
        return displayMetrics.densityDpi;
    }
}
