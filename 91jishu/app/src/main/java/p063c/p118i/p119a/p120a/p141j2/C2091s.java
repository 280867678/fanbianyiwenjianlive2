package p063c.p118i.p119a.p120a.p141j2;

import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.util.Pair;
import com.p380uc.crashsdk.export.LogType;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p124e2.C1768g;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p119a.p120a.p165p2.C2485u;
import p063c.p118i.p119a.p120a.p165p2.C2488x;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: c.i.a.a.j2.s */
/* loaded from: classes.dex */
public final class C2091s {

    /* renamed from: a */
    public final String f9102a;

    /* renamed from: b */
    public final String f9103b;

    /* renamed from: c */
    public final String f9104c;

    /* renamed from: d */
    public final MediaCodecInfo.CodecCapabilities f9105d;

    /* renamed from: e */
    public final boolean f9106e;

    /* renamed from: f */
    public final boolean f9107f;

    /* renamed from: g */
    public final boolean f9108g;

    /* renamed from: h */
    public final boolean f9109h;

    /* renamed from: i */
    public final boolean f9110i;

    /* renamed from: j */
    public final boolean f9111j;

    /* renamed from: k */
    private final boolean f9112k;

    C2091s(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        this.f9102a = (String) C2445f.m17560e(str);
        this.f9103b = str2;
        this.f9104c = str3;
        this.f9105d = codecCapabilities;
        this.f9109h = z;
        this.f9110i = z2;
        this.f9111j = z3;
        this.f9106e = z4;
        this.f9107f = z5;
        this.f9108g = z6;
        this.f9112k = C2488x.m17269s(str2);
    }

    /* renamed from: A */
    public static C2091s m18818A(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        return new C2091s(str, str2, str3, codecCapabilities, z, z2, z3, !z4 && codecCapabilities != null && m18810h(codecCapabilities) && !m18793y(str), codecCapabilities != null && m18800r(codecCapabilities), z5 || (codecCapabilities != null && m18802p(codecCapabilities)));
    }

