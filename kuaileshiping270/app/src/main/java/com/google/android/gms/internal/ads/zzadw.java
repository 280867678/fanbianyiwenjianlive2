package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C1080C;
import com.google.android.exoplayer2.extractor.p029ts.H262Reader;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.Arrays;
import java.util.Collections;

/* loaded from: classes6.dex */
public final class zzadw implements zzadr {
    public static final float[] zza = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    @Nullable
    public final zzafg zzb;
    @Nullable
    public final zzfd zzc;
    public final boolean[] zzd;
    public final zzadu zze;
    @Nullable
    public final zzaeg zzf;
    public zzadv zzg;
    public long zzh;
    public String zzi;
    public zzxt zzj;
    public boolean zzk;
    public long zzl;

    public zzadw() {
        this(null);
    }

    @Override // com.google.android.gms.internal.ads.zzadr
    public final void zza(zzfd zzfdVar) {
        int i;
        float f;
        float f2;
        zzdy.zzb(this.zzg);
        zzdy.zzb(this.zzj);
        int zzc = zzfdVar.zzc();
        int zzd = zzfdVar.zzd();
        byte[] zzH = zzfdVar.zzH();
        this.zzh += zzfdVar.zza();
        zzxr.zzb(this.zzj, zzfdVar, zzfdVar.zza());
        while (true) {
            int zza2 = zzeu.zza(zzH, zzc, zzd, this.zzd);
            if (zza2 == zzd) {
                if (!this.zzk) {
                    this.zze.zza(zzH, zzc, zzd);
                }
                this.zzg.zza(zzH, zzc, zzd);
                this.zzf.zza(zzH, zzc, zzd);
                return;
            }
            int i2 = zza2 + 3;
            int i3 = zzfdVar.zzH()[i2] & 255;
            int i4 = zza2 - zzc;
            if (!this.zzk) {
                if (i4 > 0) {
                    this.zze.zza(zzH, zzc, zza2);
                }
                if (this.zze.zzc(i3, i4 < 0 ? -i4 : 0)) {
                    zzxt zzxtVar = this.zzj;
                    zzadu zzaduVar = this.zze;
                    int i5 = zzaduVar.zzb;
                    String str = this.zzi;
                    if (str != null) {
                        byte[] copyOf = Arrays.copyOf(zzaduVar.zzc, zzaduVar.zza);
                        zzfc zzfcVar = new zzfc(copyOf, copyOf.length);
                        zzfcVar.zzk(i5);
                        zzfcVar.zzk(4);
                        zzfcVar.zzi();
                        zzfcVar.zzj(8);
                        if (zzfcVar.zzl()) {
                            zzfcVar.zzj(4);
                            zzfcVar.zzj(3);
                        }
                        int zzc2 = zzfcVar.zzc(4);
                        if (zzc2 == 15) {
                            int zzc3 = zzfcVar.zzc(8);
                            int zzc4 = zzfcVar.zzc(8);
                            if (zzc4 != 0) {
                                f2 = zzc3 / zzc4;
                                f = f2;
                            }
                            f = 1.0f;
                        } else {
                            if (zzc2 < 7) {
                                f2 = zza[zzc2];
                                f = f2;
                            }
                            f = 1.0f;
                        }
                        int i6 = 2;
                        if (zzfcVar.zzl()) {
                            zzfcVar.zzj(2);
                            zzfcVar.zzj(1);
                            if (zzfcVar.zzl()) {
                                zzfcVar.zzj(15);
                                zzfcVar.zzi();
                                zzfcVar.zzj(15);
                                zzfcVar.zzi();
                                zzfcVar.zzj(15);
                                zzfcVar.zzi();
                                zzfcVar.zzj(3);
                                zzfcVar.zzj(11);
                                zzfcVar.zzi();
                                zzfcVar.zzj(15);
                                zzfcVar.zzi();
                                i6 = 2;
                            }
                        }
                        zzfcVar.zzc(i6);
                        zzfcVar.zzi();
                        int zzc5 = zzfcVar.zzc(16);
                        zzfcVar.zzi();
                        if (zzfcVar.zzl() && zzc5 != 0) {
                            int i7 = 0;
                            for (int i8 = zzc5 - 1; i8 > 0; i8 >>= 1) {
                                i7++;
                            }
                            zzfcVar.zzj(i7);
                        }
                        zzfcVar.zzi();
                        int zzc6 = zzfcVar.zzc(13);
                        zzfcVar.zzi();
                        int zzc7 = zzfcVar.zzc(13);
                        zzfcVar.zzi();
                        zzfcVar.zzi();
                        zzz zzzVar = new zzz();
                        zzzVar.zzH(str);
                        zzzVar.zzS(MimeTypes.VIDEO_MP4V);
                        zzzVar.zzX(zzc6);
                        zzzVar.zzF(zzc7);
                        zzzVar.zzP(f);
                        zzzVar.zzI(Collections.singletonList(copyOf));
                        zzxtVar.zzk(zzzVar.zzY());
                        this.zzk = true;
                    } else {
                        throw null;
                    }
                }
            }
            this.zzg.zza(zzH, zzc, zza2);
            zzaeg zzaegVar = this.zzf;
            if (i4 > 0) {
                zzaegVar.zza(zzH, zzc, zza2);
                i = 0;
            } else {
                i = -i4;
            }
            if (this.zzf.zzd(i)) {
                zzaeg zzaegVar2 = this.zzf;
                int zzb = zzeu.zzb(zzaegVar2.zza, zzaegVar2.zzb);
                zzfd zzfdVar2 = this.zzc;
                int i9 = zzfn.zza;
                zzfdVar2.zzD(this.zzf.zza, zzb);
                this.zzb.zza(this.zzl, this.zzc);
            }
            if (i3 == 178) {
                if (zzfdVar.zzH()[zza2 + 2] == 1) {
                    this.zzf.zzc(H262Reader.START_USER_DATA);
                }
                i3 = H262Reader.START_USER_DATA;
            }
            int i10 = zzd - zza2;
            this.zzg.zzb(this.zzh - i10, i10, this.zzk);
            this.zzg.zzc(i3, this.zzl);
            zzc = i2;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzadr
    public final void zzb(zzws zzwsVar, zzafd zzafdVar) {
        zzafdVar.zzc();
        this.zzi = zzafdVar.zzb();
        zzxt zzv = zzwsVar.zzv(zzafdVar.zza(), 2);
        this.zzj = zzv;
        this.zzg = new zzadv(zzv);
        this.zzb.zzb(zzwsVar, zzafdVar);
    }

    @Override // com.google.android.gms.internal.ads.zzadr
    public final void zzc() {
    }

    @Override // com.google.android.gms.internal.ads.zzadr
    public final void zzd(long j, int i) {
        if (j != C1080C.TIME_UNSET) {
            this.zzl = j;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzadr
    public final void zze() {
        zzeu.zze(this.zzd);
        this.zze.zzb();
        zzadv zzadvVar = this.zzg;
        if (zzadvVar != null) {
            zzadvVar.zzd();
        }
        this.zzf.zzb();
        this.zzh = 0L;
        this.zzl = C1080C.TIME_UNSET;
    }

    public zzadw(@Nullable zzafg zzafgVar) {
        this.zzb = zzafgVar;
        this.zzd = new boolean[4];
        this.zze = new zzadu(128);
        this.zzl = C1080C.TIME_UNSET;
        this.zzf = new zzaeg(H262Reader.START_USER_DATA, 128);
        this.zzc = new zzfd();
    }
}
