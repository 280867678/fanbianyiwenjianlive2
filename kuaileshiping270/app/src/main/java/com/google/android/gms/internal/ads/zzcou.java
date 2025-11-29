package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.util.List;
import java.util.Map;

/* loaded from: classes6.dex */
public final class zzcou implements zzfwm<Map<String, String>> {
    public final /* synthetic */ List zza;
    public final /* synthetic */ String zzb;
    public final /* synthetic */ Uri zzc;
    public final /* synthetic */ zzcow zzd;

    public zzcou(zzcow zzcowVar, List list, String str, Uri uri) {
        this.zzd = zzcowVar;
        this.zza = list;
        this.zzb = str;
        this.zzc = uri;
    }

    @Override // com.google.android.gms.internal.ads.zzfwm
    public final void zza(Throwable th) {
        String valueOf = String.valueOf(this.zzc);
        String.valueOf(valueOf).length();
        zzciz.zzj("Failed to parse gmsg params for: ".concat(String.valueOf(valueOf)));
    }

    @Override // com.google.android.gms.internal.ads.zzfwm
    public final /* bridge */ /* synthetic */ void zzb(Map<String, String> map) {
        this.zzd.zzO(map, this.zza, this.zzb);
    }
}
