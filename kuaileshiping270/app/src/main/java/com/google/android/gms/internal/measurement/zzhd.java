package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public final class zzhd {
    public static final zzhd zza = new zzhd(true);
    public static volatile boolean zzb;
    public static volatile zzhd zzc;
    public static volatile zzhd zzd;
    public final Map<zzhc, zzhp<?, ?>> zze;

    public zzhd() {
        this.zze = new HashMap();
    }

    public static zzhd zza() {
        zzhd zzhdVar = zzc;
        if (zzhdVar == null) {
            synchronized (zzhd.class) {
                zzhdVar = zzc;
                if (zzhdVar == null) {
                    zzhdVar = zza;
                    zzc = zzhdVar;
                }
            }
        }
        return zzhdVar;
    }

    public static zzhd zzb() {
        zzhd zzhdVar = zzd;
        if (zzhdVar != null) {
            return zzhdVar;
        }
        synchronized (zzhd.class) {
            zzhd zzhdVar2 = zzd;
            if (zzhdVar2 != null) {
                return zzhdVar2;
            }
            zzhd zzb2 = zzhl.zzb(zzhd.class);
            zzd = zzb2;
            return zzb2;
        }
    }

    public final <ContainingType extends zziw> zzhp<ContainingType, ?> zzc(ContainingType containingtype, int i) {
        return (zzhp<ContainingType, ?>) this.zze.get(new zzhc(containingtype, i));
    }

    public zzhd(boolean z) {
        this.zze = Collections.emptyMap();
    }
}
