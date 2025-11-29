package com.alipay.sdk.app.statistic;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.os.Build;
import android.text.TextUtils;
import com.alipay.sdk.app.statistic.C0994a;
import com.alipay.sdk.cons.C1001a;
import com.alipay.sdk.sys.C1031a;
import com.alipay.sdk.sys.C1033b;
import com.alipay.sdk.tid.C1035b;
import com.alipay.sdk.util.C1037a;
import com.alipay.sdk.util.C1040c;
import com.alipay.sdk.util.C1052n;
import com.eclipsesource.p029v8.Platform;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import org.apache.commons.cli.HelpFormatter;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.app.statistic.c */
/* loaded from: classes.dex */
public class C1000c {

    /* renamed from: A */
    public static final String f328A = "ClientBindException";

    /* renamed from: B */
    public static final String f329B = "SaveTradeTokenError";

    /* renamed from: C */
    public static final String f330C = "ClientBindServiceFailed";

    /* renamed from: D */
    public static final String f331D = "TryStartServiceEx";

    /* renamed from: E */
    public static final String f332E = "BindWaitTimeoutEx";

    /* renamed from: F */
    public static final String f333F = "CheckClientExistEx";

    /* renamed from: G */
    public static final String f334G = "CheckClientSignEx";

    /* renamed from: H */
    public static final String f335H = "GetInstalledAppEx";

    /* renamed from: I */
    public static final String f336I = "ParserTidClientKeyEx";

    /* renamed from: J */
    public static final String f337J = "PgApiInvoke";

    /* renamed from: K */
    public static final String f338K = "PgBindStarting";

    /* renamed from: L */
    public static final String f339L = "PgBinded";

    /* renamed from: M */
    public static final String f340M = "PgBindEnd";

    /* renamed from: N */
    public static final String f341N = "PgBindPay";

    /* renamed from: O */
    public static final String f342O = "PgReturn";

    /* renamed from: P */
    public static final String f343P = "PgWltVer";

    /* renamed from: Q */
    public static final String f344Q = "PgOpenStarting";

    /* renamed from: R */
    public static final String f345R = "ErrIntentEx";

    /* renamed from: S */
    public static final String f346S = "ErrActNull";

    /* renamed from: T */
    public static final String f347T = "ErrActNull";

    /* renamed from: U */
    public static final String f348U = "GetInstalledAppEx";

    /* renamed from: V */
    public static final String f349V = "StartLaunchAppTransEx";

    /* renamed from: W */
    public static final String f350W = "CheckLaunchAppExistEx";

    /* renamed from: X */
    public static final String f351X = "LogCurrentAppLaunchSwitch";

    /* renamed from: Y */
    public static final String f352Y = "LogCurrentQueryTime";

    /* renamed from: Z */
    public static final String f353Z = "LogCalledPackage";

    /* renamed from: a */
    public static final String f354a = "net";

    /* renamed from: aa */
    public static final String f355aa = "LogBindCalledH5";

    /* renamed from: ab */
    public static final String f356ab = "LogCalledH5";

    /* renamed from: ac */
    public static final String f357ac = "LogHkLoginByIntent";

    /* renamed from: ad */
    public static final String f358ad = "SchemePayWrongHashEx";

    /* renamed from: ae */
    public static final String f359ae = "LogAppLaunchSwitchEnabled";

    /* renamed from: af */
    public static final String f360af = "H5CbUrlEmpty";

    /* renamed from: ag */
    public static final String f361ag = "H5CbEx";

    /* renamed from: ah */
    public static final String f362ah = "BuildSchemePayUriError";

    /* renamed from: ai */
    public static final String f363ai = "StartActivityEx";

    /* renamed from: aj */
    public static final String f364aj = "JSONEx";

    /* renamed from: ak */
    public static final String f365ak = "ParseBundleSerializableError";

    /* renamed from: al */
    public static final String f366al = "ParseSchemeQueryError";

    /* renamed from: am */
    public static final String f367am = "tid_context_null";

    /* renamed from: an */
    public static final String f368an = "partner";

    /* renamed from: ao */
    public static final String f369ao = "out_trade_no";

    /* renamed from: ap */
    public static final String f370ap = "trade_no";

    /* renamed from: aq */
    public static final String f371aq = "biz_content";

    /* renamed from: ar */
    public static final String f372ar = "app_id";

    /* renamed from: b */
    public static final String f373b = "biz";

    /* renamed from: c */
    public static final String f374c = "cp";

    /* renamed from: d */
    public static final String f375d = "auth";

    /* renamed from: e */
    public static final String f376e = "third";

    /* renamed from: f */
    public static final String f377f = "tid";

    /* renamed from: g */
    public static final String f378g = "FormatResultEx";

    /* renamed from: h */
    public static final String f379h = "GetApdidEx";

    /* renamed from: i */
    public static final String f380i = "GetApdidNull";

    /* renamed from: j */
    public static final String f381j = "GetApdidTimeout";

    /* renamed from: k */
    public static final String f382k = "GetUtdidEx";

