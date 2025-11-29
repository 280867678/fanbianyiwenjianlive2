package cn.jiguang.p100bf;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import cn.jiguang.api.JCoreManager;
import cn.jiguang.p097bc.C1037c;
import cn.jiguang.p117g.C1192a;
import cn.jiguang.p117g.C1193b;
import java.util.LinkedHashMap;
import org.json.JSONObject;

/* renamed from: cn.jiguang.bf.a */
/* loaded from: classes.dex */
public class C1055a {

    /* renamed from: a */
    public static String f5643a;

    /* renamed from: b */
    public static int f5644b;

    /* renamed from: c */
    public static String f5645c;

    /* renamed from: d */
    public static int f5646d;

    /* renamed from: e */
    private static final LinkedHashMap<String, Integer> f5647e = new LinkedHashMap<>();

    /* renamed from: f */
    private static final LinkedHashMap<String, Integer> f5648f = new LinkedHashMap<>();

    /* renamed from: g */
    private static final LinkedHashMap<String, Integer> f5649g;

    /* renamed from: h */
    private static final LinkedHashMap<String, Integer> f5650h;

    /* renamed from: i */
    private static String f5651i;

    /* renamed from: j */
    private static String f5652j;

    /* renamed from: k */
    private static String f5653k;

    /* renamed from: l */
    private static String f5654l;

    static {
        f5647e.put("s.jpush.cn", 19000);
        f5647e.put("sis.jpush.io", 19000);
        f5647e.put("easytomessage.com", 19000);
        try {
            String str = new String(Base64.decode("MTIzLjE5Ni4xMTguMjM=", 2));
            String str2 = new String(Base64.decode("MTAzLjIyOS4yMTUuNjA=", 2));
            String str3 = new String(Base64.decode("MTE3LjEyMS40OS4xMDA=", 2));
            f5648f.put(str, 19000);
            f5648f.put(str2, 19000);
            f5648f.put(str3, 19000);
        } catch (Throwable unused) {
        }
        f5649g = new LinkedHashMap<>();
        f5650h = new LinkedHashMap<>();
        f5651i = "";
        f5652j = "";
        f5653k = "";
        f5654l = "";
    }

    /* renamed from: a */
    public static String m20233a(Context context) {
        if (JCoreManager.isTestEnv() && !TextUtils.isEmpty(f5651i)) {
            return f5651i;
        }
        String str = (String) C1193b.m19318b(context, C1192a.m19372S());
        return !TextUtils.isEmpty(str) ? str : "im64.jpush.cn";
    }

    /* renamed from: a */
    public static LinkedHashMap<String, Integer> m20234a() {
        return (!JCoreManager.isTestEnv() || f5649g.isEmpty()) ? f5647e : f5649g;
    }

    /* renamed from: a */
    public static void m20232a(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            C1037c.m20337g("HostConfig", "conn info was empty");
            return;
        }
        C1037c.m20344c("HostConfig", "get conn info=" + str);
        try {
            JSONObject jSONObject = new JSONObject(str);
            String optString = jSONObject.optString("srv");
            C1037c.m20344c("HostConfig", "save srvHost:" + optString);
            if (!TextUtils.isEmpty(optString)) {
                C1193b.m19321a(context, C1192a.m19371T().m19365a((C1192a<String>) optString));
            }
            String optString2 = jSONObject.optString("conn");
            C1037c.m20344c("HostConfig", "save connHost:" + optString2);
            if (!TextUtils.isEmpty(optString2)) {
                C1193b.m19321a(context, C1192a.m19372S().m19365a((C1192a<String>) optString2));
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    public static String m20230b(Context context) {
        if (JCoreManager.isTestEnv() && !TextUtils.isEmpty(f5652j)) {
            return f5652j;
        }
        String str = (String) C1193b.m19318b(context, C1192a.m19371T());
        return !TextUtils.isEmpty(str) ? str : "_im64._tcp.jpush.cn";
    }

    /* renamed from: b */
    public static LinkedHashMap<String, Integer> m20231b() {
        return (!JCoreManager.isTestEnv() || f5650h.isEmpty()) ? f5648f : f5650h;
    }

    /* renamed from: c */
    public static String m20229c() {
        return (!JCoreManager.isTestEnv() || TextUtils.isEmpty(f5653k)) ? "_psis._udp.jpush.cn" : f5653k;
    }

    /* renamed from: d */
    public static String m20228d() {
        return (!JCoreManager.isTestEnv() || TextUtils.isEmpty(f5654l)) ? "" : f5654l;
    }
}
