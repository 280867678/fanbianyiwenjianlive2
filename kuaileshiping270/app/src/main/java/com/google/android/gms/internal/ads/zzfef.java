package com.google.android.gms.internal.ads;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.formats.AdManagerAdViewOptions;
import com.google.android.gms.ads.formats.NativeAdOptions;
import com.google.android.gms.ads.formats.PublisherAdViewOptions;
import com.google.android.gms.ads.internal.util.zzt;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public final class zzfef {
    @Nullable
    public final zzbkq zza;
    @Nullable
    public final zzbtz zzb;
    @Nullable
    public final zzeox zzc;
    public final zzbfd zzd;
    public final zzbfi zze;
    public final String zzf;
    public final ArrayList<String> zzg;
    public final ArrayList<String> zzh;
    public final zzbnw zzi;
    public final zzbfo zzj;
    public final int zzk;
    public final AdManagerAdViewOptions zzl;
    public final PublisherAdViewOptions zzm;
    public final zzbhr zzn;
    public final zzfdv zzo;
    public final boolean zzp;
    @Nullable
    public final zzbhv zzq;

    public /* synthetic */ zzfef(zzfed zzfedVar, zzfee zzfeeVar) {
        zzbkq zzbkqVar;
        zzbnw zzbnwVar;
        this.zze = zzfed.zzf(zzfedVar);
        this.zzf = zzfed.zzG(zzfedVar);
        this.zzq = zzfed.zzN(zzfedVar);
        int i = zzfed.zzd(zzfedVar).zza;
        long j = zzfed.zzd(zzfedVar).zzb;
        Bundle bundle = zzfed.zzd(zzfedVar).zzc;
        int i2 = zzfed.zzd(zzfedVar).zzd;
        List<String> list = zzfed.zzd(zzfedVar).zze;
        boolean z = zzfed.zzd(zzfedVar).zzf;
        int i3 = zzfed.zzd(zzfedVar).zzg;
        boolean z2 = true;
        if (!zzfed.zzd(zzfedVar).zzh && !zzfed.zzL(zzfedVar)) {
            z2 = false;
        }
        this.zzd = new zzbfd(i, j, bundle, i2, list, z, i3, z2, zzfed.zzd(zzfedVar).zzi, zzfed.zzd(zzfedVar).zzj, zzfed.zzd(zzfedVar).zzk, zzfed.zzd(zzfedVar).zzl, zzfed.zzd(zzfedVar).zzm, zzfed.zzd(zzfedVar).zzn, zzfed.zzd(zzfedVar).zzo, zzfed.zzd(zzfedVar).zzp, zzfed.zzd(zzfedVar).zzq, zzfed.zzd(zzfedVar).zzr, zzfed.zzd(zzfedVar).zzs, zzfed.zzd(zzfedVar).zzt, zzfed.zzd(zzfedVar).zzu, zzfed.zzd(zzfedVar).zzv, zzt.zza(zzfed.zzd(zzfedVar).zzw), zzfed.zzd(zzfedVar).zzx);
        if (zzfed.zzj(zzfedVar) != null) {
            zzbkqVar = zzfed.zzj(zzfedVar);
        } else {
            zzbkqVar = zzfed.zzk(zzfedVar) != null ? zzfed.zzk(zzfedVar).zzf : null;
        }
        this.zza = zzbkqVar;
        this.zzg = zzfed.zzI(zzfedVar);
        this.zzh = zzfed.zzJ(zzfedVar);
        if (zzfed.zzI(zzfedVar) == null) {
            zzbnwVar = null;
        } else {
            zzbnwVar = zzfed.zzk(zzfedVar) == null ? new zzbnw(new NativeAdOptions.Builder().build()) : zzfed.zzk(zzfedVar);
        }
        this.zzi = zzbnwVar;
        this.zzj = zzfed.zzh(zzfedVar);
        this.zzk = zzfed.zza(zzfedVar);
        this.zzl = zzfed.zzb(zzfedVar);
        this.zzm = zzfed.zzc(zzfedVar);
        this.zzn = zzfed.zzi(zzfedVar);
        this.zzb = zzfed.zzl(zzfedVar);
        this.zzo = new zzfdv(zzfed.zzn(zzfedVar), null);
        this.zzp = zzfed.zzK(zzfedVar);
        this.zzc = zzfed.zzm(zzfedVar);
    }

    public final zzbpz zza() {
        PublisherAdViewOptions publisherAdViewOptions = this.zzm;
        if (publisherAdViewOptions == null && this.zzl == null) {
            return null;
        }
        return publisherAdViewOptions != null ? publisherAdViewOptions.zzb() : this.zzl.zza();
    }
}
