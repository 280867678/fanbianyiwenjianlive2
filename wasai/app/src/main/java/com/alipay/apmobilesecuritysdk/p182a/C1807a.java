package com.alipay.apmobilesecuritysdk.p182a;

import android.content.Context;
import android.os.Environment;
import com.alipay.apmobilesecuritysdk.otherid.UmidSdkWrapper;
import com.alipay.apmobilesecuritysdk.p183b.C1808a;
import com.alipay.apmobilesecuritysdk.p184c.C1809a;
import com.alipay.apmobilesecuritysdk.p185d.C1816e;
import com.alipay.apmobilesecuritysdk.p186e.C1817a;
import com.alipay.apmobilesecuritysdk.p186e.C1818b;
import com.alipay.apmobilesecuritysdk.p186e.C1819c;
import com.alipay.apmobilesecuritysdk.p186e.C1820d;
import com.alipay.apmobilesecuritysdk.p186e.C1823g;
import com.alipay.apmobilesecuritysdk.p186e.C1824h;
import com.alipay.apmobilesecuritysdk.p186e.C1825i;
import com.alipay.p188b.p189a.p190a.p191a.C1831a;
import com.alipay.p188b.p189a.p190a.p196e.C1859d;
import com.alipay.p188b.p189a.p190a.p196e.p197a.C1853c;
import com.alipay.p188b.p189a.p190a.p196e.p197a.C1854d;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Map;

/* renamed from: com.alipay.apmobilesecuritysdk.a.a */
/* loaded from: classes.dex */
public final class C1807a {

    /* renamed from: a */
    private Context f8057a;

    /* renamed from: b */
    private C1808a f8058b = C1808a.m16724a();

    /* renamed from: c */
    private int f8059c = 4;

    public C1807a(Context context) {
        this.f8057a = context;
    }

    /* renamed from: a */
    public static String m16730a(Context context) {
        String b = m16726b(context);
        return C1831a.m16621a(b) ? C1824h.m16654f(context) : b;
    }

