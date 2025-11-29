package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor;
import com.google.android.exoplayer2.util.MimeTypes;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* loaded from: classes6.dex */
public final class zzasa {
    public boolean zzL;
    public zzars zzN;
    public int zzO;
    public String zza;
    public int zzb;
    public int zzc;
    public int zzd;
    public boolean zze;
    public byte[] zzf;
    public zzarr zzg;
    public byte[] zzh;
    public zzarf zzi;
    public int zzj = -1;
    public int zzk = -1;
    public int zzl = -1;
    public int zzm = -1;
    public int zzn = 0;
    public byte[] zzo = null;
    public int zzp = -1;
    public boolean zzq = false;
    public int zzr = -1;
    public int zzs = -1;
    public int zzt = -1;
    public int zzu = 1000;
    public int zzv = 200;
    public float zzw = -1.0f;
    public float zzx = -1.0f;
    public float zzy = -1.0f;
    public float zzz = -1.0f;
    public float zzA = -1.0f;
    public float zzB = -1.0f;
    public float zzC = -1.0f;
    public float zzD = -1.0f;
    public float zzE = -1.0f;
    public float zzF = -1.0f;
    public int zzG = 1;
    public int zzH = -1;
    public int zzI = 8000;
    public long zzJ = 0;
    public long zzK = 0;
    public boolean zzM = true;
    public String zzP = "eng";

    public zzasa() {
    }

    public /* synthetic */ zzasa(zzarz zzarzVar) {
    }

    public static List<byte[]> zzc(zzawu zzawuVar) throws zzapj {
        try {
            zzawuVar.zzw(16);
            if (zzawuVar.zzk() != 826496599) {
                return null;
            }
            int zzc = zzawuVar.zzc() + 20;
            byte[] bArr = zzawuVar.zza;
            while (true) {
                int length = bArr.length;
                if (zzc >= length - 4) {
                    throw new zzapj("Failed to find FourCC VC1 initialization data");
                } else if (bArr[zzc] == 0 && bArr[zzc + 1] == 0 && bArr[zzc + 2] == 1 && bArr[zzc + 3] == 15) {
                    return Collections.singletonList(Arrays.copyOfRange(bArr, zzc, length));
                } else {
                    zzc++;
                }
            }
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new zzapj("Error parsing FourCC VC1 codec private");
        }
    }

    public static List<byte[]> zzd(byte[] bArr) throws zzapj {
        int i;
        int i2;
        try {
            if (bArr[0] == 2) {
                int i3 = 1;
                int i4 = 0;
                while (true) {
                    i = bArr[i3];
                    if (i != -1) {
                        break;
                    }
                    i4 += 255;
                    i3++;
                }
                int i5 = i3 + 1;
                int i6 = i4 + i;
                int i7 = 0;
                while (true) {
                    i2 = bArr[i5];
                    if (i2 != -1) {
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
                        throw new zzapj("Error parsing vorbis codec private");
                    }
                    throw new zzapj("Error parsing vorbis codec private");
                }
                throw new zzapj("Error parsing vorbis codec private");
            }
            throw new zzapj("Error parsing vorbis codec private");
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new zzapj("Error parsing vorbis codec private");
        }
    }

