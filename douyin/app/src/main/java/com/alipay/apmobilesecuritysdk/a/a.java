package com.alipay.apmobilesecuritysdk.a;

import android.content.Context;
import android.os.Environment;
import c.a.c.a.a.a.b;
import c.a.c.a.a.e.f.c;
import c.a.c.a.a.e.f.d;
import com.alipay.apmobilesecuritysdk.d.e;
import com.alipay.apmobilesecuritysdk.e.g;
import com.alipay.apmobilesecuritysdk.e.h;
import com.alipay.apmobilesecuritysdk.e.i;
import com.alipay.apmobilesecuritysdk.otherid.UmidSdkWrapper;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Map;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private Context f3088a;

    /* renamed from: b  reason: collision with root package name */
    private com.alipay.apmobilesecuritysdk.b.a f3089b = com.alipay.apmobilesecuritysdk.b.a.a();

    /* renamed from: c  reason: collision with root package name */
    private int f3090c = 4;

    public a(Context context) {
        this.f3088a = context;
    }

    public static String a(Context context) {
        String b2 = b(context);
        return b.a(b2) ? h.f(context) : b2;
    }

    public static String a(Context context, String str) {
        try {
            b();
            String a2 = i.a(str);
            if (!b.a(a2)) {
                return a2;
            }
            String a3 = g.a(context, str);
            i.a(str, a3);
            return !b.a(a3) ? a3 : "";
        } catch (Throwable unused) {
            return "";
        }
    }

    private static boolean a() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String[] strArr = {"2017-01-27 2017-01-28", "2017-11-10 2017-11-11", "2017-12-11 2017-12-12"};
        int random = ((int) (Math.random() * 24.0d * 60.0d * 60.0d)) * 1;
        for (int i = 0; i < 3; i++) {
            try {
                String[] split = strArr[i].split(" ");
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

    private c b(Map<String, String> map) {
        String str;
        String str2;
        String str3;
        com.alipay.apmobilesecuritysdk.e.b b2;
        com.alipay.apmobilesecuritysdk.e.b c2;
        String str4 = "";
        try {
            Context context = this.f3088a;
            d dVar = new d();
            String a2 = b.a(map, "appName", str4);
            String a3 = b.a(map, "sessionId", str4);
            String a4 = b.a(map, "rpcVersion", str4);
            String a5 = a(context, a2);
            String securityToken = UmidSdkWrapper.getSecurityToken(context);
            String d2 = h.d(context);
            if (b.b(a3)) {
                dVar.f2676c = a3;
            } else {
                dVar.f2676c = a5;
            }
            dVar.f2677d = securityToken;
            dVar.e = d2;
            dVar.f2674a = "android";
            com.alipay.apmobilesecuritysdk.e.c c3 = com.alipay.apmobilesecuritysdk.e.d.c(context);
            if (c3 != null) {
                str = c3.f3098a;
                str2 = c3.f3100c;
            } else {
                str2 = str4;
                str = str2;
            }
            if (b.a(str) && (c2 = com.alipay.apmobilesecuritysdk.e.a.c(context)) != null) {
                str = c2.f3095a;
                str2 = c2.f3097c;
            }
            com.alipay.apmobilesecuritysdk.e.c b3 = com.alipay.apmobilesecuritysdk.e.d.b();
            if (b3 != null) {
                str4 = b3.f3098a;
                str3 = b3.f3100c;
            } else {
                str3 = str4;
            }
            if (b.a(str4) && (b2 = com.alipay.apmobilesecuritysdk.e.a.b()) != null) {
                str4 = b2.f3095a;
                str3 = b2.f3097c;
            }
            dVar.h = str;
            dVar.g = str4;
            dVar.j = a4;
            if (b.a(str)) {
                dVar.f2675b = str4;
                dVar.i = str3;
            } else {
                dVar.f2675b = str;
                dVar.i = str2;
            }
            dVar.f = e.a(context, map);
            return c.a.c.a.a.e.e.b(this.f3088a, this.f3089b.c()).a(dVar);
        } catch (Throwable th) {
            th.printStackTrace();
            com.alipay.apmobilesecuritysdk.c.a.a(th);
            return null;
        }
    }

    private static String b(Context context) {
        try {
            String b2 = i.b();
            if (!b.a(b2)) {
                return b2;
            }
            com.alipay.apmobilesecuritysdk.e.c b3 = com.alipay.apmobilesecuritysdk.e.d.b(context);
            if (b3 != null) {
                i.a(b3);
                String str = b3.f3098a;
                if (b.b(str)) {
                    return str;
                }
            }
            com.alipay.apmobilesecuritysdk.e.b b4 = com.alipay.apmobilesecuritysdk.e.a.b(context);
            if (b4 == null) {
                return "";
            }
            i.a(b4);
            String str2 = b4.f3095a;
            return b.b(str2) ? str2 : "";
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

    /* JADX WARN: Removed duplicated region for block: B:40:0x00d3 A[Catch: Exception -> 0x023c, TryCatch #0 {Exception -> 0x023c, blocks: (B:3:0x0006, B:5:0x0037, B:8:0x0040, B:11:0x0055, B:13:0x0063, B:16:0x006e, B:18:0x0074, B:21:0x007f, B:24:0x0088, B:27:0x0095, B:30:0x00a2, B:33:0x00b0, B:37:0x00be, B:40:0x00d3, B:42:0x00eb, B:48:0x00f8, B:49:0x0108, B:51:0x010f, B:55:0x0121, B:57:0x0171, B:59:0x017b, B:60:0x017f, B:61:0x0183, B:63:0x0190, B:65:0x019a, B:66:0x019e, B:67:0x01a2, B:68:0x01e4, B:70:0x01ff, B:72:0x0205, B:74:0x020b, B:78:0x0214, B:80:0x021a), top: B:85:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01ff A[Catch: Exception -> 0x023c, TryCatch #0 {Exception -> 0x023c, blocks: (B:3:0x0006, B:5:0x0037, B:8:0x0040, B:11:0x0055, B:13:0x0063, B:16:0x006e, B:18:0x0074, B:21:0x007f, B:24:0x0088, B:27:0x0095, B:30:0x00a2, B:33:0x00b0, B:37:0x00be, B:40:0x00d3, B:42:0x00eb, B:48:0x00f8, B:49:0x0108, B:51:0x010f, B:55:0x0121, B:57:0x0171, B:59:0x017b, B:60:0x017f, B:61:0x0183, B:63:0x0190, B:65:0x019a, B:66:0x019e, B:67:0x01a2, B:68:0x01e4, B:70:0x01ff, B:72:0x0205, B:74:0x020b, B:78:0x0214, B:80:0x021a), top: B:85:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0205 A[Catch: Exception -> 0x023c, TryCatch #0 {Exception -> 0x023c, blocks: (B:3:0x0006, B:5:0x0037, B:8:0x0040, B:11:0x0055, B:13:0x0063, B:16:0x006e, B:18:0x0074, B:21:0x007f, B:24:0x0088, B:27:0x0095, B:30:0x00a2, B:33:0x00b0, B:37:0x00be, B:40:0x00d3, B:42:0x00eb, B:48:0x00f8, B:49:0x0108, B:51:0x010f, B:55:0x0121, B:57:0x0171, B:59:0x017b, B:60:0x017f, B:61:0x0183, B:63:0x0190, B:65:0x019a, B:66:0x019e, B:67:0x01a2, B:68:0x01e4, B:70:0x01ff, B:72:0x0205, B:74:0x020b, B:78:0x0214, B:80:0x021a), top: B:85:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0214 A[Catch: Exception -> 0x023c, TryCatch #0 {Exception -> 0x023c, blocks: (B:3:0x0006, B:5:0x0037, B:8:0x0040, B:11:0x0055, B:13:0x0063, B:16:0x006e, B:18:0x0074, B:21:0x007f, B:24:0x0088, B:27:0x0095, B:30:0x00a2, B:33:0x00b0, B:37:0x00be, B:40:0x00d3, B:42:0x00eb, B:48:0x00f8, B:49:0x0108, B:51:0x010f, B:55:0x0121, B:57:0x0171, B:59:0x017b, B:60:0x017f, B:61:0x0183, B:63:0x0190, B:65:0x019a, B:66:0x019e, B:67:0x01a2, B:68:0x01e4, B:70:0x01ff, B:72:0x0205, B:74:0x020b, B:78:0x0214, B:80:0x021a), top: B:85:0x0006 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int a(java.util.Map<java.lang.String, java.lang.String> r10) {
        /*
            Method dump skipped, instructions count: 579
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.apmobilesecuritysdk.a.a.a(java.util.Map):int");
    }
}
