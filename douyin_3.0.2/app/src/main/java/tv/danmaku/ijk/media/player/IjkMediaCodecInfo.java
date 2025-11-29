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
    public static final int f34383a = 1000;

    /* renamed from: b */
    public static final int f34384b = 800;

    /* renamed from: c */
    public static final int f34385c = 700;

    /* renamed from: d */
    public static final int f34386d = 600;

    /* renamed from: e */
    public static final int f34387e = 300;

    /* renamed from: f */
    public static final int f34388f = 200;

    /* renamed from: g */
    public static final int f34389g = 100;

    /* renamed from: h */
    public static final int f34390h = 0;

    /* renamed from: l */
    private static final String f34391l = "IjkMediaCodecInfo";

    /* renamed from: m */
    private static Map<String, Integer> f34392m;

    /* renamed from: i */
    public MediaCodecInfo f34393i;

    /* renamed from: j */
    public int f34394j = 0;

    /* renamed from: k */
    public String f34395k;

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
                return RoomMasterTable.f6904c;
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
            if (f34392m != null) {
                return f34392m;
            }
            f34392m = new TreeMap(String.CASE_INSENSITIVE_ORDER);
            f34392m.put("OMX.Nvidia.h264.decode", 800);
            f34392m.put("OMX.Nvidia.h264.decode.secure", Integer.valueOf((int) f34387e));
            f34392m.put("OMX.Intel.hw_vd.h264", Integer.valueOf((int) IMediaPlayer.f34358F));
            f34392m.put("OMX.Intel.VideoDecoder.AVC", 800);
            f34392m.put("OMX.qcom.video.decoder.avc", 800);
            f34392m.put("OMX.ittiam.video.decoder.avc", 0);
            f34392m.put("OMX.SEC.avc.dec", 800);
            f34392m.put("OMX.SEC.AVC.Decoder", 799);
            f34392m.put("OMX.SEC.avcdec", 798);
            f34392m.put("OMX.SEC.avc.sw.dec", 200);
            f34392m.put("OMX.Exynos.avc.dec", 800);
            f34392m.put("OMX.Exynos.AVC.Decoder", 799);
            f34392m.put("OMX.k3.video.decoder.avc", 800);
            f34392m.put("OMX.IMG.MSVDX.Decoder.AVC", 800);
            f34392m.put("OMX.TI.DUCATI1.VIDEO.DECODER", 800);
            f34392m.put("OMX.rk.video_decoder.avc", 800);
            f34392m.put("OMX.amlogic.avc.decoder.awesome", 800);
            f34392m.put("OMX.MARVELL.VIDEO.HW.CODA7542DECODER", 800);
            f34392m.put("OMX.MARVELL.VIDEO.H264DECODER", 200);
            f34392m.remove("OMX.Action.Video.Decoder");
            f34392m.remove("OMX.allwinner.video.decoder.avc");
            f34392m.remove("OMX.BRCM.vc4.decoder.avc");
            f34392m.remove("OMX.brcm.video.h264.hw.decoder");
            f34392m.remove("OMX.brcm.video.h264.decoder");
            f34392m.remove("OMX.cosmo.video.decoder.avc");
            f34392m.remove("OMX.duos.h264.decoder");
            f34392m.remove("OMX.hantro.81x0.video.decoder");
            f34392m.remove("OMX.hantro.G1.video.decoder");
            f34392m.remove("OMX.hisi.video.decoder");
            f34392m.remove("OMX.LG.decoder.video.avc");
            f34392m.remove("OMX.MS.AVC.Decoder");
            f34392m.remove("OMX.RENESAS.VIDEO.DECODER.H264");
            f34392m.remove("OMX.RTK.video.decoder");
            f34392m.remove("OMX.sprd.h264.decoder");
            f34392m.remove("OMX.ST.VFM.H264Dec");
            f34392m.remove("OMX.vpu.video_decoder.avc");
            f34392m.remove("OMX.WMT.decoder.avc");
            f34392m.remove("OMX.bluestacks.hw.decoder");
            f34392m.put("OMX.google.h264.decoder", 200);
            f34392m.put("OMX.google.h264.lc.decoder", 200);
            f34392m.put("OMX.k3.ffmpeg.decoder", 200);
            f34392m.put("OMX.ffmpeg.video.decoder", 200);
            f34392m.put("OMX.sprd.soft.h264.decoder", 200);
            return f34392m;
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
        boolean startsWith = lowerCase.startsWith("omx.");
        int i = f34386d;
        if (!startsWith) {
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
        hVar.f34393i = mediaCodecInfo;
        hVar.f34394j = i;
        hVar.f34395k = str;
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
                MediaCodecInfo.CodecCapabilities capabilitiesForType = this.f34393i.getCapabilitiesForType(str);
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
                Log.i(f34391l, String.format(Locale.US, "%s", m178a(i2, i)));
            } catch (Throwable unused) {
                Log.i(f34391l, "profile-level: exception");
            }
        }
    }

    /* renamed from: a */
    public static String m178a(int i, int i2) {
        return String.format(Locale.US, " %s Profile Level %s (%d,%d)", m179a(i), m175b(i2), Integer.valueOf(i), Integer.valueOf(i2));
    }
}
