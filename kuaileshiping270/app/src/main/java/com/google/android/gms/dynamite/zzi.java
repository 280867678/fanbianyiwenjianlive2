package com.google.android.gms.dynamite;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;

/* loaded from: classes6.dex */
public final class zzi implements DynamiteModule.VersionPolicy {
    @Override // com.google.android.gms.dynamite.DynamiteModule.VersionPolicy
    public final zzn zza(Context context, String str, zzm zzmVar) throws DynamiteModule.LoadingException {
        zzn zznVar = new zzn();
        zznVar.zza = zzmVar.zzb(context, str);
        int zza = zzmVar.zza(context, str, true);
        zznVar.zzb = zza;
        int i = zznVar.zza;
        if (i == 0) {
            if (zza == 0) {
                zznVar.zzc = 0;
                return zznVar;
            }
            i = 0;
        }
        if (zza >= i) {
            zznVar.zzc = 1;
        } else {
            zznVar.zzc = -1;
        }
        return zznVar;
    }
}
