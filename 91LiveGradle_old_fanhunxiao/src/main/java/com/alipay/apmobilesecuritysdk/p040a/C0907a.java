package com.alipay.apmobilesecuritysdk.p040a;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Environment;
import com.alipay.apmobilesecuritysdk.common.C0911a;
import com.alipay.apmobilesecuritysdk.otherid.UmidSdkWrapper;
import com.alipay.apmobilesecuritysdk.p041b.C0908a;
import com.alipay.apmobilesecuritysdk.p042c.C0909a;
import com.alipay.apmobilesecuritysdk.p042c.C0910b;
import com.alipay.apmobilesecuritysdk.p043d.C0916e;
import com.alipay.apmobilesecuritysdk.p044e.C0917a;
import com.alipay.apmobilesecuritysdk.p044e.C0918b;
import com.alipay.apmobilesecuritysdk.p044e.C0919c;
import com.alipay.apmobilesecuritysdk.p044e.C0920d;
import com.alipay.apmobilesecuritysdk.p044e.C0923g;
import com.alipay.apmobilesecuritysdk.p044e.C0924h;
import com.alipay.apmobilesecuritysdk.p044e.C0925i;
import com.alipay.security.mobile.module.http.C1049d;
import com.alipay.security.mobile.module.http.model.C1052c;
import com.alipay.security.mobile.module.http.model.C1053d;
import com.alipay.security.mobile.module.http.p051v2.AbstractC1054a;
import com.alipay.security.mobile.module.p046a.C1027a;
import com.alipay.security.mobile.module.p048b.C1033b;
import com.alipay.security.mobile.module.p050d.C1043b;
import com.eclipsesource.p057v8.Platform;
import com.slzhibo.library.utils.ConstantUtils;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Map;

/* renamed from: com.alipay.apmobilesecuritysdk.a.a */
public final class C0907a {

    /* renamed from: a */
    private Context f855a;

    /* renamed from: b */
    private C0908a f856b = C0908a.m947a();

    /* renamed from: c */
    private int f857c = 4;

    public C0907a(Context context) {
        this.f855a = context;
    }

    /* renamed from: a */
    public static String m940a(Context context) {
        String b = m944b(context);
        return C1027a.m1466a(b) ? C0924h.m1009f(context) : b;
    }

