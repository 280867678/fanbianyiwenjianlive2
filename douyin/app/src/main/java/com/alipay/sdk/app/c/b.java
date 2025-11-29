package com.alipay.sdk.app.c;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.os.Build;
import android.text.TextUtils;
import c.a.b.j.c;
import com.alipay.sdk.app.c.a;
import com.alipay.sdk.util.e;
import com.alipay.sdk.util.l;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.UUID;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class b {
    public static final String A = "H5PayNetworkError";
    public static final String A0 = "out_trade_no";
    public static final String B = "H5AuthNetworkError";
    public static final String B0 = "trade_no";
    public static final String C = "SSLError";
    public static final String C0 = "biz_content";
    public static final String D = "SSLProceed";
    public static final String D0 = "app_id";
    public static final String E = "SSLDenied";
    public static final String F = "H5PayDataAnalysisError";
    public static final String G = "H5AuthDataAnalysisError";
    public static final String H = "PublicKeyUnmatch";
    public static final String I = "ClientBindFailed";
    public static final String J = "TriDesEncryptError";
    public static final String K = "TriDesDecryptError";
    public static final String L = "ClientBindException";
    public static final String M = "SaveTradeTokenError";
    public static final String N = "ClientBindServiceFailed";
    public static final String O = "TryStartServiceEx";
    public static final String P = "BindWaitTimeoutEx";
    public static final String Q = "CheckClientExistEx";
    public static final String R = "CheckClientSignEx";
    public static final String S = "GetInstalledAppEx";
    public static final String T = "ParserTidClientKeyEx";
    public static final String U = "PgApiInvoke";
    public static final String V = "PgBindStarting";
    public static final String W = "PgBinded";
    public static final String X = "PgBindEnd";
    public static final String Y = "PgBindPay";
    public static final String Z = "PgReturn";
    public static final String a0 = "PgReturnV";
    public static final String b0 = "PgWltVer";
    public static final String c0 = "PgOpenStarting";
    public static final String d0 = "ErrIntentEx";
    public static final String e0 = "ErrActNull";
    public static final String f0 = "ErrActNull";
    public static final String g0 = "GetInstalledAppEx";
    public static final String h0 = "StartLaunchAppTransEx";
    public static final String i0 = "CheckLaunchAppExistEx";
    public static final String j0 = "LogCurrentAppLaunchSwitch";
    public static final String k = "net";
    public static final String k0 = "LogCurrentQueryTime";
    public static final String l = "biz";
    public static final String l0 = "LogCalledPackage";
    public static final String m = "cp";
    public static final String m0 = "LogBindCalledH5";
    public static final String n = "auth";
    public static final String n0 = "LogCalledH5";
    public static final String o = "third";
    public static final String o0 = "LogHkLoginByIntent";
    public static final String p = "tid";
    public static final String p0 = "SchemePayWrongHashEx";
    public static final String q = "wlt";
    public static final String q0 = "LogAppLaunchSwitchEnabled";
    public static final String r = "FormatResultEx";
    public static final String r0 = "H5CbUrlEmpty";
    public static final String s = "GetApdidEx";
    public static final String s0 = "H5CbEx";
    public static final String t = "GetApdidNull";
    public static final String t0 = "BuildSchemePayUriError";
    public static final String u = "GetApdidTimeout";
    public static final String u0 = "StartActivityEx";
    public static final String v = "GetUtdidEx";
    public static final String v0 = "JSONEx";
    public static final String w = "GetPackageInfoEx";
    public static final String w0 = "ParseBundleSerializableError";
    public static final String x = "NotIncludeSignatures";
    public static final String x0 = "ParseSchemeQueryError";
    public static final String y = "GetInstalledPackagesEx";
    public static final String y0 = "tid_context_null";
    public static final String z = "GetPublicKeyFromSignEx";
    public static final String z0 = "partner";

    /* renamed from: a  reason: collision with root package name */
    private String f3163a;

    /* renamed from: b  reason: collision with root package name */
    private String f3164b;

    /* renamed from: c  reason: collision with root package name */
    private String f3165c;

    /* renamed from: d  reason: collision with root package name */
    private String f3166d;
    private String e;
    private String f;
    private String g;
    private String h = "";
    private String i = "";
    private String j;

    public b(Context context, boolean z2) {
        context = context != null ? context.getApplicationContext() : context;
        this.f3163a = c();
        this.f3165c = a(context);
        this.f3166d = a(z2 ? 0L : a.c.a(context));
        this.e = e();
        this.f = b(context);
        this.g = "-";
        this.j = "-";
    }

    private boolean a() {
        return TextUtils.isEmpty(this.i);
    }

    private synchronized void c(String str, String str2, String str3) {
        e.d(c.a.b.c.a.x, String.format("err %s %s %s", str, str2, str3));
        String str4 = "";
        if (!TextUtils.isEmpty(this.i)) {
            str4 = str4 + "^";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str4);
        Object[] objArr = new Object[4];
        objArr[0] = str;
        objArr[1] = str2;
        objArr[2] = TextUtils.isEmpty(str3) ? "-" : b(str3);
        objArr[3] = b(b());
        sb.append(String.format("%s,%s,%s,%s", objArr));
        this.i += sb.toString();
    }

    private synchronized void d(String str, String str2, String str3) {
        e.b(c.a.b.c.a.x, String.format("event %s %s %s", str, str2, str3));
        String str4 = "";
        if (!TextUtils.isEmpty(this.h)) {
            str4 = str4 + "^";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str4);
        Object[] objArr = new Object[4];
        objArr[0] = TextUtils.isEmpty(str) ? "-" : b(str);
        objArr[1] = b(str2);
        objArr[2] = b(str3);
        objArr[3] = b(b());
        sb.append(String.format("%s,%s,%s,-,-,-,-,-,-,-,-,-,-,%s", objArr));
        this.h += sb.toString();
    }

    private static String e() {
        return String.format("%s,%s,-,-,-", b(c.a(c.a.b.i.b.d().a()).a()), b(c.a.b.i.b.d().c()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(String str, String str2, String str3) {
        d("", str, str2 + "|" + str3);
    }

    private static String b() {
        return new SimpleDateFormat("HH:mm:ss:SSS", Locale.getDefault()).format(new Date());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(String str, String str2, Throwable th) {
        c(str, str2, a(th));
    }

    private static String b(String str) {
        return TextUtils.isEmpty(str) ? "" : str.replace("[", "【").replace("]", "】").replace("(", "（").replace(")", "）").replace(",", "，").replace("^", "~").replace("#", "＃");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(String str, String str2, Throwable th, String str3) {
        String a2 = a(th);
        c(str, str2, str3 + ": " + a2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(String str, String str2, String str3) {
        c(str, str2, str3);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(String str, String str2) {
        d("", str, str2);
    }

    private static String a(Throwable th) {
        if (th == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        try {
            stringBuffer.append(th.getClass().getName());
            stringBuffer.append(":");
            stringBuffer.append(th.getMessage());
            stringBuffer.append(" 》 ");
            StackTraceElement[] stackTrace = th.getStackTrace();
            if (stackTrace != null) {
                int i = 0;
                for (StackTraceElement stackTraceElement : stackTrace) {
                    stringBuffer.append(stackTraceElement.toString());
                    stringBuffer.append(" 》 ");
                    i++;
                    if (i > 5) {
                        break;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return stringBuffer.toString();
    }

    private static String c(String str) {
        return TextUtils.isEmpty(str) ? "-" : str;
    }

    private static String b(Context context) {
        return String.format("%s,%s,%s,%s,%s,%s,%s,%s,%s,-", b(com.alipay.sdk.util.b.d(context)), "android", b(Build.VERSION.RELEASE), b(Build.MODEL), "-", b(com.alipay.sdk.util.b.a(context).a()), b(com.alipay.sdk.util.b.b(context).b()), "gw", b(com.alipay.sdk.util.b.a(context).b()));
    }

    @SuppressLint({"SimpleDateFormat"})
    private static String c() {
        return String.format("%s,%s", d(), new SimpleDateFormat("yyyy-MM-dd-HH:mm:ss").format(new Date()));
    }

    private static String d() {
        try {
            return UUID.randomUUID().toString();
        } catch (Throwable unused) {
            return "12345678uuid";
        }
    }

    private static String d(String str) {
        String str2;
        String str3;
        if (str == null) {
            str = "";
        }
        String[] split = str.split(c.a.b.i.a.k);
        String str4 = null;
        if (split != null) {
            str3 = null;
            str2 = null;
            String str5 = null;
            for (String str6 : split) {
                String[] split2 = str6.split("=");
                if (split2 != null && split2.length == 2) {
                    if (split2[0].equalsIgnoreCase(z0)) {
                        str3 = split2[1].replace("\"", "");
                    } else if (split2[0].equalsIgnoreCase(A0)) {
                        str2 = split2[1].replace("\"", "");
                    } else if (split2[0].equalsIgnoreCase(B0)) {
                        str5 = split2[1].replace("\"", "");
                    } else if (split2[0].equalsIgnoreCase(C0)) {
                        try {
                            JSONObject jSONObject = new JSONObject(l.b(c.a.b.i.a.d(), split2[1]));
                            if (TextUtils.isEmpty(str2)) {
                                str2 = jSONObject.getString(A0);
                            }
                        } catch (Throwable unused) {
                        }
                    } else if (split2[0].equalsIgnoreCase(D0) && TextUtils.isEmpty(str3)) {
                        str3 = split2[1];
                    }
                }
            }
            str4 = str5;
        } else {
            str3 = null;
            str2 = null;
        }
        return String.format("%s,%s,-,%s,-,-,-", b(str4), b(str2), b(str3));
    }

    public String a(String str) {
        this.f3164b = d(str);
        return String.format("[(%s),(%s),(%s),(%s),(%s),(%s),(%s),(%s),(%s),(%s)]", this.f3163a, this.f3164b, this.f3165c, this.f3166d, this.e, this.f, this.g, c(this.h), c(this.i), this.j);
    }

    private static String a(Context context) {
        String packageName;
        String str = "-";
        if (context != null) {
            try {
                Context applicationContext = context.getApplicationContext();
                packageName = applicationContext.getPackageName();
                try {
                    PackageInfo packageInfo = applicationContext.getPackageManager().getPackageInfo(packageName, 64);
                    str = packageInfo.versionName + "|" + a(packageInfo);
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
            }
            return String.format("%s,%s,-,-,-", b(packageName), b(str));
        }
        packageName = str;
        return String.format("%s,%s,-,-,-", b(packageName), b(str));
    }

    private static String a(PackageInfo packageInfo) {
        Signature[] signatureArr;
        String str;
        String a2;
        if (packageInfo == null || (signatureArr = packageInfo.signatures) == null || signatureArr.length == 0) {
            return "0";
        }
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(packageInfo.signatures.length);
            for (Signature signature : packageInfo.signatures) {
                try {
                    a2 = l.a((c.a.b.i.a) null, signature.toByteArray());
                } catch (Throwable unused) {
                }
                if (TextUtils.isEmpty(a2)) {
                    str = "?";
                    sb.append("-");
                    sb.append(str);
                } else {
                    str = l.f(a2).substring(0, 8);
                    sb.append("-");
                    sb.append(str);
                }
            }
            return sb.toString();
        } catch (Throwable unused2) {
            return "?";
        }
    }

    private static String a(long j) {
        String b2 = b("15.7.7");
        String b3 = b("h.a.3.7.7");
        return String.format("android,3,%s,%s,com.alipay.mcpay,5.0,-,%s,-", b2, b3, "~" + j);
    }
}
