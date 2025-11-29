package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.media.MediaCodecInfo;
import androidx.annotation.CheckResult;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Pattern;

@SuppressLint({"InlinedApi"})
/* loaded from: classes6.dex */
public final class zzoy {
    public static final /* synthetic */ int zza = 0;
    public static final Pattern zzb = Pattern.compile("^\\D?(\\d+)$");
    @GuardedBy("MediaCodecUtil.class")
    public static final HashMap<zzoq, List<zzoh>> zzc = new HashMap<>();
    public static int zzd = -1;

    public static int zza() throws zzos {
        int i;
        if (zzd == -1) {
            int i2 = 0;
            zzoh zzc2 = zzc(MimeTypes.VIDEO_H264, false, false);
            if (zzc2 != null) {
                MediaCodecInfo.CodecProfileLevel[] zzg = zzc2.zzg();
                int length = zzg.length;
                int i3 = 0;
                while (i2 < length) {
                    int i4 = zzg[i2].level;
                    if (i4 == 1 || i4 == 2) {
                        i = 25344;
                    } else {
                        switch (i4) {
                            case 8:
                            case 16:
                            case 32:
                                i = 101376;
                                continue;
                            case 64:
                                i = 202752;
                                continue;
                            case 128:
                            case 256:
                                i = 414720;
                                continue;
                            case 512:
                                i = 921600;
                                continue;
                            case 1024:
                                i = 1310720;
                                continue;
                            case 2048:
                            case 4096:
                                i = 2097152;
                                continue;
                            case 8192:
                                i = 2228224;
                                continue;
                            case 16384:
                                i = 5652480;
                                continue;
                            case 32768:
                            case 65536:
                                i = 9437184;
                                continue;
                            case 131072:
                            case 262144:
                            case 524288:
                                i = 35651584;
                                continue;
                            default:
                                i = -1;
                                continue;
                        }
                    }
                    i3 = Math.max(i, i3);
                    i2++;
                }
                i2 = Math.max(i3, zzfn.zza >= 21 ? 345600 : 172800);
            }
            zzd = i2;
        }
        return zzd;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x02ef A[Catch: NumberFormatException -> 0x02ff, TRY_LEAVE, TryCatch #2 {NumberFormatException -> 0x02ff, blocks: (B:158:0x0294, B:160:0x02a6, B:171:0x02c2, B:187:0x02ef), top: B:525:0x0294 }] */
    /* JADX WARN: Removed duplicated region for block: B:382:0x066a  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x0682  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0137  */
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.util.Pair<java.lang.Integer, java.lang.Integer> zzb(com.google.android.gms.internal.ads.zzab r16) {
        /*
            Method dump skipped, instructions count: 2678
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzoy.zzb(com.google.android.gms.internal.ads.zzab):android.util.Pair");
    }

    @Nullable
    public static zzoh zzc(String str, boolean z, boolean z2) throws zzos {
        List<zzoh> zze = zze(str, false, false);
        if (zze.isEmpty()) {
            return null;
        }
        return zze.get(0);
    }

    @Nullable
    public static zzoh zzd() throws zzos {
        return zzc(MimeTypes.AUDIO_RAW, false, false);
    }

    public static synchronized List<zzoh> zze(String str, boolean z, boolean z2) throws zzos {
        zzot zzotVar;
        synchronized (zzoy.class) {
            zzoq zzoqVar = new zzoq(str, z, z2);
            List<zzoh> list = zzc.get(zzoqVar);
            if (list != null) {
                return list;
            }
            if (zzfn.zza >= 21) {
                zzotVar = new zzow(z, z2);
            } else {
                zzotVar = new zzov(null);
            }
            ArrayList<zzoh> zzg = zzg(zzoqVar, zzotVar);
            if (z && zzg.isEmpty() && zzfn.zza >= 21 && zzfn.zza <= 23) {
                zzg = zzg(zzoqVar, new zzov(null));
                if (!zzg.isEmpty()) {
                    String str2 = zzg.get(0).zza;
                    StringBuilder sb = new StringBuilder(str.length() + 63 + String.valueOf(str2).length());
                    sb.append("MediaCodecList API didn't list secure decoder for: ");
                    sb.append(str);
                    sb.append(". Assuming: ");
                    sb.append(str2);
                    sb.toString();
                }
            }
            if (MimeTypes.AUDIO_RAW.equals(str)) {
                if (zzfn.zza < 26 && zzfn.zzb.equals("R9") && zzg.size() == 1 && zzg.get(0).zza.equals("OMX.MTK.AUDIO.DECODER.RAW")) {
                    zzg.add(zzoh.zzc("OMX.google.raw.decoder", MimeTypes.AUDIO_RAW, MimeTypes.AUDIO_RAW, null, false, true, false, false, false));
                }
                zzh(zzg, zzon.zza);
            }
            if (zzfn.zza < 21 && zzg.size() > 1) {
                String str3 = zzg.get(0).zza;
                if ("OMX.SEC.mp3.dec".equals(str3) || "OMX.SEC.MP3.Decoder".equals(str3) || "OMX.brcm.audio.mp3.decoder".equals(str3)) {
                    zzh(zzg, zzoo.zza);
                }
            }
            if (zzfn.zza < 32 && zzg.size() > 1 && "OMX.qti.audio.decoder.flac".equals(zzg.get(0).zza)) {
                zzg.add(zzg.remove(0));
            }
            List<zzoh> unmodifiableList = Collections.unmodifiableList(zzg);
            zzc.put(zzoqVar, unmodifiableList);
            return unmodifiableList;
        }
    }

    @CheckResult
    public static List<zzoh> zzf(List<zzoh> list, final zzab zzabVar) {
        ArrayList arrayList = new ArrayList(list);
        zzh(arrayList, new zzox() { // from class: com.google.android.gms.internal.ads.zzom
            @Override // com.google.android.gms.internal.ads.zzox
            public final int zza(Object obj) {
                zzab zzabVar2 = zzab.this;
                zzoh zzohVar = (zzoh) obj;
                int i = zzoy.zza;
                try {
                    return !zzohVar.zzd(zzabVar2) ? 0 : 1;
                } catch (zzos unused) {
                    return -1;
                }
            }
        });
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:168:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x02d4 A[Catch: Exception -> 0x0361, TryCatch #2 {Exception -> 0x0361, blocks: (B:160:0x02a3, B:166:0x02ba, B:172:0x02ce, B:174:0x02d4, B:175:0x02da, B:179:0x02e3, B:181:0x02ed, B:182:0x02f2, B:184:0x0302, B:186:0x030a, B:191:0x0317, B:194:0x031d), top: B:223:0x02a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:175:0x02da A[Catch: Exception -> 0x0361, TryCatch #2 {Exception -> 0x0361, blocks: (B:160:0x02a3, B:166:0x02ba, B:172:0x02ce, B:174:0x02d4, B:175:0x02da, B:179:0x02e3, B:181:0x02ed, B:182:0x02f2, B:184:0x0302, B:186:0x030a, B:191:0x0317, B:194:0x031d), top: B:223:0x02a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x02ed A[Catch: Exception -> 0x0361, TryCatch #2 {Exception -> 0x0361, blocks: (B:160:0x02a3, B:166:0x02ba, B:172:0x02ce, B:174:0x02d4, B:175:0x02da, B:179:0x02e3, B:181:0x02ed, B:182:0x02f2, B:184:0x0302, B:186:0x030a, B:191:0x0317, B:194:0x031d), top: B:223:0x02a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:182:0x02f2 A[Catch: Exception -> 0x0361, TryCatch #2 {Exception -> 0x0361, blocks: (B:160:0x02a3, B:166:0x02ba, B:172:0x02ce, B:174:0x02d4, B:175:0x02da, B:179:0x02e3, B:181:0x02ed, B:182:0x02f2, B:184:0x0302, B:186:0x030a, B:191:0x0317, B:194:0x031d), top: B:223:0x02a3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.ArrayList<com.google.android.gms.internal.ads.zzoh> zzg(com.google.android.gms.internal.ads.zzoq r23, com.google.android.gms.internal.ads.zzot r24) throws com.google.android.gms.internal.ads.zzos {
        /*
            Method dump skipped, instructions count: 984
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzoy.zzg(com.google.android.gms.internal.ads.zzoq, com.google.android.gms.internal.ads.zzot):java.util.ArrayList");
    }

    public static <T> void zzh(List<T> list, final zzox<T> zzoxVar) {
        Collections.sort(list, new Comparator() { // from class: com.google.android.gms.internal.ads.zzop
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                zzox zzoxVar2 = zzox.this;
                int i = zzoy.zza;
                return zzoxVar2.zza(obj2) - zzoxVar2.zza(obj);
            }
        });
    }

    public static boolean zzi(MediaCodecInfo mediaCodecInfo) {
        if (zzfn.zza >= 29) {
            return mediaCodecInfo.isSoftwareOnly();
        }
        String zza2 = zzfpn.zza(mediaCodecInfo.getName());
        if (zza2.startsWith("arc.")) {
            return false;
        }
        return zza2.startsWith("omx.google.") || zza2.startsWith("omx.ffmpeg.") || (zza2.startsWith("omx.sec.") && zza2.contains(".sw.")) || zza2.equals("omx.qcom.video.decoder.hevcswvdec") || zza2.startsWith("c2.android.") || zza2.startsWith("c2.google.") || (!zza2.startsWith("omx.") && !zza2.startsWith("c2."));
    }
}
