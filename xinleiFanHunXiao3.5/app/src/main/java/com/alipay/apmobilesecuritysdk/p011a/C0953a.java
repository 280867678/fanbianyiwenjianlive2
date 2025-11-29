package com.alipay.apmobilesecuritysdk.p011a;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Environment;
import com.alipay.apmobilesecuritysdk.common.C0957a;
import com.alipay.apmobilesecuritysdk.otherid.UmidSdkWrapper;
import com.alipay.apmobilesecuritysdk.p012b.C0954a;
import com.alipay.apmobilesecuritysdk.p013c.C0955a;
import com.alipay.apmobilesecuritysdk.p013c.C0956b;
import com.alipay.apmobilesecuritysdk.p014d.C0962e;
import com.alipay.apmobilesecuritysdk.p015e.C0963a;
import com.alipay.apmobilesecuritysdk.p015e.C0964b;
import com.alipay.apmobilesecuritysdk.p015e.C0965c;
import com.alipay.apmobilesecuritysdk.p015e.C0966d;
import com.alipay.apmobilesecuritysdk.p015e.C0969g;
import com.alipay.apmobilesecuritysdk.p015e.C0970h;
import com.alipay.apmobilesecuritysdk.p015e.C0971i;
import com.alipay.sdk.cons.C1002b;
import com.alipay.security.mobile.module.http.C1104d;
import com.alipay.security.mobile.module.http.model.C1107c;
import com.alipay.security.mobile.module.http.model.C1108d;
import com.alipay.security.mobile.module.http.p022v2.AbstractC1109a;
import com.alipay.security.mobile.module.p017a.C1081a;
import com.alipay.security.mobile.module.p019b.C1087b;
import com.alipay.security.mobile.module.p021d.C1097b;
import com.eclipsesource.p029v8.Platform;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.DateUtils;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Map;

/* renamed from: com.alipay.apmobilesecuritysdk.a.a */
/* loaded from: classes.dex */
public final class C0953a {

    /* renamed from: a */
    private Context f188a;

    /* renamed from: b */
    private C0954a f189b = C0954a.m2405a();

    /* renamed from: c */
    private int f190c = 4;

    public C0953a(Context context) {
        this.f188a = context;
    }

    /* renamed from: a */
    public static String m2411a(Context context) {
        String b = m2407b(context);
        return C1081a.m1891a(b) ? C0970h.m2343f(context) : b;
    }

