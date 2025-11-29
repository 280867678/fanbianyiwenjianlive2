package com.kuaishou.weapon.p0;

import android.content.Context;
import android.content.SharedPreferences;

/* renamed from: com.kuaishou.weapon.p0.ʽﹶ  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C0161 {

    /* renamed from: ʽ  reason: contains not printable characters */
    public static final String f341 = "plc001_t_re";

    /* renamed from: ʾ  reason: contains not printable characters */
    public static final String f342 = "wlpauct2";

    /* renamed from: ʿ  reason: contains not printable characters */
    public static final String f343 = "plc001_pd_ptip_pi";

    /* renamed from: ˆ  reason: contains not printable characters */
    public static final String f344 = "wiipaot";

    /* renamed from: ˈ  reason: contains not printable characters */
    public static final int f345 = 1;

    /* renamed from: ˉ  reason: contains not printable characters */
    public static final String f346 = "a1_p_s_p_s";

    /* renamed from: ˊ  reason: contains not printable characters */
    public static final String f347 = "a1_p_s_p_s_c_b";

    /* renamed from: ˋ  reason: contains not printable characters */
    public static C0161 f348;

    /* renamed from: ʻ  reason: contains not printable characters */
    public SharedPreferences f349;

    /* renamed from: ʼ  reason: contains not printable characters */
    public SharedPreferences.Editor f350;

    public C0161(Context context) {
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences(C0224.f714, 4);
            this.f349 = sharedPreferences;
            this.f350 = sharedPreferences.edit();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public static C0161 m1792() {
        return f348;
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public static synchronized C0161 m1793(Context context) {
        C0161 c0161;
        synchronized (C0161.class) {
            try {
                if (f348 == null) {
                    f348 = new C0161(context);
                }
                c0161 = f348;
            } catch (Exception unused) {
                return null;
            }
        }
        return c0161;
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public int m1794(String str, int i) {
        try {
            return this.f349.getInt(str, i);
        } catch (Throwable unused) {
            return i;
        }
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public String m1795(String str, String str2) {
        return this.f349.getString(str, str2);
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public void m1796(String str, int i, boolean z) {
        try {
            this.f350.putInt(str, i);
            if (!z) {
                return;
            }
            this.f350.apply();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public void m1797(String str, long j, boolean z) {
        try {
            this.f350.putLong(str, j);
            if (!z) {
                return;
            }
            this.f350.apply();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public void m1798(String str, Boolean bool, boolean z) {
        try {
            SharedPreferences.Editor editor = this.f350;
            if (editor == null) {
                return;
            }
            editor.putBoolean(str, bool.booleanValue());
            if (!z) {
                return;
            }
            this.f350.apply();
        } catch (Exception unused) {
        }
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public boolean m1799(String str) {
        return this.f349.getBoolean(str, false);
    }

    /* renamed from: ʼ  reason: contains not printable characters */
    public long m1800(String str) {
        return this.f349.getLong(str, 0L);
    }

    /* renamed from: ʼ  reason: contains not printable characters */
    public void m1801(String str, String str2) {
        try {
            this.f350.putString(str, str2);
            this.f350.apply();
        } catch (Exception unused) {
        }
    }
}
