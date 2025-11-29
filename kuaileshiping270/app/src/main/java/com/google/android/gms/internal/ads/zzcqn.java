package com.google.android.gms.internal.ads;

import android.content.Context;
import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public final class zzcqn {
    public zzcjf zza;
    public Context zzb;
    public WeakReference<Context> zzc;

    public final zzcqn zzc(Context context) {
        this.zzc = new WeakReference<>(context);
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        this.zzb = context;
        return this;
    }

    public final zzcqn zzd(zzcjf zzcjfVar) {
        this.zza = zzcjfVar;
        return this;
    }
}
