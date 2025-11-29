package com.blankj.utilcode.util;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

@SuppressLint({"ApplySharedPref"})
/* renamed from: com.blankj.utilcode.util.t */
/* loaded from: classes.dex */
public final class C3494t {

    /* renamed from: a */
    private static final Map<String, C3494t> f13991a = new HashMap();

    /* renamed from: b */
    private SharedPreferences f13992b;

    private C3494t(String str, int i) {
        this.f13992b = C3438a0.m15386a().getSharedPreferences(str, i);
    }

    /* renamed from: a */
    public static C3494t m15138a(String str) {
        return m15137b(str, 0);
    }

    /* renamed from: b */
    public static C3494t m15137b(String str, int i) {
        if (m15134e(str)) {
            str = "spUtils";
        }
        Map<String, C3494t> map = f13991a;
        C3494t c3494t = map.get(str);
        if (c3494t == null) {
            synchronized (C3494t.class) {
                c3494t = map.get(str);
                if (c3494t == null) {
                    c3494t = new C3494t(str, i);
                    map.put(str, c3494t);
                }
            }
        }
        return c3494t;
    }

    /* renamed from: e */
    private static boolean m15134e(String str) {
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
    public String m15136c(String str) {
        Objects.requireNonNull(str, "Argument 'key' of type String (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        return m15135d(str, "");
    }

    /* renamed from: d */
    public String m15135d(String str, String str2) {
        Objects.requireNonNull(str, "Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        return this.f13992b.getString(str, str2);
    }

    /* renamed from: f */
    public void m15133f(String str) {
        Objects.requireNonNull(str, "Argument 'key' of type String (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        m15132g(str, false);
    }

    /* renamed from: g */
    public void m15132g(String str, boolean z) {
        Objects.requireNonNull(str, "Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        if (z) {
            this.f13992b.edit().remove(str).commit();
        } else {
            this.f13992b.edit().remove(str).apply();
        }
    }
}
