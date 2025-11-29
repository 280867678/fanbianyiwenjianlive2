package com.blankj.utilcode.util;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

@SuppressLint({"ApplySharedPref"})
/* renamed from: com.blankj.utilcode.util.t */
/* loaded from: classes.dex */
public final class C3421t {

    /* renamed from: a */
    private static final Map<String, C3421t> f13818a = new HashMap();

    /* renamed from: b */
    private SharedPreferences f13819b;

    private C3421t(String str, int i) {
        this.f13819b = C3365a0.m14476a().getSharedPreferences(str, i);
    }

    /* renamed from: a */
    public static C3421t m14227a(String str) {
        return m14226b(str, 0);
    }

    /* renamed from: b */
    public static C3421t m14226b(String str, int i) {
        if (m14223e(str)) {
            str = "spUtils";
        }
        Map<String, C3421t> map = f13818a;
        C3421t c3421t = map.get(str);
        if (c3421t == null) {
            synchronized (C3421t.class) {
                c3421t = map.get(str);
                if (c3421t == null) {
                    c3421t = new C3421t(str, i);
                    map.put(str, c3421t);
                }
            }
        }
        return c3421t;
    }

    /* renamed from: e */
    private static boolean m14223e(String str) {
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
    public String m14225c(String str) {
        Objects.requireNonNull(str, "Argument 'key' of type String (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        return m14224d(str, "");
    }

    /* renamed from: d */
    public String m14224d(String str, String str2) {
        Objects.requireNonNull(str, "Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        return this.f13819b.getString(str, str2);
    }

    /* renamed from: f */
    public void m14222f(String str) {
        Objects.requireNonNull(str, "Argument 'key' of type String (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        m14221g(str, false);
    }

    /* renamed from: g */
    public void m14221g(String str, boolean z) {
        Objects.requireNonNull(str, "Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        if (z) {
            this.f13819b.edit().remove(str).commit();
        } else {
            this.f13819b.edit().remove(str).apply();
        }
    }
}
