package tv.danmaku.ijk.media.player;

import android.annotation.TargetApi;
import android.media.MediaCodecInfo;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import androidx.room.r1;
import com.niming.weipa.model.PayType;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;

/* compiled from: IjkMediaCodecInfo.java */
/* loaded from: classes2.dex */
public class h {

    /* renamed from: d  reason: collision with root package name */
    private static final String f10675d = "IjkMediaCodecInfo";
    public static final int e = 1000;
    public static final int f = 800;
    public static final int g = 700;
    public static final int h = 600;
    public static final int i = 300;
    public static final int j = 200;
    public static final int k = 100;
    public static final int l = 0;
    private static Map<String, Integer> m;

    /* renamed from: a  reason: collision with root package name */
    public MediaCodecInfo f10676a;

    /* renamed from: b  reason: collision with root package name */
    public int f10677b = 0;

    /* renamed from: c  reason: collision with root package name */
    public String f10678c;

    public static String a(int i2) {
        if (i2 == 1) {
            return "1";
        }
        if (i2 == 2) {
            return "1b";
        }
        switch (i2) {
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
                return r1.e;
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

    private static synchronized Map<String, Integer> a() {
        synchronized (h.class) {
            if (m != null) {
                return m;
            }
            m = new TreeMap(String.CASE_INSENSITIVE_ORDER);
            m.put("OMX.Nvidia.h264.decode", 800);
            m.put("OMX.Nvidia.h264.decode.secure", Integer.valueOf((int) i));
            m.put("OMX.Intel.hw_vd.h264", Integer.valueOf((int) d.O));
            m.put("OMX.Intel.VideoDecoder.AVC", 800);
            m.put("OMX.qcom.video.decoder.avc", 800);
            m.put("OMX.ittiam.video.decoder.avc", 0);
            m.put("OMX.SEC.avc.dec", 800);
            m.put("OMX.SEC.AVC.Decoder", 799);
            m.put("OMX.SEC.avcdec", 798);
            m.put("OMX.SEC.avc.sw.dec", 200);
            m.put("OMX.Exynos.avc.dec", 800);
            m.put("OMX.Exynos.AVC.Decoder", 799);
            m.put("OMX.k3.video.decoder.avc", 800);
            m.put("OMX.IMG.MSVDX.Decoder.AVC", 800);
            m.put("OMX.TI.DUCATI1.VIDEO.DECODER", 800);
            m.put("OMX.rk.video_decoder.avc", 800);
            m.put("OMX.amlogic.avc.decoder.awesome", 800);
            m.put("OMX.MARVELL.VIDEO.HW.CODA7542DECODER", 800);
            m.put("OMX.MARVELL.VIDEO.H264DECODER", 200);
            m.remove("OMX.Action.Video.Decoder");
            m.remove("OMX.allwinner.video.decoder.avc");
            m.remove("OMX.BRCM.vc4.decoder.avc");
            m.remove("OMX.brcm.video.h264.hw.decoder");
            m.remove("OMX.brcm.video.h264.decoder");
            m.remove("OMX.cosmo.video.decoder.avc");
            m.remove("OMX.duos.h264.decoder");
            m.remove("OMX.hantro.81x0.video.decoder");
            m.remove("OMX.hantro.G1.video.decoder");
            m.remove("OMX.hisi.video.decoder");
            m.remove("OMX.LG.decoder.video.avc");
            m.remove("OMX.MS.AVC.Decoder");
            m.remove("OMX.RENESAS.VIDEO.DECODER.H264");
            m.remove("OMX.RTK.video.decoder");
            m.remove("OMX.sprd.h264.decoder");
            m.remove("OMX.ST.VFM.H264Dec");
            m.remove("OMX.vpu.video_decoder.avc");
            m.remove("OMX.WMT.decoder.avc");
            m.remove("OMX.bluestacks.hw.decoder");
            m.put("OMX.google.h264.decoder", 200);
            m.put("OMX.google.h264.lc.decoder", 200);
            m.put("OMX.k3.ffmpeg.decoder", 200);
            m.put("OMX.ffmpeg.video.decoder", 200);
            m.put("OMX.sprd.soft.h264.decoder", 200);
            return m;
        }
    }

    public static String b(int i2) {
        return i2 != 1 ? i2 != 2 ? i2 != 4 ? i2 != 8 ? i2 != 16 ? i2 != 32 ? i2 != 64 ? "Unknown" : "High444" : "High422" : "High10" : "High" : "Extends" : "Main" : "Baseline";
    }

    @TargetApi(16)
    public static h a(MediaCodecInfo mediaCodecInfo, String str) {
        if (mediaCodecInfo == null || Build.VERSION.SDK_INT < 16) {
            return null;
        }
        String name = mediaCodecInfo.getName();
        if (TextUtils.isEmpty(name)) {
            return null;
        }
        String lowerCase = name.toLowerCase(Locale.US);
        int i2 = 600;
        if (!lowerCase.startsWith("omx.")) {
            i2 = 100;
        } else if (!lowerCase.startsWith("omx.pv") && !lowerCase.startsWith("omx.google.") && !lowerCase.startsWith("omx.ffmpeg.") && !lowerCase.startsWith("omx.k3.ffmpeg.") && !lowerCase.startsWith("omx.avcodec.")) {
            if (!lowerCase.startsWith("omx.ittiam.")) {
                if (!lowerCase.startsWith("omx.mtk.")) {
                    Integer num = a().get(lowerCase);
                    if (num != null) {
                        i2 = num.intValue();
                    } else {
                        try {
                            if (mediaCodecInfo.getCapabilitiesForType(str) != null) {
                                i2 = 700;
                            }
                        } catch (Throwable unused) {
                        }
                    }
                } else if (Build.VERSION.SDK_INT >= 18) {
                    i2 = 800;
                }
            }
            i2 = 0;
        } else {
            i2 = 200;
        }
        h hVar = new h();
        hVar.f10676a = mediaCodecInfo;
        hVar.f10677b = i2;
        hVar.f10678c = str;
        return hVar;
    }

    @TargetApi(16)
    public void a(String str) {
        int i2;
        int i3;
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        if (Build.VERSION.SDK_INT >= 16) {
            try {
                MediaCodecInfo.CodecCapabilities capabilitiesForType = this.f10676a.getCapabilitiesForType(str);
                if (capabilitiesForType == null || capabilitiesForType.profileLevels == null) {
                    i3 = 0;
                    i2 = 0;
                } else {
                    i3 = 0;
                    i2 = 0;
                    for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : capabilitiesForType.profileLevels) {
                        if (codecProfileLevel != null) {
                            i3 = Math.max(i3, codecProfileLevel.profile);
                            i2 = Math.max(i2, codecProfileLevel.level);
                        }
                    }
                }
                Log.i(f10675d, String.format(Locale.US, "%s", a(i3, i2)));
            } catch (Throwable unused) {
                Log.i(f10675d, "profile-level: exception");
            }
        }
    }

    public static String a(int i2, int i3) {
        return String.format(Locale.US, " %s Profile Level %s (%d,%d)", b(i2), a(i3), Integer.valueOf(i2), Integer.valueOf(i3));
    }
}
