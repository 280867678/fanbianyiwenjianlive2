package com.google.android.gms.internal.ads;

import android.annotation.TargetApi;
import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.SystemClock;
import android.view.Surface;
import com.google.android.exoplayer2.C1080C;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.video.MediaCodecVideoRenderer;
import java.nio.ByteBuffer;

@TargetApi(16)
/* loaded from: classes6.dex */
public final class zzaxk extends zzate {
    public int zzA;
    public final Context zzb;
    public final zzaxm zzc;
    public final zzaxu zzd;
    public final boolean zze;
    public final long[] zzf;
    public zzapg[] zzg;
    public zzaxj zzh;
    public Surface zzi;
    public Surface zzj;
    public boolean zzk;
    public long zzl;
    public long zzm;
    public int zzn;
    public int zzo;
    public int zzp;
    public float zzq;
    public int zzr;
    public int zzs;
    public int zzt;
    public float zzu;
    public int zzv;
    public int zzw;
    public int zzx;
    public float zzy;
    public long zzz;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzaxk(Context context, zzatg zzatgVar, long j, Handler handler, zzaxv zzaxvVar, int i) {
        super(2, zzatgVar, null, false);
        boolean z = false;
        this.zzb = context.getApplicationContext();
        this.zzc = new zzaxm(context);
        this.zzd = new zzaxu(handler, zzaxvVar);
        if (zzaxb.zza <= 22 && "foster".equals(zzaxb.zzb) && "NVIDIA".equals(zzaxb.zzc)) {
            z = true;
        }
        this.zze = z;
        this.zzf = new long[10];
        this.zzz = C1080C.TIME_UNSET;
        this.zzl = C1080C.TIME_UNSET;
        this.zzr = -1;
        this.zzs = -1;
        this.zzu = -1.0f;
        this.zzq = -1.0f;
        zzab();
    }

    public static int zzN(zzapg zzapgVar) {
        int i = zzapgVar.zzm;
        if (i == -1) {
            return 0;
        }
        return i;
    }

    private final void zzab() {
        this.zzv = -1;
        this.zzw = -1;
        this.zzy = -1.0f;
        this.zzx = -1;
    }

    private final void zzac() {
        if (this.zzn > 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            this.zzd.zzd(this.zzn, elapsedRealtime - this.zzm);
            this.zzn = 0;
            this.zzm = elapsedRealtime;
        }
    }

    private final void zzad() {
        int i = this.zzv;
        int i2 = this.zzr;
        if (i != i2 || this.zzw != this.zzs || this.zzx != this.zzt || this.zzy != this.zzu) {
            this.zzd.zzh(i2, this.zzs, this.zzt, this.zzu);
            this.zzv = this.zzr;
            this.zzw = this.zzs;
            this.zzx = this.zzt;
            this.zzy = this.zzu;
        }
    }

    private final void zzae() {
        if (this.zzv != -1 || this.zzw != -1) {
            this.zzd.zzh(this.zzr, this.zzs, this.zzt, this.zzu);
        }
    }

    public static boolean zzaf(long j) {
        return j < -30000;
    }

    private final boolean zzag(boolean z) {
        return zzaxb.zza >= 23 && (!z || zzaxh.zzb(this.zzb));
    }

