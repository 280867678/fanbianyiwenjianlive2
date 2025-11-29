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
import com.alipay.sdk.app.C0941i;
import com.alipay.sdk.app.statistic.C0944a;
import com.alipay.sdk.cons.C0951a;
import com.alipay.sdk.sys.C0978a;
import com.alipay.sdk.sys.C0980b;
import com.alipay.sdk.tid.C0982b;
import com.alipay.sdk.util.C0984a;
import com.alipay.sdk.util.C0986c;
import com.alipay.sdk.util.C0998n;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.picker.ImageSet;
import java.util.HashMap;
import java.util.Random;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* renamed from: com.alipay.sdk.data.c */
public class C0955c {

    /* renamed from: d */
    private static volatile C0955c f992d;

    /* renamed from: e */
    private String f993e;

    /* renamed from: f */
    private String f994f = "sdk-and-lite";

    /* renamed from: g */
    private String f995g;

    /* renamed from: e */
    private static String m1177e() {
        return "1";
    }

    /* renamed from: f */
    private static String m1178f() {
        return "-1;-1";
    }

    private C0955c() {
        String a = C0941i.m1089a();
        if (!C0941i.m1091b()) {
            this.f994f += '_' + a;
        }
    }

    /* renamed from: b */
    public static synchronized C0955c m1169b() {
        C0955c cVar;
        synchronized (C0955c.class) {
            if (f992d == null) {
                f992d = new C0955c();
            }
            cVar = f992d;
        }
        return cVar;
    }

    /* renamed from: a */
    public static synchronized void m1168a(String str) {
        synchronized (C0955c.class) {
            if (!TextUtils.isEmpty(str)) {
                PreferenceManager.getDefaultSharedPreferences(C0980b.m1275a().mo12715b()).edit().putString("trideskey", str).apply();
                C0951a.f973e = str;
            }
        }
    }

    /* renamed from: b */
    private static String m1170b(Context context) {
        return Float.toString(new TextView(context).getTextSize());
    }

    /* renamed from: a */
    public String mo12686a(C0978a aVar, C0982b bVar) {
        Context b = C0980b.m1275a().mo12715b();
        C0984a a = C0984a.m1305a(b);
        if (TextUtils.isEmpty(this.f993e)) {
            String b2 = C0998n.m1373b();
            String c = C0998n.m1378c();
            String d = C0998n.m1382d(b);
            String f = C0998n.m1386f(b);
            String e = C0998n.m1384e(b);
            String b3 = m1170b(b);
            this.f993e = "Msp/15.7.4" + " (" + b2 + ";" + c + ";" + d + ";" + f + ";" + e + ";" + b3;
        }
        String b4 = C0984a.m1306b(b).mo12736b();
        String g = C0998n.m1388g(b);
        String e2 = m1177e();
        String a2 = a.mo12731a();
        String b5 = a.mo12732b();
        String d2 = m1175d();
        String c2 = m1172c();
        if (bVar != null) {
            this.f995g = bVar.mo12725b();
        }
        String replace = Build.MANUFACTURER.replace(";", ConstantUtils.PLACEHOLDER_STR_ONE);
        String replace2 = Build.MODEL.replace(";", ConstantUtils.PLACEHOLDER_STR_ONE);
        boolean d3 = C0980b.m1276d();
        String d4 = a.mo12734d();
        String c3 = m1173c(b);
        String d5 = m1176d(b);
        StringBuilder sb = new StringBuilder();
        sb.append(this.f993e);
        sb.append(";");
        sb.append(b4);
        sb.append(";");
        sb.append(g);
        sb.append(";");
        sb.append(e2);
        sb.append(";");
        sb.append(a2);
        sb.append(";");
        sb.append(b5);
        sb.append(";");
        sb.append(this.f995g);
        sb.append(";");
        sb.append(replace);
        sb.append(";");
        sb.append(replace2);
        sb.append(";");
        sb.append(d3);
        sb.append(";");
        sb.append(d4);
        sb.append(";");
        sb.append(m1178f());
        sb.append(";");
        sb.append(this.f994f);
        sb.append(";");
        sb.append(d2);
        sb.append(";");
        sb.append(c2);
        sb.append(";");
        sb.append(c3);
        sb.append(";");
        sb.append(d5);
        if (bVar != null) {
            HashMap hashMap = new HashMap();
            hashMap.put("tid", C0982b.m1285a(b).mo12723a());
            hashMap.put("utdid", C0980b.m1275a().mo12717e());
            String c4 = m1174c(aVar, b, hashMap);
            if (!TextUtils.isEmpty(c4)) {
                sb.append(";");
                sb.append(c4);
            }
        }
        sb.append(")");
        return sb.toString();
    }

