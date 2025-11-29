package com.google.android.gms.internal.ads;

import java.util.Comparator;

/* loaded from: classes6.dex */
public final class zzgiw implements Comparator<zzgjf> {
    @Override // java.util.Comparator
    public final /* synthetic */ int compare(zzgjf zzgjfVar, zzgjf zzgjfVar2) {
        zzgjf zzgjfVar3 = zzgjfVar;
        zzgjf zzgjfVar4 = zzgjfVar2;
        zzgiz zzs = zzgjfVar3.iterator();
        zzgiz zzs2 = zzgjfVar4.iterator();
        while (zzs.hasNext() && zzs2.hasNext()) {
            int zza = zzgiv.zza(zzs.zza() & 255, zzs2.zza() & 255);
            if (zza != 0) {
                return zza;
            }
        }
        return zzgiv.zza(zzgjfVar3.zzd(), zzgjfVar4.zzd());
    }
}
