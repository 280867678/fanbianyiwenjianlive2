package com.alipay.sdk.app.p114a;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.os.Build;
import android.text.TextUtils;
import com.alipay.sdk.app.p114a.C1648a;
import com.alipay.sdk.p113a.C1634a;
import com.alipay.sdk.p121g.C1685a;
import com.alipay.sdk.p121g.C1687b;
import com.alipay.sdk.p122h.C1690c;
import com.alipay.sdk.util.C1696b;
import com.alipay.sdk.util.C1699e;
import com.alipay.sdk.util.C1710l;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.UUID;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.app.a.b */
/* loaded from: classes.dex */
public class C1654b {

    /* renamed from: A */
    public static final String f11218A = "TriDesDecryptError";

    /* renamed from: B */
    public static final String f11219B = "ClientBindException";

    /* renamed from: C */
    public static final String f11220C = "SaveTradeTokenError";

    /* renamed from: D */
    public static final String f11221D = "ClientBindServiceFailed";

    /* renamed from: E */
    public static final String f11222E = "TryStartServiceEx";

    /* renamed from: F */
    public static final String f11223F = "BindWaitTimeoutEx";

    /* renamed from: G */
    public static final String f11224G = "CheckClientExistEx";

    /* renamed from: H */
    public static final String f11225H = "CheckClientSignEx";

    /* renamed from: I */
    public static final String f11226I = "GetInstalledAppEx";

    /* renamed from: J */
    public static final String f11227J = "ParserTidClientKeyEx";

    /* renamed from: K */
    public static final String f11228K = "PgApiInvoke";

    /* renamed from: L */
    public static final String f11229L = "PgBindStarting";

    /* renamed from: M */
    public static final String f11230M = "PgBinded";

    /* renamed from: N */
    public static final String f11231N = "PgBindEnd";

    /* renamed from: O */
    public static final String f11232O = "PgBindPay";

    /* renamed from: P */
    public static final String f11233P = "PgReturn";

    /* renamed from: Q */
    public static final String f11234Q = "PgReturnV";

    /* renamed from: R */
    public static final String f11235R = "PgWltVer";

    /* renamed from: S */
    public static final String f11236S = "PgOpenStarting";

    /* renamed from: T */
    public static final String f11237T = "ErrIntentEx";

    /* renamed from: U */
    public static final String f11238U = "ErrActNull";

    /* renamed from: V */
    public static final String f11239V = "ErrActNull";

    /* renamed from: W */
    public static final String f11240W = "GetInstalledAppEx";

    /* renamed from: X */
    public static final String f11241X = "StartLaunchAppTransEx";

    /* renamed from: Y */
    public static final String f11242Y = "CheckLaunchAppExistEx";

    /* renamed from: Z */
    public static final String f11243Z = "LogCurrentAppLaunchSwitch";

    /* renamed from: a */
    public static final String f11244a = "net";

    /* renamed from: aa */
    public static final String f11245aa = "LogCurrentQueryTime";

    /* renamed from: ab */
    public static final String f11246ab = "LogCalledPackage";

    /* renamed from: ac */
    public static final String f11247ac = "LogBindCalledH5";

    /* renamed from: ad */
    public static final String f11248ad = "LogCalledH5";

    /* renamed from: ae */
    public static final String f11249ae = "LogHkLoginByIntent";

    /* renamed from: af */
    public static final String f11250af = "SchemePayWrongHashEx";

    /* renamed from: ag */
    public static final String f11251ag = "LogAppLaunchSwitchEnabled";

    /* renamed from: ah */
    public static final String f11252ah = "H5CbUrlEmpty";

    /* renamed from: ai */
    public static final String f11253ai = "H5CbEx";

    /* renamed from: aj */
    public static final String f11254aj = "BuildSchemePayUriError";

    /* renamed from: ak */
    public static final String f11255ak = "StartActivityEx";

    /* renamed from: al */
    public static final String f11256al = "JSONEx";

    /* renamed from: am */
    public static final String f11257am = "ParseBundleSerializableError";

    /* renamed from: an */
    public static final String f11258an = "ParseSchemeQueryError";

    /* renamed from: ao */
    public static final String f11259ao = "tid_context_null";

    /* renamed from: ap */
    public static final String f11260ap = "partner";

    /* renamed from: aq */
    public static final String f11261aq = "out_trade_no";

    /* renamed from: ar */
    public static final String f11262ar = "trade_no";

    /* renamed from: as */
    public static final String f11263as = "biz_content";

    /* renamed from: at */
    public static final String f11264at = "app_id";

    /* renamed from: b */
    public static final String f11265b = "biz";

    /* renamed from: c */
    public static final String f11266c = "cp";

    /* renamed from: d */
    public static final String f11267d = "auth";

    /* renamed from: e */
    public static final String f11268e = "third";

    /* renamed from: f */
    public static final String f11269f = "tid";

    /* renamed from: g */
    public static final String f11270g = "wlt";