    /* renamed from: a */
    public static String m16729a(Context context, String str) {
        try {
            m16727b();
            String a = C1825i.m16646a(str);
            if (!C1831a.m16621a(a)) {
                return a;
            }
            String a2 = C1823g.m16669a(context, str);
            C1825i.m16645a(str, a2);
            return !C1831a.m16621a(a2) ? a2 : "";
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: a */
    private static boolean m16731a() {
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
    private static String m16726b(Context context) {
        try {
            String b = C1825i.m16644b();
            if (!C1831a.m16621a(b)) {
                return b;
            }
            C1819c b2 = C1820d.m16684b(context);
            if (b2 != null) {
                C1825i.m16647a(b2);
                String a = b2.m16694a();
                if (C1831a.m16617b(a)) {
                    return a;
                }
            }
            C1818b b3 = C1817a.m16699b(context);
            if (b3 == null) {
                return "";
            }
            C1825i.m16648a(b3);
            String a2 = b3.m16697a();
            return C1831a.m16617b(a2) ? a2 : "";
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: b */
    private static void m16727b() {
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

    /* JADX WARN: Removed duplicated region for block: B:38:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e0 A[Catch: Exception -> 0x0277, TryCatch #0 {Exception -> 0x0277, blocks: (B:2:0x0000, B:4:0x003b, B:7:0x0045, B:10:0x005a, B:12:0x0070, B:15:0x007b, B:17:0x0081, B:20:0x008c, B:23:0x0095, B:26:0x00a2, B:29:0x00af, B:32:0x00bd, B:36:0x00cb, B:39:0x00e0, B:41:0x00fa, B:43:0x00fe, B:46:0x0108, B:52:0x0119, B:53:0x0129, B:55:0x0130, B:59:0x0142, B:62:0x0158, B:63:0x015a, B:65:0x019f, B:67:0x01a9, B:68:0x01ad, B:69:0x01b1, B:71:0x01c2, B:73:0x01cc, B:74:0x01d0, B:75:0x01d4, B:77:0x0215, B:79:0x0230, B:81:0x0236, B:83:0x023c, B:87:0x0245, B:89:0x024b), top: B:94:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0230 A[Catch: Exception -> 0x0277, TryCatch #0 {Exception -> 0x0277, blocks: (B:2:0x0000, B:4:0x003b, B:7:0x0045, B:10:0x005a, B:12:0x0070, B:15:0x007b, B:17:0x0081, B:20:0x008c, B:23:0x0095, B:26:0x00a2, B:29:0x00af, B:32:0x00bd, B:36:0x00cb, B:39:0x00e0, B:41:0x00fa, B:43:0x00fe, B:46:0x0108, B:52:0x0119, B:53:0x0129, B:55:0x0130, B:59:0x0142, B:62:0x0158, B:63:0x015a, B:65:0x019f, B:67:0x01a9, B:68:0x01ad, B:69:0x01b1, B:71:0x01c2, B:73:0x01cc, B:74:0x01d0, B:75:0x01d4, B:77:0x0215, B:79:0x0230, B:81:0x0236, B:83:0x023c, B:87:0x0245, B:89:0x024b), top: B:94:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0236 A[Catch: Exception -> 0x0277, TryCatch #0 {Exception -> 0x0277, blocks: (B:2:0x0000, B:4:0x003b, B:7:0x0045, B:10:0x005a, B:12:0x0070, B:15:0x007b, B:17:0x0081, B:20:0x008c, B:23:0x0095, B:26:0x00a2, B:29:0x00af, B:32:0x00bd, B:36:0x00cb, B:39:0x00e0, B:41:0x00fa, B:43:0x00fe, B:46:0x0108, B:52:0x0119, B:53:0x0129, B:55:0x0130, B:59:0x0142, B:62:0x0158, B:63:0x015a, B:65:0x019f, B:67:0x01a9, B:68:0x01ad, B:69:0x01b1, B:71:0x01c2, B:73:0x01cc, B:74:0x01d0, B:75:0x01d4, B:77:0x0215, B:79:0x0230, B:81:0x0236, B:83:0x023c, B:87:0x0245, B:89:0x024b), top: B:94:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0245 A[Catch: Exception -> 0x0277, TryCatch #0 {Exception -> 0x0277, blocks: (B:2:0x0000, B:4:0x003b, B:7:0x0045, B:10:0x005a, B:12:0x0070, B:15:0x007b, B:17:0x0081, B:20:0x008c, B:23:0x0095, B:26:0x00a2, B:29:0x00af, B:32:0x00bd, B:36:0x00cb, B:39:0x00e0, B:41:0x00fa, B:43:0x00fe, B:46:0x0108, B:52:0x0119, B:53:0x0129, B:55:0x0130, B:59:0x0142, B:62:0x0158, B:63:0x015a, B:65:0x019f, B:67:0x01a9, B:68:0x01ad, B:69:0x01b1, B:71:0x01c2, B:73:0x01cc, B:74:0x01d0, B:75:0x01d4, B:77:0x0215, B:79:0x0230, B:81:0x0236, B:83:0x023c, B:87:0x0245, B:89:0x024b), top: B:94:0x0000 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int m16728a(java.util.Map<java.lang.String, java.lang.String> r9) {
        /*
            Method dump skipped, instructions count: 638
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.apmobilesecuritysdk.p182a.C1807a.m16728a(java.util.Map):int");
    }

    /* renamed from: b */
    private C1853c m16725b(Map<String, String> map) {
        C1818b b;
        C1818b c;
        try {
            Context context = this.f8057a;
            C1854d dVar = new C1854d();
            String a = C1831a.m16618a(map, "appName", "");
            String a2 = C1831a.m16618a(map, "sessionId", "");
            String a3 = C1831a.m16618a(map, "rpcVersion", "");
            String a4 = m16729a(context, a);
            String securityToken = UmidSdkWrapper.getSecurityToken(context);
            String d = C1824h.m16658d(context);
            if (C1831a.m16617b(a2)) {
                dVar.f8134c = a2;
            } else {
                dVar.f8134c = a4;
            }
            dVar.f8135d = securityToken;
            dVar.f8136e = d;
            dVar.f8132a = "android";
            String str = "";
            String str2 = "";
            String str3 = "";
            String str4 = "";
            C1819c c2 = C1820d.m16683c(context);
            if (c2 != null) {
                str2 = c2.m16694a();
                str3 = c2.m16692c();
            }
            if (C1831a.m16621a(str2) && (c = C1817a.m16698c(context)) != null) {
                str2 = c.m16697a();
                str3 = c.m16695c();
            }
            C1819c b2 = C1820d.m16685b();
            if (b2 != null) {
                str = b2.m16694a();
                str4 = b2.m16692c();
            }
            if (C1831a.m16621a(str) && (b = C1817a.m16700b()) != null) {
                str = b.m16697a();
                str4 = b.m16695c();
            }
            dVar.f8139h = str2;
            dVar.f8138g = str;
            dVar.f8141j = a3;
            if (C1831a.m16621a(str2)) {
                dVar.f8133b = str;
                dVar.f8140i = str4;
            } else {
                dVar.f8133b = str2;
                dVar.f8140i = str3;
            }
            dVar.f8137f = C1816e.m16708a(context, map);
            return C1859d.m16506a(this.f8057a, this.f8058b.m16721c()).mo16508a(dVar);
        } catch (Throwable th) {
            C1809a.m16718a(th);
            return null;
        }
    }
}
