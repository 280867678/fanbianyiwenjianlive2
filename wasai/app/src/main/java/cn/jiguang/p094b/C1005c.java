package cn.jiguang.p094b;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import cn.jiguang.p097bc.C1037c;
import cn.jiguang.p110bp.AbstractRunnableC1142b;
import cn.jiguang.p110bp.C1146d;
import cn.jiguang.p113d.C1170a;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.autonavi.amap.mapcore.tools.GLMapStaticValue;
import com.p416ut.device.AidConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: cn.jiguang.b.c */
/* loaded from: classes.dex */
public class C1005c {

    /* renamed from: a */
    private static SharedPreferences f5513a;

    /* renamed from: b */
    private static List<Integer> f5514b = new ArrayList();

    /* renamed from: c */
    private static Map<Integer, JSONArray> f5515c = null;

    /* renamed from: d */
    private static C1007a f5516d = null;

    /* renamed from: cn.jiguang.b.c$a */
    /* loaded from: classes.dex */
    public static class C1007a {

        /* renamed from: a */
        public String f5518a = "";

        /* renamed from: b */
        public Map<Integer, C1008b> f5519b = new HashMap();

        /* renamed from: a */
        public void m20504a() {
            this.f5518a = "";
            this.f5519b.clear();
        }
    }

    /* renamed from: cn.jiguang.b.c$b */
    /* loaded from: classes.dex */
    public static class C1008b {

        /* renamed from: a */
        private int f5520a;

        /* renamed from: b */
        private boolean f5521b;

        /* renamed from: c */
        private int f5522c;

        /* renamed from: a */
        public void m20502a(int i) {
            this.f5520a = i;
        }

        /* renamed from: a */
        public void m20501a(boolean z) {
            this.f5521b = z;
        }

        /* renamed from: a */
        public boolean m20503a() {
            return this.f5521b;
        }

        /* renamed from: b */
        public int m20500b() {
            return this.f5522c;
        }

        /* renamed from: b */
        public void m20499b(int i) {
            this.f5522c = i;
        }

        public String toString() {
            return "ControlDataBody{ac=" + this.f5520a + ", sw=" + this.f5521b + ", ri=" + this.f5522c + '}';
        }
    }

    static {
        f5514b.add(2021);
        f5514b.add(Integer.valueOf((int) GLMapStaticValue.MAP_PARAMETERNAME_CLEAR_INDOORBUILDING_LAST));
        f5514b.add(2023);
        f5514b.add(2025);
        f5514b.add(2026);
        f5514b.add(2027);
        f5514b.add(2028);
        f5514b.add(2029);
    }

    /* renamed from: a */
    private static long m20522a(Context context, int i, long j) {
        SharedPreferences h = m20505h(context);
        return h.getLong("KEY_JSON_DATA_TIME_" + i, j);
    }

    /* renamed from: a */
    public static synchronized C1008b m20523a(Context context, int i) {
        C1008b bVar;
        synchronized (C1005c.class) {
            bVar = m20506g(context).f5519b.get(Integer.valueOf(i));
        }
        return bVar;
    }

    /* renamed from: a */
    private static String m20521a(Context context, int i, String str) {
        SharedPreferences h = m20505h(context);
        return h.getString(i + "", str);
    }

    /* renamed from: a */
    private static JSONArray m20515a(JSONObject jSONObject, int i, JSONArray jSONArray) {
        JSONObject optJSONObject;
        JSONObject optJSONObject2;
        if (2021 == i && (optJSONObject = jSONArray.optJSONObject(jSONArray.length() - 1)) != null && (optJSONObject2 = optJSONObject.optJSONObject("extra")) != null && 1 == optJSONObject2.optInt("type")) {
            if (jSONObject.optLong("itime", 0L) - optJSONObject.optLong("itime", 0L) < 500) {
                if (Build.VERSION.SDK_INT >= 19) {
                    jSONArray.remove(jSONArray.length() - 1);
                } else {
                    JSONArray jSONArray2 = new JSONArray();
                    for (int i2 = 0; i2 < jSONArray.length() - 1; i2++) {
                        jSONArray2.put(jSONArray.opt(i2));
                    }
                    return jSONArray2;
                }
            }
        }
        return jSONArray;
    }

