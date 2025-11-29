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
import com.bumptech.glide.load.Key;
import com.j256.ormlite.stmt.query.SimpleComparison;
import com.slzhibo.library.utils.ConstantUtils;
import com.tencent.smtt.sdk.TbsConfig;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.sdk.WebView;
import org.slf4j.Marker;

/* renamed from: com.tencent.smtt.utils.j */
public class C4753j {

    /* renamed from: a */
    private static String f2843a = null;

    /* renamed from: b */
    private static String f2844b = "GA";

    /* renamed from: c */
    private static String f2845c = "GE";

    /* renamed from: d */
    private static String f2846d = "9422";

    /* renamed from: e */
    private static String f2847e = "0";

    /* renamed from: f */
    private static String f2848f = "";

    /* renamed from: g */
    private static boolean f2849g;

    /* renamed from: h */
    private static boolean f2850h;

    /* renamed from: i */
    private static boolean f2851i;

    /* renamed from: a */
    private static String m3085a() {
        return ConstantUtils.PLACEHOLDER_STR_ONE + Build.MODEL.replaceAll("[ |\\/|\\_|\\&|\\|]", "") + ConstantUtils.PLACEHOLDER_STR_ONE;
    }

    /* renamed from: a */
    public static String m3086a(Context context) {
        if (!TextUtils.isEmpty(f2843a)) {
            return f2843a;
        }
        f2843a = m3087a(context, String.valueOf(WebView.getTbsSDKVersion(context)), "0", f2844b, f2845c, f2846d, f2847e, f2848f, f2849g);
        return f2843a;
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x00a4  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x00ba  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x00db  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x00df  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0105  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x0125  */
    /* renamed from: a */
    private static String m3087a(Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z) {
        String str8;
        String str9;
        String a;
        String str10;
        PackageManager.NameNotFoundException e;
        StringBuilder sb = new StringBuilder();
        String str11 = m3090b(context) + Marker.ANY_MARKER + m3091c(context);
        try {
            ApplicationInfo applicationInfo = context.getApplicationContext().getApplicationInfo();
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(applicationInfo.packageName, 0);
            str8 = applicationInfo.packageName;
            try {
                str9 = !TextUtils.isEmpty(str7) ? str7 : packageInfo.versionName;
            } catch (PackageManager.NameNotFoundException e2) {
                e = e2;
                e.printStackTrace();
                str9 = "";
                String a2 = m3088a(str8);
                String str12 = "PAD";
                str12 = "PHONE";
                sb.append("QV");
                sb.append(SimpleComparison.EQUAL_TO_OPERATION);
                sb.append("3");
                m3089a(sb, "PL", "ADR");
                m3089a(sb, "PR", a2);
                m3089a(sb, "PP", str8);
                m3089a(sb, "PPVN", str9);
                if (!TextUtils.isEmpty(str)) {
                }
                m3089a(sb, "CO", "SYS");
                if (!TextUtils.isEmpty(str2)) {
                }
                m3089a(sb, "PB", str4);
                m3089a(sb, "VE", str3);
                m3089a(sb, "DE", str12);
                m3089a(sb, "CHID", TextUtils.isEmpty(str6) ? "0" : str6);
                m3089a(sb, "LCID", str5);
                a = m3085a();
                a = new String(a.getBytes(Key.STRING_CHARSET_NAME), "ISO8859-1");
                if (!TextUtils.isEmpty(a)) {
                }
                m3089a(sb, "RL", str11);
                str10 = Build.VERSION.RELEASE;
                str10 = new String(str10.getBytes(Key.STRING_CHARSET_NAME), "ISO8859-1");
                if (!TextUtils.isEmpty(str10)) {
                }
                m3089a(sb, "API", Build.VERSION.SDK_INT + "");
                return sb.toString();
            }
        } catch (PackageManager.NameNotFoundException e3) {
            e = e3;
            str8 = "";
            e.printStackTrace();
            str9 = "";
            String a22 = m3088a(str8);
            String str122 = "PAD";
            str122 = "PHONE";
            sb.append("QV");
            sb.append(SimpleComparison.EQUAL_TO_OPERATION);
            sb.append("3");
            m3089a(sb, "PL", "ADR");
            m3089a(sb, "PR", a22);
            m3089a(sb, "PP", str8);
            m3089a(sb, "PPVN", str9);
            if (!TextUtils.isEmpty(str)) {
            }
            m3089a(sb, "CO", "SYS");
            if (!TextUtils.isEmpty(str2)) {
            }
            m3089a(sb, "PB", str4);
            m3089a(sb, "VE", str3);
            m3089a(sb, "DE", str122);
            m3089a(sb, "CHID", TextUtils.isEmpty(str6) ? "0" : str6);
            m3089a(sb, "LCID", str5);
            a = m3085a();
            a = new String(a.getBytes(Key.STRING_CHARSET_NAME), "ISO8859-1");
            if (!TextUtils.isEmpty(a)) {
            }
            m3089a(sb, "RL", str11);
            str10 = Build.VERSION.RELEASE;
            str10 = new String(str10.getBytes(Key.STRING_CHARSET_NAME), "ISO8859-1");
            if (!TextUtils.isEmpty(str10)) {
            }
            m3089a(sb, "API", Build.VERSION.SDK_INT + "");
            return sb.toString();
        }
        String a222 = m3088a(str8);
        String str1222 = "PAD";
        if (!"QB".equals(a222) ? !m3092d(context) : !z) {
            str1222 = "PHONE";
        }
        sb.append("QV");
        sb.append(SimpleComparison.EQUAL_TO_OPERATION);
        sb.append("3");
        m3089a(sb, "PL", "ADR");
        m3089a(sb, "PR", a222);
        m3089a(sb, "PP", str8);
        m3089a(sb, "PPVN", str9);
        if (!TextUtils.isEmpty(str)) {
            m3089a(sb, "TBSVC", str);
        }
        m3089a(sb, "CO", "SYS");
        if (!TextUtils.isEmpty(str2)) {
            m3089a(sb, "COVC", str2);
        }
        m3089a(sb, "PB", str4);
        m3089a(sb, "VE", str3);
        m3089a(sb, "DE", str1222);
        m3089a(sb, "CHID", TextUtils.isEmpty(str6) ? "0" : str6);
        m3089a(sb, "LCID", str5);
        a = m3085a();
        try {
            a = new String(a.getBytes(Key.STRING_CHARSET_NAME), "ISO8859-1");
        } catch (Exception unused) {
        }
        if (!TextUtils.isEmpty(a)) {
            m3089a(sb, "MO", a);
        }
        m3089a(sb, "RL", str11);
        str10 = Build.VERSION.RELEASE;
        try {
            str10 = new String(str10.getBytes(Key.STRING_CHARSET_NAME), "ISO8859-1");
        } catch (Exception unused2) {
        }
        if (!TextUtils.isEmpty(str10)) {
            m3089a(sb, "OS", str10);
        }
        m3089a(sb, "API", Build.VERSION.SDK_INT + "");
        return sb.toString();
    }

    /* renamed from: a */
    private static String m3088a(String str) {
        return TbsConfig.APP_WX.equals(str) ? "WX" : TbsConfig.APP_QQ.equals(str) ? "QQ" : TbsConfig.APP_QZONE.equals(str) ? "QZ" : TbsConfig.APP_QB.equals(str) ? "QB" : "TRD";
    }

    /* renamed from: a */
    private static void m3089a(StringBuilder sb, String str, String str2) {
        sb.append("&");
        sb.append(str);
        sb.append(SimpleComparison.EQUAL_TO_OPERATION);
        sb.append(str2);
    }

    /* renamed from: b */
    private static int m3090b(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        if (defaultDisplay != null) {
            return defaultDisplay.getWidth();
        }
        return -1;
    }

    /* renamed from: c */
    private static int m3091c(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        if (defaultDisplay != null) {
            return defaultDisplay.getHeight();
        }
        return -1;
    }

    /* renamed from: d */
    private static boolean m3092d(Context context) {
        if (f2850h) {
            return f2851i;
        }
        try {
            f2851i = (Math.min(m3090b(context), m3091c(context)) * TbsListener.ErrorCode.STARTDOWNLOAD_1) / m3093e(context) >= 700;
            f2850h = true;
            return f2851i;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: e */
    private static int m3093e(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        if (defaultDisplay == null) {
            return TbsListener.ErrorCode.STARTDOWNLOAD_1;
        }
        defaultDisplay.getMetrics(displayMetrics);
        return displayMetrics.densityDpi;
    }
}
