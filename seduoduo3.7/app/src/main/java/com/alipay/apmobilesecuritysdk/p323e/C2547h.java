package com.alipay.apmobilesecuritysdk.p323e;

import android.content.Context;
import android.content.SharedPreferences;
import com.alipay.security.mobile.module.p325a.C2654a;
import com.alipay.security.mobile.module.p325a.p326a.C2656b;
import com.alipay.security.mobile.module.p328c.C2663a;
import com.alipay.security.mobile.module.p328c.C2667e;
import java.util.UUID;

/* renamed from: com.alipay.apmobilesecuritysdk.e.h */
/* loaded from: classes.dex */
public class C2547h {

    /* renamed from: a */
    public static String f8726a = "";

    /* renamed from: a */
    public static long m35767a(Context context) {
        String a = C2663a.m35237a(context, "vkeyid_settings", "update_time_interval");
        if (!C2654a.m35317b(a)) {
            return 86400000L;
        }
        try {
            return Long.parseLong(a);
        } catch (Exception unused) {
            return 86400000L;
        }
    }

    /* renamed from: a */
    public static void m35766a(Context context, String str) {
        m35764a(context, "update_time_interval", str);
    }

    /* renamed from: a */
    public static void m35765a(Context context, String str, long j) {
        C2663a.m35236a(context, "vkeyid_settings", "vkey_valid" + str, String.valueOf(j));
    }

    /* renamed from: a */
    public static void m35764a(Context context, String str, String str2) {
        C2663a.m35236a(context, "vkeyid_settings", str, str2);
    }

    /* renamed from: a */
    public static void m35763a(Context context, boolean z) {
        m35764a(context, "log_switch", z ? "1" : "0");
    }

    /* renamed from: b */
    public static String m35762b(Context context) {
        return C2663a.m35237a(context, "vkeyid_settings", "last_apdid_env");
    }

    /* renamed from: b */
    public static void m35761b(Context context, String str) {
        m35764a(context, "last_machine_boot_time", str);
    }

    /* renamed from: c */
    public static void m35759c(Context context, String str) {
        m35764a(context, "last_apdid_env", str);
    }

    /* renamed from: c */
    public static boolean m35760c(Context context) {
        String a = C2663a.m35237a(context, "vkeyid_settings", "log_switch");
        return a != null && "1".equals(a);
    }

    /* renamed from: d */
    public static String m35758d(Context context) {
        return C2663a.m35237a(context, "vkeyid_settings", "dynamic_key");
    }

    /* renamed from: d */
    public static void m35757d(Context context, String str) {
        m35764a(context, "agent_switch", str);
    }

    /* renamed from: e */
    public static String m35756e(Context context) {
        return C2663a.m35237a(context, "vkeyid_settings", "apse_degrade");
    }

    /* renamed from: e */
    public static void m35755e(Context context, String str) {
        m35764a(context, "dynamic_key", str);
    }

    /* renamed from: f */
    public static String m35754f(Context context) {
        String str;
        SharedPreferences.Editor edit;
        synchronized (C2547h.class) {
            if (C2654a.m35321a(f8726a)) {
                String a = C2667e.m35231a(context, "alipay_vkey_random", "random", "");
                f8726a = a;
                if (C2654a.m35321a(a)) {
                    f8726a = C2656b.m35309a(UUID.randomUUID().toString());
                    String str2 = f8726a;
                    if (!(str2 == null || (edit = context.getSharedPreferences("alipay_vkey_random", 0).edit()) == null)) {
                        edit.putString("random", str2);
                        edit.commit();
                    }
                }
            }
            str = f8726a;
        }
        return str;
    }

    /* renamed from: f */
    public static void m35753f(Context context, String str) {
        m35764a(context, "webrtc_url", str);
    }

    /* renamed from: g */
    public static void m35752g(Context context, String str) {
        m35764a(context, "apse_degrade", str);
    }

    /* renamed from: h */
    public static long m35751h(Context context, String str) {
        try {
            String a = C2663a.m35237a(context, "vkeyid_settings", "vkey_valid" + str);
            if (C2654a.m35321a(a)) {
                return 0L;
            }
            return Long.parseLong(a);
        } catch (Throwable unused) {
            return 0L;
        }
    }
}
