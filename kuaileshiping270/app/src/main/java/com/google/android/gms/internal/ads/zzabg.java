package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C1080C;
import com.google.android.exoplayer2.extractor.mp3.Mp3Extractor;
import java.io.EOFException;
import java.io.IOException;

/* loaded from: classes6.dex */
public final class zzabg implements zzwp {
    public static final zzww zza = zzabe.zza;
    public static final zzzr zzb = zzabf.zza;
    public final zzfd zzc;
    public final zzxj zzd;
    public final zzxf zze;
    public final zzxh zzf;
    public final zzxt zzg;
    public zzws zzh;
    public zzxt zzi;
    public zzxt zzj;
    public int zzk;
    @Nullable
    public zzdd zzl;
    public long zzm;
    public long zzn;
    public long zzo;
    public int zzp;
    public zzabi zzq;
    public boolean zzr;

    public zzabg() {
        this(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0082 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0159  */
    @org.checkerframework.checker.nullness.qual.RequiresNonNull({"extractorOutput", "realTrackOutput"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final int zzf(com.google.android.gms.internal.ads.zzwq r17) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 617
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzabg.zzf(com.google.android.gms.internal.ads.zzwq):int");
    }

    private final long zzg(long j) {
        return this.zzm + ((j * 1000000) / this.zzd.zzd);
    }

    private final zzabi zzh(zzwq zzwqVar, boolean z) throws IOException {
        ((zzwk) zzwqVar).zzm(this.zzc.zzH(), 0, 4, false);
        this.zzc.zzF(0);
        this.zzd.zza(this.zzc.zze());
        return new zzabb(zzwqVar.zzc(), zzwqVar.zze(), this.zzd, false);
    }

    public static boolean zzi(int i, long j) {
        return ((long) (i & Mp3Extractor.MPEG_AUDIO_HEADER_MASK)) == (j & (-128000));
    }

    private final boolean zzj(zzwq zzwqVar) throws IOException {
        zzabi zzabiVar = this.zzq;
        if (zzabiVar != null) {
            long zzb2 = zzabiVar.zzb();
            if (zzb2 != -1 && zzwqVar.zzd() > zzb2 - 4) {
                return true;
            }
        }
        try {
            return !zzwqVar.zzm(this.zzc.zzH(), 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    private final boolean zzk(zzwq zzwqVar, boolean z) throws IOException {
        int i;
        int i2;
        int zzb2;
        int i3 = true != z ? 131072 : 32768;
        zzwqVar.zzj();
        if (zzwqVar.zze() == 0) {
            zzdd zza2 = this.zzf.zza(zzwqVar, null);
            this.zzl = zza2;
            if (zza2 != null) {
                this.zze.zzb(zza2);
            }
            i = (int) zzwqVar.zzd();
            if (!z) {
                ((zzwk) zzwqVar).zzo(i, false);
            }
            i2 = 0;
        } else {
            i2 = 0;
            i = 0;
        }
        int i4 = 0;
        int i5 = 0;
        while (true) {
            if (!zzj(zzwqVar)) {
                this.zzc.zzF(0);
                int zze = this.zzc.zze();
                if ((i2 == 0 || zzi(zze, i2)) && (zzb2 = zzxk.zzb(zze)) != -1) {
                    i4++;
                    if (i4 != 1) {
                        if (i4 == 4) {
                            break;
                        }
                    } else {
                        this.zzd.zza(zze);
                        i2 = zze;
                    }
                    ((zzwk) zzwqVar).zzl(zzb2 - 4, false);
                } else {
                    int i6 = i5 + 1;
                    if (i5 != i3) {
                        if (z) {
                            zzwqVar.zzj();
                            ((zzwk) zzwqVar).zzl(i + i6, false);
                        } else {
                            ((zzwk) zzwqVar).zzo(1, false);
                        }
                        i5 = i6;
                        i2 = 0;
                        i4 = 0;
                    } else if (z) {
                        return false;
                    } else {
                        throw zzbj.zza("Searched too many bytes.", null);
                    }
                }
            } else if (i4 <= 0) {
                throw new EOFException();
            }
        }
        if (z) {
            ((zzwk) zzwqVar).zzo(i + i5, false);
        } else {
            zzwqVar.zzj();
        }
        this.zzk = i2;
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzwp
    public final int zza(zzwq zzwqVar, zzxm zzxmVar) throws IOException {
        zzdy.zzb(this.zzi);
        int i = zzfn.zza;
        int zzf = zzf(zzwqVar);
        if (zzf == -1 && (this.zzq instanceof zzabc)) {
            if (this.zzq.zze() != zzg(this.zzn)) {
                zzabc zzabcVar = (zzabc) this.zzq;
                throw null;
            }
        }
        return zzf;
    }

    @Override // com.google.android.gms.internal.ads.zzwp
    public final void zzb(zzws zzwsVar) {
        this.zzh = zzwsVar;
        zzxt zzv = zzwsVar.zzv(0, 1);
        this.zzi = zzv;
        this.zzj = zzv;
        this.zzh.zzB();
    }

    @Override // com.google.android.gms.internal.ads.zzwp
    public final void zzc(long j, long j2) {
        this.zzk = 0;
        this.zzm = C1080C.TIME_UNSET;
        this.zzn = 0L;
        this.zzp = 0;
        zzabi zzabiVar = this.zzq;
        if (zzabiVar instanceof zzabc) {
            zzabc zzabcVar = (zzabc) zzabiVar;
            throw null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzwp
    public final boolean zzd(zzwq zzwqVar) throws IOException {
        return zzk(zzwqVar, true);
    }

    public final void zze() {
        this.zzr = true;
    }

    public zzabg(int i) {
        this.zzc = new zzfd(10);
        this.zzd = new zzxj();
        this.zze = new zzxf();
        this.zzm = C1080C.TIME_UNSET;
        this.zzf = new zzxh();
        zzwo zzwoVar = new zzwo();
        this.zzg = zzwoVar;
        this.zzj = zzwoVar;
    }
}
