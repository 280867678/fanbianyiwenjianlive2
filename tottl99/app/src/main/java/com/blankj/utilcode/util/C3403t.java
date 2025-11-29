package com.blankj.utilcode.util;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

@SuppressLint({"ApplySharedPref"})
/* renamed from: com.blankj.utilcode.util.t */
/* loaded from: classes.dex */
public final class C3403t {

    /* renamed from: a */
    private static final Map<String, C3403t> f13812a = new HashMap();

    /* renamed from: b */
    private SharedPreferences f13813b;

    private C3403t(String str, int i) {
        this.f13813b = C3347a0.m15347a().getSharedPreferences(str, i);
    }

    /* renamed from: a */
    public static C3403t m15599a(String str) {
        return m15600b(str, 0);
    }

    /* renamed from: b */
    public static C3403t m15600b(String str, int i) {
        if (m15601e(str)) {
            str = "spUtils";
        }
        Map<String, C3403t> map = f13812a;
        C3403t c3403t = map.get(str);
        if (c3403t == null) {
            synchronized (C3403t.class) {
                c3403t = map.get(str);
                if (c3403t == null) {
                    c3403t = new C3403t(str, i);
                    map.put(str, c3403t);
                }
            }
        }
        return c3403t;
    }

    /* renamed from: e */
    private static boolean m15601e(String str) {
        if (str == null) {
            return true;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!Character.isWhitespace(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: c */
    public String mo12693c(String str) {
        Objects.requireNonNull(str, "Argument 'key' of type String (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        return mo12694d(str, "");
    }

    /* renamed from: d */
    public String mo12694d(String str, String str2) {
        Objects.requireNonNull(str, "Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        return this.f13813b.getString(str, str2);
    }

    /* renamed from: f */
    public void mo12695f(String str) {
        Objects.requireNonNull(str, "Argument 'key' of type String (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        mo12696g(str, false);
    }

    /* renamed from: g */
    public void mo12696g(String str, boolean z) {
        Objects.requireNonNull(str, "Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        if (z) {
            this.f13813b.edit().remove(str).commit();
        } else {
            this.f13813b.edit().remove(str).apply();
        }
    }
}
