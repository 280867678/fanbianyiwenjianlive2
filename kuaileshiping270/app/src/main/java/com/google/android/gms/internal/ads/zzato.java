package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.media.MediaCodecInfo;
import android.util.Pair;
import android.util.SparseIntArray;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@SuppressLint({"InlinedApi"})
@TargetApi(16)
/* loaded from: classes6.dex */
public final class zzato {
    public static final SparseIntArray zzd;
    public static final SparseIntArray zze;
    public static final Map<String, Integer> zzf;
    public static final zzatc zza = zzatc.zzb("OMX.google.raw.decoder");
    public static final Pattern zzb = Pattern.compile("^\\D?(\\d+)$");
    public static final HashMap<zzath, List<zzatc>> zzc = new HashMap<>();
    public static int zzg = -1;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        zzd = sparseIntArray;
        sparseIntArray.put(66, 1);
        zzd.put(77, 2);
        zzd.put(88, 4);
        zzd.put(100, 8);
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        zze = sparseIntArray2;
        sparseIntArray2.put(10, 1);
        zze.put(11, 4);
        zze.put(12, 8);
        zze.put(13, 16);
        zze.put(20, 32);
        zze.put(21, 64);
        zze.put(22, 128);
        zze.put(30, 256);
        zze.put(31, 512);
        zze.put(32, 1024);
        zze.put(40, 2048);
        zze.put(41, 4096);
        zze.put(42, 8192);
        zze.put(50, 16384);
        zze.put(51, 32768);
        zze.put(52, 65536);
        HashMap hashMap = new HashMap();
        zzf = hashMap;
        hashMap.put("L30", 1);
        zzf.put("L60", 4);
        zzf.put("L63", 16);
        zzf.put("L90", 64);
        zzf.put("L93", 256);
        zzf.put("L120", 1024);
        zzf.put("L123", 4096);
        zzf.put("L150", 16384);
        zzf.put("L153", 65536);
        zzf.put("L156", 262144);
        zzf.put("L180", 1048576);
        zzf.put("L183", 4194304);
        zzf.put("L186", 16777216);
        zzf.put("H30", 2);
        zzf.put("H60", 8);
        zzf.put("H63", 32);
        zzf.put("H90", 128);
        zzf.put("H93", 512);
        zzf.put("H120", 2048);
        zzf.put("H123", 8192);
        zzf.put("H150", 32768);
        zzf.put("H153", 131072);
        zzf.put("H156", 524288);
        zzf.put("H180", 2097152);
        zzf.put("H183", 8388608);
        zzf.put("H186", 33554432);
    }

    public static int zza() throws zzatj {
        if (zzg == -1) {
            int i = 0;
            zzatc zzc2 = zzc(MimeTypes.VIDEO_H264, false);
            if (zzc2 != null) {
                MediaCodecInfo.CodecProfileLevel[] zzg2 = zzc2.zzg();
                int length = zzg2.length;
                int i2 = 0;
                while (i < length) {
                    int i3 = zzg2[i].level;
                    int i4 = 9437184;
                    if (i3 == 1 || i3 == 2) {
                        i4 = 25344;
                    } else {
                        switch (i3) {
                            case 8:
                            case 16:
                            case 32:
                                i4 = 101376;
                                continue;
                            case 64:
                                i4 = 202752;
                                continue;
                            case 128:
                            case 256:
                                i4 = 414720;
                                continue;
                            case 512:
                                i4 = 921600;
                                continue;
                            case 1024:
                                i4 = 1310720;
                                continue;
                            case 2048:
                            case 4096:
                                i4 = 2097152;
                                continue;
                            case 8192:
                                i4 = 2228224;
                                continue;
                            case 16384:
                                i4 = 5652480;
                                continue;
                            case 32768:
                            case 65536:
                                break;
                            default:
                                i4 = -1;
                                continue;
                        }
                    }
                    i2 = Math.max(i4, i2);
                    i++;
                }
                i = Math.max(i2, zzaxb.zza >= 21 ? 345600 : 172800);
            }
            zzg = i;
        }
        return zzg;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static Pair<Integer, Integer> zzb(String str) {
        char c;
        Integer num;
        Integer num2;
        String[] split = str.split("\\.");
        String str2 = split[0];
        int i = 2;
        switch (str2.hashCode()) {
            case 3006243:
                if (str2.equals(MediaCodecUtil.CODEC_ID_AVC1)) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 3006244:
                if (str2.equals(MediaCodecUtil.CODEC_ID_AVC2)) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 3199032:
                if (str2.equals(MediaCodecUtil.CODEC_ID_HEV1)) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 3214780:
                if (str2.equals(MediaCodecUtil.CODEC_ID_HVC1)) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        if (c == 0 || c == 1) {
            if (split.length >= 4) {
                Matcher matcher = zzb.matcher(split[1]);
                if (matcher.matches()) {
                    String group = matcher.group(1);
                    if ("1".equals(group)) {
                        i = 1;
                    } else if (!ExifInterface.GPS_MEASUREMENT_2D.equals(group)) {
                        String valueOf = String.valueOf(group);
                        if (valueOf.length() != 0) {
                            "Unknown HEVC profile string: ".concat(valueOf);
                            return null;
                        }
                        new String("Unknown HEVC profile string: ");
                        return null;
                    }
                    Integer num3 = zzf.get(split[3]);
                    if (num3 != null) {
                        return new Pair<>(Integer.valueOf(i), num3);
                    }
                    String valueOf2 = String.valueOf(matcher.group(1));
                    if (valueOf2.length() != 0) {
                        "Unknown HEVC level string: ".concat(valueOf2);
                        return null;
                    }
                    new String("Unknown HEVC level string: ");
                    return null;
                } else if (str.length() != 0) {
                    "Ignoring malformed HEVC codec string: ".concat(str);
                    return null;
                } else {
                    new String("Ignoring malformed HEVC codec string: ");
                    return null;
                }
            } else if (str.length() != 0) {
                "Ignoring malformed HEVC codec string: ".concat(str);
                return null;
            } else {
                new String("Ignoring malformed HEVC codec string: ");
                return null;
            }
        } else if (c != 2 && c != 3) {
            return null;
        } else {
            int length = split.length;
            if (length >= 2) {
                try {
                    if (split[1].length() == 6) {
                        num2 = Integer.valueOf(Integer.parseInt(split[1].substring(0, 2), 16));
                        num = Integer.valueOf(Integer.parseInt(split[1].substring(4), 16));
                    } else if (length >= 3) {
                        num2 = Integer.valueOf(Integer.parseInt(split[1]));
                        num = Integer.valueOf(Integer.parseInt(split[2]));
                    } else if (str.length() != 0) {
                        "Ignoring malformed AVC codec string: ".concat(str);
                        return null;
                    } else {
                        new String("Ignoring malformed AVC codec string: ");
                        return null;
                    }
                    return new Pair<>(Integer.valueOf(zzd.get(num2.intValue())), Integer.valueOf(zze.get(num.intValue())));
                } catch (NumberFormatException unused) {
                    if (str.length() != 0) {
                        "Ignoring malformed AVC codec string: ".concat(str);
                        return null;
                    }
                    new String("Ignoring malformed AVC codec string: ");
                    return null;
                }
            } else if (str.length() != 0) {
                "Ignoring malformed AVC codec string: ".concat(str);
                return null;
            } else {
                new String("Ignoring malformed AVC codec string: ");
                return null;
            }
        }
    }

    public static zzatc zzc(String str, boolean z) throws zzatj {
        List<zzatc> zzd2 = zzd(str, z);
        if (zzd2.isEmpty()) {
            return null;
        }
        return zzd2.get(0);
    }

    public static synchronized List<zzatc> zzd(String str, boolean z) throws zzatj {
        zzatk zzatkVar;
        synchronized (zzato.class) {
            zzath zzathVar = new zzath(str, z);
            List<zzatc> list = zzc.get(zzathVar);
            if (list != null) {
                return list;
            }
            if (zzaxb.zza >= 21) {
                zzatkVar = new zzatn(z);
            } else {
                zzatkVar = new zzatm(null);
            }
            List<zzatc> zze2 = zze(zzathVar, zzatkVar);
            if (z && zze2.isEmpty() && zzaxb.zza >= 21 && zzaxb.zza <= 23) {
                zze2 = zze(zzathVar, new zzatm(null));
                if (!zze2.isEmpty()) {
                    String str2 = zze2.get(0).zza;
                    StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 63 + String.valueOf(str2).length());
                    sb.append("MediaCodecList API didn't list secure decoder for: ");
                    sb.append(str);
                    sb.append(". Assuming: ");
                    sb.append(str2);
                    sb.toString();
                }
            }
            List<zzatc> unmodifiableList = Collections.unmodifiableList(zze2);
            zzc.put(zzathVar, unmodifiableList);
            return unmodifiableList;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x01f0 A[Catch: Exception -> 0x01eb, TryCatch #2 {Exception -> 0x01eb, blocks: (B:106:0x01c5, B:108:0x01cf, B:110:0x01d9, B:112:0x01e1, B:119:0x01f0, B:124:0x01f9), top: B:155:0x01c5 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.List<com.google.android.gms.internal.ads.zzatc> zze(com.google.android.gms.internal.ads.zzath r18, com.google.android.gms.internal.ads.zzatk r19) throws com.google.android.gms.internal.ads.zzatj {
        /*
            Method dump skipped, instructions count: 676
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzato.zze(com.google.android.gms.internal.ads.zzath, com.google.android.gms.internal.ads.zzatk):java.util.List");
    }
}
