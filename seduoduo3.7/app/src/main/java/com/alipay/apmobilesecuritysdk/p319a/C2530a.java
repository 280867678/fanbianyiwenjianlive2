package com.alipay.apmobilesecuritysdk.p319a;

import android.content.Context;
import android.os.Environment;
import com.alipay.apmobilesecuritysdk.otherid.UmidSdkWrapper;
import com.alipay.apmobilesecuritysdk.p320b.C2531a;
import com.alipay.apmobilesecuritysdk.p321c.C2532a;
import com.alipay.apmobilesecuritysdk.p322d.C2539e;
import com.alipay.apmobilesecuritysdk.p323e.C2540a;
import com.alipay.apmobilesecuritysdk.p323e.C2541b;
import com.alipay.apmobilesecuritysdk.p323e.C2542c;
import com.alipay.apmobilesecuritysdk.p323e.C2543d;
import com.alipay.apmobilesecuritysdk.p323e.C2546g;
import com.alipay.apmobilesecuritysdk.p323e.C2547h;
import com.alipay.apmobilesecuritysdk.p323e.C2548i;
import com.alipay.security.mobile.module.http.C2677d;
import com.alipay.security.mobile.module.http.model.C2680c;
import com.alipay.security.mobile.module.http.model.C2681d;
import com.alipay.security.mobile.module.p325a.C2654a;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Map;

/* renamed from: com.alipay.apmobilesecuritysdk.a.a */
/* loaded from: classes.dex */
public final class C2530a {

    /* renamed from: a */
    public Context f8706a;

    /* renamed from: b */
    public C2531a f8707b = C2531a.m35816a();

    /* renamed from: c */
    public int f8708c = 4;

    public C2530a(Context context) {
        this.f8706a = context;
    }

    /* renamed from: a */
    public static String m35822a(Context context) {
        String b = m35818b(context);
        return C2654a.m35321a(b) ? C2547h.m35754f(context) : b;
    }

    /* renamed from: a */
    public static String m35821a(Context context, String str) {
        try {
            m35819b();
            String a = C2548i.m35746a(str);
            if (!C2654a.m35321a(a)) {
                return a;
            }
            String a2 = C2546g.m35769a(context, str);
            C2548i.m35745a(str, a2);
            return !C2654a.m35321a(a2) ? a2 : "";
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: a */
    public static boolean m35823a() {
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

    /* renamed from: b */
    private C2680c m35817b(Map<String, String> map) {
        String str;
        String str2;
        String str3;
        C2541b b;
        C2541b c;
        String str4 = "";
        try {
            Context context = this.f8706a;
            C2681d dVar = new C2681d();
            String a = C2654a.m35318a(map, "appName", str4);
            String a2 = C2654a.m35318a(map, "sessionId", str4);
            String a3 = C2654a.m35318a(map, "rpcVersion", str4);
            String a4 = m35821a(context, a);
            String securityToken = UmidSdkWrapper.getSecurityToken(context);
            String d = C2547h.m35758d(context);
            if (C2654a.m35317b(a2)) {
                dVar.f9072c = a2;
            } else {
                dVar.f9072c = a4;
            }
            dVar.f9073d = securityToken;
            dVar.f9074e = d;
            dVar.f9070a = "android";
            C2542c c2 = C2543d.m35783c(context);
            if (c2 != null) {
                str = c2.f8716a;
                str2 = c2.f8718c;
            } else {
                str2 = str4;
                str = str2;
            }
            if (C2654a.m35321a(str) && (c = C2540a.m35790c(context)) != null) {
                str = c.f8713a;
                str2 = c.f8715c;
            }
            C2542c b2 = C2543d.m35785b();
            if (b2 != null) {
                str4 = b2.f8716a;
                str3 = b2.f8718c;
            } else {
                str3 = str4;
            }
            if (C2654a.m35321a(str4) && (b = C2540a.m35792b()) != null) {
                str4 = b.f8713a;
                str3 = b.f8715c;
            }
            dVar.f9077h = str;
            dVar.f9076g = str4;
            dVar.f9079j = a3;
            if (C2654a.m35321a(str)) {
                dVar.f9071b = str4;
                dVar.f9078i = str3;
            } else {
                dVar.f9071b = str;
                dVar.f9078i = str2;
            }
            dVar.f9075f = C2539e.m35800a(context, map);
            return C2677d.m35212b(this.f8706a, this.f8707b.m35813c()).mo35205a(dVar);
        } catch (Throwable th) {
            th.printStackTrace();
            C2532a.m35810a(th);
            return null;
        }
    }

    /* renamed from: b */
    public static String m35818b(Context context) {
        try {
            String b = C2548i.m35744b();
            if (!C2654a.m35321a(b)) {
                return b;
            }
            C2542c b2 = C2543d.m35784b(context);
            if (b2 != null) {
                C2548i.m35747a(b2);
                String str = b2.f8716a;
                if (C2654a.m35317b(str)) {
                    return str;
                }
            }
            C2541b b3 = C2540a.m35791b(context);
            if (b3 == null) {
                return "";
            }
            C2548i.m35748a(b3);
            String str2 = b3.f8713a;
            return C2654a.m35317b(str2) ? str2 : "";
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: b */
    public static void m35819b() {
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
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int m35820a(java.util.Map<java.lang.String, java.lang.String> r10) {
        /*
            Method dump skipped, instructions count: 579
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.apmobilesecuritysdk.p319a.C2530a.m35820a(java.util.Map):int");
    }
}
