package tv.danmaku.ijk.media.player;

import android.annotation.TargetApi;
import android.media.MediaCodecInfo;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import androidx.room.RoomMasterTable;
import com.niming.weipa.model.PayType;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;

/* renamed from: tv.danmaku.ijk.media.player.h */
/* loaded from: classes2.dex */
public class IjkMediaCodecInfo {

    /* renamed from: a */
    public static final int f37901a = 1000;

    /* renamed from: b */
    public static final int f37902b = 800;

    /* renamed from: c */
    public static final int f37903c = 700;

    /* renamed from: d */
    public static final int f37904d = 600;

    /* renamed from: e */
    public static final int f37905e = 300;

    /* renamed from: f */
    public static final int f37906f = 200;

    /* renamed from: g */
    public static final int f37907g = 100;

    /* renamed from: h */
    public static final int f37908h = 0;

    /* renamed from: l */
    private static final String f37909l = "IjkMediaCodecInfo";

    /* renamed from: m */
    private static Map<String, Integer> f37910m;

    /* renamed from: i */
    public MediaCodecInfo f37911i;

    /* renamed from: j */
    public int f37912j = 0;

    /* renamed from: k */
    public String f37913k;

    /* renamed from: a */
    public static String m179a(int i) {
        if (i == 4) {
            return "Extends";
        }
        if (i == 8) {
            return "High";
        }
        if (i == 16) {
            return "High10";
        }
        if (i == 32) {
            return "High422";
        }
        if (i == 64) {
            return "High444";
        }
        switch (i) {
            case 1:
                return "Baseline";
            case 2:
                return "Main";
            default:
                return "Unknown";
        }
    }

    /* renamed from: b */
    public static String m175b(int i) {
        switch (i) {
            case 1:
                return "1";
            case 2:
                return "1b";
            case 4:
                return "11";
            case 8:
                return "12";
            case 16:
                return "13";
            case 32:
                return "2";
            case 64:
                return "21";
            case 128:
                return "22";
            case 256:
                return "3";
            case 512:
                return "31";
            case 1024:
                return "32";
            case 2048:
                return PayType.TYPE_YUER;
            case 4096:
                return "41";
            case 8192:
                return RoomMasterTable.f8260c;
            case 16384:
                return PayType.TYPE_DAICONG;
            case 32768:
                return "51";
            case 65536:
                return "52";
            default:
                return "0";
        }
    }

    /* renamed from: a */
    private static synchronized Map<String, Integer> m180a() {
        synchronized (IjkMediaCodecInfo.class) {
            if (f37910m != null) {
                return f37910m;
            }
            f37910m = new TreeMap(String.CASE_INSENSITIVE_ORDER);
            f37910m.put("OMX.Nvidia.h264.decode", 800);
            f37910m.put("OMX.Nvidia.h264.decode.secure", Integer.valueOf((int) f37905e));
            f37910m.put("OMX.Intel.hw_vd.h264", Integer.valueOf((int) IMediaPlayer.f37876F));
            f37910m.put("OMX.Intel.VideoDecoder.AVC", 800);
            f37910m.put("OMX.qcom.video.decoder.avc", 800);
            f37910m.put("OMX.ittiam.video.decoder.avc", 0);
            f37910m.put("OMX.SEC.avc.dec", 800);
            f37910m.put("OMX.SEC.AVC.Decoder", 799);
            f37910m.put("OMX.SEC.avcdec", 798);
            f37910m.put("OMX.SEC.avc.sw.dec", 200);
            f37910m.put("OMX.Exynos.avc.dec", 800);
            f37910m.put("OMX.Exynos.AVC.Decoder", 799);
            f37910m.put("OMX.k3.video.decoder.avc", 800);
            f37910m.put("OMX.IMG.MSVDX.Decoder.AVC", 800);
            f37910m.put("OMX.TI.DUCATI1.VIDEO.DECODER", 800);
            f37910m.put("OMX.rk.video_decoder.avc", 800);
            f37910m.put("OMX.amlogic.avc.decoder.awesome", 800);
            f37910m.put("OMX.MARVELL.VIDEO.HW.CODA7542DECODER", 800);
            f37910m.put("OMX.MARVELL.VIDEO.H264DECODER", 200);
            f37910m.remove("OMX.Action.Video.Decoder");
            f37910m.remove("OMX.allwinner.video.decoder.avc");
            f37910m.remove("OMX.BRCM.vc4.decoder.avc");
            f37910m.remove("OMX.brcm.video.h264.hw.decoder");
            f37910m.remove("OMX.brcm.video.h264.decoder");
            f37910m.remove("OMX.cosmo.video.decoder.avc");
            f37910m.remove("OMX.duos.h264.decoder");
            f37910m.remove("OMX.hantro.81x0.video.decoder");
            f37910m.remove("OMX.hantro.G1.video.decoder");
            f37910m.remove("OMX.hisi.video.decoder");
            f37910m.remove("OMX.LG.decoder.video.avc");
            f37910m.remove("OMX.MS.AVC.Decoder");
            f37910m.remove("OMX.RENESAS.VIDEO.DECODER.H264");
            f37910m.remove("OMX.RTK.video.decoder");
            f37910m.remove("OMX.sprd.h264.decoder");
            f37910m.remove("OMX.ST.VFM.H264Dec");
            f37910m.remove("OMX.vpu.video_decoder.avc");
            f37910m.remove("OMX.WMT.decoder.avc");
            f37910m.remove("OMX.bluestacks.hw.decoder");
            f37910m.put("OMX.google.h264.decoder", 200);
            f37910m.put("OMX.google.h264.lc.decoder", 200);
            f37910m.put("OMX.k3.ffmpeg.decoder", 200);
            f37910m.put("OMX.ffmpeg.video.decoder", 200);
            f37910m.put("OMX.sprd.soft.h264.decoder", 200);
            return f37910m;
        }
    }

