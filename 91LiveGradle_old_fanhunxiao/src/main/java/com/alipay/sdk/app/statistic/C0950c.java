package com.alipay.sdk.app.statistic;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.os.Build;
import android.text.TextUtils;
import com.alipay.sdk.app.statistic.C0944a;
import com.alipay.sdk.sys.C0978a;
import com.alipay.sdk.sys.C0980b;
import com.alipay.sdk.tid.C0982b;
import com.alipay.sdk.util.C0984a;
import com.alipay.sdk.util.C0986c;
import com.alipay.sdk.util.C0998n;
import com.eclipsesource.p057v8.Platform;
import com.j256.ormlite.stmt.query.SimpleComparison;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.app.statistic.c */
public class C0950c {

    /* renamed from: aA */
    private String f962aA = "";

    /* renamed from: aB */
    private String f963aB;

    /* renamed from: as */
    private String f964as;

    /* renamed from: at */
    private String f965at;

    /* renamed from: au */
    private String f966au;

    /* renamed from: av */
    private String f967av;

    /* renamed from: aw */
    private String f968aw;

    /* renamed from: ax */
    private String f969ax;

    /* renamed from: ay */
    private String f970ay;

    /* renamed from: az */
    private String f971az = "";

    public C0950c(Context context, boolean z) {
        long j;
        context = context != null ? context.getApplicationContext() : context;
        this.f964as = m1131c();
        this.f966au = m1125a(context);
        if (z) {
            j = 0;
        } else {
            j = C0944a.C0948c.m1123a(context);
        }
        this.f967av = m1124a(j);
        this.f968aw = m1134d();
        this.f969ax = m1129b(context);
        this.f970ay = "-";
        this.f963aB = "-";
    }

    /* access modifiers changed from: package-private */
    /* renamed from: a */
    public void mo12671a(String str, String str2, Throwable th) {
        m1133c(str, str2, m1127a(th));
    }

    /* access modifiers changed from: package-private */
    /* renamed from: a */
    public void mo12672a(String str, String str2, Throwable th, String str3) {
        String a = m1127a(th);
        m1133c(str, str2, str3 + ": " + a);
    }

    /* renamed from: c */
    private synchronized void m1133c(String str, String str2, String str3) {
        C0986c.m1321d("mspl", String.format("err %s %s %s", str, str2, str3));
        String str4 = "";
        if (!TextUtils.isEmpty(this.f962aA)) {
            str4 = str4 + "^";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str4);
        Object[] objArr = new Object[4];
        objArr[0] = str;
        objArr[1] = str2;
        objArr[2] = TextUtils.isEmpty(str3) ? "-" : m1130b(str3);
        objArr[3] = m1130b(m1128b());
        sb.append(String.format("%s,%s,%s,%s", objArr));
        this.f962aA += sb.toString();
    }

    /* access modifiers changed from: package-private */
    /* renamed from: a */
    public void mo12670a(String str, String str2, String str3) {
        m1133c(str, str2, str3);
    }

    /* access modifiers changed from: package-private */
    /* renamed from: b */
    public void mo12673b(String str, String str2, String str3) {
        m1136d("", str, str2 + "|" + str3);
    }

    /* access modifiers changed from: package-private */
    /* renamed from: a */
    public void mo12669a(String str, String str2) {
        m1136d("", str, str2);
    }

    /* renamed from: d */
    private synchronized void m1136d(String str, String str2, String str3) {
        C0986c.m1319b("mspl", String.format("event %s %s %s", str, str2, str3));
        String str4 = "";
        if (!TextUtils.isEmpty(this.f971az)) {
            str4 = str4 + "^";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str4);
        Object[] objArr = new Object[4];
        objArr[0] = TextUtils.isEmpty(str) ? "-" : m1130b(str);
        objArr[1] = m1130b(str2);
        objArr[2] = m1130b(str3);
        objArr[3] = m1130b(m1128b());
        sb.append(String.format("%s,%s,%s,-,-,-,-,-,-,-,-,-,-,%s", objArr));
        this.f971az += sb.toString();
    }

    /* renamed from: b */
    private static String m1128b() {
        return new SimpleDateFormat("HH:mm:ss:SSS", Locale.getDefault()).format(new Date());
    }

    /* renamed from: b */
    private static String m1130b(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return str.replace("[", "【").replace("]", "】").replace("(", "（").replace(")", "）").replace(",", "，").replace("^", "~").replace("#", "＃");
    }

