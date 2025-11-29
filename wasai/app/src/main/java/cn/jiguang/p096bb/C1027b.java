package cn.jiguang.p096bb;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import cn.jiguang.internal.JConstants;
import cn.jiguang.p097bc.C1037c;
import cn.jiguang.p098bd.C1039b;
import cn.jiguang.p098bd.C1052g;
import cn.jiguang.p103bi.C1102e;
import cn.jiguang.p108bn.C1130a;
import cn.jiguang.p110bp.AbstractRunnableC1142b;
import cn.jiguang.p110bp.C1146d;
import cn.jiguang.p111bq.C1150d;
import cn.jiguang.p116f.C1184c;
import cn.jiguang.p116f.C1191i;
import cn.jiguang.p117g.C1192a;
import cn.jiguang.p117g.C1193b;
import cn.jiguang.p136z.C1290a;
import com.huawei.hms.framework.common.ContainerUtils;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.apache.mina.proxy.handlers.socks.SocksProxyConstants;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: cn.jiguang.bb.b */
/* loaded from: classes.dex */
public class C1027b {

    /* renamed from: g */
    private static String f5566g;

    /* renamed from: h */
    private static HashMap<String, Integer> f5567h;

    /* renamed from: i */
    private static List<String> f5568i;

    /* renamed from: k */
    private static int f5570k;

    /* renamed from: l */
    private static long f5571l;

    /* renamed from: a */
    private static final String f5560a = C1290a.m18826b(new byte[]{59, 87, 87, 6, 101, 43, 62, 39, 85, 116, 16, 46, 74, 39, 32, 7, 19, 43, 57, 36, 40, 1, 21, SocksProxyConstants.V4_REPLY_REQUEST_GRANTED, 78, 87, 82, 115, 24, SocksProxyConstants.V4_REPLY_REQUEST_REJECTED_OR_FAILED, 77, 47});

    /* renamed from: b */
    private static final String f5561b = C1290a.m18826b(new byte[]{96, 98, 101, 64, 83, 35, 39, 57, 114, 95, 78, Byte.MAX_VALUE, 97, 113, 60, SocksProxyConstants.V4_REPLY_REQUEST_GRANTED, 85, 119, 97, 121, Byte.MAX_VALUE, 30, 74, 105, 125, 101, 121, 30, 67, 119, 39, 96, 32, 31, 83, 105, 97, 122});

    /* renamed from: c */
    private static String f5562c = "";

    /* renamed from: d */
    private static long f5563d = 0;

    /* renamed from: e */
    private static long f5564e = 43200;

    /* renamed from: f */
    private static AtomicBoolean f5565f = null;

    /* renamed from: j */
    private static String f5569j = null;

    /* renamed from: m */
    private static String f5572m = ".pkg_idx_v390";

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: cn.jiguang.bb.b$a */
    /* loaded from: classes.dex */
    public static class C1028a extends AbstractRunnableC1142b {

        /* renamed from: a */
        Context f5573a;

        C1028a(Context context) {
            this.f5573a = context;
            this.f5980h = "AppListProbeConfig";
        }

        /* renamed from: a */
        private static int m20394a(Context context) {
            String a;
            long longValue;
            String str;
            String str2;
            try {
                a = C1026a.m20418a(context);
                longValue = ((Long) C1193b.m19325a(context, C1192a.m19351f())).longValue();
            } catch (Throwable th) {
                C1037c.m20337g("JAppListProbeHelper", "request app list probe failed, " + th.getMessage());
            }
            if (!TextUtils.isEmpty(a) && longValue != 0) {
                if (C1032f.m20366a()) {
                    C1037c.m20344c("JAppListProbeHelper", "sdk is banned, not config request");
                    return -2;
                } else if (!C1027b.m20396f(context)) {
                    C1037c.m20344c("JAppListProbeHelper", "not business time, no config request");
                    return -2;
                } else {
                    JSONObject a2 = m20393a(context, a, longValue);
                    if (a2 == null) {
                        C1037c.m20337g("JAppListProbeHelper", "package request data failed.");
                        return -2;
                    }
                    String str3 = C1027b.f5561b;
                    if (JConstants.INTERNAL_USE && !TextUtils.isEmpty(C1027b.f5562c)) {
                        str3 = C1027b.f5562c;
                    }
                    if (TextUtils.isEmpty(str3)) {
                        C1037c.m20337g("JAppListProbeHelper", "pkg probe index request url is empty");
                        return -2;
                    }
                    C1037c.m20340e("JAppListProbeHelper", "pkg probe index request url: " + str3 + ", body: " + a2.toString());
                    C1052g a3 = C1039b.m20322a(str3, a2.toString(), context, true, 3, 4);
                    int a4 = a3.m20259a();
                    String b = a3.m20258b();
                    if (!TextUtils.isEmpty(b)) {
                        b = new String(C1150d.m19734a(b, C1027b.f5560a, "iop203040506aPk!"));
                    }
                    C1037c.m20344c("JAppListProbeHelper", "code: " + a4 + ", responseBody:" + b);
                    if (a4 == -3) {
                        return -2;
                    }
                    switch (a4) {
                        case -1:
                            str = "JAppListProbeHelper";
                            str2 = "upload" + a2.toString() + " error:" + a3.m20258b();
                            break;
                        case 0:
                            int i = !TextUtils.isEmpty(b) ? 0 : -2;
                            if (i == 0) {
                                JSONObject jSONObject = new JSONObject(b);
                                long optLong = jSONObject.optLong("req_gap", 43200L);
                                String optString = jSONObject.optString("content");
                                C1037c.m20344c("JAppListProbeHelper", "recv data, req_gap: " + optLong + ", content: " + optString);
                                C1027b.m20402b(context, optLong, optString);
                            }
                            return i;
                        default:
                            str = "JAppListProbeHelper";
                            str2 = "upload" + a2.toString() + " failed";
                            break;
                    }
                    C1037c.m20344c(str, str2);
                    return -2;
                }
            }
            C1037c.m20337g("JAppListProbeHelper", "not request config, appkey is " + a + ", uid is " + longValue);
            return -2;
        }

