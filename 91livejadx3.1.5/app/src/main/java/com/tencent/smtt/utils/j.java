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

/* loaded from: classes3.dex */
public class j {

    /* renamed from: a  reason: collision with root package name */
    private static String f985a = null;

    /* renamed from: b  reason: collision with root package name */
    private static String f986b = "GA";
    private static String c = "GE";
    private static String d = "9422";
    private static String e = "0";
    private static String f = "";
    private static boolean g;
    private static boolean h;
    private static boolean i;

    private static String a() {
        return ConstantUtils.PLACEHOLDER_STR_ONE + Build.MODEL.replaceAll("[ |\\/|\\_|\\&|\\|]", "") + ConstantUtils.PLACEHOLDER_STR_ONE;
    }

    public static String a(Context context) {
        if (!TextUtils.isEmpty(f985a)) {
            return f985a;
        }
        f985a = a(context, String.valueOf(WebView.getTbsSDKVersion(context)), "0", f986b, c, d, e, f, g);
        return f985a;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(26:2|(2:48|3)|(3:50|4|(1:6)(1:7))|12|(1:17)|18|(1:20)|21|(1:23)|24|(1:26)(1:27)|28|46|29|30|32|(1:34)|35|44|36|37|39|(1:41)|42|43|(1:(0))) */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0125  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String a(Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z) {
        String str8;
        String str9;
        String a2;
        String str10;
        PackageManager.NameNotFoundException e2;
        PackageInfo packageInfo;
        StringBuilder sb = new StringBuilder();
        String str11 = b(context) + Marker.ANY_MARKER + c(context);
        try {
            ApplicationInfo applicationInfo = context.getApplicationContext().getApplicationInfo();
            packageInfo = context.getPackageManager().getPackageInfo(applicationInfo.packageName, 0);
            str8 = applicationInfo.packageName;
        } catch (PackageManager.NameNotFoundException e3) {
            e2 = e3;
            str8 = "";
        }
        try {
            str9 = !TextUtils.isEmpty(str7) ? str7 : packageInfo.versionName;
        } catch (PackageManager.NameNotFoundException e4) {
            e2 = e4;
            e2.printStackTrace();
            str9 = "";
            String a3 = a(str8);
            String str12 = "PAD";
            str12 = "QB".equals(a3) ? "PHONE" : "PHONE";
            sb.append("QV");
            sb.append(SimpleComparison.EQUAL_TO_OPERATION);
            sb.append("3");
            a(sb, "PL", "ADR");
            a(sb, "PR", a3);
            a(sb, "PP", str8);
            a(sb, "PPVN", str9);
            if (!TextUtils.isEmpty(str)) {
            }
            a(sb, "CO", "SYS");
            if (!TextUtils.isEmpty(str2)) {
            }
            a(sb, "PB", str4);
            a(sb, "VE", str3);
            a(sb, "DE", str12);
            a(sb, "CHID", !TextUtils.isEmpty(str6) ? "0" : str6);
            a(sb, "LCID", str5);
            a2 = a();
            a2 = new String(a2.getBytes(Key.STRING_CHARSET_NAME), "ISO8859-1");
            if (!TextUtils.isEmpty(a2)) {
            }
            a(sb, "RL", str11);
            str10 = Build.VERSION.RELEASE;
            str10 = new String(str10.getBytes(Key.STRING_CHARSET_NAME), "ISO8859-1");
            if (!TextUtils.isEmpty(str10)) {
            }
            a(sb, "API", Build.VERSION.SDK_INT + "");
            return sb.toString();
        }
        String a32 = a(str8);
        String str122 = "PAD";
        if ("QB".equals(a32) ? !d(context) : !z) {
        }
        sb.append("QV");
        sb.append(SimpleComparison.EQUAL_TO_OPERATION);
        sb.append("3");
        a(sb, "PL", "ADR");
        a(sb, "PR", a32);
        a(sb, "PP", str8);
        a(sb, "PPVN", str9);
        if (!TextUtils.isEmpty(str)) {
            a(sb, "TBSVC", str);
        }
        a(sb, "CO", "SYS");
        if (!TextUtils.isEmpty(str2)) {
            a(sb, "COVC", str2);
        }
        a(sb, "PB", str4);
        a(sb, "VE", str3);
        a(sb, "DE", str122);
        a(sb, "CHID", !TextUtils.isEmpty(str6) ? "0" : str6);
        a(sb, "LCID", str5);
        a2 = a();
        a2 = new String(a2.getBytes(Key.STRING_CHARSET_NAME), "ISO8859-1");
        if (!TextUtils.isEmpty(a2)) {
            a(sb, "MO", a2);
        }
        a(sb, "RL", str11);
        str10 = Build.VERSION.RELEASE;
        str10 = new String(str10.getBytes(Key.STRING_CHARSET_NAME), "ISO8859-1");
        if (!TextUtils.isEmpty(str10)) {
            a(sb, "OS", str10);
        }
        a(sb, "API", Build.VERSION.SDK_INT + "");
        return sb.toString();
    }

    private static String a(String str) {
        return TbsConfig.APP_WX.equals(str) ? "WX" : TbsConfig.APP_QQ.equals(str) ? "QQ" : TbsConfig.APP_QZONE.equals(str) ? "QZ" : TbsConfig.APP_QB.equals(str) ? "QB" : "TRD";
    }

    private static void a(StringBuilder sb, String str, String str2) {
        sb.append("&");
        sb.append(str);
        sb.append(SimpleComparison.EQUAL_TO_OPERATION);
        sb.append(str2);
    }

    private static int b(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        if (defaultDisplay != null) {
            return defaultDisplay.getWidth();
        }
        return -1;
    }

    private static int c(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        if (defaultDisplay != null) {
            return defaultDisplay.getHeight();
        }
        return -1;
    }

    private static boolean d(Context context) {
        if (h) {
            return i;
        }
        try {
            i = (Math.min(b(context), c(context)) * TbsListener.ErrorCode.STARTDOWNLOAD_1) / e(context) >= 700;
            h = true;
            return i;
        } catch (Throwable unused) {
            return false;
        }
    }

    private static int e(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        if (defaultDisplay == null) {
            return TbsListener.ErrorCode.STARTDOWNLOAD_1;
        }
        defaultDisplay.getMetrics(displayMetrics);
        return displayMetrics.densityDpi;
    }
}
