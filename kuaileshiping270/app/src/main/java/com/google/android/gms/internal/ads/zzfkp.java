package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

/* loaded from: classes6.dex */
public final class zzfkp {
    public static final zzfkp zza = new zzfkp();
    public final ArrayList<zzfke> zzb = new ArrayList<>();
    public final ArrayList<zzfke> zzc = new ArrayList<>();

    public static zzfkp zza() {
        return zza;
    }

    public final Collection<zzfke> zzb() {
        return Collections.unmodifiableCollection(this.zzc);
    }

    public final Collection<zzfke> zzc() {
        return Collections.unmodifiableCollection(this.zzb);
    }

    public final void zzd(zzfke zzfkeVar) {
        this.zzb.add(zzfkeVar);
    }

    public final void zze(zzfke zzfkeVar) {
        boolean zzg = zzg();
        this.zzb.remove(zzfkeVar);
        this.zzc.remove(zzfkeVar);
        if (zzg && !zzg()) {
            zzfkw.zzb().zzf();
        }
    }

    public final void zzf(zzfke zzfkeVar) {
        boolean zzg = zzg();
        this.zzc.add(zzfkeVar);
        if (!zzg) {
            zzfkw.zzb().zze();
        }
    }

    public final boolean zzg() {
        return this.zzc.size() > 0;
    }
}
