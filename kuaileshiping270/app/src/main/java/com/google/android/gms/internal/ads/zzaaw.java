package com.google.android.gms.internal.ads;

import android.util.Pair;
import com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* loaded from: classes6.dex */
public final class zzaaw {
    public byte[] zzM;
    public zzaax zzS;
    public boolean zzT;
    public zzxt zzV;
    public int zzW;
    public int zzX;
    public String zza;
    public String zzb;
    public int zzc;
    public int zzd;
    public int zze;
    public int zzf;
    public boolean zzg;
    public byte[] zzh;
    public zzxs zzi;
    public byte[] zzj;
    public zzs zzk;
    public int zzl = -1;
    public int zzm = -1;
    public int zzn = -1;
    public int zzo = -1;
    public int zzp = 0;
    public int zzq = -1;
    public float zzr = 0.0f;
    public float zzs = 0.0f;
    public float zzt = 0.0f;
    public byte[] zzu = null;
    public int zzv = -1;
    public boolean zzw = false;
    public int zzx = -1;
    public int zzy = -1;
    public int zzz = -1;
    public int zzA = 1000;
    public int zzB = 200;
    public float zzC = -1.0f;
    public float zzD = -1.0f;
    public float zzE = -1.0f;
    public float zzF = -1.0f;
    public float zzG = -1.0f;
    public float zzH = -1.0f;
    public float zzI = -1.0f;
    public float zzJ = -1.0f;
    public float zzK = -1.0f;
    public float zzL = -1.0f;
    public int zzN = 1;
    public int zzO = -1;
    public int zzP = 8000;
    public long zzQ = 0;
    public long zzR = 0;
    public boolean zzU = true;
    public String zzY = "eng";

    public zzaaw() {
    }

    public /* synthetic */ zzaaw(zzaav zzaavVar) {
    }

    public static /* synthetic */ void zzd(zzaaw zzaawVar) {
        if (zzaawVar.zzV == null) {
            throw null;
        }
    }

    public static Pair<String, List<byte[]>> zzf(zzfd zzfdVar) throws zzbj {
        try {
            zzfdVar.zzG(16);
            long zzq = zzfdVar.zzq();
            if (zzq == 1482049860) {
                return new Pair<>(MimeTypes.VIDEO_DIVX, null);
            }
            if (zzq == 859189832) {
                return new Pair<>(MimeTypes.VIDEO_H263, null);
            }
            if (zzq != 826496599) {
                return new Pair<>(MimeTypes.VIDEO_UNKNOWN, null);
            }
            int zzc = zzfdVar.zzc() + 20;
            byte[] zzH = zzfdVar.zzH();
            while (true) {
                int length = zzH.length;
                if (zzc >= length - 4) {
                    throw zzbj.zza("Failed to find FourCC VC1 initialization data", null);
                } else if (zzH[zzc] == 0 && zzH[zzc + 1] == 0 && zzH[zzc + 2] == 1 && zzH[zzc + 3] == 15) {
                    return new Pair<>(MimeTypes.VIDEO_VC1, Collections.singletonList(Arrays.copyOfRange(zzH, zzc, length)));
                } else {
                    zzc++;
                }
            }
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw zzbj.zza("Error parsing FourCC private data", null);
        }
    }

    public static List<byte[]> zzg(byte[] bArr) throws zzbj {
        int i;
        int i2;
        try {
            if (bArr[0] == 2) {
                int i3 = 1;
                int i4 = 0;
                while (true) {
                    i = bArr[i3] & 255;
                    if (i != 255) {
                        break;
                    }
                    i4 += 255;
                    i3++;
                }
                int i5 = i3 + 1;
                int i6 = i4 + i;
                int i7 = 0;
                while (true) {
                    i2 = bArr[i5] & 255;
                    if (i2 != 255) {
                        break;
                    }
                    i7 += 255;
                    i5++;
                }
                int i8 = i5 + 1;
                int i9 = i7 + i2;
                if (bArr[i8] == 1) {
                    byte[] bArr2 = new byte[i6];
                    System.arraycopy(bArr, i8, bArr2, 0, i6);
                    int i10 = i8 + i6;
                    if (bArr[i10] == 3) {
                        int i11 = i10 + i9;
                        if (bArr[i11] == 5) {
                            int length = bArr.length - i11;
                            byte[] bArr3 = new byte[length];
                            System.arraycopy(bArr, i11, bArr3, 0, length);
                            ArrayList arrayList = new ArrayList(2);
                            arrayList.add(bArr2);
                            arrayList.add(bArr3);
                            return arrayList;
                        }
                        throw zzbj.zza("Error parsing vorbis codec private", null);
                    }
                    throw zzbj.zza("Error parsing vorbis codec private", null);
                }
                throw zzbj.zza("Error parsing vorbis codec private", null);
            }
            throw zzbj.zza("Error parsing vorbis codec private", null);
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw zzbj.zza("Error parsing vorbis codec private", null);
        }
    }

