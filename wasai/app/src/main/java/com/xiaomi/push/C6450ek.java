package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import com.autonavi.amap.mapcore.tools.GLMapStaticValue;
import com.p416ut.device.AidConstants;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.p449b.p450a.C6190a;
import com.xiaomi.p449b.p450a.C6192b;
import com.xiaomi.p449b.p450a.C6193c;
import com.xiaomi.p449b.p451b.C6196a;
import com.xiaomi.push.service.C6665aq;
import com.xiaomi.push.service.C6699bm;
import com.xiaomi.push.service.C6700bn;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.xiaomi.push.ek */
/* loaded from: classes2.dex */
public class C6450ek {

    /* renamed from: a */
    private static AbstractC6451a f24432a;

    /* renamed from: a */
    private static Map<String, EnumC6554hp> f24433a;

    /* renamed from: com.xiaomi.push.ek$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6451a {
        void uploader(Context context, C6548hj hjVar);
    }

    /* renamed from: a */
    public static int m2053a(int i) {
        if (i > 0) {
            return i + AidConstants.EVENT_REQUEST_STARTED;
        }
        return -1;
    }

    /* renamed from: a */
    public static int m2041a(Enum r1) {
        if (r1 != null) {
            if (r1 instanceof EnumC6544hf) {
                return r1.ordinal() + 1001;
            }
            if (r1 instanceof EnumC6554hp) {
                return r1.ordinal() + 2001;
            }
            if (r1 instanceof EnumC6463ev) {
                return r1.ordinal() + GLMapStaticValue.AM_PARAMETERNAME_PROCESS_REALCITY;
            }
        }
        return -1;
    }

    /* renamed from: a */
    public static C6190a m2051a(Context context) {
        boolean a = C6665aq.m676a(context).m677a(EnumC6549hk.PerfUploadSwitch.m1596a(), false);
        boolean a2 = C6665aq.m676a(context).m677a(EnumC6549hk.EventUploadNewSwitch.m1596a(), false);
        int a3 = C6665aq.m676a(context).m679a(EnumC6549hk.PerfUploadFrequency.m1596a(), 86400);
        return C6190a.m3159a().m3144b(a2).m3146b(C6665aq.m676a(context).m679a(EnumC6549hk.EventUploadFrequency.m1596a(), 86400)).m3141c(a).m3143c(a3).m3150a(context);
    }

    /* renamed from: a */
    public static C6192b m2044a(Context context, String str, String str2, int i, long j, String str3) {
        C6192b a = m2040a(str);
        a.f23758a = str2;
        a.f23759b = i;
        a.f23760c = j;
        a.f23761d = str3;
        return a;
    }

    /* renamed from: a */
    public static C6192b m2040a(String str) {
        C6192b bVar = new C6192b();
        bVar.f23769e = AidConstants.EVENT_REQUEST_STARTED;
        bVar.f23771g = 1001;
        bVar.f23770f = str;
        return bVar;
    }

    /* renamed from: a */
    public static C6193c m2054a() {
        C6193c cVar = new C6193c();
        cVar.f23769e = AidConstants.EVENT_REQUEST_STARTED;
        cVar.f23771g = AidConstants.EVENT_REQUEST_STARTED;
        cVar.f23770f = "P100000";
        return cVar;
    }

    /* renamed from: a */
    public static C6193c m2048a(Context context, int i, long j, long j2) {
        C6193c a = m2054a();
        a.f23762a = i;
        a.f23763b = j;
        a.f23764c = j2;
        return a;
    }

    /* renamed from: a */
    public static C6548hj m2045a(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        C6548hj hjVar = new C6548hj();
        hjVar.m1608d("category_client_report_data");
        hjVar.m1624a("push_sdk_channel");
        hjVar.m1627a(1L);
        hjVar.m1616b(str);
        hjVar.m1621a(true);
        hjVar.m1617b(System.currentTimeMillis());
        hjVar.m1601g(context.getPackageName());
        hjVar.m1605e("com.xiaomi.xmsf");
        hjVar.m1603f(C6699bm.m569a());
        hjVar.m1612c("quality_support");
        return hjVar;
    }

    /* renamed from: a */
    public static EnumC6554hp m2039a(String str) {
        EnumC6554hp[] values;
        if (f24433a == null) {
            synchronized (EnumC6554hp.class) {
                if (f24433a == null) {
                    f24433a = new HashMap();
                    for (EnumC6554hp hpVar : EnumC6554hp.values()) {
                        f24433a.put(hpVar.f25135a.toLowerCase(), hpVar);
                    }
                }
            }
        }
        EnumC6554hp hpVar2 = f24433a.get(str.toLowerCase());
        return hpVar2 != null ? hpVar2 : EnumC6554hp.Invalid;
    }

    /* renamed from: a */
    public static String m2052a(int i) {
        return i == 1000 ? "E100000" : i == 3000 ? "E100002" : i == 2000 ? "E100001" : i == 6000 ? "E100003" : "";
    }

    /* renamed from: a */
    public static void m2050a(Context context) {
        C6196a.m3131a(context, m2051a(context));
    }

    /* renamed from: a */
    public static void m2047a(Context context, C6190a aVar) {
        C6196a.m3130a(context, aVar, new C6448ei(context), new C6449ej(context));
    }

    /* renamed from: a */
    private static void m2046a(Context context, C6548hj hjVar) {
        if (m2049a(context.getApplicationContext())) {
            C6700bn.m562a(context.getApplicationContext(), hjVar);
            return;
        }
        AbstractC6451a aVar = f24432a;
        if (aVar != null) {
            aVar.uploader(context, hjVar);
        }
    }

    /* renamed from: a */
    public static void m2043a(Context context, List<String> list) {
        if (list != null) {
            try {
                for (String str : list) {
                    C6548hj a = m2045a(context, str);
                    if (!C6699bm.m567a(a, false)) {
                        m2046a(context, a);
                    }
                }
            } catch (Throwable th) {
                AbstractC6188c.m3163d(th.getMessage());
            }
        }
    }

    /* renamed from: a */
    public static void m2042a(AbstractC6451a aVar) {
        f24432a = aVar;
    }

    /* renamed from: a */
    public static boolean m2049a(Context context) {
        return context != null && !TextUtils.isEmpty(context.getPackageName()) && "com.xiaomi.xmsf".equals(context.getPackageName());
    }
}
