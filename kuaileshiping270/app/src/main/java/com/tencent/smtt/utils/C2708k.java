package com.tencent.smtt.utils;

import android.content.Context;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.google.android.exoplayer2.util.FlacStreamMetadata;
import com.tencent.smtt.sdk.TbsConfig;
import com.tencent.smtt.sdk.WebView;

/* renamed from: com.tencent.smtt.utils.k */
/* loaded from: classes4.dex */
public class C2708k {

    /* renamed from: a */
    public static String f2091a = null;

    /* renamed from: b */
    public static String f2092b = "GA";

    /* renamed from: c */
    public static String f2093c = "GE";

    /* renamed from: d */
    public static String f2094d = "9422";

    /* renamed from: e */
    public static String f2095e = "0";

    /* renamed from: f */
    public static String f2096f = "";

    /* renamed from: g */
    public static boolean f2097g;

    /* renamed from: h */
    public static boolean f2098h;

    /* renamed from: i */
    public static boolean f2099i;

    /* renamed from: a */
    public static String m101a(Context context) {
        return m100a(context, "0");
    }

    /* renamed from: a */
    public static String m100a(Context context, String str) {
        if (!TextUtils.isEmpty(f2091a)) {
            return f2091a;
        }
        String a = m99a(context, String.valueOf(WebView.getTbsSDKVersion(context)), str, f2092b, f2093c, f2094d, f2095e, f2096f, f2097g);
        f2091a = a;
        return a;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x011c  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m99a(android.content.Context r12, java.lang.String r13, java.lang.String r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, java.lang.String r18, java.lang.String r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 316
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.utils.C2708k.m99a(android.content.Context, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean):java.lang.String");
    }

    /* renamed from: a */
    public static String m98a(String str) {
        return TbsConfig.APP_WX.equals(str) ? "WX" : TbsConfig.APP_QQ.equals(str) ? "QQ" : TbsConfig.APP_QZONE.equals(str) ? "QZ" : TbsConfig.APP_QB.equals(str) ? "QB" : "TRD";
    }

    /* renamed from: a */
    public static void m97a(StringBuilder sb, String str, String str2) {
        sb.append("&");
        sb.append(str);
        sb.append(FlacStreamMetadata.SEPARATOR);
        sb.append(str2);
    }

    /* renamed from: b */
    public static int m96b(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        if (defaultDisplay != null) {
            return defaultDisplay.getWidth();
        }
        return -1;
    }

    /* renamed from: c */
    public static int m95c(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        if (defaultDisplay != null) {
            return defaultDisplay.getHeight();
        }
        return -1;
    }

    /* renamed from: d */
    public static String m94d(Context context) {
        String d = C2717q.m40d(context);
        return " " + d.replaceAll("[ |\\/|\\_|\\&|\\|]", "") + " ";
    }

    /* renamed from: e */
    public static boolean m93e(Context context) {
        if (f2098h) {
            return f2099i;
        }
        try {
            boolean z = (Math.min(m96b(context), m95c(context)) * 160) / m92f(context) >= 700;
            f2099i = z;
            f2098h = true;
            return z;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: f */
    public static int m92f(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        if (defaultDisplay == null) {
            return 160;
        }
        defaultDisplay.getMetrics(displayMetrics);
        return displayMetrics.densityDpi;
    }
}
