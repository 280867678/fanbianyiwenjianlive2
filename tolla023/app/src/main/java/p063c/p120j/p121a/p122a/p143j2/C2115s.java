package p063c.p120j.p121a.p122a.p143j2;

import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.util.Pair;
import com.p385uc.crashsdk.export.LogType;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p126e2.C1792g;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p121a.p122a.p167p2.C2509u;
import p063c.p120j.p121a.p122a.p167p2.C2512x;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: c.j.a.a.j2.s */
/* loaded from: classes.dex */
public final class C2115s {

    /* renamed from: a */
    public final String f9130a;

    /* renamed from: b */
    public final String f9131b;

    /* renamed from: c */
    public final String f9132c;

    /* renamed from: d */
    public final MediaCodecInfo.CodecCapabilities f9133d;

    /* renamed from: e */
    public final boolean f9134e;

    /* renamed from: f */
    public final boolean f9135f;

    /* renamed from: g */
    public final boolean f9136g;

    /* renamed from: h */
    public final boolean f9137h;

    /* renamed from: i */
    public final boolean f9138i;

    /* renamed from: j */
    public final boolean f9139j;

    /* renamed from: k */
    private final boolean f9140k;

    C2115s(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        this.f9130a = (String) C2469f.m18567e(str);
        this.f9131b = str2;
        this.f9132c = str3;
        this.f9133d = codecCapabilities;
        this.f9137h = z;
        this.f9138i = z2;
        this.f9139j = z3;
        this.f9134e = z4;
        this.f9135f = z5;
        this.f9136g = z6;
        this.f9140k = C2512x.m18276s(str2);
    }

    /* renamed from: A */
    public static C2115s m19825A(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        return new C2115s(str, str2, str3, codecCapabilities, z, z2, z3, !z4 && codecCapabilities != null && m19817h(codecCapabilities) && !m19800y(str), codecCapabilities != null && m19807r(codecCapabilities), z5 || (codecCapabilities != null && m19809p(codecCapabilities)));
    }

