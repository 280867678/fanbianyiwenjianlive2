package com.alipay.sdk.p115b;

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
import com.alipay.sdk.app.C1647a;
import com.alipay.sdk.app.OpenAuthTask;
import com.alipay.sdk.app.p114a.C1648a;
import com.alipay.sdk.app.p114a.C1654b;
import com.alipay.sdk.p113a.C1634a;
import com.alipay.sdk.p113a.C1635b;
import com.alipay.sdk.p121g.C1685a;
import com.alipay.sdk.p121g.C1687b;
import com.alipay.sdk.p122h.C1690c;
import com.alipay.sdk.util.C1696b;
import com.alipay.sdk.util.C1699e;
import com.alipay.sdk.util.C1705g;
import com.alipay.sdk.util.C1710l;
import java.util.HashMap;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* renamed from: com.alipay.sdk.b.b */
/* loaded from: classes.dex */
public class C1661b {

    /* renamed from: a */
    private static final String f11377a = "virtualImeiAndImsi";

    /* renamed from: b */
    private static final String f11378b = "virtual_imei";

    /* renamed from: c */
    private static final String f11379c = "virtual_imsi";

    /* renamed from: d */
    private static volatile C1661b f11380d;

    /* renamed from: e */
    private String f11381e;

    /* renamed from: f */
    private String f11382f = "sdk-and-lite";

    /* renamed from: g */
    private String f11383g;

    /* renamed from: e */
    private static String m32691e() {
        return "1";
    }

    /* renamed from: f */
    private static String m32690f() {
        return "-1;-1";
    }

    /* renamed from: a */
    public String m32704a() {
        return this.f11383g;
    }

    private C1661b() {
        String a = C1647a.m32792a();
        if (!C1647a.m32790b()) {
            this.f11382f += '_' + a;
        }
    }

    /* renamed from: b */
    public static synchronized C1661b m32699b() {
        C1661b bVar;
        synchronized (C1661b.class) {
            if (f11380d == null) {
                f11380d = new C1661b();
            }
            bVar = f11380d;
        }
        return bVar;
    }

    /* renamed from: a */
    public static synchronized void m32700a(String str) {
        synchronized (C1661b.class) {
            if (!TextUtils.isEmpty(str)) {
                PreferenceManager.getDefaultSharedPreferences(C1687b.m32612a().m32610b()).edit().putString(C1635b.f11126i, str).apply();
                C1634a.f11098e = str;
            }
        }
    }

    /* renamed from: b */
    private static String m32698b(Context context) {
        return Float.toString(new TextView(context).getTextSize());
    }

    /* renamed from: a */
    public String m32701a(C1685a aVar, C1690c cVar) {
        Context b = C1687b.m32612a().m32610b();
        C1696b a = C1696b.m32548a(b);
        if (TextUtils.isEmpty(this.f11381e)) {
            String b2 = C1710l.m32475b();
            String c = C1710l.m32468c();
            String d = C1710l.m32463d(b);
            String f = C1710l.m32457f(b);
            String e = C1710l.m32460e(b);
            String b3 = m32698b(b);
            this.f11381e = "Msp/15.7.7 (" + b2 + C1705g.f11536b + c + C1705g.f11536b + d + C1705g.f11536b + f + C1705g.f11536b + e + C1705g.f11536b + b3;
        }
        String b4 = C1696b.m32546b(b).m32538b();
        String g = C1710l.m32455g(b);
        String e2 = m32691e();
        String a2 = a.m32549a();
        String b5 = a.m32547b();
        String d2 = m32693d();
        String c2 = m32696c();
        if (cVar != null) {
            this.f11383g = cVar.m32584b();
        }
        String replace = Build.MANUFACTURER.replace(C1705g.f11536b, " ");
        String replace2 = Build.MODEL.replace(C1705g.f11536b, " ");
        boolean d3 = C1687b.m32608d();
        String d4 = a.m32543d();
        String c3 = m32695c(b);
        String d5 = m32692d(b);
        StringBuilder sb = new StringBuilder();
        sb.append(this.f11381e);
        sb.append(C1705g.f11536b);
        sb.append(b4);
        sb.append(C1705g.f11536b);
        sb.append(g);
        sb.append(C1705g.f11536b);
        sb.append(e2);
        sb.append(C1705g.f11536b);
        sb.append(a2);
        sb.append(C1705g.f11536b);
        sb.append(b5);
        sb.append(C1705g.f11536b);
        sb.append(this.f11383g);
        sb.append(C1705g.f11536b);
        sb.append(replace);
        sb.append(C1705g.f11536b);
        sb.append(replace2);
        sb.append(C1705g.f11536b);
        sb.append(d3);
        sb.append(C1705g.f11536b);
        sb.append(d4);
        sb.append(C1705g.f11536b);
        sb.append(m32690f());
        sb.append(C1705g.f11536b);
        sb.append(this.f11382f);
        sb.append(C1705g.f11536b);
        sb.append(d2);
        sb.append(C1705g.f11536b);
        sb.append(c2);
        sb.append(C1705g.f11536b);
        sb.append(c3);
        sb.append(C1705g.f11536b);
        sb.append(d5);
        if (cVar != null) {
            HashMap hashMap = new HashMap();
            hashMap.put("tid", C1690c.m32588a(b).m32589a());
            hashMap.put(C1635b.f11124g, C1687b.m32612a().m32607e());
            String c4 = m32694c(aVar, b, hashMap);
            if (!TextUtils.isEmpty(c4)) {
                sb.append(";;;");
                sb.append(c4);
            }
        }
        sb.append(")");
        return sb.toString();
    }

