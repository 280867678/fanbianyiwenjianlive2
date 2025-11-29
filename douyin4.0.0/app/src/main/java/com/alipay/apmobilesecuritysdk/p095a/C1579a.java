package com.alipay.apmobilesecuritysdk.p095a;

import android.content.Context;
import android.os.Environment;
import com.alipay.apmobilesecuritysdk.otherid.UmidSdkWrapper;
import com.alipay.apmobilesecuritysdk.p096b.C1580a;
import com.alipay.apmobilesecuritysdk.p097c.C1581a;
import com.alipay.apmobilesecuritysdk.p098d.C1588e;
import com.alipay.apmobilesecuritysdk.p099e.C1589a;
import com.alipay.apmobilesecuritysdk.p099e.C1590b;
import com.alipay.apmobilesecuritysdk.p099e.C1591c;
import com.alipay.apmobilesecuritysdk.p099e.C1592d;
import com.alipay.apmobilesecuritysdk.p099e.C1595g;
import com.alipay.apmobilesecuritysdk.p099e.C1596h;
import com.alipay.apmobilesecuritysdk.p099e.C1597i;
import com.alipay.p101b.p102a.p103a.p104a.C1603a;
import com.alipay.p101b.p102a.p103a.p109e.C1632d;
import com.alipay.p101b.p102a.p103a.p109e.p111b.C1627c;
import com.alipay.p101b.p102a.p103a.p109e.p111b.C1628d;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Map;

/* renamed from: com.alipay.apmobilesecuritysdk.a.a */
/* loaded from: classes.dex */
public final class C1579a {

    /* renamed from: a */
    private Context f10993a;

    /* renamed from: b */
    private C1580a f10994b = C1580a.m33053a();

    /* renamed from: c */
    private int f10995c = 4;

    public C1579a(Context context) {
        this.f10993a = context;
    }

    /* renamed from: a */
    public static String m33059a(Context context) {
        String b = m33055b(context);
        return C1603a.m32958a(b) ? C1596h.m32991f(context) : b;
    }

