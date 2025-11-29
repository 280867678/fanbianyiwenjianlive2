package com.alipay.sdk.p080b;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.widget.TextView;
import com.alipay.mobilesecuritysdk.face.SecurityClientMobile;
import com.alipay.sdk.app.C2742i;
import com.alipay.sdk.app.OpenAuthTask;
import com.alipay.sdk.app.p079a.C2728a;
import com.alipay.sdk.app.p079a.C2734c;
import com.alipay.sdk.p078a.C2719a;
import com.alipay.sdk.p078a.C2720b;
import com.alipay.sdk.p086g.C2773a;
import com.alipay.sdk.p086g.C2775b;
import com.alipay.sdk.p087h.C2779d;
import com.alipay.sdk.util.C2785b;
import com.alipay.sdk.util.C2788e;
import com.alipay.sdk.util.C2794j;
import com.alipay.sdk.util.C2799o;
import com.sensorsdata.analytics.android.sdk.AopConstants;
import com.tomatolive.library.utils.ConstantUtils;
import com.youdao.sdk.app.other.AbstractC17353t;
import java.util.HashMap;
import java.util.Random;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* renamed from: com.alipay.sdk.b.c */
/* loaded from: classes2.dex */
public class C2749c {

    /* renamed from: a */
    private static final String f5605a = "virtualImeiAndImsi";

    /* renamed from: b */
    private static final String f5606b = "virtual_imei";

    /* renamed from: c */
    private static final String f5607c = "virtual_imsi";

    /* renamed from: d */
    private static volatile C2749c f5608d;

    /* renamed from: e */
    private String f5609e;

    /* renamed from: f */
    private String f5610f = "sdk-and-lite";

    /* renamed from: g */
    private String f5611g;

    /* renamed from: e */
    private static String m66742e() {
        return "1";
    }

    /* renamed from: f */
    private static String m66741f() {
        return "-1;-1";
    }

    /* renamed from: a */
    public String m66755a() {
        return this.f5611g;
    }

    private C2749c() {
        String a = C2742i.m66795a();
        if (!C2742i.m66793b()) {
            this.f5610f += '_' + a;
        }
    }

    /* renamed from: b */
    public static synchronized C2749c m66750b() {
        C2749c cVar;
        synchronized (C2749c.class) {
            if (f5608d == null) {
                f5608d = new C2749c();
            }
            cVar = f5608d;
        }
        return cVar;
    }

    /* renamed from: a */
    public static synchronized void m66751a(String str) {
        synchronized (C2749c.class) {
            if (!TextUtils.isEmpty(str)) {
                PreferenceManager.getDefaultSharedPreferences(C2775b.m66662a().m66660b()).edit().putString(C2720b.f5368i, str).apply();
                C2719a.f5340e = str;
            }
        }
    }

    /* renamed from: b */
    private static String m66749b(Context context) {
        return Float.toString(new TextView(context).getTextSize());
    }

    /* renamed from: a */
    public String m66752a(C2773a aVar, C2779d dVar) {
        Context b = C2775b.m66662a().m66660b();
        C2785b a = C2785b.m66592a(b);
        if (TextUtils.isEmpty(this.f5609e)) {
            String b2 = C2799o.m66522b();
            String c = C2799o.m66516c();
            String d = C2799o.m66512d(b);
            String f = C2799o.m66508f(b);
            String e = C2799o.m66510e(b);
            String b3 = m66749b(b);
            this.f5609e = "Msp/15.7.4 (" + b2 + C2794j.f5764b + c + C2794j.f5764b + d + C2794j.f5764b + f + C2794j.f5764b + e + C2794j.f5764b + b3;
        }
        String b4 = C2785b.m66590b(b).m66582b();
        String g = C2799o.m66506g(b);
        String e2 = m66742e();
        String a2 = a.m66593a();
        String b5 = a.m66591b();
        String d2 = m66744d();
        String c2 = m66747c();
        if (dVar != null) {
            this.f5611g = dVar.m66630b();
        }
        String replace = Build.MANUFACTURER.replace(C2794j.f5764b, ConstantUtils.PLACEHOLDER_STR_ONE);
        String replace2 = Build.MODEL.replace(C2794j.f5764b, ConstantUtils.PLACEHOLDER_STR_ONE);
        boolean d3 = C2775b.m66658d();
        String d4 = a.m66587d();
        String c3 = m66746c(b);
        String d5 = m66743d(b);
        StringBuilder sb = new StringBuilder();
        sb.append(this.f5609e);
        sb.append(C2794j.f5764b);
        sb.append(b4);
        sb.append(C2794j.f5764b);
        sb.append(g);
        sb.append(C2794j.f5764b);
        sb.append(e2);
        sb.append(C2794j.f5764b);
        sb.append(a2);
        sb.append(C2794j.f5764b);
        sb.append(b5);
        sb.append(C2794j.f5764b);
        sb.append(this.f5611g);
        sb.append(C2794j.f5764b);
        sb.append(replace);
        sb.append(C2794j.f5764b);
        sb.append(replace2);
        sb.append(C2794j.f5764b);
        sb.append(d3);
        sb.append(C2794j.f5764b);
        sb.append(d4);
        sb.append(C2794j.f5764b);
        sb.append(m66741f());
        sb.append(C2794j.f5764b);
        sb.append(this.f5610f);
        sb.append(C2794j.f5764b);
        sb.append(d2);
        sb.append(C2794j.f5764b);
        sb.append(c2);
        sb.append(C2794j.f5764b);
        sb.append(c3);
        sb.append(C2794j.f5764b);
        sb.append(d5);
        if (dVar != null) {
            HashMap hashMap = new HashMap();
            hashMap.put("tid", C2779d.m66634a(b).m66635a());
            hashMap.put(C2720b.f5366g, C2775b.m66662a().m66657e());
            String c4 = m66745c(aVar, b, hashMap);
            if (!TextUtils.isEmpty(c4)) {
                sb.append(C2794j.f5764b);
                sb.append(c4);
            }
        }
        sb.append(")");
        return sb.toString();
    }

