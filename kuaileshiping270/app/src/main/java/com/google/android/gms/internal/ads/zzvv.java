package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.exoplayer2.audio.Ac3Util;
import com.google.android.exoplayer2.extractor.MpegAudioHeader;
import com.google.android.exoplayer2.extractor.amr.AmrExtractor;
import com.google.android.exoplayer2.extractor.ogg.OpusReader;
import com.google.android.exoplayer2.extractor.p029ts.PsExtractor;
import com.google.android.exoplayer2.source.SilenceMediaSource;
import com.google.android.exoplayer2.text.cea.Cea708Decoder;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.video.spherical.ProjectionDecoder;
import com.tencent.smtt.sdk.TbsListener;

/* loaded from: classes6.dex */
public final class zzvv {
    public static final /* synthetic */ int zza = 0;
    public static final int[] zzb = {1, 2, 3, 6};
    public static final int[] zzc = {OpusReader.SAMPLE_RATE, SilenceMediaSource.SAMPLE_RATE_HZ, ProjectionDecoder.MAX_VERTEX_COUNT};
    public static final int[] zzd = {24000, 22050, AmrExtractor.SAMPLE_RATE_WB};
    public static final int[] zze = {2, 1, 2, 3, 3, 4, 4, 5};
    public static final int[] zzf = {32, 40, 48, 56, 64, 80, 96, 112, 128, 160, PsExtractor.AUDIO_STREAM, 224, 256, 320, 384, 448, 512, MpegAudioHeader.SAMPLES_PER_FRAME_L3_V2, 640};
    public static final int[] zzg = {69, 87, 104, 121, Cea708Decoder.COMMAND_TGW, 174, TbsListener.ErrorCode.EXCEED_DEXOPT_RETRY_NUM, 243, 278, 348, TbsListener.ErrorCode.INFO_TEMP_CORE_EXIST_CONF_ERROR, 487, 557, 696, 835, 975, 1114, 1253, 1393};

    public static int zza(byte[] bArr) {
        if (bArr.length < 6) {
            return -1;
        }
        if (((bArr[5] & 248) >> 3) > 10) {
            int i = ((bArr[3] & 255) | ((bArr[2] & 7) << 8)) + 1;
            return i + i;
        }
        byte b = bArr[4];
        return zze((b & ExifInterface.MARKER_SOF0) >> 6, b & 63);
    }

    public static zzab zzb(zzfd zzfdVar, String str, String str2, @Nullable zzs zzsVar) {
        int i = zzc[(zzfdVar.zzk() & PsExtractor.AUDIO_STREAM) >> 6];
        int zzk = zzfdVar.zzk();
        int i2 = zze[(zzk & 56) >> 3];
        if ((zzk & 4) != 0) {
            i2++;
        }
        zzz zzzVar = new zzz();
        zzzVar.zzH(str);
        zzzVar.zzS(MimeTypes.AUDIO_AC3);
        zzzVar.zzw(i2);
        zzzVar.zzT(i);
        zzzVar.zzB(zzsVar);
        zzzVar.zzK(str2);
        return zzzVar.zzY();
    }

    public static zzab zzc(zzfd zzfdVar, String str, String str2, @Nullable zzs zzsVar) {
        zzfdVar.zzG(2);
        int i = zzc[(zzfdVar.zzk() & PsExtractor.AUDIO_STREAM) >> 6];
        int zzk = zzfdVar.zzk();
        int i2 = zze[(zzk & 14) >> 1];
        if ((zzk & 1) != 0) {
            i2++;
        }
        if (((zzfdVar.zzk() & 30) >> 1) > 0 && (2 & zzfdVar.zzk()) != 0) {
            i2 += 2;
        }
        String str3 = (zzfdVar.zza() <= 0 || (zzfdVar.zzk() & 1) == 0) ? MimeTypes.AUDIO_E_AC3 : MimeTypes.AUDIO_E_AC3_JOC;
        zzz zzzVar = new zzz();
        zzzVar.zzH(str);
        zzzVar.zzS(str3);
        zzzVar.zzw(i2);
        zzzVar.zzT(i);
        zzzVar.zzB(zzsVar);
        zzzVar.zzK(str2);
        return zzzVar.zzY();
    }

