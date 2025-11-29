package androidx.work.impl.utils;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.utils.f */
/* loaded from: classes.dex */
public class Preferences {

    /* renamed from: a */
    private static final String f8503a = "androidx.work.util.preferences";

    /* renamed from: b */
    private static final String f8504b = "last_cancel_all_time_ms";

    /* renamed from: c */
    private static final String f8505c = "reschedule_needed";

    /* renamed from: d */
    private Context f8506d;

    /* renamed from: e */
    private SharedPreferences f8507e;

    public Preferences(@NonNull Context context) {
        this.f8506d = context;
    }

    @VisibleForTesting
    public Preferences(@NonNull SharedPreferences sharedPreferences) {
        this.f8507e = sharedPreferences;
    }

    /* renamed from: a */
    public long m30555a() {
        return m30550d().getLong(f8504b, 0L);
    }

    /* renamed from: b */
    public LiveData<Long> m30552b() {
        return new SharedPreferences$OnSharedPreferenceChangeListenerC1207a(m30550d());
    }

    /* renamed from: a */
    public void m30554a(long j) {
        m30550d().edit().putLong(f8504b, j).apply();
    }

    /* renamed from: c */
    public boolean m30551c() {
        return m30550d().getBoolean(f8505c, false);
    }

    /* renamed from: a */
    public void m30553a(boolean z) {
        m30550d().edit().putBoolean(f8505c, z).apply();
    }

    /* renamed from: d */
    private SharedPreferences m30550d() {
        SharedPreferences sharedPreferences;
        synchronized (Preferences.class) {
            if (this.f8507e == null) {
                this.f8507e = this.f8506d.getSharedPreferences(f8503a, 0);
            }
            sharedPreferences = this.f8507e;
        }
        return sharedPreferences;
    }

    /* compiled from: Preferences.java */
    /* renamed from: androidx.work.impl.utils.f$a */
    /* loaded from: classes.dex */
    private static class SharedPreferences$OnSharedPreferenceChangeListenerC1207a extends MutableLiveData<Long> implements SharedPreferences.OnSharedPreferenceChangeListener {

        /* renamed from: a */
        private SharedPreferences f8508a;

        /* renamed from: g */
        private long f8509g;

        SharedPreferences$OnSharedPreferenceChangeListenerC1207a(SharedPreferences sharedPreferences) {
            this.f8508a = sharedPreferences;
            this.f8509g = this.f8508a.getLong(Preferences.f8504b, 0L);
            mo33444a((SharedPreferences$OnSharedPreferenceChangeListenerC1207a) Long.valueOf(this.f8509g));
        }

        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
        public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
            if (Preferences.f8504b.equals(str)) {
                long j = sharedPreferences.getLong(str, 0L);
                if (this.f8509g != j) {
                    this.f8509g = j;
                    mo33388b((SharedPreferences$OnSharedPreferenceChangeListenerC1207a) Long.valueOf(this.f8509g));
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.lifecycle.LiveData
        /* renamed from: a */
        public void mo30549a() {
            super.mo30549a();
            this.f8508a.registerOnSharedPreferenceChangeListener(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.lifecycle.LiveData
        /* renamed from: d */
        public void mo30548d() {
            super.mo30548d();
            this.f8508a.unregisterOnSharedPreferenceChangeListener(this);
        }
    }
}
