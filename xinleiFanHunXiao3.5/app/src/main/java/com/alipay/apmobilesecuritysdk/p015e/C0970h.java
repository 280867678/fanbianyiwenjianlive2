package com.alipay.apmobilesecuritysdk.p015e;

import android.content.Context;
import android.content.SharedPreferences;
import com.alipay.security.mobile.module.p017a.C1081a;
import com.alipay.security.mobile.module.p017a.p018a.C1083b;
import com.alipay.security.mobile.module.p020c.C1090a;
import com.alipay.security.mobile.module.p020c.C1094e;
import com.slzhibo.library.utils.DateUtils;
import java.util.UUID;

/* renamed from: com.alipay.apmobilesecuritysdk.e.h */
/* loaded from: classes.dex */
public class C0970h {

    /* renamed from: a */
    private static String f208a = "";

    /* renamed from: a */
    public static long m2356a(Context context) {
        String a = C1090a.m1807a(context, "vkeyid_settings", "update_time_interval");
        if (!C1081a.m1887b(a)) {
            return DateUtils.ONE_DAY_MILLIONS;
        }
        try {
            return Long.parseLong(a);
        } catch (Exception unused) {
            return DateUtils.ONE_DAY_MILLIONS;
        }
    }

    /* renamed from: a */
    public static void m2355a(Context context, String str) {
        m2353a(context, "update_time_interval", str);
    }

    /* renamed from: a */
    public static void m2354a(Context context, String str, long j) {
        C1090a.m1806a(context, "vkeyid_settings", "vkey_valid" + str, String.valueOf(j));
    }

    /* renamed from: a */
    private static void m2353a(Context context, String str, String str2) {
        C1090a.m1806a(context, "vkeyid_settings", str, str2);
    }

    /* renamed from: a */
    public static void m2352a(Context context, boolean z) {
        m2353a(context, "log_switch", z ? "1" : "0");
    }

    /* renamed from: b */
    public static String m2351b(Context context) {
        return C1090a.m1807a(context, "vkeyid_settings", "last_apdid_env");
    }

    /* renamed from: b */
    public static void m2350b(Context context, String str) {
        m2353a(context, "last_machine_boot_time", str);
    }

    /* renamed from: c */
    public static void m2348c(Context context, String str) {
        m2353a(context, "last_apdid_env", str);
    }

    /* renamed from: c */
    public static boolean m2349c(Context context) {
        String a = C1090a.m1807a(context, "vkeyid_settings", "log_switch");
        return a != null && "1".equals(a);
    }

    /* renamed from: d */
    public static String m2347d(Context context) {
        return C1090a.m1807a(context, "vkeyid_settings", "dynamic_key");
    }

    /* renamed from: d */
    public static void m2346d(Context context, String str) {
        m2353a(context, "agent_switch", str);
    }

    /* renamed from: e */
    public static String m2345e(Context context) {
        return C1090a.m1807a(context, "vkeyid_settings", "apse_degrade");
    }

    /* renamed from: e */
    public static void m2344e(Context context, String str) {
        m2353a(context, "dynamic_key", str);
    }

    /* renamed from: f */
    public static String m2343f(Context context) {
        String str;
        SharedPreferences.Editor edit;
        synchronized (C0970h.class) {
            if (C1081a.m1891a(f208a)) {
                String a = C1094e.m1801a(context, "alipay_vkey_random", "random", "");
                f208a = a;
                if (C1081a.m1891a(a)) {
                    f208a = C1083b.m1879a(UUID.randomUUID().toString());
                    String str2 = f208a;
                    if (!(str2 == null || (edit = context.getSharedPreferences("alipay_vkey_random", 0).edit()) == null)) {
                        edit.putString("random", str2);
                        edit.commit();
                    }
                }
            }
            str = f208a;
        }
        return str;
    }

    /* renamed from: f */
    public static void m2342f(Context context, String str) {
        m2353a(context, "webrtc_url", str);
    }

    /* renamed from: g */
    public static void m2341g(Context context, String str) {
        m2353a(context, "apse_degrade", str);
    }

    /* renamed from: h */
    public static long m2340h(Context context, String str) {
        try {
            String a = C1090a.m1807a(context, "vkeyid_settings", "vkey_valid" + str);
            if (C1081a.m1891a(a)) {
                return 0L;
            }
            return Long.parseLong(a);
        } catch (Throwable unused) {
            return 0L;
        }
    }
}
