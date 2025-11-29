package com.google.android.gms.internal.ads;

import androidx.core.net.MailTo;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;

/* loaded from: classes6.dex */
public final class zzcxx {
    public final zzfio zza;
    public final zzdyz zzb;
    public final zzfdz zzc;

    public zzcxx(zzdyz zzdyzVar, zzfdz zzfdzVar, zzfio zzfioVar) {
        this.zza = zzfioVar;
        this.zzb = zzdyzVar;
        this.zzc = zzfdzVar;
    }

    public static String zzb(int i) {
        int i2 = i - 1;
        return i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? WebvttCueParser.TAG_UNDERLINE : "ac" : "cb" : MailTo.f53CC : "bb" : "h";
    }

    public final void zza(long j, int i) {
        if (((Boolean) zzbgq.zzc().zzb(zzblj.zzgq)).booleanValue()) {
            zzfio zzfioVar = this.zza;
            zzfin zzb = zzfin.zzb("ad_closed");
            zzb.zzg(this.zzc.zzb.zzb);
            zzb.zza("show_time", String.valueOf(j));
            zzb.zza("ad_format", "app_open_ad");
            zzb.zza("acr", zzb(i));
            zzfioVar.zzb(zzb);
            return;
        }
        zzdyy zza = this.zzb.zza();
        zza.zzd(this.zzc.zzb.zzb);
        zza.zzb("action", "ad_closed");
        zza.zzb("show_time", String.valueOf(j));
        zza.zzb("ad_format", "app_open_ad");
        zza.zzb("acr", zzb(i));
        zza.zzf();
    }
}
