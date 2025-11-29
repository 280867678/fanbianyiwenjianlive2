package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.measurement.internal.zzfh;

/* loaded from: classes6.dex */
public final class zzal extends zzbh {
    public final /* synthetic */ String zza;
    public final /* synthetic */ String zzb;
    public final /* synthetic */ Context zzc;
    public final /* synthetic */ Bundle zzd;
    public final /* synthetic */ zzbs zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzal(zzbs zzbsVar, String str, String str2, Context context, Bundle bundle) {
        super(zzbsVar, true);
        this.zze = zzbsVar;
        this.zza = str;
        this.zzb = str2;
        this.zzc = context;
        this.zzd = bundle;
    }

    @Override // com.google.android.gms.internal.measurement.zzbh
    public final void zza() {
        boolean zzV;
        String str;
        String str2;
        zzq zzqVar;
        int remoteVersion;
        zzq zzqVar2;
        String unused;
        try {
            zzbs zzbsVar = this.zze;
            zzV = zzbs.zzV(this.zza, this.zzb);
            String str3 = null;
            if (zzV) {
                str = this.zzb;
                str2 = this.zza;
                str3 = this.zze.zzd;
            } else {
                str2 = null;
                str = null;
            }
            Preconditions.checkNotNull(this.zzc);
            zzbs zzbsVar2 = this.zze;
            zzbsVar2.zzj = zzbsVar2.zzc(this.zzc, true);
            zzqVar = this.zze.zzj;
            if (zzqVar == null) {
                unused = this.zze.zzd;
                return;
            }
            int localVersion = DynamiteModule.getLocalVersion(this.zzc, "com.google.android.gms.measurement.dynamite");
            zzz zzzVar = new zzz(39065L, Math.max(localVersion, remoteVersion), DynamiteModule.getRemoteVersion(this.zzc, "com.google.android.gms.measurement.dynamite") < localVersion, str3, str2, str, this.zzd, zzfh.zza(this.zzc));
            zzqVar2 = this.zze.zzj;
            ((zzq) Preconditions.checkNotNull(zzqVar2)).initialize(ObjectWrapper.wrap(this.zzc), zzzVar, this.zzh);
        } catch (Exception e) {
            this.zze.zzT(e, true, false);
        }
    }
}
