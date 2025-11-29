package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.media.AudioTrack;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.TooltipCompatHandler;
import androidx.core.view.PointerIconCompat;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.google.android.exoplayer2.SimpleExoPlayer;
import com.google.android.exoplayer2.audio.Sonic;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeoutException;

/* loaded from: classes6.dex */
public final class zziu extends zzi implements zzbw {
    public float zzA;
    public boolean zzB;
    public List zzC;
    public boolean zzD;
    public boolean zzE;
    public zzo zzF;
    public zzct zzG;
    public final zzil[] zzb;
    public final zzeb zzc = new zzeb(zzdz.zza);
    public final Context zzd;
    public final zzhf zze;
    public final zzir zzf;
    public final zzit zzg;
    public final CopyOnWriteArraySet<zzbt> zzh;
    public final zzlb zzi;
    public final zzfs zzj;
    public final zzfw zzk;
    public final zzja zzl;
    public final zzjb zzm;
    public final zzjc zzn;
    @Nullable
    public zzab zzo;
    @Nullable
    public zzab zzp;
    @Nullable
    public AudioTrack zzq;
    @Nullable
    public Object zzr;
    @Nullable
    public Surface zzs;
    public int zzt;
    public int zzu;
    public int zzv;
    @Nullable
    public zzfy zzw;
    @Nullable
    public zzfy zzx;
    public int zzy;
    public zzg zzz;

