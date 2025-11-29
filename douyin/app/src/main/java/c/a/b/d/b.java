package c.a.b.d;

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
import c.a.b.j.c;
import com.alipay.apmobilesecuritysdk.face.APSecuritySdk;
import com.alipay.sdk.app.OpenAuthTask;
import com.alipay.sdk.util.e;
import com.alipay.sdk.util.g;
import com.alipay.sdk.util.l;
import java.util.HashMap;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class b {

    /* renamed from: d  reason: collision with root package name */
    private static final String f2597d = "virtualImeiAndImsi";
    private static final String e = "virtual_imei";
    private static final String f = "virtual_imsi";
    private static volatile b g;

    /* renamed from: a  reason: collision with root package name */
    private String f2598a;

    /* renamed from: b  reason: collision with root package name */
    private String f2599b = "sdk-and-lite";

    /* renamed from: c  reason: collision with root package name */
    private String f2600c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class a implements APSecuritySdk.InitResultListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String[] f2601a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ConditionVariable f2602b;

        a(String[] strArr, ConditionVariable conditionVariable) {
            this.f2601a = strArr;
            this.f2602b = conditionVariable;
        }

        @Override // com.alipay.apmobilesecuritysdk.face.APSecuritySdk.InitResultListener
        public void onResult(APSecuritySdk.TokenResult tokenResult) {
            if (tokenResult != null) {
                this.f2601a[0] = tokenResult.apdidToken;
            }
            this.f2602b.open();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.a.b.d.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class CallableC0089b implements Callable<String> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c.a.b.i.a f2603a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Context f2604b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ HashMap f2605c;

        CallableC0089b(c.a.b.i.a aVar, Context context, HashMap hashMap) {
            this.f2603a = aVar;
            this.f2604b = context;
            this.f2605c = hashMap;
        }

        /* renamed from: a */
        public String call() throws Exception {
            return b.b(this.f2603a, this.f2604b, this.f2605c);
        }
    }

    private b() {
        String a2 = com.alipay.sdk.app.a.a();
        if (!com.alipay.sdk.app.a.b()) {
            this.f2599b += '_' + a2;
        }
    }

    public static synchronized b b() {
        b bVar;
        synchronized (b.class) {
            if (g == null) {
                g = new b();
            }
            bVar = g;
        }
        return bVar;
    }

    public static String c() {
        String str;
        Context a2 = c.a.b.i.b.d().a();
        SharedPreferences sharedPreferences = a2.getSharedPreferences(f2597d, 0);
        String string = sharedPreferences.getString(e, null);
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        if (TextUtils.isEmpty(c.a(a2).a())) {
            str = g();
        } else {
            str = com.alipay.sdk.util.b.a(a2).b();
        }
        sharedPreferences.edit().putString(e, str).apply();
        return str;
    }

    public static String d() {
        String str;
        Context a2 = c.a.b.i.b.d().a();
        SharedPreferences sharedPreferences = a2.getSharedPreferences(f2597d, 0);
        String string = sharedPreferences.getString(f, null);
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        if (TextUtils.isEmpty(c.a(a2).a())) {
            String c2 = c.a.b.i.b.d().c();
            if (TextUtils.isEmpty(c2) || c2.length() < 18) {
                str = g();
            } else {
                str = c2.substring(3, 18);
            }
        } else {
            str = com.alipay.sdk.util.b.a(a2).a();
        }
        sharedPreferences.edit().putString(f, str).apply();
        return str;
    }

    private static String e() {
        return "1";
    }

    private static String f() {
        return "-1;-1";
    }

    private static String g() {
        String hexString = Long.toHexString(System.currentTimeMillis());
        Random random = new Random();
        return hexString + (random.nextInt(OpenAuthTask.g) + 1000);
    }

    public String a() {
        return this.f2600c;
    }

    public static synchronized void a(String str) {
        synchronized (b.class) {
            if (!TextUtils.isEmpty(str)) {
                PreferenceManager.getDefaultSharedPreferences(c.a.b.i.b.d().a()).edit().putString(c.a.b.c.b.i, str).apply();
                c.a.b.c.a.e = str;
            }
        }
    }

    private static String b(Context context) {
        return Float.toString(new TextView(context).getTextSize());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String b(c.a.b.i.a aVar, Context context, HashMap<String, String> hashMap) {
        String[] strArr = {""};
        try {
            APSecuritySdk instance = APSecuritySdk.getInstance(context);
            ConditionVariable conditionVariable = new ConditionVariable();
            instance.initToken(0, hashMap, new a(strArr, conditionVariable));
            conditionVariable.block(3000L);
        } catch (Throwable th) {
            e.a(th);
            com.alipay.sdk.app.c.a.a(aVar, com.alipay.sdk.app.c.b.o, com.alipay.sdk.app.c.b.s, th);
        }
        if (TextUtils.isEmpty(strArr[0])) {
            com.alipay.sdk.app.c.a.a(aVar, com.alipay.sdk.app.c.b.o, com.alipay.sdk.app.c.b.t, "missing token");
        }
        e.a(c.a.b.c.a.x, "ap:" + strArr[0]);
        return strArr[0];
    }

    private static String c(Context context) {
        WifiInfo connectionInfo = ((WifiManager) context.getApplicationContext().getSystemService("wifi")).getConnectionInfo();
        return connectionInfo != null ? connectionInfo.getSSID() : "-1";
    }

    public String a(c.a.b.i.a aVar, c cVar) {
        Context a2 = c.a.b.i.b.d().a();
        com.alipay.sdk.util.b a3 = com.alipay.sdk.util.b.a(a2);
        if (TextUtils.isEmpty(this.f2598a)) {
            String b2 = l.b();
            String c2 = l.c();
            String d2 = l.d(a2);
            String f2 = l.f(a2);
            String e2 = l.e(a2);
            String b3 = b(a2);
            this.f2598a = "Msp/15.7.7 (" + b2 + g.f3193b + c2 + g.f3193b + d2 + g.f3193b + f2 + g.f3193b + e2 + g.f3193b + b3;
        }
        String b4 = com.alipay.sdk.util.b.b(a2).b();
        String g2 = l.g(a2);
        String e3 = e();
        String a4 = a3.a();
        String b5 = a3.b();
        String d3 = d();
        String c3 = c();
        if (cVar != null) {
            this.f2600c = cVar.b();
        }
        String replace = Build.MANUFACTURER.replace(g.f3193b, " ");
        String replace2 = Build.MODEL.replace(g.f3193b, " ");
        boolean e4 = c.a.b.i.b.e();
        String d4 = a3.d();
        String c4 = c(a2);
        String d5 = d(a2);
        StringBuilder sb = new StringBuilder();
        sb.append(this.f2598a);
        sb.append(g.f3193b);
        sb.append(b4);
        sb.append(g.f3193b);
        sb.append(g2);
        sb.append(g.f3193b);
        sb.append(e3);
        sb.append(g.f3193b);
        sb.append(a4);
        sb.append(g.f3193b);
        sb.append(b5);
        sb.append(g.f3193b);
        sb.append(this.f2600c);
        sb.append(g.f3193b);
        sb.append(replace);
        sb.append(g.f3193b);
        sb.append(replace2);
        sb.append(g.f3193b);
        sb.append(e4);
        sb.append(g.f3193b);
        sb.append(d4);
        sb.append(g.f3193b);
        sb.append(f());
        sb.append(g.f3193b);
        sb.append(this.f2599b);
        sb.append(g.f3193b);
        sb.append(d3);
        sb.append(g.f3193b);
        sb.append(c3);
        sb.append(g.f3193b);
        sb.append(c4);
        sb.append(g.f3193b);
        sb.append(d5);
        if (cVar != null) {
            HashMap hashMap = new HashMap();
            hashMap.put("tid", c.a(a2).a());
            hashMap.put(c.a.b.c.b.g, c.a.b.i.b.d().c());
            String c5 = c(aVar, a2, hashMap);
            if (!TextUtils.isEmpty(c5)) {
                sb.append(";;;");
                sb.append(c5);
            }
        }
        sb.append(")");
        return sb.toString();
    }

    private static String d(Context context) {
        WifiInfo connectionInfo = ((WifiManager) context.getApplicationContext().getSystemService("wifi")).getConnectionInfo();
        return connectionInfo != null ? connectionInfo.getBSSID() : "00";
    }

    private static String c(c.a.b.i.a aVar, Context context, HashMap<String, String> hashMap) {
        try {
            return (String) Executors.newFixedThreadPool(2).submit(new CallableC0089b(aVar, context, hashMap)).get(3000L, TimeUnit.MILLISECONDS);
        } catch (Throwable th) {
            com.alipay.sdk.app.c.a.a(aVar, com.alipay.sdk.app.c.b.o, com.alipay.sdk.app.c.b.u, th);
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
            sb.append(g.f3193b);
            sb.append(packageInfo.versionCode);
            sb.append(")");
            return sb.toString();
        } catch (Exception unused) {
            return "";
        }
    }
}
