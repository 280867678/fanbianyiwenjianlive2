package com.alipay.sdk.app.p079a;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.os.Build;
import android.text.TextUtils;
import com.alipay.sdk.app.p079a.C2728a;
import com.alipay.sdk.p078a.C2719a;
import com.alipay.sdk.p086g.C2773a;
import com.alipay.sdk.p086g.C2775b;
import com.alipay.sdk.p087h.C2779d;
import com.alipay.sdk.util.C2785b;
import com.alipay.sdk.util.C2788e;
import com.alipay.sdk.util.C2799o;
import com.xiaomi.mipush.sdk.C16737c;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.app.a.c */
/* loaded from: classes2.dex */
public class C2734c {

    /* renamed from: A */
    public static final String f5448A = "ClientBindException";

    /* renamed from: B */
    public static final String f5449B = "SaveTradeTokenError";

    /* renamed from: C */
    public static final String f5450C = "ClientBindServiceFailed";

    /* renamed from: D */
    public static final String f5451D = "TryStartServiceEx";

    /* renamed from: E */
    public static final String f5452E = "BindWaitTimeoutEx";

    /* renamed from: F */
    public static final String f5453F = "CheckClientExistEx";

    /* renamed from: G */
    public static final String f5454G = "CheckClientSignEx";

    /* renamed from: H */
    public static final String f5455H = "GetInstalledAppEx";

    /* renamed from: I */
    public static final String f5456I = "ParserTidClientKeyEx";

    /* renamed from: J */
    public static final String f5457J = "PgApiInvoke";

    /* renamed from: K */
    public static final String f5458K = "PgBindStarting";

    /* renamed from: L */
    public static final String f5459L = "PgBinded";

    /* renamed from: M */
    public static final String f5460M = "PgBindEnd";

    /* renamed from: N */
    public static final String f5461N = "PgBindPay";

    /* renamed from: O */
    public static final String f5462O = "PgReturn";

    /* renamed from: P */
    public static final String f5463P = "PgWltVer";

    /* renamed from: Q */
    public static final String f5464Q = "PgOpenStarting";

    /* renamed from: R */
    public static final String f5465R = "ErrIntentEx";

    /* renamed from: S */
    public static final String f5466S = "ErrActNull";

    /* renamed from: T */
    public static final String f5467T = "ErrActNull";

    /* renamed from: U */
    public static final String f5468U = "GetInstalledAppEx";

    /* renamed from: V */
    public static final String f5469V = "StartLaunchAppTransEx";

    /* renamed from: W */
    public static final String f5470W = "CheckLaunchAppExistEx";

    /* renamed from: X */
    public static final String f5471X = "LogCurrentAppLaunchSwitch";

    /* renamed from: Y */
    public static final String f5472Y = "LogCurrentQueryTime";

    /* renamed from: Z */
    public static final String f5473Z = "LogCalledPackage";

    /* renamed from: a */
    public static final String f5474a = "net";

    /* renamed from: aa */
    public static final String f5475aa = "LogBindCalledH5";

    /* renamed from: ab */
    public static final String f5476ab = "LogCalledH5";

    /* renamed from: ac */
    public static final String f5477ac = "LogHkLoginByIntent";

    /* renamed from: ad */
    public static final String f5478ad = "SchemePayWrongHashEx";

    /* renamed from: ae */
    public static final String f5479ae = "LogAppLaunchSwitchEnabled";

    /* renamed from: af */
    public static final String f5480af = "H5CbUrlEmpty";

    /* renamed from: ag */
    public static final String f5481ag = "H5CbEx";

    /* renamed from: ah */
    public static final String f5482ah = "BuildSchemePayUriError";

    /* renamed from: ai */
    public static final String f5483ai = "StartActivityEx";

    /* renamed from: aj */
    public static final String f5484aj = "JSONEx";

    /* renamed from: ak */
    public static final String f5485ak = "ParseBundleSerializableError";

    /* renamed from: al */
    public static final String f5486al = "ParseSchemeQueryError";

    /* renamed from: am */
    public static final String f5487am = "tid_context_null";

    /* renamed from: an */
    public static final String f5488an = "partner";

    /* renamed from: ao */
    public static final String f5489ao = "out_trade_no";

    /* renamed from: ap */
    public static final String f5490ap = "trade_no";

    /* renamed from: aq */
    public static final String f5491aq = "biz_content";

    /* renamed from: ar */
    public static final String f5492ar = "app_id";

    /* renamed from: b */
    public static final String f5493b = "biz";

    /* renamed from: c */
    public static final String f5494c = "cp";

    /* renamed from: d */
    public static final String f5495d = "auth";

    /* renamed from: e */
    public static final String f5496e = "third";

    /* renamed from: f */
    public static final String f5497f = "tid";

    /* renamed from: g */
    public static final String f5498g = "FormatResultEx";

    /* renamed from: h */
    public static final String f5499h = "GetApdidEx";

    /* renamed from: i */
    public static final String f5500i = "GetApdidNull";

    /* renamed from: j */
    public static final String f5501j = "GetApdidTimeout";

