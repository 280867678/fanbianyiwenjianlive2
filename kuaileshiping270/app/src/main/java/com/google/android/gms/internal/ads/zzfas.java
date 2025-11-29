package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.gms.internal.ads.zzdea;
import javax.annotation.concurrent.GuardedBy;

/* loaded from: classes6.dex */
public final class zzfas<RequestComponentT extends zzdea<AdT>, AdT> implements zzfbc<RequestComponentT, AdT> {
    public final zzfbc<RequestComponentT, AdT> zza;
    @Nullable
    @GuardedBy("this")
    public RequestComponentT zzb;

    public zzfas(zzfbc<RequestComponentT, AdT> zzfbcVar) {
        this.zza = zzfbcVar;
    }

    /* renamed from: zza */
    public final synchronized RequestComponentT zzd() {
        return this.zzb;
    }

    public final synchronized zzfxa<AdT> zzb(zzfbd zzfbdVar, zzfbb<RequestComponentT> zzfbbVar, @Nullable RequestComponentT requestcomponentt) {
        this.zzb = requestcomponentt;
        if (zzfbdVar.zza != null) {
            zzdby<AdT> zzb = requestcomponentt.zzb();
            return zzb.zzh(zzb.zzj(zzfwq.zzi(zzfbdVar.zza)));
        }
        return ((zzfar) this.zza).zzb(zzfbdVar, zzfbbVar, requestcomponentt);
    }

    @Override // com.google.android.gms.internal.ads.zzfbc
    public final /* bridge */ /* synthetic */ zzfxa zzc(zzfbd zzfbdVar, zzfbb zzfbbVar, @Nullable Object obj) {
        return zzb(zzfbdVar, zzfbbVar, null);
    }
}
