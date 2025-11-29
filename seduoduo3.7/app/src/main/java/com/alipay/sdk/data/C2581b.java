package com.alipay.sdk.data;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.ConditionVariable;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.widget.TextView;
import com.alipay.apmobilesecuritysdk.face.APSecuritySdk;
import com.alipay.sdk.app.C2565a;
import com.alipay.sdk.app.statistic.C2568a;
import com.alipay.sdk.cons.C2575a;
import com.alipay.sdk.sys.C2605a;
import com.alipay.sdk.sys.C2607b;
import com.alipay.sdk.tid.C2608a;
import com.alipay.sdk.util.C2610a;
import com.alipay.sdk.util.C2613c;
import com.alipay.sdk.util.C2625k;
import com.tencent.smtt.export.external.DexClassLoaderProvider;
import java.util.HashMap;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* renamed from: com.alipay.sdk.data.b */
/* loaded from: classes.dex */
public class C2581b {

    /* renamed from: a */
    public static volatile C2581b f8867a;

    /* renamed from: b */
    public String f8868b;

    /* renamed from: c */
    public String f8869c = "sdk-and-lite";

    /* renamed from: d */
    public String f8870d;

    public C2581b() {
        String a = C2565a.m35681a();
        if (!C2565a.m35679b()) {
            this.f8869c += '_' + a;
        }
    }

    /* renamed from: b */
    public static String m35593b(Context context) {
        return Float.toString(new TextView(context).getTextSize());
    }

    /* renamed from: c */
    public static String m35591c() {
        String str;
        Context b = C2607b.m35503a().m35501b();
        SharedPreferences sharedPreferences = b.getSharedPreferences("virtualImeiAndImsi", 0);
        String string = sharedPreferences.getString("virtual_imsi", null);
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        if (TextUtils.isEmpty(C2608a.m35496a(b).m35497a())) {
            String e = C2607b.m35503a().m35498e();
            if (TextUtils.isEmpty(e) || e.length() < 18) {
                str = m35585f();
            } else {
                str = e.substring(3, 18);
            }
        } else {
            str = C2610a.m35475a(b).m35476a();
        }
        String str2 = str;
        sharedPreferences.edit().putString("virtual_imsi", str2).apply();
        return str2;
    }

    /* renamed from: d */
    public static String m35588d() {
        return "1";
    }

    /* renamed from: d */
    public static String m35587d(Context context) {
        WifiInfo connectionInfo = ((WifiManager) context.getApplicationContext().getSystemService("wifi")).getConnectionInfo();
        return connectionInfo != null ? connectionInfo.getBSSID() : "00";
    }

    /* renamed from: e */
    public static String m35586e() {
        return "-1;-1";
    }

    /* renamed from: f */
    public static String m35585f() {
        String hexString = Long.toHexString(System.currentTimeMillis());
        Random random = new Random();
        return hexString + (random.nextInt(9000) + 1000);
    }

    /* renamed from: a */
    public static synchronized C2581b m35599a() {
        C2581b bVar;
        synchronized (C2581b.class) {
            if (f8867a == null) {
                f8867a = new C2581b();
            }
            bVar = f8867a;
        }
        return bVar;
    }

    /* renamed from: b */
    public static String m35594b() {
        String str;
        Context b = C2607b.m35503a().m35501b();
        SharedPreferences sharedPreferences = b.getSharedPreferences("virtualImeiAndImsi", 0);
        String string = sharedPreferences.getString("virtual_imei", null);
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        if (TextUtils.isEmpty(C2608a.m35496a(b).m35497a())) {
            str = m35585f();
        } else {
            str = C2610a.m35475a(b).m35474b();
        }
        String str2 = str;
        sharedPreferences.edit().putString("virtual_imei", str2).apply();
        return str2;
    }

    /* renamed from: a */
    public static synchronized void m35595a(String str) {
        synchronized (C2581b.class) {
            if (!TextUtils.isEmpty(str)) {
                PreferenceManager.getDefaultSharedPreferences(C2607b.m35503a().m35501b()).edit().putString("trideskey", str).apply();
                C2575a.f8842b = str;
            }
        }
    }

