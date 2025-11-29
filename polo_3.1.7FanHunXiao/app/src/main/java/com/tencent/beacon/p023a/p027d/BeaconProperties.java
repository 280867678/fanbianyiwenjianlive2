package com.tencent.beacon.p023a.p027d;

import android.content.Context;
import android.content.SharedPreferences;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.tencent.beacon.p023a.p025b.AttaReport;
import com.tencent.beacon.p023a.p026c.AppInfo;
import com.tencent.beacon.p023a.p026c.BeaconInfo;
import com.tencent.beacon.p023a.p028e.ELog;
import com.tencent.beacon.p023a.p028e.StrictMode;
import java.io.IOException;
import java.util.Map;
import java.util.Set;

/* renamed from: com.tencent.beacon.a.d.a */
/* loaded from: classes2.dex */
public class BeaconProperties implements SharedPreferences {

    /* renamed from: a */
    public static volatile BeaconProperties f9867a;

    /* renamed from: b */
    public boolean f9868b;

    /* renamed from: c */
    public PropertiesFile f9869c;

    /* renamed from: d */
    public SharedPreferences$EditorC3270a f9870d;

    /* renamed from: e */
    public SharedPreferences f9871e;

    /* compiled from: BeaconProperties.java */
    /* renamed from: com.tencent.beacon.a.d.a$a */
    /* loaded from: classes2.dex */
    public static class SharedPreferences$EditorC3270a implements SharedPreferences.Editor {

        /* renamed from: a */
        public PropertiesFile f9872a;

        public SharedPreferences$EditorC3270a(PropertiesFile gVar) {
            this.f9872a = gVar;
        }

        @Override // android.content.SharedPreferences.Editor
        public void apply() {
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor clear() {
            this.f9872a.m12964a();
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public boolean commit() {
            return true;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putBoolean(@NonNull String str, boolean z) {
            this.f9872a.m12947b(str, Boolean.valueOf(z));
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putFloat(@NonNull String str, float f) {
            this.f9872a.m12947b(str, Float.valueOf(f));
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putInt(@NonNull String str, int i) {
            this.f9872a.m12947b(str, Integer.valueOf(i));
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putLong(@NonNull String str, long j) {
            this.f9872a.m12947b(str, Long.valueOf(j));
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putString(@NonNull String str, @NonNull String str2) {
            this.f9872a.m12947b(str, str2);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putStringSet(@NonNull String str, @NonNull Set<String> set) {
            this.f9872a.m12946b(str, (Set) set);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor remove(String str) {
            this.f9872a.m12948b(str);
            return this;
        }
    }

    /* renamed from: a */
    public static BeaconProperties m12967a() {
        if (f9867a == null) {
            synchronized (BeaconProperties.class) {
                if (f9867a == null) {
                    f9867a = new BeaconProperties();
                }
            }
        }
        return f9867a;
    }

    @Override // android.content.SharedPreferences
    public boolean contains(String str) {
        return this.f9869c.m12957a(str);
    }

    @Override // android.content.SharedPreferences
    public Map<String, ?> getAll() {
        return this.f9869c.m12951b();
    }

    @Override // android.content.SharedPreferences
    public boolean getBoolean(@NonNull String str, boolean z) {
        return ((Boolean) m12965a(str, Boolean.valueOf(z))).booleanValue();
    }

    @Override // android.content.SharedPreferences
    public float getFloat(@NonNull String str, float f) {
        return ((Number) m12965a(str, Float.valueOf(f))).floatValue();
    }

    @Override // android.content.SharedPreferences
    public int getInt(@NonNull String str, int i) {
        return ((Number) m12965a(str, Integer.valueOf(i))).intValue();
    }

    @Override // android.content.SharedPreferences
    public long getLong(@NonNull String str, long j) {
        return ((Number) m12965a(str, Long.valueOf(j))).longValue();
    }

    @Override // android.content.SharedPreferences
    public String getString(@NonNull String str, @NonNull String str2) {
        return (String) m12965a(str, str2);
    }

    @Override // android.content.SharedPreferences
    public Set<String> getStringSet(@NonNull String str, @Nullable Set<String> set) {
        return !this.f9868b ? set : this.f9869c.m12955a(str, (Set) set);
    }

    @Override // android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
    }

    @Override // android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
    }

    @Override // android.content.SharedPreferences
    public SharedPreferences$EditorC3270a edit() {
        if (!this.f9868b) {
            StrictMode.m12890a("BeaconProperties has not init!");
            m12966a(BeaconInfo.m13006d().m13008c());
        }
        return this.f9870d;
    }

    /* renamed from: a */
    public synchronized void m12966a(Context context) {
        if (!this.f9868b && context != null) {
            try {
                String replace = AppInfo.m13025c(context).replace(context.getPackageName(), "");
                StringBuilder sb = new StringBuilder();
                sb.append("prop_");
                sb.append(replace);
                this.f9869c = PropertiesFile.m12962a(context, sb.toString());
                this.f9870d = new SharedPreferences$EditorC3270a(this.f9869c);
                this.f9868b = true;
            } catch (IOException e) {
                ELog.m12908a(e);
                AttaReport.m13056b().m13059a("504", "[properties] PropertiesFile create error!", e);
                this.f9868b = false;
            }
        }
    }

    /* renamed from: a */
    private <T> Object m12965a(@NonNull String str, T t) {
        if (!this.f9868b) {
            return t;
        }
        Object a = this.f9869c.m12956a(str, (String) t);
        if (a == null || a == t) {
            Context c = BeaconInfo.m13006d().m13008c();
            if (this.f9871e == null) {
                this.f9871e = c.getSharedPreferences("DENGTA_META", 0);
            }
            if (t instanceof Boolean) {
                a = Boolean.valueOf(this.f9871e.getBoolean(str, ((Boolean) t).booleanValue()));
            } else if (t instanceof String) {
                a = this.f9871e.getString(str, (String) t);
            } else if (t instanceof Integer) {
                a = Integer.valueOf(this.f9871e.getInt(str, ((Integer) t).intValue()));
            } else if (t instanceof Long) {
                a = Long.valueOf(this.f9871e.getLong(str, ((Long) t).longValue()));
            } else if (t instanceof Float) {
                a = Float.valueOf(this.f9871e.getFloat(str, ((Float) t).floatValue()));
            }
            if (!(a == null || a == t)) {
                this.f9869c.m12947b(str, a);
            }
        }
        return a == null ? t : a;
    }
}
