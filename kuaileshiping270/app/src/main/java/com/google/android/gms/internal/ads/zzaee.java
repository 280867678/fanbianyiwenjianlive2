package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C1080C;

/* loaded from: classes6.dex */
public final class zzaee implements zzadr {
    @Nullable
    public final String zza;
    public final zzfd zzb;
    public final zzfc zzc;
    public zzxt zzd;
    public String zze;
    public zzab zzf;
    public int zzg;
    public int zzh;
    public int zzi;
    public int zzj;
    public long zzk = C1080C.TIME_UNSET;
    public boolean zzl;
    public int zzm;
    public int zzn;
    public int zzo;
    public boolean zzp;
    public long zzq;
    public int zzr;
    public long zzs;
    public int zzt;
    @Nullable
    public String zzu;

    public zzaee(@Nullable String str) {
        this.zza = str;
        zzfd zzfdVar = new zzfd(1024);
        this.zzb = zzfdVar;
        byte[] zzH = zzfdVar.zzH();
        this.zzc = new zzfc(zzH, zzH.length);
    }

    private final int zzf(zzfc zzfcVar) throws zzbj {
        int zza = zzfcVar.zza();
        zzvr zzb = zzvs.zzb(zzfcVar, true);
        this.zzu = zzb.zzc;
        this.zzr = zzb.zza;
        this.zzt = zzb.zzb;
        return zza - zzfcVar.zza();
    }

    public static long zzg(zzfc zzfcVar) {
        return zzfcVar.zzc((zzfcVar.zzc(2) + 1) * 8);
    }

    /* JADX WARN: Code restructure failed: missing block: B:65:0x0154, code lost:
        if (r14.zzl == false) goto L85;
     */
    @Override // com.google.android.gms.internal.ads.zzadr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zza(com.google.android.gms.internal.ads.zzfd r15) throws com.google.android.gms.internal.ads.zzbj {
        /*
            Method dump skipped, instructions count: 541
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaee.zza(com.google.android.gms.internal.ads.zzfd):void");
    }

    @Override // com.google.android.gms.internal.ads.zzadr
    public final void zzb(zzws zzwsVar, zzafd zzafdVar) {
        zzafdVar.zzc();
        this.zzd = zzwsVar.zzv(zzafdVar.zza(), 1);
        this.zze = zzafdVar.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzadr
    public final void zzc() {
    }

    @Override // com.google.android.gms.internal.ads.zzadr
    public final void zzd(long j, int i) {
        if (j != C1080C.TIME_UNSET) {
            this.zzk = j;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzadr
    public final void zze() {
        this.zzg = 0;
        this.zzk = C1080C.TIME_UNSET;
        this.zzl = false;
    }
}
