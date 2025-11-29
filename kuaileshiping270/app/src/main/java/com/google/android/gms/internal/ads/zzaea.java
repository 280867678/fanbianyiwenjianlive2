package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.C1080C;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* loaded from: classes6.dex */
public final class zzaea implements zzadr {
    public final zzaes zza;
    public long zze;
    public String zzg;
    public zzxt zzh;
    public zzadz zzi;
    public boolean zzj;
    public boolean zzl;
    public final boolean[] zzf = new boolean[3];
    public final zzaeg zzb = new zzaeg(7, 128);
    public final zzaeg zzc = new zzaeg(8, 128);
    public final zzaeg zzd = new zzaeg(6, 128);
    public long zzk = C1080C.TIME_UNSET;
    public final zzfd zzm = new zzfd();

    public zzaea(zzaes zzaesVar, boolean z, boolean z2) {
        this.zza = zzaesVar;
    }

    @RequiresNonNull({"sampleReader"})
    private final void zzf(byte[] bArr, int i, int i2) {
        if (!this.zzj) {
            this.zzb.zza(bArr, i, i2);
            this.zzc.zza(bArr, i, i2);
        }
        this.zzd.zza(bArr, i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0185 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.zzadr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zza(com.google.android.gms.internal.ads.zzfd r20) {
        /*
            Method dump skipped, instructions count: 409
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaea.zza(com.google.android.gms.internal.ads.zzfd):void");
    }

    @Override // com.google.android.gms.internal.ads.zzadr
    public final void zzb(zzws zzwsVar, zzafd zzafdVar) {
        zzafdVar.zzc();
        this.zzg = zzafdVar.zzb();
        zzxt zzv = zzwsVar.zzv(zzafdVar.zza(), 2);
        this.zzh = zzv;
        this.zzi = new zzadz(zzv, false, false);
        this.zza.zzb(zzwsVar, zzafdVar);
    }

    @Override // com.google.android.gms.internal.ads.zzadr
    public final void zzc() {
    }

    @Override // com.google.android.gms.internal.ads.zzadr
    public final void zzd(long j, int i) {
        if (j != C1080C.TIME_UNSET) {
            this.zzk = j;
        }
        this.zzl |= (i & 2) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzadr
    public final void zze() {
        this.zze = 0L;
        this.zzl = false;
        this.zzk = C1080C.TIME_UNSET;
        zzeu.zze(this.zzf);
        this.zzb.zzb();
        this.zzc.zzb();
        this.zzd.zzb();
        zzadz zzadzVar = this.zzi;
        if (zzadzVar != null) {
            zzadzVar.zzc();
        }
    }
}
