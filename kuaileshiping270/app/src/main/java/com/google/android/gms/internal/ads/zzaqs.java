package com.google.android.gms.internal.ads;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import android.view.Surface;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.material.internal.ManufacturerUtils;
import java.nio.ByteBuffer;

@TargetApi(16)
/* loaded from: classes6.dex */
public final class zzaqs extends zzate implements zzawq {
    public final zzaqc zzb;
    public final zzaqo zzc = new zzaqo(null, new zzapv[0], new zzaqr(this, null));
    public boolean zzd;
    public int zze;
    public int zzf;
    public long zzg;
    public boolean zzh;

    public zzaqs(zzatg zzatgVar, zzarg zzargVar, boolean z, Handler handler, zzaqd zzaqdVar) {
        super(1, zzatgVar, null, true);
        this.zzb = new zzaqc(handler, zzaqdVar);
    }

    @Override // com.google.android.gms.internal.ads.zzate, com.google.android.gms.internal.ads.zzapl
    public final boolean zzE() {
        return super.zzE() && this.zzc.zzo();
    }

    @Override // com.google.android.gms.internal.ads.zzate, com.google.android.gms.internal.ads.zzapl
    public final boolean zzF() {
        return this.zzc.zzn() || super.zzF();
    }

    @Override // com.google.android.gms.internal.ads.zzate
    public final int zzH(zzatg zzatgVar, zzapg zzapgVar) throws zzatj {
        int i;
        int i2;
        String str = zzapgVar.zzf;
        if (!zzawr.zza(str)) {
            return 0;
        }
        int i3 = zzaxb.zza >= 21 ? 16 : 0;
        zzatc zzc = zzato.zzc(str, false);
        if (zzc == null) {
            return 1;
        }
        int i4 = 2;
        if (zzaxb.zza < 21 || (((i = zzapgVar.zzs) == -1 || zzc.zzd(i)) && ((i2 = zzapgVar.zzr) == -1 || zzc.zzc(i2)))) {
            i4 = 3;
        }
        return i3 | 4 | i4;
    }

    @Override // com.google.android.gms.internal.ads.zzawq
    public final long zzI() {
        long zza = this.zzc.zza(zzE());
        if (zza != Long.MIN_VALUE) {
            if (!this.zzh) {
                zza = Math.max(this.zzg, zza);
            }
            this.zzg = zza;
            this.zzh = false;
        }
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.ads.zzawq
    public final zzapk zzJ() {
        return this.zzc.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzawq
    public final zzapk zzK(zzapk zzapkVar) {
        return this.zzc.zzd(zzapkVar);
    }

    @Override // com.google.android.gms.internal.ads.zzate
    public final zzatc zzM(zzatg zzatgVar, zzapg zzapgVar, boolean z) throws zzatj {
        return super.zzM(zzatgVar, zzapgVar, false);
    }

    @Override // com.google.android.gms.internal.ads.zzate
    public final void zzO(zzatc zzatcVar, MediaCodec mediaCodec, zzapg zzapgVar, MediaCrypto mediaCrypto) {
        String str = zzatcVar.zza;
        boolean z = true;
        if (zzaxb.zza >= 24 || !"OMX.SEC.aac.dec".equals(str) || !ManufacturerUtils.SAMSUNG.equals(zzaxb.zzc) || (!zzaxb.zzb.startsWith("zeroflte") && !zzaxb.zzb.startsWith("herolte") && !zzaxb.zzb.startsWith("heroqlte"))) {
            z = false;
        }
        this.zzd = z;
        mediaCodec.configure(zzapgVar.zzb(), (Surface) null, (MediaCrypto) null, 0);
    }

    @Override // com.google.android.gms.internal.ads.zzate
    public final void zzP(String str, long j, long j2) {
        this.zzb.zzd(str, j, j2);
    }

    @Override // com.google.android.gms.internal.ads.zzate
    public final void zzQ(zzapg zzapgVar) throws zzaos {
        super.zzQ(zzapgVar);
        this.zzb.zzg(zzapgVar);
        this.zze = MimeTypes.AUDIO_RAW.equals(zzapgVar.zzf) ? zzapgVar.zzt : 2;
        this.zzf = zzapgVar.zzr;
    }

    @Override // com.google.android.gms.internal.ads.zzate
    public final void zzR(MediaCodec mediaCodec, MediaFormat mediaFormat) throws zzaos {
        int[] iArr;
        int i;
        int integer = mediaFormat.getInteger("channel-count");
        int integer2 = mediaFormat.getInteger("sample-rate");
        if (!this.zzd || integer != 6) {
            i = integer;
            iArr = null;
        } else {
            int i2 = this.zzf;
            if (i2 < 6) {
                int[] iArr2 = new int[i2];
                for (int i3 = 0; i3 < this.zzf; i3++) {
                    iArr2[i3] = i3;
                }
                iArr = iArr2;
            } else {
                iArr = null;
            }
            i = 6;
        }
        try {
            this.zzc.zze(MimeTypes.AUDIO_RAW, i, integer2, this.zze, 0, iArr);
        } catch (zzaqi e) {
            throw zzaos.zza(e, zza());
        }
    }

    @Override // com.google.android.gms.internal.ads.zzate
    public final void zzS() throws zzaos {
        try {
            this.zzc.zzi();
        } catch (zzaqn e) {
            throw zzaos.zza(e, zza());
        }
    }

    @Override // com.google.android.gms.internal.ads.zzate
    public final boolean zzT(long j, long j2, MediaCodec mediaCodec, ByteBuffer byteBuffer, int i, int i2, long j3, boolean z) throws zzaos {
        if (z) {
            mediaCodec.releaseOutputBuffer(i, false);
            ((zzate) this).zza.zze++;
            this.zzc.zzf();
            return true;
        }
        try {
            if (!this.zzc.zzm(byteBuffer, j3)) {
                return false;
            }
            mediaCodec.releaseOutputBuffer(i, false);
            ((zzate) this).zza.zzd++;
            return true;
        } catch (zzaqj | zzaqn e) {
            throw zzaos.zza(e, zza());
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaoq, com.google.android.gms.internal.ads.zzapl
    public final zzawq zzi() {
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzaoq, com.google.android.gms.internal.ads.zzaou
    public final void zzl(int i, Object obj) throws zzaos {
        if (i == 2) {
            this.zzc.zzl(((Float) obj).floatValue());
        }
    }

    @Override // com.google.android.gms.internal.ads.zzate, com.google.android.gms.internal.ads.zzaoq
    public final void zzn() {
        try {
            this.zzc.zzj();
            try {
                super.zzn();
            } finally {
            }
        } catch (Throwable th) {
            try {
                super.zzn();
                throw th;
            } finally {
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzate, com.google.android.gms.internal.ads.zzaoq
    public final void zzo(boolean z) throws zzaos {
        super.zzo(z);
        this.zzb.zzf(((zzate) this).zza);
        int i = zzg().zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzate, com.google.android.gms.internal.ads.zzaoq
    public final void zzp(long j, boolean z) throws zzaos {
        super.zzp(j, z);
        this.zzc.zzk();
        this.zzg = j;
        this.zzh = true;
    }

    @Override // com.google.android.gms.internal.ads.zzaoq
    public final void zzq() {
        this.zzc.zzh();
    }

    @Override // com.google.android.gms.internal.ads.zzaoq
    public final void zzr() {
        this.zzc.zzg();
    }
}
