package com.google.android.gms.internal.ads;

import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import androidx.core.view.InputDeviceCompat;
import androidx.core.view.PointerIconCompat;
import androidx.media.AudioAttributesCompat;
import java.io.IOException;
import java.util.List;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* loaded from: classes6.dex */
public final class zzlb implements zzbt, zzlt, zzvp, zzqj, zztd, zznf {
    public final zzdz zza;
    public final zzca zzb = new zzca();
    public final zzcc zzc = new zzcc();
    public final zzla zzd = new zzla(this.zzb);
    public final SparseArray<zzlc> zze = new SparseArray<>();
    public zzeo<zzld> zzf;
    public zzbw zzg;
    public zzei zzh;
    public boolean zzi;

    public zzlb(zzdz zzdzVar) {
        this.zza = zzdzVar;
        this.zzf = new zzeo<>(zzfn.zzA(), zzdzVar, zzkw.zza);
    }

    public static /* synthetic */ void zzO(zzlb zzlbVar) {
        final zzlc zzM = zzlbVar.zzM();
        zzlbVar.zzV(zzM, 1036, new zzel() { // from class: com.google.android.gms.internal.ads.zzky
            @Override // com.google.android.gms.internal.ads.zzel
            public final void zza(Object obj) {
                zzld zzldVar = (zzld) obj;
            }
        });
        zzlbVar.zzf.zze();
    }

    private final zzlc zzY(@Nullable zzpz zzpzVar) {
        if (this.zzg != null) {
            zzcd zza = zzpzVar == null ? null : this.zzd.zza(zzpzVar);
            if (zzpzVar != null && zza != null) {
                return zzN(zza, zza.zzn(zzpzVar.zza, this.zzb).zzd, zzpzVar);
            }
            int zzg = ((zzi) this.zzg).zzg();
            zzcd zzm = this.zzg.zzm();
            if (zzg >= zzm.zzc()) {
                zzm = zzcd.zza;
            }
            return zzN(zzm, zzg, null);
        }
        throw null;
    }

    private final zzlc zzZ(int i, @Nullable zzpz zzpzVar) {
        zzbw zzbwVar = this.zzg;
        if (zzbwVar == null) {
            throw null;
        } else if (zzpzVar == null) {
            zzcd zzm = zzbwVar.zzm();
            if (i >= zzm.zzc()) {
                zzm = zzcd.zza;
            }
            return zzN(zzm, i, null);
        } else if (this.zzd.zza(zzpzVar) != null) {
            return zzY(zzpzVar);
        } else {
            return zzN(zzcd.zza, i, zzpzVar);
        }
    }

    private final zzlc zzaa() {
        return zzY(this.zzd.zzd());
    }

    private final zzlc zzab() {
        return zzY(this.zzd.zze());
    }

