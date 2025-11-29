package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.GuardedBy;
import b.b.a;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class v1 implements c1 {
    @GuardedBy("SharedPreferencesLoader.class")
    private static final Map<String, v1> f = new a();

    /* renamed from: a  reason: collision with root package name */
    private final SharedPreferences f6337a;

    /* renamed from: d  reason: collision with root package name */
    private volatile Map<String, ?> f6340d;

    /* renamed from: b  reason: collision with root package name */
    private final SharedPreferences.OnSharedPreferenceChangeListener f6338b = new SharedPreferences.OnSharedPreferenceChangeListener(this) { // from class: com.google.android.gms.internal.measurement.u1

        /* renamed from: a  reason: collision with root package name */
        private final v1 f6327a;

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.f6327a = this;
        }

        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
        public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
            this.f6327a.a(sharedPreferences, str);
        }
    };

    /* renamed from: c  reason: collision with root package name */
    private final Object f6339c = new Object();
    @GuardedBy("this")
    private final List<d1> e = new ArrayList();

    private v1(SharedPreferences sharedPreferences) {
        this.f6337a = sharedPreferences;
        this.f6337a.registerOnSharedPreferenceChangeListener(this.f6338b);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static v1 a(Context context, String str) {
        v1 v1Var;
        SharedPreferences sharedPreferences;
        if (!((!y0.a() || str.startsWith("direct_boot:")) ? true : y0.a(context))) {
            return null;
        }
        synchronized (v1.class) {
            v1Var = f.get(str);
            if (v1Var == null) {
                if (str.startsWith("direct_boot:")) {
                    if (y0.a()) {
                        context = context.createDeviceProtectedStorageContext();
                    }
                    sharedPreferences = context.getSharedPreferences(str.substring(12), 0);
                } else {
                    sharedPreferences = context.getSharedPreferences(str, 0);
                }
                v1Var = new v1(sharedPreferences);
                f.put(str, v1Var);
            }
        }
        return v1Var;
    }

    @Override // com.google.android.gms.internal.measurement.c1
    public final Object a(String str) {
        Map<String, ?> map = this.f6340d;
        if (map == null) {
            synchronized (this.f6339c) {
                map = this.f6340d;
                if (map == null) {
                    map = this.f6337a.getAll();
                    this.f6340d = map;
                }
            }
        }
        if (map != null) {
            return map.get(str);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static synchronized void a() {
        synchronized (v1.class) {
            for (v1 v1Var : f.values()) {
                v1Var.f6337a.unregisterOnSharedPreferenceChangeListener(v1Var.f6338b);
            }
            f.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void a(SharedPreferences sharedPreferences, String str) {
        synchronized (this.f6339c) {
            this.f6340d = null;
            m1.c();
        }
        synchronized (this) {
            for (d1 d1Var : this.e) {
                d1Var.zza();
            }
        }
    }
}
