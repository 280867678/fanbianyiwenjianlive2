package com.alipay.apmobilesecuritysdk.p186e;

import android.content.Context;
import android.content.SharedPreferences;
import cn.jiguang.internal.JConstants;
import com.alipay.p188b.p189a.p190a.p191a.C1831a;
import com.alipay.p188b.p189a.p190a.p191a.p192a.C1833b;
import com.alipay.p188b.p189a.p190a.p194c.C1840a;
import com.alipay.p188b.p189a.p190a.p194c.C1844e;
import java.util.UUID;

/* renamed from: com.alipay.apmobilesecuritysdk.e.h */
/* loaded from: classes.dex */
public class C1824h {

    /* renamed from: a */
    private static String f8077a = "";

    /* renamed from: a */
    public static long m16667a(Context context) {
        String a = C1840a.m16531a(context, "vkeyid_settings", "update_time_interval");
        if (!C1831a.m16617b(a)) {
            return JConstants.DAY;
        }
        try {
            return Long.parseLong(a);
        } catch (Exception unused) {
            return JConstants.DAY;
        }
    }

    /* renamed from: a */
    public static void m16666a(Context context, String str) {
        m16664a(context, "update_time_interval", str);
    }

    /* renamed from: a */
    public static void m16665a(Context context, String str, long j) {
        C1840a.m16530a(context, "vkeyid_settings", "vkey_valid" + str, String.valueOf(j));
    }

    /* renamed from: a */
    private static void m16664a(Context context, String str, String str2) {
        C1840a.m16530a(context, "vkeyid_settings", str, str2);
    }

    /* renamed from: a */
    public static void m16663a(Context context, boolean z) {
        m16664a(context, "log_switch", z ? "1" : "0");
    }

    /* renamed from: b */
    public static String m16662b(Context context) {
        return C1840a.m16531a(context, "vkeyid_settings", "last_apdid_env");
    }

    /* renamed from: b */
    public static void m16661b(Context context, String str) {
        m16664a(context, "last_machine_boot_time", str);
    }

    /* renamed from: c */
    public static void m16659c(Context context, String str) {
        m16664a(context, "last_apdid_env", str);
    }

    /* renamed from: c */
    public static boolean m16660c(Context context) {
        String a = C1840a.m16531a(context, "vkeyid_settings", "log_switch");
        return a != null && "1".equals(a);
    }

    /* renamed from: d */
    public static String m16658d(Context context) {
        return C1840a.m16531a(context, "vkeyid_settings", "dynamic_key");
    }

    /* renamed from: d */
    public static void m16657d(Context context, String str) {
        m16664a(context, "agent_switch", str);
    }

    /* renamed from: e */
    public static String m16656e(Context context) {
        return C1840a.m16531a(context, "vkeyid_settings", "apse_degrade");
    }

    /* renamed from: e */
    public static void m16655e(Context context, String str) {
        m16664a(context, "dynamic_key", str);
    }

    /* renamed from: f */
    public static String m16654f(Context context) {
        String str;
        SharedPreferences.Editor edit;
        synchronized (C1824h.class) {
            if (C1831a.m16621a(f8077a)) {
                String a = C1844e.m16525a(context, "alipay_vkey_random", "random", "");
                f8077a = a;
                if (C1831a.m16621a(a)) {
                    f8077a = C1833b.m16609a(UUID.randomUUID().toString());
                    String str2 = f8077a;
                    if (!(str2 == null || (edit = context.getSharedPreferences("alipay_vkey_random", 0).edit()) == null)) {
                        edit.putString("random", str2);
                        edit.commit();
                    }
                }
            }
            str = f8077a;
        }
        return str;
    }

    /* renamed from: f */
    public static void m16653f(Context context, String str) {
        m16664a(context, "webrtc_url", str);
    }

    /* renamed from: g */
    public static void m16652g(Context context, String str) {
        m16664a(context, "apse_degrade", str);
    }

    /* renamed from: h */
    public static long m16651h(Context context, String str) {
        try {
            String a = C1840a.m16531a(context, "vkeyid_settings", "vkey_valid" + str);
            if (C1831a.m16621a(a)) {
                return 0L;
            }
            return Long.parseLong(a);
        } catch (Throwable unused) {
            return 0L;
        }
    }
}
