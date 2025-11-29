package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;
import java.util.concurrent.Callable;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class zzewl implements zzevn<zzewm> {
    public final Context zza;
    public final String zzb;
    public final zzfxb zzc;

    public zzewl(@Nullable zzcds zzcdsVar, Context context, String str, zzfxb zzfxbVar) {
        this.zza = context;
        this.zzb = str;
        this.zzc = zzfxbVar;
    }

    @Override // com.google.android.gms.internal.ads.zzevn
    public final zzfxa<zzewm> zzb() {
        return this.zzc.zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzewk
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return new zzewm(new JSONObject());
            }
        });
    }
}
