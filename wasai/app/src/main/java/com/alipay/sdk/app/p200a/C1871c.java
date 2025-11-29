package com.alipay.sdk.app.p200a;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.alipay.sdk.p208h.C1916b;
import com.alipay.sdk.p209i.C1918b;
import com.alipay.sdk.p210j.C1920b;
import com.huawei.hms.framework.common.ContainerUtils;
import java.text.SimpleDateFormat;
import java.util.Date;

/* renamed from: com.alipay.sdk.app.a.c */
/* loaded from: classes.dex */
public final class C1871c {

    /* renamed from: a */
    String f8192a;

    /* renamed from: b */
    String f8193b;

    /* renamed from: c */
    String f8194c;

    /* renamed from: d */
    String f8195d;

    /* renamed from: e */
    String f8196e;

    /* renamed from: f */
    String f8197f;

    /* renamed from: g */
    String f8198g;

    /* renamed from: h */
    String f8199h;

    /* renamed from: i */
    String f8200i = "";

    /* renamed from: j */
    String f8201j;

    public C1871c(Context context) {
        context = context != null ? context.getApplicationContext() : context;
        this.f8192a = String.format("123456789,%s", new SimpleDateFormat("yyyy-MM-dd-HH:mm:ss").format(new Date()));
        this.f8194c = m16484a(context);
        this.f8195d = String.format("android,3,%s,%s,com.alipay.mcpay,5.0,-,-,-", m16483a("15.5.5"), m16483a("h.a.3.5.5"));
        this.f8196e = String.format("%s,%s,-,-,-", m16483a(C1918b.m16391a().f8296a), m16483a(C1916b.m16403a().m16399c()));
        this.f8197f = String.format("%s,%s,%s,%s,%s,%s,%s,%s,%s,-", m16483a(C1920b.m16382d(context)), "android", m16483a(Build.VERSION.RELEASE), m16483a(Build.MODEL), "-", m16483a(C1920b.m16387a(context).m16388a()), m16483a(C1920b.m16384b(context).f8320p), "gw", m16483a(C1920b.m16387a(context).m16385b()));
        this.f8198g = "-";
        this.f8199h = "-";
        this.f8201j = "-";
    }

    /* renamed from: a */
    public final void m16480a(String str, String str2, Throwable th) {
        m16482a(str, str2, m16479a(th));
    }

    /* renamed from: a */
    public final void m16481a(String str, String str2, String str3, String str4) {
        String str5 = "";
        if (!TextUtils.isEmpty(this.f8200i)) {
            str5 = str5 + "^";
        }
        this.f8200i += (str5 + String.format("%s,%s,%s,%s", str, str2, m16483a(str3), str4));
    }

    /* renamed from: a */
    public final void m16482a(String str, String str2, String str3) {
        m16481a(str, str2, str3, "-");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m16483a(String str) {
        return TextUtils.isEmpty(str) ? "" : str.replace("[", "【").replace("]", "】").replace("(", "（").replace(")", "）").replace(",", "，").replace("-", ContainerUtils.KEY_VALUE_DELIMITER).replace("^", "~");
    }

    /* renamed from: a */
    static String m16479a(Throwable th) {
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
                for (int i = 0; i < stackTrace.length; i++) {
                    stringBuffer.append(stackTrace[i].toString() + " 》 ");
                }
            }
        } catch (Throwable unused) {
        }
        return stringBuffer.toString();
    }

    /* renamed from: a */
    private static String m16484a(Context context) {
        String str = "-";
        String str2 = "-";
        if (context != null) {
            try {
                Context applicationContext = context.getApplicationContext();
                str = applicationContext.getPackageName();
                str2 = applicationContext.getPackageManager().getPackageInfo(str, 0).versionName;
            } catch (Throwable unused) {
            }
        }
        return String.format("%s,%s,-,-,-", str, str2);
    }
}
