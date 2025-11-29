package com.alipay.apmobilesecuritysdk.a;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Environment;
import com.alipay.apmobilesecuritysdk.d.e;
import com.alipay.apmobilesecuritysdk.e.b;
import com.alipay.apmobilesecuritysdk.e.g;
import com.alipay.apmobilesecuritysdk.e.h;
import com.alipay.apmobilesecuritysdk.e.i;
import com.alipay.apmobilesecuritysdk.otherid.UmidSdkWrapper;
import com.alipay.security.mobile.module.http.model.c;
import com.alipay.security.mobile.module.http.model.d;
import com.eclipsesource.v8.Platform;
import com.tomatolive.library.utils.ConstantUtils;
import com.tomatolive.library.utils.DateUtils;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Map;

/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private Context f315a;

    /* renamed from: b  reason: collision with root package name */
    private com.alipay.apmobilesecuritysdk.b.a f316b = com.alipay.apmobilesecuritysdk.b.a.a();
    private int c = 4;

    public a(Context context) {
        this.f315a = context;
    }

    public static String a(Context context) {
        String b2 = b(context);
        return com.alipay.security.mobile.module.a.a.a(b2) ? h.f(context) : b2;
    }

    public static String a(Context context, String str) {
        try {
            b();
            String a2 = i.a(str);
            if (!com.alipay.security.mobile.module.a.a.a(a2)) {
                return a2;
            }
            String a3 = g.a(context, str);
            i.a(str, a3);
            return !com.alipay.security.mobile.module.a.a.a(a3) ? a3 : "";
        } catch (Throwable unused) {
            return "";
        }
    }

    private static boolean a() {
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
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTime(parse2);
                    calendar.add(13, random);
                    Date time = calendar.getTime();
                    if (date.after(parse) && date.before(time)) {
                        return true;
                    }
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    private c b(Map<String, String> map) {
        String str;
        b b2;
        b c;
        String str2 = "";
        try {
            Context context = this.f315a;
            d dVar = new d();
            String a2 = com.alipay.security.mobile.module.a.a.a(map, "appName", str2);
            String a3 = com.alipay.security.mobile.module.a.a.a(map, "sessionId", str2);
            String a4 = com.alipay.security.mobile.module.a.a.a(map, "rpcVersion", str2);
            String a5 = a(context, a2);
            String securityToken = UmidSdkWrapper.getSecurityToken(context);
            String d = h.d(context);
            if (com.alipay.security.mobile.module.a.a.b(a3)) {
                dVar.c = a3;
            } else {
                dVar.c = a5;
            }
            dVar.d = securityToken;
            dVar.e = d;
            dVar.f451a = Platform.ANDROID;
            com.alipay.apmobilesecuritysdk.e.c c2 = com.alipay.apmobilesecuritysdk.e.d.c(context);
            if (c2 != null) {
                str = c2.f323a;
                String str3 = c2.c;
            } else {
                str = str2;
            }
            if (com.alipay.security.mobile.module.a.a.a(str) && (c = com.alipay.apmobilesecuritysdk.e.a.c(context)) != null) {
                str = c.f321a;
                String str4 = c.c;
            }
            com.alipay.apmobilesecuritysdk.e.c b3 = com.alipay.apmobilesecuritysdk.e.d.b();
            if (b3 != null) {
                str2 = b3.f323a;
                String str5 = b3.c;
            }
            if (com.alipay.security.mobile.module.a.a.a(str2) && (b2 = com.alipay.apmobilesecuritysdk.e.a.b()) != null) {
                str2 = b2.f321a;
                String str6 = b2.c;
            }
            dVar.j = a4;
            if (com.alipay.security.mobile.module.a.a.a(str)) {
                dVar.f452b = str2;
            } else {
                dVar.f452b = str;
            }
            dVar.f = e.a(context, map);
            return com.alipay.security.mobile.module.http.d.b(this.f315a, this.f316b.c()).a(dVar);
        } catch (Throwable th) {
            th.printStackTrace();
            com.alipay.apmobilesecuritysdk.c.a.a(th);
            return null;
        }
    }

    private static String b(Context context) {
        try {
            String b2 = i.b();
            if (!com.alipay.security.mobile.module.a.a.a(b2)) {
                return b2;
            }
            com.alipay.apmobilesecuritysdk.e.c b3 = com.alipay.apmobilesecuritysdk.e.d.b(context);
            if (b3 != null) {
                i.a(b3);
                String str = b3.f323a;
                if (com.alipay.security.mobile.module.a.a.b(str)) {
                    return str;
                }
            }
            b b4 = com.alipay.apmobilesecuritysdk.e.a.b(context);
            if (b4 == null) {
                return "";
            }
            i.a(b4);
            String str2 = b4.f321a;
            return com.alipay.security.mobile.module.a.a.b(str2) ? str2 : "";
        } catch (Throwable unused) {
            return "";
        }
    }

    private static void b() {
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

    /* JADX WARN: Removed duplicated region for block: B:40:0x00d7 A[Catch: Exception -> 0x0244, TryCatch #0 {Exception -> 0x0244, blocks: (B:3:0x0009, B:5:0x003b, B:8:0x0044, B:11:0x0059, B:13:0x0067, B:16:0x0072, B:18:0x0078, B:21:0x0083, B:24:0x008c, B:27:0x0099, B:30:0x00a6, B:33:0x00b4, B:37:0x00c2, B:40:0x00d7, B:42:0x00ef, B:48:0x00fc, B:49:0x010d, B:51:0x0115, B:55:0x0127, B:57:0x0177, B:59:0x0181, B:60:0x0185, B:61:0x0189, B:63:0x0196, B:65:0x01a0, B:66:0x01a4, B:67:0x01a8, B:68:0x01ea, B:70:0x0206, B:72:0x020c, B:74:0x0212, B:78:0x021b, B:80:0x0221), top: B:85:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0206 A[Catch: Exception -> 0x0244, TryCatch #0 {Exception -> 0x0244, blocks: (B:3:0x0009, B:5:0x003b, B:8:0x0044, B:11:0x0059, B:13:0x0067, B:16:0x0072, B:18:0x0078, B:21:0x0083, B:24:0x008c, B:27:0x0099, B:30:0x00a6, B:33:0x00b4, B:37:0x00c2, B:40:0x00d7, B:42:0x00ef, B:48:0x00fc, B:49:0x010d, B:51:0x0115, B:55:0x0127, B:57:0x0177, B:59:0x0181, B:60:0x0185, B:61:0x0189, B:63:0x0196, B:65:0x01a0, B:66:0x01a4, B:67:0x01a8, B:68:0x01ea, B:70:0x0206, B:72:0x020c, B:74:0x0212, B:78:0x021b, B:80:0x0221), top: B:85:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x020c A[Catch: Exception -> 0x0244, TryCatch #0 {Exception -> 0x0244, blocks: (B:3:0x0009, B:5:0x003b, B:8:0x0044, B:11:0x0059, B:13:0x0067, B:16:0x0072, B:18:0x0078, B:21:0x0083, B:24:0x008c, B:27:0x0099, B:30:0x00a6, B:33:0x00b4, B:37:0x00c2, B:40:0x00d7, B:42:0x00ef, B:48:0x00fc, B:49:0x010d, B:51:0x0115, B:55:0x0127, B:57:0x0177, B:59:0x0181, B:60:0x0185, B:61:0x0189, B:63:0x0196, B:65:0x01a0, B:66:0x01a4, B:67:0x01a8, B:68:0x01ea, B:70:0x0206, B:72:0x020c, B:74:0x0212, B:78:0x021b, B:80:0x0221), top: B:85:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x021b A[Catch: Exception -> 0x0244, TryCatch #0 {Exception -> 0x0244, blocks: (B:3:0x0009, B:5:0x003b, B:8:0x0044, B:11:0x0059, B:13:0x0067, B:16:0x0072, B:18:0x0078, B:21:0x0083, B:24:0x008c, B:27:0x0099, B:30:0x00a6, B:33:0x00b4, B:37:0x00c2, B:40:0x00d7, B:42:0x00ef, B:48:0x00fc, B:49:0x010d, B:51:0x0115, B:55:0x0127, B:57:0x0177, B:59:0x0181, B:60:0x0185, B:61:0x0189, B:63:0x0196, B:65:0x01a0, B:66:0x01a4, B:67:0x01a8, B:68:0x01ea, B:70:0x0206, B:72:0x020c, B:74:0x0212, B:78:0x021b, B:80:0x0221), top: B:85:0x0009 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int a(Map<String, String> map) {
        String a2;
        boolean z;
        boolean z2;
        int i;
        com.alipay.security.mobile.module.http.v2.a b2;
        Context context;
        NetworkInfo networkInfo;
        ConnectivityManager connectivityManager;
        String str;
        try {
            com.alipay.apmobilesecuritysdk.c.a.a(this.f315a, com.alipay.security.mobile.module.a.a.a(map, "tid", ""), com.alipay.security.mobile.module.a.a.a(map, "utdid", ""), a(this.f315a));
            a2 = com.alipay.security.mobile.module.a.a.a(map, "appName", "");
            b();
            b(this.f315a);
            a(this.f315a, a2);
            i.a();
            z = false;
        } catch (Exception e) {
            com.alipay.apmobilesecuritysdk.c.a.a(e);
        }
        if (!a() && !com.alipay.apmobilesecuritysdk.common.a.a(this.f315a)) {
            e.a();
            if (!(!com.alipay.security.mobile.module.a.a.a(e.b(this.f315a, map), i.c()))) {
                String a3 = com.alipay.security.mobile.module.a.a.a(map, "tid", "");
                String a4 = com.alipay.security.mobile.module.a.a.a(map, "utdid", "");
                if (com.alipay.security.mobile.module.a.a.b(a3)) {
                    if (!com.alipay.security.mobile.module.a.a.a(a3, i.d())) {
                    }
                }
                if (com.alipay.security.mobile.module.a.a.b(a4)) {
                    if (!com.alipay.security.mobile.module.a.a.a(a4, i.e())) {
                    }
                }
                if (i.a(this.f315a, a2)) {
                    if (!com.alipay.security.mobile.module.a.a.a(a(this.f315a, a2))) {
                        if (com.alipay.security.mobile.module.a.a.a(b(this.f315a))) {
                        }
                        z2 = false;
                        Context context2 = this.f315a;
                        com.alipay.security.mobile.module.b.b.a();
                        h.b(context2, String.valueOf(com.alipay.security.mobile.module.b.b.n()));
                        if (z2) {
                            new com.alipay.apmobilesecuritysdk.c.b();
                            UmidSdkWrapper.startUmidTaskSync(this.f315a, com.alipay.apmobilesecuritysdk.b.a.a().b());
                            c b3 = b(map);
                            int a5 = b3 != null ? b3.a() : 2;
                            if (a5 != 1) {
                                if (a5 != 3) {
                                    if (b3 != null) {
                                        str = "Server error, result:" + b3.f450b;
                                    } else {
                                        str = "Server error, returned null";
                                    }
                                    com.alipay.apmobilesecuritysdk.c.a.a(str);
                                    if (com.alipay.security.mobile.module.a.a.a(a(this.f315a, a2))) {
                                        i = 4;
                                    }
                                } else {
                                    i = 1;
                                }
                                this.c = i;
                                b2 = com.alipay.security.mobile.module.http.d.b(this.f315a, this.f316b.c());
                                context = this.f315a;
                                networkInfo = null;
                                connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                                if (connectivityManager != null) {
                                    networkInfo = connectivityManager.getActiveNetworkInfo();
                                }
                                if (networkInfo != null && networkInfo.isConnected() && networkInfo.getType() == 1) {
                                    z = true;
                                }
                                if (z && h.c(context)) {
                                    new com.alipay.security.mobile.module.d.b(context.getFilesDir().getAbsolutePath() + "/log/ap", b2).a();
                                }
                                return this.c;
                            }
                            h.a(this.f315a, b3.b());
                            h.d(this.f315a, b3.c());
                            h.e(this.f315a, b3.l);
                            h.a(this.f315a, b3.m);
                            h.f(this.f315a, b3.n);
                            h.g(this.f315a, b3.p);
                            i.c(e.b(this.f315a, map));
                            i.a(a2, b3.i);
                            i.b(b3.h);
                            i.d(b3.o);
                            String a6 = com.alipay.security.mobile.module.a.a.a(map, "tid", "");
                            if (!com.alipay.security.mobile.module.a.a.b(a6) || com.alipay.security.mobile.module.a.a.a(a6, i.d())) {
                                a6 = i.d();
                            } else {
                                i.e(a6);
                            }
                            i.e(a6);
                            String a7 = com.alipay.security.mobile.module.a.a.a(map, "utdid", "");
                            if (!com.alipay.security.mobile.module.a.a.b(a7) || com.alipay.security.mobile.module.a.a.a(a7, i.e())) {
                                a7 = i.e();
                            } else {
                                i.f(a7);
                            }
                            i.f(a7);
                            i.a();
                            com.alipay.apmobilesecuritysdk.e.d.a(this.f315a, i.g());
                            com.alipay.apmobilesecuritysdk.e.d.a();
                            com.alipay.apmobilesecuritysdk.e.a.a(this.f315a, new b(i.b(), i.c(), i.f()));
                            com.alipay.apmobilesecuritysdk.e.a.a();
                            g.a(this.f315a, a2, i.a(a2));
                            g.a();
                            h.a(this.f315a, a2, System.currentTimeMillis());
                        }
                        i = 0;
                        this.c = i;
                        b2 = com.alipay.security.mobile.module.http.d.b(this.f315a, this.f316b.c());
                        context = this.f315a;
                        networkInfo = null;
                        connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                        if (connectivityManager != null) {
                        }
                        if (networkInfo != null) {
                            z = true;
                        }
                        if (z) {
                            new com.alipay.security.mobile.module.d.b(context.getFilesDir().getAbsolutePath() + "/log/ap", b2).a();
                        }
                        return this.c;
                    }
                }
            }
            z2 = true;
            Context context22 = this.f315a;
            com.alipay.security.mobile.module.b.b.a();
            h.b(context22, String.valueOf(com.alipay.security.mobile.module.b.b.n()));
            if (z2) {
            }
            i = 0;
            this.c = i;
            b2 = com.alipay.security.mobile.module.http.d.b(this.f315a, this.f316b.c());
            context = this.f315a;
            networkInfo = null;
            connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager != null) {
            }
            if (networkInfo != null) {
            }
            if (z) {
            }
            return this.c;
        }
        if (!com.alipay.security.mobile.module.a.a.a(a(this.f315a, a2))) {
            if (com.alipay.security.mobile.module.a.a.a(b(this.f315a))) {
            }
            z2 = false;
            Context context222 = this.f315a;
            com.alipay.security.mobile.module.b.b.a();
            h.b(context222, String.valueOf(com.alipay.security.mobile.module.b.b.n()));
            if (z2) {
            }
            i = 0;
            this.c = i;
            b2 = com.alipay.security.mobile.module.http.d.b(this.f315a, this.f316b.c());
            context = this.f315a;
            networkInfo = null;
            connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager != null) {
            }
            if (networkInfo != null) {
            }
            if (z) {
            }
            return this.c;
        }
        z2 = true;
        Context context2222 = this.f315a;
        com.alipay.security.mobile.module.b.b.a();
        h.b(context2222, String.valueOf(com.alipay.security.mobile.module.b.b.n()));
        if (z2) {
        }
        i = 0;
        this.c = i;
        b2 = com.alipay.security.mobile.module.http.d.b(this.f315a, this.f316b.c());
        context = this.f315a;
        networkInfo = null;
        connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager != null) {
        }
        if (networkInfo != null) {
        }
        if (z) {
        }
        return this.c;
    }
}