    @TargetApi(16)
    /* renamed from: a */
    public static IjkMediaCodecInfo m177a(MediaCodecInfo mediaCodecInfo, String str) {
        if (mediaCodecInfo == null || Build.VERSION.SDK_INT < 16) {
            return null;
        }
        String name = mediaCodecInfo.getName();
        if (TextUtils.isEmpty(name)) {
            return null;
        }
        String lowerCase = name.toLowerCase(Locale.US);
        int i = 600;
        if (!lowerCase.startsWith("omx.")) {
            i = 100;
        } else if (lowerCase.startsWith("omx.pv")) {
            i = 200;
        } else if (lowerCase.startsWith("omx.google.")) {
            i = 200;
        } else if (lowerCase.startsWith("omx.ffmpeg.")) {
            i = 200;
        } else if (lowerCase.startsWith("omx.k3.ffmpeg.")) {
            i = 200;
        } else if (lowerCase.startsWith("omx.avcodec.")) {
            i = 200;
        } else if (lowerCase.startsWith("omx.ittiam.")) {
            i = 0;
        } else if (lowerCase.startsWith("omx.mtk.")) {
            i = Build.VERSION.SDK_INT < 18 ? 0 : 800;
        } else {
            Integer num = m180a().get(lowerCase);
            if (num != null) {
                i = num.intValue();
            } else {
                try {
                    if (mediaCodecInfo.getCapabilitiesForType(str) != null) {
                        i = 700;
                    }
                } catch (Throwable unused) {
                }
            }
        }
        IjkMediaCodecInfo hVar = new IjkMediaCodecInfo();
        hVar.f37911i = mediaCodecInfo;
        hVar.f37912j = i;
        hVar.f37913k = str;
        return hVar;
    }

    @TargetApi(16)
    /* renamed from: a */
    public void m176a(String str) {
        int i;
        int i2;
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        if (Build.VERSION.SDK_INT >= 16) {
            try {
                MediaCodecInfo.CodecCapabilities capabilitiesForType = this.f37911i.getCapabilitiesForType(str);
                if (capabilitiesForType == null || capabilitiesForType.profileLevels == null) {
                    i2 = 0;
                    i = 0;
                } else {
                    i2 = 0;
                    i = 0;
                    for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : capabilitiesForType.profileLevels) {
                        if (codecProfileLevel != null) {
                            i2 = Math.max(i2, codecProfileLevel.profile);
                            i = Math.max(i, codecProfileLevel.level);
                        }
                    }
                }
                Log.i(f37909l, String.format(Locale.US, "%s", m178a(i2, i)));
            } catch (Throwable unused) {
                Log.i(f37909l, "profile-level: exception");
            }
        }
    }

    /* renamed from: a */
    public static String m178a(int i, int i2) {
        return String.format(Locale.US, " %s Profile Level %s (%d,%d)", m179a(i), m175b(i2), Integer.valueOf(i), Integer.valueOf(i2));
    }
}