    /* renamed from: h */
    public static final String f11271h = "FormatResultEx";

    /* renamed from: i */
    public static final String f11272i = "GetApdidEx";

    /* renamed from: j */
    public static final String f11273j = "GetApdidNull";

    /* renamed from: k */
    public static final String f11274k = "GetApdidTimeout";

    /* renamed from: l */
    public static final String f11275l = "GetUtdidEx";

    /* renamed from: m */
    public static final String f11276m = "GetPackageInfoEx";

    /* renamed from: n */
    public static final String f11277n = "NotIncludeSignatures";

    /* renamed from: o */
    public static final String f11278o = "GetInstalledPackagesEx";

    /* renamed from: p */
    public static final String f11279p = "GetPublicKeyFromSignEx";

    /* renamed from: q */
    public static final String f11280q = "H5PayNetworkError";

    /* renamed from: r */
    public static final String f11281r = "H5AuthNetworkError";

    /* renamed from: s */
    public static final String f11282s = "SSLError";

    /* renamed from: t */
    public static final String f11283t = "SSLProceed";

    /* renamed from: u */
    public static final String f11284u = "SSLDenied";

    /* renamed from: v */
    public static final String f11285v = "H5PayDataAnalysisError";

    /* renamed from: w */
    public static final String f11286w = "H5AuthDataAnalysisError";

    /* renamed from: x */
    public static final String f11287x = "PublicKeyUnmatch";

    /* renamed from: y */
    public static final String f11288y = "ClientBindFailed";

    /* renamed from: z */
    public static final String f11289z = "TriDesEncryptError";

    /* renamed from: aA */
    private String f11290aA;

    /* renamed from: aB */
    private String f11291aB = "";

    /* renamed from: aC */
    private String f11292aC = "";

    /* renamed from: aD */
    private String f11293aD;

    /* renamed from: au */
    private String f11294au;

    /* renamed from: av */
    private String f11295av;

    /* renamed from: aw */
    private String f11296aw;

    /* renamed from: ax */
    private String f11297ax;

    /* renamed from: ay */
    private String f11298ay;

    /* renamed from: az */
    private String f11299az;

    public C1654b(Context context, boolean z) {
        context = context != null ? context.getApplicationContext() : context;
        this.f11294au = m32754c();
        this.f11296aw = m32766a(context);
        this.f11297ax = m32767a(z ? 0L : C1648a.C1653c.m32769a(context));
        this.f11298ay = m32748e();
        this.f11299az = m32757b(context);
        this.f11290aA = "-";
        this.f11293aD = "-";
    }