    public static zzvu zzd(zzfc zzfcVar) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        String str;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int zzb2 = zzfcVar.zzb();
        zzfcVar.zzj(40);
        int zzc2 = zzfcVar.zzc(5);
        zzfcVar.zzh(zzb2);
        int i12 = -1;
        if (zzc2 > 10) {
            zzfcVar.zzj(16);
            int zzc3 = zzfcVar.zzc(2);
            if (zzc3 == 0) {
                i12 = 0;
            } else if (zzc3 == 1) {
                i12 = 1;
            } else if (zzc3 == 2) {
                i12 = 2;
            }
            zzfcVar.zzj(3);
            int zzc4 = zzfcVar.zzc(11) + 1;
            i2 = zzc4 + zzc4;
            int zzc5 = zzfcVar.zzc(2);
            if (zzc5 == 3) {
                i6 = zzd[zzfcVar.zzc(2)];
                i8 = 3;
                i7 = 6;
            } else {
                i8 = zzfcVar.zzc(2);
                i7 = zzb[i8];
                i6 = zzc[zzc5];
            }
            i = i7 * 256;
            int zzc6 = zzfcVar.zzc(3);
            boolean zzl = zzfcVar.zzl();
            i4 = zze[zzc6] + (zzl ? 1 : 0);
            zzfcVar.zzj(10);
            if (zzfcVar.zzl()) {
                zzfcVar.zzj(8);
            }
            if (zzc6 == 0) {
                zzfcVar.zzj(5);
                if (zzfcVar.zzl()) {
                    zzfcVar.zzj(8);
                }
                i9 = 0;
                zzc6 = 0;
            } else {
                i9 = zzc6;
            }
            if (i12 == 1) {
                if (zzfcVar.zzl()) {
                    zzfcVar.zzj(16);
                }
                i10 = 1;
            } else {
                i10 = i12;
            }
            if (zzfcVar.zzl()) {
                if (i9 > 2) {
                    zzfcVar.zzj(2);
                }
                if ((i9 & 1) != 0 && i9 > 2) {
                    zzfcVar.zzj(6);
                }
                if ((i9 & 4) != 0) {
                    zzfcVar.zzj(6);
                }
                if (zzl && zzfcVar.zzl()) {
                    zzfcVar.zzj(5);
                }
                if (i10 == 0) {
                    if (zzfcVar.zzl()) {
                        zzfcVar.zzj(6);
                    }
                    if (i9 == 0 && zzfcVar.zzl()) {
                        zzfcVar.zzj(6);
                    }
                    if (zzfcVar.zzl()) {
                        zzfcVar.zzj(6);
                    }
                    int zzc7 = zzfcVar.zzc(2);
                    if (zzc7 == 1) {
                        zzfcVar.zzj(5);
                    } else if (zzc7 == 2) {
                        zzfcVar.zzj(12);
                    } else if (zzc7 == 3) {
                        int zzc8 = zzfcVar.zzc(5);
                        if (zzfcVar.zzl()) {
                            zzfcVar.zzj(5);
                            if (zzfcVar.zzl()) {
                                zzfcVar.zzj(4);
                            }
                            if (zzfcVar.zzl()) {
                                zzfcVar.zzj(4);
                            }
                            if (zzfcVar.zzl()) {
                                zzfcVar.zzj(4);
                            }
                            if (zzfcVar.zzl()) {
                                zzfcVar.zzj(4);
                            }
                            if (zzfcVar.zzl()) {
                                zzfcVar.zzj(4);
                            }
                            if (zzfcVar.zzl()) {
                                zzfcVar.zzj(4);
                            }
                            if (zzfcVar.zzl()) {
                                zzfcVar.zzj(4);
                            }
                            if (zzfcVar.zzl()) {
                                if (zzfcVar.zzl()) {
                                    zzfcVar.zzj(4);
                                }
                                if (zzfcVar.zzl()) {
                                    zzfcVar.zzj(4);
                                }
                            }
                        }
                        if (zzfcVar.zzl()) {
                            zzfcVar.zzj(5);
                            if (zzfcVar.zzl()) {
                                zzfcVar.zzj(7);
                                if (zzfcVar.zzl()) {
                                    zzfcVar.zzj(8);
                                    zzfcVar.zzj((zzc8 + 2) * 8);
                                    zzfcVar.zzd();
                                }
                            }
                        }
                        zzfcVar.zzj((zzc8 + 2) * 8);
                        zzfcVar.zzd();
                    }
                    if (i9 < 2) {
                        if (zzfcVar.zzl()) {
                            zzfcVar.zzj(14);
                        }
                        if (zzc6 == 0 && zzfcVar.zzl()) {
                            zzfcVar.zzj(14);
                        }
                    }
                    if (zzfcVar.zzl()) {
                        if (i8 == 0) {
                            zzfcVar.zzj(5);
                            i10 = 0;
                            i8 = 0;
                        } else {
                            for (int i13 = 0; i13 < i7; i13++) {
                                if (zzfcVar.zzl()) {
                                    zzfcVar.zzj(5);
                                }
                            }
                        }
                    }
                    i10 = 0;
                }
            }
            if (zzfcVar.zzl()) {
                zzfcVar.zzj(5);
                if (i9 == 2) {
                    zzfcVar.zzj(4);
                    i9 = 2;
                }
                if (i9 >= 6) {
                    zzfcVar.zzj(2);
                }
                if (zzfcVar.zzl()) {
                    i11 = 8;
                    zzfcVar.zzj(8);
                } else {
                    i11 = 8;
                }
                if (i9 == 0 && zzfcVar.zzl()) {
                    zzfcVar.zzj(i11);
                }
                if (zzc5 < 3) {
                    zzfcVar.zzi();
                }
            }
            if (i10 == 0 && i8 != 3) {
                zzfcVar.zzi();
            }
            if (i10 == 2 && (i8 == 3 || zzfcVar.zzl())) {
                zzfcVar.zzj(6);
            }
            str = (zzfcVar.zzl() && zzfcVar.zzc(6) == 1 && zzfcVar.zzc(8) == 1) ? MimeTypes.AUDIO_E_AC3_JOC : MimeTypes.AUDIO_E_AC3;
            i5 = i12;
            i3 = i6;
        } else {
            zzfcVar.zzj(32);
            int zzc9 = zzfcVar.zzc(2);
            String str2 = zzc9 == 3 ? null : MimeTypes.AUDIO_AC3;
            int zze2 = zze(zzc9, zzfcVar.zzc(6));
            zzfcVar.zzj(8);
            int zzc10 = zzfcVar.zzc(3);
            if (!((zzc10 & 1) == 0 || zzc10 == 1)) {
                zzfcVar.zzj(2);
            }
            if ((zzc10 & 4) != 0) {
                zzfcVar.zzj(2);
            }
            if (zzc10 == 2) {
                zzfcVar.zzj(2);
            }
            int i14 = zzc9 < 3 ? zzc[zzc9] : -1;
            i4 = zze[zzc10] + (zzfcVar.zzl() ? 1 : 0);
            str = str2;
            i2 = zze2;
            i3 = i14;
            i5 = -1;
            i = Ac3Util.AC3_SYNCFRAME_AUDIO_SAMPLE_COUNT;
        }
        return new zzvu(str, i5, i4, i3, i2, i, null);
    }

    public static int zze(int i, int i2) {
        int i3 = i2 / 2;
        if (i < 0 || i >= 3 || i2 < 0 || i3 >= 19) {
            return -1;
        }
        int i4 = zzc[i];
        if (i4 == 44100) {
            int i5 = zzg[i3] + (i2 & 1);
            return i5 + i5;
        }
        int i6 = zzf[i3];
        return i4 == 32000 ? i6 * 6 : i6 * 4;
    }
}
