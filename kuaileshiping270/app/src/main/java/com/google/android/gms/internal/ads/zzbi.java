package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.util.MimeTypes;
import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes6.dex */
public final class zzbi {
    public static final ArrayList<zzbg> zza = new ArrayList<>();
    public static final Pattern zzb = Pattern.compile("^mp4a\\.([a-zA-Z0-9]{2})(?:\\.([0-9]{1,2}))?$");

    public static int zza(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (zzg(str)) {
            return 1;
        }
        if (zzh(str)) {
            return 2;
        }
        if ("text".equals(zzi(str)) || MimeTypes.APPLICATION_CEA608.equals(str) || MimeTypes.APPLICATION_CEA708.equals(str) || MimeTypes.APPLICATION_MP4CEA608.equals(str) || MimeTypes.APPLICATION_SUBRIP.equals(str) || MimeTypes.APPLICATION_TTML.equals(str) || MimeTypes.APPLICATION_TX3G.equals(str) || MimeTypes.APPLICATION_MP4VTT.equals(str) || MimeTypes.APPLICATION_RAWCC.equals(str) || MimeTypes.APPLICATION_VOBSUB.equals(str) || MimeTypes.APPLICATION_PGS.equals(str) || MimeTypes.APPLICATION_DVBSUBS.equals(str)) {
            return 3;
        }
        if (TtmlNode.TAG_IMAGE.equals(zzi(str))) {
            return 4;
        }
        if (MimeTypes.APPLICATION_ID3.equals(str) || MimeTypes.APPLICATION_EMSG.equals(str) || MimeTypes.APPLICATION_SCTE35.equals(str)) {
            return 5;
        }
        if (MimeTypes.APPLICATION_CAMERA_MOTION.equals(str)) {
            return 6;
        }
        int size = zza.size();
        for (int i = 0; i < size; i++) {
            zzbg zzbgVar = zza.get(i);
            String str2 = zzbgVar.zza;
            if (str.equals(null)) {
                int i2 = zzbgVar.zzc;
                return 0;
            }
        }
        return -1;
    }

    @Nullable
    @VisibleForTesting
    public static zzbh zzb(String str) {
        Matcher matcher = zzb.matcher(str);
        if (!matcher.matches()) {
            return null;
        }
        String group = matcher.group(1);
        if (group != null) {
            String group2 = matcher.group(2);
            try {
                return new zzbh(Integer.parseInt(group, 16), group2 != null ? Integer.parseInt(group2) : 0);
            } catch (NumberFormatException unused) {
                return null;
            }
        } else {
            throw null;
        }
    }