    /* renamed from: a */
    public static synchronized void m20524a(Context context) {
        JSONObject optJSONObject;
        JSONObject optJSONObject2;
        synchronized (C1005c.class) {
            C1037c.m20344c("JAnalyticsUtil", "sendAll");
            boolean b = m20514b(context);
            C1037c.m20344c("JAnalyticsUtil", "sendAll haveControlData:" + b);
            if (b) {
                for (int i = 0; i < f5514b.size(); i++) {
                    Integer num = f5514b.get(i);
                    C1037c.m20344c("JAnalyticsUtil", "sendAll haveControlData code:" + num);
                    C1008b a = m20523a(context, num.intValue());
                    C1037c.m20344c("JAnalyticsUtil", "sendAll haveControlData controlData:" + a);
                    if (a != null && a.m20503a()) {
                        if (System.currentTimeMillis() - m20522a(context, num.intValue(), 0L) >= a.m20500b() * AidConstants.EVENT_REQUEST_STARTED) {
                            JSONArray jSONArray = m20507f(context).get(num);
                            C1037c.m20344c("JAnalyticsUtil", "sendAll haveControlData jsonArray:" + jSONArray);
                            if (jSONArray != null) {
                                if (num.intValue() == 2021 && (optJSONObject = jSONArray.optJSONObject(jSONArray.length() - 1)) != null && (optJSONObject2 = optJSONObject.optJSONObject("extra")) != null && 1 == optJSONObject2.optInt("type")) {
                                    long optLong = optJSONObject.optLong("itime", 0L);
                                    if (System.currentTimeMillis() - optLong < 2000) {
                                        C1037c.m20344c("JAnalyticsUtil", "sendAll haveControlData 2021 itime:" + optLong);
                                    }
                                }
                                C1037c.m20344c("JAnalyticsUtil", "sendAll haveControlData report:" + jSONArray);
                                C1170a.m19595a(context, jSONArray);
                                m20507f(context).remove(num);
                                m20520a(context, num.intValue(), (JSONArray) null);
                                m20513b(context, num.intValue());
                            }
                        }
                    }
                }
            }
        }
    }

    /* renamed from: a */
    private static void m20520a(Context context, int i, JSONArray jSONArray) {
        SharedPreferences.Editor edit = m20505h(context).edit();
        if (jSONArray == null) {
            edit.remove(i + "");
        } else {
            edit.putString(i + "", jSONArray.toString());
        }
        edit.apply();
    }

    /* renamed from: a */
    private static void m20519a(Context context, Map<Integer, JSONArray> map) {
        for (int i = 0; i < f5514b.size(); i++) {
            Integer num = f5514b.get(i);
            String a = m20521a(context, num.intValue(), (String) null);
            if (a != null) {
                try {
                    map.put(num, new JSONArray(a));
                } catch (Throwable unused) {
                }
            }
        }
    }

    /* renamed from: a */
    public static synchronized void m20518a(final Context context, JSONObject jSONObject) {
        synchronized (C1005c.class) {
            int optInt = jSONObject.optInt(JThirdPlatFormInterface.KEY_CODE);
            if (m20514b(context)) {
                C1008b a = m20523a(context, optInt);
                if (a != null && a.m20503a()) {
                    JSONArray jSONArray = m20507f(context).get(Integer.valueOf(optInt));
                    if (jSONArray == null) {
                        jSONArray = new JSONArray();
                    }
                    JSONArray a2 = m20515a(jSONObject, optInt, jSONArray);
                    m20507f(context).put(Integer.valueOf(optInt), a2);
                    a2.put(jSONObject);
                    m20520a(context, optInt, a2);
                }
                C1146d.m19769a("FUTURE_TASK", new AbstractRunnableC1142b() { // from class: cn.jiguang.b.c.1
                    @Override // cn.jiguang.p110bp.AbstractRunnableC1142b
                    /* renamed from: a */
                    public void mo19294a() {
                        try {
                            C1005c.m20524a(context);
                        } catch (Throwable unused) {
                        }
                    }
                });
            } else if (2022 == optInt) {
                JSONArray jSONArray2 = m20507f(context).get(Integer.valueOf(optInt));
                if (jSONArray2 == null) {
                    jSONArray2 = new JSONArray();
                }
                jSONArray2.put(jSONObject);
                m20520a(context, optInt, jSONArray2);
            }
        }
    }