    public zziu(zzip zzipVar) {
        zziu zziuVar;
        Throwable th;
        Context context;
        zzlb zzlbVar;
        zzg zzgVar;
        Looper looper;
        zzcoa zzcoaVar;
        zzsv zzsvVar;
        zzqk zzqkVar;
        zzhs zzhsVar;
        zzte zzteVar;
        zzio zzioVar;
        zzgb zzgbVar;
        zzdz zzdzVar;
        Looper looper2;
        Context context2;
        Context context3;
        Context context4;
        Context context5;
        Context context6;
        try {
            context = zzipVar.zza;
            this.zzd = context.getApplicationContext();
            zzlbVar = zzipVar.zzg;
            this.zzi = zzlbVar;
            zzgVar = zzipVar.zzi;
            this.zzz = zzgVar;
            this.zzt = 1;
            this.zzB = false;
            this.zzf = new zzir(this, null);
            this.zzg = new zzit(null);
            this.zzh = new CopyOnWriteArraySet<>();
            looper = zzipVar.zzh;
            Handler handler = new Handler(looper);
            zzcoaVar = zzipVar.zzl;
            zzir zzirVar = this.zzf;
            this.zzb = zzcoaVar.zza(handler, zzirVar, zzirVar, zzirVar, zzirVar);
            this.zzA = 1.0f;
            if (zzfn.zza < 21) {
                AudioTrack audioTrack = this.zzq;
                if (!(audioTrack == null || audioTrack.getAudioSessionId() == 0)) {
                    this.zzq.release();
                    this.zzq = null;
                }
                if (this.zzq == null) {
                    this.zzq = new AudioTrack(3, Sonic.AMDF_FREQUENCY, 4, 2, 2, 0, 0);
                }
                this.zzy = this.zzq.getAudioSessionId();
            } else {
                this.zzy = zzk.zza(this.zzd);
            }
            this.zzC = Collections.emptyList();
            this.zzD = true;
            zzbp zzbpVar = new zzbp();
            zzbpVar.zzc(20, 21, 22, 23, 24, 25, 26, 27);
            zzbr zze = zzbpVar.zze();
            zzil[] zzilVarArr = this.zzb;
            zzsvVar = zzipVar.zzc;
            zzqkVar = zzipVar.zzd;
            zzhsVar = zzipVar.zze;
            zzteVar = zzipVar.zzf;
            zzlb zzlbVar2 = this.zzi;
            zzioVar = zzipVar.zzj;
            zzgbVar = zzipVar.zzm;
            zzdzVar = zzipVar.zzb;
            looper2 = zzipVar.zzh;
            try {
                zzhf zzhfVar = new zzhf(zzilVarArr, zzsvVar, zzqkVar, zzhsVar, zzteVar, zzlbVar2, true, zzioVar, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS, TooltipCompatHandler.HOVER_HIDE_TIMEOUT_MS, zzgbVar, 500L, false, zzdzVar, looper2, this, zze, null);
                zziuVar = this;
                try {
                    zziuVar.zze = zzhfVar;
                    zzhfVar.zzx(zziuVar.zzf);
                    zziuVar.zze.zzw(zziuVar.zzf);
                    context2 = zzipVar.zza;
                    zziuVar.zzj = new zzfs(context2, handler, zziuVar.zzf);
                    context3 = zzipVar.zza;
                    zziuVar.zzk = new zzfw(context3, handler, zziuVar.zzf);
                    zzfn.zzP(null, null);
                    context4 = zzipVar.zza;
                    zzja zzjaVar = new zzja(context4, handler, zziuVar.zzf);
                    zziuVar.zzl = zzjaVar;
                    int i = zziuVar.zzz.zzc;
                    zzjaVar.zzf(3);
                    context5 = zzipVar.zza;
                    zziuVar.zzm = new zzjb(context5);
                    context6 = zzipVar.zza;
                    zziuVar.zzn = new zzjc(context6);
                    zziuVar.zzF = zzac(zziuVar.zzl);
                    zziuVar.zzG = zzct.zza;
                    zziuVar.zzae(1, 10, Integer.valueOf(zziuVar.zzy));
                    zziuVar.zzae(2, 10, Integer.valueOf(zziuVar.zzy));
                    zziuVar.zzae(1, 3, zziuVar.zzz);
                    zziuVar.zzae(2, 4, Integer.valueOf(zziuVar.zzt));
                    zziuVar.zzae(2, 5, 0);
                    zziuVar.zzae(1, 9, Boolean.valueOf(zziuVar.zzB));
                    zziuVar.zzae(2, 7, zziuVar.zzg);
                    zziuVar.zzae(6, 8, zziuVar.zzg);
                    zziuVar.zzc.zze();
                } catch (Throwable th2) {
                    th = th2;
                    zziuVar.zzc.zze();
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                zziuVar = this;
            }
        } catch (Throwable th4) {
            th = th4;
            zziuVar = this;
        }
    }

    public static /* bridge */ /* synthetic */ CopyOnWriteArraySet zzA(zziu zziuVar) {
        return zziuVar.zzh;
    }

    public static /* bridge */ /* synthetic */ void zzB(zziu zziuVar, zzfy zzfyVar) {
        zziuVar.zzx = zzfyVar;
    }

    public static /* bridge */ /* synthetic */ void zzC(zziu zziuVar, zzab zzabVar) {
        zziuVar.zzp = zzabVar;
    }

    public static /* bridge */ /* synthetic */ void zzD(zziu zziuVar, zzo zzoVar) {
        zziuVar.zzF = zzoVar;
    }

    public static /* bridge */ /* synthetic */ void zzE(zziu zziuVar, boolean z) {
        zziuVar.zzB = z;
    }

    public static /* bridge */ /* synthetic */ void zzF(zziu zziuVar, zzfy zzfyVar) {
        zziuVar.zzw = zzfyVar;
    }

    public static /* bridge */ /* synthetic */ void zzG(zziu zziuVar, zzab zzabVar) {
        zziuVar.zzo = zzabVar;
    }

    public static /* bridge */ /* synthetic */ void zzH(zziu zziuVar, zzct zzctVar) {
        zziuVar.zzG = zzctVar;
    }

    public static /* bridge */ /* synthetic */ void zzI(zziu zziuVar, int i, int i2) {
        zziuVar.zzad(i, i2);
    }

    public static /* bridge */ /* synthetic */ void zzJ(zziu zziuVar) {
        zziuVar.zzi.zzt(zziuVar.zzB);
        Iterator<zzbt> it = zziuVar.zzh.iterator();
        while (it.hasNext()) {
            it.next().zzt(zziuVar.zzB);
        }
    }

    public static /* bridge */ /* synthetic */ void zzL(zziu zziuVar, SurfaceTexture surfaceTexture) {
        Surface surface = new Surface(surfaceTexture);
        zziuVar.zzag(surface);
        zziuVar.zzs = surface;
    }

    public static /* bridge */ /* synthetic */ void zzM(zziu zziuVar, Object obj) {
        zziuVar.zzag(null);
    }

    public static /* synthetic */ void zzO(zziu zziuVar) {
        int zzr = zziuVar.zzr();
        if (zzr == 2 || zzr == 3) {
            zziuVar.zzai();
            zziuVar.zze.zzH();
            zziuVar.zzaa();
            zziuVar.zzaa();
        }
    }

    public static /* bridge */ /* synthetic */ boolean zzZ(zziu zziuVar) {
        return zziuVar.zzB;
    }

    public static int zzab(boolean z, int i) {
        return (!z || i == 1) ? 1 : 2;
    }

    public static zzo zzac(zzja zzjaVar) {
        return new zzo(0, zzjaVar.zzb(), zzjaVar.zza());
    }

    public final void zzad(int i, int i2) {
        if (i != this.zzu || i2 != this.zzv) {
            this.zzu = i;
            this.zzv = i2;
            this.zzi.zzbk(i, i2);
            Iterator<zzbt> it = this.zzh.iterator();
            while (it.hasNext()) {
                it.next().zzbk(i, i2);
            }
        }
    }

    private final void zzae(int i, int i2, @Nullable Object obj) {
        zzil[] zzilVarArr = this.zzb;
        int length = zzilVarArr.length;
        for (int i3 = 0; i3 < 2; i3++) {
            zzil zzilVar = zzilVarArr[i3];
            if (zzilVar.zzb() == i) {
                zzii zzv = this.zze.zzv(zzilVar);
                zzv.zzf(i2);
                zzv.zze(obj);
                zzv.zzd();
            }
        }
    }

    public final void zzaf() {
        zzae(1, 2, Float.valueOf(this.zzA * this.zzk.zza()));
    }

    public final void zzag(@Nullable Object obj) {
        boolean z;
        ArrayList<zzii> arrayList = new ArrayList();
        zzil[] zzilVarArr = this.zzb;
        int length = zzilVarArr.length;
        int i = 0;
        while (true) {
            z = true;
            if (i >= 2) {
                break;
            }
            zzil zzilVar = zzilVarArr[i];
            if (zzilVar.zzb() == 2) {
                zzii zzv = this.zze.zzv(zzilVar);
                zzv.zzf(1);
                zzv.zze(obj);
                zzv.zzd();
                arrayList.add(zzv);
            }
            i++;
        }
        Object obj2 = this.zzr;
        if (obj2 == null || obj2 == obj) {
            z = false;
        } else {
            try {
                for (zzii zziiVar : arrayList) {
                    zziiVar.zzi(2000L);
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (TimeoutException unused2) {
            }
            z = false;
            Object obj3 = this.zzr;
            Surface surface = this.zzs;
            if (obj3 == surface) {
                surface.release();
                this.zzs = null;
            }
        }
        this.zzr = obj;
        if (z) {
            this.zze.zzG(false, zzgg.zzd(new zzhq(3), PointerIconCompat.TYPE_HELP));
        }
    }

    public final void zzah(boolean z, int i, int i2) {
        int i3 = 1;
        boolean z2 = z && i != -1;
        if (!z2 || i == 1) {
            i3 = 0;
        }
        this.zze.zzF(z2, i3, i2);
    }

    private final void zzai() {
        this.zzc.zzb();
        if (Thread.currentThread() != this.zze.zzu().getThread()) {
            String zzD = zzfn.zzD("Player is accessed on the wrong thread.\nCurrent thread: '%s'\nExpected thread: '%s'\nSee https://exoplayer.dev/issues/player-accessed-on-wrong-thread", Thread.currentThread().getName(), this.zze.zzu().getThread().getName());
            if (!this.zzD) {
                zzep.zzb(SimpleExoPlayer.TAG, zzD, this.zzE ? null : new IllegalStateException());
                this.zzE = true;
                return;
            }
            throw new IllegalStateException(zzD);
        }
    }

    public static /* bridge */ /* synthetic */ zzo zzv(zziu zziuVar) {
        return zziuVar.zzF;
    }

    public static /* bridge */ /* synthetic */ zzo zzw(zzja zzjaVar) {
        return zzac(zzjaVar);
    }

    public static /* bridge */ /* synthetic */ zzja zzx(zziu zziuVar) {
        return zziuVar.zzl;
    }

    public static /* bridge */ /* synthetic */ zzlb zzy(zziu zziuVar) {
        return zziuVar.zzi;
    }

    public static /* bridge */ /* synthetic */ Object zzz(zziu zziuVar) {
        return zziuVar.zzr;
    }

    public final void zzP(zzld zzldVar) {
        this.zzi.zzP(zzldVar);
    }

    public final void zzQ() {
        zzai();
        boolean zzaa = zzaa();
        int zzb = this.zzk.zzb(zzaa, 2);
        zzah(zzaa, zzb, zzab(zzaa, zzb));
        this.zze.zzC();
    }

    public final void zzR() {
        AudioTrack audioTrack;
        zzai();
        if (zzfn.zza < 21 && (audioTrack = this.zzq) != null) {
            audioTrack.release();
            this.zzq = null;
        }
        this.zzl.zze();
        this.zzk.zzd();
        this.zze.zzD();
        this.zzi.zzT();
        Surface surface = this.zzs;
        if (surface != null) {
            surface.release();
            this.zzs = null;
        }
        this.zzC = Collections.emptyList();
    }

    public final void zzS(zzld zzldVar) {
        this.zzi.zzU(zzldVar);
    }

    public final void zzT(zzqb zzqbVar) {
        zzai();
        this.zze.zzE(Collections.singletonList(zzqbVar), true);
    }

    public final void zzU(boolean z) {
        zzai();
        int zzb = this.zzk.zzb(z, zzr());
        zzah(z, zzb, zzab(z, zzb));
    }

    @Deprecated
    public final void zzV(boolean z) {
        this.zzD = false;
    }

    public final void zzW(@Nullable Surface surface) {
        zzai();
        zzag(surface);
        int i = surface == null ? 0 : -1;
        zzad(i, i);
    }

    public final void zzX(float f) {
        zzai();
        float zza = zzfn.zza(f, 0.0f, 1.0f);
        if (this.zzA != zza) {
            this.zzA = zza;
            zzaf();
            this.zzi.zzbl(zza);
            Iterator<zzbt> it = this.zzh.iterator();
            while (it.hasNext()) {
                it.next().zzbl(zza);
            }
        }
    }

    @Deprecated
    public final void zzY(boolean z) {
        zzai();
        this.zzk.zzb(zzaa(), 1);
        this.zze.zzG(false, null);
        this.zzC = Collections.emptyList();
    }

    public final boolean zzaa() {
        zzai();
        return this.zze.zzI();
    }

    @Override // com.google.android.gms.internal.ads.zzbw
    public final int zze() {
        zzai();
        return this.zze.zze();
    }

    @Override // com.google.android.gms.internal.ads.zzbw
    public final int zzf() {
        zzai();
        return this.zze.zzf();
    }

    @Override // com.google.android.gms.internal.ads.zzbw
    public final int zzg() {
        zzai();
        return this.zze.zzg();
    }

    @Override // com.google.android.gms.internal.ads.zzbw
    public final int zzh() {
        zzai();
        return this.zze.zzh();
    }

    @Override // com.google.android.gms.internal.ads.zzbw
    public final int zzi() {
        zzai();
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbw
    public final long zzj() {
        zzai();
        return this.zze.zzj();
    }

    @Override // com.google.android.gms.internal.ads.zzbw
    public final long zzk() {
        zzai();
        return this.zze.zzk();
    }

    @Override // com.google.android.gms.internal.ads.zzbw
    public final long zzl() {
        zzai();
        return this.zze.zzl();
    }

    @Override // com.google.android.gms.internal.ads.zzbw
    public final zzcd zzm() {
        zzai();
        return this.zze.zzm();
    }

    @Override // com.google.android.gms.internal.ads.zzbw
    public final void zzn(int i, long j) {
        zzai();
        this.zzi.zzR();
        this.zze.zzn(i, j);
    }

    @Override // com.google.android.gms.internal.ads.zzbw
    public final boolean zzo() {
        zzai();
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzbw
    public final boolean zzp() {
        zzai();
        return this.zze.zzp();
    }

    public final int zzr() {
        zzai();
        return this.zze.zzq();
    }

    public final int zzs() {
        zzai();
        this.zze.zzr();
        return 2;
    }

    public final long zzt() {
        zzai();
        return this.zze.zzs();
    }

    public final long zzu() {
        zzai();
        return this.zze.zzt();
    }
}
