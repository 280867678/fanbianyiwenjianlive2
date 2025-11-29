package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.io.IOException;

/* loaded from: classes6.dex */
public final class zzauf implements zzawi {
    public final /* synthetic */ zzaui zza;
    public final Uri zzb;
    public final zzavw zzc;
    public final zzaug zzd;
    public final zzawo zze;
    public final zzaro zzf;
    public volatile boolean zzg;
    public boolean zzh;
    public long zzi;
    public long zzj;

    public zzauf(zzaui zzauiVar, Uri uri, zzavw zzavwVar, zzaug zzaugVar, zzawo zzawoVar) {
        this.zza = zzauiVar;
        if (uri != null) {
            this.zzb = uri;
            if (zzavwVar != null) {
                this.zzc = zzavwVar;
                if (zzaugVar != null) {
                    this.zzd = zzaugVar;
                    this.zze = zzawoVar;
                    this.zzf = new zzaro();
                    this.zzh = true;
                    this.zzj = -1L;
                    return;
                }
                throw null;
            }
            throw null;
        }
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzawi
    public final void zzb() {
        this.zzg = true;
    }

    @Override // com.google.android.gms.internal.ads.zzawi
    public final void zzc() throws IOException, InterruptedException {
        zzari zzariVar;
        Throwable th;
        long j;
        while (!this.zzg) {
            int i = 0;
            try {
                long j2 = this.zzf.zza;
                long zzb = this.zzc.zzb(new zzavy(this.zzb, null, j2, j2, -1L, null, 0));
                this.zzj = zzb;
                if (zzb != -1) {
                    j = j2;
                    zzb += j;
                    this.zzj = zzb;
                } else {
                    j = j2;
                }
                zzariVar = new zzari(this.zzc, j, zzb);
                try {
                    zzarj zzb2 = this.zzd.zzb(zzariVar, this.zzc.zzc());
                    if (this.zzh) {
                        zzb2.zze(j, this.zzi);
                        this.zzh = false;
                    }
                    long j3 = j;
                    int i2 = 0;
                    while (true) {
                        if (i2 != 0) {
                            break;
                        }
                        try {
                            if (this.zzg) {
                                i2 = 0;
                                break;
                            }
                            this.zze.zza();
                            i2 = zzb2.zzf(zzariVar, this.zzf);
                            if (zzariVar.zzd() > zzaui.zzf(this.zza) + j3) {
                                j3 = zzariVar.zzd();
                                this.zze.zzb();
                                zzaui.zzj(this.zza).post(zzaui.zzo(this.zza));
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            i = i2;
                            if (!(i == 1 || zzariVar == null)) {
                                this.zzf.zza = zzariVar.zzd();
                            }
                            zzaxb.zzm(this.zzc);
                            throw th;
                        }
                    }
                    if (i2 != 1) {
                        this.zzf.zza = zzariVar.zzd();
                        i = i2;
                    }
                    zzaxb.zzm(this.zzc);
                    if (i != 0) {
                        return;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                th = th4;
                zzariVar = null;
            }
        }
    }

    public final void zzd(long j, long j2) {
        this.zzf.zza = j;
        this.zzi = j2;
        this.zzh = true;
    }

    @Override // com.google.android.gms.internal.ads.zzawi
    public final boolean zze() {
        return this.zzg;
    }
}
