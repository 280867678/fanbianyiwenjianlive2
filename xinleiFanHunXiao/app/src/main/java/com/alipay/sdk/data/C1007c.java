package com.alipay.sdk.data;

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
import com.alipay.sdk.app.C0991i;
import com.alipay.sdk.app.OpenAuthTask;
import com.alipay.sdk.app.statistic.C0994a;
import com.alipay.sdk.app.statistic.C1000c;
import com.alipay.sdk.cons.C1001a;
import com.alipay.sdk.cons.C1002b;
import com.alipay.sdk.sys.C1031a;
import com.alipay.sdk.sys.C1033b;
import com.alipay.sdk.tid.C1035b;
import com.alipay.sdk.util.C1037a;
import com.alipay.sdk.util.C1040c;
import com.alipay.sdk.util.C1047i;
import com.alipay.sdk.util.C1052n;
import com.slzhibo.library.analytics.AopConstants;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.HashMap;
import java.util.Random;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* renamed from: com.alipay.sdk.data.c */
/* loaded from: classes.dex */
public class C1007c {

    /* renamed from: a */
    private static final String f495a = "virtualImeiAndImsi";

    /* renamed from: b */
    private static final String f496b = "virtual_imei";

    /* renamed from: c */
    private static final String f497c = "virtual_imsi";

    /* renamed from: d */
    private static volatile C1007c f498d;

    /* renamed from: e */
    private String f499e;

    /* renamed from: f */
    private String f500f = "sdk-and-lite";

    /* renamed from: g */
    private String f501g;

    /* renamed from: e */
    private static String m2299e() {
        return "1";
    }

    /* renamed from: f */
    private static String m2298f() {
        return "-1;-1";
    }

    /* renamed from: a */
    public String m2312a() {
        return this.f501g;
    }

    private C1007c() {
        String a = C0991i.m2393a();
        if (!C0991i.m2391b()) {
            this.f500f += '_' + a;
        }
    }

    /* renamed from: b */
    public static synchronized C1007c m2307b() {
        C1007c cVar;
        synchronized (C1007c.class) {
            if (f498d == null) {
                f498d = new C1007c();
            }
            cVar = f498d;
        }
        return cVar;
    }

    /* renamed from: a */
    public static synchronized void m2308a(String str) {
        synchronized (C1007c.class) {
            if (!TextUtils.isEmpty(str)) {
                PreferenceManager.getDefaultSharedPreferences(C1033b.m2214a().m2212b()).edit().putString(C1002b.f440i, str).apply();
                C1001a.f412e = str;
            }
        }
    }

    /* renamed from: b */
    private static String m2306b(Context context) {
        return Float.toString(new TextView(context).getTextSize());
    }

    /* renamed from: a */
    public String m2309a(C1031a aVar, C1035b bVar) {
        Context b = C1033b.m2214a().m2212b();
        C1037a a = C1037a.m2170a(b);
        if (TextUtils.isEmpty(this.f499e)) {
            String b2 = C1052n.m2100b();
            String c = C1052n.m2094c();
            String d = C1052n.m2090d(b);
            String f = C1052n.m2086f(b);
            String e = C1052n.m2088e(b);
            String b3 = m2306b(b);
            this.f499e = "Msp/15.7.4 (" + b2 + C1047i.f649b + c + C1047i.f649b + d + C1047i.f649b + f + C1047i.f649b + e + C1047i.f649b + b3;
        }
        String b4 = C1037a.m2168b(b).m2150b();
        String g = C1052n.m2084g(b);
        String e2 = m2299e();
        String a2 = a.m2171a();
        String b5 = a.m2169b();
        String d2 = m2301d();
        String c2 = m2304c();
        if (bVar != null) {
            this.f501g = bVar.m2196b();
        }
        String replace = Build.MANUFACTURER.replace(C1047i.f649b, ConstantUtils.PLACEHOLDER_STR_ONE);
        String replace2 = Build.MODEL.replace(C1047i.f649b, ConstantUtils.PLACEHOLDER_STR_ONE);
        boolean d3 = C1033b.m2210d();
        String d4 = a.m2165d();
        String c3 = m2303c(b);
        String d5 = m2300d(b);
        StringBuilder sb = new StringBuilder();
        sb.append(this.f499e);
        sb.append(C1047i.f649b);
        sb.append(b4);
        sb.append(C1047i.f649b);
        sb.append(g);
        sb.append(C1047i.f649b);
        sb.append(e2);
        sb.append(C1047i.f649b);
        sb.append(a2);
        sb.append(C1047i.f649b);
        sb.append(b5);
        sb.append(C1047i.f649b);
        sb.append(this.f501g);
        sb.append(C1047i.f649b);
        sb.append(replace);
        sb.append(C1047i.f649b);
        sb.append(replace2);
        sb.append(C1047i.f649b);
        sb.append(d3);
        sb.append(C1047i.f649b);
        sb.append(d4);
        sb.append(C1047i.f649b);
        sb.append(m2298f());
        sb.append(C1047i.f649b);
        sb.append(this.f500f);
        sb.append(C1047i.f649b);
        sb.append(d2);
        sb.append(C1047i.f649b);
        sb.append(c2);
        sb.append(C1047i.f649b);
        sb.append(c3);
        sb.append(C1047i.f649b);
        sb.append(d5);
        if (bVar != null) {
            HashMap hashMap = new HashMap();
            hashMap.put("tid", C1035b.m2200a(b).m2201a());
            hashMap.put(C1002b.f438g, C1033b.m2214a().m2209e());
            String c4 = m2302c(aVar, b, hashMap);
            if (!TextUtils.isEmpty(c4)) {
                sb.append(C1047i.f649b);
                sb.append(c4);
            }
        }
        sb.append(")");
        return sb.toString();
    }

