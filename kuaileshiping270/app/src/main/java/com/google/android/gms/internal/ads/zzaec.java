package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.C1080C;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* loaded from: classes6.dex */
public final class zzaec implements zzadr {
    public final zzaes zza;
    public String zzb;
    public zzxt zzc;
    public zzaeb zzd;
    public boolean zze;
    public long zzl;
    public final boolean[] zzf = new boolean[3];
    public final zzaeg zzg = new zzaeg(32, 128);
    public final zzaeg zzh = new zzaeg(33, 128);
    public final zzaeg zzi = new zzaeg(34, 128);
    public final zzaeg zzj = new zzaeg(39, 128);
    public final zzaeg zzk = new zzaeg(40, 128);
    public long zzm = C1080C.TIME_UNSET;
    public final zzfd zzn = new zzfd();

    public zzaec(zzaes zzaesVar) {
        this.zza = zzaesVar;
    }

    @RequiresNonNull({"sampleReader"})
    private final void zzf(byte[] bArr, int i, int i2) {
        this.zzd.zzb(bArr, i, i2);
        if (!this.zze) {
            this.zzg.zza(bArr, i, i2);
            this.zzh.zza(bArr, i, i2);
            this.zzi.zza(bArr, i, i2);
        }
        this.zzj.zza(bArr, i, i2);
        this.zzk.zza(bArr, i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:156:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x03c5  */
    @Override // com.google.android.gms.internal.ads.zzadr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zza(com.google.android.gms.internal.ads.zzfd r37) {
        /*
            Method dump skipped, instructions count: 991
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaec.zza(com.google.android.gms.internal.ads.zzfd):void");
    }

    @Override // com.google.android.gms.internal.ads.zzadr
    public final void zzb(zzws zzwsVar, zzafd zzafdVar) {
        zzafdVar.zzc();
        this.zzb = zzafdVar.zzb();
        zzxt zzv = zzwsVar.zzv(zzafdVar.zza(), 2);
        this.zzc = zzv;
        this.zzd = new zzaeb(zzv);
        this.zza.zzb(zzwsVar, zzafdVar);
    }

    @Override // com.google.android.gms.internal.ads.zzadr
    public final void zzc() {
    }

    @Override // com.google.android.gms.internal.ads.zzadr
    public final void zzd(long j, int i) {
        if (j != C1080C.TIME_UNSET) {
            this.zzm = j;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzadr
    public final void zze() {
        this.zzl = 0L;
        this.zzm = C1080C.TIME_UNSET;
        zzeu.zze(this.zzf);
        this.zzg.zzb();
        this.zzh.zzb();
        this.zzi.zzb();
        this.zzj.zzb();
        this.zzk.zzb();
        zzaeb zzaebVar = this.zzd;
        if (zzaebVar != null) {
            zzaebVar.zzc();
        }
    }
}