    /* renamed from: a */
    public static String m941a(Context context, String str) {
        try {
            m945b();
            String a = C0925i.m1013a(str);
            if (!C1027a.m1466a(a)) {
                return a;
            }
            String a2 = C0923g.m992a(context, str);
            C0925i.m1017a(str, a2);
            return !C1027a.m1466a(a2) ? a2 : "";
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: a */
    private static boolean m942a() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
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
    private C1052c m943b(Map<String, String> map) {
        String str;
        C0918b b;
        C0918b c;
        String str2 = "";
        try {
            Context context = this.f855a;
            C1053d dVar = new C1053d();
            String a = C1027a.m1465a(map, "appName", str2);
            String a2 = C1027a.m1465a(map, "sessionId", str2);
            String a3 = C1027a.m1465a(map, "rpcVersion", str2);
            String a4 = m941a(context, a);
            String securityToken = UmidSdkWrapper.getSecurityToken(context);
            String d = C0924h.m1005d(context);
            if (C1027a.m1469b(a2)) {
                dVar.f1170c = a2;
            } else {
                dVar.f1170c = a4;
            }
            dVar.f1171d = securityToken;
            dVar.f1172e = d;
            dVar.f1168a = Platform.ANDROID;
            C0919c c2 = C0920d.m980c(context);
            if (c2 != null) {
                str = c2.f865a;
                String str3 = c2.f867c;
            } else {
                str = str2;
            }
            if (C1027a.m1466a(str) && (c = C0917a.m973c(context)) != null) {
                str = c.f862a;
                String str4 = c.f864c;
            }
            C0919c b2 = C0920d.m978b();
            if (b2 != null) {
                str2 = b2.f865a;
                String str5 = b2.f867c;
            }
            if (C1027a.m1466a(str2) && (b = C0917a.m971b()) != null) {
                str2 = b.f862a;
                String str6 = b.f864c;
            }
            dVar.f1174j = a3;
            if (C1027a.m1466a(str)) {
                dVar.f1169b = str2;
            } else {
                dVar.f1169b = str;
            }
            dVar.f1173f = C0916e.m963a(context, map);
            return C1049d.m1575b(this.f855a, this.f856b.mo12592c()).mo12810a(dVar);
        } catch (Throwable th) {
            th.printStackTrace();
            C0909a.m953a(th);
            return null;
        }
    }

    /* renamed from: b */
    private static String m944b(Context context) {
        try {
            String b = C0925i.m1019b();
            if (!C1027a.m1466a(b)) {
                return b;
            }
            C0919c b2 = C0920d.m979b(context);
            if (b2 != null) {
                C0925i.m1016a(b2);
                String str = b2.f865a;
                if (C1027a.m1469b(str)) {
                    return str;
                }
            }
            C0918b b3 = C0917a.m972b(context);
            if (b3 == null) {
                return "";
            }
            C0925i.m1015a(b3);
            String str2 = b3.f862a;
            return C1027a.m1469b(str2) ? str2 : "";
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: b */
    private static void m945b() {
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

    /* JADX WARNING: Removed duplicated region for block: B:39:0x00d7 A[Catch:{ Exception -> 0x0244 }] */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x0206 A[Catch:{ Exception -> 0x0244 }] */
    /* renamed from: a */
    public final int mo12589a(Map<String, String> map) {
        boolean z;
        int i;
        Context context;
        ConnectivityManager connectivityManager;
        String str;
        try {
            C0909a.m951a(this.f855a, C1027a.m1465a(map, "tid", ""), C1027a.m1465a(map, "utdid", ""), m940a(this.f855a));
            String a = C1027a.m1465a(map, "appName", "");
            m945b();
            m944b(this.f855a);
            m941a(this.f855a, a);
            C0925i.m1014a();
            boolean z2 = false;
            if (!m942a()) {
                if (!C0911a.m955a(this.f855a)) {
                    C0916e.m964a();
                    if (!(!C1027a.m1467a(C0916e.m965b(this.f855a, map), C0925i.m1021c()))) {
                        String a2 = C1027a.m1465a(map, "tid", "");
                        String a3 = C1027a.m1465a(map, "utdid", "");
                        if (!C1027a.m1469b(a2) || C1027a.m1467a(a2, C0925i.m1023d())) {
                            if (!C1027a.m1469b(a3) || C1027a.m1467a(a3, C0925i.m1025e())) {
                                if (C0925i.m1018a(this.f855a, a)) {
                                    if (!C1027a.m1466a(m941a(this.f855a, a))) {
                                        if (C1027a.m1466a(m944b(this.f855a))) {
                                        }
                                        z = false;
                                        Context context2 = this.f855a;
                                        C1033b.m1486a();
                                        C0924h.m1002b(context2, String.valueOf(C1033b.m1512n()));
                                        if (z) {
                                            new C0910b();
                                            UmidSdkWrapper.startUmidTaskSync(this.f855a, C0908a.m947a().mo12591b());
                                            C1052c b = m943b(map);
                                            int a4 = b != null ? b.mo12807a() : 2;
                                            if (a4 != 1) {
                                                if (a4 != 3) {
                                                    if (b != null) {
                                                        str = "Server error, result:" + b.f1158b;
                                                    } else {
                                                        str = "Server error, returned null";
                                                    }
                                                    C0909a.m952a(str);
                                                    if (C1027a.m1466a(m941a(this.f855a, a))) {
                                                        i = 4;
                                                    }
                                                } else {
                                                    i = 1;
                                                }
                                                this.f857c = i;
                                                AbstractC1054a b2 = C1049d.m1575b(this.f855a, this.f856b.mo12592c());
                                                context = this.f855a;
                                                NetworkInfo networkInfo = null;
                                                connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                                                if (connectivityManager != null) {
                                                    networkInfo = connectivityManager.getActiveNetworkInfo();
                                                }
                                                if (networkInfo != null && networkInfo.isConnected() && networkInfo.getType() == 1) {
                                                    z2 = true;
                                                }
                                                if (z2 && C0924h.m1004c(context)) {
                                                    new C1043b(context.getFilesDir().getAbsolutePath() + "/log/ap", b2).mo12802a();
                                                }
                                                return this.f857c;
                                            }
                                            C0924h.m1000a(this.f855a, b.mo12808b());
                                            C0924h.m1006d(this.f855a, b.mo12809c());
                                            C0924h.m1008e(this.f855a, b.f1163l);
                                            C0924h.m997a(this.f855a, b.f1164m);
                                            C0924h.m1010f(this.f855a, b.f1165n);
                                            C0924h.m1011g(this.f855a, b.f1167p);
                                            C0925i.m1022c(C0916e.m965b(this.f855a, map));
                                            C0925i.m1017a(a, b.f1160i);
                                            C0925i.m1020b(b.f1159h);
                                            C0925i.m1024d(b.f1166o);
                                            String a5 = C1027a.m1465a(map, "tid", "");
                                            if (!C1027a.m1469b(a5) || C1027a.m1467a(a5, C0925i.m1023d())) {
                                                a5 = C0925i.m1023d();
                                            } else {
                                                C0925i.m1026e(a5);
                                            }
                                            C0925i.m1026e(a5);
                                            String a6 = C1027a.m1465a(map, "utdid", "");
                                            if (!C1027a.m1469b(a6) || C1027a.m1467a(a6, C0925i.m1025e())) {
                                                a6 = C0925i.m1025e();
                                            } else {
                                                C0925i.m1028f(a6);
                                            }
                                            C0925i.m1028f(a6);
                                            C0925i.m1014a();
                                            C0920d.m977a(this.f855a, C0925i.m1029g());
                                            C0920d.m975a();
                                            C0917a.m970a(this.f855a, new C0918b(C0925i.m1019b(), C0925i.m1021c(), C0925i.m1027f()));
                                            C0917a.m968a();
                                            C0923g.m995a(this.f855a, a, C0925i.m1013a(a));
                                            C0923g.m993a();
                                            C0924h.m998a(this.f855a, a, System.currentTimeMillis());
                                        }
                                        i = 0;
                                        this.f857c = i;
                                        AbstractC1054a b22 = C1049d.m1575b(this.f855a, this.f856b.mo12592c());
                                        context = this.f855a;
                                        NetworkInfo networkInfo2 = null;
                                        connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                                        if (connectivityManager != null) {
                                        }
                                        z2 = true;
                                        new C1043b(context.getFilesDir().getAbsolutePath() + "/log/ap", b22).mo12802a();
                                        return this.f857c;
                                    }
                                }
                            }
                        }
                    }
                    z = true;
                    Context context22 = this.f855a;
                    C1033b.m1486a();
                    C0924h.m1002b(context22, String.valueOf(C1033b.m1512n()));
                    if (z) {
                    }
                    i = 0;
                    this.f857c = i;
                    AbstractC1054a b222 = C1049d.m1575b(this.f855a, this.f856b.mo12592c());
                    context = this.f855a;
                    NetworkInfo networkInfo22 = null;
                    connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                    if (connectivityManager != null) {
                    }
                    z2 = true;
                    new C1043b(context.getFilesDir().getAbsolutePath() + "/log/ap", b222).mo12802a();
                    return this.f857c;
                }
            }
            if (!C1027a.m1466a(m941a(this.f855a, a))) {
                if (C1027a.m1466a(m944b(this.f855a))) {
                }
                z = false;
                Context context222 = this.f855a;
                C1033b.m1486a();
                C0924h.m1002b(context222, String.valueOf(C1033b.m1512n()));
                if (z) {
                }
                i = 0;
                this.f857c = i;
                AbstractC1054a b2222 = C1049d.m1575b(this.f855a, this.f856b.mo12592c());
                context = this.f855a;
                NetworkInfo networkInfo222 = null;
                connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                if (connectivityManager != null) {
                }
                z2 = true;
                new C1043b(context.getFilesDir().getAbsolutePath() + "/log/ap", b2222).mo12802a();
                return this.f857c;
            }
            z = true;
            Context context2222 = this.f855a;
            C1033b.m1486a();
            C0924h.m1002b(context2222, String.valueOf(C1033b.m1512n()));
            if (z) {
            }
            i = 0;
            this.f857c = i;
            AbstractC1054a b22222 = C1049d.m1575b(this.f855a, this.f856b.mo12592c());
            context = this.f855a;
            NetworkInfo networkInfo2222 = null;
            connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager != null) {
            }
            z2 = true;
            new C1043b(context.getFilesDir().getAbsolutePath() + "/log/ap", b22222).mo12802a();
        } catch (Exception e) {
            C0909a.m953a(e);
        }
        return this.f857c;
    }
}
