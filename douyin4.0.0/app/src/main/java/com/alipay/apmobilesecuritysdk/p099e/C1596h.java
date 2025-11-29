package com.alipay.apmobilesecuritysdk.p099e;

import android.content.Context;
import android.content.SharedPreferences;
import com.alipay.p101b.p102a.p103a.p104a.C1603a;
import com.alipay.p101b.p102a.p103a.p104a.p105a.C1605b;
import com.alipay.p101b.p102a.p103a.p107c.C1612a;
import com.alipay.p101b.p102a.p103a.p107c.C1616e;
import java.util.UUID;

/* renamed from: com.alipay.apmobilesecuritysdk.e.h */
/* loaded from: classes.dex */
public class C1596h {

    /* renamed from: a */
    private static String f11013a = "";

    /* renamed from: a */
    public static long m33004a(Context context) {
        String a = C1612a.m32874a(context, "vkeyid_settings", "update_time_interval");
        if (!C1603a.m32954b(a)) {
            return 86400000L;
        }
        try {
            return Long.parseLong(a);
        } catch (Exception unused) {
            return 86400000L;
        }
    }

    /* renamed from: a */
    public static void m33003a(Context context, String str) {
        m33001a(context, "update_time_interval", str);
    }

    /* renamed from: a */
    public static void m33002a(Context context, String str, long j) {
        C1612a.m32873a(context, "vkeyid_settings", "vkey_valid" + str, String.valueOf(j));
    }

    /* renamed from: a */
    private static void m33001a(Context context, String str, String str2) {
        C1612a.m32873a(context, "vkeyid_settings", str, str2);
    }

    /* renamed from: a */
    public static void m33000a(Context context, boolean z) {
        m33001a(context, "log_switch", z ? "1" : "0");
    }

    /* renamed from: b */
    public static String m32999b(Context context) {
        return C1612a.m32874a(context, "vkeyid_settings", "last_apdid_env");
    }

    /* renamed from: b */
    public static void m32998b(Context context, String str) {
        m33001a(context, "last_machine_boot_time", str);
    }

    /* renamed from: c */
    public static void m32996c(Context context, String str) {
        m33001a(context, "last_apdid_env", str);
    }

    /* renamed from: c */
    public static boolean m32997c(Context context) {
        String a = C1612a.m32874a(context, "vkeyid_settings", "log_switch");
        return a != null && "1".equals(a);
    }

    /* renamed from: d */
    public static String m32995d(Context context) {
        return C1612a.m32874a(context, "vkeyid_settings", "dynamic_key");
    }

    /* renamed from: d */
    public static void m32994d(Context context, String str) {
        m33001a(context, "agent_switch", str);
    }

    /* renamed from: e */
    public static String m32993e(Context context) {
        return C1612a.m32874a(context, "vkeyid_settings", "apse_degrade");
    }

    /* renamed from: e */
    public static void m32992e(Context context, String str) {
        m33001a(context, "dynamic_key", str);
    }

    /* renamed from: f */
    public static String m32991f(Context context) {
        String str;
        SharedPreferences.Editor edit;
        synchronized (C1596h.class) {
            if (C1603a.m32958a(f11013a)) {
                String a = C1616e.m32868a(context, "alipay_vkey_random", "random", "");
                f11013a = a;
                if (C1603a.m32958a(a)) {
                    f11013a = C1605b.m32946a(UUID.randomUUID().toString());
                    String str2 = f11013a;
                    if (!(str2 == null || (edit = context.getSharedPreferences("alipay_vkey_random", 0).edit()) == null)) {
                        edit.putString("random", str2);
                        edit.commit();
                    }
                }
            }
            str = f11013a;
        }
        return str;
    }

    /* renamed from: f */
    public static void m32990f(Context context, String str) {
        m33001a(context, "webrtc_url", str);
    }

    /* renamed from: g */
    public static void m32989g(Context context, String str) {
        m33001a(context, "apse_degrade", str);
    }

    /* renamed from: h */
    public static long m32988h(Context context, String str) {
        try {
            String a = C1612a.m32874a(context, "vkeyid_settings", "vkey_valid" + str);
            if (C1603a.m32958a(a)) {
                return 0L;
            }
            return Long.parseLong(a);
        } catch (Throwable unused) {
            return 0L;
        }
    }
}
