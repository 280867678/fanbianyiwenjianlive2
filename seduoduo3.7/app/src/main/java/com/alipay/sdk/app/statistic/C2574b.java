package com.alipay.sdk.app.statistic;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.os.Build;
import android.text.TextUtils;
import com.alipay.sdk.app.statistic.C2568a;
import com.alipay.sdk.sys.C2605a;
import com.alipay.sdk.sys.C2607b;
import com.alipay.sdk.tid.C2608a;
import com.alipay.sdk.util.C2610a;
import com.alipay.sdk.util.C2613c;
import com.alipay.sdk.util.C2625k;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.UUID;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.app.statistic.b */
/* loaded from: classes.dex */
public class C2574b {

    /* renamed from: a */
    public String f8831a;

    /* renamed from: b */
    public String f8832b;

    /* renamed from: c */
    public String f8833c;

    /* renamed from: d */
    public String f8834d;

    /* renamed from: e */
    public String f8835e;

    /* renamed from: f */
    public String f8836f;

    /* renamed from: g */
    public String f8837g;

    /* renamed from: h */
    public String f8838h = "";

    /* renamed from: i */
    public String f8839i = "";

    /* renamed from: j */
    public String f8840j;

    public C2574b(Context context, boolean z) {
        context = context != null ? context.getApplicationContext() : context;
        this.f8831a = m35638b();
        this.f8833c = m35646a(context);
        this.f8834d = m35647a(z ? 0L : C2568a.C2573c.m35649a(context));
        this.f8835e = m35631d();
        this.f8836f = m35637b(context);
        this.f8837g = "-";
        this.f8840j = "-";
    }

    /* renamed from: a */
    public void m35641a(String str, String str2, Throwable th) {
        m35632c(str, str2, m35639a(th));
    }

    /* renamed from: b */
    public void m35635b(String str, String str2, String str3) {
        m35629d("", str, str2 + "|" + str3);
    }

    /* renamed from: c */
    public final synchronized void m35632c(String str, String str2, String str3) {
        C2613c.m35462d("mspl", String.format("err %s %s %s", str, str2, str3));
        String str4 = "";
        if (!TextUtils.isEmpty(this.f8839i)) {
            str4 = str4 + "^";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str4);
        Object[] objArr = new Object[4];
        objArr[0] = str;
        objArr[1] = str2;
        objArr[2] = TextUtils.isEmpty(str3) ? "-" : m35636b(str3);
        objArr[3] = m35636b(m35648a());
        sb.append(String.format("%s,%s,%s,%s", objArr));
        this.f8839i += sb.toString();
    }

    /* renamed from: d */
    public final synchronized void m35629d(String str, String str2, String str3) {
        C2613c.m35465b("mspl", String.format("event %s %s %s", str, str2, str3));
        String str4 = "";
        if (!TextUtils.isEmpty(this.f8838h)) {
            str4 = str4 + "^";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str4);
        Object[] objArr = new Object[4];
        objArr[0] = TextUtils.isEmpty(str) ? "-" : m35636b(str);
        objArr[1] = m35636b(str2);
        objArr[2] = m35636b(str3);
        objArr[3] = m35636b(m35648a());
        sb.append(String.format("%s,%s,%s,-,-,-,-,-,-,-,-,-,-,%s", objArr));
        this.f8838h += sb.toString();
    }

    /* renamed from: b */
    public static String m35636b(String str) {
        return TextUtils.isEmpty(str) ? "" : str.replace("[", "【").replace("]", "】").replace("(", "（").replace(")", "）").replace(",", "，").replace("^", "~").replace("#", "＃");
    }

    /* renamed from: a */
    public void m35640a(String str, String str2, Throwable th, String str3) {
        String a = m35639a(th);
        m35632c(str, str2, str3 + ": " + a);
    }

    /* renamed from: a */
    public void m35642a(String str, String str2, String str3) {
        m35632c(str, str2, str3);
    }

    /* renamed from: a */
    public void m35643a(String str, String str2) {
        m35629d("", str, str2);
    }

    /* renamed from: a */
    public static String m35648a() {
        return new SimpleDateFormat("HH:mm:ss:SSS", Locale.getDefault()).format(new Date());
    }