    /* renamed from: k */
    public static final String f5502k = "GetUtdidEx";

    /* renamed from: l */
    public static final String f5503l = "GetPackageInfoEx";

    /* renamed from: m */
    public static final String f5504m = "NotIncludeSignatures";

    /* renamed from: n */
    public static final String f5505n = "GetInstalledPackagesEx";

    /* renamed from: o */
    public static final String f5506o = "GetPublicKeyFromSignEx";

    /* renamed from: p */
    public static final String f5507p = "H5PayNetworkError";

    /* renamed from: q */
    public static final String f5508q = "H5AuthNetworkError";

    /* renamed from: r */
    public static final String f5509r = "SSLError";

    /* renamed from: s */
    public static final String f5510s = "SSLProceed";

    /* renamed from: t */
    public static final String f5511t = "SSLDenied";

    /* renamed from: u */
    public static final String f5512u = "H5PayDataAnalysisError";

    /* renamed from: v */
    public static final String f5513v = "H5AuthDataAnalysisError";

    /* renamed from: w */
    public static final String f5514w = "PublicKeyUnmatch";

    /* renamed from: x */
    public static final String f5515x = "ClientBindFailed";

    /* renamed from: y */
    public static final String f5516y = "TriDesEncryptError";

    /* renamed from: z */
    public static final String f5517z = "TriDesDecryptError";

    /* renamed from: aB */
    private String f5519aB;

    /* renamed from: as */
    private String f5520as;

    /* renamed from: at */
    private String f5521at;

    /* renamed from: au */
    private String f5522au;

    /* renamed from: av */
    private String f5523av;

    /* renamed from: aw */
    private String f5524aw;

    /* renamed from: ax */
    private String f5525ax;

    /* renamed from: ay */
    private String f5526ay;

    /* renamed from: az */
    private String f5527az = "";

    /* renamed from: aA */
    private String f5518aA = "";

    public C2734c(Context context, boolean z) {
        context = context != null ? context.getApplicationContext() : context;
        this.f5520as = m66804c();
        this.f5522au = m66816a(context);
        this.f5523av = m66817a(z ? 0L : C2728a.C2732c.m66819a(context));
        this.f5524aw = m66801d();
        this.f5525ax = m66807b(context);
        this.f5526ay = C16737c.f52603s;
        this.f5519aB = C16737c.f52603s;
    }

