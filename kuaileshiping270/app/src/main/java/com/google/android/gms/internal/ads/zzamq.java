package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.PackageInfo;

/* loaded from: classes6.dex */
public final class zzamq implements Runnable {
    public final /* synthetic */ int zza;
    public final /* synthetic */ zzams zzb;

    public zzamq(zzams zzamsVar, int i, boolean z) {
        this.zzb = zzamsVar;
        this.zza = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzajp zzajpVar;
        zzams zzamsVar = this.zzb;
        int i = this.zza;
        if (i > 0) {
            try {
                Thread.sleep(i * 1000);
            } catch (InterruptedException unused) {
            }
        }
        try {
            PackageInfo packageInfo = zzamsVar.zza.getPackageManager().getPackageInfo(zzamsVar.zza.getPackageName(), 0);
            Context context = zzamsVar.zza;
            zzajpVar = zzfmp.zza(context, context.getPackageName(), Integer.toString(packageInfo.versionCode));
        } catch (Throwable unused2) {
            zzajpVar = null;
        }
        this.zzb.zzm = zzajpVar;
        if (this.zza >= 4) {
            return;
        }
        if (zzajpVar == null || !zzajpVar.zzae() || zzajpVar.zzh().equals("0000000000000000000000000000000000000000000000000000000000000000") || !zzajpVar.zzaf() || !zzajpVar.zzf().zze() || zzajpVar.zzf().zza() == -2) {
            this.zzb.zzo(this.zza + 1, true);
        }
    }
}
