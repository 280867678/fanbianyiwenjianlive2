package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.GuardedBy;
import androidx.p013b.ArrayMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.bv */
/* loaded from: classes.dex */
public final class C3485bv implements AbstractC3466bc {
    @GuardedBy("SharedPreferencesLoader.class")

    /* renamed from: a */
    private static final Map<String, C3485bv> f22037a = new ArrayMap();

    /* renamed from: b */
    private final SharedPreferences f22038b;

    /* renamed from: e */
    private volatile Map<String, ?> f22041e;

    /* renamed from: c */
    private final SharedPreferences.OnSharedPreferenceChangeListener f22039c = new SharedPreferences.OnSharedPreferenceChangeListener(this) { // from class: com.google.android.gms.internal.measurement.bu

        /* renamed from: a */
        private final C3485bv f22036a;

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.f22036a = this;
        }

        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
        public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
            this.f22036a.m20714a(sharedPreferences, str);
        }
    };

    /* renamed from: d */
    private final Object f22040d = new Object();
    @GuardedBy("this")

    /* renamed from: f */
    private final List<AbstractC3467bd> f22042f = new ArrayList();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C3485bv m20715a(Context context, String str) {
        C3485bv bvVar;
        SharedPreferences sharedPreferences;
        if (!((!C3461ay.m20756a() || str.startsWith("direct_boot:")) ? true : C3461ay.m20755a(context))) {
            return null;
        }
        synchronized (C3485bv.class) {
            bvVar = f22037a.get(str);
            if (bvVar == null) {
                if (str.startsWith("direct_boot:")) {
                    if (C3461ay.m20756a()) {
                        context = context.createDeviceProtectedStorageContext();
                    }
                    sharedPreferences = context.getSharedPreferences(str.substring(12), 0);
                } else {
                    sharedPreferences = context.getSharedPreferences(str, 0);
                }
                bvVar = new C3485bv(sharedPreferences);
                f22037a.put(str, bvVar);
            }
        }
        return bvVar;
    }

    private C3485bv(SharedPreferences sharedPreferences) {
        this.f22038b = sharedPreferences;
        this.f22038b.registerOnSharedPreferenceChangeListener(this.f22039c);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3466bc
    /* renamed from: a */
    public final Object mo20713a(String str) {
        Map<String, ?> map = this.f22041e;
        if (map == null) {
            synchronized (this.f22040d) {
                map = this.f22041e;
                if (map == null) {
                    map = this.f22038b.getAll();
                    this.f22041e = map;
                }
            }
        }
        if (map != null) {
            return map.get(str);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static synchronized void m20716a() {
        synchronized (C3485bv.class) {
            for (C3485bv bvVar : f22037a.values()) {
                bvVar.f22038b.unregisterOnSharedPreferenceChangeListener(bvVar.f22039c);
            }
            f22037a.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final /* synthetic */ void m20714a(SharedPreferences sharedPreferences, String str) {
        synchronized (this.f22040d) {
            this.f22041e = null;
            AbstractC3476bm.m20738a();
        }
        synchronized (this) {
            for (AbstractC3467bd bdVar : this.f22042f) {
                bdVar.m20752a();
            }
        }
    }
}
