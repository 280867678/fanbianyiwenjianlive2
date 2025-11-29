package com.blankj.utilcode.util;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: SPUtils.java */
@SuppressLint({"ApplySharedPref"})
/* loaded from: classes.dex */
public final class u0 {

    /* renamed from: b  reason: collision with root package name */
    private static final Map<String, u0> f3639b = new HashMap();

    /* renamed from: a  reason: collision with root package name */
    private SharedPreferences f3640a;

    private u0(String str) {
        this.f3640a = g1.a().getSharedPreferences(str, 0);
    }

    public static u0 a(int i) {
        return c("", i);
    }

    public static u0 c() {
        return c("", 0);
    }

    public static u0 i(String str) {
        return c(str, 0);
    }

    private static boolean j(String str) {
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

    public void b(@NonNull String str, String str2) {
        if (str != null) {
            a(str, str2, false);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public int d(@NonNull String str) {
        if (str != null) {
            return a(str, -1);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public long e(@NonNull String str) {
        if (str != null) {
            return a(str, -1L);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public String f(@NonNull String str) {
        if (str != null) {
            return a(str, "");
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public Set<String> g(@NonNull String str) {
        if (str != null) {
            return a(str, Collections.emptySet());
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public void h(@NonNull String str) {
        if (str != null) {
            c(str, false);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static u0 c(String str, int i) {
        if (j(str)) {
            str = "spUtils";
        }
        u0 u0Var = f3639b.get(str);
        if (u0Var == null) {
            synchronized (u0.class) {
                u0Var = f3639b.get(str);
                if (u0Var == null) {
                    u0Var = new u0(str, i);
                    f3639b.put(str, u0Var);
                }
            }
        }
        return u0Var;
    }

    public void a(@NonNull String str, String str2, boolean z) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (z) {
            this.f3640a.edit().putString(str, str2).commit();
        } else {
            this.f3640a.edit().putString(str, str2).apply();
        }
    }

    private u0(String str, int i) {
        this.f3640a = g1.a().getSharedPreferences(str, i);
    }

    public void b(@NonNull String str, int i) {
        if (str != null) {
            a(str, i, false);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public String a(@NonNull String str, String str2) {
        if (str != null) {
            return this.f3640a.getString(str, str2);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public void b(@NonNull String str, long j) {
        if (str != null) {
            a(str, j, false);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public void a(@NonNull String str, int i, boolean z) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (z) {
            this.f3640a.edit().putInt(str, i).commit();
        } else {
            this.f3640a.edit().putInt(str, i).apply();
        }
    }

    public void b(@NonNull String str, float f) {
        if (str != null) {
            a(str, f, false);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public void b(@NonNull String str, boolean z) {
        if (str != null) {
            a(str, z, false);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public float c(@NonNull String str) {
        if (str != null) {
            return a(str, -1.0f);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public int a(@NonNull String str, int i) {
        if (str != null) {
            return this.f3640a.getInt(str, i);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public boolean b(@NonNull String str) {
        if (str != null) {
            return a(str, false);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public void c(@NonNull String str, boolean z) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (z) {
            this.f3640a.edit().remove(str).commit();
        } else {
            this.f3640a.edit().remove(str).apply();
        }
    }

    public void a(@NonNull String str, long j, boolean z) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (z) {
            this.f3640a.edit().putLong(str, j).commit();
        } else {
            this.f3640a.edit().putLong(str, j).apply();
        }
    }

    public void b(@NonNull String str, Set<String> set) {
        if (str != null) {
            a(str, set, false);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public long a(@NonNull String str, long j) {
        if (str != null) {
            return this.f3640a.getLong(str, j);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public Map<String, ?> b() {
        return this.f3640a.getAll();
    }

    public void a(@NonNull String str, float f, boolean z) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (z) {
            this.f3640a.edit().putFloat(str, f).commit();
        } else {
            this.f3640a.edit().putFloat(str, f).apply();
        }
    }

    public float a(@NonNull String str, float f) {
        if (str != null) {
            return this.f3640a.getFloat(str, f);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public void a(@NonNull String str, boolean z, boolean z2) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (z2) {
            this.f3640a.edit().putBoolean(str, z).commit();
        } else {
            this.f3640a.edit().putBoolean(str, z).apply();
        }
    }

    public boolean a(@NonNull String str, boolean z) {
        if (str != null) {
            return this.f3640a.getBoolean(str, z);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public void a(@NonNull String str, Set<String> set, boolean z) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (z) {
            this.f3640a.edit().putStringSet(str, set).commit();
        } else {
            this.f3640a.edit().putStringSet(str, set).apply();
        }
    }

    public Set<String> a(@NonNull String str, Set<String> set) {
        if (str != null) {
            return this.f3640a.getStringSet(str, set);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public boolean a(@NonNull String str) {
        if (str != null) {
            return this.f3640a.contains(str);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public void a() {
        a(false);
    }

    public void a(boolean z) {
        if (z) {
            this.f3640a.edit().clear().commit();
        } else {
            this.f3640a.edit().clear().apply();
        }
    }
}
