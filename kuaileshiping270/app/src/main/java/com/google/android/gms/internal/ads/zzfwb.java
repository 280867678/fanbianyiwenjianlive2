package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* loaded from: classes6.dex */
public final class zzfwb extends zzfwc {
    public final /* synthetic */ zzfwd zza;
    public final Callable zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfwb(zzfwd zzfwdVar, Callable callable, Executor executor) {
        super(zzfwdVar, executor);
        this.zza = zzfwdVar;
        if (callable != null) {
            this.zzc = callable;
            return;
        }
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzfwz
    public final Object zza() throws Exception {
        return this.zzc.call();
    }

    @Override // com.google.android.gms.internal.ads.zzfwz
    public final String zzb() {
        return this.zzc.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzfwc
    public final void zzc(Object obj) {
        this.zza.zzs(obj);
    }
}
