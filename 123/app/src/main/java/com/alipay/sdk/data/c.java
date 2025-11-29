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
import com.alipay.sdk.app.OpenAuthTask;
import com.alipay.sdk.app.i;
import com.alipay.sdk.cons.a;
import com.alipay.sdk.sys.b;
import com.alipay.sdk.util.n;
import com.slzhibo.library.analytics.AopConstants;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.HashMap;
import java.util.Random;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class c {
    private static final String a = "virtualImeiAndImsi";
    private static final String b = "virtual_imei";
    private static final String c = "virtual_imsi";
    private static volatile c d;
    private String e;
    private String f = "sdk-and-lite";
    private String g;

    private static String e() {
        return "1";
    }

    private static String f() {
        return "-1;-1";
    }

    public String a() {
        return this.g;
    }

    private c() {
        String a2 = i.a();
        if (!i.b()) {
            this.f += '_' + a2;
        }
    }

    public static synchronized c b() {
        c cVar;
        synchronized (c.class) {
            if (d == null) {
                d = new c();
            }
            cVar = d;
        }
        return cVar;
    }

    public static synchronized void a(String str) {
        synchronized (c.class) {
            if (!TextUtils.isEmpty(str)) {
                PreferenceManager.getDefaultSharedPreferences(b.a().b()).edit().putString(com.alipay.sdk.cons.b.i, str).apply();
                a.e = str;
            }
        }
    }

    private static String b(Context context) {
        return Float.toString(new TextView(context).getTextSize());
    }

    public String a(com.alipay.sdk.sys.a aVar, com.alipay.sdk.tid.b bVar) {
        Context b2 = b.a().b();
        com.alipay.sdk.util.a a2 = com.alipay.sdk.util.a.a(b2);
        if (TextUtils.isEmpty(this.e)) {
            String b3 = n.b();
            String c2 = n.c();
            String d2 = n.d(b2);
            String f = n.f(b2);
            String e = n.e(b2);
            String b4 = b(b2);
            this.e = "Msp/15.7.4 (" + b3 + com.alipay.sdk.util.i.b + c2 + com.alipay.sdk.util.i.b + d2 + com.alipay.sdk.util.i.b + f + com.alipay.sdk.util.i.b + e + com.alipay.sdk.util.i.b + b4;
        }
        String b5 = com.alipay.sdk.util.a.b(b2).b();
        String g = n.g(b2);
        String e2 = e();
        String a3 = a2.a();
        String b6 = a2.b();
        String d3 = d();
        String c3 = c();
        if (bVar != null) {
            this.g = bVar.b();
        }
        String replace = Build.MANUFACTURER.replace(com.alipay.sdk.util.i.b, ConstantUtils.PLACEHOLDER_STR_ONE);
        String replace2 = Build.MODEL.replace(com.alipay.sdk.util.i.b, ConstantUtils.PLACEHOLDER_STR_ONE);
        boolean d4 = b.d();
        String d5 = a2.d();
        String c4 = c(b2);
        String d6 = d(b2);
        StringBuilder sb = new StringBuilder();
        sb.append(this.e);
        sb.append(com.alipay.sdk.util.i.b);
        sb.append(b5);
        sb.append(com.alipay.sdk.util.i.b);
        sb.append(g);
        sb.append(com.alipay.sdk.util.i.b);
        sb.append(e2);
        sb.append(com.alipay.sdk.util.i.b);
        sb.append(a3);
        sb.append(com.alipay.sdk.util.i.b);
        sb.append(b6);
        sb.append(com.alipay.sdk.util.i.b);
        sb.append(this.g);
        sb.append(com.alipay.sdk.util.i.b);
        sb.append(replace);
        sb.append(com.alipay.sdk.util.i.b);
        sb.append(replace2);
        sb.append(com.alipay.sdk.util.i.b);
        sb.append(d4);
        sb.append(com.alipay.sdk.util.i.b);
        sb.append(d5);
        sb.append(com.alipay.sdk.util.i.b);
        sb.append(f());
        sb.append(com.alipay.sdk.util.i.b);
        sb.append(this.f);
        sb.append(com.alipay.sdk.util.i.b);
        sb.append(d3);
        sb.append(com.alipay.sdk.util.i.b);
        sb.append(c3);
        sb.append(com.alipay.sdk.util.i.b);
        sb.append(c4);
        sb.append(com.alipay.sdk.util.i.b);
        sb.append(d6);
        if (bVar != null) {
            HashMap hashMap = new HashMap();
            hashMap.put("tid", com.alipay.sdk.tid.b.a(b2).a());
            hashMap.put(com.alipay.sdk.cons.b.g, b.a().e());
            String c5 = c(aVar, b2, hashMap);
            if (!TextUtils.isEmpty(c5)) {
                sb.append(com.alipay.sdk.util.i.b);
                sb.append(c5);
            }
        }
        sb.append(")");
        return sb.toString();
    }

    public static String c() {
        String str;
        Context b2 = b.a().b();
        SharedPreferences sharedPreferences = b2.getSharedPreferences(a, 0);
        String string = sharedPreferences.getString(b, null);
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        if (TextUtils.isEmpty(com.alipay.sdk.tid.b.a(b2).a())) {
            str = g();
        } else {
            str = com.alipay.sdk.util.a.a(b2).b();
        }
        sharedPreferences.edit().putString(b, str).apply();
        return str;
    }

    public static String d() {
        String str;
        Context b2 = b.a().b();
        SharedPreferences sharedPreferences = b2.getSharedPreferences(a, 0);
        String string = sharedPreferences.getString(c, null);
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        if (TextUtils.isEmpty(com.alipay.sdk.tid.b.a(b2).a())) {
            String e = b.a().e();
            if (TextUtils.isEmpty(e)) {
                str = g();
            } else {
                str = e.substring(3, 18);
            }
        } else {
            str = com.alipay.sdk.util.a.a(b2).a();
        }
        sharedPreferences.edit().putString(c, str).apply();
        return str;
    }

    private static String g() {
        String hexString = Long.toHexString(System.currentTimeMillis());
        Random random = new Random();
        return hexString + (random.nextInt(OpenAuthTask.OK) + 1000);
    }

    private static String c(Context context) {
        WifiInfo connectionInfo = ((WifiManager) context.getApplicationContext().getSystemService(AopConstants.WIFI)).getConnectionInfo();
        return connectionInfo != null ? connectionInfo.getSSID() : "-1";
    }

    private static String d(Context context) {
        WifiInfo connectionInfo = ((WifiManager) context.getApplicationContext().getSystemService(AopConstants.WIFI)).getConnectionInfo();
        return connectionInfo != null ? connectionInfo.getBSSID() : "00";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String b(com.alipay.sdk.sys.a aVar, Context context, HashMap<String, String> hashMap) {
        String str;
        try {
            str = SecurityClientMobile.GetApdid(context, hashMap);
        } catch (Throwable th) {
            com.alipay.sdk.util.c.a(th);
            com.alipay.sdk.app.statistic.a.a(aVar, "third", com.alipay.sdk.app.statistic.c.h, th);
            str = "";
        }
        if (TextUtils.isEmpty(str)) {
            com.alipay.sdk.app.statistic.a.a(aVar, "third", com.alipay.sdk.app.statistic.c.i, "apdid == null");
        }
        com.alipay.sdk.util.c.a(a.x, "apdid:" + str);
        return str;
    }

    private static String c(com.alipay.sdk.sys.a aVar, Context context, HashMap<String, String> hashMap) {
        try {
            return (String) Executors.newFixedThreadPool(2).submit(new d(aVar, context, hashMap)).get(3000L, TimeUnit.MILLISECONDS);
        } catch (Throwable th) {
            com.alipay.sdk.app.statistic.a.a(aVar, "third", com.alipay.sdk.app.statistic.c.j, th);
            return "";
        }
    }

    public static String a(Context context) {
        if (context == null) {
            return "";
        }
        try {
            StringBuilder sb = new StringBuilder();
            String packageName = context.getPackageName();
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            sb.append("(");
            sb.append(packageName);
            sb.append(com.alipay.sdk.util.i.b);
            sb.append(packageInfo.versionCode);
            sb.append(")");
            return sb.toString();
        } catch (Exception unused) {
            return "";
        }
    }
}