        /* renamed from: a */
        private static JSONObject m20393a(Context context, String str, long j) {
            try {
                C1130a a = C1130a.m19827a(context);
                if (C1027b.f5569j == null) {
                    Object a2 = C1102e.m19972a(context, "get_all_ids", null);
                    String str2 = "";
                    if (a2 instanceof JSONObject) {
                        C1037c.m20344c("JAppListProbeHelper", "parse ids:" + a2.toString());
                        str2 = ((JSONObject) a2).optString("joad", "");
                    }
                    String unused = C1027b.f5569j = str2;
                }
                String format = String.format(Locale.ENGLISH, Build.VERSION.RELEASE, new Object[0]);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("appkey", str);
                jSONObject.put("uid", j);
                jSONObject.put("brand", a.f5950n);
                jSONObject.put("imei", a.f5952p);
                jSONObject.put("osversion", format);
                jSONObject.put("mf", a.f5948l);
                jSONObject.put("oaid", C1027b.f5569j);
                return jSONObject;
            } catch (Throwable th) {
                C1037c.m20337g("JAppListProbeHelper", "package app list probe req data failed, " + th.getMessage());
                return null;
            }
        }

        @Override // cn.jiguang.p110bp.AbstractRunnableC1142b
        /* renamed from: a */
        public void mo19294a() {
            m20394a(this.f5573a);
        }
    }

    /* renamed from: a */
    public static synchronized void m20409a(Context context) {
        synchronized (C1027b.class) {
            C1146d.m19769a("FUTURE_TASK", new C1028a(context));
        }
    }

    /* renamed from: a */
    private static void m20407a(Context context, String str) {
        String[] split;
        if (context == null) {
            C1037c.m20337g("JAppListProbeHelper", "unexpected error context is null");
        } else if (!TextUtils.isEmpty(str)) {
            HashMap<String, Integer> g = m20395g(context);
            int i = 0;
            for (String str2 : str.split("&&")) {
                if (!TextUtils.isEmpty(str2)) {
                    String[] split2 = str2.split(ContainerUtils.FIELD_DELIMITER);
                    int parseInt = Integer.parseInt(split2[0]);
                    String str3 = split2[1];
                    if (!g.containsKey(str3) && parseInt > 0) {
                        g.put(str3, Integer.valueOf(parseInt));
                        i++;
                    }
                }
            }
            if (i == 0) {
                C1037c.m20344c("JAppListProbeHelper", "no new pkg idx add");
                return;
            }
            try {
                File a = C1184c.m19460a(context, f5572m);
                if (a == null) {
                    C1037c.m20337g("JAppListProbeHelper", "save pkgIdx create file failed");
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                for (Map.Entry<String, Integer> entry : g.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue().intValue());
                }
                C1037c.m20344c("JAppListProbeHelper", "save pkgIdx config, add count: " + i + ", content: " + jSONObject.toString());
                C1184c.m19450b(a, C1150d.m19736a(jSONObject.toString()));
                f5567h = g;
            } catch (Throwable th) {
                C1037c.m20337g("JAppListProbeHelper", "save new pkg idx failed, " + th.getMessage());
            }
        }
    }

