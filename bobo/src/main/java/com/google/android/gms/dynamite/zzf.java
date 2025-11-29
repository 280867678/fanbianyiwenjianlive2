package com.google.android.gms.dynamite;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;

final class zzf implements DynamiteModule.zzd {
    zzf() {
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.zzd
    public final zzj zza(Context context, String str, zzi zzi) throws DynamiteModule.zzc {
        int i;
        zzj zzj = new zzj();
        zzj.zzgxg = zzi.zzab(context, str);
        zzj.zzgxh = zzi.zzc(context, str, true);
        if (zzj.zzgxg == 0 && zzj.zzgxh == 0) {
            i = 0;
        } else if (zzj.zzgxh >= zzj.zzgxg) {
            zzj.zzgxi = 1;
            return zzj;
        } else {
            i = -1;
        }
        zzj.zzgxi = i;
        return zzj;
    }
}
