package cn.jiguang.p125o;

import android.content.Context;
import android.content.pm.ComponentInfo;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import cn.jiguang.api.JCoreManager;
import cn.jiguang.internal.JConstants;
import cn.jiguang.p067a.C0909a;
import cn.jiguang.p085ar.C0972a;
import cn.jiguang.p099be.C1054b;
import cn.jiguang.p103bi.C1099b;
import cn.jiguang.p111bq.C1148b;
import cn.jiguang.p111bq.C1150d;
import cn.jiguang.p112c.C1152b;
import cn.jiguang.p113d.C1170a;
import cn.jiguang.p113d.C1171b;
import cn.jiguang.p115e.C1177a;
import cn.jiguang.p116f.C1180a;
import cn.jiguang.p116f.C1184c;
import cn.jiguang.p116f.C1189g;
import cn.jiguang.p116f.C1190h;
import cn.jiguang.p116f.C1191i;
import cn.jpush.android.api.JThirdPlatFormInterface;
import java.io.File;
import java.io.InputStream;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: cn.jiguang.o.d */
/* loaded from: classes.dex */
public class C1232d {
    /* renamed from: a */
    public static long m19129a(Context context, long j) {
        return C1171b.m19578a(context, j);
    }

    /* renamed from: a */
    public static ComponentInfo m19124a(Context context, String str, Class<?> cls) {
        return C1180a.m19499a(context, str, cls);
    }

    /* renamed from: a */
    public static String m19133a() {
        return C0909a.f5192b;
    }

    /* renamed from: a */
    public static String m19132a(int i) {
        return C1190h.m19406a(i);
    }

    /* renamed from: a */
    public static String m19131a(Context context) {
        return C1170a.m19586g(context);
    }

    /* renamed from: a */
    public static String m19130a(Context context, int i) {
        return C1190h.m19404a(context, i);
    }

    /* renamed from: a */
    public static String m19120a(File file) {
        return C1184c.m19447d(file);
    }

    /* renamed from: a */
    public static String m19114a(String str, String str2) {
        return new String(C1150d.m19734a(str, str2, str2));
    }

    /* renamed from: a */
    public static JSONObject m19122a(Context context, JSONObject jSONObject, String str) {
        return C1170a.m19593a(context, jSONObject, str);
    }

    /* renamed from: a */
    public static void m19128a(Context context, Bundle bundle) {
        JCoreManager.onEvent(context, "JCOMMON", 16, null, bundle, new Object[0]);
    }

    /* renamed from: a */
    public static void m19127a(Context context, Object obj) {
        JCoreManager.onEvent(context, "JCOMMON", 39, null, null, obj);
    }

    /* renamed from: a */
    public static void m19126a(Context context, Object obj, Object obj2) {
        JCoreManager.onEvent(context, "JCOMMON", 15, null, null, obj, obj2);
    }