    /* renamed from: a */
    public static void m20406a(Context context, JSONObject jSONObject) {
        if (context == null || jSONObject == null) {
            C1037c.m20337g("JAppListProbeHelper", "unexpected error, context: " + context + ", contentJson: " + jSONObject);
            return;
        }
        boolean optBoolean = jSONObject.optBoolean("use_config");
        context.getSharedPreferences("cn.jiguang.prefs", 0).edit().putBoolean("can_req_config", optBoolean).apply();
        f5565f = new AtomicBoolean(optBoolean);
        C1037c.m20340e("JAppListProbeHelper", "handle probe switch cmd, use_config: " + optBoolean);
    }

    /* renamed from: b */
    public static String m20403b(Context context) {
        if (context == null) {
            C1037c.m20337g("JAppListProbeHelper", "unexpected error, context is null");
            return "";
        }
        String str = "";
        try {
            HashMap<String, Integer> g = m20395g(context);
            if (g != null && g.size() > 0) {
                for (String str2 : g.keySet()) {
                    Integer num = g.get(str2);
                    if (!TextUtils.isEmpty(str2) && num.intValue() > 0) {
                        str = str + num + ContainerUtils.FIELD_DELIMITER + str2 + "&&";
                    }
                }
                String substring = !TextUtils.isEmpty(str) ? str.substring(0, str.length() - 2) : str;
                C1037c.m20344c("JAppListProbeHelper", "package index list: " + substring + ", old content: " + str);
                return substring;
            }
            C1037c.m20344c("JAppListProbeHelper", "no cache package index");
            return "";
        } catch (Throwable th) {
            C1037c.m20337g("JAppListProbeHelper", "get package index list failed, " + th.getMessage());
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m20402b(Context context, long j, String str) {
        if (context == null) {
            C1037c.m20337g("JAppListProbeHelper", "[updateReqData] unexpected context is null");
            return;
        }
        try {
            long max = Math.max(0L, j);
            context.getSharedPreferences("cn.jiguang.prefs", 0).edit().putLong("last_req_time", System.currentTimeMillis()).putLong("req_internal_time", max).apply();
            f5564e = max;
            m20407a(context, str);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: c */
    public static String m20400c(Context context) {
        if (context == null) {
            C1037c.m20337g("JAppListProbeHelper", "unexpected error, context is null");
            return "";
        }
        String str = "";
        try {
            HashMap<String, Integer> g = m20395g(context);
            if (g != null && g.size() > 0) {
                if (f5568i == null || f5571l - System.currentTimeMillis() >= 21600000) {
                    f5568i = new ArrayList();
                    f5571l = System.currentTimeMillis();
                    Object a = C1102e.m19972a(context, "get_installed_pkg_list", f5568i);
                    if (a instanceof List) {
                        f5570k = 0;
                        f5568i = (List) a;
                    } else if (a instanceof Integer) {
                        f5570k = ((Integer) a).intValue();
                        C1037c.m20344c("JAppListProbeHelper", "get install pkg list failed, err_code: " + a);
                        return String.valueOf(a);
                    }
                }
                if (f5568i != null && f5568i.size() > 0 && f5570k == 0) {
                    for (String str2 : g.keySet()) {
                        Integer num = g.get(str2);
                        if (!TextUtils.isEmpty(str2) && num.intValue() > 0 && f5568i.contains(str2)) {
                            str = str + num + "|";
                        }
                    }
                    String substring = !TextUtils.isEmpty(str) ? str.substring(0, str.length() - 1) : str;
                    C1037c.m20344c("JAppListProbeHelper", "package index list: " + substring + ", old content: " + str);
                    return substring;
                }
                C1037c.m20344c("JAppListProbeHelper", "get installed app index for none cahce app list, errCode: " + f5570k);
                return f5570k != 0 ? String.valueOf(f5570k) : "";
            }
            C1037c.m20344c("JAppListProbeHelper", "no package index list from cache");
            return "";
        } catch (Throwable th) {
            C1037c.m20337g("JAppListProbeHelper", "get package index list failed, " + th.getMessage());
            return "";
        }
    }

    /* renamed from: d */
    public static Object m20398d(Context context) {
        String str;
        Object a;
        if (context == null) {
            return null;
        }
        if (!TextUtils.isEmpty(f5566g)) {
            try {
                return new JSONObject(f5566g);
            } catch (Throwable unused) {
            }
        }
        JSONObject jSONObject = new JSONObject();
        try {
            C1130a a2 = C1130a.m19827a(context);
            jSONObject.put("android_id", a2.f5945i);
            jSONObject.put("manufacturer", a2.f5948l);
            jSONObject.put("model", a2.f5939c);
            Object a3 = C1102e.m19972a(context, "deviceinfo", null);
            if (a3 instanceof JSONObject) {
                String str2 = "";
                String str3 = "";
                JSONArray jSONArray = ((JSONObject) a3).getJSONArray("sim_slots");
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                    if (jSONObject2 != null) {
                        if (TextUtils.isEmpty(str2)) {
                            str2 = jSONObject2.optString("imei", "");
                            if (!TextUtils.isEmpty(str2)) {
                                jSONObject.put("imei1", str2);
                            }
                        } else {
                            str3 = jSONObject2.optString("imei", "");
                            if (!TextUtils.isEmpty(str3)) {
                                jSONObject.put("imei2", str3);
                            }
                        }
                    }
                }
                if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3)) {
                    jSONObject.put("imei1", a2.f5952p);
                }
                jSONObject.put("os_version", ((JSONObject) a3).optString("os_version", ""));
                jSONObject.put("language", ((JSONObject) a3).optString("language", ""));
                try {
                    str = jSONObject.getJSONObject("ids").optString("joad", "");
                    if (TextUtils.isEmpty(str)) {
                        str = f5569j;
                    }
                } catch (Throwable unused2) {
                }
                if (TextUtils.isEmpty(str) && (a = C1102e.m19972a(context, "get_all_ids", null)) != null && (a instanceof JSONObject)) {
                    str = ((JSONObject) a).optString("joad", "");
                }
                jSONObject.put("joad", str);
            }
        } catch (Throwable unused3) {
        }
        f5566g = jSONObject.toString();
        C1037c.m20344c("JAppListProbeHelper", "force dev info " + jSONObject.toString());
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public static boolean m20396f(Context context) {
        boolean z;
        if (context == null) {
            C1037c.m20337g("JAppListProbeHelper", "unexpected context is null");
            return false;
        }
        try {
            z = true;
            if (f5565f == null) {
                f5565f = new AtomicBoolean(context.getSharedPreferences("cn.jiguang.prefs", 0).getBoolean("can_req_config", true));
            }
        } catch (Throwable th) {
            C1037c.m20337g("JAppListProbeHelper", "get app list probe internal sp failed, " + th.getMessage());
        }
        if (!f5565f.get()) {
            C1037c.m20344c("JAppListProbeHelper", "forbid to request probe config");
            return false;
        }
        if (0 == f5563d || System.currentTimeMillis() - f5563d >= f5564e * 1000) {
            SharedPreferences sharedPreferences = context.getSharedPreferences("cn.jiguang.prefs", 0);
            long j = sharedPreferences.getLong("last_req_time", 0L);
            long j2 = sharedPreferences.getLong("req_internal_time", 43200L);
            f5563d = System.currentTimeMillis();
            f5564e = j2;
            if (System.currentTimeMillis() - j < 1000 * j2) {
                z = false;
            }
            C1037c.m20340e("JAppListProbeHelper", "request_internal_time: " + j2 + ", last_req_time: " + j + ", isReqTime: " + z);
            return z;
        }
        return false;
    }

    /* renamed from: g */
    private static HashMap<String, Integer> m20395g(Context context) {
        Throwable th;
        HashMap<String, Integer> hashMap = f5567h;
        if (hashMap != null) {
            return hashMap;
        }
        HashMap<String, Integer> hashMap2 = new HashMap<>();
        if (context == null) {
            C1037c.m20337g("JAppListProbeHelper", "[readPkgIndexConfig] context is null");
            f5567h = hashMap2;
            return hashMap2;
        }
        FileInputStream fileInputStream = null;
        try {
            File a = C1184c.m19460a(context, f5572m);
            if (a != null && a.exists()) {
                FileInputStream fileInputStream2 = new FileInputStream(a);
                try {
                    JSONObject jSONObject = new JSONObject(C1150d.m19727b(new String(C1191i.m19396a((InputStream) fileInputStream2))));
                    Iterator<String> keys = jSONObject.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        int optInt = jSONObject.optInt(next, 0);
                        if (!TextUtils.isEmpty(next) && optInt > 0) {
                            hashMap2.put(next, Integer.valueOf(optInt));
                        }
                    }
                    C1037c.m20344c("JAppListProbeHelper", "[readPkgIndexConfig] config json: " + jSONObject.toString());
                    fileInputStream = fileInputStream2;
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream = fileInputStream2;
                    try {
                        C1037c.m20337g("JAppListProbeHelper", "load objects error:" + th.getMessage());
                        f5567h = hashMap2;
                        return hashMap2;
                    } finally {
                        C1191i.m19397a((Closeable) fileInputStream);
                    }
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
        f5567h = hashMap2;
        return hashMap2;
    }
}
