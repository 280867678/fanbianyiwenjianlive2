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

/* loaded from: classes2.dex */
public class j {

    /* renamed from: a  reason: collision with root package name */
    public static String f7358a = null;

    /* renamed from: b  reason: collision with root package name */
    public static String f7359b = "GA";

    /* renamed from: c  reason: collision with root package name */
    public static String f7360c = "GE";

    /* renamed from: d  reason: collision with root package name */
    public static String f7361d = "9422";

    /* renamed from: e  reason: collision with root package name */
    public static String f7362e = "0";

    /* renamed from: f  reason: collision with root package name */
    public static String f7363f = "";

    /* renamed from: g  reason: collision with root package name */
    public static boolean f7364g = false;

    /* renamed from: h  reason: collision with root package name */
    public static boolean f7365h = false;

    /* renamed from: i  reason: collision with root package name */
    public static boolean f7366i = false;

    public static String a() {
        return ConstantUtils.PLACEHOLDER_STR_ONE + Build.MODEL.replaceAll("[ |\\/|\\_|\\&|\\|]", "") + ConstantUtils.PLACEHOLDER_STR_ONE;
    }

    public static String a(Context context) {
        if (!TextUtils.isEmpty(f7358a)) {
            return f7358a;
        }
        f7358a = a(context, String.valueOf(WebView.getTbsSDKVersion(context)), "0", f7359b, f7360c, f7361d, f7362e, f7363f, f7364g);
        return f7358a;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x010a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String a(android.content.Context r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, java.lang.String r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 298
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.utils.j.a(android.content.Context, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean):java.lang.String");
    }

    public static String a(String str) {
        return TbsConfig.APP_WX.equals(str) ? "WX" : TbsConfig.APP_QQ.equals(str) ? "QQ" : TbsConfig.APP_QZONE.equals(str) ? "QZ" : TbsConfig.APP_QB.equals(str) ? "QB" : "TRD";
    }

    public static void a(StringBuilder sb, String str, String str2) {
        sb.append("&");
        sb.append(str);
        sb.append("=");
        sb.append(str2);
    }

    public static int b(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        if (defaultDisplay != null) {
            return defaultDisplay.getWidth();
        }
        return -1;
    }

    public static int c(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        if (defaultDisplay != null) {
            return defaultDisplay.getHeight();
        }
        return -1;
    }

    public static boolean d(Context context) {
        if (f7365h) {
            return f7366i;
        }
        try {
            f7366i = (Math.min(b(context), c(context)) * 160) / e(context) >= 700;
            f7365h = true;
            return f7366i;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static int e(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        if (defaultDisplay == null) {
            return 160;
        }
        defaultDisplay.getMetrics(displayMetrics);
        return displayMetrics.densityDpi;
    }
}
