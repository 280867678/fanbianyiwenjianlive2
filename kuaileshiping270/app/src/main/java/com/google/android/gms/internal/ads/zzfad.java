package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.gms.internal.ads.zzdav;
import com.google.android.gms.internal.ads.zzdea;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* loaded from: classes6.dex */
public final class zzfad<R extends zzdea<AdT>, AdT extends zzdav> implements zzfbc<R, zzffw<R, AdT>> {
    public R zza;
    public final Executor zzb = zzfxh.zzb();

    public final R zza() {
        return this.zza;
    }

    public final zzfxa<zzffw<R, AdT>> zzb(zzfbd zzfbdVar, zzfbb<R> zzfbbVar, @Nullable R r) {
        zzddz<R> zza = zzfbbVar.zza(zzfbdVar.zzb);
        zza.zzb(new zzfbi(true));
        R zzh = zza.zzh();
        this.zza = zzh;
        final zzdby zzb = zzh.zzb();
        final zzffw zzffwVar = new zzffw();
        return zzfwq.zzm(zzfwq.zzn(zzfwh.zzw(zzb.zzi()), new zzfvx() { // from class: com.google.android.gms.internal.ads.zzfac
            @Override // com.google.android.gms.internal.ads.zzfvx
            public final zzfxa zza(Object obj) {
                zzffw zzffwVar2 = zzffwVar;
                zzdby zzdbyVar = zzb;
                zzfdz zzfdzVar = (zzfdz) obj;
                zzffwVar2.zzb = zzfdzVar;
                Iterator<zzfdn> it = zzfdzVar.zzb.zza.iterator();
                boolean z = false;
                loop0: while (true) {
                    if (it.hasNext()) {
                        for (String str : it.next().zza) {
                            if (!str.contains("FirstPartyRenderer")) {
                                break loop0;
                            }
                            z = true;
                        }
                    } else if (z) {
                        return zzdbyVar.zzh(zzfwq.zzi(zzfdzVar));
                    }
                }
                return zzfwq.zzi(null);
            }
        }, this.zzb), new zzfpv() { // from class: com.google.android.gms.internal.ads.zzfab
            @Override // com.google.android.gms.internal.ads.zzfpv
            public final Object apply(Object obj) {
                zzffw zzffwVar2 = zzffw.this;
                zzffwVar2.zzc = (AdT) obj;
                return zzffwVar2;
            }
        }, this.zzb);
    }

    @Override // com.google.android.gms.internal.ads.zzfbc
    public final /* bridge */ /* synthetic */ zzfxa zzc(zzfbd zzfbdVar, zzfbb zzfbbVar, @Nullable Object obj) {
        return zzb(zzfbdVar, zzfbbVar, null);
    }

    @Override // com.google.android.gms.internal.ads.zzfbc
    public final /* synthetic */ Object zzd() {
        return this.zza;
    }
}
