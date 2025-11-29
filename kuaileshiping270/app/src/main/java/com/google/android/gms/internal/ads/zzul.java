package com.google.android.gms.internal.ads;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* loaded from: classes6.dex */
public final class zzul implements zzdi {
    public final zzdi zza;
    public long zzb;
    public Uri zzc;
    public Map<String, List<String>> zzd;

    public zzul(zzdi zzdiVar) {
        if (zzdiVar != null) {
            this.zza = zzdiVar;
            this.zzc = Uri.EMPTY;
            this.zzd = Collections.emptyMap();
            return;
        }
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzdi, com.google.android.gms.internal.ads.zzdv
    public final Map<String, List<String>> zza() {
        return this.zza.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzdi
    public final void zzb(zzdx zzdxVar) {
        if (zzdxVar != null) {
            this.zza.zzb(zzdxVar);
            return;
        }
        throw null;
    }

    public final long zzc() {
        return this.zzb;
    }

    public final Uri zzd() {
        return this.zzc;
    }

    public final Map<String, List<String>> zze() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzdg
    public final int zzg(byte[] bArr, int i, int i2) throws IOException {
        int zzg = this.zza.zzg(bArr, i, i2);
        if (zzg != -1) {
            this.zzb += zzg;
        }
        return zzg;
    }

    @Override // com.google.android.gms.internal.ads.zzdi
    public final long zzh(zzdm zzdmVar) throws IOException {
        this.zzc = zzdmVar.zza;
        this.zzd = Collections.emptyMap();
        long zzh = this.zza.zzh(zzdmVar);
        Uri zzi = zzi();
        if (zzi != null) {
            this.zzc = zzi;
            this.zzd = zza();
            return zzh;
        }
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzdi
    @Nullable
    public final Uri zzi() {
        return this.zza.zzi();
    }

    @Override // com.google.android.gms.internal.ads.zzdi
    public final void zzj() throws IOException {
        this.zza.zzj();
    }
}