    /* renamed from: a */
    public static String m2410a(Context context, String str) {
        try {
            m2408b();
            String a = C0971i.m2335a(str);
            if (!C1081a.m1891a(a)) {
                return a;
            }
            String a2 = C0969g.m2358a(context, str);
            C0971i.m2334a(str, a2);
            return !C1081a.m1891a(a2) ? a2 : "";
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: a */
    private static boolean m2412a() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(DateUtils.C_TIME_PATTON_DEFAULT);
        String[] strArr = {"2017-01-27 2017-01-28", "2017-11-10 2017-11-11", "2017-12-11 2017-12-12"};
        int random = ((int) (Math.random() * 24.0d * 60.0d * 60.0d)) * 1;
        for (int i = 0; i < 3; i++) {
            try {
                String[] split = strArr[i].split(ConstantUtils.PLACEHOLDER_STR_ONE);
                if (split != null && split.length == 2) {
                    Date date = new Date();
                    Date parse = simpleDateFormat.parse(split[0] + " 00:00:00");
                    Date parse2 = simpleDateFormat.parse(split[1] + " 23:59:59");
                    Calendar instance = Calendar.getInstance();
                    instance.setTime(parse2);
                    instance.add(13, random);
                    Date time = instance.getTime();
                    if (date.after(parse) && date.before(time)) {
                        return true;
                    }
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    /* renamed from: b */
    private C1107c m2406b(Map<String, String> map) {
        String str;
        String str2;
        String str3;
        C0964b b;
        C0964b c;
        String str4 = "";
        try {
            Context context = this.f188a;
            C1108d dVar = new C1108d();
            String a = C1081a.m1888a(map, "appName", str4);
            String a2 = C1081a.m1888a(map, "sessionId", str4);
            String a3 = C1081a.m1888a(map, "rpcVersion", str4);
            String a4 = m2410a(context, a);
            String securityToken = UmidSdkWrapper.getSecurityToken(context);
            String d = C0970h.m2347d(context);
            if (C1081a.m1887b(a2)) {
                dVar.f792c = a2;
            } else {
                dVar.f792c = a4;
            }
            dVar.f793d = securityToken;
            dVar.f794e = d;
            dVar.f790a = Platform.ANDROID;
            C0965c c2 = C0966d.m2372c(context);
            if (c2 != null) {
                str = c2.f198a;
                str2 = c2.f200c;
            } else {
                str2 = str4;
                str = str2;
            }
            if (C1081a.m1891a(str) && (c = C0963a.m2379c(context)) != null) {
                str = c.f195a;
                str2 = c.f197c;
            }
            C0965c b2 = C0966d.m2374b();
            if (b2 != null) {
                str4 = b2.f198a;
                str3 = b2.f200c;
            } else {
                str3 = str4;
            }
            if (C1081a.m1891a(str4) && (b = C0963a.m2381b()) != null) {
                str4 = b.f195a;
                str3 = b.f197c;
            }
            dVar.f797h = str;
            dVar.f796g = str4;
            dVar.f799j = a3;
            if (C1081a.m1891a(str)) {
                dVar.f791b = str4;
                dVar.f798i = str3;
            } else {
                dVar.f791b = str;
                dVar.f798i = str2;
            }
            dVar.f795f = C0962e.m2389a(context, map);
            return C1104d.m1782b(this.f188a, this.f189b.m2402c()).mo1775a(dVar);
        } catch (Throwable th) {
            th.printStackTrace();
            C0955a.m2399a(th);
            return null;
        }
    }

    /* renamed from: b */
    private static String m2407b(Context context) {
        try {
            String b = C0971i.m2333b();
            if (!C1081a.m1891a(b)) {
                return b;
            }
            C0965c b2 = C0966d.m2373b(context);
            if (b2 != null) {
                C0971i.m2336a(b2);
                String str = b2.f198a;
                if (C1081a.m1887b(str)) {
                    return str;
                }
            }
            C0964b b3 = C0963a.m2380b(context);
            if (b3 == null) {
                return "";
            }
            C0971i.m2337a(b3);
            String str2 = b3.f195a;
            return C1081a.m1887b(str2) ? str2 : "";
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: b */
    private static void m2408b() {
        try {
            String[] strArr = {"device_feature_file_name", "wallet_times", "wxcasxx_v3", "wxcasxx_v4", "wxxzyy_v1"};
            for (int i = 0; i < 5; i++) {
                String str = strArr[i];
                File externalStorageDirectory = Environment.getExternalStorageDirectory();
                File file = new File(externalStorageDirectory, ".SystemConfig/" + str);
                if (file.exists() && file.canWrite()) {
                    file.delete();
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00d4 A[Catch: Exception -> 0x023d, TryCatch #0 {Exception -> 0x023d, blocks: (B:3:0x0007, B:5:0x0038, B:8:0x0041, B:11:0x0056, B:13:0x0064, B:16:0x006f, B:18:0x0075, B:21:0x0080, B:24:0x0089, B:27:0x0096, B:30:0x00a3, B:33:0x00b1, B:37:0x00bf, B:40:0x00d4, B:42:0x00ec, B:48:0x00f9, B:49:0x0109, B:51:0x0110, B:55:0x0122, B:57:0x0172, B:59:0x017c, B:60:0x0180, B:61:0x0184, B:63:0x0191, B:65:0x019b, B:66:0x019f, B:67:0x01a3, B:68:0x01e5, B:70:0x0200, B:72:0x0206, B:74:0x020c, B:78:0x0215, B:80:0x021b), top: B:85:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0200 A[Catch: Exception -> 0x023d, TryCatch #0 {Exception -> 0x023d, blocks: (B:3:0x0007, B:5:0x0038, B:8:0x0041, B:11:0x0056, B:13:0x0064, B:16:0x006f, B:18:0x0075, B:21:0x0080, B:24:0x0089, B:27:0x0096, B:30:0x00a3, B:33:0x00b1, B:37:0x00bf, B:40:0x00d4, B:42:0x00ec, B:48:0x00f9, B:49:0x0109, B:51:0x0110, B:55:0x0122, B:57:0x0172, B:59:0x017c, B:60:0x0180, B:61:0x0184, B:63:0x0191, B:65:0x019b, B:66:0x019f, B:67:0x01a3, B:68:0x01e5, B:70:0x0200, B:72:0x0206, B:74:0x020c, B:78:0x0215, B:80:0x021b), top: B:85:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0206 A[Catch: Exception -> 0x023d, TryCatch #0 {Exception -> 0x023d, blocks: (B:3:0x0007, B:5:0x0038, B:8:0x0041, B:11:0x0056, B:13:0x0064, B:16:0x006f, B:18:0x0075, B:21:0x0080, B:24:0x0089, B:27:0x0096, B:30:0x00a3, B:33:0x00b1, B:37:0x00bf, B:40:0x00d4, B:42:0x00ec, B:48:0x00f9, B:49:0x0109, B:51:0x0110, B:55:0x0122, B:57:0x0172, B:59:0x017c, B:60:0x0180, B:61:0x0184, B:63:0x0191, B:65:0x019b, B:66:0x019f, B:67:0x01a3, B:68:0x01e5, B:70:0x0200, B:72:0x0206, B:74:0x020c, B:78:0x0215, B:80:0x021b), top: B:85:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0215 A[Catch: Exception -> 0x023d, TryCatch #0 {Exception -> 0x023d, blocks: (B:3:0x0007, B:5:0x0038, B:8:0x0041, B:11:0x0056, B:13:0x0064, B:16:0x006f, B:18:0x0075, B:21:0x0080, B:24:0x0089, B:27:0x0096, B:30:0x00a3, B:33:0x00b1, B:37:0x00bf, B:40:0x00d4, B:42:0x00ec, B:48:0x00f9, B:49:0x0109, B:51:0x0110, B:55:0x0122, B:57:0x0172, B:59:0x017c, B:60:0x0180, B:61:0x0184, B:63:0x0191, B:65:0x019b, B:66:0x019f, B:67:0x01a3, B:68:0x01e5, B:70:0x0200, B:72:0x0206, B:74:0x020c, B:78:0x0215, B:80:0x021b), top: B:85:0x0007 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int m2409a(Map<String, String> map) {
        String a;
        boolean z;
        boolean z2;
        int i;
        AbstractC1109a b;
        Context context;
        NetworkInfo networkInfo;
        ConnectivityManager connectivityManager;
        String str;
        try {
            C0955a.m2401a(this.f188a, C1081a.m1888a(map, "tid", ""), C1081a.m1888a(map, C1002b.f438g, ""), m2411a(this.f188a));
            a = C1081a.m1888a(map, "appName", "");
            m2408b();
            m2407b(this.f188a);
            m2410a(this.f188a, a);
            C0971i.m2339a();
            z = false;
        } catch (Exception e) {
            C0955a.m2399a(e);
        }
        if (!m2412a() && !C0957a.m2397a(this.f188a)) {
            C0962e.m2390a();
            if (!(!C1081a.m1890a(C0962e.m2387b(this.f188a, map), C0971i.m2331c()))) {
                String a2 = C1081a.m1888a(map, "tid", "");
                String a3 = C1081a.m1888a(map, C1002b.f438g, "");
                if (C1081a.m1887b(a2)) {
                    if (!C1081a.m1890a(a2, C0971i.m2329d())) {
                    }
                }
                if (C1081a.m1887b(a3)) {
                    if (!C1081a.m1890a(a3, C0971i.m2327e())) {
                    }
                }
                if (C0971i.m2338a(this.f188a, a)) {
                    if (!C1081a.m1891a(m2410a(this.f188a, a))) {
                        if (C1081a.m1891a(m2407b(this.f188a))) {
                        }
                        z2 = false;
                        Context context2 = this.f188a;
                        C1087b.m1869a();
                        C0970h.m2350b(context2, String.valueOf(C1087b.m1842n()));
                        if (z2) {
                            new C0956b();
                            UmidSdkWrapper.startUmidTaskSync(this.f188a, C0954a.m2405a().m2403b());
                            C1107c b2 = m2406b(map);
                            int a4 = b2 != null ? b2.m1779a() : 2;
                            if (a4 != 1) {
                                if (a4 != 3) {
                                    if (b2 != null) {
                                        str = "Server error, result:" + b2.f775b;
                                    } else {
                                        str = "Server error, returned null";
                                    }
                                    C0955a.m2400a(str);
                                    if (C1081a.m1891a(m2410a(this.f188a, a))) {
                                        i = 4;
                                    }
                                } else {
                                    i = 1;
                                }
                                this.f190c = i;
                                b = C1104d.m1782b(this.f188a, this.f189b.m2402c());
                                context = this.f188a;
                                networkInfo = null;
                                connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                                if (connectivityManager != null) {
                                    networkInfo = connectivityManager.getActiveNetworkInfo();
                                }
                                if (networkInfo != null && networkInfo.isConnected() && networkInfo.getType() == 1) {
                                    z = true;
                                }
                                if (z && C0970h.m2349c(context)) {
                                    new C1097b(context.getFilesDir().getAbsolutePath() + "/log/ap", b).m1798a();
                                }
                                return this.f190c;
                            }
                            C0970h.m2352a(this.f188a, b2.m1778b());
                            C0970h.m2346d(this.f188a, b2.m1777c());
                            C0970h.m2344e(this.f188a, b2.f785l);
                            C0970h.m2355a(this.f188a, b2.f786m);
                            C0970h.m2342f(this.f188a, b2.f787n);
                            C0970h.m2341g(this.f188a, b2.f789p);
                            C0971i.m2330c(C0962e.m2387b(this.f188a, map));
                            C0971i.m2334a(a, b2.f782i);
                            C0971i.m2332b(b2.f781h);
                            C0971i.m2328d(b2.f788o);
                            String a5 = C1081a.m1888a(map, "tid", "");
                            if (!C1081a.m1887b(a5) || C1081a.m1890a(a5, C0971i.m2329d())) {
                                a5 = C0971i.m2329d();
                            } else {
                                C0971i.m2326e(a5);
                            }
                            C0971i.m2326e(a5);
                            String a6 = C1081a.m1888a(map, C1002b.f438g, "");
                            if (!C1081a.m1887b(a6) || C1081a.m1890a(a6, C0971i.m2327e())) {
                                a6 = C0971i.m2327e();
                            } else {
                                C0971i.m2324f(a6);
                            }
                            C0971i.m2324f(a6);
                            C0971i.m2339a();
                            C0966d.m2376a(this.f188a, C0971i.m2323g());
                            C0966d.m2378a();
                            C0963a.m2383a(this.f188a, new C0964b(C0971i.m2333b(), C0971i.m2331c(), C0971i.m2325f()));
                            C0963a.m2385a();
                            C0969g.m2357a(this.f188a, a, C0971i.m2335a(a));
                            C0969g.m2360a();
                            C0970h.m2354a(this.f188a, a, System.currentTimeMillis());
                        }
                        i = 0;
                        this.f190c = i;
                        b = C1104d.m1782b(this.f188a, this.f189b.m2402c());
                        context = this.f188a;
                        networkInfo = null;
                        connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                        if (connectivityManager != null) {
                        }
                        if (networkInfo != null) {
                            z = true;
                        }
                        if (z) {
                            new C1097b(context.getFilesDir().getAbsolutePath() + "/log/ap", b).m1798a();
                        }
                        return this.f190c;
                    }
                }
            }
            z2 = true;
            Context context22 = this.f188a;
            C1087b.m1869a();
            C0970h.m2350b(context22, String.valueOf(C1087b.m1842n()));
            if (z2) {
            }
            i = 0;
            this.f190c = i;
            b = C1104d.m1782b(this.f188a, this.f189b.m2402c());
            context = this.f188a;
            networkInfo = null;
            connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager != null) {
            }
            if (networkInfo != null) {
            }
            if (z) {
            }
            return this.f190c;
        }
        if (!C1081a.m1891a(m2410a(this.f188a, a))) {
            if (C1081a.m1891a(m2407b(this.f188a))) {
            }
            z2 = false;
            Context context222 = this.f188a;
            C1087b.m1869a();
            C0970h.m2350b(context222, String.valueOf(C1087b.m1842n()));
            if (z2) {
            }
            i = 0;
            this.f190c = i;
            b = C1104d.m1782b(this.f188a, this.f189b.m2402c());
            context = this.f188a;
            networkInfo = null;
            connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager != null) {
            }
            if (networkInfo != null) {
            }
            if (z) {
            }
            return this.f190c;
        }
        z2 = true;
        Context context2222 = this.f188a;
        C1087b.m1869a();
        C0970h.m2350b(context2222, String.valueOf(C1087b.m1842n()));
        if (z2) {
        }
        i = 0;
        this.f190c = i;
        b = C1104d.m1782b(this.f188a, this.f189b.m2402c());
        context = this.f188a;
        networkInfo = null;
        connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager != null) {
        }
        if (networkInfo != null) {
        }
        if (z) {
        }
        return this.f190c;
    }
}
