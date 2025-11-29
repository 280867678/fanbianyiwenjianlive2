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
import com.alipay.sdk.app.i;
import com.alipay.sdk.cons.a;
import com.alipay.sdk.sys.b;
import com.alipay.sdk.util.n;
import com.sensorsdata.analytics.android.sdk.AopConstants;
import com.tomatolive.library.utils.ConstantUtils;
import java.util.HashMap;
import java.util.Random;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class c {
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
                PreferenceManager.getDefaultSharedPreferences(b.a().b()).edit().putString("trideskey", str).apply();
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
            String c = n.c();
            String d2 = n.d(b2);
            String f = n.f(b2);
            String e = n.e(b2);
            String b4 = b(b2);
            this.e = "Msp/15.7.4 (" + b3 + ";" + c + ";" + d2 + ";" + f + ";" + e + ";" + b4;
        }
        String b5 = com.alipay.sdk.util.a.b(b2).b();
        String g = n.g(b2);
        String e2 = e();
        String a3 = a2.a();
        String b6 = a2.b();
        String d3 = d();
        String c2 = c();
        if (bVar != null) {
            this.g = bVar.b();
        }
        String replace = Build.MANUFACTURER.replace(";", ConstantUtils.PLACEHOLDER_STR_ONE);
        String replace2 = Build.MODEL.replace(";", ConstantUtils.PLACEHOLDER_STR_ONE);
        boolean d4 = b.d();
        String d5 = a2.d();
        String c3 = c(b2);
        String d6 = d(b2);
        StringBuilder sb = new StringBuilder();
        sb.append(this.e);
        sb.append(";");
        sb.append(b5);
        sb.append(";");
        sb.append(g);
        sb.append(";");
        sb.append(e2);
        sb.append(";");
        sb.append(a3);
        sb.append(";");
        sb.append(b6);
        sb.append(";");
        sb.append(this.g);
        sb.append(";");
        sb.append(replace);
        sb.append(";");
        sb.append(replace2);
        sb.append(";");
        sb.append(d4);
        sb.append(";");
        sb.append(d5);
        sb.append(";");
        sb.append(f());
        sb.append(";");
        sb.append(this.f);
        sb.append(";");
        sb.append(d3);
        sb.append(";");
        sb.append(c2);
        sb.append(";");
        sb.append(c3);
        sb.append(";");
        sb.append(d6);
        if (bVar != null) {
            HashMap hashMap = new HashMap();
            hashMap.put("tid", com.alipay.sdk.tid.b.a(b2).a());
            hashMap.put("utdid", b.a().e());
            String c4 = c(aVar, b2, hashMap);
            if (!TextUtils.isEmpty(c4)) {
                sb.append(";");
                sb.append(c4);
            }
        }
        sb.append(")");
        return sb.toString();
    }

    public static String c() {
        String str;
        Context b2 = b.a().b();
        SharedPreferences sharedPreferences = b2.getSharedPreferences("virtualImeiAndImsi", 0);
        String string = sharedPreferences.getString("virtual_imei", null);
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        if (TextUtils.isEmpty(com.alipay.sdk.tid.b.a(b2).a())) {
            str = g();
        } else {
            str = com.alipay.sdk.util.a.a(b2).b();
        }
        String str2 = str;
        sharedPreferences.edit().putString("virtual_imei", str2).apply();
        return str2;
    }

    public static String d() {
        String str;
        Context b2 = b.a().b();
        SharedPreferences sharedPreferences = b2.getSharedPreferences("virtualImeiAndImsi", 0);
        String string = sharedPreferences.getString("virtual_imsi", null);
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
        String str2 = str;
        sharedPreferences.edit().putString("virtual_imsi", str2).apply();
        return str2;
    }

    private static String g() {
        String hexString = Long.toHexString(System.currentTimeMillis());
        Random random = new Random();
        return hexString + (random.nextInt(9000) + 1000);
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
            com.alipay.sdk.app.statistic.a.a(aVar, "third", "GetApdidEx", th);
            str = "";
        }
        if (TextUtils.isEmpty(str)) {
            com.alipay.sdk.app.statistic.a.a(aVar, "third", "GetApdidNull", "apdid == null");
        }
        com.alipay.sdk.util.c.a("mspl", "apdid:" + str);
        return str;
    }

    private static String c(com.alipay.sdk.sys.a aVar, Context context, HashMap<String, String> hashMap) {
        try {
            return (String) Executors.newFixedThreadPool(2).submit(new d(aVar, context, hashMap)).get(3000L, TimeUnit.MILLISECONDS);
        } catch (Throwable th) {
            com.alipay.sdk.app.statistic.a.a(aVar, "third", "GetApdidTimeout", th);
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
            sb.append(";");
            sb.append(packageInfo.versionCode);
            sb.append(")");
            return sb.toString();
        } catch (Exception unused) {
            return "";
        }
    }
}
