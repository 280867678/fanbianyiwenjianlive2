package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import androidx.annotation.WorkerThread;
import androidx.collection.ArrayMap;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zza extends zzd {

    /* renamed from: d */
    public long f21060d;

    /* renamed from: c */
    public final Map<String, Integer> f21059c = new ArrayMap();

    /* renamed from: b */
    public final Map<String, Long> f21058b = new ArrayMap();

    public zza(zzgb zzgbVar) {
        super(zzgbVar);
    }

    /* renamed from: a */
    public final void m22849a(String str, long j) {
        if (str == null || str.length() == 0) {
            mo22086h().m22576s().m22567a("Ad unit id must be a non-empty string");
        } else {
            mo22087g().m22446a(new zzc(this, str, j));
        }
    }

    /* renamed from: b */
    public final void m22845b(String str, long j) {
        if (str == null || str.length() == 0) {
            mo22086h().m22576s().m22567a("Ad unit id must be a non-empty string");
        } else {
            mo22087g().m22446a(new zzb(this, str, j));
        }
    }

    @WorkerThread
    /* renamed from: c */
    public final void m22844c(String str, long j) {
        mo22342c();
        Preconditions.m24851b(str);
        if (this.f21059c.isEmpty()) {
            this.f21060d = j;
        }
        Integer num = this.f21059c.get(str);
        if (num != null) {
            this.f21059c.put(str, Integer.valueOf(num.intValue() + 1));
        } else if (this.f21059c.size() >= 100) {
            mo22086h().m22573v().m22567a("Too many ads visible");
        } else {
            this.f21059c.put(str, 1);
            this.f21058b.put(str, Long.valueOf(j));
        }
    }

    @WorkerThread
    /* renamed from: d */
    public final void m22843d(String str, long j) {
        mo22342c();
        Preconditions.m24851b(str);
        Integer num = this.f21059c.get(str);
        if (num != null) {
            zzin a = m22629r().m22244a(false);
            int intValue = num.intValue() - 1;
            if (intValue == 0) {
                this.f21059c.remove(str);
                Long l = this.f21058b.get(str);
                if (l == null) {
                    mo22086h().m22576s().m22567a("First ad unit exposure time was never set");
                } else {
                    this.f21058b.remove(str);
                    m22848a(str, j - l.longValue(), a);
                }
                if (this.f21059c.isEmpty()) {
                    long j2 = this.f21060d;
                    if (j2 == 0) {
                        mo22086h().m22576s().m22567a("First ad exposure time was never set");
                        return;
                    }
                    m22852a(j - j2, a);
                    this.f21060d = 0L;
                    return;
                }
                return;
            }
            this.f21059c.put(str, Integer.valueOf(intValue));
            return;
        }
        mo22086h().m22576s().m22566a("Call to endAdUnitExposure for unknown ad unit id", str);
    }

    @WorkerThread
    /* renamed from: a */
    public final void m22852a(long j, zzin zzinVar) {
        if (zzinVar == null) {
            mo22086h().m22590A().m22567a("Not logging ad exposure. No active activity");
        } else if (j < 1000) {
            mo22086h().m22590A().m22566a("Not logging ad exposure. Less than 1000 ms. exposure", Long.valueOf(j));
        } else {
            Bundle bundle = new Bundle();
            bundle.putLong("_xt", j);
            zzim.m22249a(zzinVar, bundle, true);
            m22632o().m22294a("am", "_xa", bundle);
        }
    }

    @WorkerThread
    /* renamed from: b */
    public final void m22847b(long j) {
        for (String str : this.f21058b.keySet()) {
            this.f21058b.put(str, Long.valueOf(j));
        }
        if (!this.f21058b.isEmpty()) {
            this.f21060d = j;
        }
    }

    @WorkerThread
    /* renamed from: a */
    public final void m22848a(String str, long j, zzin zzinVar) {
        if (zzinVar == null) {
            mo22086h().m22590A().m22567a("Not logging ad unit exposure. No active activity");
        } else if (j < 1000) {
            mo22086h().m22590A().m22566a("Not logging ad unit exposure. Less than 1000 ms. exposure", Long.valueOf(j));
        } else {
            Bundle bundle = new Bundle();
            bundle.putString("_ai", str);
            bundle.putLong("_xt", j);
            zzim.m22249a(zzinVar, bundle, true);
            m22632o().m22294a("am", "_xu", bundle);
        }
    }

    @WorkerThread
    /* renamed from: a */
    public final void m22853a(long j) {
        zzin a = m22629r().m22244a(false);
        for (String str : this.f21058b.keySet()) {
            m22848a(str, j - this.f21058b.get(str).longValue(), a);
        }
        if (!this.f21058b.isEmpty()) {
            m22852a(j - this.f21060d, a);
        }
        m22847b(j);
    }
}
