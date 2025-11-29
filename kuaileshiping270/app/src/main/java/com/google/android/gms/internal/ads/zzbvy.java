package com.google.android.gms.internal.ads;

import android.content.Context;
import javax.annotation.ParametersAreNonnullByDefault;
import javax.annotation.concurrent.GuardedBy;

@ParametersAreNonnullByDefault
/* loaded from: classes6.dex */
public final class zzbvy {
    public final Object zza = new Object();
    public final Object zzb = new Object();
    @GuardedBy("lockClient")
    public zzbwh zzc;
    @GuardedBy("lockService")
    public zzbwh zzd;

    public static final Context zzc(Context context) {
        Context applicationContext = context.getApplicationContext();
        return applicationContext == null ? context : applicationContext;
    }

    public final zzbwh zza(Context context, zzcjf zzcjfVar) {
        zzbwh zzbwhVar;
        synchronized (this.zza) {
            if (this.zzc == null) {
                this.zzc = new zzbwh(zzc(context), zzcjfVar, (String) zzbgq.zzc().zzb(zzblj.zza));
            }
            zzbwhVar = this.zzc;
        }
        return zzbwhVar;
    }

    public final zzbwh zzb(Context context, zzcjf zzcjfVar) {
        zzbwh zzbwhVar;
        synchronized (this.zzb) {
            if (this.zzd == null) {
                this.zzd = new zzbwh(zzc(context), zzcjfVar, zzbnf.zzb.zze());
            }
            zzbwhVar = this.zzd;
        }
        return zzbwhVar;
    }
}