    /* renamed from: b */
    public static String m35592b(C2605a aVar, Context context, HashMap<String, String> hashMap) {
        final String[] strArr = {""};
        try {
            APSecuritySdk aPSecuritySdk = APSecuritySdk.getInstance(context);
            final ConditionVariable conditionVariable = new ConditionVariable();
            aPSecuritySdk.initToken(0, hashMap, new APSecuritySdk.InitResultListener() { // from class: com.alipay.sdk.data.b.1
                @Override // com.alipay.apmobilesecuritysdk.face.APSecuritySdk.InitResultListener
                public void onResult(APSecuritySdk.TokenResult tokenResult) {
                    if (tokenResult != null) {
                        strArr[0] = tokenResult.apdidToken;
                    }
                    conditionVariable.open();
                }
            });
            conditionVariable.block(DexClassLoaderProvider.LOAD_DEX_DELAY);
        } catch (Throwable th) {
            C2613c.m35466a(th);
            C2568a.m35664a(aVar, "third", "GetApdidEx", th);
        }
        if (TextUtils.isEmpty(strArr[0])) {
            C2568a.m35665a(aVar, "third", "GetApdidNull", "missing token");
        }
        C2613c.m35468a("mspl", "ap:" + strArr[0]);
        return strArr[0];
    }

    /* renamed from: a */
    public String m35596a(C2605a aVar, C2608a aVar2) {
        Context b = C2607b.m35503a().m35501b();
        C2610a a = C2610a.m35475a(b);
        if (TextUtils.isEmpty(this.f8868b)) {
            String b2 = C2625k.m35410b();
            String c = C2625k.m35403c();
            String d = C2625k.m35398d(b);
            String f = C2625k.m35392f(b);
            String e = C2625k.m35395e(b);
            String b3 = m35593b(b);
            this.f8868b = "Msp/15.7.6 (" + b2 + ";" + c + ";" + d + ";" + f + ";" + e + ";" + b3;
        }
        String d2 = C2610a.m35473b(b).m35458d();
        String g = C2625k.m35390g(b);
        String d3 = m35588d();
        String a2 = a.m35476a();
        String b4 = a.m35474b();
        String c2 = m35591c();
        String b5 = m35594b();
        if (aVar2 != null) {
            this.f8870d = aVar2.m35493b();
        }
        String replace = Build.MANUFACTURER.replace(";", " ");
        String replace2 = Build.MODEL.replace(";", " ");
        boolean d4 = C2607b.m35499d();
        String c3 = a.m35472c();
        String c4 = m35590c(b);
        String d5 = m35587d(b);
        StringBuilder sb = new StringBuilder();
        sb.append(this.f8868b);
        sb.append(";");
        sb.append(d2);
        sb.append(";");
        sb.append(g);
        sb.append(";");
        sb.append(d3);
        sb.append(";");
        sb.append(a2);
        sb.append(";");
        sb.append(b4);
        sb.append(";");
        sb.append(this.f8870d);
        sb.append(";");
        sb.append(replace);
        sb.append(";");
        sb.append(replace2);
        sb.append(";");
        sb.append(d4);
        sb.append(";");
        sb.append(c3);
        sb.append(";");
        sb.append(m35586e());
        sb.append(";");
        sb.append(this.f8869c);
        sb.append(";");
        sb.append(c2);
        sb.append(";");
        sb.append(b5);
        sb.append(";");
        sb.append(c4);
        sb.append(";");
        sb.append(d5);
        if (aVar2 != null) {
            HashMap hashMap = new HashMap();
            hashMap.put("tid", C2608a.m35496a(b).m35497a());
            hashMap.put("utdid", C2607b.m35503a().m35498e());
            String c5 = m35589c(aVar, b, hashMap);
            if (!TextUtils.isEmpty(c5)) {
                sb.append(";;;");
                sb.append(c5);
            }
        }
        sb.append(")");
        return sb.toString();
    }

    /* renamed from: c */
    public static String m35590c(Context context) {
        WifiInfo connectionInfo = ((WifiManager) context.getApplicationContext().getSystemService("wifi")).getConnectionInfo();
        return connectionInfo != null ? connectionInfo.getSSID() : "-1";
    }

    /* renamed from: c */
    public static String m35589c(final C2605a aVar, final Context context, final HashMap<String, String> hashMap) {
        try {
            return (String) Executors.newFixedThreadPool(2).submit(new Callable<String>() { // from class: com.alipay.sdk.data.b.2
                /* renamed from: a */
                public String call() throws Exception {
                    return C2581b.m35592b(C2605a.this, context, hashMap);
                }
            }).get(DexClassLoaderProvider.LOAD_DEX_DELAY, TimeUnit.MILLISECONDS);
        } catch (Throwable th) {
            C2568a.m35664a(aVar, "third", "GetApdidTimeout", th);
            return "";
        }
    }

    /* renamed from: a */
    public static String m35598a(Context context) {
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
