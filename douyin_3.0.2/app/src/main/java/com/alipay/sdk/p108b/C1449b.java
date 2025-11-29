package com.alipay.sdk.p108b;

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
import com.alipay.sdk.app.C1435a;
import com.alipay.sdk.app.OpenAuthTask;
import com.alipay.sdk.app.p107a.C1436a;
import com.alipay.sdk.app.p107a.C1442b;
import com.alipay.sdk.p106a.C1422a;
import com.alipay.sdk.p106a.C1423b;
import com.alipay.sdk.p114g.C1473a;
import com.alipay.sdk.p114g.C1475b;
import com.alipay.sdk.p115h.C1478c;
import com.alipay.sdk.util.C1484b;
import com.alipay.sdk.util.C1487e;
import com.alipay.sdk.util.C1493g;
import com.alipay.sdk.util.C1498l;
import java.util.HashMap;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* renamed from: com.alipay.sdk.b.b */
/* loaded from: classes.dex */
public class C1449b {

    /* renamed from: a */
    private static final String f9847a = "virtualImeiAndImsi";

    /* renamed from: b */
    private static final String f9848b = "virtual_imei";

    /* renamed from: c */
    private static final String f9849c = "virtual_imsi";

    /* renamed from: d */
    private static volatile C1449b f9850d;

    /* renamed from: e */
    private String f9851e;

    /* renamed from: f */
    private String f9852f = "sdk-and-lite";

    /* renamed from: g */
    private String f9853g;

    /* renamed from: e */
    private static String m28847e() {
        return "1";
    }

    /* renamed from: f */
    private static String m28846f() {
        return "-1;-1";
    }

    /* renamed from: a */
    public String m28860a() {
        return this.f9853g;
    }

    private C1449b() {
        String a = C1435a.m28948a();
        if (!C1435a.m28946b()) {
            this.f9852f += '_' + a;
        }
    }

    /* renamed from: b */
    public static synchronized C1449b m28855b() {
        C1449b bVar;
        synchronized (C1449b.class) {
            if (f9850d == null) {
                f9850d = new C1449b();
            }
            bVar = f9850d;
        }
        return bVar;
    }

    /* renamed from: a */
    public static synchronized void m28856a(String str) {
        synchronized (C1449b.class) {
            if (!TextUtils.isEmpty(str)) {
                PreferenceManager.getDefaultSharedPreferences(C1475b.m28768a().m28766b()).edit().putString(C1423b.f9596i, str).apply();
                C1422a.f9568e = str;
            }
        }
    }

    /* renamed from: b */
    private static String m28854b(Context context) {
        return Float.toString(new TextView(context).getTextSize());
    }

    /* renamed from: a */
    public String m28857a(C1473a aVar, C1478c cVar) {
        Context b = C1475b.m28768a().m28766b();
        C1484b a = C1484b.m28704a(b);
        if (TextUtils.isEmpty(this.f9851e)) {
            String b2 = C1498l.m28631b();
            String c = C1498l.m28624c();
            String d = C1498l.m28619d(b);
            String f = C1498l.m28613f(b);
            String e = C1498l.m28616e(b);
            String b3 = m28854b(b);
            this.f9851e = "Msp/15.7.7 (" + b2 + C1493g.f10006b + c + C1493g.f10006b + d + C1493g.f10006b + f + C1493g.f10006b + e + C1493g.f10006b + b3;
        }
        String b4 = C1484b.m28702b(b).m28694b();
        String g = C1498l.m28611g(b);
        String e2 = m28847e();
        String a2 = a.m28705a();
        String b5 = a.m28703b();
        String d2 = m28849d();
        String c2 = m28852c();
        if (cVar != null) {
            this.f9853g = cVar.m28740b();
        }
        String replace = Build.MANUFACTURER.replace(C1493g.f10006b, " ");
        String replace2 = Build.MODEL.replace(C1493g.f10006b, " ");
        boolean d3 = C1475b.m28764d();
        String d4 = a.m28699d();
        String c3 = m28851c(b);
        String d5 = m28848d(b);
        StringBuilder sb = new StringBuilder();
        sb.append(this.f9851e);
        sb.append(C1493g.f10006b);
        sb.append(b4);
        sb.append(C1493g.f10006b);
        sb.append(g);
        sb.append(C1493g.f10006b);
        sb.append(e2);
        sb.append(C1493g.f10006b);
        sb.append(a2);
        sb.append(C1493g.f10006b);
        sb.append(b5);
        sb.append(C1493g.f10006b);
        sb.append(this.f9853g);
        sb.append(C1493g.f10006b);
        sb.append(replace);
        sb.append(C1493g.f10006b);
        sb.append(replace2);
        sb.append(C1493g.f10006b);
        sb.append(d3);
        sb.append(C1493g.f10006b);
        sb.append(d4);
        sb.append(C1493g.f10006b);
        sb.append(m28846f());
        sb.append(C1493g.f10006b);
        sb.append(this.f9852f);
        sb.append(C1493g.f10006b);
        sb.append(d2);
        sb.append(C1493g.f10006b);
        sb.append(c2);
        sb.append(C1493g.f10006b);
        sb.append(c3);
        sb.append(C1493g.f10006b);
        sb.append(d5);
        if (cVar != null) {
            HashMap hashMap = new HashMap();
            hashMap.put("tid", C1478c.m28744a(b).m28745a());
            hashMap.put(C1423b.f9594g, C1475b.m28768a().m28763e());
            String c4 = m28850c(aVar, b, hashMap);
            if (!TextUtils.isEmpty(c4)) {
                sb.append(";;;");
                sb.append(c4);
            }
        }
        sb.append(")");
        return sb.toString();
    }