    @Nullable
    public static String zzc(@Nullable String str) {
        zzbh zzb2;
        String zza2 = zzfpn.zza(str.trim());
        if (zza2.startsWith(MediaCodecUtil.CODEC_ID_AVC1) || zza2.startsWith("avc3")) {
            return MimeTypes.VIDEO_H264;
        }
        if (zza2.startsWith(MediaCodecUtil.CODEC_ID_HEV1) || zza2.startsWith(MediaCodecUtil.CODEC_ID_HVC1)) {
            return MimeTypes.VIDEO_H265;
        }
        if (zza2.startsWith("dvav") || zza2.startsWith("dva1") || zza2.startsWith("dvhe") || zza2.startsWith("dvh1")) {
            return MimeTypes.VIDEO_DOLBY_VISION;
        }
        if (zza2.startsWith(MediaCodecUtil.CODEC_ID_AV01)) {
            return MimeTypes.VIDEO_AV1;
        }
        if (zza2.startsWith("vp9") || zza2.startsWith(MediaCodecUtil.CODEC_ID_VP09)) {
            return MimeTypes.VIDEO_VP9;
        }
        if (zza2.startsWith("vp8") || zza2.startsWith("vp08")) {
            return MimeTypes.VIDEO_VP8;
        }
        String str2 = null;
        if (zza2.startsWith(MediaCodecUtil.CODEC_ID_MP4A)) {
            if (zza2.startsWith("mp4a.") && (zzb2 = zzb(zza2)) != null) {
                str2 = zzd(zzb2.zza);
            }
            return str2 == null ? MimeTypes.AUDIO_AAC : str2;
        } else if (zza2.startsWith("mha1")) {
            return "audio/mha1";
        } else {
            if (zza2.startsWith("mhm1")) {
                return "audio/mhm1";
            }
            if (zza2.startsWith("ac-3") || zza2.startsWith("dac3")) {
                return MimeTypes.AUDIO_AC3;
            }
            if (zza2.startsWith("ec-3") || zza2.startsWith("dec3")) {
                return MimeTypes.AUDIO_E_AC3;
            }
            if (zza2.startsWith("ec+3")) {
                return MimeTypes.AUDIO_E_AC3_JOC;
            }
            if (zza2.startsWith("ac-4") || zza2.startsWith("dac4")) {
                return MimeTypes.AUDIO_AC4;
            }
            if (zza2.startsWith("dtsc")) {
                return MimeTypes.AUDIO_DTS;
            }
            if (zza2.startsWith("dtse")) {
                return MimeTypes.AUDIO_DTS_EXPRESS;
            }
            if (zza2.startsWith("dtsh") || zza2.startsWith("dtsl")) {
                return MimeTypes.AUDIO_DTS_HD;
            }
            if (zza2.startsWith("dtsx")) {
                return "audio/vnd.dts.uhd;profile=p2";
            }
            if (zza2.startsWith("opus")) {
                return MimeTypes.AUDIO_OPUS;
            }
            if (zza2.startsWith("vorbis")) {
                return MimeTypes.AUDIO_VORBIS;
            }
            if (zza2.startsWith("flac")) {
                return MimeTypes.AUDIO_FLAC;
            }
            if (zza2.startsWith("stpp")) {
                return MimeTypes.APPLICATION_TTML;
            }
            if (zza2.startsWith("wvtt")) {
                return MimeTypes.TEXT_VTT;
            }
            if (zza2.contains("cea708")) {
                return MimeTypes.APPLICATION_CEA708;
            }
            if (zza2.contains("eia608") || zza2.contains("cea608")) {
                return MimeTypes.APPLICATION_CEA608;
            }
            int size = zza.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                zzbg zzbgVar = zza.get(i);
                String str3 = zzbgVar.zzb;
                if (zza2.startsWith(null)) {
                    String str4 = zzbgVar.zza;
                    break;
                }
                i++;
            }
            return null;
        }
    }

    @Nullable
    public static String zzd(int i) {
        if (i == 32) {
            return MimeTypes.VIDEO_MP4V;
        }
        if (i == 33) {
            return MimeTypes.VIDEO_H264;
        }
        if (i == 35) {
            return MimeTypes.VIDEO_H265;
        }
        if (i == 64) {
            return MimeTypes.AUDIO_AAC;
        }
        if (i == 163) {
            return MimeTypes.VIDEO_VC1;
        }
        if (i == 177) {
            return MimeTypes.VIDEO_VP9;
        }
        if (i == 165) {
            return MimeTypes.AUDIO_AC3;
        }
        if (i == 166) {
            return MimeTypes.AUDIO_E_AC3;
        }
        switch (i) {
            case 96:
            case 97:
            case 98:
            case 99:
            case 100:
            case 101:
                return MimeTypes.VIDEO_MPEG2;
            case 102:
            case 103:
            case 104:
                return MimeTypes.AUDIO_AAC;
            case 105:
            case 107:
                return MimeTypes.AUDIO_MPEG;
            case 106:
                return MimeTypes.VIDEO_MPEG;
            default:
                switch (i) {
                    case 169:
                    case 172:
                        return MimeTypes.AUDIO_DTS;
                    case TbsListener.ErrorCode.NEEDDOWNLOAD_TRUE /* 170 */:
                    case TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_1 /* 171 */:
                        return MimeTypes.AUDIO_DTS_HD;
                    case TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_3 /* 173 */:
                        return MimeTypes.AUDIO_OPUS;
                    case 174:
                        return MimeTypes.AUDIO_AC4;
                    default:
                        return null;
                }
        }
    }

    public static String zze(String str) {
        char c;
        int hashCode = str.hashCode();
        if (hashCode == -1007807498) {
            if (str.equals("audio/x-flac")) {
                c = 0;
            }
            c = 65535;
        } else if (hashCode != -586683234) {
            if (hashCode == 187090231 && str.equals("audio/mp3")) {
                c = 1;
            }
            c = 65535;
        } else {
            if (str.equals("audio/x-wav")) {
                c = 2;
            }
            c = 65535;
        }
        return c != 0 ? c != 1 ? c != 2 ? str : "audio/wav" : MimeTypes.AUDIO_MPEG : MimeTypes.AUDIO_FLAC;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static boolean zzf(@Nullable String str, @Nullable String str2) {
        char c;
        zzbh zzb2;
        if (str == null) {
            return false;
        }
        char c2 = '\n';
        switch (str.hashCode()) {
            case -2123537834:
                if (str.equals(MimeTypes.AUDIO_E_AC3_JOC)) {
                    c = '\t';
                    break;
                }
                c = 65535;
                break;
            case -432837260:
                if (str.equals(MimeTypes.AUDIO_MPEG_L1)) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case -432837259:
                if (str.equals(MimeTypes.AUDIO_MPEG_L2)) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case -53558318:
                if (str.equals(MimeTypes.AUDIO_AAC)) {
                    c = '\n';
                    break;
                }
                c = 65535;
                break;
            case 187078296:
                if (str.equals(MimeTypes.AUDIO_AC3)) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case 187094639:
                if (str.equals(MimeTypes.AUDIO_RAW)) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 1504578661:
                if (str.equals(MimeTypes.AUDIO_E_AC3)) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case 1504619009:
                if (str.equals(MimeTypes.AUDIO_FLAC)) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case 1504831518:
                if (str.equals(MimeTypes.AUDIO_MPEG)) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 1903231877:
                if (str.equals(MimeTypes.AUDIO_ALAW)) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 1903589369:
                if (str.equals(MimeTypes.AUDIO_MLAW)) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case '\b':
            case '\t':
                return true;
            case '\n':
                if (str2 == null || (zzb2 = zzb(str2)) == null) {
                    return false;
                }
                int i = zzb2.zzb;
                if (i != 2) {
                    c2 = i != 5 ? i != 29 ? i != 42 ? i != 22 ? i != 23 ? (char) 0 : (char) 15 : (char) 0 : (char) 16 : '\f' : (char) 11;
                }
                return (c2 == 0 || c2 == 16) ? false : true;
            default:
                return false;
        }
    }

    public static boolean zzg(@Nullable String str) {
        return "audio".equals(zzi(str));
    }

    public static boolean zzh(@Nullable String str) {
        return "video".equals(zzi(str));
    }

    @Nullable
    public static String zzi(@Nullable String str) {
        int indexOf;
        if (str == null || (indexOf = str.indexOf(47)) == -1) {
            return null;
        }
        return str.substring(0, indexOf);
    }
}
