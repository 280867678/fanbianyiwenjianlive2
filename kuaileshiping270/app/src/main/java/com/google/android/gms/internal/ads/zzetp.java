package com.google.android.gms.internal.ads;

import android.content.pm.PackageInfo;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.zzg;
import java.util.concurrent.Callable;

/* loaded from: classes6.dex */
public final class zzetp implements zzevn<zzetq> {
    public final zzfxb zza;
    public final zzfef zzb;
    public final PackageInfo zzc;
    public final zzg zzd;

    public zzetp(zzfxb zzfxbVar, zzfef zzfefVar, @Nullable PackageInfo packageInfo, zzg zzgVar) {
        this.zza = zzfxbVar;
        this.zzb = zzfefVar;
        this.zzc = packageInfo;
        this.zzd = zzgVar;
    }

    @Override // com.google.android.gms.internal.ads.zzevn
    public final zzfxa<zzetq> zzb() {
        return this.zza.zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzeto
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return zzetp.this.zzb.zzg;
            }
        });
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x00e2, code lost:
        if (r9 == 3) goto L60;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final /* synthetic */ void zzc(java.util.ArrayList r9, android.os.Bundle r10) {
        /*
            Method dump skipped, instructions count: 295
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzetp.zzc(java.util.ArrayList, android.os.Bundle):void");
    }
}