    /* renamed from: c */
    public static String m28852c() {
        Context b = C1475b.m28768a().m28766b();
        SharedPreferences sharedPreferences = b.getSharedPreferences(f9847a, 0);
        String string = sharedPreferences.getString(f9848b, null);
        if (TextUtils.isEmpty(string)) {
            if (TextUtils.isEmpty(C1478c.m28744a(b).m28745a())) {
                string = m28845g();
            } else {
                string = C1484b.m28704a(b).m28703b();
            }
            sharedPreferences.edit().putString(f9848b, string).apply();
        }
        return string;
    }

    /* renamed from: d */
    public static String m28849d() {
        Context b = C1475b.m28768a().m28766b();
        SharedPreferences sharedPreferences = b.getSharedPreferences(f9847a, 0);
        String string = sharedPreferences.getString(f9849c, null);
        if (TextUtils.isEmpty(string)) {
            if (TextUtils.isEmpty(C1478c.m28744a(b).m28745a())) {
                String e = C1475b.m28768a().m28763e();
                if (TextUtils.isEmpty(e) || e.length() < 18) {
                    string = m28845g();
                } else {
                    string = e.substring(3, 18);
                }
            } else {
                string = C1484b.m28704a(b).m28705a();
            }
            sharedPreferences.edit().putString(f9849c, string).apply();
        }
        return string;
    }

    /* renamed from: g */
    private static String m28845g() {
        String hexString = Long.toHexString(System.currentTimeMillis());
        Random random = new Random();
        return hexString + (random.nextInt(OpenAuthTask.f9628a) + 1000);
    }

    /* renamed from: c */
    private static String m28851c(Context context) {
        WifiInfo connectionInfo = ((WifiManager) context.getApplicationContext().getSystemService("wifi")).getConnectionInfo();
        return connectionInfo != null ? connectionInfo.getSSID() : "-1";
    }

    /* renamed from: d */
    private static String m28848d(Context context) {
        WifiInfo connectionInfo = ((WifiManager) context.getApplicationContext().getSystemService("wifi")).getConnectionInfo();
        return connectionInfo != null ? connectionInfo.getBSSID() : "00";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static String m28853b(C1473a aVar, Context context, HashMap<String, String> hashMap) {
        final String[] strArr = {""};
        try {
            APSecuritySdk instance = APSecuritySdk.getInstance(context);
            final ConditionVariable conditionVariable = new ConditionVariable();
            instance.initToken(0, hashMap, new APSecuritySdk.InitResultListener() { // from class: com.alipay.sdk.b.b.1
                @Override // com.alipay.apmobilesecuritysdk.face.APSecuritySdk.InitResultListener
                public void onResult(APSecuritySdk.TokenResult tokenResult) {
                    if (tokenResult != null) {
                        strArr[0] = tokenResult.apdidToken;
                    }
                    conditionVariable.open();
                }
            });
            conditionVariable.block(3000L);
        } catch (Throwable th) {
            C1487e.m28689a(th);
            C1436a.m28941a(aVar, C1442b.f9738e, C1442b.f9742i, th);
        }
        if (TextUtils.isEmpty(strArr[0])) {
            C1436a.m28942a(aVar, C1442b.f9738e, C1442b.f9743j, "missing token");
        }
        C1487e.m28691a(C1422a.f9587x, "ap:" + strArr[0]);
        return strArr[0];
    }

    /* renamed from: c */
    private static String m28850c(final C1473a aVar, final Context context, final HashMap<String, String> hashMap) {
        try {
            return (String) Executors.newFixedThreadPool(2).submit(new Callable<String>() { // from class: com.alipay.sdk.b.b.2
                /* renamed from: a */
                public String call() throws Exception {
                    return C1449b.m28853b(C1473a.this, context, hashMap);
                }
            }).get(3000L, TimeUnit.MILLISECONDS);
        } catch (Throwable th) {
            C1436a.m28941a(aVar, C1442b.f9738e, C1442b.f9744k, th);
            return "";
        }
    }

    /* renamed from: a */
    public static String m28859a(Context context) {
        if (context == null) {
            return "";
        }
        try {
            StringBuilder sb = new StringBuilder();
            String packageName = context.getPackageName();
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            sb.append("(");
            sb.append(packageName);
            sb.append(C1493g.f10006b);
            sb.append(packageInfo.versionCode);
            sb.append(")");
            return sb.toString();
        } catch (Exception unused) {
            return "";
        }
    }
}