    /* renamed from: a */
    public static String m33058a(Context context, String str) {
        try {
            m33056b();
            String a = C1597i.m32983a(str);
            if (!C1603a.m32958a(a)) {
                return a;
            }
            String a2 = C1595g.m33006a(context, str);
            C1597i.m32982a(str, a2);
            return !C1603a.m32958a(a2) ? a2 : "";
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: a */
    private static boolean m33060a() {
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

    /* renamed from: b */
    private C1627c m33054b(Map<String, String> map) {
        C1590b b;
        C1590b c;
        try {
            Context context = this.f10993a;
            C1628d dVar = new C1628d();
            String a = C1603a.m32955a(map, "appName", "");
            String a2 = C1603a.m32955a(map, "sessionId", "");
            String a3 = C1603a.m32955a(map, "rpcVersion", "");
            String a4 = m33058a(context, a);
            String securityToken = UmidSdkWrapper.getSecurityToken(context);
            String d = C1596h.m32995d(context);
            if (C1603a.m32954b(a2)) {
                dVar.f11082c = a2;
            } else {
                dVar.f11082c = a4;
            }
            dVar.f11083d = securityToken;
            dVar.f11084e = d;
            dVar.f11080a = "android";
            String str = "";
            String str2 = "";
            String str3 = "";
            String str4 = "";
            C1591c c2 = C1592d.m33020c(context);
            if (c2 != null) {
                str2 = c2.f11003a;
                str3 = c2.f11005c;
            }
            if (C1603a.m32958a(str2) && (c = C1589a.m33027c(context)) != null) {
                str2 = c.f11000a;
                str3 = c.f11002c;
            }
            C1591c b2 = C1592d.m33022b();
            if (b2 != null) {
                str = b2.f11003a;
                str4 = b2.f11005c;
            }
            if (C1603a.m32958a(str) && (b = C1589a.m33029b()) != null) {
                str = b.f11000a;
                str4 = b.f11002c;
            }
            dVar.f11087h = str2;
            dVar.f11086g = str;
            dVar.f11089j = a3;
            if (C1603a.m32958a(str2)) {
                dVar.f11081b = str;
                dVar.f11088i = str4;
            } else {
                dVar.f11081b = str2;
                dVar.f11088i = str3;
            }
            dVar.f11085f = C1588e.m33037a(context, map);
            return C1632d.m32841b(this.f10993a, this.f10994b.m33050c()).mo32845a(dVar);
        } catch (Throwable th) {
            th.printStackTrace();
            C1581a.m33047a(th);
            return null;
        }
    }

    /* renamed from: b */
    private static String m33055b(Context context) {
        try {
            String b = C1597i.m32981b();
            if (!C1603a.m32958a(b)) {
                return b;
            }
            C1591c b2 = C1592d.m33021b(context);
            if (b2 != null) {
                C1597i.m32984a(b2);
                String str = b2.f11003a;
                if (C1603a.m32954b(str)) {
                    return str;
                }
            }
            C1590b b3 = C1589a.m33028b(context);
            if (b3 == null) {
                return "";
            }
            C1597i.m32985a(b3);
            String str2 = b3.f11000a;
            return C1603a.m32954b(str2) ? str2 : "";
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: b */
    private static void m33056b() {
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

    /* JADX WARN: Removed duplicated region for block: B:39:0x00e0 A[Catch: Exception -> 0x0251, TryCatch #0 {Exception -> 0x0251, blocks: (B:2:0x0000, B:4:0x003b, B:7:0x0045, B:10:0x005a, B:12:0x0070, B:15:0x007b, B:17:0x0081, B:20:0x008c, B:23:0x0095, B:26:0x00a2, B:29:0x00af, B:32:0x00bd, B:36:0x00cb, B:39:0x00e0, B:41:0x00f8, B:47:0x0105, B:48:0x0115, B:50:0x011c, B:54:0x012e, B:56:0x0182, B:58:0x018c, B:59:0x0190, B:60:0x0194, B:62:0x01a5, B:64:0x01af, B:65:0x01b3, B:66:0x01b7, B:67:0x01f9, B:69:0x0214, B:71:0x021a, B:73:0x0220, B:77:0x0229, B:79:0x022f), top: B:84:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0214 A[Catch: Exception -> 0x0251, TryCatch #0 {Exception -> 0x0251, blocks: (B:2:0x0000, B:4:0x003b, B:7:0x0045, B:10:0x005a, B:12:0x0070, B:15:0x007b, B:17:0x0081, B:20:0x008c, B:23:0x0095, B:26:0x00a2, B:29:0x00af, B:32:0x00bd, B:36:0x00cb, B:39:0x00e0, B:41:0x00f8, B:47:0x0105, B:48:0x0115, B:50:0x011c, B:54:0x012e, B:56:0x0182, B:58:0x018c, B:59:0x0190, B:60:0x0194, B:62:0x01a5, B:64:0x01af, B:65:0x01b3, B:66:0x01b7, B:67:0x01f9, B:69:0x0214, B:71:0x021a, B:73:0x0220, B:77:0x0229, B:79:0x022f), top: B:84:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x021a A[Catch: Exception -> 0x0251, TryCatch #0 {Exception -> 0x0251, blocks: (B:2:0x0000, B:4:0x003b, B:7:0x0045, B:10:0x005a, B:12:0x0070, B:15:0x007b, B:17:0x0081, B:20:0x008c, B:23:0x0095, B:26:0x00a2, B:29:0x00af, B:32:0x00bd, B:36:0x00cb, B:39:0x00e0, B:41:0x00f8, B:47:0x0105, B:48:0x0115, B:50:0x011c, B:54:0x012e, B:56:0x0182, B:58:0x018c, B:59:0x0190, B:60:0x0194, B:62:0x01a5, B:64:0x01af, B:65:0x01b3, B:66:0x01b7, B:67:0x01f9, B:69:0x0214, B:71:0x021a, B:73:0x0220, B:77:0x0229, B:79:0x022f), top: B:84:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0229 A[Catch: Exception -> 0x0251, TryCatch #0 {Exception -> 0x0251, blocks: (B:2:0x0000, B:4:0x003b, B:7:0x0045, B:10:0x005a, B:12:0x0070, B:15:0x007b, B:17:0x0081, B:20:0x008c, B:23:0x0095, B:26:0x00a2, B:29:0x00af, B:32:0x00bd, B:36:0x00cb, B:39:0x00e0, B:41:0x00f8, B:47:0x0105, B:48:0x0115, B:50:0x011c, B:54:0x012e, B:56:0x0182, B:58:0x018c, B:59:0x0190, B:60:0x0194, B:62:0x01a5, B:64:0x01af, B:65:0x01b3, B:66:0x01b7, B:67:0x01f9, B:69:0x0214, B:71:0x021a, B:73:0x0220, B:77:0x0229, B:79:0x022f), top: B:84:0x0000 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int m33057a(java.util.Map<java.lang.String, java.lang.String> r8) {
        /*
            Method dump skipped, instructions count: 600
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.apmobilesecuritysdk.p095a.C1579a.m33057a(java.util.Map):int");
    }
}
