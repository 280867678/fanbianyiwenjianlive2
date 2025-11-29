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
public final class C3122bv implements AbstractC3103bc {
    @GuardedBy("SharedPreferencesLoader.class")

    /* renamed from: a */
    private static final Map<String, C3122bv> f20011a = new ArrayMap();

    /* renamed from: b */
    private final SharedPreferences f20012b;

    /* renamed from: e */
    private volatile Map<String, ?> f20015e;

    /* renamed from: c */
    private final SharedPreferences.OnSharedPreferenceChangeListener f20013c = new SharedPreferences.OnSharedPreferenceChangeListener(this) { // from class: com.google.android.gms.internal.measurement.bu

        /* renamed from: a */
        private final C3122bv f20010a;

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.f20010a = this;
        }

        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
        public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
            this.f20010a.m18129a(sharedPreferences, str);
        }
    };

    /* renamed from: d */
    private final Object f20014d = new Object();
    @GuardedBy("this")

    /* renamed from: f */
    private final List<AbstractC3104bd> f20016f = new ArrayList();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C3122bv m18130a(Context context, String str) {
        C3122bv bvVar;
        SharedPreferences sharedPreferences;
        if (!((!C3098ay.m18171a() || str.startsWith("direct_boot:")) ? true : C3098ay.m18170a(context))) {
            return null;
        }
        synchronized (C3122bv.class) {
            bvVar = f20011a.get(str);
            if (bvVar == null) {
                if (str.startsWith("direct_boot:")) {
                    if (C3098ay.m18171a()) {
                        context = context.createDeviceProtectedStorageContext();
                    }
                    sharedPreferences = context.getSharedPreferences(str.substring(12), 0);
                } else {
                    sharedPreferences = context.getSharedPreferences(str, 0);
                }
                bvVar = new C3122bv(sharedPreferences);
                f20011a.put(str, bvVar);
            }
        }
        return bvVar;
    }

    private C3122bv(SharedPreferences sharedPreferences) {
        this.f20012b = sharedPreferences;
        this.f20012b.registerOnSharedPreferenceChangeListener(this.f20013c);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3103bc
    /* renamed from: a */
    public final Object mo18128a(String str) {
        Map<String, ?> map = this.f20015e;
        if (map == null) {
            synchronized (this.f20014d) {
                map = this.f20015e;
                if (map == null) {
                    map = this.f20012b.getAll();
                    this.f20015e = map;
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
    public static synchronized void m18131a() {
        synchronized (C3122bv.class) {
            for (C3122bv bvVar : f20011a.values()) {
                bvVar.f20012b.unregisterOnSharedPreferenceChangeListener(bvVar.f20013c);
            }
            f20011a.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final /* synthetic */ void m18129a(SharedPreferences sharedPreferences, String str) {
        synchronized (this.f20014d) {
            this.f20015e = null;
            AbstractC3113bm.m18153a();
        }
        synchronized (this) {
            for (AbstractC3104bd bdVar : this.f20016f) {
                bdVar.m18167a();
            }
        }
    }
}
