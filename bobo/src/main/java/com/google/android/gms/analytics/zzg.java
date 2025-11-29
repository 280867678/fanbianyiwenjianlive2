package com.google.android.gms.analytics;

import android.annotation.TargetApi;
import android.os.Build;
import com.google.android.gms.common.internal.zzbq;
import com.google.android.gms.common.util.zzd;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class zzg {
    private final zzd zzata;
    private final zzi zzdpi;
    private boolean zzdpj;
    private long zzdpk;
    private long zzdpl;
    private long zzdpm;
    private long zzdpn;
    private long zzdpo;
    private boolean zzdpp;
    private final Map<Class<? extends zzh>, zzh> zzdpq;
    private final List<zzm> zzdpr;

    private zzg(zzg zzg) {
        this.zzdpi = zzg.zzdpi;
        this.zzata = zzg.zzata;
        this.zzdpk = zzg.zzdpk;
        this.zzdpl = zzg.zzdpl;
        this.zzdpm = zzg.zzdpm;
        this.zzdpn = zzg.zzdpn;
        this.zzdpo = zzg.zzdpo;
        this.zzdpr = new ArrayList(zzg.zzdpr);
        this.zzdpq = new HashMap(zzg.zzdpq.size());
        for (Map.Entry<Class<? extends zzh>, zzh> entry : zzg.zzdpq.entrySet()) {
            zzh zzc = zzc(entry.getKey());
            entry.getValue().zzb(zzc);
            this.zzdpq.put(entry.getKey(), zzc);
        }
    }

    zzg(zzi zzi, zzd zzd) {
        zzbq.checkNotNull(zzi);
        zzbq.checkNotNull(zzd);
        this.zzdpi = zzi;
        this.zzata = zzd;
        this.zzdpn = 1800000;
        this.zzdpo = 3024000000L;
        this.zzdpq = new HashMap();
        this.zzdpr = new ArrayList();
    }

    @TargetApi(19)
    private static <T extends zzh> T zzc(Class<T> cls) {
        try {
            return cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception e) {
            if (e instanceof InstantiationException) {
                throw new IllegalArgumentException("dataType doesn't have default constructor", e);
            } else if (e instanceof IllegalAccessException) {
                throw new IllegalArgumentException("dataType default constructor is not accessible", e);
            } else if (Build.VERSION.SDK_INT < 19 || !(e instanceof ReflectiveOperationException)) {
                throw new RuntimeException(e);
            } else {
                throw new IllegalArgumentException("Linkage exception", e);
            }
        }
    }

    public final List<zzm> getTransports() {
        return this.zzdpr;
    }

    public final <T extends zzh> T zza(Class<T> cls) {
        return (T) this.zzdpq.get(cls);
    }

    public final void zza(zzh zzh) {
        zzbq.checkNotNull(zzh);
        Class<?> cls = zzh.getClass();
        if (cls.getSuperclass() == zzh.class) {
            zzh.zzb(zzb(cls));
            return;
        }
        throw new IllegalArgumentException();
    }

    public final <T extends zzh> T zzb(Class<T> cls) {
        T t = (T) this.zzdpq.get(cls);
        if (t != null) {
            return t;
        }
        T t2 = (T) zzc(cls);
        this.zzdpq.put(cls, t2);
        return t2;
    }

    public final void zzl(long j) {
        this.zzdpl = j;
    }

    public final zzg zzus() {
        return new zzg(this);
    }

    public final Collection<zzh> zzut() {
        return this.zzdpq.values();
    }

    public final long zzuu() {
        return this.zzdpk;
    }

    public final void zzuv() {
        this.zzdpi.zzvb().zze(this);
    }

    public final boolean zzuw() {
        return this.zzdpj;
    }

    /* access modifiers changed from: package-private */
    public final void zzux() {
        this.zzdpm = this.zzata.elapsedRealtime();
        long j = this.zzdpl;
        if (j == 0) {
            j = this.zzata.currentTimeMillis();
        }
        this.zzdpk = j;
        this.zzdpj = true;
    }

    /* access modifiers changed from: package-private */
    public final zzi zzuy() {
        return this.zzdpi;
    }

    /* access modifiers changed from: package-private */
    public final boolean zzuz() {
        return this.zzdpp;
    }

    /* access modifiers changed from: package-private */
    public final void zzva() {
        this.zzdpp = true;
    }
}