    /* renamed from: l */
    public static final String f383l = "GetPackageInfoEx";

    /* renamed from: m */
    public static final String f384m = "NotIncludeSignatures";

    /* renamed from: n */
    public static final String f385n = "GetInstalledPackagesEx";

    /* renamed from: o */
    public static final String f386o = "GetPublicKeyFromSignEx";

    /* renamed from: p */
    public static final String f387p = "H5PayNetworkError";

    /* renamed from: q */
    public static final String f388q = "H5AuthNetworkError";

    /* renamed from: r */
    public static final String f389r = "SSLError";

    /* renamed from: s */
    public static final String f390s = "SSLProceed";

    /* renamed from: t */
    public static final String f391t = "SSLDenied";

    /* renamed from: u */
    public static final String f392u = "H5PayDataAnalysisError";

    /* renamed from: v */
    public static final String f393v = "H5AuthDataAnalysisError";

    /* renamed from: w */
    public static final String f394w = "PublicKeyUnmatch";

    /* renamed from: x */
    public static final String f395x = "ClientBindFailed";

    /* renamed from: y */
    public static final String f396y = "TriDesEncryptError";

    /* renamed from: z */
    public static final String f397z = "TriDesDecryptError";

    /* renamed from: aB */
    private String f399aB;

    /* renamed from: as */
    private String f400as;

    /* renamed from: at */
    private String f401at;

    /* renamed from: au */
    private String f402au;

    /* renamed from: av */
    private String f403av;

    /* renamed from: aw */
    private String f404aw;

    /* renamed from: ax */
    private String f405ax;

    /* renamed from: ay */
    private String f406ay;

    /* renamed from: az */
    private String f407az = "";

    /* renamed from: aA */
    private String f398aA = "";

    public C1000c(Context context, boolean z) {
        context = context != null ? context.getApplicationContext() : context;
        this.f400as = m2342c();
        this.f402au = m2354a(context);
        this.f403av = m2355a(z ? 0L : C0994a.C0998c.m2357a(context));
        this.f404aw = m2339d();
        this.f405ax = m2345b(context);
        this.f406ay = HelpFormatter.DEFAULT_OPT_PREFIX;
        this.f399aB = HelpFormatter.DEFAULT_OPT_PREFIX;
    }

