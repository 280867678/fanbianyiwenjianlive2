package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.zzi;
import com.google.android.gms.ads.internal.zzt;
import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public final class zzcqp {
    public final zzcjf zza;
    public final Context zzb;
    public final WeakReference<Context> zzc;

    public /* synthetic */ zzcqp(zzcqn zzcqnVar, zzcqo zzcqoVar) {
        zzcjf zzcjfVar;
        Context context;
        WeakReference<Context> weakReference;
        zzcjfVar = zzcqnVar.zza;
        this.zza = zzcjfVar;
        context = zzcqnVar.zzb;
        this.zzb = context;
        weakReference = zzcqnVar.zzc;
        this.zzc = weakReference;
    }

    public final Context zza() {
        return this.zzb;
    }

    public final zzalt zzb() {
        return new zzalt(new zzi(this.zzb, this.zza));
    }

    public final zzbnp zzc() {
        return new zzbnp(this.zzb);
    }

    public final zzcjf zzd() {
        return this.zza;
    }

    public final String zze() {
        return zzt.zzp().zzd(this.zzb, this.zza.zza);
    }

    public final WeakReference<Context> zzf() {
        return this.zzc;
    }
}
