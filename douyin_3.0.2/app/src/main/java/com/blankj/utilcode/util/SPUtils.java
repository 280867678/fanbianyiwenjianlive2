package com.blankj.utilcode.util;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

@SuppressLint({"ApplySharedPref"})
/* renamed from: com.blankj.utilcode.util.ap */
/* loaded from: classes.dex */
public final class SPUtils {

    /* renamed from: a */
    private static final Map<String, SPUtils> f11011a = new HashMap();

    /* renamed from: b */
    private SharedPreferences f11012b;

    /* renamed from: a */
    public static SPUtils m26867a() {
        return m26862a("", 0);
    }

    /* renamed from: a */
    public static SPUtils m26866a(int i) {
        return m26862a("", i);
    }

    /* renamed from: a */
    public static SPUtils m26865a(String str) {
        return m26862a(str, 0);
    }

    /* renamed from: a */
    public static SPUtils m26862a(String str, int i) {
        if (m26833j(str)) {
            str = "spUtils";
        }
        SPUtils apVar = f11011a.get(str);
        if (apVar == null) {
            synchronized (SPUtils.class) {
                apVar = f11011a.get(str);
                if (apVar == null) {
                    apVar = new SPUtils(str, i);
                    f11011a.put(str, apVar);
                }
            }
        }
        return apVar;
    }

    private SPUtils(String str) {
        this.f11012b = Utils.m27424a().getSharedPreferences(str, 0);
    }

    private SPUtils(String str, int i) {
        this.f11012b = Utils.m27424a().getSharedPreferences(str, i);
    }

    /* renamed from: a */
    public void m26858a(@NonNull String str, String str2) {
        if (str != null) {
            m26857a(str, str2, false);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m26857a(@NonNull String str, String str2, boolean z) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (z) {
            this.f11012b.edit().putString(str, str2).commit();
        } else {
            this.f11012b.edit().putString(str, str2).apply();
        }
    }

    /* renamed from: b */
    public String m26850b(@NonNull String str) {
        if (str != null) {
            return m26846b(str, "");
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public String m26846b(@NonNull String str, String str2) {
        if (str != null) {
            return this.f11012b.getString(str, str2);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public void m26848b(@NonNull String str, int i) {
        if (str != null) {
            m26861a(str, i, false);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m26861a(@NonNull String str, int i, boolean z) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (z) {
            this.f11012b.edit().putInt(str, i).commit();
        } else {
            this.f11012b.edit().putInt(str, i).apply();
        }
    }

    /* renamed from: c */
    public int m26842c(@NonNull String str) {
        if (str != null) {
            return m26841c(str, -1);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: c */
    public int m26841c(@NonNull String str, int i) {
        if (str != null) {
            return this.f11012b.getInt(str, i);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m26860a(@NonNull String str, long j) {
        if (str != null) {
            m26859a(str, j, false);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m26859a(@NonNull String str, long j, boolean z) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (z) {
            this.f11012b.edit().putLong(str, j).commit();
        } else {
            this.f11012b.edit().putLong(str, j).apply();
        }
    }

    /* renamed from: d */
    public long m26839d(@NonNull String str) {
        if (str != null) {
            return m26847b(str, -1L);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public long m26847b(@NonNull String str, long j) {
        if (str != null) {
            return this.f11012b.getLong(str, j);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m26864a(@NonNull String str, float f) {
        if (str != null) {
            m26863a(str, f, false);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m26863a(@NonNull String str, float f, boolean z) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (z) {
            this.f11012b.edit().putFloat(str, f).commit();
        } else {
            this.f11012b.edit().putFloat(str, f).apply();
        }
    }

    /* renamed from: e */
    public float m26838e(@NonNull String str) {
        if (str != null) {
            return m26849b(str, -1.0f);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public float m26849b(@NonNull String str, float f) {
        if (str != null) {
            return this.f11012b.getFloat(str, f);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m26854a(@NonNull String str, boolean z) {
        if (str != null) {
            m26853a(str, z, false);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m26853a(@NonNull String str, boolean z, boolean z2) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (z2) {
            this.f11012b.edit().putBoolean(str, z).commit();
        } else {
            this.f11012b.edit().putBoolean(str, z).apply();
        }
    }

    /* renamed from: f */
    public boolean m26837f(@NonNull String str) {
        if (str != null) {
            return m26844b(str, false);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public boolean m26844b(@NonNull String str, boolean z) {
        if (str != null) {
            return this.f11012b.getBoolean(str, z);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m26856a(@NonNull String str, Set<String> set) {
        if (str != null) {
            m26855a(str, set, false);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m26855a(@NonNull String str, Set<String> set, boolean z) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (z) {
            this.f11012b.edit().putStringSet(str, set).commit();
        } else {
            this.f11012b.edit().putStringSet(str, set).apply();
        }
    }

    /* renamed from: g */
    public Set<String> m26836g(@NonNull String str) {
        if (str != null) {
            return m26845b(str, Collections.emptySet());
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public Set<String> m26845b(@NonNull String str, Set<String> set) {
        if (str != null) {
            return this.f11012b.getStringSet(str, set);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public Map<String, ?> m26851b() {
        return this.f11012b.getAll();
    }

    /* renamed from: h */
    public boolean m26835h(@NonNull String str) {
        if (str != null) {
            return this.f11012b.contains(str);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: i */
    public void m26834i(@NonNull String str) {
        if (str != null) {
            m26840c(str, false);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: c */
    public void m26840c(@NonNull String str, boolean z) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (z) {
            this.f11012b.edit().remove(str).commit();
        } else {
            this.f11012b.edit().remove(str).apply();
        }
    }

    /* renamed from: c */
    public void m26843c() {
        m26852a(false);
    }

    /* renamed from: a */
    public void m26852a(boolean z) {
        if (z) {
            this.f11012b.edit().clear().commit();
        } else {
            this.f11012b.edit().clear().apply();
        }
    }

    /* renamed from: j */
    private static boolean m26833j(String str) {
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