    /* renamed from: c */
    public static String m2304c() {
        String str;
        Context b = C1033b.m2214a().m2212b();
        SharedPreferences sharedPreferences = b.getSharedPreferences(f495a, 0);
        String string = sharedPreferences.getString(f496b, null);
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        if (TextUtils.isEmpty(C1035b.m2200a(b).m2201a())) {
            str = m2297g();
        } else {
            str = C1037a.m2170a(b).m2169b();
        }
        String str2 = str;
        sharedPreferences.edit().putString(f496b, str2).apply();
        return str2;
    }

    /* renamed from: d */
    public static String m2301d() {
        String str;
        Context b = C1033b.m2214a().m2212b();
        SharedPreferences sharedPreferences = b.getSharedPreferences(f495a, 0);
        String string = sharedPreferences.getString(f497c, null);
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        if (TextUtils.isEmpty(C1035b.m2200a(b).m2201a())) {
            String e = C1033b.m2214a().m2209e();
            if (TextUtils.isEmpty(e)) {
                str = m2297g();
            } else {
                str = e.substring(3, 18);
            }
        } else {
            str = C1037a.m2170a(b).m2171a();
        }
        String str2 = str;
        sharedPreferences.edit().putString(f497c, str2).apply();
        return str2;
    }

    /* renamed from: g */
    private static String m2297g() {
        String hexString = Long.toHexString(System.currentTimeMillis());
        Random random = new Random();
        return hexString + (random.nextInt(OpenAuthTask.f253OK) + 1000);
    }

    /* renamed from: c */
    private static String m2303c(Context context) {
        WifiInfo connectionInfo = ((WifiManager) context.getApplicationContext().getSystemService(AopConstants.WIFI)).getConnectionInfo();
        return connectionInfo != null ? connectionInfo.getSSID() : "-1";
    }

    /* renamed from: d */
    private static String m2300d(Context context) {
        WifiInfo connectionInfo = ((WifiManager) context.getApplicationContext().getSystemService(AopConstants.WIFI)).getConnectionInfo();
        return connectionInfo != null ? connectionInfo.getBSSID() : "00";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static String m2305b(C1031a aVar, Context context, HashMap<String, String> hashMap) {
        String str;
        try {
            str = SecurityClientMobile.GetApdid(context, hashMap);
        } catch (Throwable th) {
            C1040c.m2158a(th);
            C0994a.m2373a(aVar, "third", C1000c.f379h, th);
            str = "";
        }
        if (TextUtils.isEmpty(str)) {
            C0994a.m2374a(aVar, "third", C1000c.f380i, "apdid == null");
        }
        C1040c.m2160a(C1001a.f431x, "apdid:" + str);
        return str;
    }

    /* renamed from: c */
    private static String m2302c(C1031a aVar, Context context, HashMap<String, String> hashMap) {
        try {
            return (String) Executors.newFixedThreadPool(2).submit(new CallableC1008d(aVar, context, hashMap)).get(3000L, TimeUnit.MILLISECONDS);
        } catch (Throwable th) {
            C0994a.m2373a(aVar, "third", C1000c.f381j, th);
            return "";
        }
    }

    /* renamed from: a */
    public static String m2311a(Context context) {
        if (context == null) {
            return "";
        }
        try {
            StringBuilder sb = new StringBuilder();
            String packageName = context.getPackageName();
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            sb.append("(");
            sb.append(packageName);
            sb.append(C1047i.f649b);
            sb.append(packageInfo.versionCode);
            sb.append(")");
            return sb.toString();
        } catch (Exception unused) {
            return "";
        }
    }
}