    @Override // com.google.android.gms.internal.ads.zzate, com.google.android.gms.internal.ads.zzapl
    public final boolean zzF() {
        Surface surface;
        if (super.zzF() && (this.zzk || (((surface = this.zzj) != null && this.zzi == surface) || zzU() == null))) {
            this.zzl = C1080C.TIME_UNSET;
            return true;
        } else if (this.zzl == C1080C.TIME_UNSET) {
            return false;
        } else {
            if (SystemClock.elapsedRealtime() < this.zzl) {
                return true;
            }
            this.zzl = C1080C.TIME_UNSET;
            return false;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzate
    public final int zzH(zzatg zzatgVar, zzapg zzapgVar) throws zzatj {
        boolean z;
        int i;
        int i2;
        String str = zzapgVar.zzf;
        int i3 = 0;
        if (!zzawr.zzb(str)) {
            return 0;
        }
        zzarf zzarfVar = zzapgVar.zzi;
        if (zzarfVar != null) {
            z = false;
            for (int i4 = 0; i4 < zzarfVar.zza; i4++) {
                z |= zzarfVar.zza(i4).zzc;
            }
        } else {
            z = false;
        }
        zzatc zzc = zzato.zzc(str, z);
        if (zzc == null) {
            return 1;
        }
        boolean zze = zzc.zze(zzapgVar.zzc);
        if (zze && (i = zzapgVar.zzj) > 0 && (i2 = zzapgVar.zzk) > 0) {
            if (zzaxb.zza >= 21) {
                zze = zzc.zzf(i, i2, zzapgVar.zzl);
            } else {
                zze = i * i2 <= zzato.zza();
                if (!zze) {
                    int i5 = zzapgVar.zzj;
                    int i6 = zzapgVar.zzk;
                    String str2 = zzaxb.zze;
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 56);
                    sb.append("FalseCheck [legacyFrameSize, ");
                    sb.append(i5);
                    sb.append("x");
                    sb.append(i6);
                    sb.append("] [");
                    sb.append(str2);
                    sb.append("]");
                    sb.toString();
                }
            }
        }
        int i7 = true != zzc.zzb ? 4 : 8;
        if (true == zzc.zzc) {
            i3 = 16;
        }
        return (true != zze ? 2 : 3) | i7 | i3;
    }

    public final void zzI() {
        if (!this.zzk) {
            this.zzk = true;
            this.zzd.zzg(this.zzi);
        }
    }

    public final void zzJ(MediaCodec mediaCodec, int i, long j) {
        zzad();
        zzawz.zza("releaseOutputBuffer");
        mediaCodec.releaseOutputBuffer(i, true);
        zzawz.zzb();
        ((zzate) this).zza.zzd++;
        this.zzo = 0;
        zzI();
    }

    @TargetApi(21)
    public final void zzK(MediaCodec mediaCodec, int i, long j, long j2) {
        zzad();
        zzawz.zza("releaseOutputBuffer");
        mediaCodec.releaseOutputBuffer(i, j2);
        zzawz.zzb();
        ((zzate) this).zza.zzd++;
        this.zzo = 0;
        zzI();
    }

    public final void zzL(MediaCodec mediaCodec, int i, long j) {
        zzawz.zza("skipVideoBuffer");
        mediaCodec.releaseOutputBuffer(i, false);
        zzawz.zzb();
        ((zzate) this).zza.zze++;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.google.android.gms.internal.ads.zzate
    public final void zzO(zzatc zzatcVar, MediaCodec mediaCodec, zzapg zzapgVar, MediaCrypto mediaCrypto) throws zzatj {
        char c;
        int i;
        zzapg[] zzapgVarArr = this.zzg;
        int i2 = zzapgVar.zzj;
        int i3 = zzapgVar.zzk;
        int i4 = zzapgVar.zzg;
        if (i4 == -1) {
            String str = zzapgVar.zzf;
            if (!(i2 == -1 || i3 == -1)) {
                int i5 = 4;
                switch (str.hashCode()) {
                    case -1664118616:
                        if (str.equals(MimeTypes.VIDEO_H263)) {
                            c = 0;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1662541442:
                        if (str.equals(MimeTypes.VIDEO_H265)) {
                            c = 4;
                            break;
                        }
                        c = 65535;
                        break;
                    case 1187890754:
                        if (str.equals(MimeTypes.VIDEO_MP4V)) {
                            c = 1;
                            break;
                        }
                        c = 65535;
                        break;
                    case 1331836730:
                        if (str.equals(MimeTypes.VIDEO_H264)) {
                            c = 2;
                            break;
                        }
                        c = 65535;
                        break;
                    case 1599127256:
                        if (str.equals(MimeTypes.VIDEO_VP8)) {
                            c = 3;
                            break;
                        }
                        c = 65535;
                        break;
                    case 1599127257:
                        if (str.equals(MimeTypes.VIDEO_VP9)) {
                            c = 5;
                            break;
                        }
                        c = 65535;
                        break;
                    default:
                        c = 65535;
                        break;
                }
                if (!(c == 0 || c == 1)) {
                    if (c != 2) {
                        if (c != 3) {
                            if (c == 4 || c == 5) {
                                i = i2 * i3;
                                i4 = (i * 3) / (i5 + i5);
                            }
                        }
                    } else if (!"BRAVIA 4K 2015".equals(zzaxb.zzd)) {
                        i = zzaxb.zzd(i2, 16) * zzaxb.zzd(i3, 16) * 256;
                        i5 = 2;
                        i4 = (i * 3) / (i5 + i5);
                    }
                }
                i = i2 * i3;
                i5 = 2;
                i4 = (i * 3) / (i5 + i5);
            }
            i4 = -1;
        }
        int length = zzapgVarArr.length;
        zzaxj zzaxjVar = new zzaxj(i2, i3, i4);
        this.zzh = zzaxjVar;
        boolean z = this.zze;
        MediaFormat zzb = zzapgVar.zzb();
        zzb.setInteger("max-width", zzaxjVar.zza);
        zzb.setInteger("max-height", zzaxjVar.zzb);
        int i6 = zzaxjVar.zzc;
        if (i6 != -1) {
            zzb.setInteger("max-input-size", i6);
        }
        if (z) {
            zzb.setInteger("auto-frc", 0);
        }
        if (this.zzi == null) {
            zzawm.zze(zzag(zzatcVar.zzd));
            if (this.zzj == null) {
                this.zzj = zzaxh.zza(this.zzb, zzatcVar.zzd);
            }
            this.zzi = this.zzj;
        }
        mediaCodec.configure(zzb, this.zzi, (MediaCrypto) null, 0);
        int i7 = zzaxb.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzate
    public final void zzP(String str, long j, long j2) {
        this.zzd.zzb(str, j, j2);
    }

    @Override // com.google.android.gms.internal.ads.zzate
    public final void zzQ(zzapg zzapgVar) throws zzaos {
        super.zzQ(zzapgVar);
        this.zzd.zzf(zzapgVar);
        float f = zzapgVar.zzn;
        if (f == -1.0f) {
            f = 1.0f;
        }
        this.zzq = f;
        this.zzp = zzN(zzapgVar);
    }

    @Override // com.google.android.gms.internal.ads.zzate
    public final void zzR(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        int i;
        int i2;
        boolean z = false;
        if (mediaFormat.containsKey(MediaCodecVideoRenderer.KEY_CROP_RIGHT) && mediaFormat.containsKey(MediaCodecVideoRenderer.KEY_CROP_LEFT) && mediaFormat.containsKey(MediaCodecVideoRenderer.KEY_CROP_BOTTOM) && mediaFormat.containsKey(MediaCodecVideoRenderer.KEY_CROP_TOP)) {
            z = true;
        }
        if (z) {
            i = (mediaFormat.getInteger(MediaCodecVideoRenderer.KEY_CROP_RIGHT) - mediaFormat.getInteger(MediaCodecVideoRenderer.KEY_CROP_LEFT)) + 1;
        } else {
            i = mediaFormat.getInteger("width");
        }
        this.zzr = i;
        if (z) {
            i2 = (mediaFormat.getInteger(MediaCodecVideoRenderer.KEY_CROP_BOTTOM) - mediaFormat.getInteger(MediaCodecVideoRenderer.KEY_CROP_TOP)) + 1;
        } else {
            i2 = mediaFormat.getInteger("height");
        }
        this.zzs = i2;
        this.zzu = this.zzq;
        if (zzaxb.zza >= 21) {
            int i3 = this.zzp;
            if (i3 == 90 || i3 == 270) {
                int i4 = this.zzr;
                this.zzr = this.zzs;
                this.zzs = i4;
                this.zzu = 1.0f / this.zzu;
            }
        } else {
            this.zzt = this.zzp;
        }
        mediaCodec.setVideoScalingMode(1);
    }

    @Override // com.google.android.gms.internal.ads.zzate
    public final boolean zzT(long j, long j2, MediaCodec mediaCodec, ByteBuffer byteBuffer, int i, int i2, long j3, boolean z) {
        while (true) {
            int i3 = this.zzA;
            if (i3 == 0) {
                break;
            }
            long[] jArr = this.zzf;
            long j4 = jArr[0];
            if (j3 < j4) {
                break;
            }
            this.zzz = j4;
            int i4 = i3 - 1;
            this.zzA = i4;
            System.arraycopy(jArr, 1, jArr, 0, i4);
        }
        long j5 = j3 - this.zzz;
        if (z) {
            zzL(mediaCodec, i, j5);
            return true;
        }
        long j6 = j3 - j;
        if (this.zzi == this.zzj) {
            if (!zzaf(j6)) {
                return false;
            }
            zzL(mediaCodec, i, j5);
            return true;
        } else if (!this.zzk) {
            if (zzaxb.zza >= 21) {
                zzK(mediaCodec, i, j5, System.nanoTime());
            } else {
                zzJ(mediaCodec, i, j5);
            }
            return true;
        } else if (zzb() != 2) {
            return false;
        } else {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long nanoTime = System.nanoTime();
            long zza = this.zzc.zza(j3, ((j6 - ((elapsedRealtime * 1000) - j2)) * 1000) + nanoTime);
            long j7 = (zza - nanoTime) / 1000;
            if (zzaf(j7)) {
                zzawz.zza("dropVideoBuffer");
                mediaCodec.releaseOutputBuffer(i, false);
                zzawz.zzb();
                zzara zzaraVar = ((zzate) this).zza;
                zzaraVar.zzf++;
                this.zzn++;
                int i5 = this.zzo + 1;
                this.zzo = i5;
                zzaraVar.zzg = Math.max(i5, zzaraVar.zzg);
                if (this.zzn == -1) {
                    zzac();
                }
                return true;
            }
            if (zzaxb.zza >= 21) {
                if (j7 < 50000) {
                    zzK(mediaCodec, i, j5, zza);
                    return true;
                }
            } else if (j7 < 30000) {
                if (j7 > 11000) {
                    try {
                        Thread.sleep((j7 - 10000) / 1000);
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
                zzJ(mediaCodec, i, j5);
                return true;
            }
            return false;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzate
    public final void zzX(zzarb zzarbVar) {
        int i = zzaxb.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzate
    public final void zzY() {
        try {
            super.zzY();
        } finally {
            Surface surface = this.zzj;
            if (surface != null) {
                if (this.zzi == surface) {
                    this.zzi = null;
                }
                surface.release();
                this.zzj = null;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzate
    public final boolean zzZ(MediaCodec mediaCodec, boolean z, zzapg zzapgVar, zzapg zzapgVar2) {
        if (!zzapgVar.zzf.equals(zzapgVar2.zzf) || zzN(zzapgVar) != zzN(zzapgVar2)) {
            return false;
        }
        if (!z && (zzapgVar.zzj != zzapgVar2.zzj || zzapgVar.zzk != zzapgVar2.zzk)) {
            return false;
        }
        int i = zzapgVar2.zzj;
        zzaxj zzaxjVar = this.zzh;
        return i <= zzaxjVar.zza && zzapgVar2.zzk <= zzaxjVar.zzb && zzapgVar2.zzg <= zzaxjVar.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzate
    public final boolean zzaa(zzatc zzatcVar) {
        return this.zzi != null || zzag(zzatcVar.zzd);
    }

    @Override // com.google.android.gms.internal.ads.zzaoq, com.google.android.gms.internal.ads.zzaou
    public final void zzl(int i, Object obj) throws zzaos {
        if (i == 1) {
            Surface surface = (Surface) obj;
            if (surface == null) {
                Surface surface2 = this.zzj;
                if (surface2 != null) {
                    surface = surface2;
                } else {
                    zzatc zzV = zzV();
                    if (zzV != null && zzag(zzV.zzd)) {
                        surface = zzaxh.zza(this.zzb, zzV.zzd);
                        this.zzj = surface;
                    }
                }
            }
            if (this.zzi != surface) {
                this.zzi = surface;
                int zzb = zzb();
                if (zzb == 1 || zzb == 2) {
                    MediaCodec zzU = zzU();
                    if (zzaxb.zza < 23 || zzU == null || surface == null) {
                        zzY();
                        zzW();
                    } else {
                        zzU.setOutputSurface(surface);
                    }
                }
                if (surface == null || surface == this.zzj) {
                    zzab();
                    this.zzk = false;
                    int i2 = zzaxb.zza;
                    return;
                }
                zzae();
                this.zzk = false;
                int i3 = zzaxb.zza;
                if (zzb == 2) {
                    this.zzl = C1080C.TIME_UNSET;
                }
            } else if (surface != null && surface != this.zzj) {
                zzae();
                if (this.zzk) {
                    this.zzd.zzg(this.zzi);
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzate, com.google.android.gms.internal.ads.zzaoq
    public final void zzn() {
        this.zzr = -1;
        this.zzs = -1;
        this.zzu = -1.0f;
        this.zzq = -1.0f;
        this.zzz = C1080C.TIME_UNSET;
        this.zzA = 0;
        zzab();
        this.zzk = false;
        int i = zzaxb.zza;
        this.zzc.zzb();
        try {
            super.zzn();
        } finally {
            ((zzate) this).zza.zza();
            this.zzd.zzc(((zzate) this).zza);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzate, com.google.android.gms.internal.ads.zzaoq
    public final void zzo(boolean z) throws zzaos {
        super.zzo(z);
        int i = zzg().zzb;
        this.zzd.zze(((zzate) this).zza);
        this.zzc.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzate, com.google.android.gms.internal.ads.zzaoq
    public final void zzp(long j, boolean z) throws zzaos {
        super.zzp(j, z);
        this.zzk = false;
        int i = zzaxb.zza;
        this.zzo = 0;
        int i2 = this.zzA;
        if (i2 != 0) {
            this.zzz = this.zzf[i2 - 1];
            this.zzA = 0;
        }
        this.zzl = C1080C.TIME_UNSET;
    }

    @Override // com.google.android.gms.internal.ads.zzaoq
    public final void zzq() {
        this.zzn = 0;
        this.zzm = SystemClock.elapsedRealtime();
        this.zzl = C1080C.TIME_UNSET;
    }

    @Override // com.google.android.gms.internal.ads.zzaoq
    public final void zzr() {
        zzac();
    }

    @Override // com.google.android.gms.internal.ads.zzaoq
    public final void zzs(zzapg[] zzapgVarArr, long j) throws zzaos {
        this.zzg = zzapgVarArr;
        if (this.zzz == C1080C.TIME_UNSET) {
            this.zzz = j;
            return;
        }
        int i = this.zzA;
        if (i == 10) {
            long j2 = this.zzf[9];
            StringBuilder sb = new StringBuilder(65);
            sb.append("Too many stream changes, so dropping offset: ");
            sb.append(j2);
            sb.toString();
        } else {
            this.zzA = i + 1;
        }
        this.zzf[this.zzA - 1] = j;
    }
}
