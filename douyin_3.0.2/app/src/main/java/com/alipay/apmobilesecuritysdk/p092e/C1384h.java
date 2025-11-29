package com.alipay.apmobilesecuritysdk.p092e;

import android.content.Context;
import android.content.SharedPreferences;
import com.alipay.p094b.p095a.p096a.p097a.C1391a;
import com.alipay.p094b.p095a.p096a.p097a.p098a.C1393b;
import com.alipay.p094b.p095a.p096a.p100c.C1400a;
import com.alipay.p094b.p095a.p096a.p100c.C1404e;
import java.util.UUID;

/* renamed from: com.alipay.apmobilesecuritysdk.e.h */
/* loaded from: classes.dex */
public class C1384h {

    /* renamed from: a */
    private static String f9483a = "";

    /* renamed from: a */
    public static long m29160a(Context context) {
        String a = C1400a.m29030a(context, "vkeyid_settings", "update_time_interval");
        if (!C1391a.m29110b(a)) {
            return 86400000L;
        }
        try {
            return Long.parseLong(a);
        } catch (Exception unused) {
            return 86400000L;
        }
    }

    /* renamed from: a */
    public static void m29159a(Context context, String str) {
        m29157a(context, "update_time_interval", str);
    }

    /* renamed from: a */
    public static void m29158a(Context context, String str, long j) {
        C1400a.m29029a(context, "vkeyid_settings", "vkey_valid" + str, String.valueOf(j));
    }

    /* renamed from: a */
    private static void m29157a(Context context, String str, String str2) {
        C1400a.m29029a(context, "vkeyid_settings", str, str2);
    }

    /* renamed from: a */
    public static void m29156a(Context context, boolean z) {
        m29157a(context, "log_switch", z ? "1" : "0");
    }

    /* renamed from: b */
    public static String m29155b(Context context) {
        return C1400a.m29030a(context, "vkeyid_settings", "last_apdid_env");
    }

    /* renamed from: b */
    public static void m29154b(Context context, String str) {
        m29157a(context, "last_machine_boot_time", str);
    }

    /* renamed from: c */
    public static void m29152c(Context context, String str) {
        m29157a(context, "last_apdid_env", str);
    }

    /* renamed from: c */
    public static boolean m29153c(Context context) {
        String a = C1400a.m29030a(context, "vkeyid_settings", "log_switch");
        return a != null && "1".equals(a);
    }

    /* renamed from: d */
    public static String m29151d(Context context) {
        return C1400a.m29030a(context, "vkeyid_settings", "dynamic_key");
    }

    /* renamed from: d */
    public static void m29150d(Context context, String str) {
        m29157a(context, "agent_switch", str);
    }

    /* renamed from: e */
    public static String m29149e(Context context) {
        return C1400a.m29030a(context, "vkeyid_settings", "apse_degrade");
    }

    /* renamed from: e */
    public static void m29148e(Context context, String str) {
        m29157a(context, "dynamic_key", str);
    }

    /* renamed from: f */
    public static String m29147f(Context context) {
        String str;
        SharedPreferences.Editor edit;
        synchronized (C1384h.class) {
            if (C1391a.m29114a(f9483a)) {
                String a = C1404e.m29024a(context, "alipay_vkey_random", "random", "");
                f9483a = a;
                if (C1391a.m29114a(a)) {
                    f9483a = C1393b.m29102a(UUID.randomUUID().toString());
                    String str2 = f9483a;
                    if (!(str2 == null || (edit = context.getSharedPreferences("alipay_vkey_random", 0).edit()) == null)) {
                        edit.putString("random", str2);
                        edit.commit();
                    }
                }
            }
            str = f9483a;
        }
        return str;
    }

    /* renamed from: f */
    public static void m29146f(Context context, String str) {
        m29157a(context, "webrtc_url", str);
    }

    /* renamed from: g */
    public static void m29145g(Context context, String str) {
        m29157a(context, "apse_degrade", str);
    }

    /* renamed from: h */
    public static long m29144h(Context context, String str) {
        try {
            String a = C1400a.m29030a(context, "vkeyid_settings", "vkey_valid" + str);
            if (C1391a.m29114a(a)) {
                return 0L;
            }
            return Long.parseLong(a);
        } catch (Throwable unused) {
            return 0L;
        }
    }
}
