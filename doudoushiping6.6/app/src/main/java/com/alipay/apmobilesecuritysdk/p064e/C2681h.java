package com.alipay.apmobilesecuritysdk.p064e;

import android.content.Context;
import android.content.SharedPreferences;
import com.alipay.p066b.p067a.p068a.p069a.C2688a;
import com.alipay.p066b.p067a.p068a.p069a.p070a.C2690b;
import com.alipay.p066b.p067a.p068a.p072c.C2697a;
import com.alipay.p066b.p067a.p068a.p072c.C2701e;
import java.util.UUID;

/* renamed from: com.alipay.apmobilesecuritysdk.e.h */
/* loaded from: classes2.dex */
public class C2681h {

    /* renamed from: a */
    private static String f5255a = "";

    /* renamed from: a */
    public static long m67050a(Context context) {
        String a = C2697a.m66920a(context, "vkeyid_settings", "update_time_interval");
        if (!C2688a.m67000b(a)) {
            return 86400000L;
        }
        try {
            return Long.parseLong(a);
        } catch (Exception unused) {
            return 86400000L;
        }
    }

    /* renamed from: a */
    public static void m67049a(Context context, String str) {
        m67047a(context, "update_time_interval", str);
    }

    /* renamed from: a */
    public static void m67048a(Context context, String str, long j) {
        C2697a.m66919a(context, "vkeyid_settings", "vkey_valid" + str, String.valueOf(j));
    }

    /* renamed from: a */
    private static void m67047a(Context context, String str, String str2) {
        C2697a.m66919a(context, "vkeyid_settings", str, str2);
    }

    /* renamed from: a */
    public static void m67046a(Context context, boolean z) {
        m67047a(context, "log_switch", z ? "1" : "0");
    }

    /* renamed from: b */
    public static String m67045b(Context context) {
        return C2697a.m66920a(context, "vkeyid_settings", "last_apdid_env");
    }

    /* renamed from: b */
    public static void m67044b(Context context, String str) {
        m67047a(context, "last_machine_boot_time", str);
    }

    /* renamed from: c */
    public static void m67042c(Context context, String str) {
        m67047a(context, "last_apdid_env", str);
    }

    /* renamed from: c */
    public static boolean m67043c(Context context) {
        String a = C2697a.m66920a(context, "vkeyid_settings", "log_switch");
        return a != null && "1".equals(a);
    }

    /* renamed from: d */
    public static String m67041d(Context context) {
        return C2697a.m66920a(context, "vkeyid_settings", "dynamic_key");
    }

    /* renamed from: d */
    public static void m67040d(Context context, String str) {
        m67047a(context, "agent_switch", str);
    }

    /* renamed from: e */
    public static String m67039e(Context context) {
        return C2697a.m66920a(context, "vkeyid_settings", "apse_degrade");
    }

    /* renamed from: e */
    public static void m67038e(Context context, String str) {
        m67047a(context, "dynamic_key", str);
    }

    /* renamed from: f */
    public static String m67037f(Context context) {
        String str;
        SharedPreferences.Editor edit;
        synchronized (C2681h.class) {
            if (C2688a.m67004a(f5255a)) {
                String a = C2701e.m66914a(context, "alipay_vkey_random", "random", "");
                f5255a = a;
                if (C2688a.m67004a(a)) {
                    f5255a = C2690b.m66992a(UUID.randomUUID().toString());
                    String str2 = f5255a;
                    if (!(str2 == null || (edit = context.getSharedPreferences("alipay_vkey_random", 0).edit()) == null)) {
                        edit.putString("random", str2);
                        edit.commit();
                    }
                }
            }
            str = f5255a;
        }
        return str;
    }

    /* renamed from: f */
    public static void m67036f(Context context, String str) {
        m67047a(context, "webrtc_url", str);
    }

    /* renamed from: g */
    public static void m67035g(Context context, String str) {
        m67047a(context, "apse_degrade", str);
    }

    /* renamed from: h */
    public static long m67034h(Context context, String str) {
        try {
            String a = C2697a.m66920a(context, "vkeyid_settings", "vkey_valid" + str);
            if (C2688a.m67004a(a)) {
                return 0L;
            }
            return Long.parseLong(a);
        } catch (Throwable unused) {
            return 0L;
        }
    }
}