    /* renamed from: a */
    private static int m19824a(String str, String str2, int i) {
        if (i > 1 || ((C2500p0.f10500a >= 26 && i > 0) || "audio/mpeg".equals(str2) || "audio/3gpp".equals(str2) || "audio/amr-wb".equals(str2) || "audio/mp4a-latm".equals(str2) || "audio/vorbis".equals(str2) || "audio/opus".equals(str2) || "audio/raw".equals(str2) || "audio/flac".equals(str2) || "audio/g711-alaw".equals(str2) || "audio/g711-mlaw".equals(str2) || "audio/gsm".equals(str2))) {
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
        C2509u.m18303h("MediaCodecInfo", sb.toString());
        return i2;
    }

    /* renamed from: c */
    private static Point m19822c(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        return new Point(C2500p0.m18390k(i, widthAlignment) * widthAlignment, C2500p0.m18390k(i2, heightAlignment) * heightAlignment);
    }

    /* renamed from: d */
    private static boolean m19821d(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2, double d) {
        Point m19822c = m19822c(videoCapabilities, i, i2);
        int i3 = m19822c.x;
        int i4 = m19822c.y;
        return (d == -1.0d || d < 1.0d) ? videoCapabilities.isSizeSupported(i3, i4) : videoCapabilities.areSizeAndRateSupported(i3, i4, Math.floor(d));
    }

    /* renamed from: f */
    private static MediaCodecInfo.CodecProfileLevel[] m19819f(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        int intValue = (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) ? 0 : videoCapabilities.getBitrateRange().getUpper().intValue();
        int i = intValue >= 180000000 ? 1024 : intValue >= 120000000 ? IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED : intValue >= 60000000 ? LogType.UNEXP : intValue >= 30000000 ? 128 : intValue >= 18000000 ? 64 : intValue >= 12000000 ? 32 : intValue >= 7200000 ? 16 : intValue >= 3600000 ? 8 : intValue >= 1800000 ? 4 : intValue >= 800000 ? 2 : 1;
        MediaCodecInfo.CodecProfileLevel codecProfileLevel = new MediaCodecInfo.CodecProfileLevel();
        codecProfileLevel.profile = 1;
        codecProfileLevel.level = i;
        return new MediaCodecInfo.CodecProfileLevel[]{codecProfileLevel};
    }

    /* renamed from: h */
    private static boolean m19817h(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return C2500p0.f10500a >= 19 && m19816i(codecCapabilities);
    }

    /* renamed from: i */
    private static boolean m19816i(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("adaptive-playback");
    }

    /* renamed from: p */
    private static boolean m19809p(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return C2500p0.f10500a >= 21 && m19808q(codecCapabilities);
    }

    /* renamed from: q */
    private static boolean m19808q(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("secure-playback");
    }

    /* renamed from: r */
    private static boolean m19807r(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return C2500p0.f10500a >= 21 && m19806s(codecCapabilities);
    }

    /* renamed from: s */
    private static boolean m19806s(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("tunneled-playback");
    }

    /* renamed from: u */
    private void m19804u(String str) {
        String str2 = this.f9130a;
        String str3 = this.f9131b;
        String str4 = C2500p0.f10504e;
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
        C2509u.m18309b("MediaCodecInfo", sb.toString());
    }

    /* renamed from: v */
    private void m19803v(String str) {
        String str2 = this.f9130a;
        String str3 = this.f9131b;
        String str4 = C2500p0.f10504e;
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
        C2509u.m18309b("MediaCodecInfo", sb.toString());
    }

    /* renamed from: w */
    private static boolean m19802w(String str) {
        return "audio/opus".equals(str);
    }

    /* renamed from: x */
    private static boolean m19801x(String str) {
        return C2500p0.f10503d.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(str);
    }

    /* renamed from: y */
    private static boolean m19800y(String str) {
        if (C2500p0.f10500a <= 22) {
            String str2 = C2500p0.f10503d;
            if (("ODROID-XU3".equals(str2) || "Nexus 10".equals(str2)) && ("OMX.Exynos.AVC.Decoder".equals(str) || "OMX.Exynos.AVC.Decoder.secure".equals(str))) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: z */
    private static final boolean m19799z(String str) {
        return !"OMX.MTK.VIDEO.DECODER.HEVC".equals(str) || !"mcv5a".equals(C2500p0.f10501b);
    }

    /* renamed from: b */
    public Point m19823b(int i, int i2) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f9133d;
        if (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) {
            return null;
        }
        return m19822c(videoCapabilities, i, i2);
    }

    /* renamed from: e */
    public C1792g m19820e(C2545v0 c2545v0, C2545v0 c2545v02) {
        int i = !C2500p0.m18408b(c2545v0.f10696l, c2545v02.f10696l) ? 8 : 0;
        if (this.f9140k) {
            if (c2545v0.f10704t != c2545v02.f10704t) {
                i |= 1024;
            }
            if (!this.f9134e && (c2545v0.f10701q != c2545v02.f10701q || c2545v0.f10702r != c2545v02.f10702r)) {
                i |= IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED;
            }
            if (!C2500p0.m18408b(c2545v0.f10708x, c2545v02.f10708x)) {
                i |= IjkMediaMeta.FF_PROFILE_H264_INTRA;
            }
            if (m19801x(this.f9130a) && !c2545v0.m18055E(c2545v02)) {
                i |= 2;
            }
            if (i == 0) {
                return new C1792g(this.f9130a, c2545v0, c2545v02, c2545v0.m18055E(c2545v02) ? 3 : 2, 0);
            }
        } else {
            if (c2545v0.f10709y != c2545v02.f10709y) {
                i |= 4096;
            }
            if (c2545v0.f10710z != c2545v02.f10710z) {
                i |= 8192;
            }
            if (c2545v0.f10679A != c2545v02.f10679A) {
                i |= 16384;
            }
            if (i == 0 && "audio/mp4a-latm".equals(this.f9131b)) {
                Pair<Integer, Integer> m19709l = C2119v.m19709l(c2545v0);
                Pair<Integer, Integer> m19709l2 = C2119v.m19709l(c2545v02);
                if (m19709l != null && m19709l2 != null) {
                    int intValue = ((Integer) m19709l.first).intValue();
                    int intValue2 = ((Integer) m19709l2.first).intValue();
                    if (intValue == 42 && intValue2 == 42) {
                        return new C1792g(this.f9130a, c2545v0, c2545v02, 3, 0);
                    }
                }
            }
            if (!c2545v0.m18055E(c2545v02)) {
                i |= 32;
            }
            if (m19802w(this.f9131b)) {
                i |= 2;
            }
            if (i == 0) {
                return new C1792g(this.f9130a, c2545v0, c2545v02, 1, 0);
            }
        }
        return new C1792g(this.f9130a, c2545v0, c2545v02, 0, i);
    }

    /* renamed from: g */
    public MediaCodecInfo.CodecProfileLevel[] m19818g() {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f9133d;
        return (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) ? new MediaCodecInfo.CodecProfileLevel[0] : codecProfileLevelArr;
    }

    /* renamed from: j */
    public boolean m19815j(int i) {
        String sb;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f9133d;
        if (codecCapabilities == null) {
            sb = "channelCount.caps";
        } else {
            MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
            if (audioCapabilities == null) {
                sb = "channelCount.aCaps";
            } else if (m19824a(this.f9130a, this.f9131b, audioCapabilities.getMaxInputChannelCount()) >= i) {
                return true;
            } else {
                StringBuilder sb2 = new StringBuilder(33);
                sb2.append("channelCount.support, ");
                sb2.append(i);
                sb = sb2.toString();
            }
        }
        m19803v(sb);
        return false;
    }

    /* renamed from: k */
    public boolean m19814k(int i) {
        String sb;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f9133d;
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
        m19803v(sb);
        return false;
    }

    /* renamed from: l */
    public boolean m19813l(C2545v0 c2545v0) {
        String m18288g;
        String str;
        StringBuilder sb;
        String str2;
        String str3 = c2545v0.f10693i;
        if (str3 == null || this.f9131b == null || (m18288g = C2512x.m18288g(str3)) == null) {
            return true;
        }
        if (!this.f9131b.equals(m18288g)) {
            str = c2545v0.f10693i;
            sb = new StringBuilder(String.valueOf(str).length() + 13 + m18288g.length());
            str2 = "codec.mime ";
        } else {
            Pair<Integer, Integer> m19709l = C2119v.m19709l(c2545v0);
            if (m19709l == null) {
                return true;
            }
            int intValue = ((Integer) m19709l.first).intValue();
            int intValue2 = ((Integer) m19709l.second).intValue();
            if (!this.f9140k && intValue != 42) {
                return true;
            }
            MediaCodecInfo.CodecProfileLevel[] m19818g = m19818g();
            if (C2500p0.f10500a <= 23 && "video/x-vnd.on2.vp9".equals(this.f9131b) && m19818g.length == 0) {
                m19818g = m19819f(this.f9133d);
            }
            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : m19818g) {
                if (codecProfileLevel.profile == intValue && codecProfileLevel.level >= intValue2) {
                    return true;
                }
            }
            str = c2545v0.f10693i;
            sb = new StringBuilder(String.valueOf(str).length() + 22 + m18288g.length());
            str2 = "codec.profileLevel, ";
        }
        sb.append(str2);
        sb.append(str);
        sb.append(", ");
        sb.append(m18288g);
        m19803v(sb.toString());
        return false;
    }

    /* renamed from: m */
    public boolean m19812m(C2545v0 c2545v0) {
        int i;
        boolean z = false;
        if (!m19813l(c2545v0)) {
            return false;
        }
        if (!this.f9140k) {
            if (C2500p0.f10500a >= 21) {
                int i2 = c2545v0.f10710z;
                if (i2 != -1 && !m19814k(i2)) {
                    return false;
                }
                int i3 = c2545v0.f10709y;
                if (i3 != -1 && !m19815j(i3)) {
                    return false;
                }
            }
            return true;
        }
        int i4 = c2545v0.f10701q;
        if (i4 <= 0 || (i = c2545v0.f10702r) <= 0) {
            return true;
        }
        if (C2500p0.f10500a >= 21) {
            return m19805t(i4, i, c2545v0.f10703s);
        }
        if (i4 * i <= C2119v.m19725I()) {
            z = true;
        }
        if (!z) {
            int i5 = c2545v0.f10701q;
            int i6 = c2545v0.f10702r;
            StringBuilder sb = new StringBuilder(40);
            sb.append("legacyFrameSize, ");
            sb.append(i5);
            sb.append("x");
            sb.append(i6);
            m19803v(sb.toString());
        }
        return z;
    }

    /* renamed from: n */
    public boolean m19811n() {
        if (C2500p0.f10500a >= 29 && "video/x-vnd.on2.vp9".equals(this.f9131b)) {
            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : m19818g()) {
                if (codecProfileLevel.profile == 16384) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: o */
    public boolean m19810o(C2545v0 c2545v0) {
        if (this.f9140k) {
            return this.f9134e;
        }
        Pair<Integer, Integer> m19709l = C2119v.m19709l(c2545v0);
        return m19709l != null && ((Integer) m19709l.first).intValue() == 42;
    }

    /* renamed from: t */
    public boolean m19805t(int i, int i2, double d) {
        String sb;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f9133d;
        if (codecCapabilities == null) {
            sb = "sizeAndRate.caps";
        } else {
            MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
            if (videoCapabilities == null) {
                sb = "sizeAndRate.vCaps";
            } else if (m19821d(videoCapabilities, i, i2, d)) {
                return true;
            } else {
                if (i < i2 && m19799z(this.f9130a) && m19821d(videoCapabilities, i2, i, d)) {
                    StringBuilder sb2 = new StringBuilder(69);
                    sb2.append("sizeAndRate.rotated, ");
                    sb2.append(i);
                    sb2.append("x");
                    sb2.append(i2);
                    sb2.append("x");
                    sb2.append(d);
                    m19804u(sb2.toString());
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
        m19803v(sb);
        return false;
    }

    public String toString() {
        return this.f9130a;
    }
}