    /* renamed from: c */
    public static String m1172c() {
        String str;
        Context b = C0980b.m1275a().mo12715b();
        SharedPreferences sharedPreferences = b.getSharedPreferences("virtualImeiAndImsi", 0);
        String string = sharedPreferences.getString("virtual_imei", null);
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        if (TextUtils.isEmpty(C0982b.m1285a(b).mo12723a())) {
            str = m1179g();
        } else {
            str = C0984a.m1305a(b).mo12732b();
        }
        sharedPreferences.edit().putString("virtual_imei", str).apply();
        return str;
    }

    /* renamed from: d */
    public static String m1175d() {
        String str;
        Context b = C0980b.m1275a().mo12715b();
        SharedPreferences sharedPreferences = b.getSharedPreferences("virtualImeiAndImsi", 0);
        String string = sharedPreferences.getString("virtual_imsi", null);
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        if (TextUtils.isEmpty(C0982b.m1285a(b).mo12723a())) {
            String e = C0980b.m1275a().mo12717e();
            if (TextUtils.isEmpty(e)) {
                str = m1179g();
            } else {
                str = e.substring(3, 18);
            }
        } else {
            str = C0984a.m1305a(b).mo12731a();
        }
        sharedPreferences.edit().putString("virtual_imsi", str).apply();
        return str;
    }

    /* renamed from: g */
    private static String m1179g() {
        String hexString = Long.toHexString(System.currentTimeMillis());
        Random random = new Random();
        return hexString + (random.nextInt(9000) + 1000);
    }

    /* renamed from: c */
    private static String m1173c(Context context) {
        WifiInfo connectionInfo = ((WifiManager) context.getApplicationContext().getSystemService("wifi")).getConnectionInfo();
        return connectionInfo != null ? connectionInfo.getSSID() : ImageSet.ID_ALL_MEDIA;
    }

    /* renamed from: d */
    private static String m1176d(Context context) {
        WifiInfo connectionInfo = ((WifiManager) context.getApplicationContext().getSystemService("wifi")).getConnectionInfo();
        return connectionInfo != null ? connectionInfo.getBSSID() : "00";
    }

    /* access modifiers changed from: private */
    /* renamed from: b */
    public static String m1171b(C0978a aVar, Context context, HashMap<String, String> hashMap) {
        String str;
        try {
            str = SecurityClientMobile.GetApdid(context, hashMap);
        } catch (Throwable th) {
            C0986c.m1317a(th);
            C0944a.m1108a(aVar, "third", "GetApdidEx", th);
            str = "";
        }
        if (TextUtils.isEmpty(str)) {
            C0944a.m1107a(aVar, "third", "GetApdidNull", "apdid == null");
        }
        C0986c.m1315a("mspl", "apdid:" + str);
        return str;
    }

    /* renamed from: c */
    private static String m1174c(C0978a aVar, Context context, HashMap<String, String> hashMap) {
        try {
            return (String) Executors.newFixedThreadPool(2).submit(new CallableC0956d(aVar, context, hashMap)).get(3000, TimeUnit.MILLISECONDS);
        } catch (Throwable th) {
            C0944a.m1108a(aVar, "third", "GetApdidTimeout", th);
            return "";
        }
    }

    /* renamed from: a */
    public static String m1166a(Context context) {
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
