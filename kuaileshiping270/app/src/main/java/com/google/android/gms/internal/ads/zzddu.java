package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class zzddu implements zzdgf, zzdfm {
    public final Context zza;
    public final zzfdn zzb;
    public final zzcbx zzc;

    public zzddu(Context context, zzfdn zzfdnVar, zzcbx zzcbxVar, byte[] bArr) {
        this.zza = context;
        this.zzb = zzfdnVar;
        this.zzc = zzcbxVar;
    }

    @Override // com.google.android.gms.internal.ads.zzdfm
    public final void zzbA(@Nullable Context context) {
    }

    @Override // com.google.android.gms.internal.ads.zzdfm
    public final void zzbB(@Nullable Context context) {
    }

    @Override // com.google.android.gms.internal.ads.zzdfm
    public final void zzby(@Nullable Context context) {
    }

    @Override // com.google.android.gms.internal.ads.zzdgf
    public final void zzn() {
        zzcby zzcbyVar = this.zzb.zzaa;
        if (zzcbyVar != null && zzcbyVar.zza) {
            ArrayList arrayList = new ArrayList();
            if (!this.zzb.zzaa.zzb.isEmpty()) {
                arrayList.add(this.zzb.zzaa.zzb);
            }
        }
    }
}
