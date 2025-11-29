package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.query.QueryInfoGenerationCallback;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import javax.annotation.concurrent.GuardedBy;

/* loaded from: classes6.dex */
public final class zzccj {
    @GuardedBy("InternalQueryInfoGenerator.class")
    public static zzcht zza;
    public final Context zzb;
    public final AdFormat zzc;
    @Nullable
    public final zzbjg zzd;

    public zzccj(Context context, AdFormat adFormat, @Nullable zzbjg zzbjgVar) {
        this.zzb = context;
        this.zzc = adFormat;
        this.zzd = zzbjgVar;
    }

    @Nullable
    public static zzcht zza(Context context) {
        zzcht zzchtVar;
        synchronized (zzccj.class) {
            if (zza == null) {
                zza = zzbgo.zza().zzq(context, new zzbxe());
            }
            zzchtVar = zza;
        }
        return zzchtVar;
    }

    public final void zzb(QueryInfoGenerationCallback queryInfoGenerationCallback) {
        zzbfd zzbfdVar;
        zzcht zza2 = zza(this.zzb);
        if (zza2 == null) {
            queryInfoGenerationCallback.onFailure("Internal Error, query info generator is null.");
            return;
        }
        IObjectWrapper wrap = ObjectWrapper.wrap(this.zzb);
        zzbjg zzbjgVar = this.zzd;
        if (zzbjgVar == null) {
            zzbfdVar = new zzbfe().zza();
        } else {
            zzbfdVar = zzbfh.zza.zza(this.zzb, zzbjgVar);
        }
        try {
            zza2.zze(wrap, new zzchx(null, this.zzc.name(), null, zzbfdVar), new zzcci(this, queryInfoGenerationCallback));
        } catch (RemoteException unused) {
            queryInfoGenerationCallback.onFailure("Internal Error.");
        }
    }
}
