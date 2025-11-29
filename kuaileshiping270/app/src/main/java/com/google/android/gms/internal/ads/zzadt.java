package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C1080C;
import com.google.android.exoplayer2.extractor.p029ts.H262Reader;

/* loaded from: classes6.dex */
public final class zzadt implements zzadr {
    public static final double[] zza = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    public String zzb;
    public zzxt zzc;
    @Nullable
    public final zzafg zzd;
    @Nullable
    public final zzfd zze;
    @Nullable
    public final zzaeg zzf;
    public final boolean[] zzg;
    public final zzads zzh;
    public long zzi;
    public boolean zzj;
    public boolean zzk;
    public long zzl;
    public long zzm;
    public long zzn;
    public long zzo;
    public boolean zzp;
    public boolean zzq;

    public zzadt() {
        this(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01e2  */
    @Override // com.google.android.gms.internal.ads.zzadr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zza(com.google.android.gms.internal.ads.zzfd r20) {
        /*
            Method dump skipped, instructions count: 491
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzadt.zza(com.google.android.gms.internal.ads.zzfd):void");
    }

    @Override // com.google.android.gms.internal.ads.zzadr
    public final void zzb(zzws zzwsVar, zzafd zzafdVar) {
        zzafdVar.zzc();
        this.zzb = zzafdVar.zzb();
        this.zzc = zzwsVar.zzv(zzafdVar.zza(), 2);
        zzafg zzafgVar = this.zzd;
        if (zzafgVar != null) {
            zzafgVar.zzb(zzwsVar, zzafdVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzadr
    public final void zzc() {
    }

    @Override // com.google.android.gms.internal.ads.zzadr
    public final void zzd(long j, int i) {
        this.zzm = j;
    }

    @Override // com.google.android.gms.internal.ads.zzadr
    public final void zze() {
        zzeu.zze(this.zzg);
        this.zzh.zzb();
        zzaeg zzaegVar = this.zzf;
        if (zzaegVar != null) {
            zzaegVar.zzb();
        }
        this.zzi = 0L;
        this.zzj = false;
        this.zzm = C1080C.TIME_UNSET;
        this.zzo = C1080C.TIME_UNSET;
    }

    public zzadt(@Nullable zzafg zzafgVar) {
        zzfd zzfdVar;
        this.zzd = zzafgVar;
        this.zzg = new boolean[4];
        this.zzh = new zzads(128);
        if (zzafgVar != null) {
            this.zzf = new zzaeg(H262Reader.START_USER_DATA, 128);
            zzfdVar = new zzfd();
        } else {
            zzfdVar = null;
            this.zzf = null;
        }
        this.zze = zzfdVar;
        this.zzm = C1080C.TIME_UNSET;
        this.zzo = C1080C.TIME_UNSET;
    }
}
