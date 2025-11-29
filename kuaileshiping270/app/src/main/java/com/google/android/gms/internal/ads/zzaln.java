package com.google.android.gms.internal.ads;

import android.os.ConditionVariable;

/* loaded from: classes6.dex */
public final class zzaln implements Runnable {
    public final /* synthetic */ zzalo zza;

    public zzaln(zzalo zzaloVar) {
        this.zza = zzaloVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ConditionVariable conditionVariable;
        boolean z;
        zzams zzamsVar;
        ConditionVariable conditionVariable2;
        if (this.zza.zzb == null) {
            conditionVariable = zzalo.zzc;
            synchronized (conditionVariable) {
                if (this.zza.zzb == null) {
                    boolean z2 = false;
                    try {
                        z = zzblj.zzbL.zze().booleanValue();
                    } catch (IllegalStateException unused) {
                        z = false;
                    }
                    if (z) {
                        try {
                            zzamsVar = this.zza.zze;
                            zzalo.zza = zzfoj.zzb(zzamsVar.zza, "ADSHIELD", null);
                        } catch (Throwable unused2) {
                        }
                    }
                    z2 = z;
                    this.zza.zzb = Boolean.valueOf(z2);
                    conditionVariable2 = zzalo.zzc;
                    conditionVariable2.open();
                }
            }
        }
    }
}
