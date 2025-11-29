package com.alipay.apmobilesecuritysdk.p060a;

import android.content.Context;
import android.os.Environment;
import com.alipay.apmobilesecuritysdk.otherid.UmidSdkWrapper;
import com.alipay.apmobilesecuritysdk.p061b.C2665a;
import com.alipay.apmobilesecuritysdk.p062c.C2666a;
import com.alipay.apmobilesecuritysdk.p063d.C2673e;
import com.alipay.apmobilesecuritysdk.p064e.C2674a;
import com.alipay.apmobilesecuritysdk.p064e.C2675b;
import com.alipay.apmobilesecuritysdk.p064e.C2676c;
import com.alipay.apmobilesecuritysdk.p064e.C2677d;
import com.alipay.apmobilesecuritysdk.p064e.C2680g;
import com.alipay.apmobilesecuritysdk.p064e.C2681h;
import com.alipay.apmobilesecuritysdk.p064e.C2682i;
import com.alipay.p066b.p067a.p068a.p069a.C2688a;
import com.alipay.p066b.p067a.p068a.p074e.C2717d;
import com.alipay.p066b.p067a.p068a.p074e.p076b.C2712c;
import com.alipay.p066b.p067a.p068a.p074e.p076b.C2713d;
import com.tomatolive.library.utils.ConstantUtils;
import com.umeng.p412qq.handler.QQConstant;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Map;

/* renamed from: com.alipay.apmobilesecuritysdk.a.a */
/* loaded from: classes2.dex */
public final class C2664a {

    /* renamed from: a */
    private Context f5235a;

    /* renamed from: b */
    private C2665a f5236b = C2665a.m67099a();

    /* renamed from: c */
    private int f5237c = 4;

    public C2664a(Context context) {
        this.f5235a = context;
    }

    /* renamed from: a */
    public static String m67105a(Context context) {
        String b = m67101b(context);
        return C2688a.m67004a(b) ? C2681h.m67037f(context) : b;
    }

    /* renamed from: a */
    public static String m67104a(Context context, String str) {
        try {
            m67102b();
            String a = C2682i.m67029a(str);
            if (!C2688a.m67004a(a)) {
                return a;
            }
            String a2 = C2680g.m67052a(context, str);
            C2682i.m67028a(str, a2);
            return !C2688a.m67004a(a2) ? a2 : "";
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: a */
    private static boolean m67106a() {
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
    private C2712c m67100b(Map<String, String> map) {
        String str;
        String str2;
        String str3;
        C2675b b;
        C2675b c;
        String str4 = "";
        try {
            Context context = this.f5235a;
            C2713d dVar = new C2713d();
            String a = C2688a.m67001a(map, QQConstant.f50561i, str4);
            String a2 = C2688a.m67001a(map, "sessionId", str4);
            String a3 = C2688a.m67001a(map, "rpcVersion", str4);
            String a4 = m67104a(context, a);
            String securityToken = UmidSdkWrapper.getSecurityToken(context);
            String d = C2681h.m67041d(context);
            if (C2688a.m67000b(a2)) {
                dVar.f5324c = a2;
            } else {
                dVar.f5324c = a4;
            }
            dVar.f5325d = securityToken;
            dVar.f5326e = d;
            dVar.f5322a = "android";
            C2676c c2 = C2677d.m67066c(context);
            if (c2 != null) {
                str = c2.f5245a;
                str2 = c2.f5247c;
            } else {
                str2 = str4;
                str = str2;
            }
            if (C2688a.m67004a(str) && (c = C2674a.m67073c(context)) != null) {
                str = c.f5242a;
                str2 = c.f5244c;
            }
            C2676c b2 = C2677d.m67068b();
            if (b2 != null) {
                str4 = b2.f5245a;
                str3 = b2.f5247c;
            } else {
                str3 = str4;
            }
            if (C2688a.m67004a(str4) && (b = C2674a.m67075b()) != null) {
                str4 = b.f5242a;
                str3 = b.f5244c;
            }
            dVar.f5329h = str;
            dVar.f5328g = str4;
            dVar.f5331j = a3;
            if (C2688a.m67004a(str)) {
                dVar.f5323b = str4;
                dVar.f5330i = str3;
            } else {
                dVar.f5323b = str;
                dVar.f5330i = str2;
            }
            dVar.f5327f = C2673e.m67083a(context, map);
            return C2717d.m66887b(this.f5235a, this.f5236b.m67096c()).mo66891a(dVar);
        } catch (Throwable th) {
            th.printStackTrace();
            C2666a.m67093a(th);
            return null;
        }
    }

    /* renamed from: b */
    private static String m67101b(Context context) {
        try {
            String b = C2682i.m67027b();
            if (!C2688a.m67004a(b)) {
                return b;
            }
            C2676c b2 = C2677d.m67067b(context);
            if (b2 != null) {
                C2682i.m67030a(b2);
                String str = b2.f5245a;
                if (C2688a.m67000b(str)) {
                    return str;
                }
            }
            C2675b b3 = C2674a.m67074b(context);
            if (b3 == null) {
                return "";
            }
            C2682i.m67031a(b3);
            String str2 = b3.f5242a;
            return C2688a.m67000b(str2) ? str2 : "";
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: b */
    private static void m67102b() {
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
    public final int m67103a(java.util.Map<java.lang.String, java.lang.String> r10) {
        /*
            Method dump skipped, instructions count: 579
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.apmobilesecuritysdk.p060a.C2664a.m67103a(java.util.Map):int");
    }
}