    /* renamed from: c */
    private static String m1132c(String str) {
        return TextUtils.isEmpty(str) ? "-" : str;
    }

    /* renamed from: a */
    private static String m1127a(Throwable th) {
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
    public String mo12668a(String str) {
        this.f965at = m1135d(str);
        return String.format("[(%s),(%s),(%s),(%s),(%s),(%s),(%s),(%s),(%s),(%s)]", this.f964as, this.f965at, this.f966au, this.f967av, this.f968aw, this.f969ax, this.f970ay, m1132c(this.f971az), m1132c(this.f962aA), this.f963aB);
    }

    @SuppressLint({"SimpleDateFormat"})
    /* renamed from: c */
    private static String m1131c() {
        return String.format("123456789,%s", new SimpleDateFormat("yyyy-MM-dd-HH:mm:ss").format(new Date()));
    }

    /* renamed from: d */
    private static String m1135d(String str) {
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
                String[] split2 = str6.split(SimpleComparison.EQUAL_TO_OPERATION);
                if (split2 != null && split2.length == 2) {
                    if (split2[0].equalsIgnoreCase("partner")) {
                        str3 = split2[1].replace("\"", "");
                    } else if (split2[0].equalsIgnoreCase("out_trade_no")) {
                        str2 = split2[1].replace("\"", "");
                    } else if (split2[0].equalsIgnoreCase("trade_no")) {
                        str5 = split2[1].replace("\"", "");
                    } else if (split2[0].equalsIgnoreCase("biz_content")) {
                        try {
                            JSONObject jSONObject = new JSONObject(C0998n.m1374b(C0978a.m1258a(), split2[1]));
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
        return String.format("%s,%s,-,%s,-,-,-", m1130b(str4), m1130b(str2), m1130b(str3));
    }

    /* renamed from: a */
    private static String m1125a(Context context) {
        String str;
        String str2 = "-";
        if (context != null) {
            try {
                Context applicationContext = context.getApplicationContext();
                str = applicationContext.getPackageName();
                try {
                    PackageInfo packageInfo = applicationContext.getPackageManager().getPackageInfo(str, 64);
                    str2 = packageInfo.versionName + "|" + m1126a(packageInfo);
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
            }
            return String.format("%s,%s,-,-,-", m1130b(str), m1130b(str2));
        }
        str = str2;
        return String.format("%s,%s,-,-,-", m1130b(str), m1130b(str2));
    }

    /* renamed from: a */
    private static String m1126a(PackageInfo packageInfo) {
        Signature[] signatureArr;
        String str;
        if (packageInfo == null || (signatureArr = packageInfo.signatures) == null || signatureArr.length == 0) {
            return "0";
        }
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(packageInfo.signatures.length);
            for (Signature signature : packageInfo.signatures) {
                try {
                    String a = C0998n.m1363a((C0978a) null, signature.toByteArray());
                    if (TextUtils.isEmpty(a)) {
                        str = "?";
                        sb.append("-");
                        sb.append(str);
                    } else {
                        str = C0998n.m1387f(a).substring(0, 8);
                        sb.append("-");
                        sb.append(str);
                    }
                } catch (Throwable unused) {
                }
            }
            return sb.toString();
        } catch (Throwable unused2) {
            return "?";
        }
    }

    /* renamed from: a */
    private static String m1124a(long j) {
        String b = m1130b("15.7.4");
        String b2 = m1130b("h.a.3.7.4");
        return String.format("android,3,%s,%s,com.alipay.mcpay,5.0,-,%s,-", b, b2, "~" + j);
    }

    /* renamed from: d */
    private static String m1134d() {
        return String.format("%s,%s,-,-,-", m1130b(C0982b.m1285a(C0980b.m1275a().mo12715b()).mo12723a()), m1130b(C0980b.m1275a().mo12717e()));
    }

    /* renamed from: b */
    private static String m1129b(Context context) {
        return String.format("%s,%s,%s,%s,%s,%s,%s,%s,%s,-", m1130b(C0984a.m1308d(context)), Platform.ANDROID, m1130b(Build.VERSION.RELEASE), m1130b(Build.MODEL), "-", m1130b(C0984a.m1305a(context).mo12731a()), m1130b(C0984a.m1306b(context).mo12736b()), "gw", m1130b(C0984a.m1305a(context).mo12732b()));
    }
}