    @Override // com.google.android.gms.internal.ads.zzlt
    public final void zzA(final long j) {
        final zzlc zzab = zzab();
        zzV(zzab, PointerIconCompat.TYPE_COPY, new zzel(j) { // from class: com.google.android.gms.internal.ads.zzjm
            @Override // com.google.android.gms.internal.ads.zzel
            public final void zza(Object obj) {
                zzld zzldVar = (zzld) obj;
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzlt
    public final void zzB(final Exception exc) {
        final zzlc zzab = zzab();
        zzV(zzab, PointerIconCompat.TYPE_ZOOM_IN, new zzel() { // from class: com.google.android.gms.internal.ads.zzki
            @Override // com.google.android.gms.internal.ads.zzel
            public final void zza(Object obj) {
                zzld zzldVar = (zzld) obj;
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzlt
    public final void zzC(final int i, final long j, final long j2) {
        final zzlc zzab = zzab();
        zzV(zzab, PointerIconCompat.TYPE_NO_DROP, new zzel(i, j, j2) { // from class: com.google.android.gms.internal.ads.zzjj
            @Override // com.google.android.gms.internal.ads.zzel
            public final void zza(Object obj) {
                zzld zzldVar = (zzld) obj;
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzvp
    public final void zzD(final int i, final long j) {
        final zzlc zzaa = zzaa();
        zzV(zzaa, AudioAttributesCompat.FLAG_ALL, new zzel() { // from class: com.google.android.gms.internal.ads.zzji
            @Override // com.google.android.gms.internal.ads.zzel
            public final void zza(Object obj) {
                ((zzld) obj).zzf(zzlc.this, i, j);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzvp
    public final void zzE(final Object obj, final long j) {
        final zzlc zzab = zzab();
        zzV(zzab, 1027, new zzel() { // from class: com.google.android.gms.internal.ads.zzkk
            @Override // com.google.android.gms.internal.ads.zzel
            public final void zza(Object obj2) {
                ((zzld) obj2).zzj(zzlc.this, obj, j);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzvp
    public final void zzF(final Exception exc) {
        final zzlc zzab = zzab();
        zzV(zzab, 1038, new zzel() { // from class: com.google.android.gms.internal.ads.zzkj
            @Override // com.google.android.gms.internal.ads.zzel
            public final void zza(Object obj) {
                zzld zzldVar = (zzld) obj;
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzvp
    public final void zzG(final String str, final long j, final long j2) {
        final zzlc zzab = zzab();
        zzV(zzab, PointerIconCompat.TYPE_GRABBING, new zzel(str, j2, j) { // from class: com.google.android.gms.internal.ads.zzko
            public final /* synthetic */ String zzb;

            @Override // com.google.android.gms.internal.ads.zzel
            public final void zza(Object obj) {
                zzld zzldVar = (zzld) obj;
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzvp
    public final void zzH(final String str) {
        final zzlc zzab = zzab();
        zzV(zzab, 1024, new zzel() { // from class: com.google.android.gms.internal.ads.zzkm
            @Override // com.google.android.gms.internal.ads.zzel
            public final void zza(Object obj) {
                zzld zzldVar = (zzld) obj;
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzvp
    public final void zzI(final zzfy zzfyVar) {
        final zzlc zzaa = zzaa();
        zzV(zzaa, InputDeviceCompat.SOURCE_GAMEPAD, new zzel() { // from class: com.google.android.gms.internal.ads.zzka
            @Override // com.google.android.gms.internal.ads.zzel
            public final void zza(Object obj) {
                zzld zzldVar = (zzld) obj;
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzvp
    public final void zzJ(final zzfy zzfyVar) {
        final zzlc zzab = zzab();
        zzV(zzab, PointerIconCompat.TYPE_GRAB, new zzel() { // from class: com.google.android.gms.internal.ads.zzkb
            @Override // com.google.android.gms.internal.ads.zzel
            public final void zza(Object obj) {
                zzld zzldVar = (zzld) obj;
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzvp
    public final void zzK(final long j, final int i) {
        final zzlc zzaa = zzaa();
        zzV(zzaa, 1026, new zzel(j, i) { // from class: com.google.android.gms.internal.ads.zzjn
            @Override // com.google.android.gms.internal.ads.zzel
            public final void zza(Object obj) {
                zzld zzldVar = (zzld) obj;
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzvp
    public final void zzL(final zzab zzabVar, @Nullable final zzfz zzfzVar) {
        final zzlc zzab = zzab();
        zzV(zzab, 1022, new zzel() { // from class: com.google.android.gms.internal.ads.zzjp
            @Override // com.google.android.gms.internal.ads.zzel
            public final void zza(Object obj) {
                ((zzld) obj).zzk(zzlc.this, zzabVar, zzfzVar);
            }
        });
    }

    public final zzlc zzM() {
        return zzY(this.zzd.zzb());
    }

    @RequiresNonNull({"player"})
    public final zzlc zzN(zzcd zzcdVar, int i, @Nullable zzpz zzpzVar) {
        boolean z = true;
        zzpz zzpzVar2 = true == zzcdVar.zzo() ? null : zzpzVar;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (!zzcdVar.equals(this.zzg.zzm()) || i != ((zzi) this.zzg).zzg()) {
            z = false;
        }
        long j = 0;
        if (zzpzVar2 == null || !zzpzVar2.zzb()) {
            if (z) {
                j = this.zzg.zzj();
            } else if (!zzcdVar.zzo()) {
                long j2 = zzcdVar.zze(i, this.zzc, 0L).zzm;
                j = zzk.zzd(0L);
            }
        } else if (z && this.zzg.zze() == zzpzVar2.zzb && this.zzg.zzf() == zzpzVar2.zzc) {
            j = this.zzg.zzk();
        }
        return new zzlc(elapsedRealtime, zzcdVar, i, zzpzVar2, j, this.zzg.zzm(), ((zzi) this.zzg).zzg(), this.zzd.zzb(), this.zzg.zzk(), this.zzg.zzl());
    }

    @CallSuper
    public final void zzP(zzld zzldVar) {
        this.zzf.zzb(zzldVar);
    }

    public final /* synthetic */ void zzQ(zzbw zzbwVar, zzld zzldVar, zzw zzwVar) {
        SparseArray<zzlc> sparseArray = this.zze;
        SparseArray sparseArray2 = new SparseArray(zzwVar.zzb());
        for (int i = 0; i < zzwVar.zzb(); i++) {
            int zza = zzwVar.zza(i);
            zzlc zzlcVar = sparseArray.get(zza);
            if (zzlcVar != null) {
                sparseArray2.append(zza, zzlcVar);
            } else {
                throw null;
            }
        }
    }

    public final void zzR() {
        if (!this.zzi) {
            final zzlc zzM = zzM();
            this.zzi = true;
            zzV(zzM, -1, new zzel() { // from class: com.google.android.gms.internal.ads.zzjd
                @Override // com.google.android.gms.internal.ads.zzel
                public final void zza(Object obj) {
                    zzld zzldVar = (zzld) obj;
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.zztd
    public final void zzS(final int i, final long j, final long j2) {
        final zzlc zzY = zzY(this.zzd.zzc());
        zzV(zzY, PointerIconCompat.TYPE_CELL, new zzel(i, j, j2) { // from class: com.google.android.gms.internal.ads.zzjk
            @Override // com.google.android.gms.internal.ads.zzel
            public final void zza(Object obj) {
                zzld zzldVar = (zzld) obj;
            }
        });
    }

    @CallSuper
    public final void zzT() {
        zzei zzeiVar = this.zzh;
        zzdy.zzb(zzeiVar);
        zzeiVar.zzg(new Runnable() { // from class: com.google.android.gms.internal.ads.zzkx
            @Override // java.lang.Runnable
            public final void run() {
                zzlb.zzO(zzlb.this);
            }
        });
    }

    @CallSuper
    public final void zzU(zzld zzldVar) {
        this.zzf.zzf(zzldVar);
    }

    public final void zzV(zzlc zzlcVar, int i, zzel<zzld> zzelVar) {
        this.zze.put(i, zzlcVar);
        zzeo<zzld> zzeoVar = this.zzf;
        zzeoVar.zzd(i, zzelVar);
        zzeoVar.zzc();
    }

    @CallSuper
    public final void zzW(final zzbw zzbwVar, Looper looper) {
        zzfss zzfssVar;
        boolean z = true;
        if (this.zzg != null) {
            zzfssVar = this.zzd.zzb;
            if (!zzfssVar.isEmpty()) {
                z = false;
            }
        }
        zzdy.zzf(z);
        this.zzg = zzbwVar;
        this.zzh = this.zza.zza(looper, null);
        this.zzf = this.zzf.zza(looper, new zzem() { // from class: com.google.android.gms.internal.ads.zzkv
            @Override // com.google.android.gms.internal.ads.zzem
            public final void zza(Object obj, zzw zzwVar) {
                zzlb.this.zzQ(zzbwVar, (zzld) obj, zzwVar);
            }
        });
    }

    public final void zzX(List<zzpz> list, @Nullable zzpz zzpzVar) {
        zzla zzlaVar = this.zzd;
        zzbw zzbwVar = this.zzg;
        if (zzbwVar != null) {
            zzlaVar.zzh(list, zzpzVar, zzbwVar);
            return;
        }
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbs
    public final void zza(final zzbr zzbrVar) {
        final zzlc zzM = zzM();
        zzV(zzM, 13, new zzel() { // from class: com.google.android.gms.internal.ads.zzju
            @Override // com.google.android.gms.internal.ads.zzel
            public final void zza(Object obj) {
                zzld zzldVar = (zzld) obj;
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzbs
    public final void zzb(final boolean z) {
        final zzlc zzM = zzM();
        zzV(zzM, 3, new zzel(z) { // from class: com.google.android.gms.internal.ads.zzkp
            @Override // com.google.android.gms.internal.ads.zzel
            public final void zza(Object obj) {
                zzld zzldVar = (zzld) obj;
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzqj
    public final void zzbe(int i, @Nullable zzpz zzpzVar, final zzpw zzpwVar) {
        final zzlc zzZ = zzZ(i, zzpzVar);
        zzV(zzZ, PointerIconCompat.TYPE_WAIT, new zzel() { // from class: com.google.android.gms.internal.ads.zzkg
            @Override // com.google.android.gms.internal.ads.zzel
            public final void zza(Object obj) {
                zzld zzldVar = (zzld) obj;
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzqj
    public final void zzbf(int i, @Nullable zzpz zzpzVar, final zzpr zzprVar, final zzpw zzpwVar) {
        final zzlc zzZ = zzZ(i, zzpzVar);
        zzV(zzZ, PointerIconCompat.TYPE_HAND, new zzel() { // from class: com.google.android.gms.internal.ads.zzkc
            @Override // com.google.android.gms.internal.ads.zzel
            public final void zza(Object obj) {
                zzld zzldVar = (zzld) obj;
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzqj
    public final void zzbg(int i, @Nullable zzpz zzpzVar, final zzpr zzprVar, final zzpw zzpwVar) {
        final zzlc zzZ = zzZ(i, zzpzVar);
        zzV(zzZ, 1001, new zzel() { // from class: com.google.android.gms.internal.ads.zzkd
            @Override // com.google.android.gms.internal.ads.zzel
            public final void zza(Object obj) {
                zzld zzldVar = (zzld) obj;
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzbs
    public final void zzbh(@Nullable final zzaz zzazVar, final int i) {
        final zzlc zzM = zzM();
        zzV(zzM, 1, new zzel(zzazVar, i) { // from class: com.google.android.gms.internal.ads.zzjq
            public final /* synthetic */ zzaz zzb;

            @Override // com.google.android.gms.internal.ads.zzel
            public final void zza(Object obj) {
                zzld zzldVar = (zzld) obj;
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzbs
    public final void zzbi(final zzbe zzbeVar) {
        final zzlc zzM = zzM();
        zzV(zzM, 14, new zzel() { // from class: com.google.android.gms.internal.ads.zzjr
            @Override // com.google.android.gms.internal.ads.zzel
            public final void zza(Object obj) {
                zzld zzldVar = (zzld) obj;
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzbt
    public final /* synthetic */ void zzbj() {
    }

    @Override // com.google.android.gms.internal.ads.zzbt
    public final void zzbk(final int i, final int i2) {
        final zzlc zzab = zzab();
        zzV(zzab, 1029, new zzel(i, i2) { // from class: com.google.android.gms.internal.ads.zzjh
            @Override // com.google.android.gms.internal.ads.zzel
            public final void zza(Object obj) {
                zzld zzldVar = (zzld) obj;
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzbt
    public final void zzbl(final float f) {
        final zzlc zzab = zzab();
        zzV(zzab, PointerIconCompat.TYPE_ZOOM_OUT, new zzel(f) { // from class: com.google.android.gms.internal.ads.zzkz
            @Override // com.google.android.gms.internal.ads.zzel
            public final void zza(Object obj) {
                zzld zzldVar = (zzld) obj;
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzbs
    public final void zzc(final boolean z) {
        final zzlc zzM = zzM();
        zzV(zzM, 7, new zzel(z) { // from class: com.google.android.gms.internal.ads.zzkq
            @Override // com.google.android.gms.internal.ads.zzel
            public final void zza(Object obj) {
                zzld zzldVar = (zzld) obj;
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzqj
    public final void zzd(int i, @Nullable zzpz zzpzVar, final zzpr zzprVar, final zzpw zzpwVar, final IOException iOException, final boolean z) {
        final zzlc zzZ = zzZ(i, zzpzVar);
        zzV(zzZ, PointerIconCompat.TYPE_HELP, new zzel() { // from class: com.google.android.gms.internal.ads.zzkf
            @Override // com.google.android.gms.internal.ads.zzel
            public final void zza(Object obj) {
                ((zzld) obj).zzg(zzlc.this, zzprVar, zzpwVar, iOException, z);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzqj
    public final void zze(int i, @Nullable zzpz zzpzVar, final zzpr zzprVar, final zzpw zzpwVar) {
        final zzlc zzZ = zzZ(i, zzpzVar);
        zzV(zzZ, 1000, new zzel() { // from class: com.google.android.gms.internal.ads.zzke
            @Override // com.google.android.gms.internal.ads.zzel
            public final void zza(Object obj) {
                zzld zzldVar = (zzld) obj;
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzbs
    public final void zzf(final boolean z, final int i) {
        final zzlc zzM = zzM();
        zzV(zzM, 5, new zzel(z, i) { // from class: com.google.android.gms.internal.ads.zzkt
            @Override // com.google.android.gms.internal.ads.zzel
            public final void zza(Object obj) {
                zzld zzldVar = (zzld) obj;
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzbs
    public final void zzg(final zzbn zzbnVar) {
        final zzlc zzM = zzM();
        zzV(zzM, 12, new zzel() { // from class: com.google.android.gms.internal.ads.zzjt
            @Override // com.google.android.gms.internal.ads.zzel
            public final void zza(Object obj) {
                zzld zzldVar = (zzld) obj;
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzbs
    public final void zzh(final int i) {
        final zzlc zzM = zzM();
        zzV(zzM, 4, new zzel() { // from class: com.google.android.gms.internal.ads.zzje
            @Override // com.google.android.gms.internal.ads.zzel
            public final void zza(Object obj) {
                ((zzld) obj).zzh(zzlc.this, i);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzbs
    public final void zzi(final int i) {
        final zzlc zzM = zzM();
        zzV(zzM, 6, new zzel(i) { // from class: com.google.android.gms.internal.ads.zzjf
            @Override // com.google.android.gms.internal.ads.zzel
            public final void zza(Object obj) {
                zzld zzldVar = (zzld) obj;
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzbs
    public final void zzj(final zzbl zzblVar) {
        zzbf zzbfVar;
        final zzlc zzlcVar = null;
        if ((zzblVar instanceof zzgg) && (zzbfVar = ((zzgg) zzblVar).zzj) != null) {
            zzlcVar = zzY(new zzpz(zzbfVar));
        }
        if (zzlcVar == null) {
            zzlcVar = zzM();
        }
        zzV(zzlcVar, 10, new zzel() { // from class: com.google.android.gms.internal.ads.zzjs
            @Override // com.google.android.gms.internal.ads.zzel
            public final void zza(Object obj) {
                ((zzld) obj).zzi(zzlc.this, zzblVar);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzbs
    public final void zzk(final boolean z, final int i) {
        final zzlc zzM = zzM();
        zzV(zzM, -1, new zzel(z, i) { // from class: com.google.android.gms.internal.ads.zzku
            @Override // com.google.android.gms.internal.ads.zzel
            public final void zza(Object obj) {
                zzld zzldVar = (zzld) obj;
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzbs
    public final void zzl(final zzbv zzbvVar, final zzbv zzbvVar2, final int i) {
        if (i == 1) {
            this.zzi = false;
            i = 1;
        }
        zzla zzlaVar = this.zzd;
        zzbw zzbwVar = this.zzg;
        if (zzbwVar != null) {
            zzlaVar.zzg(zzbwVar);
            final zzlc zzM = zzM();
            zzV(zzM, 11, new zzel(i, zzbvVar, zzbvVar2) { // from class: com.google.android.gms.internal.ads.zzjl
                public final /* synthetic */ zzbv zzb;
                public final /* synthetic */ zzbv zzc;

                {
                    this.zzb = zzbvVar;
                    this.zzc = zzbvVar2;
                }

                @Override // com.google.android.gms.internal.ads.zzel
                public final void zza(Object obj) {
                    zzld zzldVar = (zzld) obj;
                }
            });
            return;
        }
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbs
    public final void zzm() {
        final zzlc zzM = zzM();
        zzV(zzM, -1, new zzel() { // from class: com.google.android.gms.internal.ads.zzks
            @Override // com.google.android.gms.internal.ads.zzel
            public final void zza(Object obj) {
                zzld zzldVar = (zzld) obj;
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzbs
    public final void zzn(zzcd zzcdVar, final int i) {
        zzla zzlaVar = this.zzd;
        zzbw zzbwVar = this.zzg;
        if (zzbwVar != null) {
            zzlaVar.zzi(zzbwVar);
            final zzlc zzM = zzM();
            zzV(zzM, 0, new zzel(i) { // from class: com.google.android.gms.internal.ads.zzjg
                @Override // com.google.android.gms.internal.ads.zzel
                public final void zza(Object obj) {
                    zzld zzldVar = (zzld) obj;
                }
            });
            return;
        }
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbs
    public final void zzo(final zzch zzchVar, final zzci zzciVar) {
        final zzlc zzM = zzM();
        zzV(zzM, 2, new zzel() { // from class: com.google.android.gms.internal.ads.zzjv
            @Override // com.google.android.gms.internal.ads.zzel
            public final void zza(Object obj) {
                zzld zzldVar = (zzld) obj;
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzbs
    public final void zzp(final zzcr zzcrVar) {
        final zzlc zzM = zzM();
        zzV(zzM, 2, new zzel() { // from class: com.google.android.gms.internal.ads.zzjw
            @Override // com.google.android.gms.internal.ads.zzel
            public final void zza(Object obj) {
                zzld zzldVar = (zzld) obj;
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzbt
    public final /* synthetic */ void zzq(zzo zzoVar) {
    }

    @Override // com.google.android.gms.internal.ads.zzbt
    public final /* synthetic */ void zzr(int i, boolean z) {
    }

    @Override // com.google.android.gms.internal.ads.zzlt
    public final void zzs(final Exception exc) {
        final zzlc zzab = zzab();
        zzV(zzab, 1037, new zzel() { // from class: com.google.android.gms.internal.ads.zzkh
            @Override // com.google.android.gms.internal.ads.zzel
            public final void zza(Object obj) {
                zzld zzldVar = (zzld) obj;
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzbt, com.google.android.gms.internal.ads.zzlt
    public final void zzt(final boolean z) {
        final zzlc zzab = zzab();
        zzV(zzab, PointerIconCompat.TYPE_TOP_LEFT_DIAGONAL_DOUBLE_ARROW, new zzel(z) { // from class: com.google.android.gms.internal.ads.zzkr
            @Override // com.google.android.gms.internal.ads.zzel
            public final void zza(Object obj) {
                zzld zzldVar = (zzld) obj;
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzlt
    public final void zzu(final String str, final long j, final long j2) {
        final zzlc zzab = zzab();
        zzV(zzab, PointerIconCompat.TYPE_VERTICAL_TEXT, new zzel(str, j2, j) { // from class: com.google.android.gms.internal.ads.zzkn
            public final /* synthetic */ String zzb;

            @Override // com.google.android.gms.internal.ads.zzel
            public final void zza(Object obj) {
                zzld zzldVar = (zzld) obj;
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzbt, com.google.android.gms.internal.ads.zzvp
    public final void zzv(final zzct zzctVar) {
        final zzlc zzab = zzab();
        zzV(zzab, 1028, new zzel() { // from class: com.google.android.gms.internal.ads.zzjx
            @Override // com.google.android.gms.internal.ads.zzel
            public final void zza(Object obj) {
                zzlc zzlcVar = zzlc.this;
                zzct zzctVar2 = zzctVar;
                ((zzld) obj).zzl(zzlcVar, zzctVar2);
                int i = zzctVar2.zzc;
                int i2 = zzctVar2.zzd;
                int i3 = zzctVar2.zze;
                float f = zzctVar2.zzf;
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzlt
    public final void zzw(final String str) {
        final zzlc zzab = zzab();
        zzV(zzab, PointerIconCompat.TYPE_ALL_SCROLL, new zzel() { // from class: com.google.android.gms.internal.ads.zzkl
            @Override // com.google.android.gms.internal.ads.zzel
            public final void zza(Object obj) {
                zzld zzldVar = (zzld) obj;
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzlt
    public final void zzx(final zzfy zzfyVar) {
        final zzlc zzaa = zzaa();
        zzV(zzaa, PointerIconCompat.TYPE_HORIZONTAL_DOUBLE_ARROW, new zzel() { // from class: com.google.android.gms.internal.ads.zzjy
            @Override // com.google.android.gms.internal.ads.zzel
            public final void zza(Object obj) {
                zzld zzldVar = (zzld) obj;
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzlt
    public final void zzy(final zzfy zzfyVar) {
        final zzlc zzab = zzab();
        zzV(zzab, PointerIconCompat.TYPE_TEXT, new zzel() { // from class: com.google.android.gms.internal.ads.zzjz
            @Override // com.google.android.gms.internal.ads.zzel
            public final void zza(Object obj) {
                zzld zzldVar = (zzld) obj;
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzlt
    public final void zzz(final zzab zzabVar, @Nullable final zzfz zzfzVar) {
        final zzlc zzab = zzab();
        zzV(zzab, PointerIconCompat.TYPE_ALIAS, new zzel() { // from class: com.google.android.gms.internal.ads.zzjo
            @Override // com.google.android.gms.internal.ads.zzel
            public final void zza(Object obj) {
                ((zzld) obj).zze(zzlc.this, zzabVar, zzfzVar);
            }
        });
    }
}
