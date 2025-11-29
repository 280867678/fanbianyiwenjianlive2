package com.google.android.gms.internal.ads;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.List;

/* loaded from: classes6.dex */
public final class zzaf {
    @Nullable
    public String zza;
    @Nullable
    public Uri zzb;
    public final zzah zzc = new zzah();
    public final zzan zzd = new zzan(null);
    public final List zze = Collections.emptyList();
    public final zzfss<zzax> zzf = zzfss.zzo();
    public final zzaq zzg = new zzaq();

    public final zzaf zza(String str) {
        this.zza = str;
        return this;
    }

    public final zzaf zzb(@Nullable Uri uri) {
        this.zzb = uri;
        return this;
    }

    public final zzaz zzc() {
        Uri uri = this.zzb;
        zzaw zzawVar = uri != null ? new zzaw(uri, null, null, null, this.zze, null, this.zzf, null, null) : null;
        String str = this.zza;
        if (str == null) {
            str = "";
        }
        return new zzaz(str, new zzal(this.zzc, null), zzawVar, new zzas(this.zzg), zzbe.zza, null);
    }
}
