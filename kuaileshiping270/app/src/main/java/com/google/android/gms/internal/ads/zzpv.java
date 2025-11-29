package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C1080C;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* loaded from: classes6.dex */
public final class zzpv extends zzpk<Void> {
    public final zzqb zza;
    public final boolean zzb;
    public final zzcc zzc;
    public final zzca zzd;
    public zzpt zze;
    @Nullable
    public zzps zzf;
    public boolean zzg;
    public boolean zzh;
    public boolean zzi;

    public zzpv(zzqb zzqbVar, boolean z) {
        boolean z2;
        this.zza = zzqbVar;
        if (z) {
            zzqbVar.zzt();
            z2 = true;
        } else {
            z2 = false;
        }
        this.zzb = z2;
        this.zzc = new zzcc();
        this.zzd = new zzca();
        zzqbVar.zzF();
        this.zze = zzpt.zzq(zzqbVar.zzy());
    }

    private final Object zzD(Object obj) {
        return (zzpt.zzs(this.zze) == null || !obj.equals(zzpt.zzd)) ? obj : zzpt.zzs(this.zze);
    }

    @RequiresNonNull({"unpreparedMaskingMediaPeriod"})
    private final void zzE(long j) {
        zzps zzpsVar = this.zzf;
        int zza = this.zze.zza(zzpsVar.zza.zza);
        if (zza != -1) {
            zzpt zzptVar = this.zze;
            zzca zzcaVar = this.zzd;
            zzptVar.zzd(zza, zzcaVar, false);
            long j2 = zzcaVar.zze;
            if (j2 != C1080C.TIME_UNSET && j >= j2) {
                j = Math.max(0L, j2 - 1);
            }
            zzpsVar.zzs(j);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzqb
    public final void zzA(zzpy zzpyVar) {
        ((zzps) zzpyVar).zzt();
        if (zzpyVar == this.zzf) {
            this.zzf = null;
        }
    }

    /* renamed from: zzB */
    public final zzps zzC(zzpz zzpzVar, zztk zztkVar, long j) {
        zzps zzpsVar = new zzps(zzpzVar, zztkVar, j, null);
        zzpsVar.zzu(this.zza);
        if (this.zzh) {
            zzpsVar.zzr(zzpzVar.zzc(zzD(zzpzVar.zza)));
        } else {
            this.zzf = zzpsVar;
            if (!this.zzg) {
                this.zzg = true;
                zzx(null, this.zza);
            }
        }
        return zzpsVar;
    }

    @Override // com.google.android.gms.internal.ads.zzpk, com.google.android.gms.internal.ads.zzpc
    public final void zzm(@Nullable zzdx zzdxVar) {
        super.zzm(zzdxVar);
        if (!this.zzb) {
            this.zzg = true;
            zzx(null, this.zza);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzpk, com.google.android.gms.internal.ads.zzpc
    public final void zzp() {
        this.zzh = false;
        this.zzg = false;
        super.zzp();
    }

    @Override // com.google.android.gms.internal.ads.zzpk
    @Nullable
    public final /* bridge */ /* synthetic */ zzpz zzu(Void r2, zzpz zzpzVar) {
        Object obj = zzpzVar.zza;
        if (zzpt.zzs(this.zze) != null && zzpt.zzs(this.zze).equals(obj)) {
            obj = zzpt.zzd;
        }
        return zzpzVar.zzc(obj);
    }

    @Override // com.google.android.gms.internal.ads.zzpk, com.google.android.gms.internal.ads.zzqb
    public final void zzv() {
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b5 A[RETURN] */
    @Override // com.google.android.gms.internal.ads.zzpk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final /* bridge */ /* synthetic */ void zzw(java.lang.Void r12, com.google.android.gms.internal.ads.zzqb r13, com.google.android.gms.internal.ads.zzcd r14) {
        /*
            r11 = this;
            java.lang.Void r12 = (java.lang.Void) r12
            boolean r12 = r11.zzh
            r13 = 0
            if (r12 == 0) goto L1d
            com.google.android.gms.internal.ads.zzpt r12 = r11.zze
            com.google.android.gms.internal.ads.zzpt r12 = r12.zzp(r14)
            r11.zze = r12
            com.google.android.gms.internal.ads.zzps r12 = r11.zzf
            if (r12 == 0) goto L1a
            long r0 = r12.zzm()
            r11.zzE(r0)
        L1a:
            r12 = r13
            goto La0
        L1d:
            boolean r12 = r14.zzo()
            if (r12 == 0) goto L39
            boolean r12 = r11.zzi
            if (r12 == 0) goto L2e
            com.google.android.gms.internal.ads.zzpt r12 = r11.zze
            com.google.android.gms.internal.ads.zzpt r12 = r12.zzp(r14)
            goto L36
        L2e:
            java.lang.Object r12 = com.google.android.gms.internal.ads.zzcc.zza
            java.lang.Object r0 = com.google.android.gms.internal.ads.zzpt.zzd
            com.google.android.gms.internal.ads.zzpt r12 = com.google.android.gms.internal.ads.zzpt.zzr(r14, r12, r0)
        L36:
            r11.zze = r12
            goto L1a
        L39:
            com.google.android.gms.internal.ads.zzcc r12 = r11.zzc
            r0 = 0
            r1 = 0
            r14.zze(r0, r12, r1)
            com.google.android.gms.internal.ads.zzcc r12 = r11.zzc
            java.lang.Object r12 = r12.zzc
            com.google.android.gms.internal.ads.zzps r3 = r11.zzf
            if (r3 == 0) goto L67
            long r3 = r3.zzp()
            com.google.android.gms.internal.ads.zzpt r5 = r11.zze
            com.google.android.gms.internal.ads.zzps r6 = r11.zzf
            com.google.android.gms.internal.ads.zzpz r6 = r6.zza
            java.lang.Object r6 = r6.zza
            com.google.android.gms.internal.ads.zzca r7 = r11.zzd
            r5.zzn(r6, r7)
            com.google.android.gms.internal.ads.zzpt r5 = r11.zze
            com.google.android.gms.internal.ads.zzcc r6 = r11.zzc
            r5.zze(r0, r6, r1)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 == 0) goto L67
            r9 = r3
            goto L68
        L67:
            r9 = r1
        L68:
            com.google.android.gms.internal.ads.zzcc r6 = r11.zzc
            com.google.android.gms.internal.ads.zzca r7 = r11.zzd
            r8 = 0
            r5 = r14
            android.util.Pair r0 = r5.zzl(r6, r7, r8, r9)
            java.lang.Object r1 = r0.first
            java.lang.Object r0 = r0.second
            java.lang.Long r0 = (java.lang.Long) r0
            long r2 = r0.longValue()
            boolean r0 = r11.zzi
            if (r0 == 0) goto L87
            com.google.android.gms.internal.ads.zzpt r12 = r11.zze
            com.google.android.gms.internal.ads.zzpt r12 = r12.zzp(r14)
            goto L8b
        L87:
            com.google.android.gms.internal.ads.zzpt r12 = com.google.android.gms.internal.ads.zzpt.zzr(r14, r12, r1)
        L8b:
            r11.zze = r12
            com.google.android.gms.internal.ads.zzps r12 = r11.zzf
            if (r12 == 0) goto L1a
            r11.zzE(r2)
            com.google.android.gms.internal.ads.zzpz r12 = r12.zza
            java.lang.Object r14 = r12.zza
            java.lang.Object r14 = r11.zzD(r14)
            com.google.android.gms.internal.ads.zzpz r12 = r12.zzc(r14)
        La0:
            r14 = 1
            r11.zzi = r14
            r11.zzh = r14
            com.google.android.gms.internal.ads.zzpt r14 = r11.zze
            r11.zzn(r14)
            if (r12 == 0) goto Lb5
            com.google.android.gms.internal.ads.zzps r14 = r11.zzf
            if (r14 == 0) goto Lb4
            r14.zzr(r12)
            return
        Lb4:
            throw r13
        Lb5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzpv.zzw(java.lang.Object, com.google.android.gms.internal.ads.zzqb, com.google.android.gms.internal.ads.zzcd):void");
    }

    @Override // com.google.android.gms.internal.ads.zzqb
    public final zzaz zzy() {
        return this.zza.zzy();
    }

    public final zzcd zzz() {
        return this.zze;
    }
}
