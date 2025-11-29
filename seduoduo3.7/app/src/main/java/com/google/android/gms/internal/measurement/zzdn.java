package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.StrictMode;
import androidx.collection.ArrayMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzdn implements zzcs {

    /* renamed from: a */
    public static final Map<String, zzdn> f20405a = new ArrayMap();

    /* renamed from: b */
    public final SharedPreferences f20406b;

    /* renamed from: e */
    public volatile Map<String, ?> f20409e;

    /* renamed from: c */
    public final SharedPreferences.OnSharedPreferenceChangeListener f20407c = new SharedPreferences.OnSharedPreferenceChangeListener(this) { // from class: com.google.android.gms.internal.measurement.zzdm

        /* renamed from: a */
        public final zzdn f20404a;

        {
            this.f20404a = this;
        }

        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
        public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
            this.f20404a.m23905a(sharedPreferences, str);
        }
    };

    /* renamed from: d */
    public final Object f20408d = new Object();

    /* renamed from: f */
    public final List<zzct> f20410f = new ArrayList();

    public zzdn(SharedPreferences sharedPreferences) {
        this.f20406b = sharedPreferences;
        this.f20406b.registerOnSharedPreferenceChangeListener(this.f20407c);
    }

    /* renamed from: a */
    public static zzdn m23906a(Context context, String str) {
        zzdn zzdnVar;
        String str2 = null;
        if (!((!zzcm.m23955a() || str2.startsWith("direct_boot:")) ? true : zzcm.m23954a(context))) {
            return null;
        }
        synchronized (zzdn.class) {
            zzdnVar = f20405a.get(null);
            if (zzdnVar == null) {
                zzdnVar = new zzdn(m23903b(context, null));
                f20405a.put(null, zzdnVar);
            }
        }
        return zzdnVar;
    }

    /* renamed from: b */
    public static SharedPreferences m23903b(Context context, String str) {
        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            if (!str.startsWith("direct_boot:")) {
                return context.getSharedPreferences(str, 0);
            }
            if (zzcm.m23955a()) {
                context = context.createDeviceProtectedStorageContext();
            }
            return context.getSharedPreferences(str.substring(12), 0);
        } finally {
            StrictMode.setThreadPolicy(allowThreadDiskReads);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzcs
    /* renamed from: a */
    public final Object mo23904a(String str) {
        Map<String, ?> map = this.f20409e;
        if (map == null) {
            synchronized (this.f20408d) {
                map = this.f20409e;
                if (map == null) {
                    StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
                    Map<String, ?> all = this.f20406b.getAll();
                    this.f20409e = all;
                    StrictMode.setThreadPolicy(allowThreadDiskReads);
                    map = all;
                }
            }
        }
        if (map != null) {
            return map.get(str);
        }
        return null;
    }

    /* renamed from: a */
    public static synchronized void m23907a() {
        synchronized (zzdn.class) {
            for (zzdn zzdnVar : f20405a.values()) {
                zzdnVar.f20406b.unregisterOnSharedPreferenceChangeListener(zzdnVar.f20407c);
            }
            f20405a.clear();
        }
    }

    /* renamed from: a */
    public final /* synthetic */ void m23905a(SharedPreferences sharedPreferences, String str) {
        synchronized (this.f20408d) {
            this.f20409e = null;
            zzdc.m23932a();
        }
        synchronized (this) {
            for (zzct zzctVar : this.f20410f) {
                zzctVar.m23945b();
            }
        }
    }
}
