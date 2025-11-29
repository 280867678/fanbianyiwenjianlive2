package com.tencent.smtt.utils;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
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
    */
    public static String m11233a(Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z) {
        String str8;
        String str9;
        String a;
        String str10;
        PackageManager.NameNotFoundException e;
        PackageInfo packageInfo;
        StringBuilder sb = new StringBuilder();
        String str11 = m11230b(context) + "*" + m11229c(context);
        try {
            ApplicationInfo applicationInfo = context.getApplicationContext().getApplicationInfo();
            packageInfo = context.getPackageManager().getPackageInfo(applicationInfo.packageName, 0);
            str8 = applicationInfo.packageName;
        } catch (PackageManager.NameNotFoundException e2) {
            e = e2;
            str8 = "";
        }
        try {
            str9 = !TextUtils.isEmpty(str7) ? str7 : packageInfo.versionName;
        } catch (PackageManager.NameNotFoundException e3) {
            e = e3;
            e.printStackTrace();
            str9 = "";
            String a2 = m11232a(str8);
            String str12 = "PAD";
            str12 = "QB".equals(a2) ? "PHONE" : "PHONE";
            sb.append("QV");
            sb.append("=");
            sb.append("3");
            m11231a(sb, "PL", "ADR");
            m11231a(sb, "PR", a2);
            m11231a(sb, "PP", str8);
            m11231a(sb, "PPVN", str9);
            if (!TextUtils.isEmpty(str)) {
            }
            m11231a(sb, "CO", "SYS");
            if (!TextUtils.isEmpty(str2)) {
            }
            m11231a(sb, "PB", str4);
            m11231a(sb, "VE", str3);
            m11231a(sb, "DE", str12);
            m11231a(sb, "CHID", !TextUtils.isEmpty(str6) ? "0" : str6);
            m11231a(sb, "LCID", str5);
            a = m11235a();
            a = new String(a.getBytes("UTF-8"), "ISO8859-1");
            if (!TextUtils.isEmpty(a)) {
            }
            m11231a(sb, "RL", str11);
            str10 = Build.VERSION.RELEASE;
            str10 = new String(str10.getBytes("UTF-8"), "ISO8859-1");
            if (!TextUtils.isEmpty(str10)) {
            }
            m11231a(sb, "API", Build.VERSION.SDK_INT + "");
            return sb.toString();
        }
        String a22 = m11232a(str8);
        String str122 = "PAD";
        if ("QB".equals(a22) ? !m11228d(context) : !z) {
        }
        sb.append("QV");
        sb.append("=");
        sb.append("3");
        m11231a(sb, "PL", "ADR");
        m11231a(sb, "PR", a22);
        m11231a(sb, "PP", str8);
        m11231a(sb, "PPVN", str9);
        if (!TextUtils.isEmpty(str)) {
            m11231a(sb, "TBSVC", str);
        }
        m11231a(sb, "CO", "SYS");
        if (!TextUtils.isEmpty(str2)) {
            m11231a(sb, "COVC", str2);
        }
        m11231a(sb, "PB", str4);
        m11231a(sb, "VE", str3);
        m11231a(sb, "DE", str122);
        m11231a(sb, "CHID", !TextUtils.isEmpty(str6) ? "0" : str6);
        m11231a(sb, "LCID", str5);
        a = m11235a();
        try {
            a = new String(a.getBytes("UTF-8"), "ISO8859-1");
        } catch (Exception unused) {
        }
        if (!TextUtils.isEmpty(a)) {
            m11231a(sb, "MO", a);
        }
        m11231a(sb, "RL", str11);
        str10 = Build.VERSION.RELEASE;
        try {
            str10 = new String(str10.getBytes("UTF-8"), "ISO8859-1");
        } catch (Exception unused2) {
        }
        if (!TextUtils.isEmpty(str10)) {
            m11231a(sb, "OS", str10);
        }
        m11231a(sb, "API", Build.VERSION.SDK_INT + "");
        return sb.toString();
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
