package com.blankj.utilcode.util;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import android.support.annotation.AbstractC0208af;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

@SuppressLint({"ApplySharedPref"})
/* renamed from: com.blankj.utilcode.util.ar */
/* loaded from: classes3.dex */
public final class C3639ar {

    /* renamed from: a */
    private static final Map<String, C3639ar> f10959a = new HashMap();

    /* renamed from: b */
    private SharedPreferences f10960b;

    /* renamed from: a */
    public static C3639ar m59096a() {
        return m59091a("", 0);
    }

    /* renamed from: a */
    public static C3639ar m59095a(int i) {
        return m59091a("", i);
    }

    /* renamed from: a */
    public static C3639ar m59094a(String str) {
        return m59091a(str, 0);
    }

    /* renamed from: a */
    public static C3639ar m59091a(String str, int i) {
        if (m59062j(str)) {
            str = "spUtils";
        }
        C3639ar arVar = f10959a.get(str);
        if (arVar == null) {
            synchronized (C3639ar.class) {
                arVar = f10959a.get(str);
                if (arVar == null) {
                    arVar = new C3639ar(str, i);
                    f10959a.put(str, arVar);
                }
            }
        }
        return arVar;
    }

    private C3639ar(String str) {
        this.f10960b = Utils.m59791a().getSharedPreferences(str, 0);
    }

    private C3639ar(String str, int i) {
        this.f10960b = Utils.m59791a().getSharedPreferences(str, i);
    }

    /* renamed from: a */
    public void m59087a(@AbstractC0208af String str, String str2) {
        if (str != null) {
            m59086a(str, str2, false);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m59086a(@AbstractC0208af String str, String str2, boolean z) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (z) {
            this.f10960b.edit().putString(str, str2).commit();
        } else {
            this.f10960b.edit().putString(str, str2).apply();
        }
    }

    /* renamed from: b */
    public String m59079b(@AbstractC0208af String str) {
        if (str != null) {
            return m59075b(str, "");
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public String m59075b(@AbstractC0208af String str, String str2) {
        if (str != null) {
            return this.f10960b.getString(str, str2);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public void m59077b(@AbstractC0208af String str, int i) {
        if (str != null) {
            m59090a(str, i, false);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m59090a(@AbstractC0208af String str, int i, boolean z) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (z) {
            this.f10960b.edit().putInt(str, i).commit();
        } else {
            this.f10960b.edit().putInt(str, i).apply();
        }
    }

    /* renamed from: c */
    public int m59071c(@AbstractC0208af String str) {
        if (str != null) {
            return m59070c(str, -1);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: c */
    public int m59070c(@AbstractC0208af String str, int i) {
        if (str != null) {
            return this.f10960b.getInt(str, i);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m59089a(@AbstractC0208af String str, long j) {
        if (str != null) {
            m59088a(str, j, false);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m59088a(@AbstractC0208af String str, long j, boolean z) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (z) {
            this.f10960b.edit().putLong(str, j).commit();
        } else {
            this.f10960b.edit().putLong(str, j).apply();
        }
    }

    /* renamed from: d */
    public long m59068d(@AbstractC0208af String str) {
        if (str != null) {
            return m59076b(str, -1L);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public long m59076b(@AbstractC0208af String str, long j) {
        if (str != null) {
            return this.f10960b.getLong(str, j);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m59093a(@AbstractC0208af String str, float f) {
        if (str != null) {
            m59092a(str, f, false);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m59092a(@AbstractC0208af String str, float f, boolean z) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (z) {
            this.f10960b.edit().putFloat(str, f).commit();
        } else {
            this.f10960b.edit().putFloat(str, f).apply();
        }
    }

    /* renamed from: e */
    public float m59067e(@AbstractC0208af String str) {
        if (str != null) {
            return m59078b(str, -1.0f);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public float m59078b(@AbstractC0208af String str, float f) {
        if (str != null) {
            return this.f10960b.getFloat(str, f);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m59083a(@AbstractC0208af String str, boolean z) {
        if (str != null) {
            m59082a(str, z, false);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m59082a(@AbstractC0208af String str, boolean z, boolean z2) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (z2) {
            this.f10960b.edit().putBoolean(str, z).commit();
        } else {
            this.f10960b.edit().putBoolean(str, z).apply();
        }
    }

    /* renamed from: f */
    public boolean m59066f(@AbstractC0208af String str) {
        if (str != null) {
            return m59073b(str, false);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public boolean m59073b(@AbstractC0208af String str, boolean z) {
        if (str != null) {
            return this.f10960b.getBoolean(str, z);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m59085a(@AbstractC0208af String str, Set<String> set) {
        if (str != null) {
            m59084a(str, set, false);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m59084a(@AbstractC0208af String str, Set<String> set, boolean z) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (z) {
            this.f10960b.edit().putStringSet(str, set).commit();
        } else {
            this.f10960b.edit().putStringSet(str, set).apply();
        }
    }

    /* renamed from: g */
    public Set<String> m59065g(@AbstractC0208af String str) {
        if (str != null) {
            return m59074b(str, Collections.emptySet());
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public Set<String> m59074b(@AbstractC0208af String str, Set<String> set) {
        if (str != null) {
            return this.f10960b.getStringSet(str, set);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public Map<String, ?> m59080b() {
        return this.f10960b.getAll();
    }

    /* renamed from: h */
    public boolean m59064h(@AbstractC0208af String str) {
        if (str != null) {
            return this.f10960b.contains(str);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: i */
    public void m59063i(@AbstractC0208af String str) {
        if (str != null) {
            m59069c(str, false);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: c */
    public void m59069c(@AbstractC0208af String str, boolean z) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (z) {
            this.f10960b.edit().remove(str).commit();
        } else {
            this.f10960b.edit().remove(str).apply();
        }
    }

    /* renamed from: c */
    public void m59072c() {
        m59081a(false);
    }

    /* renamed from: a */
    public void m59081a(boolean z) {
        if (z) {
            this.f10960b.edit().clear().commit();
        } else {
            this.f10960b.edit().clear().apply();
        }
    }

    /* renamed from: j */
    private static boolean m59062j(String str) {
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
