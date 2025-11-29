package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.tencent.smtt.sdk.TbsReaderView;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* loaded from: classes6.dex */
public final class zzalm implements zzalp {
    @Nullable
    public static zzalm zzb;
    public final Context zzc;
    public final zzfnw zzd;
    public final zzfod zze;
    public final zzfof zzf;
    public final zzamm zzg;
    public final zzfmh zzh;
    public final Executor zzi;
    public final zzfoc zzj;
    public volatile boolean zzm;
    public final int zzo;
    @VisibleForTesting
    public volatile long zza = 0;
    public final Object zzl = new Object();
    public volatile boolean zzn = false;
    public final CountDownLatch zzk = new CountDownLatch(1);

    @VisibleForTesting
    public zzalm(@NonNull Context context, @NonNull zzfmh zzfmhVar, @NonNull zzfnw zzfnwVar, @NonNull zzfod zzfodVar, @NonNull zzfof zzfofVar, @NonNull zzamm zzammVar, @NonNull Executor executor, @NonNull zzfmc zzfmcVar, int i) {
        this.zzc = context;
        this.zzh = zzfmhVar;
        this.zzd = zzfnwVar;
        this.zze = zzfodVar;
        this.zzf = zzfofVar;
        this.zzg = zzammVar;
        this.zzi = executor;
        this.zzo = i;
        this.zzj = new zzalk(this, zzfmcVar);
    }

    public static synchronized zzalm zza(@NonNull String str, @NonNull Context context, boolean z, boolean z2) {
        zzalm zzb2;
        synchronized (zzalm.class) {
            zzb2 = zzb(str, context, Executors.newCachedThreadPool(), z, z2);
        }
        return zzb2;
    }

    @Deprecated
    public static synchronized zzalm zzb(@NonNull String str, @NonNull Context context, @NonNull Executor executor, boolean z, boolean z2) {
        zzalm zzalmVar;
        synchronized (zzalm.class) {
            if (zzb == null) {
                zzfmi zza = zzfmj.zza();
                zza.zza(str);
                zza.zzc(z);
                zzfmj zzd = zza.zzd();
                zzfmh zza2 = zzfmh.zza(context, executor, z2);
                zzalw zzc = ((Boolean) zzbgq.zzc().zzb(zzblj.zzcc)).booleanValue() ? zzalw.zzc(context) : null;
                zzfna zze = zzfna.zze(context, executor, zza2, zzd);
                zzaml zzamlVar = new zzaml(context);
                zzamm zzammVar = new zzamm(zzd, zze, new zzamz(context, zzamlVar), zzamlVar, zzc);
                int zzb2 = zzfnj.zzb(context, zza2);
                zzfmc zzfmcVar = new zzfmc();
                zzalm zzalmVar2 = new zzalm(context, zza2, new zzfnw(context, zzb2), new zzfod(context, zzb2, new zzalj(zza2), ((Boolean) zzbgq.zzc().zzb(zzblj.zzbB)).booleanValue()), new zzfof(context, zzammVar, zza2, zzfmcVar), zzammVar, executor, zzfmcVar, zzb2);
                zzb = zzalmVar2;
                zzalmVar2.zzm();
                zzb.zzo();
            }
            zzalmVar = zzb;
        }
        return zzalmVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0099, code lost:
        if (r4.zzd().zzj().equals(r5.zzj()) != false) goto L46;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* bridge */ /* synthetic */ void zzj(com.google.android.gms.internal.ads.zzalm r12) {
        /*
            Method dump skipped, instructions count: 320
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzalm.zzj(com.google.android.gms.internal.ads.zzalm):void");
    }

    private final zzfnv zzr(int i) {
        if (!zzfnj.zza(this.zzo)) {
            return null;
        }
        if (((Boolean) zzbgq.zzc().zzb(zzblj.zzbz)).booleanValue()) {
            return this.zze.zzc(1);
        }
        return this.zzd.zzd(1);
    }

    @Override // com.google.android.gms.internal.ads.zzalp
    public final String zze(Context context, String str, View view) {
        return zzf(context, str, view, null);
    }

    @Override // com.google.android.gms.internal.ads.zzalp
    public final String zzf(Context context, String str, View view, Activity activity) {
        zzo();
        zzfmk zza = this.zzf.zza();
        if (zza == null) {
            return "";
        }
        long currentTimeMillis = System.currentTimeMillis();
        String zza2 = zza.zza(context, null, str, view, activity);
        this.zzh.zzf(5000, System.currentTimeMillis() - currentTimeMillis, zza2, null);
        return zza2;
    }

    @Override // com.google.android.gms.internal.ads.zzalp
    public final String zzg(Context context) {
        zzo();
        zzfmk zza = this.zzf.zza();
        if (zza == null) {
            return "";
        }
        long currentTimeMillis = System.currentTimeMillis();
        String zzc = zza.zzc(context, null);
        this.zzh.zzf(TbsReaderView.ReaderCallback.HIDDEN_BAR, System.currentTimeMillis() - currentTimeMillis, zzc, null);
        return zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzalp
    public final String zzh(Context context, View view, Activity activity) {
        zzo();
        zzfmk zza = this.zzf.zza();
        if (zza == null) {
            return "";
        }
        long currentTimeMillis = System.currentTimeMillis();
        String zzb2 = zza.zzb(context, null, view, null);
        this.zzh.zzf(TbsReaderView.ReaderCallback.SHOW_BAR, System.currentTimeMillis() - currentTimeMillis, zzb2, null);
        return zzb2;
    }

    @Override // com.google.android.gms.internal.ads.zzalp
    public final void zzk(MotionEvent motionEvent) {
        zzfmk zza = this.zzf.zza();
        if (zza != null) {
            try {
                zza.zzd(null, motionEvent);
            } catch (zzfoe e) {
                this.zzh.zzc(e.zza(), -1L, e);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzalp
    public final void zzl(int i, int i2, int i3) {
    }

    public final synchronized void zzm() {
        long currentTimeMillis = System.currentTimeMillis();
        zzfnv zzr = zzr(1);
        if (zzr == null) {
            this.zzh.zzd(4013, System.currentTimeMillis() - currentTimeMillis);
        } else if (this.zzf.zzc(zzr)) {
            this.zzn = true;
            this.zzk.countDown();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzalp
    public final void zzn(View view) {
        this.zzg.zzd(view);
    }

    public final void zzo() {
        if (!this.zzm) {
            synchronized (this.zzl) {
                if (!this.zzm) {
                    if ((System.currentTimeMillis() / 1000) - this.zza >= 3600) {
                        zzfnv zzb2 = this.zzf.zzb();
                        if ((zzb2 == null || zzb2.zzd(3600L)) && zzfnj.zza(this.zzo)) {
                            this.zzi.execute(new zzall(this));
                        }
                    }
                }
            }
        }
    }

    public final synchronized boolean zzq() {
        return this.zzn;
    }
}
