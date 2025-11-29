package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Handler;

/* loaded from: classes6.dex */
public final class zzfs {
    public final Context zza;
    public final zzfq zzb;

    public zzfs(Context context, Handler handler, zzfr zzfrVar) {
        this.zza = context.getApplicationContext();
        this.zzb = new zzfq(this, handler, zzfrVar);
    }
}