    public static boolean zzh(zzfd zzfdVar) throws zzbj {
        try {
            int zzi = zzfdVar.zzi();
            if (zzi == 1) {
                return true;
            }
            if (zzi == 65534) {
                zzfdVar.zzF(24);
                if (zzfdVar.zzr() == zzaay.zzf().getMostSignificantBits()) {
                    if (zzfdVar.zzr() == zzaay.zzf().getLeastSignificantBits()) {
                        return true;
                    }
                }
            }
            return false;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw zzbj.zza("Error parsing MS/ACM codec private", null);
        }
    }

    @EnsuresNonNull({"codecPrivate"})
    private final byte[] zzi(String str) throws zzbj {
        byte[] bArr = this.zzj;
        if (bArr != null) {
            return bArr;
        }
        String valueOf = String.valueOf(str);
        throw zzbj.zza(valueOf.length() != 0 ? "Missing CodecPrivate for codec ".concat(valueOf) : new String("Missing CodecPrivate for codec "), null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @EnsuresNonNull({"this.output"})
    @RequiresNonNull({"codecId"})
    public final void zze(zzws zzwsVar, int i) throws zzbj {
        char c;
        int i2;
        String str;
        List<byte[]> list;
        int i3;
        zzm zzmVar;
        byte[] bArr;
        int i4;
        zzwm zza;
        List<byte[]> list2;
        String str2;
        int zzl;
        String str3 = this.zzb;
        int i5 = 1;
        int i6 = 0;
        int i7 = 3;
        switch (str3.hashCode()) {
            case -2095576542:
                if (str3.equals(MatroskaExtractor.CODEC_ID_MPEG4_AP)) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case -2095575984:
                if (str3.equals(MatroskaExtractor.CODEC_ID_MPEG4_SP)) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case -1985379776:
                if (str3.equals(MatroskaExtractor.CODEC_ID_ACM)) {
                    c = 23;
                    break;
                }
                c = 65535;
                break;
            case -1784763192:
                if (str3.equals(MatroskaExtractor.CODEC_ID_TRUEHD)) {
                    c = 18;
                    break;
                }
                c = 65535;
                break;
            case -1730367663:
                if (str3.equals(MatroskaExtractor.CODEC_ID_VORBIS)) {
                    c = 11;
                    break;
                }
                c = 65535;
                break;
            case -1482641358:
                if (str3.equals(MatroskaExtractor.CODEC_ID_MP2)) {
                    c = 14;
                    break;
                }
                c = 65535;
                break;
            case -1482641357:
                if (str3.equals(MatroskaExtractor.CODEC_ID_MP3)) {
                    c = 15;
                    break;
                }
                c = 65535;
                break;
            case -1373388978:
                if (str3.equals(MatroskaExtractor.CODEC_ID_FOURCC)) {
                    c = '\t';
                    break;
                }
                c = 65535;
                break;
            case -933872740:
                if (str3.equals(MatroskaExtractor.CODEC_ID_DVBSUB)) {
                    c = 31;
                    break;
                }
                c = 65535;
                break;
            case -538363189:
                if (str3.equals(MatroskaExtractor.CODEC_ID_MPEG4_ASP)) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case -538363109:
                if (str3.equals(MatroskaExtractor.CODEC_ID_H264)) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case -425012669:
                if (str3.equals(MatroskaExtractor.CODEC_ID_VOBSUB)) {
                    c = 29;
                    break;
                }
                c = 65535;
                break;
            case -356037306:
                if (str3.equals(MatroskaExtractor.CODEC_ID_DTS_LOSSLESS)) {
                    c = 21;
                    break;
                }
                c = 65535;
                break;
            case 62923557:
                if (str3.equals(MatroskaExtractor.CODEC_ID_AAC)) {
                    c = '\r';
                    break;
                }
                c = 65535;
                break;
            case 62923603:
                if (str3.equals(MatroskaExtractor.CODEC_ID_AC3)) {
                    c = 16;
                    break;
                }
                c = 65535;
                break;
            case 62927045:
                if (str3.equals(MatroskaExtractor.CODEC_ID_DTS)) {
                    c = 19;
                    break;
                }
                c = 65535;
                break;
            case 82318131:
                if (str3.equals(MatroskaExtractor.CODEC_ID_AV1)) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 82338133:
                if (str3.equals(MatroskaExtractor.CODEC_ID_VP8)) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 82338134:
                if (str3.equals(MatroskaExtractor.CODEC_ID_VP9)) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 99146302:
                if (str3.equals(MatroskaExtractor.CODEC_ID_PGS)) {
                    c = 30;
                    break;
                }
                c = 65535;
                break;
            case 444813526:
                if (str3.equals(MatroskaExtractor.CODEC_ID_THEORA)) {
                    c = '\n';
                    break;
                }
                c = 65535;
                break;
            case 542569478:
                if (str3.equals(MatroskaExtractor.CODEC_ID_DTS_EXPRESS)) {
                    c = 20;
                    break;
                }
                c = 65535;
                break;
            case 635596514:
                if (str3.equals("A_PCM/FLOAT/IEEE")) {
                    c = 26;
                    break;
                }
                c = 65535;
                break;
            case 725948237:
                if (str3.equals("A_PCM/INT/BIG")) {
                    c = 25;
                    break;
                }
                c = 65535;
                break;
            case 725957860:
                if (str3.equals(MatroskaExtractor.CODEC_ID_PCM_INT_LIT)) {
                    c = 24;
                    break;
                }
                c = 65535;
                break;
            case 738597099:
                if (str3.equals(MatroskaExtractor.CODEC_ID_ASS)) {
                    c = 28;
                    break;
                }
                c = 65535;
                break;
            case 855502857:
                if (str3.equals(MatroskaExtractor.CODEC_ID_H265)) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case 1422270023:
                if (str3.equals(MatroskaExtractor.CODEC_ID_SUBRIP)) {
                    c = 27;
                    break;
                }
                c = 65535;
                break;
            case 1809237540:
                if (str3.equals(MatroskaExtractor.CODEC_ID_MPEG2)) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 1950749482:
                if (str3.equals(MatroskaExtractor.CODEC_ID_E_AC3)) {
                    c = 17;
                    break;
                }
                c = 65535;
                break;
            case 1950789798:
                if (str3.equals(MatroskaExtractor.CODEC_ID_FLAC)) {
                    c = 22;
                    break;
                }
                c = 65535;
                break;
            case 1951062397:
                if (str3.equals(MatroskaExtractor.CODEC_ID_OPUS)) {
                    c = '\f';
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        String str4 = MimeTypes.AUDIO_RAW;
        str4 = MimeTypes.AUDIO_UNKNOWN;
        switch (c) {
            case 0:
                str4 = MimeTypes.VIDEO_VP8;
                list = null;
                str = null;
                i2 = -1;
                i7 = -1;
                break;
            case 1:
                str4 = MimeTypes.VIDEO_VP9;
                list = null;
                str = null;
                i2 = -1;
                i7 = -1;
                break;
            case 2:
                str4 = MimeTypes.VIDEO_AV1;
                list = null;
                str = null;
                i2 = -1;
                i7 = -1;
                break;
            case 3:
                str4 = MimeTypes.VIDEO_MPEG2;
                list = null;
                str = null;
                i2 = -1;
                i7 = -1;
                break;
            case 4:
            case 5:
            case 6:
                byte[] bArr2 = this.zzj;
                list = bArr2 == null ? null : Collections.singletonList(bArr2);
                str4 = MimeTypes.VIDEO_MP4V;
                str = null;
                i2 = -1;
                i7 = -1;
                break;
            case 7:
                zzvz zza2 = zzvz.zza(new zzfd(zzi(str3)));
                list2 = zza2.zza;
                this.zzW = zza2.zzb;
                str2 = zza2.zzf;
                str4 = MimeTypes.VIDEO_H264;
                i2 = -1;
                i7 = -1;
                list = list2;
                str = str2;
                break;
            case '\b':
                zzxg zza3 = zzxg.zza(new zzfd(zzi(str3)));
                list2 = zza3.zza;
                this.zzW = zza3.zzb;
                str2 = zza3.zzd;
                str4 = MimeTypes.VIDEO_H265;
                i2 = -1;
                i7 = -1;
                list = list2;
                str = str2;
                break;
            case '\t':
                Pair<String, List<byte[]>> zzf = zzf(new zzfd(zzi(str3)));
                str4 = (String) zzf.first;
                list = (List) zzf.second;
                str = null;
                i2 = -1;
                i7 = -1;
                break;
            case '\n':
                str4 = MimeTypes.VIDEO_UNKNOWN;
                list = null;
                str = null;
                i2 = -1;
                i7 = -1;
                break;
            case 11:
                list = zzg(zzi(str3));
                str4 = MimeTypes.AUDIO_VORBIS;
                str = null;
                i2 = 8192;
                i7 = -1;
                break;
            case '\f':
                list = new ArrayList<>(3);
                list.add(zzi(this.zzb));
                list.add(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(this.zzQ).array());
                list.add(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(this.zzR).array());
                str4 = MimeTypes.AUDIO_OPUS;
                str = null;
                i2 = MatroskaExtractor.OPUS_MAX_INPUT_SIZE;
                i7 = -1;
                break;
            case '\r':
                list = Collections.singletonList(zzi(str3));
                zzvr zza4 = zzvs.zza(this.zzj);
                this.zzP = zza4.zza;
                this.zzN = zza4.zzb;
                str = zza4.zzc;
                str4 = MimeTypes.AUDIO_AAC;
                i2 = -1;
                i7 = -1;
                break;
            case 14:
                str4 = MimeTypes.AUDIO_MPEG_L2;
                list = null;
                str = null;
                i2 = 4096;
                i7 = -1;
                break;
            case 15:
                str4 = MimeTypes.AUDIO_MPEG;
                list = null;
                str = null;
                i2 = 4096;
                i7 = -1;
                break;
            case 16:
                str4 = MimeTypes.AUDIO_AC3;
                list = null;
                str = null;
                i2 = -1;
                i7 = -1;
                break;
            case 17:
                str4 = MimeTypes.AUDIO_E_AC3;
                list = null;
                str = null;
                i2 = -1;
                i7 = -1;
                break;
            case 18:
                this.zzS = new zzaax();
                str4 = MimeTypes.AUDIO_TRUEHD;
                list = null;
                str = null;
                i2 = -1;
                i7 = -1;
                break;
            case 19:
            case 20:
                str4 = MimeTypes.AUDIO_DTS;
                list = null;
                str = null;
                i2 = -1;
                i7 = -1;
                break;
            case 21:
                str4 = MimeTypes.AUDIO_DTS_HD;
                list = null;
                str = null;
                i2 = -1;
                i7 = -1;
                break;
            case 22:
                list = Collections.singletonList(zzi(str3));
                str4 = MimeTypes.AUDIO_FLAC;
                str = null;
                i2 = -1;
                i7 = -1;
                break;
            case 23:
                if (zzh(new zzfd(zzi(str3)))) {
                    zzl = zzfn.zzl(this.zzO);
                    if (zzl == 0) {
                        int i8 = this.zzO;
                        StringBuilder sb = new StringBuilder(75);
                        sb.append("Unsupported PCM bit depth: ");
                        sb.append(i8);
                        sb.append(". Setting mimeType to audio/x-unknown");
                        sb.toString();
                    }
                    i7 = zzl;
                    list = null;
                    str = null;
                    i2 = -1;
                    break;
                }
                list = null;
                str = null;
                i2 = -1;
                i7 = -1;
                break;
            case 24:
                zzl = zzfn.zzl(this.zzO);
                if (zzl == 0) {
                    int i9 = this.zzO;
                    StringBuilder sb2 = new StringBuilder(89);
                    sb2.append("Unsupported little endian PCM bit depth: ");
                    sb2.append(i9);
                    sb2.append(". Setting mimeType to audio/x-unknown");
                    sb2.toString();
                    list = null;
                    str = null;
                    i2 = -1;
                    i7 = -1;
                    break;
                }
                i7 = zzl;
                list = null;
                str = null;
                i2 = -1;
                break;
            case 25:
                int i10 = this.zzO;
                if (i10 != 8) {
                    if (i10 != 16) {
                        StringBuilder sb3 = new StringBuilder(86);
                        sb3.append("Unsupported big endian PCM bit depth: ");
                        sb3.append(i10);
                        sb3.append(". Setting mimeType to audio/x-unknown");
                        sb3.toString();
                        list = null;
                        str = null;
                        i2 = -1;
                        i7 = -1;
                        break;
                    } else {
                        list = null;
                        str = null;
                        i2 = -1;
                        i7 = 268435456;
                        break;
                    }
                }
                list = null;
                str = null;
                i2 = -1;
                break;
            case 26:
                int i11 = this.zzO;
                if (i11 != 32) {
                    StringBuilder sb4 = new StringBuilder(90);
                    sb4.append("Unsupported floating point PCM bit depth: ");
                    sb4.append(i11);
                    sb4.append(". Setting mimeType to audio/x-unknown");
                    sb4.toString();
                    list = null;
                    str = null;
                    i2 = -1;
                    i7 = -1;
                    break;
                } else {
                    list = null;
                    str = null;
                    i2 = -1;
                    i7 = 4;
                    break;
                }
            case 27:
                str4 = MimeTypes.APPLICATION_SUBRIP;
                list = null;
                str = null;
                i2 = -1;
                i7 = -1;
                break;
            case 28:
                list = zzfss.zzq(zzaay.zzm(), zzi(this.zzb));
                str4 = MimeTypes.TEXT_SSA;
                str = null;
                i2 = -1;
                i7 = -1;
                break;
            case 29:
                list = zzfss.zzp(zzi(str3));
                str4 = MimeTypes.APPLICATION_VOBSUB;
                str = null;
                i2 = -1;
                i7 = -1;
                break;
            case 30:
                str4 = MimeTypes.APPLICATION_PGS;
                list = null;
                str = null;
                i2 = -1;
                i7 = -1;
                break;
            case 31:
                byte[] bArr3 = new byte[4];
                System.arraycopy(zzi(str3), 0, bArr3, 0, 4);
                list = zzfss.zzp(bArr3);
                str4 = MimeTypes.APPLICATION_DVBSUBS;
                str = null;
                i2 = -1;
                i7 = -1;
                break;
            default:
                throw zzbj.zza("Unrecognized codec identifier.", null);
        }
        byte[] bArr4 = this.zzM;
        if (!(bArr4 == null || (zza = zzwm.zza(new zzfd(bArr4))) == null)) {
            str = zza.zza;
            str4 = MimeTypes.VIDEO_DOLBY_VISION;
        }
        String str5 = str4;
        int i12 = (true != this.zzT ? 0 : 2) | (this.zzU ? 1 : 0);
        zzz zzzVar = new zzz();
        if (zzbi.zzg(str5)) {
            zzzVar.zzw(this.zzN);
            zzzVar.zzT(this.zzP);
            zzzVar.zzN(i7);
        } else if (zzbi.zzh(str5)) {
            if (this.zzp == 0) {
                int i13 = this.zzn;
                i3 = -1;
                if (i13 == -1) {
                    i13 = this.zzl;
                }
                this.zzn = i13;
                int i14 = this.zzo;
                if (i14 == -1) {
                    i14 = this.zzm;
                }
                this.zzo = i14;
            } else {
                i3 = -1;
            }
            int i15 = this.zzn;
            float f = (i15 == i3 || (i4 = this.zzo) == i3) ? -1.0f : (this.zzm * i15) / (this.zzl * i4);
            if (this.zzw) {
                if (this.zzC == -1.0f || this.zzD == -1.0f || this.zzE == -1.0f || this.zzF == -1.0f || this.zzG == -1.0f || this.zzH == -1.0f || this.zzI == -1.0f || this.zzJ == -1.0f || this.zzK == -1.0f || this.zzL == -1.0f) {
                    bArr = null;
                } else {
                    byte[] bArr5 = new byte[25];
                    ByteBuffer order = ByteBuffer.wrap(bArr5).order(ByteOrder.LITTLE_ENDIAN);
                    order.put((byte) 0);
                    order.putShort((short) ((this.zzC * 50000.0f) + 0.5f));
                    order.putShort((short) ((this.zzD * 50000.0f) + 0.5f));
                    order.putShort((short) ((this.zzE * 50000.0f) + 0.5f));
                    order.putShort((short) ((this.zzF * 50000.0f) + 0.5f));
                    order.putShort((short) ((this.zzG * 50000.0f) + 0.5f));
                    order.putShort((short) ((this.zzH * 50000.0f) + 0.5f));
                    order.putShort((short) ((this.zzI * 50000.0f) + 0.5f));
                    order.putShort((short) ((this.zzJ * 50000.0f) + 0.5f));
                    order.putShort((short) (this.zzK + 0.5f));
                    order.putShort((short) (this.zzL + 0.5f));
                    order.putShort((short) this.zzA);
                    order.putShort((short) this.zzB);
                    bArr = bArr5;
                }
                zzmVar = new zzm(this.zzx, this.zzz, this.zzy, bArr);
            } else {
                zzmVar = null;
            }
            if (this.zza != null && zzaay.zze().containsKey(this.zza)) {
                i3 = ((Integer) zzaay.zze().get(this.zza)).intValue();
            }
            if (this.zzq == 0 && Float.compare(this.zzr, 0.0f) == 0 && Float.compare(this.zzs, 0.0f) == 0) {
                if (Float.compare(this.zzt, 0.0f) != 0) {
                    if (Float.compare(this.zzs, 90.0f) == 0) {
                        i6 = 90;
                    } else if (Float.compare(this.zzs, -180.0f) == 0 || Float.compare(this.zzs, 180.0f) == 0) {
                        i6 = 180;
                    } else if (Float.compare(this.zzs, -90.0f) == 0) {
                        i6 = BottomAppBarTopEdgeTreatment.ANGLE_UP;
                    }
                }
                zzzVar.zzX(this.zzl);
                zzzVar.zzF(this.zzm);
                zzzVar.zzP(f);
                zzzVar.zzR(i6);
                zzzVar.zzQ(this.zzu);
                zzzVar.zzV(this.zzv);
                zzzVar.zzy(zzmVar);
                i5 = 2;
            }
            i6 = i3;
            zzzVar.zzX(this.zzl);
            zzzVar.zzF(this.zzm);
            zzzVar.zzP(f);
            zzzVar.zzR(i6);
            zzzVar.zzQ(this.zzu);
            zzzVar.zzV(this.zzv);
            zzzVar.zzy(zzmVar);
            i5 = 2;
        } else if (MimeTypes.APPLICATION_SUBRIP.equals(str5) || MimeTypes.TEXT_SSA.equals(str5) || MimeTypes.APPLICATION_VOBSUB.equals(str5) || MimeTypes.APPLICATION_PGS.equals(str5) || MimeTypes.APPLICATION_DVBSUBS.equals(str5)) {
            i5 = 3;
        } else {
            throw zzbj.zza("Unexpected MIME type.", null);
        }
        if (this.zza != null && !zzaay.zze().containsKey(this.zza)) {
            zzzVar.zzJ(this.zza);
        }
        zzzVar.zzG(i);
        zzzVar.zzS(str5);
        zzzVar.zzL(i2);
        zzzVar.zzK(this.zzY);
        zzzVar.zzU(i12);
        zzzVar.zzI(list);
        zzzVar.zzx(str);
        zzzVar.zzB(this.zzk);
        zzab zzY = zzzVar.zzY();
        zzxt zzv = zzwsVar.zzv(this.zzc, i5);
        this.zzV = zzv;
        zzv.zzk(zzY);
    }
}
