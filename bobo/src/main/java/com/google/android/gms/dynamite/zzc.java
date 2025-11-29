package com.google.android.gms.dynamite;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;

final class zzc implements DynamiteModule.zzd {
    zzc() {
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.zzd
    public final zzj zza(Context context, String str, zzi zzi) throws DynamiteModule.zzc {
        zzj zzj = new zzj();
        zzj.zzgxg = zzi.zzab(context, str);
        if (zzj.zzgxg != 0) {
            zzj.zzgxi = -1;
        } else {
            zzj.zzgxh = zzi.zzc(context, str, true);
            if (zzj.zzgxh != 0) {
                zzj.zzgxi = 1;
            }
        }
        return zzj;
    }
}