    /* renamed from: c */
    public static String m32696c() {
        Context b = C1687b.m32612a().m32610b();
        SharedPreferences sharedPreferences = b.getSharedPreferences(f11377a, 0);
        String string = sharedPreferences.getString(f11378b, null);
        if (TextUtils.isEmpty(string)) {
            if (TextUtils.isEmpty(C1690c.m32588a(b).m32589a())) {
                string = m32689g();
            } else {
                string = C1696b.m32548a(b).m32547b();
            }
            sharedPreferences.edit().putString(f11378b, string).apply();
        }
        return string;
    }

    /* renamed from: d */
    public static String m32693d() {
        Context b = C1687b.m32612a().m32610b();
        SharedPreferences sharedPreferences = b.getSharedPreferences(f11377a, 0);
        String string = sharedPreferences.getString(f11379c, null);
        if (TextUtils.isEmpty(string)) {
            if (TextUtils.isEmpty(C1690c.m32588a(b).m32589a())) {
                String e = C1687b.m32612a().m32607e();
                if (TextUtils.isEmpty(e) || e.length() < 18) {
                    string = m32689g();
                } else {
                    string = e.substring(3, 18);
                }
            } else {
                string = C1696b.m32548a(b).m32549a();
            }
            sharedPreferences.edit().putString(f11379c, string).apply();
        }
        return string;
    }

    /* renamed from: g */
    private static String m32689g() {
        String hexString = Long.toHexString(System.currentTimeMillis());
        Random random = new Random();
        return hexString + (random.nextInt(OpenAuthTask.f11158a) + 1000);
    }

    /* renamed from: c */
    private static String m32695c(Context context) {
        WifiInfo connectionInfo = ((WifiManager) context.getApplicationContext().getSystemService("wifi")).getConnectionInfo();
        return connectionInfo != null ? connectionInfo.getSSID() : "-1";
    }

    /* renamed from: d */
    private static String m32692d(Context context) {
        WifiInfo connectionInfo = ((WifiManager) context.getApplicationContext().getSystemService("wifi")).getConnectionInfo();
        return connectionInfo != null ? connectionInfo.getBSSID() : "00";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static String m32697b(C1685a aVar, Context context, HashMap<String, String> hashMap) {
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
            C1699e.m32533a(th);
            C1648a.m32785a(aVar, C1654b.f11268e, C1654b.f11272i, th);
        }
        if (TextUtils.isEmpty(strArr[0])) {
            C1648a.m32786a(aVar, C1654b.f11268e, C1654b.f11273j, "missing token");
        }
        C1699e.m32535a(C1634a.f11117x, "ap:" + strArr[0]);
        return strArr[0];
    }

    /* renamed from: c */
    private static String m32694c(final C1685a aVar, final Context context, final HashMap<String, String> hashMap) {
        try {
            return (String) Executors.newFixedThreadPool(2).submit(new Callable<String>() { // from class: com.alipay.sdk.b.b.2
                /* renamed from: a */
                public String call() throws Exception {
                    return C1661b.m32697b(C1685a.this, context, hashMap);
                }
            }).get(3000L, TimeUnit.MILLISECONDS);
        } catch (Throwable th) {
            C1648a.m32785a(aVar, C1654b.f11268e, C1654b.f11274k, th);
            return "";
        }
    }

    /* renamed from: a */
    public static String m32703a(Context context) {
        if (context == null) {
            return "";
        }
        try {
            StringBuilder sb = new StringBuilder();
            String packageName = context.getPackageName();
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            sb.append("(");
            sb.append(packageName);
            sb.append(C1705g.f11536b);
            sb.append(packageInfo.versionCode);
            sb.append(")");
            return sb.toString();
        } catch (Exception unused) {
            return "";
        }
    }
}