    public static boolean zze(zzawu zzawuVar) throws zzapj {
        UUID uuid;
        UUID uuid2;
        try {
            int zzf = zzawuVar.zzf();
            if (zzf == 1) {
                return true;
            }
            if (zzf == 65534) {
                zzawuVar.zzv(24);
                long zzl = zzawuVar.zzl();
                uuid = zzasb.zzd;
                if (zzl == uuid.getMostSignificantBits()) {
                    long zzl2 = zzawuVar.zzl();
                    uuid2 = zzasb.zzd;
                    if (zzl2 == uuid2.getLeastSignificantBits()) {
                        return true;
                    }
                }
            }
            return false;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new zzapj("Error parsing MS/ACM codec private");
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void zzb(zzark zzarkVar, int i) throws zzapj {
        char c;
        int i2;
        int i3;
        List<byte[]> list;
        zzapg zzapgVar;
        int i4;
        int i5;
        zzaxe zzaxeVar;
        byte[] bArr;
        int i6;
        List<byte[]> list2;
        int zzh;
        String str = this.zza;
        int i7 = 2;
        switch (str.hashCode()) {
            case -2095576542:
                if (str.equals(MatroskaExtractor.CODEC_ID_MPEG4_AP)) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case -2095575984:
                if (str.equals(MatroskaExtractor.CODEC_ID_MPEG4_SP)) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case -1985379776:
                if (str.equals(MatroskaExtractor.CODEC_ID_ACM)) {
                    c = 22;
                    break;
                }
                c = 65535;
                break;
            case -1784763192:
                if (str.equals(MatroskaExtractor.CODEC_ID_TRUEHD)) {
                    c = 17;
                    break;
                }
                c = 65535;
                break;
            case -1730367663:
                if (str.equals(MatroskaExtractor.CODEC_ID_VORBIS)) {
                    c = '\n';
                    break;
                }
                c = 65535;
                break;
            case -1482641358:
                if (str.equals(MatroskaExtractor.CODEC_ID_MP2)) {
                    c = '\r';
                    break;
                }
                c = 65535;
                break;
            case -1482641357:
                if (str.equals(MatroskaExtractor.CODEC_ID_MP3)) {
                    c = 14;
                    break;
                }
                c = 65535;
                break;
            case -1373388978:
                if (str.equals(MatroskaExtractor.CODEC_ID_FOURCC)) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case -933872740:
                if (str.equals(MatroskaExtractor.CODEC_ID_DVBSUB)) {
                    c = 27;
                    break;
                }
                c = 65535;
                break;
            case -538363189:
                if (str.equals(MatroskaExtractor.CODEC_ID_MPEG4_ASP)) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case -538363109:
                if (str.equals(MatroskaExtractor.CODEC_ID_H264)) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case -425012669:
                if (str.equals(MatroskaExtractor.CODEC_ID_VOBSUB)) {
                    c = 25;
                    break;
                }
                c = 65535;
                break;
            case -356037306:
                if (str.equals(MatroskaExtractor.CODEC_ID_DTS_LOSSLESS)) {
                    c = 20;
                    break;
                }
                c = 65535;
                break;
            case 62923557:
                if (str.equals(MatroskaExtractor.CODEC_ID_AAC)) {
                    c = '\f';
                    break;
                }
                c = 65535;
                break;
            case 62923603:
                if (str.equals(MatroskaExtractor.CODEC_ID_AC3)) {
                    c = 15;
                    break;
                }
                c = 65535;
                break;
            case 62927045:
                if (str.equals(MatroskaExtractor.CODEC_ID_DTS)) {
                    c = 18;
                    break;
                }
                c = 65535;
                break;
            case 82338133:
                if (str.equals(MatroskaExtractor.CODEC_ID_VP8)) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 82338134:
                if (str.equals(MatroskaExtractor.CODEC_ID_VP9)) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 99146302:
                if (str.equals(MatroskaExtractor.CODEC_ID_PGS)) {
                    c = 26;
                    break;
                }
                c = 65535;
                break;
            case 444813526:
                if (str.equals(MatroskaExtractor.CODEC_ID_THEORA)) {
                    c = '\t';
                    break;
                }
                c = 65535;
                break;
            case 542569478:
                if (str.equals(MatroskaExtractor.CODEC_ID_DTS_EXPRESS)) {
                    c = 19;
                    break;
                }
                c = 65535;
                break;
            case 725957860:
                if (str.equals(MatroskaExtractor.CODEC_ID_PCM_INT_LIT)) {
                    c = 23;
                    break;
                }
                c = 65535;
                break;
            case 855502857:
                if (str.equals(MatroskaExtractor.CODEC_ID_H265)) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case 1422270023:
                if (str.equals(MatroskaExtractor.CODEC_ID_SUBRIP)) {
                    c = 24;
                    break;
                }
                c = 65535;
                break;
            case 1809237540:
                if (str.equals(MatroskaExtractor.CODEC_ID_MPEG2)) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 1950749482:
                if (str.equals(MatroskaExtractor.CODEC_ID_E_AC3)) {
                    c = 16;
                    break;
                }
                c = 65535;
                break;
            case 1950789798:
                if (str.equals(MatroskaExtractor.CODEC_ID_FLAC)) {
                    c = 21;
                    break;
                }
                c = 65535;
                break;
            case 1951062397:
                if (str.equals(MatroskaExtractor.CODEC_ID_OPUS)) {
                    c = 11;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        String str2 = MimeTypes.AUDIO_RAW;
        str2 = MimeTypes.AUDIO_UNKNOWN;
        switch (c) {
            case 0:
                str2 = MimeTypes.VIDEO_VP8;
                list = null;
                i3 = -1;
                i2 = -1;
                break;
            case 1:
                str2 = MimeTypes.VIDEO_VP9;
                list = null;
                i3 = -1;
                i2 = -1;
                break;
            case 2:
                str2 = MimeTypes.VIDEO_MPEG2;
                list = null;
                i3 = -1;
                i2 = -1;
                break;
            case 3:
            case 4:
            case 5:
                byte[] bArr2 = this.zzh;
                list = bArr2 == null ? null : Collections.singletonList(bArr2);
                str2 = MimeTypes.VIDEO_MP4V;
                i3 = -1;
                i2 = -1;
                break;
            case 6:
                zzaxc zza = zzaxc.zza(new zzawu(this.zzh));
                list2 = zza.zza;
                this.zzO = zza.zzb;
                str2 = MimeTypes.VIDEO_H264;
                list = list2;
                i3 = -1;
                i2 = -1;
                break;
            case 7:
                zzaxi zza2 = zzaxi.zza(new zzawu(this.zzh));
                list2 = zza2.zza;
                this.zzO = zza2.zzb;
                str2 = MimeTypes.VIDEO_H265;
                list = list2;
                i3 = -1;
                i2 = -1;
                break;
            case '\b':
                list = zzc(new zzawu(this.zzh));
                str2 = list != null ? MimeTypes.VIDEO_VC1 : MimeTypes.VIDEO_UNKNOWN;
                i3 = -1;
                i2 = -1;
                break;
            case '\t':
                str2 = MimeTypes.VIDEO_UNKNOWN;
                list = null;
                i3 = -1;
                i2 = -1;
                break;
            case '\n':
                list = zzd(this.zzh);
                str2 = MimeTypes.AUDIO_VORBIS;
                i3 = -1;
                i2 = 8192;
                break;
            case 11:
                list = new ArrayList<>(3);
                list.add(this.zzh);
                list.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(this.zzJ).array());
                list.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(this.zzK).array());
                str2 = MimeTypes.AUDIO_OPUS;
                i3 = -1;
                i2 = MatroskaExtractor.OPUS_MAX_INPUT_SIZE;
                break;
            case '\f':
                list = Collections.singletonList(this.zzh);
                str2 = MimeTypes.AUDIO_AAC;
                i3 = -1;
                i2 = -1;
                break;
            case '\r':
                str2 = MimeTypes.AUDIO_MPEG_L2;
                list = null;
                i3 = -1;
                i2 = 4096;
                break;
            case 14:
                str2 = MimeTypes.AUDIO_MPEG;
                list = null;
                i3 = -1;
                i2 = 4096;
                break;
            case 15:
                str2 = MimeTypes.AUDIO_AC3;
                list = null;
                i3 = -1;
                i2 = -1;
                break;
            case 16:
                str2 = MimeTypes.AUDIO_E_AC3;
                list = null;
                i3 = -1;
                i2 = -1;
                break;
            case 17:
                str2 = MimeTypes.AUDIO_TRUEHD;
                list = null;
                i3 = -1;
                i2 = -1;
                break;
            case 18:
            case 19:
                str2 = MimeTypes.AUDIO_DTS;
                list = null;
                i3 = -1;
                i2 = -1;
                break;
            case 20:
                str2 = MimeTypes.AUDIO_DTS_HD;
                list = null;
                i3 = -1;
                i2 = -1;
                break;
            case 21:
                list = Collections.singletonList(this.zzh);
                str2 = "audio/x-flac";
                i3 = -1;
                i2 = -1;
                break;
            case 22:
                if (zze(new zzawu(this.zzh))) {
                    zzh = zzaxb.zzh(this.zzH);
                    if (zzh == 0) {
                        int i8 = this.zzH;
                        StringBuilder sb = new StringBuilder(75);
                        sb.append("Unsupported PCM bit depth: ");
                        sb.append(i8);
                        sb.append(". Setting mimeType to audio/x-unknown");
                        sb.toString();
                    }
                    i3 = zzh;
                    list = null;
                    i2 = -1;
                    break;
                }
                list = null;
                i3 = -1;
                i2 = -1;
            case 23:
                zzh = zzaxb.zzh(this.zzH);
                if (zzh == 0) {
                    int i9 = this.zzH;
                    StringBuilder sb2 = new StringBuilder(75);
                    sb2.append("Unsupported PCM bit depth: ");
                    sb2.append(i9);
                    sb2.append(". Setting mimeType to audio/x-unknown");
                    sb2.toString();
                    list = null;
                    i3 = -1;
                    i2 = -1;
                    break;
                }
                i3 = zzh;
                list = null;
                i2 = -1;
            case 24:
                str2 = MimeTypes.APPLICATION_SUBRIP;
                list = null;
                i3 = -1;
                i2 = -1;
                break;
            case 25:
                list = Collections.singletonList(this.zzh);
                str2 = MimeTypes.APPLICATION_VOBSUB;
                i3 = -1;
                i2 = -1;
                break;
            case 26:
                str2 = MimeTypes.APPLICATION_PGS;
                list = null;
                i3 = -1;
                i2 = -1;
                break;
            case 27:
                byte[] bArr3 = this.zzh;
                list = Collections.singletonList(new byte[]{bArr3[0], bArr3[1], bArr3[2], bArr3[3]});
                str2 = MimeTypes.APPLICATION_DVBSUBS;
                i3 = -1;
                i2 = -1;
                break;
            default:
                throw new zzapj("Unrecognized codec identifier.");
        }
        int i10 = (this.zzM ? 1 : 0) | (true != this.zzL ? 0 : 2);
        if (zzawr.zza(str2)) {
            zzapgVar = zzapg.zzh(Integer.toString(i), str2, null, -1, i2, this.zzG, this.zzI, i3, -1, -1, list, this.zzi, i10, this.zzP, null);
            i7 = 1;
        } else if (zzawr.zzb(str2)) {
            if (this.zzn == 0) {
                int i11 = this.zzl;
                i4 = -1;
                if (i11 == -1) {
                    i11 = this.zzj;
                }
                this.zzl = i11;
                int i12 = this.zzm;
                if (i12 == -1) {
                    i12 = this.zzk;
                }
                this.zzm = i12;
            } else {
                i4 = -1;
            }
            float f = (this.zzl == i4 || (i6 = this.zzm) == i4) ? -1.0f : (this.zzk * i5) / (this.zzj * i6);
            if (this.zzq) {
                if (this.zzw == -1.0f || this.zzx == -1.0f || this.zzy == -1.0f || this.zzz == -1.0f || this.zzA == -1.0f || this.zzB == -1.0f || this.zzC == -1.0f || this.zzD == -1.0f || this.zzE == -1.0f || this.zzF == -1.0f) {
                    bArr = null;
                } else {
                    bArr = new byte[25];
                    ByteBuffer wrap = ByteBuffer.wrap(bArr);
                    wrap.put((byte) 0);
                    wrap.putShort((short) ((this.zzw * 50000.0f) + 0.5f));
                    wrap.putShort((short) ((this.zzx * 50000.0f) + 0.5f));
                    wrap.putShort((short) ((this.zzy * 50000.0f) + 0.5f));
                    wrap.putShort((short) ((this.zzz * 50000.0f) + 0.5f));
                    wrap.putShort((short) ((this.zzA * 50000.0f) + 0.5f));
                    wrap.putShort((short) ((this.zzB * 50000.0f) + 0.5f));
                    wrap.putShort((short) ((this.zzC * 50000.0f) + 0.5f));
                    wrap.putShort((short) ((this.zzD * 50000.0f) + 0.5f));
                    wrap.putShort((short) (this.zzE + 0.5f));
                    wrap.putShort((short) (this.zzF + 0.5f));
                    wrap.putShort((short) this.zzu);
                    wrap.putShort((short) this.zzv);
                }
                zzaxeVar = new zzaxe(this.zzr, this.zzt, this.zzs, bArr);
            } else {
                zzaxeVar = null;
            }
            zzapgVar = zzapg.zzl(Integer.toString(i), str2, null, -1, i2, this.zzj, this.zzk, -1.0f, list, -1, f, this.zzo, this.zzp, zzaxeVar, this.zzi);
        } else {
            if (MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                zzapgVar = zzapg.zzk(Integer.toString(i), str2, null, -1, i10, this.zzP, -1, this.zzi, Long.MAX_VALUE, Collections.emptyList());
            } else if (MimeTypes.APPLICATION_VOBSUB.equals(str2) || MimeTypes.APPLICATION_PGS.equals(str2) || MimeTypes.APPLICATION_DVBSUBS.equals(str2)) {
                zzapgVar = zzapg.zzi(Integer.toString(i), str2, null, -1, list, this.zzP, this.zzi);
            } else {
                throw new zzapj("Unexpected MIME type.");
            }
            i7 = 3;
        }
        zzars zzbq = zzarkVar.zzbq(this.zzb, i7);
        this.zzN = zzbq;
        zzbq.zza(zzapgVar);
    }
}
