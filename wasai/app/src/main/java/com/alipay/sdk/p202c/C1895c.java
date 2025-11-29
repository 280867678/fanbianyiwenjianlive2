package com.alipay.sdk.p202c;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import com.alipay.mobilesecuritysdk.face.SecurityClientMobile;
import com.alipay.sdk.app.p200a.C1869a;
import com.alipay.sdk.p201b.C1892a;
import com.alipay.sdk.p208h.C1916b;
import com.p416ut.device.AidConstants;
import java.util.HashMap;
import java.util.Random;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* renamed from: com.alipay.sdk.c.c */
/* loaded from: classes.dex */
public final class C1895c {

    /* renamed from: d */
    private static C1895c f8258d;

    /* renamed from: a */
    public String f8259a;

    /* renamed from: b */
    public String f8260b = "sdk-and-lite";

    /* renamed from: c */
    public String f8261c;

    private C1895c() {
    }

    /* renamed from: a */
    public static synchronized C1895c m16454a() {
        C1895c cVar;
        synchronized (C1895c.class) {
            if (f8258d == null) {
                f8258d = new C1895c();
            }
            cVar = f8258d;
        }
        return cVar;
    }

    /* renamed from: a */
    public final synchronized void m16451a(String str) {
        if (!TextUtils.isEmpty(str)) {
            PreferenceManager.getDefaultSharedPreferences(C1916b.m16403a().f8293a).edit().putString("trideskey", str).commit();
            C1892a.f8251b = str;
        }
    }

    /* renamed from: b */
    public static String m16450b() {
        String hexString = Long.toHexString(System.currentTimeMillis());
        Random random = new Random();
        return hexString + (random.nextInt(9000) + AidConstants.EVENT_REQUEST_STARTED);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m16452a(Context context, HashMap<String, String> hashMap) {
        String str = "";
        try {
            str = SecurityClientMobile.GetApdid(context, hashMap);
        } catch (Throwable th) {
            C1869a.m16486a("third", "GetApdidEx", th);
        }
        if (TextUtils.isEmpty(str)) {
            C1869a.m16487a("third", "GetApdidNull", "apdid == null");
        }
        return str;
    }

    /* renamed from: b */
    public final String m16449b(Context context, HashMap<String, String> hashMap) {
        try {
            return (String) Executors.newFixedThreadPool(2).submit(new CallableC1896d(this, context, hashMap)).get(3000L, TimeUnit.MILLISECONDS);
        } catch (Throwable th) {
            C1869a.m16486a("third", "GetApdidTimeout", th);
            return "";
        }
    }

    /* renamed from: a */
    public static String m16453a(Context context) {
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