    /* renamed from: a */
    private boolean m66818a() {
        return TextUtils.isEmpty(this.f5518aA);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m66811a(String str, String str2, Throwable th) {
        m66802c(str, str2, m66809a(th));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m66810a(String str, String str2, Throwable th, String str3) {
        String a = m66809a(th);
        m66802c(str, str2, str3 + ": " + a);
    }

    /* renamed from: c */
    private synchronized void m66802c(String str, String str2, String str3) {
        C2788e.m66573d(C2719a.f5359x, String.format("err %s %s %s", str, str2, str3));
        String str4 = "";
        if (!TextUtils.isEmpty(this.f5518aA)) {
            str4 = str4 + "^";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str4);
        Object[] objArr = new Object[4];
        objArr[0] = str;
        objArr[1] = str2;
        objArr[2] = TextUtils.isEmpty(str3) ? C16737c.f52603s : m66806b(str3);
        objArr[3] = m66806b(m66808b());
        sb.append(String.format("%s,%s,%s,%s", objArr));
        this.f5518aA += sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m66812a(String str, String str2, String str3) {
        m66802c(str, str2, str3);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m66805b(String str, String str2, String str3) {
        m66799d("", str, str2 + "|" + str3);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m66813a(String str, String str2) {
        m66799d("", str, str2);
    }

    /* renamed from: d */
    private synchronized void m66799d(String str, String str2, String str3) {
        C2788e.m66576b(C2719a.f5359x, String.format("event %s %s %s", str, str2, str3));
        String str4 = "";
        if (!TextUtils.isEmpty(this.f5527az)) {
            str4 = str4 + "^";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str4);
        Object[] objArr = new Object[4];
        objArr[0] = TextUtils.isEmpty(str) ? C16737c.f52603s : m66806b(str);
        objArr[1] = m66806b(str2);
        objArr[2] = m66806b(str3);
        objArr[3] = m66806b(m66808b());
        sb.append(String.format("%s,%s,%s,-,-,-,-,-,-,-,-,-,-,%s", objArr));
        this.f5527az += sb.toString();
    }

    /* renamed from: b */
    private static String m66808b() {
        return new SimpleDateFormat("HH:mm:ss:SSS", Locale.getDefault()).format(new Date());
    }

    /* renamed from: b */
    private static String m66806b(String str) {
        return TextUtils.isEmpty(str) ? "" : str.replace("[", "【").replace("]", "】").replace("(", "（").replace(")", "）").replace(C16737c.f52602r, "，").replace("^", C16737c.f52580J).replace("#", "＃");
    }

    /* renamed from: c */
    private static String m66803c(String str) {
        return TextUtils.isEmpty(str) ? C16737c.f52603s : str;
    }

    /* renamed from: a */
    private static String m66809a(Throwable th) {
        if (th == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        try {
            stringBuffer.append(th.getClass().getName());
            stringBuffer.append(C16737c.f52579I);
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
    public String m66814a(String str) {
        this.f5521at = m66800d(str);
        return String.format("[(%s),(%s),(%s),(%s),(%s),(%s),(%s),(%s),(%s),(%s)]", this.f5520as, this.f5521at, this.f5522au, this.f5523av, this.f5524aw, this.f5525ax, this.f5526ay, m66803c(this.f5527az), m66803c(this.f5518aA), this.f5519aB);
    }

    @SuppressLint({"SimpleDateFormat"})
    /* renamed from: c */
    private static String m66804c() {
        return String.format("123456789,%s", new SimpleDateFormat("yyyy-MM-dd-HH:mm:ss").format(new Date()));
    }

    /* renamed from: d */
    private static String m66800d(String str) {
        String str2;
        String str3;
        if (str == null) {
            str = "";
        }
        String[] split = str.split(C2773a.f5664b);
        String str4 = null;
        if (split != null) {
            str3 = null;
            str2 = null;
            String str5 = null;
            for (String str6 : split) {
                String[] split2 = str6.split("=");
                if (split2 != null && split2.length == 2) {
                    if (split2[0].equalsIgnoreCase(f5488an)) {
                        str3 = split2[1].replace("\"", "");
                    } else if (split2[0].equalsIgnoreCase(f5489ao)) {
                        str2 = split2[1].replace("\"", "");
                    } else if (split2[0].equalsIgnoreCase(f5490ap)) {
                        str5 = split2[1].replace("\"", "");
                    } else if (split2[0].equalsIgnoreCase(f5491aq)) {
                        try {
                            JSONObject jSONObject = new JSONObject(C2799o.m66518b(C2773a.m66679a(), split2[1]));
                            if (TextUtils.isEmpty(str2)) {
                                str2 = jSONObject.getString(f5489ao);
                            }
                        } catch (Throwable unused) {
                        }
                    } else if (split2[0].equalsIgnoreCase("app_id") && TextUtils.isEmpty(str3)) {
                        str3 = split2[1];
                    }
                }
            }
            str4 = str5;
        } else {
            str3 = null;
            str2 = null;
        }
        return String.format("%s,%s,-,%s,-,-,-", m66806b(str4), m66806b(str2), m66806b(str3));
    }

    /* renamed from: a */
    private static String m66816a(Context context) {
        String packageName;
        String str = C16737c.f52603s;
        if (context != null) {
            try {
                Context applicationContext = context.getApplicationContext();
                packageName = applicationContext.getPackageName();
                try {
                    PackageInfo packageInfo = applicationContext.getPackageManager().getPackageInfo(packageName, 64);
                    str = packageInfo.versionName + "|" + m66815a(packageInfo);
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
            }
            return String.format("%s,%s,-,-,-", m66806b(packageName), m66806b(str));
        }
        packageName = str;
        return String.format("%s,%s,-,-,-", m66806b(packageName), m66806b(str));
    }

    /* renamed from: a */
    private static String m66815a(PackageInfo packageInfo) {
        String str;
        String a;
        if (packageInfo == null || packageInfo.signatures == null || packageInfo.signatures.length == 0) {
            return "0";
        }
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(packageInfo.signatures.length);
            for (Signature signature : packageInfo.signatures) {
                try {
                    a = C2799o.m66526a((C2773a) null, signature.toByteArray());
                } catch (Throwable unused) {
                }
                if (TextUtils.isEmpty(a)) {
                    str = "?";
                    sb.append(C16737c.f52603s);
                    sb.append(str);
                } else {
                    str = C2799o.m66507f(a).substring(0, 8);
                    sb.append(C16737c.f52603s);
                    sb.append(str);
                }
            }
            return sb.toString();
        } catch (Throwable unused2) {
            return "?";
        }
    }

    /* renamed from: a */
    private static String m66817a(long j) {
        String b = m66806b("15.7.4");
        String b2 = m66806b("h.a.3.7.4");
        return String.format("android,3,%s,%s,com.alipay.mcpay,5.0,-,%s,-", b, b2, C16737c.f52580J + j);
    }

    /* renamed from: d */
    private static String m66801d() {
        return String.format("%s,%s,-,-,-", m66806b(C2779d.m66634a(C2775b.m66662a().m66660b()).m66635a()), m66806b(C2775b.m66662a().m66657e()));
    }

    /* renamed from: b */
    private static String m66807b(Context context) {
        return String.format("%s,%s,%s,%s,%s,%s,%s,%s,%s,-", m66806b(C2785b.m66586d(context)), "android", m66806b(Build.VERSION.RELEASE), m66806b(Build.MODEL), C16737c.f52603s, m66806b(C2785b.m66592a(context).m66593a()), m66806b(C2785b.m66590b(context).m66582b()), "gw", m66806b(C2785b.m66592a(context).m66591b()));
    }
}
