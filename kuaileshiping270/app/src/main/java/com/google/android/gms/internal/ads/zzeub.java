package com.google.android.gms.internal.ads;

import android.os.Bundle;
import androidx.annotation.Nullable;
import java.util.concurrent.Callable;

/* loaded from: classes6.dex */
public final class zzeub implements zzevn<zzeuc> {
    public final zzfxb zza;
    public final Bundle zzb;

    public zzeub(zzfxb zzfxbVar, @Nullable Bundle bundle) {
        this.zza = zzfxbVar;
        this.zzb = bundle;
    }

    public final /* synthetic */ zzeuc zza() throws Exception {
        return new zzeuc(this.zzb);
    }

    @Override // com.google.android.gms.internal.ads.zzevn
    public final zzfxa<zzeuc> zzb() {
        return this.zza.zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzeua
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return zzeub.this.zza();
            }
        });
    }
}
