package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ShowFirstParty;

@ShowFirstParty
/* loaded from: classes6.dex */
public final class zzfms {
    public final Context zza;
    public final Looper zzb;

    public zzfms(@NonNull Context context, @NonNull Looper looper) {
        this.zza = context;
        this.zzb = looper;
    }

    public final void zza(@NonNull String str) {
        zzfng zza = zzfni.zza();
        zza.zza(this.zza.getPackageName());
        zza.zzc(2);
        zzfnd zza2 = zzfne.zza();
        zza2.zza(str);
        zza2.zzb(2);
        zza.zzb(zza2);
        new zzfmt(this.zza, this.zzb, zza.zzah()).zza();
    }
}
