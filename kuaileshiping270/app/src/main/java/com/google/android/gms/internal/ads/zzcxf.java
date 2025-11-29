package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import com.google.android.gms.ads.internal.overlay.zzo;
import com.google.android.gms.ads.internal.util.zze;
import com.google.android.gms.common.util.Clock;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.annotation.concurrent.GuardedBy;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class zzcxf implements zzaya, zzdfm, zzo, zzdfl {
    public final zzcxa zza;
    public final zzcxb zzb;
    public final zzbwt<JSONObject, JSONObject> zzd;
    public final Executor zze;
    public final Clock zzf;
    public final Set<zzcop> zzc = new HashSet();
    public final AtomicBoolean zzg = new AtomicBoolean(false);
    @GuardedBy("this")
    public final zzcxe zzh = new zzcxe();
    public boolean zzi = false;
    public WeakReference<?> zzj = new WeakReference<>(this);

    public zzcxf(zzbwq zzbwqVar, zzcxb zzcxbVar, Executor executor, zzcxa zzcxaVar, Clock clock) {
        this.zza = zzcxaVar;
        zzbwb<JSONObject> zzbwbVar = zzbwe.zza;
        this.zzd = zzbwqVar.zza("google.afma.activeView.handleUpdate", zzbwbVar, zzbwbVar);
        this.zzb = zzcxbVar;
        this.zze = executor;
        this.zzf = clock;
    }

    private final void zzk() {
        for (zzcop zzcopVar : this.zzc) {
            this.zza.zzf(zzcopVar);
        }
        this.zza.zze();
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzo
    public final void zzb() {
    }

    @Override // com.google.android.gms.internal.ads.zzdfm
    public final synchronized void zzbA(@Nullable Context context) {
        this.zzh.zzb = true;
        zzg();
    }

    @Override // com.google.android.gms.internal.ads.zzdfm
    public final synchronized void zzbB(@Nullable Context context) {
        this.zzh.zzb = false;
        zzg();
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzo
    public final void zzbK() {
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzo
    public final synchronized void zzbS() {
        this.zzh.zzb = false;
        zzg();
    }

    @Override // com.google.android.gms.internal.ads.zzdfm
    public final synchronized void zzby(@Nullable Context context) {
        this.zzh.zze = WebvttCueParser.TAG_UNDERLINE;
        zzg();
        zzk();
        this.zzi = true;
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzo
    public final synchronized void zzbz() {
        this.zzh.zzb = true;
        zzg();
    }

    @Override // com.google.android.gms.internal.ads.zzaya
    public final synchronized void zzc(zzaxz zzaxzVar) {
        zzcxe zzcxeVar = this.zzh;
        zzcxeVar.zza = zzaxzVar.zzj;
        zzcxeVar.zzf = zzaxzVar;
        zzg();
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzo
    public final void zze() {
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzo
    public final void zzf(int i) {
    }

    public final synchronized void zzg() {
        if (this.zzj.get() == null) {
            zzj();
        } else if (!this.zzi && this.zzg.get()) {
            try {
                this.zzh.zzd = this.zzf.elapsedRealtime();
                final JSONObject zza = this.zzb.zzb(this.zzh);
                for (final zzcop zzcopVar : this.zzc) {
                    this.zze.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcxd
                        @Override // java.lang.Runnable
                        public final void run() {
                            zzcop.this.zzl("AFMA_updateActiveView", zza);
                        }
                    });
                }
                zzcjp.zzb(this.zzd.zzb(zza), "ActiveViewListener.callActiveViewJs");
            } catch (Exception e) {
                zze.zzb("Failed to call ActiveViewJS", e);
            }
        }
    }

    public final synchronized void zzh(zzcop zzcopVar) {
        this.zzc.add(zzcopVar);
        this.zza.zzd(zzcopVar);
    }

    public final void zzi(Object obj) {
        this.zzj = new WeakReference<>(obj);
    }

    public final synchronized void zzj() {
        zzk();
        this.zzi = true;
    }

    @Override // com.google.android.gms.internal.ads.zzdfl
    public final synchronized void zzl() {
        if (this.zzg.compareAndSet(false, true)) {
            this.zza.zzc(this);
            zzg();
        }
    }
}
