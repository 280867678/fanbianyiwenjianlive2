package com.tencent.beacon.a.d;

import android.content.Context;
import android.content.SharedPreferences;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.tencent.beacon.a.b.d;
import com.tencent.beacon.a.c.b;
import com.tencent.beacon.a.c.c;
import com.tencent.beacon.a.e.e;
import java.io.IOException;
import java.util.Map;
import java.util.Set;

/* compiled from: BeaconProperties.java */
/* loaded from: classes2.dex */
public class a implements SharedPreferences {

    /* renamed from: a  reason: collision with root package name */
    public static volatile a f5959a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f5960b;

    /* renamed from: c  reason: collision with root package name */
    public g f5961c;

    /* renamed from: d  reason: collision with root package name */
    public SharedPreferences$EditorC0039a f5962d;

    /* renamed from: e  reason: collision with root package name */
    public SharedPreferences f5963e;

    /* compiled from: BeaconProperties.java */
    /* renamed from: com.tencent.beacon.a.d.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static class SharedPreferences$EditorC0039a implements SharedPreferences.Editor {

        /* renamed from: a  reason: collision with root package name */
        public g f5964a;

        public SharedPreferences$EditorC0039a(g gVar) {
            this.f5964a = gVar;
        }

        @Override // android.content.SharedPreferences.Editor
        public void apply() {
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor clear() {
            this.f5964a.a();
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public boolean commit() {
            return true;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putBoolean(@NonNull String str, boolean z) {
            this.f5964a.b(str, Boolean.valueOf(z));
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putFloat(@NonNull String str, float f2) {
            this.f5964a.b(str, Float.valueOf(f2));
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putInt(@NonNull String str, int i2) {
            this.f5964a.b(str, Integer.valueOf(i2));
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putLong(@NonNull String str, long j) {
            this.f5964a.b(str, Long.valueOf(j));
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putString(@NonNull String str, @NonNull String str2) {
            this.f5964a.b(str, str2);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putStringSet(@NonNull String str, @NonNull Set<String> set) {
            this.f5964a.b(str, (Set) set);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor remove(String str) {
            this.f5964a.b(str);
            return this;
        }
    }

    public static a a() {
        if (f5959a == null) {
            synchronized (a.class) {
                if (f5959a == null) {
                    f5959a = new a();
                }
            }
        }
        return f5959a;
    }

    @Override // android.content.SharedPreferences
    public boolean contains(String str) {
        return this.f5961c.a(str);
    }

    @Override // android.content.SharedPreferences
    public Map<String, ?> getAll() {
        return this.f5961c.b();
    }

    @Override // android.content.SharedPreferences
    public boolean getBoolean(@NonNull String str, boolean z) {
        return ((Boolean) a(str, Boolean.valueOf(z))).booleanValue();
    }

    @Override // android.content.SharedPreferences
    public float getFloat(@NonNull String str, float f2) {
        return ((Number) a(str, Float.valueOf(f2))).floatValue();
    }

    @Override // android.content.SharedPreferences
    public int getInt(@NonNull String str, int i2) {
        return ((Number) a(str, Integer.valueOf(i2))).intValue();
    }

    @Override // android.content.SharedPreferences
    public long getLong(@NonNull String str, long j) {
        return ((Number) a(str, Long.valueOf(j))).longValue();
    }

    @Override // android.content.SharedPreferences
    public String getString(@NonNull String str, @NonNull String str2) {
        return (String) a(str, str2);
    }

    @Override // android.content.SharedPreferences
    public Set<String> getStringSet(@NonNull String str, @Nullable Set<String> set) {
        return !this.f5960b ? set : this.f5961c.a(str, (Set) set);
    }

    @Override // android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
    }

    @Override // android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
    }

    @Override // android.content.SharedPreferences
    public SharedPreferences$EditorC0039a edit() {
        if (!this.f5960b) {
            e.a("BeaconProperties has not init!");
            a(c.d().c());
        }
        return this.f5962d;
    }

    public synchronized void a(Context context) {
        if (!this.f5960b && context != null) {
            try {
                String replace = b.c(context).replace(context.getPackageName(), "");
                StringBuilder sb = new StringBuilder();
                sb.append("prop_");
                sb.append(replace);
                this.f5961c = g.a(context, sb.toString());
                this.f5962d = new SharedPreferences$EditorC0039a(this.f5961c);
                this.f5960b = true;
            } catch (IOException e2) {
                com.tencent.beacon.a.e.c.a(e2);
                d.b().a("504", "[properties] PropertiesFile create error!", e2);
                this.f5960b = false;
            }
        }
    }

    private <T> Object a(@NonNull String str, T t) {
        if (!this.f5960b) {
            return t;
        }
        Object a2 = this.f5961c.a(str, (String) t);
        if (a2 == null || a2 == t) {
            Context c2 = c.d().c();
            if (this.f5963e == null) {
                this.f5963e = c2.getSharedPreferences("DENGTA_META", 0);
            }
            if (t instanceof Boolean) {
                a2 = Boolean.valueOf(this.f5963e.getBoolean(str, ((Boolean) t).booleanValue()));
            } else if (t instanceof String) {
                a2 = this.f5963e.getString(str, (String) t);
            } else if (t instanceof Integer) {
                a2 = Integer.valueOf(this.f5963e.getInt(str, ((Integer) t).intValue()));
            } else if (t instanceof Long) {
                a2 = Long.valueOf(this.f5963e.getLong(str, ((Long) t).longValue()));
            } else if (t instanceof Float) {
                a2 = Float.valueOf(this.f5963e.getFloat(str, ((Float) t).floatValue()));
            }
            if (!(a2 == null || a2 == t)) {
                this.f5961c.b(str, a2);
            }
        }
        return a2 == null ? t : a2;
    }
}
