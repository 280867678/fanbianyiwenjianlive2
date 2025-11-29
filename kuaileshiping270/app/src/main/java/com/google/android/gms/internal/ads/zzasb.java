package com.google.android.gms.internal.ads;

import android.util.SparseArray;
import com.google.android.exoplayer2.C1080C;
import com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor;
import com.google.android.exoplayer2.text.cea.Cea608Decoder;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Locale;
import java.util.UUID;

/* loaded from: classes6.dex */
public final class zzasb implements zzarj {
    public static final zzarl zza = new zzarw();
    public static final byte[] zzb = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, Cea608Decoder.CTRL_ERASE_DISPLAYED_MEMORY, 48, 48, 48, Cea608Decoder.CTRL_RESUME_CAPTION_LOADING, Cea608Decoder.CTRL_CARRIAGE_RETURN, Cea608Decoder.CTRL_CARRIAGE_RETURN, 62, Cea608Decoder.CTRL_RESUME_CAPTION_LOADING, 48, 48, 58, 48, 48, 58, 48, 48, Cea608Decoder.CTRL_ERASE_DISPLAYED_MEMORY, 48, 48, 48, 10};
    public static final byte[] zzc = {Cea608Decoder.CTRL_RESUME_CAPTION_LOADING, Cea608Decoder.CTRL_RESUME_CAPTION_LOADING, Cea608Decoder.CTRL_RESUME_CAPTION_LOADING, Cea608Decoder.CTRL_RESUME_CAPTION_LOADING, Cea608Decoder.CTRL_RESUME_CAPTION_LOADING, Cea608Decoder.CTRL_RESUME_CAPTION_LOADING, Cea608Decoder.CTRL_RESUME_CAPTION_LOADING, Cea608Decoder.CTRL_RESUME_CAPTION_LOADING, Cea608Decoder.CTRL_RESUME_CAPTION_LOADING, Cea608Decoder.CTRL_RESUME_CAPTION_LOADING, Cea608Decoder.CTRL_RESUME_CAPTION_LOADING, Cea608Decoder.CTRL_RESUME_CAPTION_LOADING};
    public static final UUID zzd = new UUID(72057594037932032L, -9223371306706625679L);
    public boolean zzA;
    public long zzB;
    public long zzC;
    public long zzD;
    public zzawp zzE;
    public zzawp zzF;
    public boolean zzG;
    public int zzH;
    public long zzI;
    public long zzJ;
    public int zzK;
    public int zzL;
    public int[] zzM;
    public int zzN;
    public int zzO;
    public int zzP;
    public int zzQ;
    public boolean zzR;
    public boolean zzS;
    public boolean zzT;
    public boolean zzU;
    public byte zzV;
    public int zzW;
    public int zzX;
    public int zzY;
    public boolean zzZ;
    public boolean zzaa;
    public zzark zzab;
    public final zzarv zzac;
    public final zzasd zze;
    public final SparseArray<zzasa> zzf;
    public final boolean zzg;
    public final zzawu zzh;
    public final zzawu zzi;
    public final zzawu zzj;
    public final zzawu zzk;
    public final zzawu zzl;
    public final zzawu zzm;
    public final zzawu zzn;
    public final zzawu zzo;
    public final zzawu zzp;
    public ByteBuffer zzq;
    public long zzr;
    public long zzs;
    public long zzt;
    public long zzu;
    public long zzv;
    public zzasa zzw;
    public boolean zzx;
    public int zzy;
    public long zzz;

    public zzasb() {
        this(0);
    }

    public static final int zzl(int i) {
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
            case 241:
            case MatroskaExtractor.ID_REFERENCE_BLOCK /* 251 */:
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
            case MatroskaExtractor.ID_CODEC_DELAY /* 22186 */:
            case MatroskaExtractor.ID_SEEK_PRE_ROLL /* 22203 */:
            case MatroskaExtractor.ID_AUDIO_BIT_DEPTH /* 25188 */:
            case MatroskaExtractor.ID_DEFAULT_DURATION /* 2352003 */:
            case MatroskaExtractor.ID_TIMECODE_SCALE /* 2807729 */:
                return 2;
            case 134:
            case MatroskaExtractor.ID_DOC_TYPE /* 17026 */:
            case MatroskaExtractor.ID_LANGUAGE /* 2274716 */:
                return 3;
            case 160:
            case 174:
            case MatroskaExtractor.ID_CUE_TRACK_POSITIONS /* 183 */:
            case MatroskaExtractor.ID_CUE_POINT /* 187 */:
            case 224:
            case 225:
            case MatroskaExtractor.ID_CONTENT_ENCRYPTION_AES_SETTINGS /* 18407 */:
            case MatroskaExtractor.ID_SEEK /* 19899 */:
            case MatroskaExtractor.ID_CONTENT_COMPRESSION /* 20532 */:
            case MatroskaExtractor.ID_CONTENT_ENCRYPTION /* 20533 */:
            case MatroskaExtractor.ID_COLOUR /* 21936 */:
            case MatroskaExtractor.ID_MASTERING_METADATA /* 21968 */:
            case MatroskaExtractor.ID_CONTENT_ENCODING /* 25152 */:
            case MatroskaExtractor.ID_CONTENT_ENCODINGS /* 28032 */:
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
                return 5;
            default:
                return 0;
        }
    }

    public static final boolean zzm(int i) {
        return i == 357149030 || i == 524531317 || i == 475249515 || i == 374648427;
    }

    private final long zzn(long j) throws zzapj {
        long j2 = this.zzt;
        if (j2 != C1080C.TIME_UNSET) {
            return zzaxb.zzj(j, j2, 1000L);
        }
        throw new zzapj("Can't scale timecode prior to timecodeScale being set.");
    }

    private final void zzo(zzasa zzasaVar, long j) {
        byte[] bArr;
        int i;
        if (MatroskaExtractor.CODEC_ID_SUBRIP.equals(zzasaVar.zza)) {
            byte[] bArr2 = this.zzn.zza;
            long j2 = this.zzJ;
            if (j2 == C1080C.TIME_UNSET) {
                bArr = zzc;
            } else {
                int i2 = (int) (j2 / 3600000000L);
                long j3 = j2 - (i2 * 3600000000L);
                int i3 = (int) (j3 / 60000000);
                long j4 = j3 - (60000000 * i3);
                bArr = zzaxb.zzq(String.format(Locale.US, MatroskaExtractor.SUBRIP_TIMECODE_FORMAT, Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf((int) (j4 / 1000000)), Integer.valueOf((int) ((j4 - (i * 1000000)) / 1000))));
            }
            System.arraycopy(bArr, 0, bArr2, 19, 12);
            zzars zzarsVar = zzasaVar.zzN;
            zzawu zzawuVar = this.zzn;
            zzarsVar.zzb(zzawuVar, zzawuVar.zzd());
            this.zzY += this.zzn.zzd();
        }
        zzasaVar.zzN.zzc(j, this.zzP, this.zzY, 0, zzasaVar.zzg);
        this.zzZ = true;
        zzp();
    }

    private final void zzp() {
        this.zzQ = 0;
        this.zzY = 0;
        this.zzX = 0;
        this.zzR = false;
        this.zzS = false;
        this.zzU = false;
        this.zzW = 0;
        this.zzV = (byte) 0;
        this.zzT = false;
        this.zzm.zzr();
    }

    public static int[] zzq(int[] iArr, int i) {
        if (iArr == null) {
            return new int[i];
        }
        int length = iArr.length;
        return length >= i ? iArr : new int[Math.max(length + length, i)];
    }

    private final int zzr(zzari zzariVar, zzars zzarsVar, int i) throws IOException, InterruptedException {
        int i2;
        int zza2 = this.zzm.zza();
        if (zza2 > 0) {
            i2 = Math.min(i, zza2);
            zzarsVar.zzb(this.zzm, i2);
        } else {
            i2 = zzarsVar.zzd(zzariVar, i, false);
        }
        this.zzQ += i2;
        this.zzY += i2;
        return i2;
    }

    private final void zzs(zzari zzariVar, int i) throws IOException, InterruptedException {
        if (this.zzj.zzd() < i) {
            if (this.zzj.zzb() < i) {
                zzawu zzawuVar = this.zzj;
                byte[] bArr = zzawuVar.zza;
                int length = bArr.length;
                zzawuVar.zzt(Arrays.copyOf(bArr, Math.max(length + length, i)), this.zzj.zzd());
            }
            zzawu zzawuVar2 = this.zzj;
            zzariVar.zzh(zzawuVar2.zza, zzawuVar2.zzd(), i - this.zzj.zzd(), false);
            this.zzj.zzu(i);
        }
    }

    private final void zzt(zzari zzariVar, zzasa zzasaVar, int i) throws IOException, InterruptedException {
        int i2;
        if (MatroskaExtractor.CODEC_ID_SUBRIP.equals(zzasaVar.zza)) {
            int i3 = i + 32;
            if (this.zzn.zzb() < i3) {
                this.zzn.zza = Arrays.copyOf(zzb, i3 + i);
            }
            zzariVar.zzh(this.zzn.zza, 32, i, false);
            this.zzn.zzv(0);
            this.zzn.zzu(i3);
            return;
        }
        zzars zzarsVar = zzasaVar.zzN;
        if (!this.zzR) {
            if (zzasaVar.zze) {
                this.zzP &= -1073741825;
                int i4 = 128;
                if (!this.zzS) {
                    zzariVar.zzh(this.zzj.zza, 0, 1, false);
                    this.zzQ++;
                    byte b = this.zzj.zza[0];
                    if ((b & 128) != 128) {
                        this.zzV = b;
                        this.zzS = true;
                    } else {
                        throw new zzapj("Extension bit is set in signal byte");
                    }
                }
                byte b2 = this.zzV;
                if ((b2 & 1) == 1) {
                    int i5 = b2 & 2;
                    this.zzP |= 1073741824;
                    if (!this.zzT) {
                        zzariVar.zzh(this.zzo.zza, 0, 8, false);
                        this.zzQ += 8;
                        this.zzT = true;
                        zzawu zzawuVar = this.zzj;
                        byte[] bArr = zzawuVar.zza;
                        if (i5 != 2) {
                            i4 = 0;
                        }
                        bArr[0] = (byte) (i4 | 8);
                        zzawuVar.zzv(0);
                        zzarsVar.zzb(this.zzj, 1);
                        this.zzY++;
                        this.zzo.zzv(0);
                        zzarsVar.zzb(this.zzo, 8);
                        this.zzY += 8;
                    }
                    if (i5 == 2) {
                        if (!this.zzU) {
                            zzariVar.zzh(this.zzj.zza, 0, 1, false);
                            this.zzQ++;
                            this.zzj.zzv(0);
                            this.zzW = this.zzj.zzg();
                            this.zzU = true;
                        }
                        int i6 = this.zzW * 4;
                        this.zzj.zzs(i6);
                        zzariVar.zzh(this.zzj.zza, 0, i6, false);
                        this.zzQ += i6;
                        int i7 = (this.zzW >> 1) + 1;
                        int i8 = (i7 * 6) + 2;
                        ByteBuffer byteBuffer = this.zzq;
                        if (byteBuffer == null || byteBuffer.capacity() < i8) {
                            this.zzq = ByteBuffer.allocate(i8);
                        }
                        this.zzq.position(0);
                        this.zzq.putShort((short) i7);
                        int i9 = 0;
                        int i10 = 0;
                        while (true) {
                            i2 = this.zzW;
                            if (i9 >= i2) {
                                break;
                            }
                            int zzi = this.zzj.zzi();
                            if (i9 % 2 == 0) {
                                this.zzq.putShort((short) (zzi - i10));
                            } else {
                                this.zzq.putInt(zzi - i10);
                            }
                            i9++;
                            i10 = zzi;
                        }
                        int i11 = (i - this.zzQ) - i10;
                        if ((i2 & 1) == 1) {
                            this.zzq.putInt(i11);
                        } else {
                            this.zzq.putShort((short) i11);
                            this.zzq.putInt(0);
                        }
                        this.zzp.zzt(this.zzq.array(), i8);
                        zzarsVar.zzb(this.zzp, i8);
                        this.zzY += i8;
                    }
                }
            } else {
                byte[] bArr2 = zzasaVar.zzf;
                if (bArr2 != null) {
                    this.zzm.zzt(bArr2, bArr2.length);
                }
            }
            this.zzR = true;
        }
        int zzd2 = i + this.zzm.zzd();
        if (!MatroskaExtractor.CODEC_ID_H264.equals(zzasaVar.zza) && !MatroskaExtractor.CODEC_ID_H265.equals(zzasaVar.zza)) {
            while (true) {
                int i12 = this.zzQ;
                if (i12 >= zzd2) {
                    break;
                }
                zzr(zzariVar, zzarsVar, zzd2 - i12);
            }
        } else {
            byte[] bArr3 = this.zzi.zza;
            bArr3[0] = 0;
            bArr3[1] = 0;
            bArr3[2] = 0;
            int i13 = zzasaVar.zzO;
            int i14 = 4 - i13;
            while (this.zzQ < zzd2) {
                int i15 = this.zzX;
                if (i15 == 0) {
                    int min = Math.min(i13, this.zzm.zza());
                    zzariVar.zzh(bArr3, i14 + min, i13 - min, false);
                    if (min > 0) {
                        this.zzm.zzq(bArr3, i14, min);
                    }
                    this.zzQ += i13;
                    this.zzi.zzv(0);
                    this.zzX = this.zzi.zzi();
                    this.zzh.zzv(0);
                    zzarsVar.zzb(this.zzh, 4);
                    this.zzY += 4;
                } else {
                    this.zzX = i15 - zzr(zzariVar, zzarsVar, i15);
                }
            }
        }
        if (MatroskaExtractor.CODEC_ID_VORBIS.equals(zzasaVar.zza)) {
            this.zzk.zzv(0);
            zzarsVar.zzb(this.zzk, 4);
            this.zzY += 4;
        }
    }

    public final void zzb(int i) throws zzapj {
        zzarq zzarqVar;
        zzawp zzawpVar;
        zzawp zzawpVar2;
        int i2;
        int i3 = 0;
        if (i != 160) {
            if (i == 174) {
                String str = this.zzw.zza;
                if (MatroskaExtractor.CODEC_ID_VP8.equals(str) || MatroskaExtractor.CODEC_ID_VP9.equals(str) || MatroskaExtractor.CODEC_ID_MPEG2.equals(str) || MatroskaExtractor.CODEC_ID_MPEG4_SP.equals(str) || MatroskaExtractor.CODEC_ID_MPEG4_ASP.equals(str) || MatroskaExtractor.CODEC_ID_MPEG4_AP.equals(str) || MatroskaExtractor.CODEC_ID_H264.equals(str) || MatroskaExtractor.CODEC_ID_H265.equals(str) || MatroskaExtractor.CODEC_ID_FOURCC.equals(str) || MatroskaExtractor.CODEC_ID_THEORA.equals(str) || MatroskaExtractor.CODEC_ID_OPUS.equals(str) || MatroskaExtractor.CODEC_ID_VORBIS.equals(str) || MatroskaExtractor.CODEC_ID_AAC.equals(str) || MatroskaExtractor.CODEC_ID_MP2.equals(str) || MatroskaExtractor.CODEC_ID_MP3.equals(str) || MatroskaExtractor.CODEC_ID_AC3.equals(str) || MatroskaExtractor.CODEC_ID_E_AC3.equals(str) || MatroskaExtractor.CODEC_ID_TRUEHD.equals(str) || MatroskaExtractor.CODEC_ID_DTS.equals(str) || MatroskaExtractor.CODEC_ID_DTS_EXPRESS.equals(str) || MatroskaExtractor.CODEC_ID_DTS_LOSSLESS.equals(str) || MatroskaExtractor.CODEC_ID_FLAC.equals(str) || MatroskaExtractor.CODEC_ID_ACM.equals(str) || MatroskaExtractor.CODEC_ID_PCM_INT_LIT.equals(str) || MatroskaExtractor.CODEC_ID_SUBRIP.equals(str) || MatroskaExtractor.CODEC_ID_VOBSUB.equals(str) || MatroskaExtractor.CODEC_ID_PGS.equals(str) || MatroskaExtractor.CODEC_ID_DVBSUB.equals(str)) {
                    zzasa zzasaVar = this.zzw;
                    zzasaVar.zzb(this.zzab, zzasaVar.zzb);
                    SparseArray<zzasa> sparseArray = this.zzf;
                    zzasa zzasaVar2 = this.zzw;
                    sparseArray.put(zzasaVar2.zzb, zzasaVar2);
                }
                this.zzw = null;
            } else if (i == 19899) {
                int i4 = this.zzy;
                if (i4 != -1) {
                    long j = this.zzz;
                    if (j != -1) {
                        if (i4 == 475249515) {
                            this.zzB = j;
                            return;
                        }
                        return;
                    }
                }
                throw new zzapj("Mandatory element SeekID or SeekPosition not found");
            } else if (i == 25152) {
                zzasa zzasaVar3 = this.zzw;
                if (!zzasaVar3.zze) {
                    return;
                }
                if (zzasaVar3.zzg != null) {
                    zzasaVar3.zzi = new zzarf(new zzare(zzaor.zzb, MimeTypes.VIDEO_WEBM, this.zzw.zzg.zzb, false));
                    return;
                }
                throw new zzapj("Encrypted Track found but ContentEncKeyID was not found");
            } else if (i == 28032) {
                zzasa zzasaVar4 = this.zzw;
                if (zzasaVar4.zze && zzasaVar4.zzf != null) {
                    throw new zzapj("Combining encryption and compression is not supported");
                }
            } else if (i == 357149030) {
                if (this.zzt == C1080C.TIME_UNSET) {
                    this.zzt = 1000000L;
                }
                long j2 = this.zzu;
                if (j2 != C1080C.TIME_UNSET) {
                    this.zzv = zzn(j2);
                }
            } else if (i != 374648427) {
                if (i == 475249515 && !this.zzx) {
                    zzark zzarkVar = this.zzab;
                    if (this.zzs == -1 || this.zzv == C1080C.TIME_UNSET || (zzawpVar = this.zzE) == null || zzawpVar.zza() == 0 || (zzawpVar2 = this.zzF) == null || zzawpVar2.zza() != this.zzE.zza()) {
                        this.zzE = null;
                        this.zzF = null;
                        zzarqVar = new zzarp(this.zzv);
                    } else {
                        int zza2 = this.zzE.zza();
                        int[] iArr = new int[zza2];
                        long[] jArr = new long[zza2];
                        long[] jArr2 = new long[zza2];
                        long[] jArr3 = new long[zza2];
                        for (int i5 = 0; i5 < zza2; i5++) {
                            jArr3[i5] = this.zzE.zzb(i5);
                            jArr[i5] = this.zzs + this.zzF.zzb(i5);
                        }
                        while (true) {
                            i2 = zza2 - 1;
                            if (i3 >= i2) {
                                break;
                            }
                            int i6 = i3 + 1;
                            iArr[i3] = (int) (jArr[i6] - jArr[i3]);
                            jArr2[i3] = jArr3[i6] - jArr3[i3];
                            i3 = i6;
                        }
                        iArr[i2] = (int) ((this.zzs + this.zzr) - jArr[i2]);
                        jArr2[i2] = this.zzv - jArr3[i2];
                        this.zzE = null;
                        this.zzF = null;
                        zzarqVar = new zzarh(iArr, jArr, jArr2, jArr3);
                    }
                    zzarkVar.zzc(zzarqVar);
                    this.zzx = true;
                }
            } else if (this.zzf.size() != 0) {
                this.zzab.zzb();
            } else {
                throw new zzapj("No valid tracks were found");
            }
        } else if (this.zzH == 2) {
            if (!this.zzaa) {
                this.zzP |= 1;
            }
            zzo(this.zzf.get(this.zzN), this.zzI);
            this.zzH = 0;
        }
    }

    public final void zzc(int i, double d) {
        if (i == 181) {
            this.zzw.zzI = (int) d;
        } else if (i != 17545) {
            switch (i) {
                case MatroskaExtractor.ID_PRIMARY_R_CHROMATICITY_X /* 21969 */:
                    this.zzw.zzw = (float) d;
                    return;
                case MatroskaExtractor.ID_PRIMARY_R_CHROMATICITY_Y /* 21970 */:
                    this.zzw.zzx = (float) d;
                    return;
                case MatroskaExtractor.ID_PRIMARY_G_CHROMATICITY_X /* 21971 */:
                    this.zzw.zzy = (float) d;
                    return;
                case MatroskaExtractor.ID_PRIMARY_G_CHROMATICITY_Y /* 21972 */:
                    this.zzw.zzz = (float) d;
                    return;
                case MatroskaExtractor.ID_PRIMARY_B_CHROMATICITY_X /* 21973 */:
                    this.zzw.zzA = (float) d;
                    return;
                case MatroskaExtractor.ID_PRIMARY_B_CHROMATICITY_Y /* 21974 */:
                    this.zzw.zzB = (float) d;
                    return;
                case MatroskaExtractor.ID_WHITE_POINT_CHROMATICITY_X /* 21975 */:
                    this.zzw.zzC = (float) d;
                    return;
                case MatroskaExtractor.ID_WHITE_POINT_CHROMATICITY_Y /* 21976 */:
                    this.zzw.zzD = (float) d;
                    return;
                case MatroskaExtractor.ID_LUMNINANCE_MAX /* 21977 */:
                    this.zzw.zzE = (float) d;
                    return;
                case MatroskaExtractor.ID_LUMNINANCE_MIN /* 21978 */:
                    this.zzw.zzF = (float) d;
                    return;
                default:
                    return;
            }
        } else {
            this.zzu = (long) d;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzarj
    public final void zzd(zzark zzarkVar) {
        this.zzab = zzarkVar;
    }

    @Override // com.google.android.gms.internal.ads.zzarj
    public final void zze(long j, long j2) {
        this.zzD = C1080C.TIME_UNSET;
        this.zzH = 0;
        this.zzac.zza();
        this.zze.zzd();
        zzp();
    }

    @Override // com.google.android.gms.internal.ads.zzarj
    public final int zzf(zzari zzariVar, zzaro zzaroVar) throws IOException, InterruptedException {
        this.zzZ = false;
        while (!this.zzZ) {
            if (!this.zzac.zzc(zzariVar)) {
                return -1;
            }
            long zzd2 = zzariVar.zzd();
            if (this.zzA) {
                this.zzC = zzd2;
                zzaroVar.zza = this.zzB;
                this.zzA = false;
                return 1;
            } else if (this.zzx) {
                long j = this.zzC;
                if (j != -1) {
                    zzaroVar.zza = j;
                    this.zzC = -1L;
                    return 1;
                }
            }
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzarj
    public final boolean zzg(zzari zzariVar) throws IOException, InterruptedException {
        return new zzasc().zza(zzariVar);
    }

    public final void zzh(int i, long j) throws zzapj {
        if (i != 20529) {
            if (i != 20530) {
                boolean z = false;
                switch (i) {
                    case 131:
                        this.zzw.zzc = (int) j;
                        return;
                    case 136:
                        zzasa zzasaVar = this.zzw;
                        if (j == 1) {
                            z = true;
                        }
                        zzasaVar.zzL = z;
                        return;
                    case 155:
                        this.zzJ = zzn(j);
                        return;
                    case 159:
                        this.zzw.zzG = (int) j;
                        return;
                    case 176:
                        this.zzw.zzj = (int) j;
                        return;
                    case 179:
                        this.zzE.zzc(zzn(j));
                        return;
                    case MatroskaExtractor.ID_PIXEL_HEIGHT /* 186 */:
                        this.zzw.zzk = (int) j;
                        return;
                    case 215:
                        this.zzw.zzb = (int) j;
                        return;
                    case 231:
                        this.zzD = zzn(j);
                        return;
                    case 241:
                        if (!this.zzG) {
                            this.zzF.zzc(j);
                            this.zzG = true;
                            return;
                        }
                        return;
                    case MatroskaExtractor.ID_REFERENCE_BLOCK /* 251 */:
                        this.zzaa = true;
                        return;
                    case MatroskaExtractor.ID_CONTENT_COMPRESSION_ALGORITHM /* 16980 */:
                        if (j != 3) {
                            StringBuilder sb = new StringBuilder(50);
                            sb.append("ContentCompAlgo ");
                            sb.append(j);
                            sb.append(" not supported");
                            throw new zzapj(sb.toString());
                        }
                        return;
                    case MatroskaExtractor.ID_DOC_TYPE_READ_VERSION /* 17029 */:
                        if (j < 1 || j > 2) {
                            StringBuilder sb2 = new StringBuilder(53);
                            sb2.append("DocTypeReadVersion ");
                            sb2.append(j);
                            sb2.append(" not supported");
                            throw new zzapj(sb2.toString());
                        }
                        return;
                    case MatroskaExtractor.ID_EBML_READ_VERSION /* 17143 */:
                        if (j != 1) {
                            StringBuilder sb3 = new StringBuilder(50);
                            sb3.append("EBMLReadVersion ");
                            sb3.append(j);
                            sb3.append(" not supported");
                            throw new zzapj(sb3.toString());
                        }
                        return;
                    case MatroskaExtractor.ID_CONTENT_ENCRYPTION_ALGORITHM /* 18401 */:
                        if (j != 5) {
                            StringBuilder sb4 = new StringBuilder(49);
                            sb4.append("ContentEncAlgo ");
                            sb4.append(j);
                            sb4.append(" not supported");
                            throw new zzapj(sb4.toString());
                        }
                        return;
                    case MatroskaExtractor.ID_CONTENT_ENCRYPTION_AES_SETTINGS_CIPHER_MODE /* 18408 */:
                        if (j != 1) {
                            StringBuilder sb5 = new StringBuilder(56);
                            sb5.append("AESSettingsCipherMode ");
                            sb5.append(j);
                            sb5.append(" not supported");
                            throw new zzapj(sb5.toString());
                        }
                        return;
                    case MatroskaExtractor.ID_SEEK_POSITION /* 21420 */:
                        this.zzz = j + this.zzs;
                        return;
                    case MatroskaExtractor.ID_STEREO_MODE /* 21432 */:
                        int i2 = (int) j;
                        if (i2 == 0) {
                            this.zzw.zzp = 0;
                            return;
                        } else if (i2 == 1) {
                            this.zzw.zzp = 2;
                            return;
                        } else if (i2 == 3) {
                            this.zzw.zzp = 1;
                            return;
                        } else if (i2 == 15) {
                            this.zzw.zzp = 3;
                            return;
                        } else {
                            return;
                        }
                    case MatroskaExtractor.ID_DISPLAY_WIDTH /* 21680 */:
                        this.zzw.zzl = (int) j;
                        return;
                    case MatroskaExtractor.ID_DISPLAY_UNIT /* 21682 */:
                        this.zzw.zzn = (int) j;
                        return;
                    case MatroskaExtractor.ID_DISPLAY_HEIGHT /* 21690 */:
                        this.zzw.zzm = (int) j;
                        return;
                    case MatroskaExtractor.ID_FLAG_FORCED /* 21930 */:
                        zzasa zzasaVar2 = this.zzw;
                        if (j == 1) {
                            z = true;
                        }
                        zzasaVar2.zzM = z;
                        return;
                    case MatroskaExtractor.ID_CODEC_DELAY /* 22186 */:
                        this.zzw.zzJ = j;
                        return;
                    case MatroskaExtractor.ID_SEEK_PRE_ROLL /* 22203 */:
                        this.zzw.zzK = j;
                        return;
                    case MatroskaExtractor.ID_AUDIO_BIT_DEPTH /* 25188 */:
                        this.zzw.zzH = (int) j;
                        return;
                    case MatroskaExtractor.ID_DEFAULT_DURATION /* 2352003 */:
                        this.zzw.zzd = (int) j;
                        return;
                    case MatroskaExtractor.ID_TIMECODE_SCALE /* 2807729 */:
                        this.zzt = j;
                        return;
                    default:
                        switch (i) {
                            case MatroskaExtractor.ID_COLOUR_RANGE /* 21945 */:
                                int i3 = (int) j;
                                if (i3 == 1) {
                                    this.zzw.zzt = 2;
                                    return;
                                } else if (i3 == 2) {
                                    this.zzw.zzt = 1;
                                    return;
                                } else {
                                    return;
                                }
                            case MatroskaExtractor.ID_COLOUR_TRANSFER /* 21946 */:
                                int i4 = (int) j;
                                if (i4 != 1) {
                                    if (i4 == 16) {
                                        this.zzw.zzs = 6;
                                        return;
                                    } else if (i4 == 18) {
                                        this.zzw.zzs = 7;
                                        return;
                                    } else if (!(i4 == 6 || i4 == 7)) {
                                        return;
                                    }
                                }
                                this.zzw.zzs = 3;
                                return;
                            case MatroskaExtractor.ID_COLOUR_PRIMARIES /* 21947 */:
                                zzasa zzasaVar3 = this.zzw;
                                zzasaVar3.zzq = true;
                                int i5 = (int) j;
                                if (i5 == 1) {
                                    zzasaVar3.zzr = 1;
                                    return;
                                } else if (i5 == 9) {
                                    zzasaVar3.zzr = 6;
                                    return;
                                } else if (i5 == 4 || i5 == 5 || i5 == 6 || i5 == 7) {
                                    zzasaVar3.zzr = 2;
                                    return;
                                } else {
                                    return;
                                }
                            case MatroskaExtractor.ID_MAX_CLL /* 21948 */:
                                this.zzw.zzu = (int) j;
                                return;
                            case MatroskaExtractor.ID_MAX_FALL /* 21949 */:
                                this.zzw.zzv = (int) j;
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
                throw new zzapj(sb6.toString());
            }
        } else if (j != 0) {
            StringBuilder sb7 = new StringBuilder(55);
            sb7.append("ContentEncodingOrder ");
            sb7.append(j);
            sb7.append(" not supported");
            throw new zzapj(sb7.toString());
        }
    }

    public final void zzi(int i, long j, long j2) throws zzapj {
        if (i == 160) {
            this.zzaa = false;
        } else if (i == 174) {
            this.zzw = new zzasa(null);
        } else if (i == 187) {
            this.zzG = false;
        } else if (i == 19899) {
            this.zzy = -1;
            this.zzz = -1L;
        } else if (i == 20533) {
            this.zzw.zze = true;
        } else if (i == 21968) {
            this.zzw.zzq = true;
        } else if (i == 408125543) {
            long j3 = this.zzs;
            if (j3 == -1 || j3 == j) {
                this.zzs = j;
                this.zzr = j2;
                return;
            }
            throw new zzapj("Multiple Segment elements not supported");
        } else if (i == 475249515) {
            this.zzE = new zzawp(32);
            this.zzF = new zzawp(32);
        } else if (i != 524531317 || this.zzx) {
        } else {
            if (!this.zzg || this.zzB == -1) {
                this.zzab.zzc(new zzarp(this.zzv));
                this.zzx = true;
                return;
            }
            this.zzA = true;
        }
    }

    public final void zzj(int i, String str) throws zzapj {
        if (i == 134) {
            this.zzw.zza = str;
        } else if (i != 17026) {
            if (i == 2274716) {
                zzasa.zza(this.zzw, str);
            }
        } else if (!MatroskaExtractor.DOC_TYPE_WEBM.equals(str) && !MatroskaExtractor.DOC_TYPE_MATROSKA.equals(str)) {
            StringBuilder sb = new StringBuilder(str.length() + 22);
            sb.append("DocType ");
            sb.append(str);
            sb.append(" not supported");
            throw new zzapj(sb.toString());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:80:0x01ed, code lost:
        throw new com.google.android.gms.internal.ads.zzapj("EBML lacing sample size out of range.");
     */
    /* JADX WARN: Removed duplicated region for block: B:96:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x023e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zzk(int r19, int r20, com.google.android.gms.internal.ads.zzari r21) throws java.io.IOException, java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 650
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzasb.zzk(int, int, com.google.android.gms.internal.ads.zzari):void");
    }

    public zzasb(int i) {
        zzarv zzarvVar = new zzarv();
        this.zzs = -1L;
        this.zzt = C1080C.TIME_UNSET;
        this.zzu = C1080C.TIME_UNSET;
        this.zzv = C1080C.TIME_UNSET;
        this.zzB = -1L;
        this.zzC = -1L;
        this.zzD = C1080C.TIME_UNSET;
        this.zzac = zzarvVar;
        zzarvVar.zzb(new zzary(this, null));
        this.zzg = true;
        this.zze = new zzasd();
        this.zzf = new SparseArray<>();
        this.zzj = new zzawu(4);
        this.zzk = new zzawu(ByteBuffer.allocate(4).putInt(-1).array());
        this.zzl = new zzawu(4);
        this.zzh = new zzawu(zzaws.zza);
        this.zzi = new zzawu(4);
        this.zzm = new zzawu();
        this.zzn = new zzawu();
        this.zzo = new zzawu(8);
        this.zzp = new zzawu();
    }
}
