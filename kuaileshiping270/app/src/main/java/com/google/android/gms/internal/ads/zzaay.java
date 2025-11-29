package com.google.android.gms.internal.ads;

import android.util.SparseArray;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import androidx.core.util.TimeUtils;
import com.google.android.exoplayer2.C1080C;
import com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor;
import com.google.android.exoplayer2.text.cea.Cea608Decoder;
import com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* loaded from: classes6.dex */
public final class zzaay implements zzwp {
    public static final zzww zza = zzaas.zza;
    public static final byte[] zzb = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, Cea608Decoder.CTRL_ERASE_DISPLAYED_MEMORY, 48, 48, 48, Cea608Decoder.CTRL_RESUME_CAPTION_LOADING, Cea608Decoder.CTRL_CARRIAGE_RETURN, Cea608Decoder.CTRL_CARRIAGE_RETURN, 62, Cea608Decoder.CTRL_RESUME_CAPTION_LOADING, 48, 48, 58, 48, 48, 58, 48, 48, Cea608Decoder.CTRL_ERASE_DISPLAYED_MEMORY, 48, 48, 48, 10};
    public static final byte[] zzc = zzfn.zzW("Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text");
    public static final byte[] zzd = {68, 105, 97, 108, 111, 103, 117, 101, 58, Cea608Decoder.CTRL_RESUME_CAPTION_LOADING, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, Cea608Decoder.CTRL_ERASE_DISPLAYED_MEMORY, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, Cea608Decoder.CTRL_ERASE_DISPLAYED_MEMORY};
    public static final UUID zze = new UUID(72057594037932032L, -9223371306706625679L);
    public static final Map<String, Integer> zzf;
    public boolean zzA;
    public int zzB;
    public long zzC;
    public boolean zzD;
    public long zzE;
    public long zzF;
    public long zzG;
    @Nullable
    public zzeq zzH;
    @Nullable
    public zzeq zzI;
    public boolean zzJ;
    public boolean zzK;
    public int zzL;
    public long zzM;
    public long zzN;
    public int zzO;
    public int zzP;
    public int[] zzQ;
    public int zzR;
    public int zzS;
    public int zzT;
    public int zzU;
    public boolean zzV;
    public int zzW;
    public int zzX;
    public int zzY;
    public boolean zzZ;
    public boolean zzaa;
    public boolean zzab;
    public int zzac;
    public byte zzad;
    public boolean zzae;
    public zzws zzaf;
    public final zzaaq zzag;
    public final zzaba zzg;
    public final SparseArray<zzaaw> zzh;
    public final boolean zzi;
    public final zzfd zzj;
    public final zzfd zzk;
    public final zzfd zzl;
    public final zzfd zzm;
    public final zzfd zzn;
    public final zzfd zzo;
    public final zzfd zzp;
    public final zzfd zzq;
    public final zzfd zzr;
    public final zzfd zzs;
    public ByteBuffer zzt;
    public long zzu;
    public long zzv;
    public long zzw;
    public long zzx;
    public long zzy;
    @Nullable
    public zzaaw zzz;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("htc_video_rotA-000", 0);
        hashMap.put("htc_video_rotA-090", 90);
        hashMap.put("htc_video_rotA-180", 180);
        hashMap.put("htc_video_rotA-270", Integer.valueOf((int) BottomAppBarTopEdgeTreatment.ANGLE_UP));
        zzf = Collections.unmodifiableMap(hashMap);
    }

    public zzaay() {
        this(0);
    }

    @CallSuper
    public static final int zzn(int i) {
        switch (i) {
            case 131:
            case 136:
            case 155:
            case 159:
            case 176:
            case 179:
            case MatroskaExtractor.ID_PIXEL_HEIGHT /* 186 */:
            case 215:
            case 231:
            case 238:
            case 241:
            case MatroskaExtractor.ID_REFERENCE_BLOCK /* 251 */:
            case 16871:
            case MatroskaExtractor.ID_CONTENT_COMPRESSION_ALGORITHM /* 16980 */:
            case MatroskaExtractor.ID_DOC_TYPE_READ_VERSION /* 17029 */:
            case MatroskaExtractor.ID_EBML_READ_VERSION /* 17143 */:
            case MatroskaExtractor.ID_CONTENT_ENCRYPTION_ALGORITHM /* 18401 */:
            case MatroskaExtractor.ID_CONTENT_ENCRYPTION_AES_SETTINGS_CIPHER_MODE /* 18408 */:
            case MatroskaExtractor.ID_CONTENT_ENCODING_ORDER /* 20529 */:
            case MatroskaExtractor.ID_CONTENT_ENCODING_SCOPE /* 20530 */:
            case MatroskaExtractor.ID_SEEK_POSITION /* 21420 */:
            case MatroskaExtractor.ID_STEREO_MODE /* 21432 */:
            case MatroskaExtractor.ID_DISPLAY_WIDTH /* 21680 */:
            case MatroskaExtractor.ID_DISPLAY_UNIT /* 21682 */:
            case MatroskaExtractor.ID_DISPLAY_HEIGHT /* 21690 */:
            case MatroskaExtractor.ID_FLAG_FORCED /* 21930 */:
            case MatroskaExtractor.ID_COLOUR_RANGE /* 21945 */:
            case MatroskaExtractor.ID_COLOUR_TRANSFER /* 21946 */:
            case MatroskaExtractor.ID_COLOUR_PRIMARIES /* 21947 */:
            case MatroskaExtractor.ID_MAX_CLL /* 21948 */:
            case MatroskaExtractor.ID_MAX_FALL /* 21949 */:
            case MatroskaExtractor.ID_MAX_BLOCK_ADDITION_ID /* 21998 */:
            case MatroskaExtractor.ID_CODEC_DELAY /* 22186 */:
            case MatroskaExtractor.ID_SEEK_PRE_ROLL /* 22203 */:
            case MatroskaExtractor.ID_AUDIO_BIT_DEPTH /* 25188 */:
            case MatroskaExtractor.ID_PROJECTION_TYPE /* 30321 */:
            case MatroskaExtractor.ID_DEFAULT_DURATION /* 2352003 */:
            case MatroskaExtractor.ID_TIMECODE_SCALE /* 2807729 */:
                return 2;
            case 134:
            case MatroskaExtractor.ID_DOC_TYPE /* 17026 */:
            case MatroskaExtractor.ID_NAME /* 21358 */:
            case MatroskaExtractor.ID_LANGUAGE /* 2274716 */:
                return 3;
            case 160:
            case 166:
            case 174:
            case MatroskaExtractor.ID_CUE_TRACK_POSITIONS /* 183 */:
            case MatroskaExtractor.ID_CUE_POINT /* 187 */:
            case 224:
            case 225:
            case 16868:
            case MatroskaExtractor.ID_CONTENT_ENCRYPTION_AES_SETTINGS /* 18407 */:
            case MatroskaExtractor.ID_SEEK /* 19899 */:
            case MatroskaExtractor.ID_CONTENT_COMPRESSION /* 20532 */:
            case MatroskaExtractor.ID_CONTENT_ENCRYPTION /* 20533 */:
            case MatroskaExtractor.ID_COLOUR /* 21936 */:
            case MatroskaExtractor.ID_MASTERING_METADATA /* 21968 */:
            case MatroskaExtractor.ID_CONTENT_ENCODING /* 25152 */:
            case MatroskaExtractor.ID_CONTENT_ENCODINGS /* 28032 */:
            case MatroskaExtractor.ID_BLOCK_ADDITIONS /* 30113 */:
            case MatroskaExtractor.ID_PROJECTION /* 30320 */:
            case MatroskaExtractor.ID_SEEK_HEAD /* 290298740 */:
            case 357149030:
            case MatroskaExtractor.ID_TRACKS /* 374648427 */:
            case MatroskaExtractor.ID_SEGMENT /* 408125543 */:
            case 440786851:
            case MatroskaExtractor.ID_CUES /* 475249515 */:
            case MatroskaExtractor.ID_CLUSTER /* 524531317 */:
                return 1;
            case 161:
            case 163:
            case 165:
            case 16877:
            case MatroskaExtractor.ID_CONTENT_COMPRESSION_SETTINGS /* 16981 */:
            case MatroskaExtractor.ID_CONTENT_ENCRYPTION_KEY_ID /* 18402 */:
            case MatroskaExtractor.ID_SEEK_ID /* 21419 */:
            case MatroskaExtractor.ID_CODEC_PRIVATE /* 25506 */:
            case MatroskaExtractor.ID_PROJECTION_PRIVATE /* 30322 */:
                return 4;
            case 181:
            case MatroskaExtractor.ID_DURATION /* 17545 */:
            case MatroskaExtractor.ID_PRIMARY_R_CHROMATICITY_X /* 21969 */:
            case MatroskaExtractor.ID_PRIMARY_R_CHROMATICITY_Y /* 21970 */:
            case MatroskaExtractor.ID_PRIMARY_G_CHROMATICITY_X /* 21971 */:
            case MatroskaExtractor.ID_PRIMARY_G_CHROMATICITY_Y /* 21972 */:
            case MatroskaExtractor.ID_PRIMARY_B_CHROMATICITY_X /* 21973 */:
            case MatroskaExtractor.ID_PRIMARY_B_CHROMATICITY_Y /* 21974 */:
            case MatroskaExtractor.ID_WHITE_POINT_CHROMATICITY_X /* 21975 */:
            case MatroskaExtractor.ID_WHITE_POINT_CHROMATICITY_Y /* 21976 */:
            case MatroskaExtractor.ID_LUMNINANCE_MAX /* 21977 */:
            case MatroskaExtractor.ID_LUMNINANCE_MIN /* 21978 */:
            case MatroskaExtractor.ID_PROJECTION_POSE_YAW /* 30323 */:
            case MatroskaExtractor.ID_PROJECTION_POSE_PITCH /* 30324 */:
            case MatroskaExtractor.ID_PROJECTION_POSE_ROLL /* 30325 */:
                return 5;
            default:
                return 0;
        }
    }

    @CallSuper
    public static final boolean zzo(int i) {
        return i == 357149030 || i == 524531317 || i == 475249515 || i == 374648427;
    }

    @RequiresNonNull({"#2.output"})
    private final int zzp(zzwq zzwqVar, zzaaw zzaawVar, int i) throws IOException {
        int i2;
        if (MatroskaExtractor.CODEC_ID_SUBRIP.equals(zzaawVar.zzb)) {
            zzx(zzwqVar, zzb, i);
            int i3 = this.zzX;
            zzw();
            return i3;
        } else if (MatroskaExtractor.CODEC_ID_ASS.equals(zzaawVar.zzb)) {
            zzx(zzwqVar, zzd, i);
            int i4 = this.zzX;
            zzw();
            return i4;
        } else {
            zzxt zzxtVar = zzaawVar.zzV;
            boolean z = true;
            if (!this.zzZ) {
                if (zzaawVar.zzg) {
                    this.zzT &= -1073741825;
                    int i5 = 128;
                    if (!this.zzaa) {
                        ((zzwk) zzwqVar).zzn(this.zzl.zzH(), 0, 1, false);
                        this.zzW++;
                        if ((this.zzl.zzH()[0] & 128) != 128) {
                            this.zzad = this.zzl.zzH()[0];
                            this.zzaa = true;
                        } else {
                            throw zzbj.zza("Extension bit is set in signal byte", null);
                        }
                    }
                    byte b = this.zzad;
                    if ((b & 1) == 1) {
                        int i6 = b & 2;
                        this.zzT |= 1073741824;
                        if (!this.zzae) {
                            ((zzwk) zzwqVar).zzn(this.zzq.zzH(), 0, 8, false);
                            this.zzW += 8;
                            this.zzae = true;
                            byte[] zzH = this.zzl.zzH();
                            if (i6 != 2) {
                                i5 = 0;
                            }
                            zzH[0] = (byte) (i5 | 8);
                            this.zzl.zzF(0);
                            zzxtVar.zzr(this.zzl, 1, 1);
                            this.zzX++;
                            this.zzq.zzF(0);
                            zzxtVar.zzr(this.zzq, 8, 1);
                            this.zzX += 8;
                        }
                        if (i6 == 2) {
                            if (!this.zzab) {
                                ((zzwk) zzwqVar).zzn(this.zzl.zzH(), 0, 1, false);
                                this.zzW++;
                                this.zzl.zzF(0);
                                this.zzac = this.zzl.zzk();
                                this.zzab = true;
                            }
                            int i7 = this.zzac * 4;
                            this.zzl.zzC(i7);
                            ((zzwk) zzwqVar).zzn(this.zzl.zzH(), 0, i7, false);
                            this.zzW += i7;
                            int i8 = (this.zzac >> 1) + 1;
                            int i9 = (i8 * 6) + 2;
                            ByteBuffer byteBuffer = this.zzt;
                            if (byteBuffer == null || byteBuffer.capacity() < i9) {
                                this.zzt = ByteBuffer.allocate(i9);
                            }
                            this.zzt.position(0);
                            this.zzt.putShort((short) i8);
                            int i10 = 0;
                            int i11 = 0;
                            while (true) {
                                i2 = this.zzac;
                                if (i10 >= i2) {
                                    break;
                                }
                                int zzn = this.zzl.zzn();
                                if (i10 % 2 == 0) {
                                    this.zzt.putShort((short) (zzn - i11));
                                } else {
                                    this.zzt.putInt(zzn - i11);
                                }
                                i10++;
                                i11 = zzn;
                            }
                            int i12 = (i - this.zzW) - i11;
                            if ((i2 & 1) == 1) {
                                this.zzt.putInt(i12);
                            } else {
                                this.zzt.putShort((short) i12);
                                this.zzt.putInt(0);
                            }
                            this.zzr.zzD(this.zzt.array(), i9);
                            zzxtVar.zzr(this.zzr, i9, 1);
                            this.zzX += i9;
                        }
                    }
                } else {
                    byte[] bArr = zzaawVar.zzh;
                    if (bArr != null) {
                        this.zzo.zzD(bArr, bArr.length);
                    }
                }
                if (zzaawVar.zzf > 0) {
                    this.zzT |= 268435456;
                    this.zzs.zzC(0);
                    this.zzl.zzC(4);
                    this.zzl.zzH()[0] = (byte) ((i >> 24) & 255);
                    this.zzl.zzH()[1] = (byte) ((i >> 16) & 255);
                    this.zzl.zzH()[2] = (byte) ((i >> 8) & 255);
                    this.zzl.zzH()[3] = (byte) (i & 255);
                    zzxtVar.zzr(this.zzl, 4, 2);
                    this.zzX += 4;
                }
                this.zzZ = true;
            }
            int zzd2 = i + this.zzo.zzd();
            if (!MatroskaExtractor.CODEC_ID_H264.equals(zzaawVar.zzb) && !MatroskaExtractor.CODEC_ID_H265.equals(zzaawVar.zzb)) {
                if (zzaawVar.zzS != null) {
                    if (this.zzo.zzd() != 0) {
                        z = false;
                    }
                    zzdy.zzf(z);
                    zzaawVar.zzS.zzd(zzwqVar);
                }
                while (true) {
                    int i13 = this.zzW;
                    if (i13 >= zzd2) {
                        break;
                    }
                    int zzq = zzq(zzwqVar, zzxtVar, zzd2 - i13);
                    this.zzW += zzq;
                    this.zzX += zzq;
                }
            } else {
                byte[] zzH2 = this.zzk.zzH();
                zzH2[0] = 0;
                zzH2[1] = 0;
                zzH2[2] = 0;
                int i14 = zzaawVar.zzW;
                int i15 = 4 - i14;
                while (this.zzW < zzd2) {
                    int i16 = this.zzY;
                    if (i16 == 0) {
                        int min = Math.min(i14, this.zzo.zza());
                        ((zzwk) zzwqVar).zzn(zzH2, i15 + min, i14 - min, false);
                        if (min > 0) {
                            this.zzo.zzB(zzH2, i15, min);
                        }
                        this.zzW += i14;
                        this.zzk.zzF(0);
                        this.zzY = this.zzk.zzn();
                        this.zzj.zzF(0);
                        zzxr.zzb(zzxtVar, this.zzj, 4);
                        this.zzX += 4;
                    } else {
                        int zzq2 = zzq(zzwqVar, zzxtVar, i16);
                        this.zzW += zzq2;
                        this.zzX += zzq2;
                        this.zzY -= zzq2;
                    }
                }
            }
            if (MatroskaExtractor.CODEC_ID_VORBIS.equals(zzaawVar.zzb)) {
                this.zzm.zzF(0);
                zzxr.zzb(zzxtVar, this.zzm, 4);
                this.zzX += 4;
            }
            int i17 = this.zzX;
            zzw();
            return i17;
        }
    }

    private final int zzq(zzwq zzwqVar, zzxt zzxtVar, int i) throws IOException {
        int zza2 = this.zzo.zza();
        if (zza2 <= 0) {
            return zzxr.zza(zzxtVar, zzwqVar, i, false);
        }
        int min = Math.min(i, zza2);
        zzxr.zzb(zzxtVar, this.zzo, min);
        return min;
    }

    private final long zzr(long j) throws zzbj {
        long j2 = this.zzw;
        if (j2 != C1080C.TIME_UNSET) {
            return zzfn.zzt(j, j2, 1000L);
        }
        throw zzbj.zza("Can't scale timecode prior to timecodeScale being set.", null);
    }

    @EnsuresNonNull({"cueTimesUs", "cueClusterPositions"})
    private final void zzs(int i) throws zzbj {
        if (this.zzH == null || this.zzI == null) {
            StringBuilder sb = new StringBuilder(37);
            sb.append("Element ");
            sb.append(i);
            sb.append(" must be in a Cues");
            throw zzbj.zza(sb.toString(), null);
        }
    }

    @EnsuresNonNull({"currentTrack"})
    private final void zzt(int i) throws zzbj {
        if (this.zzz == null) {
            StringBuilder sb = new StringBuilder(43);
            sb.append("Element ");
            sb.append(i);
            sb.append(" must be in a TrackEntry");
            throw zzbj.zza(sb.toString(), null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ad A[EDGE_INSN: B:50:0x00ad->B:38:0x00ad ?: BREAK  , SYNTHETIC] */
    @org.checkerframework.checker.nullness.qual.RequiresNonNull({"#1.output"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void zzu(com.google.android.gms.internal.ads.zzaaw r17, long r18, int r20, int r21, int r22) {
        /*
            Method dump skipped, instructions count: 242
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaay.zzu(com.google.android.gms.internal.ads.zzaaw, long, int, int, int):void");
    }

    private final void zzv(zzwq zzwqVar, int i) throws IOException {
        if (this.zzl.zzd() < i) {
            if (this.zzl.zzb() < i) {
                zzfd zzfdVar = this.zzl;
                int zzb2 = zzfdVar.zzb();
                zzfdVar.zzz(Math.max(zzb2 + zzb2, i));
            }
            ((zzwk) zzwqVar).zzn(this.zzl.zzH(), this.zzl.zzd(), i - this.zzl.zzd(), false);
            this.zzl.zzE(i);
        }
    }

    private final void zzw() {
        this.zzW = 0;
        this.zzX = 0;
        this.zzY = 0;
        this.zzZ = false;
        this.zzaa = false;
        this.zzab = false;
        this.zzac = 0;
        this.zzad = (byte) 0;
        this.zzae = false;
        this.zzo.zzC(0);
    }

    private final void zzx(zzwq zzwqVar, byte[] bArr, int i) throws IOException {
        int length = bArr.length;
        int i2 = i + 32;
        if (this.zzp.zzb() < i2) {
            zzfd zzfdVar = this.zzp;
            byte[] copyOf = Arrays.copyOf(bArr, i2 + i);
            zzfdVar.zzD(copyOf, copyOf.length);
        } else {
            System.arraycopy(bArr, 0, this.zzp.zzH(), 0, 32);
        }
        ((zzwk) zzwqVar).zzn(this.zzp.zzH(), 32, i, false);
        this.zzp.zzF(0);
        this.zzp.zzE(i2);
    }

    public static byte[] zzy(long j, String str, long j2) {
        zzdy.zzd(j != C1080C.TIME_UNSET);
        int i = (int) (j / 3600000000L);
        long j3 = j - ((i * TimeUtils.SECONDS_PER_HOUR) * 1000000);
        int i2 = (int) (j3 / 60000000);
        long j4 = j3 - ((i2 * 60) * 1000000);
        int i3 = (int) (j4 / 1000000);
        return zzfn.zzW(String.format(Locale.US, str, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf((int) ((j4 - (i3 * 1000000)) / j2))));
    }

    public static int[] zzz(@Nullable int[] iArr, int i) {
        if (iArr == null) {
            return new int[i];
        }
        int length = iArr.length;
        return length >= i ? iArr : new int[Math.max(length + length, i)];
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0038, code lost:
        if (r0 >= r6.zzh.size()) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003a, code lost:
        r7 = r6.zzh.valueAt(r0);
        com.google.android.gms.internal.ads.zzaaw.zzd(r7);
        r8 = r7.zzS;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0047, code lost:
        if (r8 == null) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0049, code lost:
        r8.zza(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004c, code lost:
        r0 = r0 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004f, code lost:
        return -1;
     */
    @Override // com.google.android.gms.internal.ads.zzwp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int zza(com.google.android.gms.internal.ads.zzwq r7, com.google.android.gms.internal.ads.zzxm r8) throws java.io.IOException {
        /*
            r6 = this;
            r0 = 0
            r6.zzK = r0
        L3:
            boolean r1 = r6.zzK
            if (r1 != 0) goto L51
            com.google.android.gms.internal.ads.zzaaq r1 = r6.zzag
            boolean r1 = r1.zzc(r7)
            if (r1 == 0) goto L32
            long r1 = r7.zze()
            boolean r3 = r6.zzD
            if (r3 == 0) goto L20
            r6.zzF = r1
            long r1 = r6.zzE
            r8.zza = r1
            r6.zzD = r0
            goto L30
        L20:
            boolean r1 = r6.zzA
            if (r1 == 0) goto L3
            long r1 = r6.zzF
            r3 = -1
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 == 0) goto L3
            r8.zza = r1
            r6.zzF = r3
        L30:
            r7 = 1
            return r7
        L32:
            android.util.SparseArray<com.google.android.gms.internal.ads.zzaaw> r7 = r6.zzh
            int r7 = r7.size()
            if (r0 >= r7) goto L4f
            android.util.SparseArray<com.google.android.gms.internal.ads.zzaaw> r7 = r6.zzh
            java.lang.Object r7 = r7.valueAt(r0)
            com.google.android.gms.internal.ads.zzaaw r7 = (com.google.android.gms.internal.ads.zzaaw) r7
            com.google.android.gms.internal.ads.zzaaw.zzd(r7)
            com.google.android.gms.internal.ads.zzaax r8 = r7.zzS
            if (r8 == 0) goto L4c
            r8.zza(r7)
        L4c:
            int r0 = r0 + 1
            goto L32
        L4f:
            r7 = -1
            return r7
        L51:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaay.zza(com.google.android.gms.internal.ads.zzwq, com.google.android.gms.internal.ads.zzxm):int");
    }

    @Override // com.google.android.gms.internal.ads.zzwp
    public final void zzb(zzws zzwsVar) {
        this.zzaf = zzwsVar;
    }

    @Override // com.google.android.gms.internal.ads.zzwp
    @CallSuper
    public final void zzc(long j, long j2) {
        this.zzG = C1080C.TIME_UNSET;
        this.zzL = 0;
        this.zzag.zzb();
        this.zzg.zze();
        zzw();
        for (int i = 0; i < this.zzh.size(); i++) {
            zzaax zzaaxVar = this.zzh.valueAt(i).zzS;
            if (zzaaxVar != null) {
                zzaaxVar.zzb();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzwp
    public final boolean zzd(zzwq zzwqVar) throws IOException {
        return new zzaaz().zza(zzwqVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0281, code lost:
        throw com.google.android.gms.internal.ads.zzbj.zza("EBML lacing sample size out of range.", null);
     */
    @androidx.annotation.CallSuper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zzg(int r19, int r20, com.google.android.gms.internal.ads.zzwq r21) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 812
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaay.zzg(int, int, com.google.android.gms.internal.ads.zzwq):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x024c, code lost:
        if (r3.equals(com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor.CODEC_ID_AV1) != false) goto L180;
     */
    @androidx.annotation.CallSuper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zzh(int r22) throws com.google.android.gms.internal.ads.zzbj {
        /*
            Method dump skipped, instructions count: 1086
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaay.zzh(int):void");
    }

    @CallSuper
    public final void zzi(int i, double d) throws zzbj {
        if (i == 181) {
            zzt(i);
            this.zzz.zzP = (int) d;
        } else if (i != 17545) {
            switch (i) {
                case MatroskaExtractor.ID_PRIMARY_R_CHROMATICITY_X /* 21969 */:
                    zzt(i);
                    this.zzz.zzC = (float) d;
                    return;
                case MatroskaExtractor.ID_PRIMARY_R_CHROMATICITY_Y /* 21970 */:
                    zzt(i);
                    this.zzz.zzD = (float) d;
                    return;
                case MatroskaExtractor.ID_PRIMARY_G_CHROMATICITY_X /* 21971 */:
                    zzt(i);
                    this.zzz.zzE = (float) d;
                    return;
                case MatroskaExtractor.ID_PRIMARY_G_CHROMATICITY_Y /* 21972 */:
                    zzt(i);
                    this.zzz.zzF = (float) d;
                    return;
                case MatroskaExtractor.ID_PRIMARY_B_CHROMATICITY_X /* 21973 */:
                    zzt(i);
                    this.zzz.zzG = (float) d;
                    return;
                case MatroskaExtractor.ID_PRIMARY_B_CHROMATICITY_Y /* 21974 */:
                    zzt(i);
                    this.zzz.zzH = (float) d;
                    return;
                case MatroskaExtractor.ID_WHITE_POINT_CHROMATICITY_X /* 21975 */:
                    zzt(i);
                    this.zzz.zzI = (float) d;
                    return;
                case MatroskaExtractor.ID_WHITE_POINT_CHROMATICITY_Y /* 21976 */:
                    zzt(i);
                    this.zzz.zzJ = (float) d;
                    return;
                case MatroskaExtractor.ID_LUMNINANCE_MAX /* 21977 */:
                    zzt(i);
                    this.zzz.zzK = (float) d;
                    return;
                case MatroskaExtractor.ID_LUMNINANCE_MIN /* 21978 */:
                    zzt(i);
                    this.zzz.zzL = (float) d;
                    return;
                default:
                    switch (i) {
                        case MatroskaExtractor.ID_PROJECTION_POSE_YAW /* 30323 */:
                            zzt(i);
                            this.zzz.zzr = (float) d;
                            return;
                        case MatroskaExtractor.ID_PROJECTION_POSE_PITCH /* 30324 */:
                            zzt(i);
                            this.zzz.zzs = (float) d;
                            return;
                        case MatroskaExtractor.ID_PROJECTION_POSE_ROLL /* 30325 */:
                            zzt(i);
                            this.zzz.zzt = (float) d;
                            return;
                        default:
                            return;
                    }
            }
        } else {
            this.zzx = (long) d;
        }
    }

    @CallSuper
    public final void zzj(int i, long j) throws zzbj {
        if (i != 20529) {
            if (i != 20530) {
                boolean z = false;
                switch (i) {
                    case 131:
                        zzt(i);
                        this.zzz.zzd = (int) j;
                        return;
                    case 136:
                        zzt(i);
                        zzaaw zzaawVar = this.zzz;
                        if (j == 1) {
                            z = true;
                        }
                        zzaawVar.zzU = z;
                        return;
                    case 155:
                        this.zzN = zzr(j);
                        return;
                    case 159:
                        zzt(i);
                        this.zzz.zzN = (int) j;
                        return;
                    case 176:
                        zzt(i);
                        this.zzz.zzl = (int) j;
                        return;
                    case 179:
                        zzs(i);
                        this.zzH.zzc(zzr(j));
                        return;
                    case MatroskaExtractor.ID_PIXEL_HEIGHT /* 186 */:
                        zzt(i);
                        this.zzz.zzm = (int) j;
                        return;
                    case 215:
                        zzt(i);
                        this.zzz.zzc = (int) j;
                        return;
                    case 231:
                        this.zzG = zzr(j);
                        return;
                    case 238:
                        this.zzU = (int) j;
                        return;
                    case 241:
                        if (!this.zzJ) {
                            zzs(i);
                            this.zzI.zzc(j);
                            this.zzJ = true;
                            return;
                        }
                        return;
                    case MatroskaExtractor.ID_REFERENCE_BLOCK /* 251 */:
                        this.zzV = true;
                        return;
                    case 16871:
                        zzt(i);
                        this.zzz.zzX = (int) j;
                        return;
                    case MatroskaExtractor.ID_CONTENT_COMPRESSION_ALGORITHM /* 16980 */:
                        if (j != 3) {
                            StringBuilder sb = new StringBuilder(50);
                            sb.append("ContentCompAlgo ");
                            sb.append(j);
                            sb.append(" not supported");
                            throw zzbj.zza(sb.toString(), null);
                        }
                        return;
                    case MatroskaExtractor.ID_DOC_TYPE_READ_VERSION /* 17029 */:
                        if (j < 1 || j > 2) {
                            StringBuilder sb2 = new StringBuilder(53);
                            sb2.append("DocTypeReadVersion ");
                            sb2.append(j);
                            sb2.append(" not supported");
                            throw zzbj.zza(sb2.toString(), null);
                        }
                        return;
                    case MatroskaExtractor.ID_EBML_READ_VERSION /* 17143 */:
                        if (j != 1) {
                            StringBuilder sb3 = new StringBuilder(50);
                            sb3.append("EBMLReadVersion ");
                            sb3.append(j);
                            sb3.append(" not supported");
                            throw zzbj.zza(sb3.toString(), null);
                        }
                        return;
                    case MatroskaExtractor.ID_CONTENT_ENCRYPTION_ALGORITHM /* 18401 */:
                        if (j != 5) {
                            StringBuilder sb4 = new StringBuilder(49);
                            sb4.append("ContentEncAlgo ");
                            sb4.append(j);
                            sb4.append(" not supported");
                            throw zzbj.zza(sb4.toString(), null);
                        }
                        return;
                    case MatroskaExtractor.ID_CONTENT_ENCRYPTION_AES_SETTINGS_CIPHER_MODE /* 18408 */:
                        if (j != 1) {
                            StringBuilder sb5 = new StringBuilder(56);
                            sb5.append("AESSettingsCipherMode ");
                            sb5.append(j);
                            sb5.append(" not supported");
                            throw zzbj.zza(sb5.toString(), null);
                        }
                        return;
                    case MatroskaExtractor.ID_SEEK_POSITION /* 21420 */:
                        this.zzC = j + this.zzv;
                        return;
                    case MatroskaExtractor.ID_STEREO_MODE /* 21432 */:
                        zzt(i);
                        int i2 = (int) j;
                        if (i2 == 0) {
                            this.zzz.zzv = 0;
                            return;
                        } else if (i2 == 1) {
                            this.zzz.zzv = 2;
                            return;
                        } else if (i2 == 3) {
                            this.zzz.zzv = 1;
                            return;
                        } else if (i2 == 15) {
                            this.zzz.zzv = 3;
                            return;
                        } else {
                            return;
                        }
                    case MatroskaExtractor.ID_DISPLAY_WIDTH /* 21680 */:
                        zzt(i);
                        this.zzz.zzn = (int) j;
                        return;
                    case MatroskaExtractor.ID_DISPLAY_UNIT /* 21682 */:
                        zzt(i);
                        this.zzz.zzp = (int) j;
                        return;
                    case MatroskaExtractor.ID_DISPLAY_HEIGHT /* 21690 */:
                        zzt(i);
                        this.zzz.zzo = (int) j;
                        return;
                    case MatroskaExtractor.ID_FLAG_FORCED /* 21930 */:
                        zzt(i);
                        zzaaw zzaawVar2 = this.zzz;
                        if (j == 1) {
                            z = true;
                        }
                        zzaawVar2.zzT = z;
                        return;
                    case MatroskaExtractor.ID_MAX_BLOCK_ADDITION_ID /* 21998 */:
                        zzt(i);
                        this.zzz.zzf = (int) j;
                        return;
                    case MatroskaExtractor.ID_CODEC_DELAY /* 22186 */:
                        zzt(i);
                        this.zzz.zzQ = j;
                        return;
                    case MatroskaExtractor.ID_SEEK_PRE_ROLL /* 22203 */:
                        zzt(i);
                        this.zzz.zzR = j;
                        return;
                    case MatroskaExtractor.ID_AUDIO_BIT_DEPTH /* 25188 */:
                        zzt(i);
                        this.zzz.zzO = (int) j;
                        return;
                    case MatroskaExtractor.ID_PROJECTION_TYPE /* 30321 */:
                        zzt(i);
                        int i3 = (int) j;
                        if (i3 == 0) {
                            this.zzz.zzq = 0;
                            return;
                        } else if (i3 == 1) {
                            this.zzz.zzq = 1;
                            return;
                        } else if (i3 == 2) {
                            this.zzz.zzq = 2;
                            return;
                        } else if (i3 == 3) {
                            this.zzz.zzq = 3;
                            return;
                        } else {
                            return;
                        }
                    case MatroskaExtractor.ID_DEFAULT_DURATION /* 2352003 */:
                        zzt(i);
                        this.zzz.zze = (int) j;
                        return;
                    case MatroskaExtractor.ID_TIMECODE_SCALE /* 2807729 */:
                        this.zzw = j;
                        return;
                    default:
                        switch (i) {
                            case MatroskaExtractor.ID_COLOUR_RANGE /* 21945 */:
                                zzt(i);
                                int i4 = (int) j;
                                if (i4 == 1) {
                                    this.zzz.zzz = 2;
                                    return;
                                } else if (i4 == 2) {
                                    this.zzz.zzz = 1;
                                    return;
                                } else {
                                    return;
                                }
                            case MatroskaExtractor.ID_COLOUR_TRANSFER /* 21946 */:
                                zzt(i);
                                int zzb2 = zzm.zzb((int) j);
                                if (zzb2 != -1) {
                                    this.zzz.zzy = zzb2;
                                    return;
                                }
                                return;
                            case MatroskaExtractor.ID_COLOUR_PRIMARIES /* 21947 */:
                                zzt(i);
                                this.zzz.zzw = true;
                                int zza2 = zzm.zza((int) j);
                                if (zza2 != -1) {
                                    this.zzz.zzx = zza2;
                                    return;
                                }
                                return;
                            case MatroskaExtractor.ID_MAX_CLL /* 21948 */:
                                zzt(i);
                                this.zzz.zzA = (int) j;
                                return;
                            case MatroskaExtractor.ID_MAX_FALL /* 21949 */:
                                zzt(i);
                                this.zzz.zzB = (int) j;
                                return;
                            default:
                                return;
                        }
                }
            } else if (j != 1) {
                StringBuilder sb6 = new StringBuilder(55);
                sb6.append("ContentEncodingScope ");
                sb6.append(j);
                sb6.append(" not supported");
                throw zzbj.zza(sb6.toString(), null);
            }
        } else if (j != 0) {
            StringBuilder sb7 = new StringBuilder(55);
            sb7.append("ContentEncodingOrder ");
            sb7.append(j);
            sb7.append(" not supported");
            throw zzbj.zza(sb7.toString(), null);
        }
    }

    @CallSuper
    public final void zzk(int i, long j, long j2) throws zzbj {
        zzdy.zzb(this.zzaf);
        if (i == 160) {
            this.zzV = false;
        } else if (i == 174) {
            this.zzz = new zzaaw(null);
        } else if (i == 187) {
            this.zzJ = false;
        } else if (i == 19899) {
            this.zzB = -1;
            this.zzC = -1L;
        } else if (i == 20533) {
            zzt(i);
            this.zzz.zzg = true;
        } else if (i == 21968) {
            zzt(i);
            this.zzz.zzw = true;
        } else if (i == 408125543) {
            long j3 = this.zzv;
            if (j3 == -1 || j3 == j) {
                this.zzv = j;
                this.zzu = j2;
                return;
            }
            throw zzbj.zza("Multiple Segment elements not supported", null);
        } else if (i == 475249515) {
            this.zzH = new zzeq(32);
            this.zzI = new zzeq(32);
        } else if (i != 524531317 || this.zzA) {
        } else {
            if (!this.zzi || this.zzE == -1) {
                this.zzaf.zzL(new zzxo(this.zzy, 0L));
                this.zzA = true;
                return;
            }
            this.zzD = true;
        }
    }

    @CallSuper
    public final void zzl(int i, String str) throws zzbj {
        if (i == 134) {
            zzt(i);
            this.zzz.zzb = str;
        } else if (i != 17026) {
            if (i == 21358) {
                zzt(i);
                this.zzz.zza = str;
            } else if (i == 2274716) {
                zzt(i);
                this.zzz.zzY = str;
            }
        } else if (!MatroskaExtractor.DOC_TYPE_WEBM.equals(str) && !MatroskaExtractor.DOC_TYPE_MATROSKA.equals(str)) {
            StringBuilder sb = new StringBuilder(str.length() + 22);
            sb.append("DocType ");
            sb.append(str);
            sb.append(" not supported");
            throw zzbj.zza(sb.toString(), null);
        }
    }

    public zzaay(int i) {
        zzaaq zzaaqVar = new zzaaq();
        this.zzv = -1L;
        this.zzw = C1080C.TIME_UNSET;
        this.zzx = C1080C.TIME_UNSET;
        this.zzy = C1080C.TIME_UNSET;
        this.zzE = -1L;
        this.zzF = -1L;
        this.zzG = C1080C.TIME_UNSET;
        this.zzag = zzaaqVar;
        zzaaqVar.zza(new zzaau(this, null));
        this.zzi = true;
        this.zzg = new zzaba();
        this.zzh = new SparseArray<>();
        this.zzl = new zzfd(4);
        this.zzm = new zzfd(ByteBuffer.allocate(4).putInt(-1).array());
        this.zzn = new zzfd(4);
        this.zzj = new zzfd(zzeu.zza);
        this.zzk = new zzfd(4);
        this.zzo = new zzfd();
        this.zzp = new zzfd();
        this.zzq = new zzfd(8);
        this.zzr = new zzfd();
        this.zzs = new zzfd();
        this.zzQ = new int[1];
    }
}
