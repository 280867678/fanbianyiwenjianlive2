package com.google.android.gms.internal.ads;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.SystemClock;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.C1080C;
import com.google.android.exoplayer2.audio.DtsUtil;
import com.google.android.exoplayer2.mediacodec.MediaCodecRenderer;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

@RequiresApi(19)
@TargetApi(19)
/* loaded from: classes6.dex */
public abstract class zzate extends zzaoq {
    public static final byte[] zzb = zzaxb.zzp("0000016742C00BDA259000000168CE0F13200000016588840DCE7118A0002FBF1C31C3275D78");
    public boolean zzA;
    public int zzB;
    public int zzC;
    public boolean zzD;
    public boolean zzE;
    public boolean zzF;
    public boolean zzG;
    public boolean zzH;
    public zzara zza;
    public final zzatg zzc;
    public final zzarb zzd;
    public final zzarb zze;
    public final zzaph zzf;
    public final List<Long> zzg;
    public final MediaCodec.BufferInfo zzh;
    public zzapg zzi;
    public MediaCodec zzj;
    public zzatc zzk;
    public boolean zzl;
    public boolean zzm;
    public boolean zzn;
    public boolean zzo;
    public boolean zzp;
    public boolean zzq;
    public boolean zzr;
    public boolean zzs;
    public boolean zzt;
    public ByteBuffer[] zzu;
    public ByteBuffer[] zzv;
    public long zzw;
    public int zzx;
    public int zzy;
    public boolean zzz;

    public zzate(int i, zzatg zzatgVar, zzarg zzargVar, boolean z) {
        super(i);
        zzawm.zze(zzaxb.zza >= 16);
        this.zzc = zzatgVar;
        this.zzd = new zzarb(0);
        this.zze = new zzarb(0);
        this.zzf = new zzaph();
        this.zzg = new ArrayList();
        this.zzh = new MediaCodec.BufferInfo();
        this.zzB = 0;
        this.zzC = 0;
    }

    private final void zzI() throws zzaos {
        if (this.zzC == 2) {
            zzY();
            zzW();
            return;
        }
        this.zzG = true;
        zzS();
    }