    /* renamed from: a */
    public static void m20517a(Context context, boolean z) {
        m20505h(context).edit().putBoolean("KEY_INSTALL_FIRST_START_APP", z).apply();
    }

    /* renamed from: a */
    private static synchronized void m20516a(C1007a aVar, JSONObject jSONObject) {
        synchronized (C1005c.class) {
            aVar.m20504a();
            if (jSONObject != null) {
                aVar.f5518a = jSONObject.optString("sign", "");
                JSONArray optJSONArray = jSONObject.optJSONArray("ct");
                if (optJSONArray != null) {
                    for (int i = 0; i < optJSONArray.length(); i++) {
                        JSONObject optJSONObject = optJSONArray.optJSONObject(i);
                        int optInt = optJSONObject.optInt("ac", -1);
                        boolean optBoolean = optJSONObject.optBoolean("sw", false);
                        int optInt2 = optJSONObject.optInt("ri", -1);
                        C1008b bVar = new C1008b();
                        bVar.m20502a(optInt);
                        bVar.m20501a(optBoolean);
                        bVar.m20499b(optInt2);
                        C1037c.m20344c("JAnalyticsUtil", "setControlData :" + bVar);
                        aVar.f5519b.put(Integer.valueOf(optInt), bVar);
                    }
                }
            }
        }
    }

    /* renamed from: b */
    private static void m20513b(Context context, int i) {
        SharedPreferences.Editor edit = m20505h(context).edit();
        edit.putLong("KEY_JSON_DATA_TIME_" + i, System.currentTimeMillis());
        edit.apply();
    }

    /* renamed from: b */
    public static synchronized void m20512b(Context context, JSONObject jSONObject) {
        synchronized (C1005c.class) {
            m20516a(m20506g(context), jSONObject);
            SharedPreferences h = m20505h(context);
            (jSONObject != null ? h.edit().putString("KEY_JSON_DATA_CONTROL", jSONObject.toString()) : h.edit().remove("KEY_JSON_DATA_CONTROL")).apply();
        }
    }

    /* renamed from: b */
    public static synchronized boolean m20514b(Context context) {
        boolean z;
        synchronized (C1005c.class) {
            z = !"".equals(m20505h(context).getString("KEY_JSON_DATA_CONTROL", ""));
        }
        return z;
    }

    /* renamed from: b */
    public static boolean m20511b(Context context, boolean z) {
        return m20505h(context).getBoolean("KEY_INSTALL_FIRST_START_APP", z);
    }

    /* renamed from: c */
    public static synchronized String m20510c(Context context) {
        String str;
        synchronized (C1005c.class) {
            str = m20506g(context).f5518a;
        }
        return str;
    }

    /* renamed from: d */
    public static long m20509d(Context context) {
        return m20505h(context).getLong("KEY_JSON_DATA_CONTROL_TIME", 0L);
    }

    /* renamed from: e */
    public static void m20508e(Context context) {
        m20505h(context).edit().putLong("KEY_JSON_DATA_CONTROL_TIME", System.currentTimeMillis()).apply();
    }

    /* renamed from: f */
    private static Map<Integer, JSONArray> m20507f(Context context) {
        if (f5515c == null) {
            f5515c = new HashMap();
            m20519a(context, f5515c);
        }
        return f5515c;
    }

    /* renamed from: g */
    private static C1007a m20506g(Context context) {
        if (f5516d == null) {
            f5516d = new C1007a();
            String string = m20505h(context).getString("KEY_JSON_DATA_CONTROL", "");
            try {
                C1037c.m20344c("JAnalyticsUtil", "data control l:" + string);
                m20516a(f5516d, new JSONObject(string));
            } catch (Throwable unused) {
            }
        }
        return f5516d;
    }

    /* renamed from: h */
    private static SharedPreferences m20505h(Context context) {
        if (f5513a == null) {
            f5513a = context.getSharedPreferences("cn.jiguang.analytics_push", 0);
        }
        return f5513a;
    }
}