    /* renamed from: c */
    public static String m66747c() {
        String str;
        Context b = C2775b.m66662a().m66660b();
        SharedPreferences sharedPreferences = b.getSharedPreferences(f5605a, 0);
        String string = sharedPreferences.getString(f5606b, null);
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        if (TextUtils.isEmpty(C2779d.m66634a(b).m66635a())) {
            str = m66740g();
        } else {
            str = C2785b.m66592a(b).m66591b();
        }
        String str2 = str;
        sharedPreferences.edit().putString(f5606b, str2).apply();
        return str2;
    }

    /* renamed from: d */
    public static String m66744d() {
        String str;
        Context b = C2775b.m66662a().m66660b();
        SharedPreferences sharedPreferences = b.getSharedPreferences(f5605a, 0);
        String string = sharedPreferences.getString(f5607c, null);
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        if (TextUtils.isEmpty(C2779d.m66634a(b).m66635a())) {
            String e = C2775b.m66662a().m66657e();
            if (TextUtils.isEmpty(e)) {
                str = m66740g();
            } else {
                str = e.substring(3, 18);
            }
        } else {
            str = C2785b.m66592a(b).m66593a();
        }
        String str2 = str;
        sharedPreferences.edit().putString(f5607c, str2).apply();
        return str2;
    }

    /* renamed from: g */
    private static String m66740g() {
        String hexString = Long.toHexString(System.currentTimeMillis());
        Random random = new Random();
        return hexString + (random.nextInt(OpenAuthTask.f5399a) + 1000);
    }

    /* renamed from: c */
    private static String m66746c(Context context) {
        WifiInfo connectionInfo = ((WifiManager) context.getApplicationContext().getSystemService(AopConstants.WIFI)).getConnectionInfo();
        return connectionInfo != null ? connectionInfo.getSSID() : "-1";
    }

    /* renamed from: d */
    private static String m66743d(Context context) {
        WifiInfo connectionInfo = ((WifiManager) context.getApplicationContext().getSystemService(AopConstants.WIFI)).getConnectionInfo();
        return connectionInfo != null ? connectionInfo.getBSSID() : AbstractC17353t.f55153h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static String m66748b(C2773a aVar, Context context, HashMap<String, String> hashMap) {
        String str;
        try {
            str = SecurityClientMobile.GetApdid(context, hashMap);
        } catch (Throwable th) {
            C2788e.m66577a(th);
            C2728a.m66835a(aVar, C2734c.f5496e, C2734c.f5499h, th);
            str = "";
        }
        if (TextUtils.isEmpty(str)) {
            C2728a.m66836a(aVar, C2734c.f5496e, C2734c.f5500i, "apdid == null");
        }
        C2788e.m66579a(C2719a.f5359x, "apdid:" + str);
        return str;
    }

    /* renamed from: c */
    private static String m66745c(C2773a aVar, Context context, HashMap<String, String> hashMap) {
        try {
            return (String) Executors.newFixedThreadPool(2).submit(new CallableC2750d(aVar, context, hashMap)).get(3000L, TimeUnit.MILLISECONDS);
        } catch (Throwable th) {
            C2728a.m66835a(aVar, C2734c.f5496e, C2734c.f5501j, th);
            return "";
        }
    }

    /* renamed from: a */
    public static String m66754a(Context context) {
        if (context == null) {
            return "";
        }
        try {
            StringBuilder sb = new StringBuilder();
            String packageName = context.getPackageName();
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            sb.append("(");
            sb.append(packageName);
            sb.append(C2794j.f5764b);
            sb.append(packageInfo.versionCode);
            sb.append(")");
            return sb.toString();
        } catch (Exception unused) {
            return "";
        }
    }
}
