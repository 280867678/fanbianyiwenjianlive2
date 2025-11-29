package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.rewarded.RewardItem;

/* loaded from: classes6.dex */
public final class zzcfq extends zzcev {
    public final String zza;
    public final int zzb;

    public zzcfq(@Nullable RewardItem rewardItem) {
        this(rewardItem != null ? rewardItem.getType() : "", rewardItem != null ? rewardItem.getAmount() : 1);
    }

    @Override // com.google.android.gms.internal.ads.zzcew
    public final int zze() throws RemoteException {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzcew
    public final String zzf() throws RemoteException {
        return this.zza;
    }

    public zzcfq(String str, int i) {
        this.zza = str;
        this.zzb = i;
    }
}