    private final boolean zzJ() throws zzaos {
        MediaCodec mediaCodec = this.zzj;
        if (mediaCodec == null || this.zzC == 2 || this.zzF) {
            return false;
        }
        if (this.zzx < 0) {
            int dequeueInputBuffer = mediaCodec.dequeueInputBuffer(0L);
            this.zzx = dequeueInputBuffer;
            if (dequeueInputBuffer < 0) {
                return false;
            }
            zzarb zzarbVar = this.zzd;
            zzarbVar.zzb = this.zzu[dequeueInputBuffer];
            zzarbVar.zzb();
        }
        if (this.zzC == 1) {
            if (!this.zzo) {
                this.zzE = true;
                this.zzj.queueInputBuffer(this.zzx, 0, 0, 0L, 4);
                this.zzx = -1;
            }
            this.zzC = 2;
            return false;
        } else if (this.zzs) {
            this.zzs = false;
            this.zzd.zzb.put(zzb);
            MediaCodec mediaCodec2 = this.zzj;
            int i = this.zzx;
            int length = zzb.length;
            mediaCodec2.queueInputBuffer(i, 0, 38, 0L, 0);
            this.zzx = -1;
            this.zzD = true;
            return true;
        } else {
            if (this.zzB == 1) {
                for (int i2 = 0; i2 < this.zzi.zzh.size(); i2++) {
                    this.zzd.zzb.put(this.zzi.zzh.get(i2));
                }
                this.zzB = 2;
            }
            int position = this.zzd.zzb.position();
            int zzd = zzd(this.zzf, this.zzd, false);
            if (zzd == -3) {
                return false;
            }
            if (zzd == -5) {
                if (this.zzB == 2) {
                    this.zzd.zzb();
                    this.zzB = 1;
                }
                zzQ(this.zzf.zza);
                return true;
            } else if (this.zzd.zzf()) {
                if (this.zzB == 2) {
                    this.zzd.zzb();
                    this.zzB = 1;
                }
                this.zzF = true;
                if (!this.zzD) {
                    zzI();
                    return false;
                }
                try {
                    if (!this.zzo) {
                        this.zzE = true;
                        this.zzj.queueInputBuffer(this.zzx, 0, 0, 0L, 4);
                        this.zzx = -1;
                    }
                    return false;
                } catch (MediaCodec.CryptoException e) {
                    throw zzaos.zza(e, zza());
                }
            } else if (!this.zzH || this.zzd.zzg()) {
                this.zzH = false;
                boolean zzi = this.zzd.zzi();
                if (this.zzl && !zzi) {
                    ByteBuffer byteBuffer = this.zzd.zzb;
                    byte[] bArr = zzaws.zza;
                    int position2 = byteBuffer.position();
                    int i3 = 0;
                    int i4 = 0;
                    while (true) {
                        int i5 = i3 + 1;
                        if (i5 >= position2) {
                            byteBuffer.clear();
                            break;
                        }
                        int i6 = byteBuffer.get(i3) & 255;
                        if (i4 == 3) {
                            if (i6 == 1) {
                                if ((byteBuffer.get(i5) & DtsUtil.FIRST_BYTE_14B_BE) == 7) {
                                    ByteBuffer duplicate = byteBuffer.duplicate();
                                    duplicate.position(i3 - 3);
                                    duplicate.limit(position2);
                                    byteBuffer.position(0);
                                    byteBuffer.put(duplicate);
                                    break;
                                }
                                i6 = 1;
                            }
                        } else if (i6 == 0) {
                            i4++;
                        }
                        if (i6 != 0) {
                            i4 = 0;
                        }
                        i3 = i5;
                    }
                    if (this.zzd.zzb.position() == 0) {
                        return true;
                    }
                    this.zzl = false;
                }
                try {
                    zzarb zzarbVar2 = this.zzd;
                    long j = zzarbVar2.zzc;
                    if (zzarbVar2.zze()) {
                        this.zzg.add(Long.valueOf(j));
                    }
                    this.zzd.zzb.flip();
                    zzX(this.zzd);
                    if (zzi) {
                        MediaCodec.CryptoInfo zza = this.zzd.zza.zza();
                        if (position != 0) {
                            if (zza.numBytesOfClearData == null) {
                                zza.numBytesOfClearData = new int[1];
                            }
                            int[] iArr = zza.numBytesOfClearData;
                            iArr[0] = iArr[0] + position;
                        }
                        this.zzj.queueSecureInputBuffer(this.zzx, 0, zza, j, 0);
                    } else {
                        this.zzj.queueInputBuffer(this.zzx, 0, this.zzd.zzb.limit(), j, 0);
                    }
                    this.zzx = -1;
                    this.zzD = true;
                    this.zzB = 0;
                    this.zza.zzc++;
                    return true;
                } catch (MediaCodec.CryptoException e2) {
                    throw zzaos.zza(e2, zza());
                }
            } else {
                this.zzd.zzb();
                if (this.zzB == 2) {
                    this.zzB = 1;
                }
                return true;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzapl
    public final void zzD(long j, long j2) throws zzaos {
        boolean z;
        int i;
        boolean z2;
        if (this.zzG) {
            zzS();
            return;
        }
        if (this.zzi == null) {
            this.zze.zzb();
            int zzd = zzd(this.zzf, this.zze, true);
            if (zzd == -5) {
                zzQ(this.zzf.zza);
            } else if (zzd == -4) {
                zzawm.zze(this.zze.zzf());
                this.zzF = true;
                zzI();
                return;
            } else {
                return;
            }
        }
        zzW();
        if (this.zzj != null) {
            zzawz.zza("drainAndFeed");
            while (true) {
                if (this.zzy < 0) {
                    if (!this.zzq || !this.zzE) {
                        i = this.zzj.dequeueOutputBuffer(this.zzh, 0L);
                        this.zzy = i;
                    } else {
                        try {
                            i = this.zzj.dequeueOutputBuffer(this.zzh, 0L);
                            this.zzy = i;
                        } catch (IllegalStateException unused) {
                            zzI();
                            if (this.zzG) {
                                zzY();
                            }
                        }
                    }
                    if (i >= 0) {
                        if (this.zzt) {
                            this.zzt = false;
                            this.zzj.releaseOutputBuffer(i, false);
                            this.zzy = -1;
                        } else {
                            MediaCodec.BufferInfo bufferInfo = this.zzh;
                            if ((bufferInfo.flags & 4) != 0) {
                                zzI();
                                this.zzy = -1;
                                break;
                            }
                            ByteBuffer byteBuffer = this.zzv[this.zzy];
                            if (byteBuffer != null) {
                                byteBuffer.position(bufferInfo.offset);
                                MediaCodec.BufferInfo bufferInfo2 = this.zzh;
                                byteBuffer.limit(bufferInfo2.offset + bufferInfo2.size);
                            }
                            long j3 = this.zzh.presentationTimeUs;
                            int size = this.zzg.size();
                            int i2 = 0;
                            while (true) {
                                if (i2 >= size) {
                                    z2 = false;
                                    break;
                                } else if (this.zzg.get(i2).longValue() == j3) {
                                    this.zzg.remove(i2);
                                    z2 = true;
                                    break;
                                } else {
                                    i2++;
                                }
                            }
                            this.zzz = z2;
                        }
                    } else if (i == -2) {
                        MediaFormat outputFormat = this.zzj.getOutputFormat();
                        if (this.zzn && outputFormat.getInteger("width") == 32 && outputFormat.getInteger("height") == 32) {
                            this.zzt = true;
                        } else {
                            if (this.zzr) {
                                outputFormat.setInteger("channel-count", 1);
                            }
                            zzR(this.zzj, outputFormat);
                        }
                    } else if (i == -3) {
                        this.zzv = this.zzj.getOutputBuffers();
                    } else if (this.zzo && (this.zzF || this.zzC == 2)) {
                        zzI();
                    }
                }
                if (!this.zzq || !this.zzE) {
                    MediaCodec mediaCodec = this.zzj;
                    ByteBuffer[] byteBufferArr = this.zzv;
                    int i3 = this.zzy;
                    ByteBuffer byteBuffer2 = byteBufferArr[i3];
                    MediaCodec.BufferInfo bufferInfo3 = this.zzh;
                    z = zzT(j, j2, mediaCodec, byteBuffer2, i3, bufferInfo3.flags, bufferInfo3.presentationTimeUs, this.zzz);
                } else {
                    try {
                        MediaCodec mediaCodec2 = this.zzj;
                        ByteBuffer[] byteBufferArr2 = this.zzv;
                        int i4 = this.zzy;
                        z = zzT(j, j2, mediaCodec2, byteBufferArr2[i4], i4, this.zzh.flags, this.zzh.presentationTimeUs, this.zzz);
                    } catch (IllegalStateException unused2) {
                        zzI();
                        if (this.zzG) {
                            zzY();
                        }
                    }
                }
                if (!z) {
                    break;
                }
                long j4 = this.zzh.presentationTimeUs;
                this.zzy = -1;
            }
            do {
            } while (zzJ());
            zzawz.zzb();
        } else {
            zzx(j);
            this.zze.zzb();
            int zzd2 = zzd(this.zzf, this.zze, false);
            if (zzd2 == -5) {
                zzQ(this.zzf.zza);
            } else if (zzd2 == -4) {
                zzawm.zze(this.zze.zzf());
                this.zzF = true;
                zzI();
            }
        }
        this.zza.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzapl
    public boolean zzE() {
        return this.zzG;
    }

    @Override // com.google.android.gms.internal.ads.zzapl
    public boolean zzF() {
        if (this.zzi != null) {
            if (zzC() || this.zzy >= 0) {
                return true;
            }
            if (this.zzw != C1080C.TIME_UNSET && SystemClock.elapsedRealtime() < this.zzw) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzapm
    public final int zzG(zzapg zzapgVar) throws zzaos {
        try {
            return zzH(this.zzc, zzapgVar);
        } catch (zzatj e) {
            throw zzaos.zza(e, zza());
        }
    }

    public abstract int zzH(zzatg zzatgVar, zzapg zzapgVar) throws zzatj;

    public zzatc zzM(zzatg zzatgVar, zzapg zzapgVar, boolean z) throws zzatj {
        return zzato.zzc(zzapgVar.zzf, false);
    }

    public abstract void zzO(zzatc zzatcVar, MediaCodec mediaCodec, zzapg zzapgVar, MediaCrypto mediaCrypto) throws zzatj;

    public void zzP(String str, long j, long j2) {
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x004f, code lost:
        if (r6.zzk == r0.zzk) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void zzQ(com.google.android.gms.internal.ads.zzapg r6) throws com.google.android.gms.internal.ads.zzaos {
        /*
            r5 = this;
            com.google.android.gms.internal.ads.zzapg r0 = r5.zzi
            r5.zzi = r6
            com.google.android.gms.internal.ads.zzarf r6 = r6.zzi
            if (r0 != 0) goto La
            r1 = 0
            goto Lc
        La:
            com.google.android.gms.internal.ads.zzarf r1 = r0.zzi
        Lc:
            boolean r6 = com.google.android.gms.internal.ads.zzaxb.zzo(r6, r1)
            if (r6 != 0) goto L29
            com.google.android.gms.internal.ads.zzapg r6 = r5.zzi
            com.google.android.gms.internal.ads.zzarf r6 = r6.zzi
            if (r6 != 0) goto L19
            goto L29
        L19:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "Media requires a DrmSessionManager"
            r6.<init>(r0)
            int r0 = r5.zza()
            com.google.android.gms.internal.ads.zzaos r6 = com.google.android.gms.internal.ads.zzaos.zza(r6, r0)
            throw r6
        L29:
            android.media.MediaCodec r6 = r5.zzj
            r1 = 1
            if (r6 == 0) goto L56
            com.google.android.gms.internal.ads.zzatc r2 = r5.zzk
            boolean r2 = r2.zzb
            com.google.android.gms.internal.ads.zzapg r3 = r5.zzi
            boolean r6 = r5.zzZ(r6, r2, r0, r3)
            if (r6 == 0) goto L56
            r5.zzA = r1
            r5.zzB = r1
            boolean r6 = r5.zzn
            r2 = 0
            if (r6 == 0) goto L52
            com.google.android.gms.internal.ads.zzapg r6 = r5.zzi
            int r3 = r6.zzj
            int r4 = r0.zzj
            if (r3 != r4) goto L52
            int r6 = r6.zzk
            int r0 = r0.zzk
            if (r6 != r0) goto L52
            goto L53
        L52:
            r1 = 0
        L53:
            r5.zzs = r1
            return
        L56:
            boolean r6 = r5.zzD
            if (r6 == 0) goto L5d
            r5.zzC = r1
            return
        L5d:
            r5.zzY()
            r5.zzW()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzate.zzQ(com.google.android.gms.internal.ads.zzapg):void");
    }

    public void zzR(MediaCodec mediaCodec, MediaFormat mediaFormat) throws zzaos {
        throw null;
    }

    public void zzS() throws zzaos {
    }

    public abstract boolean zzT(long j, long j2, MediaCodec mediaCodec, ByteBuffer byteBuffer, int i, int i2, long j3, boolean z) throws zzaos;

    public final MediaCodec zzU() {
        return this.zzj;
    }

    public final zzatc zzV() {
        return this.zzk;
    }

    public final void zzW() throws zzaos {
        zzapg zzapgVar;
        if (this.zzj == null && (zzapgVar = this.zzi) != null) {
            zzatc zzatcVar = this.zzk;
            if (zzatcVar == null) {
                try {
                    zzatcVar = zzM(this.zzc, zzapgVar, false);
                    this.zzk = zzatcVar;
                    if (zzatcVar == null) {
                        throw zzaos.zza(new zzatd(this.zzi, (Throwable) null, false, (int) MediaCodecRenderer.DecoderInitializationException.NO_SUITABLE_DECODER_ERROR), zza());
                    }
                } catch (zzatj e) {
                    throw zzaos.zza(new zzatd(this.zzi, (Throwable) e, false, (int) MediaCodecRenderer.DecoderInitializationException.DECODER_QUERY_ERROR), zza());
                }
            }
            if (zzaa(zzatcVar)) {
                String str = this.zzk.zza;
                this.zzl = zzaxb.zza < 21 && this.zzi.zzh.isEmpty() && "OMX.MTK.VIDEO.DECODER.AVC".equals(str);
                int i = zzaxb.zza;
                this.zzm = i < 18 || (i == 18 && ("OMX.SEC.avc.dec".equals(str) || "OMX.SEC.avc.dec.secure".equals(str))) || (zzaxb.zza == 19 && zzaxb.zzd.startsWith("SM-G800") && ("OMX.Exynos.avc.dec".equals(str) || "OMX.Exynos.avc.dec.secure".equals(str)));
                this.zzn = zzaxb.zza < 24 && ("OMX.Nvidia.h264.decode".equals(str) || "OMX.Nvidia.h264.decode.secure".equals(str)) && ("flounder".equals(zzaxb.zzb) || "flounder_lte".equals(zzaxb.zzb) || "grouper".equals(zzaxb.zzb) || "tilapia".equals(zzaxb.zzb));
                this.zzo = zzaxb.zza <= 17 && ("OMX.rk.video_decoder.avc".equals(str) || "OMX.allwinner.video.decoder.avc".equals(str));
                this.zzp = (zzaxb.zza <= 23 && "OMX.google.vorbis.decoder".equals(str)) || (zzaxb.zza <= 19 && "hb2000".equals(zzaxb.zzb) && ("OMX.amlogic.avc.decoder.awesome".equals(str) || "OMX.amlogic.avc.decoder.awesome.secure".equals(str)));
                this.zzq = zzaxb.zza == 21 && "OMX.google.aac.decoder".equals(str);
                this.zzr = zzaxb.zza <= 18 && this.zzi.zzr == 1 && "OMX.MTK.AUDIO.DECODER.MP3".equals(str);
                try {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    String valueOf = String.valueOf(str);
                    zzawz.zza(valueOf.length() != 0 ? "createCodec:".concat(valueOf) : new String("createCodec:"));
                    this.zzj = MediaCodec.createByCodecName(str);
                    zzawz.zzb();
                    zzawz.zza("configureCodec");
                    zzO(this.zzk, this.zzj, this.zzi, null);
                    zzawz.zzb();
                    zzawz.zza("startCodec");
                    this.zzj.start();
                    zzawz.zzb();
                    long elapsedRealtime2 = SystemClock.elapsedRealtime();
                    zzP(str, elapsedRealtime2, elapsedRealtime2 - elapsedRealtime);
                    this.zzu = this.zzj.getInputBuffers();
                    this.zzv = this.zzj.getOutputBuffers();
                    this.zzw = zzb() == 2 ? SystemClock.elapsedRealtime() + 1000 : C1080C.TIME_UNSET;
                    this.zzx = -1;
                    this.zzy = -1;
                    this.zzH = true;
                    this.zza.zza++;
                } catch (Exception e2) {
                    throw zzaos.zza(new zzatd(this.zzi, (Throwable) e2, false, str), zza());
                }
            }
        }
    }

    public void zzX(zzarb zzarbVar) {
    }

    public void zzY() {
        this.zzw = C1080C.TIME_UNSET;
        this.zzx = -1;
        this.zzy = -1;
        this.zzz = false;
        this.zzg.clear();
        this.zzu = null;
        this.zzv = null;
        this.zzk = null;
        this.zzA = false;
        this.zzD = false;
        this.zzl = false;
        this.zzm = false;
        this.zzn = false;
        this.zzo = false;
        this.zzp = false;
        this.zzr = false;
        this.zzs = false;
        this.zzt = false;
        this.zzE = false;
        this.zzB = 0;
        this.zzC = 0;
        this.zzd.zzb = null;
        MediaCodec mediaCodec = this.zzj;
        if (mediaCodec != null) {
            this.zza.zzb++;
            try {
                mediaCodec.stop();
                try {
                    this.zzj.release();
                } finally {
                }
            } catch (Throwable th) {
                try {
                    this.zzj.release();
                    throw th;
                } finally {
                }
            }
        }
    }

    public boolean zzZ(MediaCodec mediaCodec, boolean z, zzapg zzapgVar, zzapg zzapgVar2) {
        return false;
    }

    public boolean zzaa(zzatc zzatcVar) {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzaoq, com.google.android.gms.internal.ads.zzapm
    public final int zze() {
        return 4;
    }

    @Override // com.google.android.gms.internal.ads.zzaoq
    public void zzn() {
        this.zzi = null;
        zzY();
    }

    @Override // com.google.android.gms.internal.ads.zzaoq
    public void zzo(boolean z) throws zzaos {
        this.zza = new zzara();
    }

    @Override // com.google.android.gms.internal.ads.zzaoq
    public void zzp(long j, boolean z) throws zzaos {
        this.zzF = false;
        this.zzG = false;
        if (this.zzj != null) {
            this.zzw = C1080C.TIME_UNSET;
            this.zzx = -1;
            this.zzy = -1;
            this.zzH = true;
            this.zzz = false;
            this.zzg.clear();
            this.zzs = false;
            this.zzt = false;
            if (this.zzm || (this.zzp && this.zzE)) {
                zzY();
                zzW();
            } else if (this.zzC != 0) {
                zzY();
                zzW();
            } else {
                this.zzj.flush();
                this.zzD = false;
            }
            if (this.zzA && this.zzi != null) {
                this.zzB = 1;
            }
        }
    }
}
