package com.tencent.smtt.utils;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.alipay.sdk.sys.C1031a;
import com.slzhibo.library.utils.ConstantUtils;
import com.tencent.smtt.sdk.TbsConfig;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.sdk.WebView;

/* renamed from: com.tencent.smtt.utils.j */
/* loaded from: classes12.dex */
public class C8648j {

    /* renamed from: a */
    private static String f4095a = null;

    /* renamed from: b */
    private static String f4096b = "GA";

    /* renamed from: c */
    private static String f4097c = "GE";

    /* renamed from: d */
    private static String f4098d = "9422";

    /* renamed from: e */
    private static String f4099e = "0";

    /* renamed from: f */
    private static String f4100f = "";

    /* renamed from: g */
    private static boolean f4101g;

    /* renamed from: h */
    private static boolean f4102h;

    /* renamed from: i */
    private static boolean f4103i;

    /* renamed from: a */
    private static String m422a() {
        return ConstantUtils.PLACEHOLDER_STR_ONE + Build.MODEL.replaceAll("[ |\\/|\\_|\\&|\\|]", "") + ConstantUtils.PLACEHOLDER_STR_ONE;
    }

    /* renamed from: a */
    public static String m421a(Context context) {
        if (!TextUtils.isEmpty(f4095a)) {
            return f4095a;
        }
        f4095a = m420a(context, String.valueOf(WebView.getTbsSDKVersion(context)), "0", f4096b, f4097c, f4098d, f4099e, f4100f, f4101g);
        return f4095a;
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
    private static java.lang.String m420a(android.content.Context r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, java.lang.String r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 298
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.utils.C8648j.m420a(android.content.Context, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean):java.lang.String");
    }

    /* renamed from: a */
    private static String m419a(String str) {
        return TbsConfig.APP_WX.equals(str) ? "WX" : TbsConfig.APP_QQ.equals(str) ? "QQ" : TbsConfig.APP_QZONE.equals(str) ? "QZ" : TbsConfig.APP_QB.equals(str) ? "QB" : "TRD";
    }

    /* renamed from: a */
    private static void m418a(StringBuilder sb, String str, String str2) {
        sb.append(C1031a.f565b);
        sb.append(str);
        sb.append("=");
        sb.append(str2);
    }

    /* renamed from: b */
    private static int m417b(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        if (defaultDisplay != null) {
            return defaultDisplay.getWidth();
        }
        return -1;
    }

    /* renamed from: c */
    private static int m416c(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        if (defaultDisplay != null) {
            return defaultDisplay.getHeight();
        }
        return -1;
    }

    /* renamed from: d */
    private static boolean m415d(Context context) {
        if (f4102h) {
            return f4103i;
        }
        try {
            f4103i = (Math.min(m417b(context), m416c(context)) * TbsListener.ErrorCode.STARTDOWNLOAD_1) / m414e(context) >= 700;
            f4102h = true;
            return f4103i;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: e */
    private static int m414e(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        if (defaultDisplay == null) {
            return TbsListener.ErrorCode.STARTDOWNLOAD_1;
        }
        defaultDisplay.getMetrics(displayMetrics);
        return displayMetrics.densityDpi;
    }
}
