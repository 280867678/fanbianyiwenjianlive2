package com.alipay.apmobilesecuritysdk.p044e;

import android.content.Context;
import android.content.SharedPreferences;
import com.alipay.security.mobile.module.p046a.C1027a;
import com.alipay.security.mobile.module.p046a.p047a.C1029b;
import com.alipay.security.mobile.module.p049c.C1036a;
import com.alipay.security.mobile.module.p049c.C1040e;
import java.util.UUID;

/* renamed from: com.alipay.apmobilesecuritysdk.e.h */
public class C0924h {

    /* renamed from: a */
    private static String f875a = "";

    /* renamed from: a */
    public static long m996a(Context context) {
        String a = C1036a.m1548a(context, "vkeyid_settings", "update_time_interval");
        if (!C1027a.m1469b(a)) {
            return 86400000;
        }
        try {
            return Long.parseLong(a);
        } catch (Exception unused) {
            return 86400000;
        }
    }

    /* renamed from: a */
    public static void m997a(Context context, String str) {
        m999a(context, "update_time_interval", str);
    }

    /* renamed from: a */
    public static void m998a(Context context, String str, long j) {
        C1036a.m1549a(context, "vkeyid_settings", "vkey_valid" + str, String.valueOf(j));
    }

    /* renamed from: a */
    private static void m999a(Context context, String str, String str2) {
        C1036a.m1549a(context, "vkeyid_settings", str, str2);
    }

    /* renamed from: a */
    public static void m1000a(Context context, boolean z) {
        m999a(context, "log_switch", z ? "1" : "0");
    }

    /* renamed from: b */
    public static String m1001b(Context context) {
        return C1036a.m1548a(context, "vkeyid_settings", "last_apdid_env");
    }

    /* renamed from: b */
    public static void m1002b(Context context, String str) {
        m999a(context, "last_machine_boot_time", str);
    }

    /* renamed from: c */
    public static void m1003c(Context context, String str) {
        m999a(context, "last_apdid_env", str);
    }

    /* renamed from: c */
    public static boolean m1004c(Context context) {
        String a = C1036a.m1548a(context, "vkeyid_settings", "log_switch");
        return a != null && "1".equals(a);
    }

    /* renamed from: d */
    public static String m1005d(Context context) {
        return C1036a.m1548a(context, "vkeyid_settings", "dynamic_key");
    }

    /* renamed from: d */
    public static void m1006d(Context context, String str) {
        m999a(context, "agent_switch", str);
    }

    /* renamed from: e */
    public static String m1007e(Context context) {
        return C1036a.m1548a(context, "vkeyid_settings", "apse_degrade");
    }

    /* renamed from: e */
    public static void m1008e(Context context, String str) {
        m999a(context, "dynamic_key", str);
    }

    /* renamed from: f */
    public static String m1009f(Context context) {
        String str;
        SharedPreferences.Editor edit;
        synchronized (C0924h.class) {
            if (C1027a.m1466a(f875a)) {
                String a = C1040e.m1554a(context, "alipay_vkey_random", "random", "");
                f875a = a;
                if (C1027a.m1466a(a)) {
                    f875a = C1029b.m1476a(UUID.randomUUID().toString());
                    String str2 = f875a;
                    if (!(str2 == null || (edit = context.getSharedPreferences("alipay_vkey_random", 0).edit()) == null)) {
                        edit.putString("random", str2);
                        edit.commit();
                    }
                }
            }
            str = f875a;
        }
        return str;
    }

    /* renamed from: f */
    public static void m1010f(Context context, String str) {
        m999a(context, "webrtc_url", str);
    }

    /* renamed from: g */
    public static void m1011g(Context context, String str) {
        m999a(context, "apse_degrade", str);
    }

    /* renamed from: h */
    public static long m1012h(Context context, String str) {
        try {
            String a = C1036a.m1548a(context, "vkeyid_settings", "vkey_valid" + str);
            if (C1027a.m1466a(a)) {
                return 0;
            }
            return Long.parseLong(a);
        } catch (Throwable unused) {
            return 0;
        }
    }
}
