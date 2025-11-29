package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzbvn extends zzcjy<zzbvu> {
    public final Object zza = new Object();
    public final zzbvs zzb;
    public boolean zzc;

    public zzbvn(zzbvs zzbvsVar) {
        this.zzb = zzbvsVar;
    }

    public final void zzb() {
        synchronized (this.zza) {
            if (!this.zzc) {
                this.zzc = true;
                zzi(new zzbvk(this), new zzcju());
                zzi(new zzbvl(this), new zzbvm(this));
            }
        }
    }
}
