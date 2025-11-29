package com.alipay.apmobilesecuritysdk.p011a;

import android.content.Context;
import android.os.Environment;
import com.alipay.apmobilesecuritysdk.otherid.UmidSdkWrapper;
import com.alipay.apmobilesecuritysdk.p012b.C0954a;
import com.alipay.apmobilesecuritysdk.p013c.C0955a;
import com.alipay.apmobilesecuritysdk.p014d.C0962e;
import com.alipay.apmobilesecuritysdk.p015e.C0963a;
import com.alipay.apmobilesecuritysdk.p015e.C0964b;
import com.alipay.apmobilesecuritysdk.p015e.C0965c;
import com.alipay.apmobilesecuritysdk.p015e.C0966d;
import com.alipay.apmobilesecuritysdk.p015e.C0969g;
import com.alipay.apmobilesecuritysdk.p015e.C0970h;
import com.alipay.apmobilesecuritysdk.p015e.C0971i;
import com.alipay.security.mobile.module.http.C1104d;
import com.alipay.security.mobile.module.http.model.C1107c;
import com.alipay.security.mobile.module.http.model.C1108d;
import com.alipay.security.mobile.module.p017a.C1081a;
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
    private C0954a f189b = C0954a.m2532a();

    /* renamed from: c */
    private int f190c = 4;

    public C0953a(Context context) {
        this.f188a = context;
    }

    /* renamed from: a */
    public static String m2538a(Context context) {
        String b = m2534b(context);
        return C1081a.m2018a(b) ? C0970h.m2470f(context) : b;
    }

    /* renamed from: a */
    public static String m2537a(Context context, String str) {
        try {
            m2535b();
            String a = C0971i.m2462a(str);
            if (!C1081a.m2018a(a)) {
                return a;
            }
            String a2 = C0969g.m2485a(context, str);
            C0971i.m2461a(str, a2);
            return !C1081a.m2018a(a2) ? a2 : "";
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: a */
    private static boolean m2539a() {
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

    /* renamed from: b */
    private C1107c m2533b(Map<String, String> map) {
        String str;
        String str2;
        String str3;
        C0964b b;
        C0964b c;
        String str4 = "";
        try {
            Context context = this.f188a;
            C1108d dVar = new C1108d();
            String a = C1081a.m2015a(map, "appName", str4);
            String a2 = C1081a.m2015a(map, "sessionId", str4);
            String a3 = C1081a.m2015a(map, "rpcVersion", str4);
            String a4 = m2537a(context, a);
            String securityToken = UmidSdkWrapper.getSecurityToken(context);
            String d = C0970h.m2474d(context);
            if (C1081a.m2014b(a2)) {
                dVar.f792c = a2;
            } else {
                dVar.f792c = a4;
            }
            dVar.f793d = securityToken;
            dVar.f794e = d;
            dVar.f790a = Platform.ANDROID;
            C0965c c2 = C0966d.m2499c(context);
            if (c2 != null) {
                str = c2.f198a;
                str2 = c2.f200c;
            } else {
                str2 = str4;
                str = str2;
            }
            if (C1081a.m2018a(str) && (c = C0963a.m2506c(context)) != null) {
                str = c.f195a;
                str2 = c.f197c;
            }
            C0965c b2 = C0966d.m2501b();
            if (b2 != null) {
                str4 = b2.f198a;
                str3 = b2.f200c;
            } else {
                str3 = str4;
            }
            if (C1081a.m2018a(str4) && (b = C0963a.m2508b()) != null) {
                str4 = b.f195a;
                str3 = b.f197c;
            }
            dVar.f797h = str;
            dVar.f796g = str4;
            dVar.f799j = a3;
            if (C1081a.m2018a(str)) {
                dVar.f791b = str4;
                dVar.f798i = str3;
            } else {
                dVar.f791b = str;
                dVar.f798i = str2;
            }
            dVar.f795f = C0962e.m2516a(context, map);
            return C1104d.m1909b(this.f188a, this.f189b.m2529c()).mo1902a(dVar);
        } catch (Throwable th) {
            th.printStackTrace();
            C0955a.m2526a(th);
            return null;
        }
    }

    /* renamed from: b */
    private static String m2534b(Context context) {
        try {
            String b = C0971i.m2460b();
            if (!C1081a.m2018a(b)) {
                return b;
            }
            C0965c b2 = C0966d.m2500b(context);
            if (b2 != null) {
                C0971i.m2463a(b2);
                String str = b2.f198a;
                if (C1081a.m2014b(str)) {
                    return str;
                }
            }
            C0964b b3 = C0963a.m2507b(context);
            if (b3 == null) {
                return "";
            }
            C0971i.m2464a(b3);
            String str2 = b3.f195a;
            return C1081a.m2014b(str2) ? str2 : "";
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: b */
    private static void m2535b() {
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
    public final int m2536a(java.util.Map<java.lang.String, java.lang.String> r10) {
        /*
            Method dump skipped, instructions count: 579
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.apmobilesecuritysdk.p011a.C0953a.m2536a(java.util.Map):int");
    }
}
