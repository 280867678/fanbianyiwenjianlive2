package cn.jiguang.p094b;

import android.content.Context;
import android.os.Bundle;
import cn.jiguang.p097bc.C1037c;
import cn.jiguang.p099be.C1054b;
import cn.jiguang.p103bi.C1099b;
import cn.jiguang.p116f.C1180a;
import cn.jiguang.p116f.C1190h;
import cn.jpush.android.api.JThirdPlatFormInterface;
import cn.jpush.android.local.JPushConstants;
import com.autonavi.amap.mapcore.tools.GLMapStaticValue;
import org.json.JSONObject;

/* renamed from: cn.jiguang.b.a */
/* loaded from: classes.dex */
public class C1002a {

    /* renamed from: a */
    private static long f5506a;

    /* renamed from: b */
    private static long f5507b;

    /* renamed from: a */
    private static JSONObject m20541a(int i, String str, JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put(JThirdPlatFormInterface.KEY_CODE, i);
            if (str != null) {
                jSONObject2.put("msg", str);
            }
            if (jSONObject != null) {
                jSONObject2.put("extra", jSONObject);
            }
        } catch (Throwable unused) {
        }
        return jSONObject2;
    }

    /* renamed from: a */
    public static void m20540a(Context context) {
        Context applicationContext = context.getApplicationContext();
        if ("".equals(C1099b.m19994a().m19980b(JPushConstants.SDK_TYPE, ""))) {
            C1037c.m20344c("JAnylysis", "periodTask not jpush sdk");
        } else {
            C1003b.m20529a(applicationContext);
        }
    }

    /* renamed from: a */
    public static void m20539a(Context context, int i) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", i);
        } catch (Throwable unused) {
        }
        m20537a(context, 2021, "Start the APP", jSONObject);
    }

    /* renamed from: a */
    private static void m20538a(Context context, int i, String str) {
        m20537a(context, i, str, null);
    }

    /* renamed from: a */
    private static void m20537a(Context context, int i, String str, JSONObject jSONObject) {
        m20535a(context, m20541a(i, str, jSONObject));
    }

    /* renamed from: a */
    public static void m20536a(Context context, Bundle bundle, Object obj) {
        JSONObject a;
        try {
            if ("".equals(C1099b.m19994a().m19980b(JPushConstants.SDK_TYPE, ""))) {
                C1037c.m20344c("JAnylysis", "save not jpush sdk");
                return;
            }
            Context applicationContext = context.getApplicationContext();
            int i = bundle.getInt(JThirdPlatFormInterface.KEY_CODE);
            String string = bundle.getString("msg");
            if (obj == null) {
                a = m20541a(i, string, (JSONObject) null);
            } else if (obj instanceof JSONObject) {
                a = m20541a(i, string, (JSONObject) obj);
            } else {
                return;
            }
            m20535a(applicationContext, a);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    private static void m20535a(Context context, JSONObject jSONObject) {
        JSONObject b = m20533b(context, jSONObject);
        C1037c.m20344c("JAnylysis", "may save json:" + jSONObject);
        C1005c.m20518a(context, b);
    }

    /* renamed from: b */
    private static JSONObject m20533b(Context context, JSONObject jSONObject) {
        try {
            m20532c(context);
            boolean z = false;
            boolean z2 = 1 == C1190h.m19405a(context);
            String b = C1190h.m19401b(context);
            int d = C1190h.m19399d(context);
            long currentTimeMillis = (System.currentTimeMillis() - f5506a) / 1000;
            boolean z3 = C1054b.f5641a;
            if (f5507b != 0 && System.currentTimeMillis() - f5507b <= 500) {
                z = true;
            }
            long currentTimeMillis2 = System.currentTimeMillis();
            jSONObject.put("type", "analysis_info");
            jSONObject.put("is_wifi", z2);
            jSONObject.put("oporater", b);
            jSONObject.put("net_type", d);
            jSONObject.put("keep_time", currentTimeMillis);
            jSONObject.put("background", z3);
            jSONObject.put("is_first", z);
            jSONObject.put("itime", currentTimeMillis2);
        } catch (Throwable th) {
            C1037c.m20341d("JAnylysis", "getContainer", th);
        }
        return jSONObject;
    }

    /* renamed from: b */
    public static boolean m20534b(Context context) {
        return C1005c.m20511b(context, true);
    }

    /* renamed from: c */
    public static synchronized void m20532c(Context context) {
        synchronized (C1002a.class) {
            if (0 == f5506a) {
                if (context.getPackageName().equals(C1180a.m19505a(context))) {
                    f5506a = System.currentTimeMillis();
                    C1003b.m20529a(context);
                    if (m20534b(context)) {
                        f5507b = System.currentTimeMillis();
                        C1005c.m20517a(context, false);
                        m20538a(context, (int) GLMapStaticValue.MAP_PARAMETERNAME_CLEAR_INDOORBUILDING_LAST, "The APP activation");
                    }
                    m20539a(context, 1);
                }
            }
        }
    }

    /* renamed from: d */
    public static void m20531d(Context context) {
        m20538a(context, 2023, "Exit the APP");
    }
}