    /* renamed from: a */
    private boolean m32768a() {
        return TextUtils.isEmpty(this.f11292aC);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m32761a(String str, String str2, Throwable th) {
        m32752c(str, str2, m32759a(th));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m32760a(String str, String str2, Throwable th, String str3) {
        String a = m32759a(th);
        m32752c(str, str2, str3 + ": " + a);
    }

    /* renamed from: c */
    private synchronized void m32752c(String str, String str2, String str3) {
        C1699e.m32529d(C1634a.f11117x, String.format("err %s %s %s", str, str2, str3));
        String str4 = "";
        if (!TextUtils.isEmpty(this.f11292aC)) {
            str4 = str4 + "^";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str4);
        Object[] objArr = new Object[4];
        objArr[0] = str;
        objArr[1] = str2;
        objArr[2] = TextUtils.isEmpty(str3) ? "-" : m32756b(str3);
        objArr[3] = m32756b(m32758b());
        sb.append(String.format("%s,%s,%s,%s", objArr));
        this.f11292aC += sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m32762a(String str, String str2, String str3) {
        m32752c(str, str2, str3);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m32755b(String str, String str2, String str3) {
        m32749d("", str, str2 + "|" + str3);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m32763a(String str, String str2) {
        m32749d("", str, str2);
    }

    /* renamed from: d */
    private synchronized void m32749d(String str, String str2, String str3) {
        C1699e.m32532b(C1634a.f11117x, String.format("event %s %s %s", str, str2, str3));
        String str4 = "";
        if (!TextUtils.isEmpty(this.f11291aB)) {
            str4 = str4 + "^";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str4);
        Object[] objArr = new Object[4];
        objArr[0] = TextUtils.isEmpty(str) ? "-" : m32756b(str);
        objArr[1] = m32756b(str2);
        objArr[2] = m32756b(str3);
        objArr[3] = m32756b(m32758b());
        sb.append(String.format("%s,%s,%s,-,-,-,-,-,-,-,-,-,-,%s", objArr));
        this.f11291aB += sb.toString();
    }

    /* renamed from: b */
    private static String m32758b() {
        return new SimpleDateFormat("HH:mm:ss:SSS", Locale.getDefault()).format(new Date());
    }

    /* renamed from: b */
    private static String m32756b(String str) {
        return TextUtils.isEmpty(str) ? "" : str.replace("[", "【").replace("]", "】").replace("(", "（").replace(")", "）").replace(",", "，").replace("^", "~").replace("#", "＃");
    }

    /* renamed from: c */
    private static String m32753c(String str) {
        return TextUtils.isEmpty(str) ? "-" : str;
    }

    /* renamed from: a */
    private static String m32759a(Throwable th) {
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
    public String m32764a(String str) {
        this.f11295av = m32750d(str);
        return String.format("[(%s),(%s),(%s),(%s),(%s),(%s),(%s),(%s),(%s),(%s)]", this.f11294au, this.f11295av, this.f11296aw, this.f11297ax, this.f11298ay, this.f11299az, this.f11290aA, m32753c(this.f11291aB), m32753c(this.f11292aC), this.f11293aD);
    }

    @SuppressLint({"SimpleDateFormat"})
    /* renamed from: c */
    private static String m32754c() {
        return String.format("%s,%s", m32751d(), new SimpleDateFormat("yyyy-MM-dd-HH:mm:ss").format(new Date()));
    }

    /* renamed from: d */
    private static String m32751d() {
        try {
            return UUID.randomUUID().toString();
        } catch (Throwable unused) {
            return "12345678uuid";
        }
    }

    /* renamed from: d */
    private static String m32750d(String str) {
        String str2;
        String str3;
        if (str == null) {
            str = "";
        }
        String[] split = str.split(C1685a.f11438b);
        String str4 = null;
        if (split != null) {
            str3 = null;
            str2 = null;
            String str5 = null;
            for (String str6 : split) {
                String[] split2 = str6.split("=");
                if (split2 != null && split2.length == 2) {
                    if (split2[0].equalsIgnoreCase(f11260ap)) {
                        str3 = split2[1].replace("\"", "");
                    } else if (split2[0].equalsIgnoreCase(f11261aq)) {
                        str2 = split2[1].replace("\"", "");
                    } else if (split2[0].equalsIgnoreCase(f11262ar)) {
                        str5 = split2[1].replace("\"", "");
                    } else if (split2[0].equalsIgnoreCase(f11263as)) {
                        try {
                            JSONObject jSONObject = new JSONObject(C1710l.m32470b(C1685a.m32631a(), split2[1]));
                            if (TextUtils.isEmpty(str2)) {
                                str2 = jSONObject.getString(f11261aq);
                            }
                        } catch (Throwable unused) {
                        }
                    } else if (split2[0].equalsIgnoreCase(f11264at) && TextUtils.isEmpty(str3)) {
                        str3 = split2[1];
                    }
                }
            }
            str4 = str5;
        } else {
            str3 = null;
            str2 = null;
        }
        return String.format("%s,%s,-,%s,-,-,-", m32756b(str4), m32756b(str2), m32756b(str3));
    }

    /* renamed from: a */
    private static String m32766a(Context context) {
        String str = "-";
        String str2 = "-";
        if (context != null) {
            try {
                Context applicationContext = context.getApplicationContext();
                str = applicationContext.getPackageName();
                PackageInfo packageInfo = applicationContext.getPackageManager().getPackageInfo(str, 64);
                str2 = packageInfo.versionName + "|" + m32765a(packageInfo);
            } catch (Throwable unused) {
            }
        }
        return String.format("%s,%s,-,-,-", m32756b(str), m32756b(str2));
    }

    /* renamed from: a */
    private static String m32765a(PackageInfo packageInfo) {
        if (packageInfo == null || packageInfo.signatures == null || packageInfo.signatures.length == 0) {
            return "0";
        }
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(packageInfo.signatures.length);
            for (Signature signature : packageInfo.signatures) {
                String str = "?";
                try {
                    String a = C1710l.m32479a((C1685a) null, signature.toByteArray());
                    str = TextUtils.isEmpty(a) ? "?" : C1710l.m32456f(a).substring(0, 8);
                } catch (Throwable unused) {
                }
                sb.append("-");
                sb.append(str);
            }
            return sb.toString();
        } catch (Throwable unused2) {
            return "?";
        }
    }

    /* renamed from: a */
    private static String m32767a(long j) {
        String b = m32756b("15.7.7");
        String b2 = m32756b("h.a.3.7.7");
        return String.format("android,3,%s,%s,com.alipay.mcpay,5.0,-,%s,-", b, b2, "~" + j);
    }

    /* renamed from: e */
    private static String m32748e() {
        return String.format("%s,%s,-,-,-", m32756b(C1690c.m32588a(C1687b.m32612a().m32610b()).m32589a()), m32756b(C1687b.m32612a().m32607e()));
    }

    /* renamed from: b */
    private static String m32757b(Context context) {
        return String.format("%s,%s,%s,%s,%s,%s,%s,%s,%s,-", m32756b(C1696b.m32542d(context)), "android", m32756b(Build.VERSION.RELEASE), m32756b(Build.MODEL), "-", m32756b(C1696b.m32548a(context).m32549a()), m32756b(C1696b.m32546b(context).m32538b()), "gw", m32756b(C1696b.m32548a(context).m32547b()));
    }
}
