package com.alipay.sdk.app.p107a;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.os.Build;
import android.text.TextUtils;
import com.alipay.sdk.app.p107a.C1436a;
import com.alipay.sdk.p106a.C1422a;
import com.alipay.sdk.p114g.C1473a;
import com.alipay.sdk.p114g.C1475b;
import com.alipay.sdk.p115h.C1478c;
import com.alipay.sdk.util.C1484b;
import com.alipay.sdk.util.C1487e;
import com.alipay.sdk.util.C1498l;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.UUID;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.app.a.b */
/* loaded from: classes.dex */
public class C1442b {

    /* renamed from: A */
    public static final String f9688A = "TriDesDecryptError";

    /* renamed from: B */
    public static final String f9689B = "ClientBindException";

    /* renamed from: C */
    public static final String f9690C = "SaveTradeTokenError";

    /* renamed from: D */
    public static final String f9691D = "ClientBindServiceFailed";

    /* renamed from: E */
    public static final String f9692E = "TryStartServiceEx";

    /* renamed from: F */
    public static final String f9693F = "BindWaitTimeoutEx";

    /* renamed from: G */
    public static final String f9694G = "CheckClientExistEx";

    /* renamed from: H */
    public static final String f9695H = "CheckClientSignEx";

    /* renamed from: I */
    public static final String f9696I = "GetInstalledAppEx";

    /* renamed from: J */
    public static final String f9697J = "ParserTidClientKeyEx";

    /* renamed from: K */
    public static final String f9698K = "PgApiInvoke";

    /* renamed from: L */
    public static final String f9699L = "PgBindStarting";

    /* renamed from: M */
    public static final String f9700M = "PgBinded";

    /* renamed from: N */
    public static final String f9701N = "PgBindEnd";

    /* renamed from: O */
    public static final String f9702O = "PgBindPay";

    /* renamed from: P */
    public static final String f9703P = "PgReturn";

    /* renamed from: Q */
    public static final String f9704Q = "PgReturnV";

    /* renamed from: R */
    public static final String f9705R = "PgWltVer";

    /* renamed from: S */
    public static final String f9706S = "PgOpenStarting";

    /* renamed from: T */
    public static final String f9707T = "ErrIntentEx";

    /* renamed from: U */
    public static final String f9708U = "ErrActNull";

    /* renamed from: V */
    public static final String f9709V = "ErrActNull";

    /* renamed from: W */
    public static final String f9710W = "GetInstalledAppEx";

    /* renamed from: X */
    public static final String f9711X = "StartLaunchAppTransEx";

    /* renamed from: Y */
    public static final String f9712Y = "CheckLaunchAppExistEx";

    /* renamed from: Z */
    public static final String f9713Z = "LogCurrentAppLaunchSwitch";

    /* renamed from: a */
    public static final String f9714a = "net";

    /* renamed from: aa */
    public static final String f9715aa = "LogCurrentQueryTime";

    /* renamed from: ab */
    public static final String f9716ab = "LogCalledPackage";

    /* renamed from: ac */
    public static final String f9717ac = "LogBindCalledH5";

    /* renamed from: ad */
    public static final String f9718ad = "LogCalledH5";

    /* renamed from: ae */
    public static final String f9719ae = "LogHkLoginByIntent";

    /* renamed from: af */
    public static final String f9720af = "SchemePayWrongHashEx";

    /* renamed from: ag */
    public static final String f9721ag = "LogAppLaunchSwitchEnabled";

    /* renamed from: ah */
    public static final String f9722ah = "H5CbUrlEmpty";

    /* renamed from: ai */
    public static final String f9723ai = "H5CbEx";

    /* renamed from: aj */
    public static final String f9724aj = "BuildSchemePayUriError";

    /* renamed from: ak */
    public static final String f9725ak = "StartActivityEx";

    /* renamed from: al */
    public static final String f9726al = "JSONEx";

    /* renamed from: am */
    public static final String f9727am = "ParseBundleSerializableError";

    /* renamed from: an */
    public static final String f9728an = "ParseSchemeQueryError";

    /* renamed from: ao */
    public static final String f9729ao = "tid_context_null";

    /* renamed from: ap */
    public static final String f9730ap = "partner";

    /* renamed from: aq */
    public static final String f9731aq = "out_trade_no";

    /* renamed from: ar */
    public static final String f9732ar = "trade_no";

    /* renamed from: as */
    public static final String f9733as = "biz_content";

    /* renamed from: at */
    public static final String f9734at = "app_id";

    /* renamed from: b */
    public static final String f9735b = "biz";

    /* renamed from: c */
    public static final String f9736c = "cp";

    /* renamed from: d */
    public static final String f9737d = "auth";

    /* renamed from: e */
    public static final String f9738e = "third";

    /* renamed from: f */
    public static final String f9739f = "tid";

    /* renamed from: g */
    public static final String f9740g = "wlt";

