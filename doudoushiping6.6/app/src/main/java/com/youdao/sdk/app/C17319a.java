package com.youdao.sdk.app;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.alipay.sdk.p086g.C2773a;
import com.umeng.commonsdk.proguard.C16041ao;
import com.youdao.sdk.app.other.C17331b;
import com.youdao.sdk.app.other.C17352s;
import com.youdao.sdk.p449a.C17315g;
import com.youdao.sdk.p449a.C17316h;
import com.youdao.sdk.p449a.C17318i;
import com.youdao.sdk.ydtranslate.TranslateSdk;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import org.json.JSONObject;

/* renamed from: com.youdao.sdk.app.a */
/* loaded from: classes5.dex */
public class C17319a {

    /* renamed from: a */
    private static final String f55067a = "http://updateinfo.youdao.com";

    /* renamed from: b */
    private static final String f55068b = "/update?";

    /* renamed from: c */
    private static final String f55069c = "offline_auth";

    /* renamed from: d */
    private static final String f55070d = "offline_end_use_day";

    /* renamed from: e */
    private static final String f55071e = "good";

    /* renamed from: f */
    private static final String f55072f = "bad";

    /* renamed from: g */
    private static final String f55073g = "errorCode";

    /* renamed from: h */
    private static final String f55074h = "timestamp";

    /* renamed from: i */
    private static final int f55075i = 30;

    /* renamed from: a */
    public static void m18778a(Context context) {
        HashMap hashMap = new HashMap();
        String[] a = C17320b.m18768a(m18773b(context, ""));
        hashMap.put(C16041ao.f49863ap, a[0]);
        hashMap.put("et", a[1]);
        C17321c.m18763a("http://updateinfo.youdao.com/update?", hashMap, new C17331b(context), 10000);
    }

    /* renamed from: a */
    public static boolean m18779a() {
        if (C17329i.m18723d() == null) {
            return false;
        }
        if (C17324e.f55079d.equals(C17324e.f55077b)) {
            return m18770d(C17329i.m18723d());
        }
        if (C17324e.f55079d.equals(C17324e.f55078c)) {
            return TranslateSdk.offlineInitzhangyue(C17329i.m18723d());
        }
        if (C17324e.f55079d.equals(C17324e.f55076a)) {
            return TranslateSdk.offlineInit(C17329i.m18723d());
        }
        return false;
    }

    /* renamed from: b */
    private static boolean m18774b(Context context) {
        long j;
        String b = C17352s.m18652b(context, f55070d);
        if (TextUtils.isEmpty(b)) {
            j = m18771c(context);
        } else {
            j = Long.parseLong(b);
        }
        return j > new Date().getTime();
    }

    /* renamed from: c */
    private static long m18771c(Context context) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date());
        calendar.add(6, 30);
        long time = calendar.getTime().getTime();
        C17352s.m18651b(context, f55070d, time + "");
        return time;
    }

    /* renamed from: d */
    private static boolean m18770d(Context context) {
        String a = C17352s.m18653a(context, f55069c, f55071e);
        String b = C17320b.m18766b(a);
        if (!TextUtils.isEmpty(b) && b.length() >= 4) {
            b = b.substring(0, 4);
        }
        return (f55071e.equalsIgnoreCase(b) || f55071e.equalsIgnoreCase(a)) && m18774b(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m18772b(String str, Context context) {
        try {
            String b = C17320b.m18766b(str);
            if (!TextUtils.isEmpty(b)) {
                JSONObject jSONObject = new JSONObject(b);
                String string = jSONObject.getString(f55073g);
                long j = jSONObject.getLong("timestamp");
                boolean z = Math.abs(System.currentTimeMillis() - j) < 600000;
                if (!"0".equalsIgnoreCase(string) || !z) {
                    C17352s.m18651b(context, f55069c, C17320b.m18764c(f55072f + j));
                } else {
                    C17352s.m18651b(context, f55069c, C17320b.m18764c(f55071e + j));
                    m18771c(context);
                }
            }
        } catch (Exception e) {
            C17316h.m18782e("check auth exception:" + e.getMessage(), e);
            C17352s.m18651b(context, f55069c, C17320b.m18764c(f55071e + System.currentTimeMillis()));
        }
    }

    /* renamed from: a */
    private static Map<String, String> m18777a(Context context, String str) {
        String b = m18775b();
        C17315g gVar = new C17315g(context);
        gVar.mo18638g(b);
        Map<String, String> a = gVar.mo18650a();
        int nextInt = new Random().nextInt(1000);
        String sign = new TranslateSdk().sign(context, b, str, String.valueOf(nextInt));
        a.put("q", str);
        a.put("salt", String.valueOf(nextInt));
        a.put("signType", "v1");
        a.put("docType", "json");
        a.put("sign", sign);
        a.put("offline", "0");
        a.put("version", C17318i.f55063l);
        return a;
    }

    /* renamed from: b */
    private static String m18773b(Context context, String str) {
        Map<String, String> a = m18777a(context, str);
        StringBuilder sb = new StringBuilder("");
        for (Map.Entry<String, String> entry : a.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (!TextUtils.isEmpty(value)) {
                sb.append(key);
                sb.append("=");
                sb.append(Uri.encode(value));
                sb.append(C2773a.f5664b);
            }
        }
        return sb.toString();
    }

    /* renamed from: b */
    private static final String m18775b() {
        return C17329i.f55093a;
    }
}