    /* renamed from: a */
    public static String m35639a(Throwable th) {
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

    @SuppressLint({"SimpleDateFormat"})
    /* renamed from: b */
    public static String m35638b() {
        return String.format("%s,%s", m35634c(), new SimpleDateFormat("yyyy-MM-dd-HH:mm:ss").format(new Date()));
    }

    /* renamed from: c */
    public static String m35633c(String str) {
        return TextUtils.isEmpty(str) ? "-" : str;
    }

    /* renamed from: c */
    public static String m35634c() {
        try {
            return UUID.randomUUID().toString();
        } catch (Throwable unused) {
            return "12345678uuid";
        }
    }

    /* renamed from: d */
    public static String m35630d(String str) {
        String str2;
        String str3;
        if (str == null) {
            str = "";
        }
        String[] split = str.split("&");
        String str4 = null;
        if (split != null) {
            str3 = null;
            str2 = null;
            String str5 = null;
            for (String str6 : split) {
                String[] split2 = str6.split("=");
                if (split2 != null && split2.length == 2) {
                    if (split2[0].equalsIgnoreCase("partner")) {
                        str3 = split2[1].replace("\"", "");
                    } else if (split2[0].equalsIgnoreCase("out_trade_no")) {
                        str2 = split2[1].replace("\"", "");
                    } else if (split2[0].equalsIgnoreCase("trade_no")) {
                        str5 = split2[1].replace("\"", "");
                    } else if (split2[0].equalsIgnoreCase("biz_content")) {
                        try {
                            JSONObject jSONObject = new JSONObject(C2625k.m35405b(C2605a.m35522a(), split2[1]));
                            if (TextUtils.isEmpty(str2)) {
                                str2 = jSONObject.getString("out_trade_no");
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
        return String.format("%s,%s,-,%s,-,-,-", m35636b(str4), m35636b(str2), m35636b(str3));
    }

    /* renamed from: b */
    public static String m35637b(Context context) {
        return String.format("%s,%s,%s,%s,%s,%s,%s,%s,%s,-", m35636b(C2610a.m35471c(context)), "android", m35636b(Build.VERSION.RELEASE), m35636b(Build.MODEL), "-", m35636b(C2610a.m35475a(context).m35476a()), m35636b(C2610a.m35473b(context).m35458d()), "gw", m35636b(C2610a.m35475a(context).m35474b()));
    }

    /* renamed from: a */
    public String m35644a(String str) {
        this.f8832b = m35630d(str);
        return String.format("[(%s),(%s),(%s),(%s),(%s),(%s),(%s),(%s),(%s),(%s)]", this.f8831a, this.f8832b, this.f8833c, this.f8834d, this.f8835e, this.f8836f, this.f8837g, m35633c(this.f8838h), m35633c(this.f8839i), this.f8840j);
    }

    /* renamed from: a */
    public static String m35646a(Context context) {
        String packageName;
        String str = "-";
        if (context != null) {
            try {
                Context applicationContext = context.getApplicationContext();
                packageName = applicationContext.getPackageName();
                try {
                    PackageInfo packageInfo = applicationContext.getPackageManager().getPackageInfo(packageName, 64);
                    str = packageInfo.versionName + "|" + m35645a(packageInfo);
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
            }
            return String.format("%s,%s,-,-,-", m35636b(packageName), m35636b(str));
        }
        packageName = str;
        return String.format("%s,%s,-,-,-", m35636b(packageName), m35636b(str));
    }

    /* renamed from: a */
    public static String m35645a(PackageInfo packageInfo) {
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
                    a = C2625k.m35414a((C2605a) null, signature.toByteArray());
                } catch (Throwable unused) {
                }
                if (TextUtils.isEmpty(a)) {
                    str = "?";
                    sb.append("-");
                    sb.append(str);
                } else {
                    str = C2625k.m35391f(a).substring(0, 8);
                    sb.append("-");
                    sb.append(str);
                }
            }
            return sb.toString();
        } catch (Throwable unused2) {
            return "?";
        }
    }

    /* renamed from: d */
    public static String m35631d() {
        return String.format("%s,%s,-,-,-", m35636b(C2608a.m35496a(C2607b.m35503a().m35501b()).m35497a()), m35636b(C2607b.m35503a().m35498e()));
    }

    /* renamed from: a */
    public static String m35647a(long j) {
        String b = m35636b("15.7.6");
        String b2 = m35636b("h.a.3.7.6");
        return String.format("android,3,%s,%s,com.alipay.mcpay,5.0,-,%s,-", b, b2, "~" + j);
    }
}
