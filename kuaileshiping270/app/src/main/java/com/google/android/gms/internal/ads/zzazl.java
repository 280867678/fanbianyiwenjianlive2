package com.google.android.gms.internal.ads;

import java.util.Comparator;

/* loaded from: classes6.dex */
public final class zzazl implements Comparator<zzaza> {
    public zzazl(zzazm zzazmVar) {
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(zzaza zzazaVar, zzaza zzazaVar2) {
        zzaza zzazaVar3 = zzazaVar;
        zzaza zzazaVar4 = zzazaVar2;
        if (zzazaVar3.zzd() >= zzazaVar4.zzd()) {
            if (zzazaVar3.zzd() > zzazaVar4.zzd()) {
                return 1;
            }
            if (zzazaVar3.zzb() >= zzazaVar4.zzb()) {
                if (zzazaVar3.zzb() > zzazaVar4.zzb()) {
                    return 1;
                }
                float zza = (zzazaVar3.zza() - zzazaVar3.zzd()) * (zzazaVar3.zzc() - zzazaVar3.zzb());
                float zza2 = (zzazaVar4.zza() - zzazaVar4.zzd()) * (zzazaVar4.zzc() - zzazaVar4.zzb());
                if (zza <= zza2) {
                    return zza < zza2 ? 1 : 0;
                }
            }
        }
        return -1;
    }
}