    /* renamed from: a */
    public static void m19123a(Context context, JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("content");
            C0972a.m20678b("JCommonPresenter", "jsonContent:" + jSONObject2);
            int optInt = jSONObject2.optInt("state", -1);
            if (optInt == -1) {
                C0972a.m20675e("JCommonPresenter", "unknow state");
            } else if (optInt == 0) {
                C0972a.m20678b("JCommonPresenter", "turn on share process");
                C1054b.m20254a(context, optInt);
            } else if (optInt == 1) {
                C0972a.m20678b("JCommonPresenter", "turn off share process");
                C1054b.m20254a(context, optInt);
                C1177a.m19532b().m19542a(context, C1170a.m19587f(context));
                C1177a.m19538a(context, context.getPackageName());
            } else {
                C0972a.m20675e("JCommonPresenter", "#exception - unsupport state:" + optInt);
            }
        } catch (Exception e) {
            C0972a.m20675e("JCommonPresenter", "configReportRunningApp exception:" + e.getMessage());
        }
    }

    /* renamed from: a */
    public static void m19117a(Runnable runnable) {
        C1054b.m20244a(runnable, new int[0]);
    }

    /* renamed from: a */
    public static void m19116a(Runnable runnable, int i) {
        C1054b.m20245a(runnable, i, new int[0]);
    }

    /* renamed from: a */
    public static void m19115a(String str) {
        C1054b.m20243a(str);
    }

    /* renamed from: a */
    public static boolean m19125a(Context context, String str) {
        return C1180a.m19487c(context, str);
    }

    /* renamed from: a */
    public static boolean m19121a(Context context, boolean z, String str) {
        return JConstants.isAndroidQ(context, z, str);
    }

    /* renamed from: a */
    public static boolean m19119a(File file, String str) {
        return C1184c.m19450b(file, str);
    }

    /* renamed from: a */
    public static byte[] m19118a(InputStream inputStream) {
        return C1191i.m19393b(inputStream);
    }

    /* renamed from: b */
    public static int m19113b() {
        return C0909a.f5193c;
    }

    /* renamed from: b */
    public static String m19112b(int i) {
        return C1099b.m19994a().m19983b(i);
    }

    /* renamed from: b */
    public static String m19111b(Context context) {
        return C1170a.m19588e(context);
    }

    /* renamed from: b */
    public static String m19108b(String str) {
        return C1189g.m19414e(str);
    }

    /* renamed from: b */
    public static void m19109b(Runnable runnable) {
        C1054b.m20235d(runnable, new int[0]);
    }

    /* renamed from: b */
    public static boolean m19110b(Context context, String str) {
        return C1180a.m19475i(context, str);
    }

    /* renamed from: c */
    public static long m19106c(Context context) {
        return C1170a.m19587f(context);
    }

    /* renamed from: c */
    public static String m19105c(Context context, String str) {
        return C1180a.m19479g(context, str);
    }

    /* renamed from: c */
    public static String m19104c(String str) {
        return C1189g.m19415d(str);
    }

    /* renamed from: c */
    public static boolean m19107c() {
        return (C0909a.f5195e != null && C0909a.f5195e.booleanValue()) || (C0909a.f5196f != null && C0909a.f5196f.booleanValue());
    }

    /* renamed from: d */
    public static int m19103d() {
        return JConstants.SDK_VERSION_INT;
    }

    /* renamed from: d */
    public static String m19102d(Context context) {
        return C1170a.m19591b(context);
    }

    /* renamed from: d */
    public static String m19101d(Context context, String str) {
        return C1180a.m19481f(context, str);
    }

    /* renamed from: d */
    public static String m19100d(String str) {
        return C1189g.m19408k(str);
    }

    /* renamed from: e */
    public static String m19097e(Context context, String str) {
        return C1180a.m19483e(context, str);
    }

    /* renamed from: e */
    public static String m19096e(String str) {
        return C1189g.m19418b(str);
    }

    /* renamed from: e */
    public static boolean m19099e() {
        return C1054b.f5641a;
    }

    /* renamed from: e */
    public static boolean m19098e(Context context) {
        return C1171b.m19579a(context);
    }

    /* renamed from: f */
    public static File m19093f(Context context, String str) {
        return C1184c.m19460a(context, str);
    }

    /* renamed from: f */
    public static String m19095f() {
        return C1180a.m19489c();
    }

    /* renamed from: f */
    public static String m19094f(Context context) {
        return C1170a.m19584i(context);
    }

    /* renamed from: f */
    public static byte[] m19092f(String str) {
        return C1189g.m19409j(str);
    }

    /* renamed from: g */
    public static long m19091g() {
        return C1099b.m19994a().m19984b();
    }

    /* renamed from: g */
    public static String m19090g(Context context) {
        return C1170a.m19585h(context);
    }

    /* renamed from: g */
    public static String m19089g(String str) {
        return C1150d.m19736a(str);
    }

    /* renamed from: h */
    public static int m19088h() {
        try {
            Map<Integer, Bundle> d = C1099b.m19994a().m19978d();
            C0972a.m20678b("JCommonPresenter", "map is " + d.toString());
            if (d == null || !d.containsKey(2)) {
                return 0;
            }
            String string = d.get(2).getString(JThirdPlatFormInterface.KEY_CODE);
            if (TextUtils.isDigitsOnly(string)) {
                return Integer.parseInt(string);
            }
            return 0;
        } catch (Throwable unused) {
            return 0;
        }
    }

    /* renamed from: h */
    public static long m19087h(Context context) {
        return C1171b.m19577b(context);
    }

    /* renamed from: h */
    public static String m19086h(String str) {
        return C1150d.m19727b(str);
    }

    /* renamed from: i */
    public static int m19085i(Context context) {
        return C1148b.f5993a;
    }

    /* renamed from: j */
    public static boolean m19084j(Context context) {
        return C1180a.m19471m(context);
    }

    /* renamed from: k */
    public static String m19083k(Context context) {
        return C1180a.m19470n(context);
    }

    /* renamed from: l */
    public static String m19082l(Context context) {
        return C1180a.m19476i(context);
    }

    /* renamed from: m */
    public static boolean m19081m(Context context) {
        if (!m19121a(context, true, "canGetLbsInBackGround") || m19099e() || C1180a.m19487c(context, "android.permission.ACCESS_BACKGROUND_LOCATION")) {
            return true;
        }
        C0972a.m20674f("JCommonPresenter", "app is not in foreground and no android.permission.ACCESS_BACKGROUND_LOCATION");
        return false;
    }

    /* renamed from: n */
    public static boolean m19080n(Context context) {
        return C1180a.m19486d(context);
    }

    /* renamed from: o */
    public static byte m19079o(Context context) {
        return C1099b.m19994a().m19992a(context);
    }

    /* renamed from: p */
    public static String m19078p(Context context) {
        return C1099b.m19994a().m19982b(context);
    }

    /* renamed from: q */
    public static String m19077q(Context context) {
        Pair<String, Integer> c = C1152b.m19705c(context);
        return (c == null || C1189g.m19424a((String) c.first)) ? "" : (String) c.first;
    }

    /* renamed from: r */
    public static boolean m19076r(Context context) {
        Object onEvent = JCoreManager.onEvent(context, "JCOMMON", 82, null, null, new Object[0]);
        if (onEvent instanceof Boolean) {
            return ((Boolean) onEvent).booleanValue();
        }
        return false;
    }
}
