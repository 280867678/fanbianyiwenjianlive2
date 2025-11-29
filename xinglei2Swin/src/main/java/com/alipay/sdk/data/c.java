package com.alipay.sdk.data;

import android.content.Context;
import android.content.SharedPreferences;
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
        String a = i.a();
        if (!i.b()) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.f);
            stringBuilder.append('_');
            stringBuilder.append(a);
            this.f = stringBuilder.toString();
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
            if (TextUtils.isEmpty(str)) {
                return;
            }
            PreferenceManager.getDefaultSharedPreferences(b.a().b()).edit().putString(com.alipay.sdk.cons.b.i, str).apply();
            a.e = str;
        }
    }

    private static String b(Context context) {
        return Float.toString(new TextView(context).getTextSize());
    }

    public String a(com.alipay.sdk.sys.a aVar, com.alipay.sdk.tid.b bVar) {
        String b;
        String c;
        String d;
        String f;
        String e;
        String b2;
        Context b3 = b.a().b();
        com.alipay.sdk.util.a a = com.alipay.sdk.util.a.a(b3);
        boolean isEmpty = TextUtils.isEmpty(this.e);
        String str = com.alipay.sdk.util.i.b;
        if (isEmpty) {
            b = n.b();
            c = n.c();
            d = n.d(b3);
            f = n.f(b3);
            e = n.e(b3);
            b2 = b(b3);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Msp/15.7.4");
            stringBuilder.append(" (");
            stringBuilder.append(b);
            stringBuilder.append(str);
            stringBuilder.append(c);
            stringBuilder.append(str);
            stringBuilder.append(d);
            stringBuilder.append(str);
            stringBuilder.append(f);
            stringBuilder.append(str);
            stringBuilder.append(e);
            stringBuilder.append(str);
            stringBuilder.append(b2);
            r0.e = stringBuilder.toString();
        }
        b = com.alipay.sdk.util.a.b(b3).b();
        c = n.g(b3);
        d = e();
        f = a.a();
        e = a.b();
        b2 = d();
        String c2 = c();
        if (bVar != null) {
            r0.g = bVar.b();
        }
        String str2 = Build.MANUFACTURER;
        CharSequence charSequence = ConstantUtils.PLACEHOLDER_STR_ONE;
        str2 = str2.replace(str, charSequence);
        String replace = Build.MODEL.replace(str, charSequence);
        boolean d2 = b.d();
        String d3 = a.d();
        String c3 = c(b3);
        String d4 = d(b3);
        Context context = b3;
        StringBuilder stringBuilder2 = new StringBuilder();
        String str3 = d4;
        stringBuilder2.append(r0.e);
        stringBuilder2.append(str);
        stringBuilder2.append(b);
        stringBuilder2.append(str);
        stringBuilder2.append(c);
        stringBuilder2.append(str);
        stringBuilder2.append(d);
        stringBuilder2.append(str);
        stringBuilder2.append(f);
        stringBuilder2.append(str);
        stringBuilder2.append(e);
        stringBuilder2.append(str);
        stringBuilder2.append(r0.g);
        stringBuilder2.append(str);
        stringBuilder2.append(str2);
        stringBuilder2.append(str);
        stringBuilder2.append(replace);
        stringBuilder2.append(str);
        stringBuilder2.append(d2);
        stringBuilder2.append(str);
        stringBuilder2.append(d3);
        stringBuilder2.append(str);
        stringBuilder2.append(f());
        stringBuilder2.append(str);
        stringBuilder2.append(r0.f);
        stringBuilder2.append(str);
        stringBuilder2.append(b2);
        stringBuilder2.append(str);
        stringBuilder2.append(c2);
        stringBuilder2.append(str);
        stringBuilder2.append(c3);
        stringBuilder2.append(str);
        stringBuilder2.append(str3);
        if (bVar != null) {
            HashMap hashMap = new HashMap();
            hashMap.put("tid", com.alipay.sdk.tid.b.a(context).a());
            hashMap.put(com.alipay.sdk.cons.b.g, b.a().e());
            Object c4 = c(aVar, context, hashMap);
            if (!TextUtils.isEmpty(c4)) {
                stringBuilder2.append(str);
                stringBuilder2.append(c4);
            }
        }
        stringBuilder2.append(")");
        return stringBuilder2.toString();
    }

    public static String c() {
        Context b = b.a().b();
        SharedPreferences sharedPreferences = b.getSharedPreferences(a, 0);
        String str = b;
        String string = sharedPreferences.getString(str, null);
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        String g;
        if (TextUtils.isEmpty(com.alipay.sdk.tid.b.a(b).a())) {
            g = g();
        } else {
            g = com.alipay.sdk.util.a.a(b).b();
        }
        string = g;
        sharedPreferences.edit().putString(str, string).apply();
        return string;
    }

    public static String d() {
        Context b = b.a().b();
        SharedPreferences sharedPreferences = b.getSharedPreferences(a, 0);
        String str = c;
        String string = sharedPreferences.getString(str, null);
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        String g;
        if (TextUtils.isEmpty(com.alipay.sdk.tid.b.a(b).a())) {
            Object e = b.a().e();
            if (TextUtils.isEmpty(e)) {
                g = g();
            } else {
                g = e.substring(3, 18);
            }
        } else {
            g = com.alipay.sdk.util.a.a(b).a();
        }
        string = g;
        sharedPreferences.edit().putString(str, string).apply();
        return string;
    }

    private static String g() {
        String toHexString = Long.toHexString(System.currentTimeMillis());
        Random random = new Random();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(toHexString);
        stringBuilder.append(random.nextInt(OpenAuthTask.OK) + 1000);
        return stringBuilder.toString();
    }

    private static String c(Context context) {
        context = ((WifiManager) context.getApplicationContext().getSystemService(AopConstants.WIFI)).getConnectionInfo();
        return context != null ? context.getSSID() : "-1";
    }

    private static String d(Context context) {
        context = ((WifiManager) context.getApplicationContext().getSystemService(AopConstants.WIFI)).getConnectionInfo();
        return context != null ? context.getBSSID() : "00";
    }

    private static String b(com.alipay.sdk.sys.a aVar, Context context, HashMap<String, String> hashMap) {
        String str = "third";
        try {
            context = SecurityClientMobile.GetApdid(context, hashMap);
        } catch (Throwable th) {
            com.alipay.sdk.util.c.a(th);
            com.alipay.sdk.app.statistic.a.a(aVar, str, com.alipay.sdk.app.statistic.c.h, th);
            context = "";
        }
        if (TextUtils.isEmpty(context) != null) {
            com.alipay.sdk.app.statistic.a.a(aVar, str, com.alipay.sdk.app.statistic.c.i, "apdid == null");
        }
        aVar = new StringBuilder();
        aVar.append("apdid:");
        aVar.append(context);
        com.alipay.sdk.util.c.a(a.x, aVar.toString());
        return context;
    }

    private static String c(com.alipay.sdk.sys.a aVar, Context context, HashMap<String, String> hashMap) {
        try {
            return (String) Executors.newFixedThreadPool(2).submit(new d(aVar, context, hashMap)).get(3000, TimeUnit.MILLISECONDS);
        } catch (Throwable th) {
            com.alipay.sdk.app.statistic.a.a(aVar, "third", com.alipay.sdk.app.statistic.c.j, th);
            return "";
        }
    }

    public static java.lang.String a(android.content.Context r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        if (r3 == 0) goto L_0x0030;
    L_0x0002:
        r0 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x0030 }
        r0.<init>();	 Catch:{ Exception -> 0x0030 }
        r1 = r3.getPackageName();	 Catch:{ Exception -> 0x0030 }
        r3 = r3.getPackageManager();	 Catch:{ Exception -> 0x0030 }
        r2 = 0;	 Catch:{ Exception -> 0x0030 }
        r3 = r3.getPackageInfo(r1, r2);	 Catch:{ Exception -> 0x0030 }
        r2 = "(";	 Catch:{ Exception -> 0x0030 }
        r0.append(r2);	 Catch:{ Exception -> 0x0030 }
        r0.append(r1);	 Catch:{ Exception -> 0x0030 }
        r1 = ";";	 Catch:{ Exception -> 0x0030 }
        r0.append(r1);	 Catch:{ Exception -> 0x0030 }
        r3 = r3.versionCode;	 Catch:{ Exception -> 0x0030 }
        r0.append(r3);	 Catch:{ Exception -> 0x0030 }
        r3 = ")";	 Catch:{ Exception -> 0x0030 }
        r0.append(r3);	 Catch:{ Exception -> 0x0030 }
        r3 = r0.toString();	 Catch:{ Exception -> 0x0030 }
        return r3;
    L_0x0030:
        r3 = "";
        return r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.data.c.a(android.content.Context):java.lang.String");
    }
}
