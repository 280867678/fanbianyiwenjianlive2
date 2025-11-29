package com.alipay.apmobilesecuritysdk.p088a;

import android.content.Context;
import android.os.Environment;
import com.alipay.apmobilesecuritysdk.otherid.UmidSdkWrapper;
import com.alipay.apmobilesecuritysdk.p089b.C1368a;
import com.alipay.apmobilesecuritysdk.p090c.C1369a;
import com.alipay.apmobilesecuritysdk.p091d.C1376e;
import com.alipay.apmobilesecuritysdk.p092e.C1377a;
import com.alipay.apmobilesecuritysdk.p092e.C1378b;
import com.alipay.apmobilesecuritysdk.p092e.C1379c;
import com.alipay.apmobilesecuritysdk.p092e.C1380d;
import com.alipay.apmobilesecuritysdk.p092e.C1383g;
import com.alipay.apmobilesecuritysdk.p092e.C1384h;
import com.alipay.apmobilesecuritysdk.p092e.C1385i;
import com.alipay.p094b.p095a.p096a.p097a.C1391a;
import com.alipay.p094b.p095a.p096a.p102e.C1420d;
import com.alipay.p094b.p095a.p096a.p102e.p104b.C1415c;
import com.alipay.p094b.p095a.p096a.p102e.p104b.C1416d;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Map;

/* renamed from: com.alipay.apmobilesecuritysdk.a.a */
/* loaded from: classes.dex */
public final class C1367a {

    /* renamed from: a */
    private Context f9463a;

    /* renamed from: b */
    private C1368a f9464b = C1368a.m29209a();

    /* renamed from: c */
    private int f9465c = 4;

    public C1367a(Context context) {
        this.f9463a = context;
    }

    /* renamed from: a */
    public static String m29215a(Context context) {
        String b = m29211b(context);
        return C1391a.m29114a(b) ? C1384h.m29147f(context) : b;
    }

    /* renamed from: a */
    public static String m29214a(Context context, String str) {
        try {
            m29212b();
            String a = C1385i.m29139a(str);
            if (!C1391a.m29114a(a)) {
                return a;
            }
            String a2 = C1383g.m29162a(context, str);
            C1385i.m29138a(str, a2);
            return !C1391a.m29114a(a2) ? a2 : "";
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: a */
    private static boolean m29216a() {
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
    private C1415c m29210b(Map<String, String> map) {
        C1378b b;
        C1378b c;
        try {
            Context context = this.f9463a;
            C1416d dVar = new C1416d();
            String a = C1391a.m29111a(map, "appName", "");
            String a2 = C1391a.m29111a(map, "sessionId", "");
            String a3 = C1391a.m29111a(map, "rpcVersion", "");
            String a4 = m29214a(context, a);
            String securityToken = UmidSdkWrapper.getSecurityToken(context);
            String d = C1384h.m29151d(context);
            if (C1391a.m29110b(a2)) {
                dVar.f9552c = a2;
            } else {
                dVar.f9552c = a4;
            }
            dVar.f9553d = securityToken;
            dVar.f9554e = d;
            dVar.f9550a = "android";
            String str = "";
            String str2 = "";
            String str3 = "";
            String str4 = "";
            C1379c c2 = C1380d.m29176c(context);
            if (c2 != null) {
                str2 = c2.f9473a;
                str3 = c2.f9475c;
            }
            if (C1391a.m29114a(str2) && (c = C1377a.m29183c(context)) != null) {
                str2 = c.f9470a;
                str3 = c.f9472c;
            }
            C1379c b2 = C1380d.m29178b();
            if (b2 != null) {
                str = b2.f9473a;
                str4 = b2.f9475c;
            }
            if (C1391a.m29114a(str) && (b = C1377a.m29185b()) != null) {
                str = b.f9470a;
                str4 = b.f9472c;
            }
            dVar.f9557h = str2;
            dVar.f9556g = str;
            dVar.f9559j = a3;
            if (C1391a.m29114a(str2)) {
                dVar.f9551b = str;
                dVar.f9558i = str4;
            } else {
                dVar.f9551b = str2;
                dVar.f9558i = str3;
            }
            dVar.f9555f = C1376e.m29193a(context, map);
            return C1420d.m28997b(this.f9463a, this.f9464b.m29206c()).mo29001a(dVar);
        } catch (Throwable th) {
            th.printStackTrace();
            C1369a.m29203a(th);
            return null;
        }
    }

    /* renamed from: b */
    private static String m29211b(Context context) {
        try {
            String b = C1385i.m29137b();
            if (!C1391a.m29114a(b)) {
                return b;
            }
            C1379c b2 = C1380d.m29177b(context);
            if (b2 != null) {
                C1385i.m29140a(b2);
                String str = b2.f9473a;
                if (C1391a.m29110b(str)) {
                    return str;
                }
            }
            C1378b b3 = C1377a.m29184b(context);
            if (b3 == null) {
                return "";
            }
            C1385i.m29141a(b3);
            String str2 = b3.f9470a;
            return C1391a.m29110b(str2) ? str2 : "";
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: b */
    private static void m29212b() {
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
    public final int m29213a(java.util.Map<java.lang.String, java.lang.String> r8) {
        /*
            Method dump skipped, instructions count: 600
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.apmobilesecuritysdk.p088a.C1367a.m29213a(java.util.Map):int");
    }
}
