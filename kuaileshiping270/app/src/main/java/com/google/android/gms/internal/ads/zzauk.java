package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.Handler;
import com.google.android.exoplayer2.C1080C;
import java.io.IOException;

/* loaded from: classes6.dex */
public final class zzauk implements zzauo, zzaun {
    public final Uri zza;
    public final zzavv zzb;
    public final zzarl zzc;
    public final int zzd;
    public final Handler zze;
    public final zzauj zzf;
    public final zzapp zzg = new zzapp();
    public final int zzh;
    public zzaun zzi;
    public zzapr zzj;
    public boolean zzk;

    public zzauk(Uri uri, zzavv zzavvVar, zzarl zzarlVar, int i, Handler handler, zzauj zzaujVar, String str, int i2) {
        this.zza = uri;
        this.zzb = zzavvVar;
        this.zzc = zzarlVar;
        this.zzd = i;
        this.zze = handler;
        this.zzf = zzaujVar;
        this.zzh = i2;
    }

    @Override // com.google.android.gms.internal.ads.zzauo
    public final void zza() throws IOException {
    }

    @Override // com.google.android.gms.internal.ads.zzauo
    public final void zzb(zzaow zzaowVar, boolean z, zzaun zzaunVar) {
        this.zzi = zzaunVar;
        zzavb zzavbVar = new zzavb(C1080C.TIME_UNSET, false);
        this.zzj = zzavbVar;
        zzaunVar.zze(zzavbVar, null);
    }

    @Override // com.google.android.gms.internal.ads.zzauo
    public final void zzc(zzaum zzaumVar) {
        ((zzaui) zzaumVar).zzx();
    }

    @Override // com.google.android.gms.internal.ads.zzauo
    public final void zzd() {
        this.zzi = null;
    }

    @Override // com.google.android.gms.internal.ads.zzaun
    public final void zze(zzapr zzaprVar, Object obj) {
        zzapp zzappVar = this.zzg;
        boolean z = false;
        zzaprVar.zzd(0, zzappVar, false);
        if (zzappVar.zzc != C1080C.TIME_UNSET) {
            z = true;
        }
        if (!this.zzk || z) {
            this.zzj = zzaprVar;
            this.zzk = z;
            this.zzi.zze(zzaprVar, null);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzauo
    public final zzaum zzf(int i, zzavz zzavzVar) {
        zzawm.zzc(i == 0);
        return new zzaui(this.zza, this.zzb.zza(), this.zzc.zza(), this.zzd, this.zze, this.zzf, this, zzavzVar, null, this.zzh, null);
    }
}
