package com.alipay.sdk.app.statistic;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.os.Build;
import android.text.TextUtils;
import com.alipay.sdk.app.statistic.a;
import com.alipay.sdk.tid.b;
import com.alipay.sdk.util.n;
import com.eclipsesource.v8.Platform;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import org.apache.commons.cli.HelpFormatter;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class c {
    public static final String A = "ClientBindException";
    public static final String B = "SaveTradeTokenError";
    public static final String C = "ClientBindServiceFailed";
    public static final String D = "TryStartServiceEx";
    public static final String E = "BindWaitTimeoutEx";
    public static final String F = "CheckClientExistEx";
    public static final String G = "CheckClientSignEx";
    public static final String H = "GetInstalledAppEx";
    public static final String I = "ParserTidClientKeyEx";
    public static final String J = "PgApiInvoke";
    public static final String K = "PgBindStarting";
    public static final String L = "PgBinded";
    public static final String M = "PgBindEnd";
    public static final String N = "PgBindPay";
    public static final String O = "PgReturn";
    public static final String P = "PgWltVer";
    public static final String Q = "PgOpenStarting";
    public static final String R = "ErrIntentEx";
    public static final String S = "ErrActNull";
    public static final String T = "ErrActNull";
    public static final String U = "GetInstalledAppEx";
    public static final String V = "StartLaunchAppTransEx";
    public static final String W = "CheckLaunchAppExistEx";
    public static final String X = "LogCurrentAppLaunchSwitch";
    public static final String Y = "LogCurrentQueryTime";
    public static final String Z = "LogCalledPackage";
    public static final String a = "net";
    public static final String aa = "LogBindCalledH5";
    public static final String ab = "LogCalledH5";
    public static final String ac = "LogHkLoginByIntent";
    public static final String ad = "SchemePayWrongHashEx";
    public static final String ae = "LogAppLaunchSwitchEnabled";
    public static final String af = "H5CbUrlEmpty";
    public static final String ag = "H5CbEx";
    public static final String ah = "BuildSchemePayUriError";
    public static final String ai = "StartActivityEx";
    public static final String aj = "JSONEx";
    public static final String ak = "ParseBundleSerializableError";
    public static final String al = "ParseSchemeQueryError";
    public static final String am = "tid_context_null";
    public static final String an = "partner";
    public static final String ao = "out_trade_no";
    public static final String ap = "trade_no";
    public static final String aq = "biz_content";
    public static final String ar = "app_id";
    public static final String b = "biz";
    public static final String c = "cp";
    public static final String d = "auth";
    public static final String e = "third";
    public static final String f = "tid";
    public static final String g = "FormatResultEx";
    public static final String h = "GetApdidEx";
    public static final String i = "GetApdidNull";
    public static final String j = "GetApdidTimeout";
    public static final String k = "GetUtdidEx";
    public static final String l = "GetPackageInfoEx";
    public static final String m = "NotIncludeSignatures";
    public static final String n = "GetInstalledPackagesEx";
    public static final String o = "GetPublicKeyFromSignEx";
    public static final String p = "H5PayNetworkError";
    public static final String q = "H5AuthNetworkError";
    public static final String r = "SSLError";
    public static final String s = "SSLProceed";
    public static final String t = "SSLDenied";
    public static final String u = "H5PayDataAnalysisError";
    public static final String v = "H5AuthDataAnalysisError";
    public static final String w = "PublicKeyUnmatch";
    public static final String x = "ClientBindFailed";
    public static final String y = "TriDesEncryptError";
    public static final String z = "TriDesDecryptError";
    private String aB;
    private String as;
    private String at;
    private String au;
    private String av;
    private String aw;
    private String ax;
    private String ay;
    private String az = "";
    private String aA = "";

    public c(Context context, boolean z2) {
        context = context != null ? context.getApplicationContext() : context;
        this.as = c();
        this.au = a(context);
        this.av = a(z2 ? 0L : a.c.a(context));
        this.aw = d();
        this.ax = b(context);
        this.ay = HelpFormatter.DEFAULT_OPT_PREFIX;
        this.aB = HelpFormatter.DEFAULT_OPT_PREFIX;
    }

    private boolean a() {
        return TextUtils.isEmpty(this.aA);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(String str, String str2, Throwable th) {
        c(str, str2, a(th));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(String str, String str2, Throwable th, String str3) {
        String a2 = a(th);
        c(str, str2, str3 + ": " + a2);
    }

    private synchronized void c(String str, String str2, String str3) {
        com.alipay.sdk.util.c.d(com.alipay.sdk.cons.a.x, String.format("err %s %s %s", str, str2, str3));
        String str4 = "";
        if (!TextUtils.isEmpty(this.aA)) {
            str4 = str4 + "^";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str4);
        Object[] objArr = new Object[4];
        objArr[0] = str;
        objArr[1] = str2;
        objArr[2] = TextUtils.isEmpty(str3) ? HelpFormatter.DEFAULT_OPT_PREFIX : b(str3);
        objArr[3] = b(b());
        sb.append(String.format("%s,%s,%s,%s", objArr));
        this.aA += sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(String str, String str2, String str3) {
        c(str, str2, str3);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(String str, String str2, String str3) {
        d("", str, str2 + "|" + str3);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(String str, String str2) {
        d("", str, str2);
    }

    private synchronized void d(String str, String str2, String str3) {
        com.alipay.sdk.util.c.b(com.alipay.sdk.cons.a.x, String.format("event %s %s %s", str, str2, str3));
        String str4 = "";
        if (!TextUtils.isEmpty(this.az)) {
            str4 = str4 + "^";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str4);
        Object[] objArr = new Object[4];
        objArr[0] = TextUtils.isEmpty(str) ? HelpFormatter.DEFAULT_OPT_PREFIX : b(str);
        objArr[1] = b(str2);
        objArr[2] = b(str3);
        objArr[3] = b(b());
        sb.append(String.format("%s,%s,%s,-,-,-,-,-,-,-,-,-,-,%s", objArr));
        this.az += sb.toString();
    }

    private static String b() {
        return new SimpleDateFormat("HH:mm:ss:SSS", Locale.getDefault()).format(new Date());
    }

    private static String b(String str) {
        return TextUtils.isEmpty(str) ? "" : str.replace("[", "【").replace("]", "】").replace("(", "（").replace(")", "）").replace(",", "，").replace("^", "~").replace("#", "＃");
    }

    private static String c(String str) {
        return TextUtils.isEmpty(str) ? HelpFormatter.DEFAULT_OPT_PREFIX : str;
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
                int i2 = 0;
                for (StackTraceElement stackTraceElement : stackTrace) {
                    stringBuffer.append(stackTraceElement.toString());
                    stringBuffer.append(" 》 ");
                    i2++;
                    if (i2 > 5) {
                        break;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return stringBuffer.toString();
    }

    public String a(String str) {
        this.at = d(str);
        return String.format("[(%s),(%s),(%s),(%s),(%s),(%s),(%s),(%s),(%s),(%s)]", this.as, this.at, this.au, this.av, this.aw, this.ax, this.ay, c(this.az), c(this.aA), this.aB);
    }

    @SuppressLint({"SimpleDateFormat"})
    private static String c() {
        return String.format("123456789,%s", new SimpleDateFormat("yyyy-MM-dd-HH:mm:ss").format(new Date()));
    }

    private static String d(String str) {
        String str2;
        String str3;
        if (str == null) {
            str = "";
        }
        String[] split = str.split(com.alipay.sdk.sys.a.b);
        String str4 = null;
        if (split != null) {
            str3 = null;
            str2 = null;
            String str5 = null;
            for (String str6 : split) {
                String[] split2 = str6.split("=");
                if (split2 != null && split2.length == 2) {
                    if (split2[0].equalsIgnoreCase(an)) {
                        str3 = split2[1].replace("\"", "");
                    } else if (split2[0].equalsIgnoreCase(ao)) {
                        str2 = split2[1].replace("\"", "");
                    } else if (split2[0].equalsIgnoreCase(ap)) {
                        str5 = split2[1].replace("\"", "");
                    } else if (split2[0].equalsIgnoreCase(aq)) {
                        try {
                            JSONObject jSONObject = new JSONObject(n.b(com.alipay.sdk.sys.a.a(), split2[1]));
                            if (TextUtils.isEmpty(str2)) {
                                str2 = jSONObject.getString(ao);
                            }
                        } catch (Throwable unused) {
                        }
                    } else if (split2[0].equalsIgnoreCase(ar) && TextUtils.isEmpty(str3)) {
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

    private static String a(Context context) {
        String packageName;
        String str = HelpFormatter.DEFAULT_OPT_PREFIX;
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
                    a2 = n.a((com.alipay.sdk.sys.a) null, signature.toByteArray());
                } catch (Throwable unused) {
                }
                if (TextUtils.isEmpty(a2)) {
                    str = "?";
                    sb.append(HelpFormatter.DEFAULT_OPT_PREFIX);
                    sb.append(str);
                } else {
                    str = n.f(a2).substring(0, 8);
                    sb.append(HelpFormatter.DEFAULT_OPT_PREFIX);
                    sb.append(str);
                }
            }
            return sb.toString();
        } catch (Throwable unused2) {
            return "?";
        }
    }

    private static String a(long j2) {
        String b2 = b("15.7.4");
        String b3 = b("h.a.3.7.4");
        return String.format("android,3,%s,%s,com.alipay.mcpay,5.0,-,%s,-", b2, b3, "~" + j2);
    }

    private static String d() {
        return String.format("%s,%s,-,-,-", b(b.a(com.alipay.sdk.sys.b.a().b()).a()), b(com.alipay.sdk.sys.b.a().e()));
    }

    private static String b(Context context) {
        return String.format("%s,%s,%s,%s,%s,%s,%s,%s,%s,-", b(com.alipay.sdk.util.a.d(context)), Platform.ANDROID, b(Build.VERSION.RELEASE), b(Build.MODEL), HelpFormatter.DEFAULT_OPT_PREFIX, b(com.alipay.sdk.util.a.a(context).a()), b(com.alipay.sdk.util.a.b(context).b()), "gw", b(com.alipay.sdk.util.a.a(context).b()));
    }
}
