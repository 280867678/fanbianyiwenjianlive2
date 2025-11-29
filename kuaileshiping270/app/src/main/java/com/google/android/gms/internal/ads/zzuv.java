package com.google.android.gms.internal.ads;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Pair;
import android.view.Surface;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.C1080C;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.video.MediaCodecVideoRenderer;
import com.google.android.gms.common.Scopes;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;
import tv.danmaku.ijk.media.player.misc.IMediaFormat;

/* loaded from: classes6.dex */
public final class zzuv extends zzoj {
    public static final int[] zzb = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};
    public static boolean zzc;
    public static boolean zzd;
    public long zzA;
    public int zzB;
    public int zzE;
    @Nullable
    public zzuw zzI;
    public final Context zze;
    public final zzvd zzf;
    public final zzvo zzg;
    public zzuu zzi;
    public boolean zzj;
    public boolean zzk;
    @Nullable
    public Surface zzl;
    @Nullable
    public zzuq zzm;
    public boolean zzn;
    public boolean zzp;
    public boolean zzq;
    public boolean zzr;
    public long zzs;
    public long zzu;
    public int zzv;
    public int zzw;
    public int zzx;
    public long zzy;
    public long zzz;
    public final boolean zzh = "NVIDIA".equals(zzfn.zzc);
    public long zzt = C1080C.TIME_UNSET;
    public int zzC = -1;
    public int zzD = -1;
    public float zzF = -1.0f;
    public int zzo = 1;
    public int zzH = 0;
    @Nullable
    public zzct zzG = null;

    public zzuv(Context context, zzoe zzoeVar, zzol zzolVar, long j, boolean z, @Nullable Handler handler, @Nullable zzvp zzvpVar, int i) {
        super(2, zzoeVar, zzolVar, false, 30.0f);
        Context applicationContext = context.getApplicationContext();
        this.zze = applicationContext;
        this.zzf = new zzvd(applicationContext);
        this.zzg = new zzvo(handler, zzvpVar);
    }

    public static int zzS(zzoh zzohVar, zzab zzabVar) {
        if (zzabVar.zzn == -1) {
            return zzaA(zzohVar, zzabVar);
        }
        int size = zzabVar.zzo.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += zzabVar.zzo.get(i2).length;
        }
        return zzabVar.zzn + i;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static int zzaA(zzoh zzohVar, zzab zzabVar) {
        char c;
        int i;
        int intValue;
        int i2 = zzabVar.zzr;
        int i3 = zzabVar.zzs;
        if (i2 == -1 || i3 == -1) {
            return -1;
        }
        String str = zzabVar.zzm;
        int i4 = 2;
        if (MimeTypes.VIDEO_DOLBY_VISION.equals(str)) {
            Pair<Integer, Integer> zzb2 = zzoy.zzb(zzabVar);
            str = (zzb2 == null || !((intValue = ((Integer) zzb2.first).intValue()) == 512 || intValue == 1 || intValue == 2)) ? MimeTypes.VIDEO_H265 : MimeTypes.VIDEO_H264;
        }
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
                    if (c != 4 && c != 5) {
                        return -1;
                    }
                    i = i2 * i3;
                    i4 = 4;
                }
            } else if ("BRAVIA 4K 2015".equals(zzfn.zzd) || ("Amazon".equals(zzfn.zzc) && ("KFSOWI".equals(zzfn.zzd) || ("AFTS".equals(zzfn.zzd) && zzohVar.zzf)))) {
                return -1;
            } else {
                i = zzfn.zze(i2, 16) * zzfn.zze(i3, 16) * 256;
            }
            return (i * 3) / (i4 + i4);
        }
        i = i2 * i3;
        return (i * 3) / (i4 + i4);
    }

    public static List<zzoh> zzaB(zzol zzolVar, zzab zzabVar, boolean z, boolean z2) throws zzos {
        Pair<Integer, Integer> zzb2;
        String str = zzabVar.zzm;
        if (str == null) {
            return Collections.emptyList();
        }
        List<zzoh> zzf = zzoy.zzf(zzoy.zze(str, z, z2), zzabVar);
        if (MimeTypes.VIDEO_DOLBY_VISION.equals(str) && (zzb2 = zzoy.zzb(zzabVar)) != null) {
            int intValue = ((Integer) zzb2.first).intValue();
            if (intValue == 16 || intValue == 256) {
                zzf.addAll(zzoy.zze(MimeTypes.VIDEO_H265, z, z2));
            } else if (intValue == 512) {
                zzf.addAll(zzoy.zze(MimeTypes.VIDEO_H264, z, z2));
            }
        }
        return Collections.unmodifiableList(zzf);
    }

    private final void zzaC() {
        int i = this.zzC;
        if (i == -1) {
            if (this.zzD != -1) {
                i = -1;
            } else {
                return;
            }
        }
        zzct zzctVar = this.zzG;
        if (zzctVar == null || zzctVar.zzc != i || zzctVar.zzd != this.zzD || zzctVar.zze != this.zzE || zzctVar.zzf != this.zzF) {
            zzct zzctVar2 = new zzct(i, this.zzD, this.zzE, this.zzF);
            this.zzG = zzctVar2;
            this.zzg.zzt(zzctVar2);
        }
    }

    private final void zzaD() {
        zzct zzctVar = this.zzG;
        if (zzctVar != null) {
            this.zzg.zzt(zzctVar);
        }
    }

    private final void zzaE() {
        Surface surface = this.zzl;
        zzuq zzuqVar = this.zzm;
        if (surface == zzuqVar) {
            this.zzl = null;
        }
        zzuqVar.release();
        this.zzm = null;
    }

    public static boolean zzaF(long j) {
        return j < -30000;
    }

    private final boolean zzaG(zzoh zzohVar) {
        return zzfn.zza >= 23 && !zzaz(zzohVar.zza) && (!zzohVar.zzf || zzuq.zzb(this.zze));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x0355, code lost:
        if (r1.equals("602LV") != false) goto L466;
     */
    /* JADX WARN: Code restructure failed: missing block: B:485:0x0751, code lost:
        if (r7 != 2) goto L486;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0073 A[FALL_THROUGH] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean zzaz(java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 2780
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzuv.zzaz(java.lang.String):boolean");
    }

    @Override // com.google.android.gms.internal.ads.zzoj, com.google.android.gms.internal.ads.zzfx, com.google.android.gms.internal.ads.zzil
    public final void zzC(float f, float f2) throws zzgg {
        super.zzC(f, f2);
        this.zzf.zzg(f);
    }

    @Override // com.google.android.gms.internal.ads.zzil, com.google.android.gms.internal.ads.zzim
    public final String zzJ() {
        return MediaCodecVideoRenderer.TAG;
    }

    @Override // com.google.android.gms.internal.ads.zzoj, com.google.android.gms.internal.ads.zzil
    public final boolean zzM() {
        zzuq zzuqVar;
        if (super.zzM() && (this.zzp || (((zzuqVar = this.zzm) != null && this.zzl == zzuqVar) || zzai() == null))) {
            this.zzt = C1080C.TIME_UNSET;
            return true;
        } else if (this.zzt == C1080C.TIME_UNSET) {
            return false;
        } else {
            if (SystemClock.elapsedRealtime() < this.zzt) {
                return true;
            }
            this.zzt = C1080C.TIME_UNSET;
            return false;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzoj
    public final float zzO(float f, zzab zzabVar, zzab[] zzabVarArr) {
        float f2 = -1.0f;
        for (zzab zzabVar2 : zzabVarArr) {
            float f3 = zzabVar2.zzt;
            if (f3 != -1.0f) {
                f2 = Math.max(f2, f3);
            }
        }
        if (f2 == -1.0f) {
            return -1.0f;
        }
        return f2 * f;
    }

    @Override // com.google.android.gms.internal.ads.zzoj
    public final int zzP(zzol zzolVar, zzab zzabVar) throws zzos {
        int i = 0;
        if (!zzbi.zzh(zzabVar.zzm)) {
            return 0;
        }
        boolean z = zzabVar.zzp != null;
        List<zzoh> zzaB = zzaB(zzolVar, zzabVar, z, false);
        if (z && zzaB.isEmpty()) {
            zzaB = zzaB(zzolVar, zzabVar, false, false);
        }
        if (zzaB.isEmpty()) {
            return 1;
        }
        if (!zzoj.zzau(zzabVar)) {
            return 2;
        }
        zzoh zzohVar = zzaB.get(0);
        boolean zzd2 = zzohVar.zzd(zzabVar);
        int i2 = true != zzohVar.zze(zzabVar) ? 8 : 16;
        if (zzd2) {
            List<zzoh> zzaB2 = zzaB(zzolVar, zzabVar, z, true);
            if (!zzaB2.isEmpty()) {
                zzoh zzohVar2 = zzaB2.get(0);
                if (zzohVar2.zzd(zzabVar) && zzohVar2.zze(zzabVar)) {
                    i = 32;
                }
            }
        }
        return (true != zzd2 ? 3 : 4) | i2 | i;
    }

    @Override // com.google.android.gms.internal.ads.zzoj
    public final zzfz zzQ(zzoh zzohVar, zzab zzabVar, zzab zzabVar2) {
        int i;
        int i2;
        zzfz zzb2 = zzohVar.zzb(zzabVar, zzabVar2);
        int i3 = zzb2.zze;
        int i4 = zzabVar2.zzr;
        zzuu zzuuVar = this.zzi;
        if (i4 > zzuuVar.zza || zzabVar2.zzs > zzuuVar.zzb) {
            i3 |= 256;
        }
        if (zzS(zzohVar, zzabVar2) > this.zzi.zzc) {
            i3 |= 64;
        }
        String str = zzohVar.zza;
        if (i3 != 0) {
            i = i3;
            i2 = 0;
        } else {
            i2 = zzb2.zzd;
            i = 0;
        }
        return new zzfz(str, zzabVar, zzabVar2, i2, i);
    }

    @Override // com.google.android.gms.internal.ads.zzoj
    @Nullable
    public final zzfz zzR(zzhr zzhrVar) throws zzgg {
        zzfz zzR = super.zzR(zzhrVar);
        this.zzg.zzf(zzhrVar.zza, zzR);
        return zzR;
    }

    public final void zzT() {
        this.zzr = true;
        if (!this.zzp) {
            this.zzp = true;
            this.zzg.zzq(this.zzl);
            this.zzn = true;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzoj
    @TargetApi(17)
    public final zzod zzU(zzoh zzohVar, zzab zzabVar, @Nullable MediaCrypto mediaCrypto, float f) {
        zzuu zzuuVar;
        Pair<Integer, Integer> zzb2;
        Point point;
        int zzaA;
        zzab zzabVar2 = zzabVar;
        zzuq zzuqVar = this.zzm;
        if (!(zzuqVar == null || zzuqVar.zza == zzohVar.zzf)) {
            zzaE();
        }
        String str = zzohVar.zzc;
        zzab[] zzI = zzI();
        int i = zzabVar2.zzr;
        int i2 = zzabVar2.zzs;
        int zzS = zzS(zzohVar, zzabVar);
        int length = zzI.length;
        if (length == 1) {
            if (!(zzS == -1 || (zzaA = zzaA(zzohVar, zzabVar)) == -1)) {
                zzS = Math.min((int) (zzS * 1.5f), zzaA);
            }
            zzuuVar = new zzuu(i, i2, zzS);
        } else {
            boolean z = false;
            for (int i3 = 0; i3 < length; i3++) {
                zzab zzabVar3 = zzI[i3];
                if (zzabVar2.zzy != null && zzabVar3.zzy == null) {
                    zzz zzb3 = zzabVar3.zzb();
                    zzb3.zzy(zzabVar2.zzy);
                    zzabVar3 = zzb3.zzY();
                }
                if (zzohVar.zzb(zzabVar2, zzabVar3).zzd != 0) {
                    int i4 = zzabVar3.zzr;
                    z |= i4 == -1 || zzabVar3.zzs == -1;
                    i = Math.max(i, i4);
                    i2 = Math.max(i2, zzabVar3.zzs);
                    zzS = Math.max(zzS, zzS(zzohVar, zzabVar3));
                }
            }
            if (z) {
                StringBuilder sb = new StringBuilder(66);
                sb.append("Resolutions unknown. Codec max resolution: ");
                sb.append(i);
                sb.append("x");
                sb.append(i2);
                sb.toString();
                int i5 = zzabVar2.zzs;
                int i6 = zzabVar2.zzr;
                int i7 = i5 > i6 ? i5 : i6;
                int i8 = i5 <= i6 ? i5 : i6;
                float f2 = i8 / i7;
                int[] iArr = zzb;
                int i9 = 0;
                while (i9 < 9) {
                    int i10 = iArr[i9];
                    iArr = iArr;
                    int i11 = (int) (i10 * f2);
                    if (i10 <= i7 || i11 <= i8) {
                        break;
                    }
                    i7 = i7;
                    i8 = i8;
                    if (zzfn.zza >= 21) {
                        int i12 = i5 <= i6 ? i10 : i11;
                        if (i5 <= i6) {
                            i10 = i11;
                        }
                        Point zza = zzohVar.zza(i12, i10);
                        if (zzohVar.zzf(zza.x, zza.y, zzabVar2.zzt)) {
                            point = zza;
                            break;
                        }
                        i9++;
                        zzabVar2 = zzabVar;
                    } else {
                        try {
                            int zze = zzfn.zze(i10, 16) * 16;
                            int zze2 = zzfn.zze(i11, 16) * 16;
                            if (zze * zze2 <= zzoy.zza()) {
                                int i13 = i5 <= i6 ? zze : zze2;
                                if (i5 <= i6) {
                                    zze = zze2;
                                }
                                point = new Point(i13, zze);
                            } else {
                                i9++;
                                zzabVar2 = zzabVar;
                            }
                        } catch (zzos unused) {
                        }
                    }
                }
                point = null;
                if (point != null) {
                    i = Math.max(i, point.x);
                    i2 = Math.max(i2, point.y);
                    zzz zzb4 = zzabVar.zzb();
                    zzb4.zzX(i);
                    zzb4.zzF(i2);
                    zzS = Math.max(zzS, zzaA(zzohVar, zzb4.zzY()));
                    StringBuilder sb2 = new StringBuilder(57);
                    sb2.append("Codec max resolution adjusted to: ");
                    sb2.append(i);
                    sb2.append("x");
                    sb2.append(i2);
                    sb2.toString();
                }
            }
            zzuuVar = new zzuu(i, i2, zzS);
        }
        this.zzi = zzuuVar;
        boolean z2 = this.zzh;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString(IMediaFormat.KEY_MIME, str);
        mediaFormat.setInteger("width", zzabVar.zzr);
        mediaFormat.setInteger("height", zzabVar.zzs);
        zzer.zzb(mediaFormat, zzabVar.zzo);
        float f3 = zzabVar.zzt;
        if (f3 != -1.0f) {
            mediaFormat.setFloat("frame-rate", f3);
        }
        zzer.zza(mediaFormat, "rotation-degrees", zzabVar.zzu);
        zzm zzmVar = zzabVar.zzy;
        if (zzmVar != null) {
            zzer.zza(mediaFormat, "color-transfer", zzmVar.zzd);
            zzer.zza(mediaFormat, "color-standard", zzmVar.zzb);
            zzer.zza(mediaFormat, "color-range", zzmVar.zzc);
            byte[] bArr = zzmVar.zze;
            if (bArr != null) {
                mediaFormat.setByteBuffer("hdr-static-info", ByteBuffer.wrap(bArr));
            }
        }
        if (MimeTypes.VIDEO_DOLBY_VISION.equals(zzabVar.zzm) && (zzb2 = zzoy.zzb(zzabVar)) != null) {
            zzer.zza(mediaFormat, Scopes.PROFILE, ((Integer) zzb2.first).intValue());
        }
        mediaFormat.setInteger("max-width", zzuuVar.zza);
        mediaFormat.setInteger("max-height", zzuuVar.zzb);
        zzer.zza(mediaFormat, "max-input-size", zzuuVar.zzc);
        if (zzfn.zza >= 23) {
            mediaFormat.setInteger("priority", 0);
            if (f != -1.0f) {
                mediaFormat.setFloat("operating-rate", f);
            }
        }
        if (z2) {
            mediaFormat.setInteger("no-post-process", 1);
            mediaFormat.setInteger("auto-frc", 0);
        }
        if (this.zzl == null) {
            if (zzaG(zzohVar)) {
                if (this.zzm == null) {
                    this.zzm = zzuq.zza(this.zze, zzohVar.zzf);
                }
                this.zzl = this.zzm;
            } else {
                throw new IllegalStateException();
            }
        }
        return zzod.zzb(zzohVar, mediaFormat, zzabVar, this.zzl, null);
    }

    @Override // com.google.android.gms.internal.ads.zzoj
    public final List<zzoh> zzV(zzol zzolVar, zzab zzabVar, boolean z) throws zzos {
        return zzaB(zzolVar, zzabVar, false, false);
    }

    @Override // com.google.android.gms.internal.ads.zzoj
    public final void zzW(Exception exc) {
        zzep.zza(MediaCodecVideoRenderer.TAG, "Video codec error", exc);
        this.zzg.zzs(exc);
    }

    @Override // com.google.android.gms.internal.ads.zzoj
    public final void zzX(String str, long j, long j2) {
        this.zzg.zza(str, j, j2);
        this.zzj = zzaz(str);
        zzoh zzak = zzak();
        if (zzak != null) {
            boolean z = false;
            if (zzfn.zza >= 29 && MimeTypes.VIDEO_VP9.equals(zzak.zzb)) {
                MediaCodecInfo.CodecProfileLevel[] zzg = zzak.zzg();
                int length = zzg.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        break;
                    } else if (zzg[i].profile == 16384) {
                        z = true;
                        break;
                    } else {
                        i++;
                    }
                }
            }
            this.zzk = z;
            return;
        }
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzoj
    public final void zzY(String str) {
        this.zzg.zzb(str);
    }

    @Override // com.google.android.gms.internal.ads.zzoj
    public final void zzZ(zzab zzabVar, @Nullable MediaFormat mediaFormat) {
        int i;
        int i2;
        zzof zzai = zzai();
        if (zzai != null) {
            zzai.zzq(this.zzo);
        }
        if (mediaFormat != null) {
            boolean z = false;
            if (mediaFormat.containsKey(MediaCodecVideoRenderer.KEY_CROP_RIGHT) && mediaFormat.containsKey(MediaCodecVideoRenderer.KEY_CROP_LEFT) && mediaFormat.containsKey(MediaCodecVideoRenderer.KEY_CROP_BOTTOM) && mediaFormat.containsKey(MediaCodecVideoRenderer.KEY_CROP_TOP)) {
                z = true;
            }
            if (z) {
                i = (mediaFormat.getInteger(MediaCodecVideoRenderer.KEY_CROP_RIGHT) - mediaFormat.getInteger(MediaCodecVideoRenderer.KEY_CROP_LEFT)) + 1;
            } else {
                i = mediaFormat.getInteger("width");
            }
            this.zzC = i;
            if (z) {
                i2 = (mediaFormat.getInteger(MediaCodecVideoRenderer.KEY_CROP_BOTTOM) - mediaFormat.getInteger(MediaCodecVideoRenderer.KEY_CROP_TOP)) + 1;
            } else {
                i2 = mediaFormat.getInteger("height");
            }
            this.zzD = i2;
            this.zzF = zzabVar.zzv;
            if (zzfn.zza >= 21) {
                int i3 = zzabVar.zzu;
                if (i3 == 90 || i3 == 270) {
                    int i4 = this.zzC;
                    this.zzC = this.zzD;
                    this.zzD = i4;
                    this.zzF = 1.0f / this.zzF;
                }
            } else {
                this.zzE = zzabVar.zzu;
            }
            this.zzf.zze(zzabVar.zzt);
            return;
        }
        throw null;
    }

    public final void zzaa(zzof zzofVar, int i, long j) {
        zzaC();
        zzfl.zza("releaseOutputBuffer");
        zzofVar.zzn(i, true);
        zzfl.zzb();
        this.zzz = SystemClock.elapsedRealtime() * 1000;
        ((zzoj) this).zza.zze++;
        this.zzw = 0;
        zzT();
    }

    @Override // com.google.android.gms.internal.ads.zzoj
    public final void zzab() {
        this.zzp = false;
        int i = zzfn.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzoj
    @CallSuper
    public final void zzac(zzda zzdaVar) throws zzgg {
        this.zzx++;
        int i = zzfn.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzoj
    public final boolean zzae(long j, long j2, @Nullable zzof zzofVar, @Nullable ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, zzab zzabVar) throws zzgg {
        boolean z3;
        int zzd2;
        if (zzofVar != null) {
            if (this.zzs == C1080C.TIME_UNSET) {
                this.zzs = j;
            }
            if (j3 != this.zzy) {
                this.zzf.zzf(j3);
                this.zzy = j3;
            }
            long zzah = zzah();
            long j4 = j3 - zzah;
            if (!z || z2) {
                float zzag = zzag();
                int zzbm = zzbm();
                long elapsedRealtime = SystemClock.elapsedRealtime() * 1000;
                long j5 = (long) ((j3 - j) / zzag);
                if (zzbm == 2) {
                    j5 -= elapsedRealtime - j2;
                }
                if (this.zzl != this.zzm) {
                    long j6 = elapsedRealtime - this.zzz;
                    boolean z4 = this.zzr ? !this.zzp : !(zzbm != 2 && !this.zzq);
                    if (this.zzt == C1080C.TIME_UNSET && j >= zzah && (z4 || (zzbm == 2 && zzaF(j5) && j6 > 100000))) {
                        long nanoTime = System.nanoTime();
                        if (zzfn.zza >= 21) {
                            zzav(zzofVar, i, j4, nanoTime);
                        } else {
                            zzaa(zzofVar, i, j4);
                        }
                        zzay(j5);
                        return true;
                    } else if (zzbm != 2 || j == this.zzs) {
                        return false;
                    } else {
                        long nanoTime2 = System.nanoTime();
                        long zza = this.zzf.zza((j5 * 1000) + nanoTime2);
                        long j7 = (zza - nanoTime2) / 1000;
                        long j8 = this.zzt;
                        if (j7 < -500000 && !z2 && (zzd2 = zzd(j)) != 0) {
                            zzfy zzfyVar = ((zzoj) this).zza;
                            zzfyVar.zzi++;
                            int i4 = this.zzx + zzd2;
                            if (j8 != C1080C.TIME_UNSET) {
                                zzfyVar.zzf += i4;
                            } else {
                                zzax(i4);
                            }
                            zzar();
                            return false;
                        } else if (zzaF(j7) && !z2) {
                            if (j8 != C1080C.TIME_UNSET) {
                                zzaw(zzofVar, i, j4);
                                z3 = true;
                            } else {
                                zzfl.zza("dropVideoBuffer");
                                zzofVar.zzn(i, false);
                                zzfl.zzb();
                                z3 = true;
                                zzax(1);
                            }
                            zzay(j7);
                            return z3;
                        } else if (zzfn.zza >= 21) {
                            if (j7 >= 50000) {
                                return false;
                            }
                            zzav(zzofVar, i, j4, zza);
                            zzay(j7);
                            return true;
                        } else if (j7 >= 30000) {
                            return false;
                        } else {
                            if (j7 > 11000) {
                                try {
                                    Thread.sleep(((-10000) + j7) / 1000);
                                } catch (InterruptedException unused) {
                                    Thread.currentThread().interrupt();
                                    return false;
                                }
                            }
                            zzaa(zzofVar, i, j4);
                            zzay(j7);
                            return true;
                        }
                    }
                } else if (!zzaF(j5)) {
                    return false;
                } else {
                    zzaw(zzofVar, i, j4);
                    zzay(j5);
                    return true;
                }
            } else {
                zzaw(zzofVar, i, j4);
                return true;
            }
        } else {
            throw null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzoj
    public final zzog zzaj(Throwable th, @Nullable zzoh zzohVar) {
        return new zzut(th, zzohVar, this.zzl);
    }

    @Override // com.google.android.gms.internal.ads.zzoj
    @TargetApi(29)
    public final void zzal(zzda zzdaVar) throws zzgg {
        if (this.zzk) {
            ByteBuffer byteBuffer = zzdaVar.zze;
            if (byteBuffer == null) {
                throw null;
            } else if (byteBuffer.remaining() >= 7) {
                byte b = byteBuffer.get();
                short s = byteBuffer.getShort();
                short s2 = byteBuffer.getShort();
                byte b2 = byteBuffer.get();
                byte b3 = byteBuffer.get();
                byteBuffer.position(0);
                if (b == -75 && s == 60 && s2 == 1 && b2 == 4 && b3 == 0) {
                    byte[] bArr = new byte[byteBuffer.remaining()];
                    byteBuffer.get(bArr);
                    byteBuffer.position(0);
                    zzof zzai = zzai();
                    Bundle bundle = new Bundle();
                    bundle.putByteArray("hdr10-plus-info", bArr);
                    zzai.zzp(bundle);
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzoj
    @CallSuper
    public final void zzan(long j) {
        super.zzan(j);
        this.zzx--;
    }

    @Override // com.google.android.gms.internal.ads.zzoj
    @CallSuper
    public final void zzap() {
        super.zzap();
        this.zzx = 0;
    }

    @Override // com.google.android.gms.internal.ads.zzoj
    public final boolean zzat(zzoh zzohVar) {
        return this.zzl != null || zzaG(zzohVar);
    }

    @RequiresApi(21)
    public final void zzav(zzof zzofVar, int i, long j, long j2) {
        zzaC();
        zzfl.zza("releaseOutputBuffer");
        zzofVar.zzm(i, j2);
        zzfl.zzb();
        this.zzz = SystemClock.elapsedRealtime() * 1000;
        ((zzoj) this).zza.zze++;
        this.zzw = 0;
        zzT();
    }

    public final void zzaw(zzof zzofVar, int i, long j) {
        zzfl.zza("skipVideoBuffer");
        zzofVar.zzn(i, false);
        zzfl.zzb();
        ((zzoj) this).zza.zzf++;
    }

    public final void zzax(int i) {
        zzfy zzfyVar = ((zzoj) this).zza;
        zzfyVar.zzg += i;
        this.zzv += i;
        int i2 = this.zzw + i;
        this.zzw = i2;
        zzfyVar.zzh = Math.max(i2, zzfyVar.zzh);
    }

    public final void zzay(long j) {
        zzfy zzfyVar = ((zzoj) this).zza;
        zzfyVar.zzj += j;
        zzfyVar.zzk++;
        this.zzA += j;
        this.zzB++;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v8, types: [android.view.Surface] */
    @Override // com.google.android.gms.internal.ads.zzfx, com.google.android.gms.internal.ads.zzih
    public final void zzo(int i, @Nullable Object obj) throws zzgg {
        if (i == 1) {
            zzuq zzuqVar = obj instanceof Surface ? (Surface) obj : null;
            if (zzuqVar == null) {
                zzuq zzuqVar2 = this.zzm;
                if (zzuqVar2 != null) {
                    zzuqVar = zzuqVar2;
                } else {
                    zzoh zzak = zzak();
                    if (zzak != null && zzaG(zzak)) {
                        zzuqVar = zzuq.zza(this.zze, zzak.zzf);
                        this.zzm = zzuqVar;
                    }
                }
            }
            if (this.zzl != zzuqVar) {
                this.zzl = zzuqVar;
                this.zzf.zzk(zzuqVar);
                this.zzn = false;
                int zzbm = zzbm();
                zzof zzai = zzai();
                if (zzai != null) {
                    if (zzfn.zza < 23 || zzuqVar == null || this.zzj) {
                        zzao();
                        zzam();
                    } else {
                        zzai.zzo(zzuqVar);
                    }
                }
                if (zzuqVar == null || zzuqVar == this.zzm) {
                    this.zzG = null;
                    this.zzp = false;
                    int i2 = zzfn.zza;
                    return;
                }
                zzaD();
                this.zzp = false;
                int i3 = zzfn.zza;
                if (zzbm == 2) {
                    this.zzt = C1080C.TIME_UNSET;
                }
            } else if (zzuqVar != null && zzuqVar != this.zzm) {
                zzaD();
                if (this.zzn) {
                    this.zzg.zzq(this.zzl);
                }
            }
        } else if (i == 7) {
            this.zzI = (zzuw) obj;
        } else if (i == 10) {
            int intValue = ((Integer) obj).intValue();
            if (this.zzH != intValue) {
                this.zzH = intValue;
            }
        } else if (i == 4) {
            this.zzo = ((Integer) obj).intValue();
            zzof zzai2 = zzai();
            if (zzai2 != null) {
                zzai2.zzq(this.zzo);
            }
        } else if (i == 5) {
            this.zzf.zzl(((Integer) obj).intValue());
        }
    }

    @Override // com.google.android.gms.internal.ads.zzoj, com.google.android.gms.internal.ads.zzfx
    public final void zzq() {
        this.zzG = null;
        this.zzp = false;
        int i = zzfn.zza;
        this.zzn = false;
        this.zzf.zzc();
        try {
            super.zzq();
        } finally {
            this.zzg.zzc(((zzoj) this).zza);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzoj, com.google.android.gms.internal.ads.zzfx
    public final void zzr(boolean z, boolean z2) throws zzgg {
        super.zzr(z, z2);
        zzk();
        this.zzg.zze(((zzoj) this).zza);
        this.zzf.zzd();
        this.zzq = z2;
        this.zzr = false;
    }

    @Override // com.google.android.gms.internal.ads.zzoj, com.google.android.gms.internal.ads.zzfx
    public final void zzs(long j, boolean z) throws zzgg {
        super.zzs(j, z);
        this.zzp = false;
        int i = zzfn.zza;
        this.zzf.zzh();
        this.zzy = C1080C.TIME_UNSET;
        this.zzs = C1080C.TIME_UNSET;
        this.zzw = 0;
        this.zzt = C1080C.TIME_UNSET;
    }

    @Override // com.google.android.gms.internal.ads.zzoj, com.google.android.gms.internal.ads.zzfx
    @TargetApi(17)
    public final void zzt() {
        try {
            super.zzt();
            if (this.zzm != null) {
                zzaE();
            }
        } catch (Throwable th) {
            if (this.zzm != null) {
                zzaE();
            }
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfx
    public final void zzu() {
        this.zzv = 0;
        this.zzu = SystemClock.elapsedRealtime();
        this.zzz = SystemClock.elapsedRealtime() * 1000;
        this.zzA = 0L;
        this.zzB = 0;
        this.zzf.zzi();
    }

    @Override // com.google.android.gms.internal.ads.zzfx
    public final void zzv() {
        this.zzt = C1080C.TIME_UNSET;
        if (this.zzv > 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            this.zzg.zzd(this.zzv, elapsedRealtime - this.zzu);
            this.zzv = 0;
            this.zzu = elapsedRealtime;
        }
        int i = this.zzB;
        if (i != 0) {
            this.zzg.zzr(this.zzA, i);
            this.zzA = 0L;
            this.zzB = 0;
        }
        this.zzf.zzj();
    }
}
