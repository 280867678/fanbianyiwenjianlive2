package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.zzt;
import com.google.android.gms.internal.ads.zzdav;
import com.google.android.gms.internal.ads.zzdea;
import java.util.ArrayDeque;
import javax.annotation.concurrent.GuardedBy;

/* loaded from: classes6.dex */
public final class zzfgj<R extends zzdea<AdT>, AdT extends zzdav> {
    public final zzffn zza;
    public final zzfgh<R, AdT> zzb;
    public final zzffj zzc;
    @GuardedBy("this")
    public zzfgp<R, AdT> zze;
    @GuardedBy("this")
    public int zzf = 1;
    @GuardedBy("this")
    public final ArrayDeque<zzfgi<R, AdT>> zzd = new ArrayDeque<>();

    public zzfgj(zzffn zzffnVar, zzffj zzffjVar, zzfgh<R, AdT> zzfghVar) {
        this.zza = zzffnVar;
        this.zzc = zzffjVar;
        this.zzb = zzfghVar;
        this.zzc.zzb(new zzfge(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void zzh() {
        if (((Boolean) zzbgq.zzc().zzb(zzblj.zzeK)).booleanValue() && !zzt.zzo().zzh().zzg().zzh()) {
            this.zzd.clear();
            return;
        }
        if (zzi()) {
            while (!this.zzd.isEmpty()) {
                zzfgi<R, AdT> pollFirst = this.zzd.pollFirst();
                if (pollFirst == null || (pollFirst.zza() != null && this.zza.zze(pollFirst.zza()))) {
                    zzfgp<R, AdT> zzfgpVar = new zzfgp<>(this.zza, this.zzb, pollFirst);
                    this.zze = zzfgpVar;
                    zzfgpVar.zzd(new zzfgf(this, pollFirst));
                    return;
                }
            }
        }
    }

    private final synchronized boolean zzi() {
        return this.zze == null;
    }

    public final synchronized zzfxa<zzfgg<R, AdT>> zza(zzfgi<R, AdT> zzfgiVar) {
        this.zzf = 2;
        if (zzi()) {
            return null;
        }
        return this.zze.zza(zzfgiVar);
    }

    public final synchronized void zze(zzfgi<R, AdT> zzfgiVar) {
        this.zzd.add(zzfgiVar);
    }

    public final /* synthetic */ void zzf() {
        synchronized (this) {
            this.zzf = 1;
            zzh();
        }
    }
}
