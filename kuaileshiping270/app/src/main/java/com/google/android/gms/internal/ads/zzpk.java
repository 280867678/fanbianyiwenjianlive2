package com.google.android.gms.internal.ads;

import android.os.Handler;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.HashMap;

/* loaded from: classes6.dex */
public abstract class zzpk<T> extends zzpc {
    public final HashMap<T, zzpj<T>> zza = new HashMap<>();
    @Nullable
    public Handler zzb;
    @Nullable
    public zzdx zzc;

    @Override // com.google.android.gms.internal.ads.zzpc
    @CallSuper
    public final void zzi() {
        for (zzpj<T> zzpjVar : this.zza.values()) {
            zzpjVar.zza.zzh(zzpjVar.zzb);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzpc
    @CallSuper
    public final void zzk() {
        for (zzpj<T> zzpjVar : this.zza.values()) {
            zzpjVar.zza.zzj(zzpjVar.zzb);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzpc
    @CallSuper
    public void zzm(@Nullable zzdx zzdxVar) {
        this.zzc = zzdxVar;
        this.zzb = zzfn.zzz(null);
    }

    @Override // com.google.android.gms.internal.ads.zzpc
    @CallSuper
    public void zzp() {
        for (zzpj<T> zzpjVar : this.zza.values()) {
            zzpjVar.zza.zzo(zzpjVar.zzb);
            zzpjVar.zza.zzr(zzpjVar.zzc);
            zzpjVar.zza.zzq(zzpjVar.zzc);
        }
        this.zza.clear();
    }

    @Nullable
    public zzpz zzu(T t, zzpz zzpzVar) {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzqb
    @CallSuper
    public void zzv() throws IOException {
        for (zzpj<T> zzpjVar : this.zza.values()) {
            zzpjVar.zza.zzv();
        }
    }

    public abstract void zzw(T t, zzqb zzqbVar, zzcd zzcdVar);

    public final void zzx(final T t, zzqb zzqbVar) {
        zzdy.zzd(!this.zza.containsKey(t));
        zzqa zzphVar = new zzqa() { // from class: com.google.android.gms.internal.ads.zzph
            @Override // com.google.android.gms.internal.ads.zzqa
            public final void zza(zzqb zzqbVar2, zzcd zzcdVar) {
                zzpk.this.zzw(t, zzqbVar2, zzcdVar);
            }
        };
        zzpi zzpiVar = new zzpi(this, t);
        this.zza.put(t, new zzpj<>(zzqbVar, zzphVar, zzpiVar));
        Handler handler = this.zzb;
        if (handler != null) {
            zzqbVar.zzg(handler, zzpiVar);
            Handler handler2 = this.zzb;
            if (handler2 != null) {
                zzqbVar.zzf(handler2, zzpiVar);
                zzqbVar.zzl(zzphVar, this.zzc);
                if (!zzs()) {
                    zzqbVar.zzh(zzphVar);
                    return;
                }
                return;
            }
            throw null;
        }
        throw null;
    }
}