    /* renamed from: h */
    public static final String f9741h = "FormatResultEx";

    /* renamed from: i */
    public static final String f9742i = "GetApdidEx";

    /* renamed from: j */
    public static final String f9743j = "GetApdidNull";

    /* renamed from: k */
    public static final String f9744k = "GetApdidTimeout";

    /* renamed from: l */
    public static final String f9745l = "GetUtdidEx";

    /* renamed from: m */
    public static final String f9746m = "GetPackageInfoEx";

    /* renamed from: n */
    public static final String f9747n = "NotIncludeSignatures";

    /* renamed from: o */
    public static final String f9748o = "GetInstalledPackagesEx";

    /* renamed from: p */
    public static final String f9749p = "GetPublicKeyFromSignEx";

    /* renamed from: q */
    public static final String f9750q = "H5PayNetworkError";

    /* renamed from: r */
    public static final String f9751r = "H5AuthNetworkError";

    /* renamed from: s */
    public static final String f9752s = "SSLError";

    /* renamed from: t */
    public static final String f9753t = "SSLProceed";

    /* renamed from: u */
    public static final String f9754u = "SSLDenied";

    /* renamed from: v */
    public static final String f9755v = "H5PayDataAnalysisError";

    /* renamed from: w */
    public static final String f9756w = "H5AuthDataAnalysisError";

    /* renamed from: x */
    public static final String f9757x = "PublicKeyUnmatch";

    /* renamed from: y */
    public static final String f9758y = "ClientBindFailed";

    /* renamed from: z */
    public static final String f9759z = "TriDesEncryptError";

    /* renamed from: aA */
    private String f9760aA;

    /* renamed from: aB */
    private String f9761aB = "";

    /* renamed from: aC */
    private String f9762aC = "";

    /* renamed from: aD */
    private String f9763aD;

    /* renamed from: au */
    private String f9764au;

    /* renamed from: av */
    private String f9765av;

    /* renamed from: aw */
    private String f9766aw;

    /* renamed from: ax */
    private String f9767ax;

    /* renamed from: ay */
    private String f9768ay;

    /* renamed from: az */
    private String f9769az;

    public C1442b(Context context, boolean z) {
        context = context != null ? context.getApplicationContext() : context;
        this.f9764au = m28910c();
        this.f9766aw = m28922a(context);
        this.f9767ax = m28923a(z ? 0L : C1436a.C1441c.m28925a(context));
        this.f9768ay = m28904e();
        this.f9769az = m28913b(context);
        this.f9760aA = "-";
        this.f9763aD = "-";
    }

