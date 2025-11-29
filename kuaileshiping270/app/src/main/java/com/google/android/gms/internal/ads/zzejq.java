package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.concurrent.Executor;
import javax.annotation.concurrent.GuardedBy;

/* loaded from: classes6.dex */
public final class zzejq extends zzceq implements zzdgb {
    @GuardedBy("this")
    public zzcer zza;
    @GuardedBy("this")
    public zzdga zzb;
    @GuardedBy("this")
    public zzdmo zzc;

    @Override // com.google.android.gms.internal.ads.zzdgb
    public final synchronized void zza(zzdga zzdgaVar) {
        this.zzb = zzdgaVar;
    }

    public final synchronized void zzc(zzcer zzcerVar) {
        this.zza = zzcerVar;
    }

    public final synchronized void zzd(zzdmo zzdmoVar) {
        this.zzc = zzdmoVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcer
    public final synchronized void zze(IObjectWrapper iObjectWrapper) throws RemoteException {
        zzcer zzcerVar = this.zza;
        if (zzcerVar != null) {
            ((zzemj) zzcerVar).zzb.onAdClicked();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcer
    public final synchronized void zzf(IObjectWrapper iObjectWrapper) throws RemoteException {
        zzcer zzcerVar = this.zza;
        if (zzcerVar != null) {
            zzcerVar.zzf(iObjectWrapper);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcer
    public final synchronized void zzg(IObjectWrapper iObjectWrapper, int i) throws RemoteException {
        zzdga zzdgaVar = this.zzb;
        if (zzdgaVar != null) {
            zzdgaVar.zza(i);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcer
    public final synchronized void zzh(IObjectWrapper iObjectWrapper) throws RemoteException {
        zzcer zzcerVar = this.zza;
        if (zzcerVar != null) {
            ((zzemj) zzcerVar).zzc.zzb();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcer
    public final synchronized void zzi(IObjectWrapper iObjectWrapper) throws RemoteException {
        zzdga zzdgaVar = this.zzb;
        if (zzdgaVar != null) {
            zzdgaVar.zzd();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcer
    public final synchronized void zzj(IObjectWrapper iObjectWrapper) throws RemoteException {
        zzcer zzcerVar = this.zza;
        if (zzcerVar != null) {
            ((zzemj) zzcerVar).zza.zzb();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcer
    public final synchronized void zzk(IObjectWrapper iObjectWrapper, int i) throws RemoteException {
        zzdmo zzdmoVar = this.zzc;
        if (zzdmoVar != null) {
            String valueOf = String.valueOf(((zzemi) zzdmoVar).zzc.zza);
            zzciz.zzj(valueOf.length() != 0 ? "Fail to initialize adapter ".concat(valueOf) : new String("Fail to initialize adapter "));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcer
    public final synchronized void zzl(IObjectWrapper iObjectWrapper) throws RemoteException {
        Executor executor;
        zzdmo zzdmoVar = this.zzc;
        if (zzdmoVar != null) {
            executor = ((zzemi) zzdmoVar).zzd.zzb;
            final zzfdz zzfdzVar = ((zzemi) zzdmoVar).zza;
            final zzfdn zzfdnVar = ((zzemi) zzdmoVar).zzb;
            final zzehw zzehwVar = ((zzemi) zzdmoVar).zzc;
            final zzemi zzemiVar = (zzemi) zzdmoVar;
            executor.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzemh
                @Override // java.lang.Runnable
                public final void run() {
                    zzemi zzemiVar2 = zzemi.this;
                    zzfdz zzfdzVar2 = zzfdzVar;
                    zzfdn zzfdnVar2 = zzfdnVar;
                    zzehw zzehwVar2 = zzehwVar;
                    zzemk zzemkVar = zzemiVar2.zzd;
                    zzemk.zze(zzfdzVar2, zzfdnVar2, zzehwVar2);
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcer
    public final synchronized void zzm(IObjectWrapper iObjectWrapper, zzces zzcesVar) throws RemoteException {
        zzcer zzcerVar = this.zza;
        if (zzcerVar != null) {
            ((zzemj) zzcerVar).zzd.zza(zzcesVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcer
    public final synchronized void zzn(IObjectWrapper iObjectWrapper) throws RemoteException {
        zzcer zzcerVar = this.zza;
        if (zzcerVar != null) {
            ((zzemj) zzcerVar).zzc.zze();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcer
    public final synchronized void zzo(IObjectWrapper iObjectWrapper) throws RemoteException {
        zzcer zzcerVar = this.zza;
        if (zzcerVar != null) {
            ((zzemj) zzcerVar).zzd.zzc();
        }
    }
}
