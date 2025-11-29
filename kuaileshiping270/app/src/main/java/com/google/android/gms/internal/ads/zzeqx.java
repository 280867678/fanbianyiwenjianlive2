package com.google.android.gms.internal.ads;

import android.os.Bundle;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.exoplayer2.text.ttml.TtmlNode;

/* loaded from: classes6.dex */
public final class zzeqx implements zzevm<Bundle> {
    public final zzbfo zza;
    public final zzcjf zzb;
    public final boolean zzc;

    public zzeqx(zzbfo zzbfoVar, zzcjf zzcjfVar, boolean z) {
        this.zza = zzbfoVar;
        this.zzb = zzcjfVar;
        this.zzc = z;
    }

    @Override // com.google.android.gms.internal.ads.zzevm
    public final /* bridge */ /* synthetic */ void zza(Bundle bundle) {
        Bundle bundle2 = bundle;
        if (this.zzb.zzc >= ((Integer) zzbgq.zzc().zzb(zzblj.zzdJ)).intValue()) {
            bundle2.putString("app_open_version", ExifInterface.GPS_MEASUREMENT_2D);
        }
        if (((Boolean) zzbgq.zzc().zzb(zzblj.zzdK)).booleanValue()) {
            bundle2.putBoolean("app_switched", this.zzc);
        }
        zzbfo zzbfoVar = this.zza;
        if (zzbfoVar != null) {
            int i = zzbfoVar.zza;
            if (i == 1) {
                bundle2.putString("avo", TtmlNode.TAG_P);
            } else if (i == 2) {
                bundle2.putString("avo", "l");
            }
        }
    }
}
