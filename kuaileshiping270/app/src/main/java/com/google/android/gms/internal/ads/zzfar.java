package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.gms.internal.ads.zzdea;
import javax.annotation.concurrent.GuardedBy;

/* loaded from: classes6.dex */
public final class zzfar<RequestComponentT extends zzdea<AdT>, AdT> implements zzfbc<RequestComponentT, AdT> {
    @Nullable
    @GuardedBy("this")
    public RequestComponentT zza;

    /* renamed from: zza */
    public final synchronized RequestComponentT zzd() {
        return this.zza;
    }

    public final synchronized zzfxa<AdT> zzb(zzfbd zzfbdVar, zzfbb<RequestComponentT> zzfbbVar, @Nullable RequestComponentT requestcomponentt) {
        zzdby<AdT> zzb;
        if (requestcomponentt != null) {
            this.zza = requestcomponentt;
        } else {
            this.zza = zzfbbVar.zza(zzfbdVar.zzb).zzh();
        }
        zzb = this.zza.zzb();
        return zzb.zzh(zzb.zzi());
    }

    @Override // com.google.android.gms.internal.ads.zzfbc
    public final /* bridge */ /* synthetic */ zzfxa zzc(zzfbd zzfbdVar, zzfbb zzfbbVar, @Nullable Object obj) {
        return zzb(zzfbdVar, zzfbbVar, null);
    }
}
