package p063c.p118i.p119a.p120a.p141j2;

import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.util.Pair;
import com.p381uc.crashsdk.export.LogType;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p124e2.C1750g;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p119a.p120a.p165p2.C2467u;
import p063c.p118i.p119a.p120a.p165p2.C2470x;
import p485tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: c.i.a.a.j2.s */
/* loaded from: classes.dex */
public final class C2073s {

    /* renamed from: a */
    public final String f9096a;

    /* renamed from: b */
    public final String f9097b;

    /* renamed from: c */
    public final String f9098c;

    /* renamed from: d */
    public final MediaCodecInfo.CodecCapabilities f9099d;

    /* renamed from: e */
    public final boolean f9100e;

    /* renamed from: f */
    public final boolean f9101f;

    /* renamed from: g */
    public final boolean f9102g;

    /* renamed from: h */
    public final boolean f9103h;

    /* renamed from: i */
    public final boolean f9104i;

    /* renamed from: j */
    public final boolean f9105j;

    /* renamed from: k */
    private final boolean f9106k;

    C2073s(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        this.f9096a = (String) C2427f.m11766e(str);
        this.f9097b = str2;
        this.f9098c = str3;
        this.f9099d = codecCapabilities;
        this.f9103h = z;
        this.f9104i = z2;
        this.f9105j = z3;
        this.f9100e = z4;
        this.f9101f = z5;
        this.f9102g = z6;
        this.f9106k = C2470x.m12081s(str2);
    }

    /* renamed from: A */
    public static C2073s m9976A(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        return new C2073s(str, str2, str3, codecCapabilities, z, z2, z3, !z4 && codecCapabilities != null && m9981h(codecCapabilities) && !m9991y(str), codecCapabilities != null && m9985r(codecCapabilities), z5 || (codecCapabilities != null && m9983p(codecCapabilities)));
    }