    /* renamed from: a */
    private boolean m28924a() {
        return TextUtils.isEmpty(this.f9762aC);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m28917a(String str, String str2, Throwable th) {
        m28908c(str, str2, m28915a(th));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m28916a(String str, String str2, Throwable th, String str3) {
        String a = m28915a(th);
        m28908c(str, str2, str3 + ": " + a);
    }

    /* renamed from: c */
    private synchronized void m28908c(String str, String str2, String str3) {
        C1487e.m28685d(C1422a.f9587x, String.format("err %s %s %s", str, str2, str3));
        String str4 = "";
        if (!TextUtils.isEmpty(this.f9762aC)) {
            str4 = str4 + "^";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str4);
        Object[] objArr = new Object[4];
        objArr[0] = str;
        objArr[1] = str2;
        objArr[2] = TextUtils.isEmpty(str3) ? "-" : m28912b(str3);
        objArr[3] = m28912b(m28914b());
        sb.append(String.format("%s,%s,%s,%s", objArr));
        this.f9762aC += sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m28918a(String str, String str2, String str3) {
        m28908c(str, str2, str3);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m28911b(String str, String str2, String str3) {
        m28905d("", str, str2 + "|" + str3);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m28919a(String str, String str2) {
        m28905d("", str, str2);
    }

    /* renamed from: d */
    private synchronized void m28905d(String str, String str2, String str3) {
        C1487e.m28688b(C1422a.f9587x, String.format("event %s %s %s", str, str2, str3));
        String str4 = "";
        if (!TextUtils.isEmpty(this.f9761aB)) {
            str4 = str4 + "^";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str4);
        Object[] objArr = new Object[4];
        objArr[0] = TextUtils.isEmpty(str) ? "-" : m28912b(str);
        objArr[1] = m28912b(str2);
        objArr[2] = m28912b(str3);
        objArr[3] = m28912b(m28914b());
        sb.append(String.format("%s,%s,%s,-,-,-,-,-,-,-,-,-,-,%s", objArr));
        this.f9761aB += sb.toString();
    }

    /* renamed from: b */
    private static String m28914b() {
        return new SimpleDateFormat("HH:mm:ss:SSS", Locale.getDefault()).format(new Date());
    }

    /* renamed from: b */
    private static String m28912b(String str) {
        return TextUtils.isEmpty(str) ? "" : str.replace("[", "【").replace("]", "】").replace("(", "（").replace(")", "）").replace(",", "，").replace("^", "~").replace("#", "＃");
    }

    /* renamed from: c */
    private static String m28909c(String str) {
        return TextUtils.isEmpty(str) ? "-" : str;
    }

    /* renamed from: a */
    private static String m28915a(Throwable th) {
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
    public String m28920a(String str) {
        this.f9765av = m28906d(str);
        return String.format("[(%s),(%s),(%s),(%s),(%s),(%s),(%s),(%s),(%s),(%s)]", this.f9764au, this.f9765av, this.f9766aw, this.f9767ax, this.f9768ay, this.f9769az, this.f9760aA, m28909c(this.f9761aB), m28909c(this.f9762aC), this.f9763aD);
    }

    @SuppressLint({"SimpleDateFormat"})
    /* renamed from: c */
    private static String m28910c() {
        return String.format("%s,%s", m28907d(), new SimpleDateFormat("yyyy-MM-dd-HH:mm:ss").format(new Date()));
    }

    /* renamed from: d */
    private static String m28907d() {
        try {
            return UUID.randomUUID().toString();
        } catch (Throwable unused) {
            return "12345678uuid";
        }
    }

    /* renamed from: d */
    private static String m28906d(String str) {
        String str2;
        String str3;
        if (str == null) {
            str = "";
        }
        String[] split = str.split(C1473a.f9908b);
        String str4 = null;
        if (split != null) {
            str3 = null;
            str2 = null;
            String str5 = null;
            for (String str6 : split) {
                String[] split2 = str6.split("=");
                if (split2 != null && split2.length == 2) {
                    if (split2[0].equalsIgnoreCase(f9730ap)) {
                        str3 = split2[1].replace("\"", "");
                    } else if (split2[0].equalsIgnoreCase(f9731aq)) {
                        str2 = split2[1].replace("\"", "");
                    } else if (split2[0].equalsIgnoreCase(f9732ar)) {
                        str5 = split2[1].replace("\"", "");
                    } else if (split2[0].equalsIgnoreCase(f9733as)) {
                        try {
                            JSONObject jSONObject = new JSONObject(C1498l.m28626b(C1473a.m28787a(), split2[1]));
                            if (TextUtils.isEmpty(str2)) {
                                str2 = jSONObject.getString(f9731aq);
                            }
                        } catch (Throwable unused) {
                        }
                    } else if (split2[0].equalsIgnoreCase(f9734at) && TextUtils.isEmpty(str3)) {
                        str3 = split2[1];
                    }
                }
            }
            str4 = str5;
        } else {
            str3 = null;
            str2 = null;
        }
        return String.format("%s,%s,-,%s,-,-,-", m28912b(str4), m28912b(str2), m28912b(str3));
    }

    /* renamed from: a */
    private static String m28922a(Context context) {
        String str = "-";
        String str2 = "-";
        if (context != null) {
            try {
                Context applicationContext = context.getApplicationContext();
                str = applicationContext.getPackageName();
                PackageInfo packageInfo = applicationContext.getPackageManager().getPackageInfo(str, 64);
                str2 = packageInfo.versionName + "|" + m28921a(packageInfo);
            } catch (Throwable unused) {
            }
        }
        return String.format("%s,%s,-,-,-", m28912b(str), m28912b(str2));
    }

    /* renamed from: a */
    private static String m28921a(PackageInfo packageInfo) {
        if (packageInfo == null || packageInfo.signatures == null || packageInfo.signatures.length == 0) {
            return "0";
        }
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(packageInfo.signatures.length);
            for (Signature signature : packageInfo.signatures) {
                String str = "?";
                try {
                    String a = C1498l.m28635a((C1473a) null, signature.toByteArray());
                    str = TextUtils.isEmpty(a) ? "?" : C1498l.m28612f(a).substring(0, 8);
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
    private static String m28923a(long j) {
        String b = m28912b("15.7.7");
        String b2 = m28912b("h.a.3.7.7");
        return String.format("android,3,%s,%s,com.alipay.mcpay,5.0,-,%s,-", b, b2, "~" + j);
    }

    /* renamed from: e */
    private static String m28904e() {
        return String.format("%s,%s,-,-,-", m28912b(C1478c.m28744a(C1475b.m28768a().m28766b()).m28745a()), m28912b(C1475b.m28768a().m28763e()));
    }

    /* renamed from: b */
    private static String m28913b(Context context) {
        return String.format("%s,%s,%s,%s,%s,%s,%s,%s,%s,-", m28912b(C1484b.m28698d(context)), "android", m28912b(Build.VERSION.RELEASE), m28912b(Build.MODEL), "-", m28912b(C1484b.m28704a(context).m28705a()), m28912b(C1484b.m28702b(context).m28694b()), "gw", m28912b(C1484b.m28704a(context).m28703b()));
    }
}
