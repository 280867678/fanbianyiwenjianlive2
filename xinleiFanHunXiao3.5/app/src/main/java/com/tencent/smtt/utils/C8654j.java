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
import com.alipay.sdk.sys.C1031a;
import com.slzhibo.library.utils.ConstantUtils;
import com.tencent.smtt.sdk.TbsConfig;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.sdk.WebView;

/* renamed from: com.tencent.smtt.utils.j */
/* loaded from: classes9.dex */
public class C8654j {

    /* renamed from: a */
    private static String f4093a = null;

    /* renamed from: b */
    private static String f4094b = "GA";

    /* renamed from: c */
    private static String f4095c = "GE";

    /* renamed from: d */
    private static String f4096d = "9422";

    /* renamed from: e */
    private static String f4097e = "0";

    /* renamed from: f */
    private static String f4098f = "";

    /* renamed from: g */
    private static boolean f4099g = false;

    /* renamed from: h */
    private static boolean f4100h = false;

    /* renamed from: i */
    private static boolean f4101i = false;

    /* renamed from: a */
    private static String m295a() {
        return ConstantUtils.PLACEHOLDER_STR_ONE + Build.MODEL.replaceAll("[ |\\/|\\_|\\&|\\|]", "") + ConstantUtils.PLACEHOLDER_STR_ONE;
    }

    /* renamed from: a */
    public static String m294a(Context context) {
        if (!TextUtils.isEmpty(f4093a)) {
            return f4093a;
        }
        f4093a = m293a(context, String.valueOf(WebView.getTbsSDKVersion(context)), "0", f4094b, f4095c, f4096d, f4097e, f4098f, f4099g);
        return f4093a;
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
    private static String m293a(Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z) {
        String str8;
        String str9;
        String a;
        String str10;
        PackageManager.NameNotFoundException e;
        PackageInfo packageInfo;
        StringBuilder sb = new StringBuilder();
        String str11 = m290b(context) + "*" + m289c(context);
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
            String a2 = m292a(str8);
            String str12 = "PAD";
            str12 = "QB".equals(a2) ? "PHONE" : "PHONE";
            sb.append("QV");
            sb.append("=");
            sb.append("3");
            m291a(sb, "PL", "ADR");
            m291a(sb, "PR", a2);
            m291a(sb, "PP", str8);
            m291a(sb, "PPVN", str9);
            if (!TextUtils.isEmpty(str)) {
            }
            m291a(sb, "CO", "SYS");
            if (!TextUtils.isEmpty(str2)) {
            }
            m291a(sb, "PB", str4);
            m291a(sb, "VE", str3);
            m291a(sb, "DE", str12);
            m291a(sb, "CHID", !TextUtils.isEmpty(str6) ? "0" : str6);
            m291a(sb, "LCID", str5);
            a = m295a();
            a = new String(a.getBytes("UTF-8"), "ISO8859-1");
            if (!TextUtils.isEmpty(a)) {
            }
            m291a(sb, "RL", str11);
            str10 = Build.VERSION.RELEASE;
            str10 = new String(str10.getBytes("UTF-8"), "ISO8859-1");
            if (!TextUtils.isEmpty(str10)) {
            }
            m291a(sb, "API", Build.VERSION.SDK_INT + "");
            return sb.toString();
        }
        String a22 = m292a(str8);
        String str122 = "PAD";
        if ("QB".equals(a22) ? !m288d(context) : !z) {
        }
        sb.append("QV");
        sb.append("=");
        sb.append("3");
        m291a(sb, "PL", "ADR");
        m291a(sb, "PR", a22);
        m291a(sb, "PP", str8);
        m291a(sb, "PPVN", str9);
        if (!TextUtils.isEmpty(str)) {
            m291a(sb, "TBSVC", str);
        }
        m291a(sb, "CO", "SYS");
        if (!TextUtils.isEmpty(str2)) {
            m291a(sb, "COVC", str2);
        }
        m291a(sb, "PB", str4);
        m291a(sb, "VE", str3);
        m291a(sb, "DE", str122);
        m291a(sb, "CHID", !TextUtils.isEmpty(str6) ? "0" : str6);
        m291a(sb, "LCID", str5);
        a = m295a();
        try {
            a = new String(a.getBytes("UTF-8"), "ISO8859-1");
        } catch (Exception unused) {
        }
        if (!TextUtils.isEmpty(a)) {
            m291a(sb, "MO", a);
        }
        m291a(sb, "RL", str11);
        str10 = Build.VERSION.RELEASE;
        try {
            str10 = new String(str10.getBytes("UTF-8"), "ISO8859-1");
        } catch (Exception unused2) {
        }
        if (!TextUtils.isEmpty(str10)) {
            m291a(sb, "OS", str10);
        }
        m291a(sb, "API", Build.VERSION.SDK_INT + "");
        return sb.toString();
    }

    /* renamed from: a */
    private static String m292a(String str) {
        return TbsConfig.APP_WX.equals(str) ? "WX" : TbsConfig.APP_QQ.equals(str) ? "QQ" : TbsConfig.APP_QZONE.equals(str) ? "QZ" : TbsConfig.APP_QB.equals(str) ? "QB" : "TRD";
    }

    /* renamed from: a */
    private static void m291a(StringBuilder sb, String str, String str2) {
        sb.append(C1031a.f565b);
        sb.append(str);
        sb.append("=");
        sb.append(str2);
    }

    /* renamed from: b */
    private static int m290b(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        if (defaultDisplay != null) {
            return defaultDisplay.getWidth();
        }
        return -1;
    }

    /* renamed from: c */
    private static int m289c(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        if (defaultDisplay != null) {
            return defaultDisplay.getHeight();
        }
        return -1;
    }

    /* renamed from: d */
    private static boolean m288d(Context context) {
        if (f4100h) {
            return f4101i;
        }
        try {
            f4101i = (Math.min(m290b(context), m289c(context)) * TbsListener.ErrorCode.STARTDOWNLOAD_1) / m287e(context) >= 700;
            f4100h = true;
            return f4101i;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: e */
    private static int m287e(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        if (defaultDisplay == null) {
            return TbsListener.ErrorCode.STARTDOWNLOAD_1;
        }
        defaultDisplay.getMetrics(displayMetrics);
        return displayMetrics.densityDpi;
    }
}