    /* renamed from: a */
    private static int m9977a(String str, String str2, int i) {
        if (i > 1 || ((C2458p0.f10466a >= 26 && i > 0) || "audio/mpeg".equals(str2) || "audio/3gpp".equals(str2) || "audio/amr-wb".equals(str2) || "audio/mp4a-latm".equals(str2) || "audio/vorbis".equals(str2) || "audio/opus".equals(str2) || "audio/raw".equals(str2) || "audio/flac".equals(str2) || "audio/g711-alaw".equals(str2) || "audio/g711-mlaw".equals(str2) || "audio/gsm".equals(str2))) {
            return i;
        }
        int i2 = "audio/ac3".equals(str2) ? 6 : "audio/eac3".equals(str2) ? 16 : 30;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 59);
        sb.append("AssumedMaxChannelAdjustment: ");
        sb.append(str);
        sb.append(", [");
        sb.append(i);
        sb.append(" to ");
        sb.append(i2);
        sb.append("]");
        C2467u.m12054h("MediaCodecInfo", sb.toString());
        return i2;
    }

    /* renamed from: c */
    private static Point m9978c(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        return new Point(C2458p0.m11966k(i, widthAlignment) * widthAlignment, C2458p0.m11966k(i2, heightAlignment) * heightAlignment);
    }

    /* renamed from: d */
    private static boolean m9979d(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2, double d) {
        Point m9978c = m9978c(videoCapabilities, i, i2);
        int i3 = m9978c.x;
        int i4 = m9978c.y;
        return (d == -1.0d || d < 1.0d) ? videoCapabilities.isSizeSupported(i3, i4) : videoCapabilities.areSizeAndRateSupported(i3, i4, Math.floor(d));
    }

    /* renamed from: f */
    private static MediaCodecInfo.CodecProfileLevel[] m9980f(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        int intValue = (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) ? 0 : videoCapabilities.getBitrateRange().getUpper().intValue();
        int i = intValue >= 180000000 ? 1024 : intValue >= 120000000 ? IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED : intValue >= 60000000 ? LogType.UNEXP : intValue >= 30000000 ? 128 : intValue >= 18000000 ? 64 : intValue >= 12000000 ? 32 : intValue >= 7200000 ? 16 : intValue >= 3600000 ? 8 : intValue >= 1800000 ? 4 : intValue >= 800000 ? 2 : 1;
        MediaCodecInfo.CodecProfileLevel codecProfileLevel = new MediaCodecInfo.CodecProfileLevel();
        codecProfileLevel.profile = 1;
        codecProfileLevel.level = i;
        return new MediaCodecInfo.CodecProfileLevel[]{codecProfileLevel};
    }

    /* renamed from: h */
    private static boolean m9981h(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return C2458p0.f10466a >= 19 && m9982i(codecCapabilities);
    }

    /* renamed from: i */
    private static boolean m9982i(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("adaptive-playback");
    }

    /* renamed from: p */
    private static boolean m9983p(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return C2458p0.f10466a >= 21 && m9984q(codecCapabilities);
    }

    /* renamed from: q */
    private static boolean m9984q(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("secure-playback");
    }

    /* renamed from: r */
    private static boolean m9985r(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return C2458p0.f10466a >= 21 && m9986s(codecCapabilities);
    }

    /* renamed from: s */
    private static boolean m9986s(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("tunneled-playback");
    }

    /* renamed from: u */
    private void m9987u(String str) {
        String str2 = this.f9096a;
        String str3 = this.f9097b;
        String str4 = C2458p0.f10470e;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 25 + String.valueOf(str2).length() + String.valueOf(str3).length() + String.valueOf(str4).length());
        sb.append("AssumedSupport [");
        sb.append(str);
        sb.append("] [");
        sb.append(str2);
        sb.append(", ");
        sb.append(str3);
        sb.append("] [");
        sb.append(str4);
        sb.append("]");
        C2467u.m12048b("MediaCodecInfo", sb.toString());
    }

    /* renamed from: v */
    private void m9988v(String str) {
        String str2 = this.f9096a;
        String str3 = this.f9097b;
        String str4 = C2458p0.f10470e;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 20 + String.valueOf(str2).length() + String.valueOf(str3).length() + String.valueOf(str4).length());
        sb.append("NoSupport [");
        sb.append(str);
        sb.append("] [");
        sb.append(str2);
        sb.append(", ");
        sb.append(str3);
        sb.append("] [");
        sb.append(str4);
        sb.append("]");
        C2467u.m12048b("MediaCodecInfo", sb.toString());
    }

    /* renamed from: w */
    private static boolean m9989w(String str) {
        return "audio/opus".equals(str);
    }

    /* renamed from: x */
    private static boolean m9990x(String str) {
        return C2458p0.f10469d.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(str);
    }

    /* renamed from: y */
    private static boolean m9991y(String str) {
        if (C2458p0.f10466a <= 22) {
            String str2 = C2458p0.f10469d;
            if (("ODROID-XU3".equals(str2) || "Nexus 10".equals(str2)) && ("OMX.Exynos.AVC.Decoder".equals(str) || "OMX.Exynos.AVC.Decoder.secure".equals(str))) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: z */
    private static final boolean m9992z(String str) {
        return !"OMX.MTK.VIDEO.DECODER.HEVC".equals(str) || !"mcv5a".equals(C2458p0.f10467b);
    }

    /* renamed from: b */
    public Point mo7919b(int i, int i2) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f9099d;
        if (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) {
            return null;
        }
        return m9978c(videoCapabilities, i, i2);
    }

    /* renamed from: e */
    public C1750g mo7920e(C2503v0 c2503v0, C2503v0 c2503v02) {
        int i = !C2458p0.m11948b(c2503v0.f10662l, c2503v02.f10662l) ? 8 : 0;
        if (this.f9106k) {
            if (c2503v0.f10670t != c2503v02.f10670t) {
                i |= 1024;
            }
            if (!this.f9100e && (c2503v0.f10667q != c2503v02.f10667q || c2503v0.f10668r != c2503v02.f10668r)) {
                i |= IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED;
            }
            if (!C2458p0.m11948b(c2503v0.f10674x, c2503v02.f10674x)) {
                i |= IjkMediaMeta.FF_PROFILE_H264_INTRA;
            }
            if (m9990x(this.f9096a) && !c2503v0.mo9038E(c2503v02)) {
                i |= 2;
            }
            if (i == 0) {
                return new C1750g(this.f9096a, c2503v0, c2503v02, c2503v0.mo9038E(c2503v02) ? 3 : 2, 0);
            }
        } else {
            if (c2503v0.f10675y != c2503v02.f10675y) {
                i |= 4096;
            }
            if (c2503v0.f10676z != c2503v02.f10676z) {
                i |= 8192;
            }
            if (c2503v0.f10645A != c2503v02.f10645A) {
                i |= 16384;
            }
            if (i == 0 && "audio/mp4a-latm".equals(this.f9097b)) {
                Pair<Integer, Integer> m10122l = C2077v.m10122l(c2503v0);
                Pair<Integer, Integer> m10122l2 = C2077v.m10122l(c2503v02);
                if (m10122l != null && m10122l2 != null) {
                    int intValue = ((Integer) m10122l.first).intValue();
                    int intValue2 = ((Integer) m10122l2.first).intValue();
                    if (intValue == 42 && intValue2 == 42) {
                        return new C1750g(this.f9096a, c2503v0, c2503v02, 3, 0);
                    }
                }
            }
            if (!c2503v0.mo9038E(c2503v02)) {
                i |= 32;
            }
            if (m9989w(this.f9097b)) {
                i |= 2;
            }
            if (i == 0) {
                return new C1750g(this.f9096a, c2503v0, c2503v02, 1, 0);
            }
        }
        return new C1750g(this.f9096a, c2503v0, c2503v02, 0, i);
    }

    /* renamed from: g */
    public MediaCodecInfo.CodecProfileLevel[] mo7921g() {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f9099d;
        return (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) ? new MediaCodecInfo.CodecProfileLevel[0] : codecProfileLevelArr;
    }

    /* renamed from: j */
    public boolean mo7922j(int i) {
        String sb;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f9099d;
        if (codecCapabilities == null) {
            sb = "channelCount.caps";
        } else {
            MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
            if (audioCapabilities == null) {
                sb = "channelCount.aCaps";
            } else if (m9977a(this.f9096a, this.f9097b, audioCapabilities.getMaxInputChannelCount()) >= i) {
                return true;
            } else {
                StringBuilder sb2 = new StringBuilder(33);
                sb2.append("channelCount.support, ");
                sb2.append(i);
                sb = sb2.toString();
            }
        }
        m9988v(sb);
        return false;
    }

    /* renamed from: k */
    public boolean mo7923k(int i) {
        String sb;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f9099d;
        if (codecCapabilities == null) {
            sb = "sampleRate.caps";
        } else {
            MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
            if (audioCapabilities == null) {
                sb = "sampleRate.aCaps";
            } else if (audioCapabilities.isSampleRateSupported(i)) {
                return true;
            } else {
                StringBuilder sb2 = new StringBuilder(31);
                sb2.append("sampleRate.support, ");
                sb2.append(i);
                sb = sb2.toString();
            }
        }
        m9988v(sb);
        return false;
    }

    /* renamed from: l */
    public boolean mo7924l(C2503v0 c2503v0) {
        String m12069g;
        String str;
        StringBuilder sb;
        String str2;
        String str3 = c2503v0.f10659i;
        if (str3 == null || this.f9097b == null || (m12069g = C2470x.m12069g(str3)) == null) {
            return true;
        }
        if (!this.f9097b.equals(m12069g)) {
            str = c2503v0.f10659i;
            sb = new StringBuilder(String.valueOf(str).length() + 13 + m12069g.length());
            str2 = "codec.mime ";
        } else {
            Pair<Integer, Integer> m10122l = C2077v.m10122l(c2503v0);
            if (m10122l == null) {
                return true;
            }
            int intValue = ((Integer) m10122l.first).intValue();
            int intValue2 = ((Integer) m10122l.second).intValue();
            if (!this.f9106k && intValue != 42) {
                return true;
            }
            MediaCodecInfo.CodecProfileLevel[] mo7921g = mo7921g();
            if (C2458p0.f10466a <= 23 && "video/x-vnd.on2.vp9".equals(this.f9097b) && mo7921g.length == 0) {
                mo7921g = m9980f(this.f9099d);
            }
            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : mo7921g) {
                if (codecProfileLevel.profile == intValue && codecProfileLevel.level >= intValue2) {
                    return true;
                }
            }
            str = c2503v0.f10659i;
            sb = new StringBuilder(String.valueOf(str).length() + 22 + m12069g.length());
            str2 = "codec.profileLevel, ";
        }
        sb.append(str2);
        sb.append(str);
        sb.append(", ");
        sb.append(m12069g);
        m9988v(sb.toString());
        return false;
    }

    /* renamed from: m */
    public boolean mo7925m(C2503v0 c2503v0) {
        int i;
        boolean z = false;
        if (!mo7924l(c2503v0)) {
            return false;
        }
        if (!this.f9106k) {
            if (C2458p0.f10466a >= 21) {
                int i2 = c2503v0.f10676z;
                if (i2 != -1 && !mo7923k(i2)) {
                    return false;
                }
                int i3 = c2503v0.f10675y;
                if (i3 != -1 && !mo7922j(i3)) {
                    return false;
                }
            }
            return true;
        }
        int i4 = c2503v0.f10667q;
        if (i4 <= 0 || (i = c2503v0.f10668r) <= 0) {
            return true;
        }
        if (C2458p0.f10466a >= 21) {
            return mo7928t(i4, i, c2503v0.f10669s);
        }
        if (i4 * i <= C2077v.m10106I()) {
            z = true;
        }
        if (!z) {
            int i5 = c2503v0.f10667q;
            int i6 = c2503v0.f10668r;
            StringBuilder sb = new StringBuilder(40);
            sb.append("legacyFrameSize, ");
            sb.append(i5);
            sb.append("x");
            sb.append(i6);
            m9988v(sb.toString());
        }
        return z;
    }

    /* renamed from: n */
    public boolean mo7926n() {
        if (C2458p0.f10466a >= 29 && "video/x-vnd.on2.vp9".equals(this.f9097b)) {
            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : mo7921g()) {
                if (codecProfileLevel.profile == 16384) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: o */
    public boolean mo7927o(C2503v0 c2503v0) {
        if (this.f9106k) {
            return this.f9100e;
        }
        Pair<Integer, Integer> m10122l = C2077v.m10122l(c2503v0);
        return m10122l != null && ((Integer) m10122l.first).intValue() == 42;
    }

    /* renamed from: t */
    public boolean mo7928t(int i, int i2, double d) {
        String sb;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f9099d;
        if (codecCapabilities == null) {
            sb = "sizeAndRate.caps";
        } else {
            MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
            if (videoCapabilities == null) {
                sb = "sizeAndRate.vCaps";
            } else if (m9979d(videoCapabilities, i, i2, d)) {
                return true;
            } else {
                if (i < i2 && m9992z(this.f9096a) && m9979d(videoCapabilities, i2, i, d)) {
                    StringBuilder sb2 = new StringBuilder(69);
                    sb2.append("sizeAndRate.rotated, ");
                    sb2.append(i);
                    sb2.append("x");
                    sb2.append(i2);
                    sb2.append("x");
                    sb2.append(d);
                    m9987u(sb2.toString());
                    return true;
                }
                StringBuilder sb3 = new StringBuilder(69);
                sb3.append("sizeAndRate.support, ");
                sb3.append(i);
                sb3.append("x");
                sb3.append(i2);
                sb3.append("x");
                sb3.append(d);
                sb = sb3.toString();
            }
        }
        m9988v(sb);
        return false;
    }

    public String toString() {
        return this.f9096a;
    }
}