    /* renamed from: a */
    private boolean m2356a() {
        return TextUtils.isEmpty(this.f398aA);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m2349a(String str, String str2, Throwable th) {
        m2340c(str, str2, m2347a(th));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m2348a(String str, String str2, Throwable th, String str3) {
        String a = m2347a(th);
        m2340c(str, str2, str3 + ": " + a);
    }

    /* renamed from: c */
    private synchronized void m2340c(String str, String str2, String str3) {
        C1040c.m2154d(C1001a.f431x, String.format("err %s %s %s", str, str2, str3));
        String str4 = "";
        if (!TextUtils.isEmpty(this.f398aA)) {
            str4 = str4 + "^";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str4);
        Object[] objArr = new Object[4];
        objArr[0] = str;
        objArr[1] = str2;
        objArr[2] = TextUtils.isEmpty(str3) ? HelpFormatter.DEFAULT_OPT_PREFIX : m2344b(str3);
        objArr[3] = m2344b(m2346b());
        sb.append(String.format("%s,%s,%s,%s", objArr));
        this.f398aA += sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m2350a(String str, String str2, String str3) {
        m2340c(str, str2, str3);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m2343b(String str, String str2, String str3) {
        m2337d("", str, str2 + "|" + str3);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m2351a(String str, String str2) {
        m2337d("", str, str2);
    }

    /* renamed from: d */
    private synchronized void m2337d(String str, String str2, String str3) {
        C1040c.m2157b(C1001a.f431x, String.format("event %s %s %s", str, str2, str3));
        String str4 = "";
        if (!TextUtils.isEmpty(this.f407az)) {
            str4 = str4 + "^";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str4);
        Object[] objArr = new Object[4];
        objArr[0] = TextUtils.isEmpty(str) ? HelpFormatter.DEFAULT_OPT_PREFIX : m2344b(str);
        objArr[1] = m2344b(str2);
        objArr[2] = m2344b(str3);
        objArr[3] = m2344b(m2346b());
        sb.append(String.format("%s,%s,%s,-,-,-,-,-,-,-,-,-,-,%s", objArr));
        this.f407az += sb.toString();
    }

    /* renamed from: b */
    private static String m2346b() {
        return new SimpleDateFormat("HH:mm:ss:SSS", Locale.getDefault()).format(new Date());
    }

    /* renamed from: b */
    private static String m2344b(String str) {
        return TextUtils.isEmpty(str) ? "" : str.replace("[", "【").replace("]", "】").replace("(", "（").replace(")", "）").replace(",", "，").replace("^", "~").replace("#", "＃");
    }

    /* renamed from: c */
    private static String m2341c(String str) {
        return TextUtils.isEmpty(str) ? HelpFormatter.DEFAULT_OPT_PREFIX : str;
    }

    /* renamed from: a */
    private static String m2347a(Throwable th) {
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

    /* renamed from: a */
    public String m2352a(String str) {
        this.f401at = m2338d(str);
        return String.format("[(%s),(%s),(%s),(%s),(%s),(%s),(%s),(%s),(%s),(%s)]", this.f400as, this.f401at, this.f402au, this.f403av, this.f404aw, this.f405ax, this.f406ay, m2341c(this.f407az), m2341c(this.f398aA), this.f399aB);
    }

    @SuppressLint({"SimpleDateFormat"})
    /* renamed from: c */
    private static String m2342c() {
        return String.format("123456789,%s", new SimpleDateFormat("yyyy-MM-dd-HH:mm:ss").format(new Date()));
    }

    /* renamed from: d */
    private static String m2338d(String str) {
        String str2;
        String str3;
        if (str == null) {
            str = "";
        }
        String[] split = str.split(C1031a.f565b);
        String str4 = null;
        if (split != null) {
            str3 = null;
            str2 = null;
            String str5 = null;
            for (String str6 : split) {
                String[] split2 = str6.split("=");
                if (split2 != null && split2.length == 2) {
                    if (split2[0].equalsIgnoreCase(f368an)) {
                        str3 = split2[1].replace("\"", "");
                    } else if (split2[0].equalsIgnoreCase(f369ao)) {
                        str2 = split2[1].replace("\"", "");
                    } else if (split2[0].equalsIgnoreCase(f370ap)) {
                        str5 = split2[1].replace("\"", "");
                    } else if (split2[0].equalsIgnoreCase(f371aq)) {
                        try {
                            JSONObject jSONObject = new JSONObject(C1052n.m2096b(C1031a.m2231a(), split2[1]));
                            if (TextUtils.isEmpty(str2)) {
                                str2 = jSONObject.getString(f369ao);
                            }
                        } catch (Throwable unused) {
                        }
                    } else if (split2[0].equalsIgnoreCase(f372ar) && TextUtils.isEmpty(str3)) {
                        str3 = split2[1];
                    }
                }
            }
            str4 = str5;
        } else {
            str3 = null;
            str2 = null;
        }
        return String.format("%s,%s,-,%s,-,-,-", m2344b(str4), m2344b(str2), m2344b(str3));
    }

    /* renamed from: a */
    private static String m2354a(Context context) {
        String packageName;
        String str = HelpFormatter.DEFAULT_OPT_PREFIX;
        if (context != null) {
            try {
                Context applicationContext = context.getApplicationContext();
                packageName = applicationContext.getPackageName();
                try {
                    PackageInfo packageInfo = applicationContext.getPackageManager().getPackageInfo(packageName, 64);
                    str = packageInfo.versionName + "|" + m2353a(packageInfo);
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
            }
            return String.format("%s,%s,-,-,-", m2344b(packageName), m2344b(str));
        }
        packageName = str;
        return String.format("%s,%s,-,-,-", m2344b(packageName), m2344b(str));
    }

    /* renamed from: a */
    private static String m2353a(PackageInfo packageInfo) {
        Signature[] signatureArr;
        String str;
        String a;
        if (packageInfo == null || (signatureArr = packageInfo.signatures) == null || signatureArr.length == 0) {
            return "0";
        }
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(packageInfo.signatures.length);
            for (Signature signature : packageInfo.signatures) {
                try {
                    a = C1052n.m2104a((C1031a) null, signature.toByteArray());
                } catch (Throwable unused) {
                }
                if (TextUtils.isEmpty(a)) {
                    str = "?";
                    sb.append(HelpFormatter.DEFAULT_OPT_PREFIX);
                    sb.append(str);
                } else {
                    str = C1052n.m2085f(a).substring(0, 8);
                    sb.append(HelpFormatter.DEFAULT_OPT_PREFIX);
                    sb.append(str);
                }
            }
            return sb.toString();
        } catch (Throwable unused2) {
            return "?";
        }
    }

    /* renamed from: a */
    private static String m2355a(long j) {
        String b = m2344b("15.7.4");
        String b2 = m2344b("h.a.3.7.4");
        return String.format("android,3,%s,%s,com.alipay.mcpay,5.0,-,%s,-", b, b2, "~" + j);
    }

    /* renamed from: d */
    private static String m2339d() {
        return String.format("%s,%s,-,-,-", m2344b(C1035b.m2200a(C1033b.m2214a().m2212b()).m2201a()), m2344b(C1033b.m2214a().m2209e()));
    }

    /* renamed from: b */
    private static String m2345b(Context context) {
        return String.format("%s,%s,%s,%s,%s,%s,%s,%s,%s,-", m2344b(C1037a.m2164d(context)), Platform.ANDROID, m2344b(Build.VERSION.RELEASE), m2344b(Build.MODEL), HelpFormatter.DEFAULT_OPT_PREFIX, m2344b(C1037a.m2170a(context).m2171a()), m2344b(C1037a.m2168b(context).m2150b()), "gw", m2344b(C1037a.m2170a(context).m2169b()));
    }
}
