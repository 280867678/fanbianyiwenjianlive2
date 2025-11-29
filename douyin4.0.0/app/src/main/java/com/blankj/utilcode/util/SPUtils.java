package com.blankj.utilcode.util;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

@SuppressLint({"ApplySharedPref"})
/* renamed from: com.blankj.utilcode.util.at */
/* loaded from: classes.dex */
public final class SPUtils {

    /* renamed from: a */
    private static final Map<String, SPUtils> f12662a = new HashMap();

    /* renamed from: b */
    private SharedPreferences f12663b;

    /* renamed from: a */
    public static SPUtils m30422a() {
        return m30417a("", 0);
    }

    /* renamed from: a */
    public static SPUtils m30421a(int i) {
        return m30417a("", i);
    }

    /* renamed from: a */
    public static SPUtils m30420a(String str) {
        return m30417a(str, 0);
    }

    /* renamed from: a */
    public static SPUtils m30417a(String str, int i) {
        if (m30388j(str)) {
            str = "spUtils";
        }
        SPUtils atVar = f12662a.get(str);
        if (atVar == null) {
            synchronized (SPUtils.class) {
                atVar = f12662a.get(str);
                if (atVar == null) {
                    atVar = new SPUtils(str, i);
                    f12662a.put(str, atVar);
                }
            }
        }
        return atVar;
    }

    private SPUtils(String str) {
        this.f12663b = C1973bg.m29992a().getSharedPreferences(str, 0);
    }

    private SPUtils(String str, int i) {
        this.f12663b = C1973bg.m29992a().getSharedPreferences(str, i);
    }

    /* renamed from: a */
    public void m30413a(@NonNull String str, String str2) {
        if (str != null) {
            m30412a(str, str2, false);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m30412a(@NonNull String str, String str2, boolean z) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (z) {
            this.f12663b.edit().putString(str, str2).commit();
        } else {
            this.f12663b.edit().putString(str, str2).apply();
        }
    }

    /* renamed from: b */
    public String m30405b(@NonNull String str) {
        if (str != null) {
            return m30401b(str, "");
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public String m30401b(@NonNull String str, String str2) {
        if (str != null) {
            return this.f12663b.getString(str, str2);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public void m30403b(@NonNull String str, int i) {
        if (str != null) {
            m30416a(str, i, false);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m30416a(@NonNull String str, int i, boolean z) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (z) {
            this.f12663b.edit().putInt(str, i).commit();
        } else {
            this.f12663b.edit().putInt(str, i).apply();
        }
    }

    /* renamed from: c */
    public int m30397c(@NonNull String str) {
        if (str != null) {
            return m30396c(str, -1);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: c */
    public int m30396c(@NonNull String str, int i) {
        if (str != null) {
            return this.f12663b.getInt(str, i);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m30415a(@NonNull String str, long j) {
        if (str != null) {
            m30414a(str, j, false);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m30414a(@NonNull String str, long j, boolean z) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (z) {
            this.f12663b.edit().putLong(str, j).commit();
        } else {
            this.f12663b.edit().putLong(str, j).apply();
        }
    }

    /* renamed from: d */
    public long m30394d(@NonNull String str) {
        if (str != null) {
            return m30402b(str, -1L);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public long m30402b(@NonNull String str, long j) {
        if (str != null) {
            return this.f12663b.getLong(str, j);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m30419a(@NonNull String str, float f) {
        if (str != null) {
            m30418a(str, f, false);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m30418a(@NonNull String str, float f, boolean z) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (z) {
            this.f12663b.edit().putFloat(str, f).commit();
        } else {
            this.f12663b.edit().putFloat(str, f).apply();
        }
    }

    /* renamed from: e */
    public float m30393e(@NonNull String str) {
        if (str != null) {
            return m30404b(str, -1.0f);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public float m30404b(@NonNull String str, float f) {
        if (str != null) {
            return this.f12663b.getFloat(str, f);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m30409a(@NonNull String str, boolean z) {
        if (str != null) {
            m30408a(str, z, false);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m30408a(@NonNull String str, boolean z, boolean z2) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (z2) {
            this.f12663b.edit().putBoolean(str, z).commit();
        } else {
            this.f12663b.edit().putBoolean(str, z).apply();
        }
    }

    /* renamed from: f */
    public boolean m30392f(@NonNull String str) {
        if (str != null) {
            return m30399b(str, false);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public boolean m30399b(@NonNull String str, boolean z) {
        if (str != null) {
            return this.f12663b.getBoolean(str, z);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m30411a(@NonNull String str, Set<String> set) {
        if (str != null) {
            m30410a(str, set, false);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m30410a(@NonNull String str, Set<String> set, boolean z) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (z) {
            this.f12663b.edit().putStringSet(str, set).commit();
        } else {
            this.f12663b.edit().putStringSet(str, set).apply();
        }
    }

    /* renamed from: g */
    public Set<String> m30391g(@NonNull String str) {
        if (str != null) {
            return m30400b(str, Collections.emptySet());
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public Set<String> m30400b(@NonNull String str, Set<String> set) {
        if (str != null) {
            return this.f12663b.getStringSet(str, set);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public Map<String, ?> m30406b() {
        return this.f12663b.getAll();
    }

    /* renamed from: h */
    public boolean m30390h(@NonNull String str) {
        if (str != null) {
            return this.f12663b.contains(str);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: i */
    public void m30389i(@NonNull String str) {
        if (str != null) {
            m30395c(str, false);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: c */
    public void m30395c(@NonNull String str, boolean z) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (z) {
            this.f12663b.edit().remove(str).commit();
        } else {
            this.f12663b.edit().remove(str).apply();
        }
    }

    /* renamed from: c */
    public void m30398c() {
        m30407a(false);
    }

    /* renamed from: a */
    public void m30407a(boolean z) {
        if (z) {
            this.f12663b.edit().clear().commit();
        } else {
            this.f12663b.edit().clear().apply();
        }
    }

    /* renamed from: j */
    private static boolean m30388j(String str) {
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
}
