package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamic.RemoteCreator;

/* loaded from: classes6.dex */
public final class zzbfc extends RemoteCreator<zzbhl> {
    public zzccv zza;

    @VisibleForTesting
    public zzbfc() {
        super("com.google.android.gms.ads.AdManagerCreatorImpl");
    }

    @Override // com.google.android.gms.dynamic.RemoteCreator
    public final /* synthetic */ zzbhl getRemoteCreator(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManagerCreator");
        return queryLocalInterface instanceof zzbhl ? (zzbhl) queryLocalInterface : new zzbhl(iBinder);
    }

    public final zzbhk zza(Context context, zzbfi zzbfiVar, String str, zzbxh zzbxhVar, int i) {
        zzblj.zzc(context);
        if (((Boolean) zzbgq.zzc().zzb(zzblj.zzhh)).booleanValue()) {
            try {
                IBinder zze = ((zzbhl) zzcjd.zzb(context, "com.google.android.gms.ads.ChimeraAdManagerCreatorImpl", zzbfb.zza)).zze(ObjectWrapper.wrap(context), zzbfiVar, str, zzbxhVar, 214106000, i);
                if (zze == null) {
                    return null;
                }
                IInterface queryLocalInterface = zze.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
                return queryLocalInterface instanceof zzbhk ? (zzbhk) queryLocalInterface : new zzbhi(zze);
            } catch (RemoteException | zzcjc | NullPointerException e) {
                zzccv zza = zzcct.zza(context);
                this.zza = zza;
                zza.zzd(e, "AdManagerCreator.newAdManagerByDynamiteLoader");
                zzciz.zzl("#007 Could not call remote method.", e);
                return null;
            }
        } else {
            try {
                IBinder zze2 = getRemoteCreatorInstance(context).zze(ObjectWrapper.wrap(context), zzbfiVar, str, zzbxhVar, 214106000, i);
                if (zze2 == null) {
                    return null;
                }
                IInterface queryLocalInterface2 = zze2.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
                return queryLocalInterface2 instanceof zzbhk ? (zzbhk) queryLocalInterface2 : new zzbhi(zze2);
            } catch (RemoteException | RemoteCreator.RemoteCreatorException e2) {
                zzciz.zzf("Could not create remote AdManager.", e2);
                return null;
            }
        }
    }
}
