package com.google.android.gms.internal.measurement;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* loaded from: classes6.dex */
public final class zzje {
    public static final zzje zza = new zzje();
    public final ConcurrentMap<Class<?>, zzjh<?>> zzc = new ConcurrentHashMap();
    public final zzji zzb = new zzio();

    public static zzje zza() {
        return zza;
    }

    public final <T> zzjh<T> zzb(Class<T> cls) {
        zzhz.zzb(cls, "messageType");
        zzjh<T> zzjhVar = (zzjh<T>) this.zzc.get(cls);
        if (zzjhVar == null) {
            zzjhVar = this.zzb.zza(cls);
            zzhz.zzb(cls, "messageType");
            zzhz.zzb(zzjhVar, "schema");
            zzjh putIfAbsent = this.zzc.putIfAbsent(cls, zzjhVar);
            if (putIfAbsent != null) {
                return putIfAbsent;
            }
        }
        return zzjhVar;
    }
}
