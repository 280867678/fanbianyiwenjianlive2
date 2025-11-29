package com.google.android.gms.internal.ads;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public final class zzamm implements zzfog {
    public final zzfmj zza;
    public final zzfna zzb;
    public final zzamz zzc;
    public final zzaml zzd;
    public final zzalw zze;

    public zzamm(@NonNull zzfmj zzfmjVar, @NonNull zzfna zzfnaVar, @NonNull zzamz zzamzVar, @NonNull zzaml zzamlVar, @Nullable zzalw zzalwVar) {
        this.zza = zzfmjVar;
        this.zzb = zzfnaVar;
        this.zzc = zzamzVar;
        this.zzd = zzamlVar;
        this.zze = zzalwVar;
    }

    private final Map<String, Object> zze() {
        HashMap hashMap = new HashMap();
        zzajp zzb = this.zzb.zzb();
        hashMap.put(WebvttCueParser.TAG_VOICE, this.zza.zzb());
        hashMap.put("gms", Boolean.valueOf(this.zza.zzc()));
        hashMap.put("int", zzb.zzh());
        hashMap.put("up", Boolean.valueOf(this.zzd.zza()));
        hashMap.put(SsManifestParser.StreamIndexParser.KEY_FRAGMENT_START_TIME, new Throwable());
        return hashMap;
    }

    @Override // com.google.android.gms.internal.ads.zzfog
    public final Map<String, Object> zza() {
        Map<String, Object> zze = zze();
        zze.put("lts", Long.valueOf(this.zzc.zza()));
        return zze;
    }

    @Override // com.google.android.gms.internal.ads.zzfog
    public final Map<String, Object> zzb() {
        Map<String, Object> zze = zze();
        zzajp zza = this.zzb.zza();
        zze.put("gai", Boolean.valueOf(this.zza.zzd()));
        zze.put("did", zza.zzg());
        zze.put("dst", Integer.valueOf(zza.zzag() - 1));
        zze.put("doo", Boolean.valueOf(zza.zzad()));
        zzalw zzalwVar = this.zze;
        if (zzalwVar != null) {
            zze.put("nt", Long.valueOf(zzalwVar.zza()));
        }
        return zze;
    }

    @Override // com.google.android.gms.internal.ads.zzfog
    public final Map<String, Object> zzc() {
        return zze();
    }

    public final void zzd(View view) {
        this.zzc.zzd(view);
    }
}