    /* renamed from: a */
    private static int m18817a(String str, String str2, int i) {
        if (i > 1 || ((C2476p0.f10472a >= 26 && i > 0) || "audio/mpeg".equals(str2) || "audio/3gpp".equals(str2) || "audio/amr-wb".equals(str2) || "audio/mp4a-latm".equals(str2) || "audio/vorbis".equals(str2) || "audio/opus".equals(str2) || "audio/raw".equals(str2) || "audio/flac".equals(str2) || "audio/g711-alaw".equals(str2) || "audio/g711-mlaw".equals(str2) || "audio/gsm".equals(str2))) {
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
        C2485u.m17296h("MediaCodecInfo", sb.toString());
        return i2;
    }

    /* renamed from: c */
    private static Point m18815c(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        return new Point(C2476p0.m17383k(i, widthAlignment) * widthAlignment, C2476p0.m17383k(i2, heightAlignment) * heightAlignment);
    }

    /* renamed from: d */
    private static boolean m18814d(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2, double d) {
        Point m18815c = m18815c(videoCapabilities, i, i2);
        int i3 = m18815c.x;
        int i4 = m18815c.y;
        return (d == -1.0d || d < 1.0d) ? videoCapabilities.isSizeSupported(i3, i4) : videoCapabilities.areSizeAndRateSupported(i3, i4, Math.floor(d));
    }

    /* renamed from: f */
    private static MediaCodecInfo.CodecProfileLevel[] m18812f(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        int intValue = (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) ? 0 : videoCapabilities.getBitrateRange().getUpper().intValue();
        int i = intValue >= 180000000 ? 1024 : intValue >= 120000000 ? IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED : intValue >= 60000000 ? LogType.UNEXP : intValue >= 30000000 ? 128 : intValue >= 18000000 ? 64 : intValue >= 12000000 ? 32 : intValue >= 7200000 ? 16 : intValue >= 3600000 ? 8 : intValue >= 1800000 ? 4 : intValue >= 800000 ? 2 : 1;
        MediaCodecInfo.CodecProfileLevel codecProfileLevel = new MediaCodecInfo.CodecProfileLevel();
        codecProfileLevel.profile = 1;
        codecProfileLevel.level = i;
        return new MediaCodecInfo.CodecProfileLevel[]{codecProfileLevel};
    }

    /* renamed from: h */
    private static boolean m18810h(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return C2476p0.f10472a >= 19 && m18809i(codecCapabilities);
    }

    /* renamed from: i */
    private static boolean m18809i(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("adaptive-playback");
    }

    /* renamed from: p */
    private static boolean m18802p(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return C2476p0.f10472a >= 21 && m18801q(codecCapabilities);
    }

    /* renamed from: q */
    private static boolean m18801q(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("secure-playback");
    }

    /* renamed from: r */
    private static boolean m18800r(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return C2476p0.f10472a >= 21 && m18799s(codecCapabilities);
    }

    /* renamed from: s */
    private static boolean m18799s(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("tunneled-playback");
    }

    /* renamed from: u */
    private void m18797u(String str) {
        String str2 = this.f9102a;
        String str3 = this.f9103b;
        String str4 = C2476p0.f10476e;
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
        C2485u.m17302b("MediaCodecInfo", sb.toString());
    }

    /* renamed from: v */
    private void m18796v(String str) {
        String str2 = this.f9102a;
        String str3 = this.f9103b;
        String str4 = C2476p0.f10476e;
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
        C2485u.m17302b("MediaCodecInfo", sb.toString());
    }

    /* renamed from: w */
    private static boolean m18795w(String str) {
        return "audio/opus".equals(str);
    }

    /* renamed from: x */
    private static boolean m18794x(String str) {
        return C2476p0.f10475d.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(str);
    }

    /* renamed from: y */
    private static boolean m18793y(String str) {
        if (C2476p0.f10472a <= 22) {
            String str2 = C2476p0.f10475d;
            if (("ODROID-XU3".equals(str2) || "Nexus 10".equals(str2)) && ("OMX.Exynos.AVC.Decoder".equals(str) || "OMX.Exynos.AVC.Decoder.secure".equals(str))) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: z */
    private static final boolean m18792z(String str) {
        return !"OMX.MTK.VIDEO.DECODER.HEVC".equals(str) || !"mcv5a".equals(C2476p0.f10473b);
    }

    /* renamed from: b */
    public Point m18816b(int i, int i2) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f9105d;
        if (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) {
            return null;
        }
        return m18815c(videoCapabilities, i, i2);
    }

    /* renamed from: e */
    public C1768g m18813e(C2521v0 c2521v0, C2521v0 c2521v02) {
        int i = !C2476p0.m17401b(c2521v0.f10668l, c2521v02.f10668l) ? 8 : 0;
        if (this.f9112k) {
            if (c2521v0.f10676t != c2521v02.f10676t) {
                i |= 1024;
            }
            if (!this.f9106e && (c2521v0.f10673q != c2521v02.f10673q || c2521v0.f10674r != c2521v02.f10674r)) {
                i |= IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED;
            }
            if (!C2476p0.m17401b(c2521v0.f10680x, c2521v02.f10680x)) {
                i |= IjkMediaMeta.FF_PROFILE_H264_INTRA;
            }
            if (m18794x(this.f9102a) && !c2521v0.m17048E(c2521v02)) {
                i |= 2;
            }
            if (i == 0) {
                return new C1768g(this.f9102a, c2521v0, c2521v02, c2521v0.m17048E(c2521v02) ? 3 : 2, 0);
            }
        } else {
            if (c2521v0.f10681y != c2521v02.f10681y) {
                i |= 4096;
            }
            if (c2521v0.f10682z != c2521v02.f10682z) {
                i |= 8192;
            }
            if (c2521v0.f10651A != c2521v02.f10651A) {
                i |= 16384;
            }
            if (i == 0 && "audio/mp4a-latm".equals(this.f9103b)) {
                Pair<Integer, Integer> m18702l = C2095v.m18702l(c2521v0);
                Pair<Integer, Integer> m18702l2 = C2095v.m18702l(c2521v02);
                if (m18702l != null && m18702l2 != null) {
                    int intValue = ((Integer) m18702l.first).intValue();
                    int intValue2 = ((Integer) m18702l2.first).intValue();
                    if (intValue == 42 && intValue2 == 42) {
                        return new C1768g(this.f9102a, c2521v0, c2521v02, 3, 0);
                    }
                }
            }
            if (!c2521v0.m17048E(c2521v02)) {
                i |= 32;
            }
            if (m18795w(this.f9103b)) {
                i |= 2;
            }
            if (i == 0) {
                return new C1768g(this.f9102a, c2521v0, c2521v02, 1, 0);
            }
        }
        return new C1768g(this.f9102a, c2521v0, c2521v02, 0, i);
    }

    /* renamed from: g */
    public MediaCodecInfo.CodecProfileLevel[] m18811g() {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f9105d;
        return (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) ? new MediaCodecInfo.CodecProfileLevel[0] : codecProfileLevelArr;
    }

    /* renamed from: j */
    public boolean m18808j(int i) {
        String sb;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f9105d;
        if (codecCapabilities == null) {
            sb = "channelCount.caps";
        } else {
            MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
            if (audioCapabilities == null) {
                sb = "channelCount.aCaps";
            } else if (m18817a(this.f9102a, this.f9103b, audioCapabilities.getMaxInputChannelCount()) >= i) {
                return true;
            } else {
                StringBuilder sb2 = new StringBuilder(33);
                sb2.append("channelCount.support, ");
                sb2.append(i);
                sb = sb2.toString();
            }
        }
        m18796v(sb);
        return false;
    }

    /* renamed from: k */
    public boolean m18807k(int i) {
        String sb;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f9105d;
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
        m18796v(sb);
        return false;
    }

    /* renamed from: l */
    public boolean m18806l(C2521v0 c2521v0) {
        String m17281g;
        String str;
        StringBuilder sb;
        String str2;
        String str3 = c2521v0.f10665i;
        if (str3 == null || this.f9103b == null || (m17281g = C2488x.m17281g(str3)) == null) {
            return true;
        }
        if (!this.f9103b.equals(m17281g)) {
            str = c2521v0.f10665i;
            sb = new StringBuilder(String.valueOf(str).length() + 13 + m17281g.length());
            str2 = "codec.mime ";
        } else {
            Pair<Integer, Integer> m18702l = C2095v.m18702l(c2521v0);
            if (m18702l == null) {
                return true;
            }
            int intValue = ((Integer) m18702l.first).intValue();
            int intValue2 = ((Integer) m18702l.second).intValue();
            if (!this.f9112k && intValue != 42) {
                return true;
            }
            MediaCodecInfo.CodecProfileLevel[] m18811g = m18811g();
            if (C2476p0.f10472a <= 23 && "video/x-vnd.on2.vp9".equals(this.f9103b) && m18811g.length == 0) {
                m18811g = m18812f(this.f9105d);
            }
            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : m18811g) {
                if (codecProfileLevel.profile == intValue && codecProfileLevel.level >= intValue2) {
                    return true;
                }
            }
            str = c2521v0.f10665i;
            sb = new StringBuilder(String.valueOf(str).length() + 22 + m17281g.length());
            str2 = "codec.profileLevel, ";
        }
        sb.append(str2);
        sb.append(str);
        sb.append(", ");
        sb.append(m17281g);
        m18796v(sb.toString());
        return false;
    }

    /* renamed from: m */
    public boolean m18805m(C2521v0 c2521v0) {
        int i;
        boolean z = false;
        if (!m18806l(c2521v0)) {
            return false;
        }
        if (!this.f9112k) {
            if (C2476p0.f10472a >= 21) {
                int i2 = c2521v0.f10682z;
                if (i2 != -1 && !m18807k(i2)) {
                    return false;
                }
                int i3 = c2521v0.f10681y;
                if (i3 != -1 && !m18808j(i3)) {
                    return false;
                }
            }
            return true;
        }
        int i4 = c2521v0.f10673q;
        if (i4 <= 0 || (i = c2521v0.f10674r) <= 0) {
            return true;
        }
        if (C2476p0.f10472a >= 21) {
            return m18798t(i4, i, c2521v0.f10675s);
        }
        if (i4 * i <= C2095v.m18718I()) {
            z = true;
        }
        if (!z) {
            int i5 = c2521v0.f10673q;
            int i6 = c2521v0.f10674r;
            StringBuilder sb = new StringBuilder(40);
            sb.append("legacyFrameSize, ");
            sb.append(i5);
            sb.append("x");
            sb.append(i6);
            m18796v(sb.toString());
        }
        return z;
    }

    /* renamed from: n */
    public boolean m18804n() {
        if (C2476p0.f10472a >= 29 && "video/x-vnd.on2.vp9".equals(this.f9103b)) {
            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : m18811g()) {
                if (codecProfileLevel.profile == 16384) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: o */
    public boolean m18803o(C2521v0 c2521v0) {
        if (this.f9112k) {
            return this.f9106e;
        }
        Pair<Integer, Integer> m18702l = C2095v.m18702l(c2521v0);
        return m18702l != null && ((Integer) m18702l.first).intValue() == 42;
    }

    /* renamed from: t */
    public boolean m18798t(int i, int i2, double d) {
        String sb;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f9105d;
        if (codecCapabilities == null) {
            sb = "sizeAndRate.caps";
        } else {
            MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
            if (videoCapabilities == null) {
                sb = "sizeAndRate.vCaps";
            } else if (m18814d(videoCapabilities, i, i2, d)) {
                return true;
            } else {
                if (i < i2 && m18792z(this.f9102a) && m18814d(videoCapabilities, i2, i, d)) {
                    StringBuilder sb2 = new StringBuilder(69);
                    sb2.append("sizeAndRate.rotated, ");
                    sb2.append(i);
                    sb2.append("x");
                    sb2.append(i2);
                    sb2.append("x");
                    sb2.append(d);
                    m18797u(sb2.toString());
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
        m18796v(sb);
        return false;
    }

    public String toString() {
        return this.f9102a;
    }
}
