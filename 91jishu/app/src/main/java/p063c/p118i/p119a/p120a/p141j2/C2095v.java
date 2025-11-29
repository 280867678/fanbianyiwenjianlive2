package p063c.p118i.p119a.p120a.p141j2;

import android.annotation.SuppressLint;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.text.TextUtils;
import android.util.Pair;
import com.arialyy.aria.util.BufferedRandomAccessFile;
import com.google.android.exoplayer2.video.C4613k;
import com.p380uc.crashsdk.export.LogType;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p119a.p120a.p165p2.C2485u;
import p063c.p118i.p119a.p120a.p165p2.C2488x;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

@SuppressLint({"InlinedApi"})
/* renamed from: c.i.a.a.j2.v */
/* loaded from: classes.dex */
public final class C2095v {

    /* renamed from: a */
    private static final Pattern f9193a = Pattern.compile("^\\D?(\\d+)$");

    /* renamed from: b */
    private static final HashMap<C2097b, List<C2091s>> f9194b = new HashMap<>();

    /* renamed from: c */
    private static int f9195c = -1;

    /* renamed from: c.i.a.a.j2.v$b */
    /* loaded from: classes.dex */
    public static final class C2097b {

        /* renamed from: a */
        public final String f9196a;

        /* renamed from: b */
        public final boolean f9197b;

        /* renamed from: c */
        public final boolean f9198c;

        public C2097b(String str, boolean z, boolean z2) {
            this.f9196a = str;
            this.f9197b = z;
            this.f9198c = z2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || obj.getClass() != C2097b.class) {
                return false;
            }
            C2097b c2097b = (C2097b) obj;
            return TextUtils.equals(this.f9196a, c2097b.f9196a) && this.f9197b == c2097b.f9197b && this.f9198c == c2097b.f9198c;
        }

        public int hashCode() {
            int i = 1231;
            int hashCode = (((this.f9196a.hashCode() + 31) * 31) + (this.f9197b ? 1231 : 1237)) * 31;
            if (!this.f9198c) {
                i = 1237;
            }
            return hashCode + i;
        }
    }

    /* renamed from: c.i.a.a.j2.v$c */
    /* loaded from: classes.dex */
    public static class C2098c extends Exception {
        private C2098c(Throwable th) {
            super("Failed to query underlying media codecs", th);
        }
    }

    /* renamed from: c.i.a.a.j2.v$d */
    /* loaded from: classes.dex */
    public interface AbstractC2099d {
        /* renamed from: a */
        MediaCodecInfo mo18687a(int i);

        /* renamed from: b */
        boolean mo18686b(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities);

        /* renamed from: c */
        boolean mo18685c(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities);

        /* renamed from: d */
        int mo18684d();

        /* renamed from: e */
        boolean mo18683e();
    }

    /* renamed from: c.i.a.a.j2.v$e */
    /* loaded from: classes.dex */
    public static final class C2100e implements AbstractC2099d {
        private C2100e() {
        }

        @Override // p063c.p118i.p119a.p120a.p141j2.C2095v.AbstractC2099d
        /* renamed from: a */
        public MediaCodecInfo mo18687a(int i) {
            return MediaCodecList.getCodecInfoAt(i);
        }

        @Override // p063c.p118i.p119a.p120a.p141j2.C2095v.AbstractC2099d
        /* renamed from: b */
        public boolean mo18686b(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return "secure-playback".equals(str) && "video/avc".equals(str2);
        }

        @Override // p063c.p118i.p119a.p120a.p141j2.C2095v.AbstractC2099d
        /* renamed from: c */
        public boolean mo18685c(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return false;
        }

        @Override // p063c.p118i.p119a.p120a.p141j2.C2095v.AbstractC2099d
        /* renamed from: d */
        public int mo18684d() {
            return MediaCodecList.getCodecCount();
        }

        @Override // p063c.p118i.p119a.p120a.p141j2.C2095v.AbstractC2099d
        /* renamed from: e */
        public boolean mo18683e() {
            return false;
        }
    }

    /* renamed from: c.i.a.a.j2.v$f */
    /* loaded from: classes.dex */
    public static final class C2101f implements AbstractC2099d {

        /* renamed from: a */
        private final int f9199a;

        /* renamed from: b */
        private MediaCodecInfo[] f9200b;

        public C2101f(boolean z, boolean z2) {
            this.f9199a = (z || z2) ? 1 : 0;
        }

        @EnsuresNonNull({"mediaCodecInfos"})
        /* renamed from: f */
        private void m18682f() {
            if (this.f9200b == null) {
                this.f9200b = new MediaCodecList(this.f9199a).getCodecInfos();
            }
        }

        @Override // p063c.p118i.p119a.p120a.p141j2.C2095v.AbstractC2099d
        /* renamed from: a */
        public MediaCodecInfo mo18687a(int i) {
            m18682f();
            return this.f9200b[i];
        }

        @Override // p063c.p118i.p119a.p120a.p141j2.C2095v.AbstractC2099d
        /* renamed from: b */
        public boolean mo18686b(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return codecCapabilities.isFeatureSupported(str);
        }

        @Override // p063c.p118i.p119a.p120a.p141j2.C2095v.AbstractC2099d
        /* renamed from: c */
        public boolean mo18685c(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return codecCapabilities.isFeatureRequired(str);
        }

        @Override // p063c.p118i.p119a.p120a.p141j2.C2095v.AbstractC2099d
        /* renamed from: d */
        public int mo18684d() {
            m18682f();
            return this.f9200b.length;
        }

        @Override // p063c.p118i.p119a.p120a.p141j2.C2095v.AbstractC2099d
        /* renamed from: e */
        public boolean mo18683e() {
            return true;
        }
    }

    /* renamed from: c.i.a.a.j2.v$g */
    /* loaded from: classes.dex */
    public interface AbstractC2102g<T> {
        /* renamed from: a */
        int mo18681a(T t);
    }

    /* renamed from: A */
    private static boolean m18726A(MediaCodecInfo mediaCodecInfo) {
        if (C2476p0.f10472a >= 29) {
            return m18725B(mediaCodecInfo);
        }
        String m17414U0 = C2476p0.m17414U0(mediaCodecInfo.getName());
        if (m17414U0.startsWith("arc.")) {
            return false;
        }
        return m17414U0.startsWith("omx.google.") || m17414U0.startsWith("omx.ffmpeg.") || (m17414U0.startsWith("omx.sec.") && m17414U0.contains(".sw.")) || m17414U0.equals("omx.qcom.video.decoder.hevcswvdec") || m17414U0.startsWith("c2.android.") || m17414U0.startsWith("c2.google.") || (!m17414U0.startsWith("omx.") && !m17414U0.startsWith("c2."));
    }

    /* renamed from: B */
    private static boolean m18725B(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isSoftwareOnly();
    }

    /* renamed from: C */
    private static boolean m18724C(MediaCodecInfo mediaCodecInfo) {
        if (C2476p0.f10472a >= 29) {
            return m18723D(mediaCodecInfo);
        }
        String m17414U0 = C2476p0.m17414U0(mediaCodecInfo.getName());
        return !m17414U0.startsWith("omx.google.") && !m17414U0.startsWith("c2.android.") && !m17414U0.startsWith("c2.google.");
    }

    /* renamed from: D */
    private static boolean m18723D(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isVendor();
    }

    /* renamed from: E */
    public static /* synthetic */ int m18722E(C2091s c2091s) {
        String str = c2091s.f9102a;
        if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
            return 1;
        }
        return (C2476p0.f10472a >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
    }

    /* renamed from: F */
    public static /* synthetic */ int m18721F(C2091s c2091s) {
        return c2091s.f9102a.startsWith("OMX.google") ? 1 : 0;
    }

    /* renamed from: G */
    public static /* synthetic */ int m18720G(C2521v0 c2521v0, C2091s c2091s) {
        try {
            return c2091s.m18805m(c2521v0) ? 1 : 0;
        } catch (C2098c unused) {
            return -1;
        }
    }

    /* renamed from: H */
    public static /* synthetic */ int m18719H(AbstractC2102g abstractC2102g, Object obj, Object obj2) {
        return abstractC2102g.mo18681a(obj2) - abstractC2102g.mo18681a(obj);
    }

    /* renamed from: I */
    public static int m18718I() {
        if (f9195c == -1) {
            int i = 0;
            C2091s m18701m = m18701m("video/avc", false, false);
            if (m18701m != null) {
                MediaCodecInfo.CodecProfileLevel[] m18811g = m18701m.m18811g();
                int length = m18811g.length;
                int i2 = 0;
                while (i < length) {
                    i2 = Math.max(m18710d(m18811g[i].level), i2);
                    i++;
                }
                i = Math.max(i2, C2476p0.f10472a >= 21 ? 345600 : 172800);
            }
            f9195c = i;
        }
        return f9195c;
    }

    /* renamed from: J */
    private static int m18717J(int i) {
        int i2 = 17;
        if (i != 17) {
            i2 = 20;
            if (i != 20) {
                i2 = 23;
                if (i != 23) {
                    i2 = 29;
                    if (i != 29) {
                        i2 = 39;
                        if (i != 39) {
                            i2 = 42;
                            if (i != 42) {
                                switch (i) {
                                    case 1:
                                        return 1;
                                    case 2:
                                        return 2;
                                    case 3:
                                        return 3;
                                    case 4:
                                        return 4;
                                    case 5:
                                        return 5;
                                    case 6:
                                        return 6;
                                    default:
                                        return -1;
                                }
                            }
                        }
                    }
                }
            }
        }
        return i2;
    }

    /* renamed from: K */
    private static <T> void m18716K(List<T> list, final AbstractC2102g<T> abstractC2102g) {
        Collections.sort(list, new Comparator() { // from class: c.i.a.a.j2.h
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C2095v.m18719H(abstractC2102g, obj, obj2);
            }
        });
    }

    /* renamed from: L */
    private static int m18715L(int i) {
        if (i != 10) {
            if (i == 11) {
                return 2;
            }
            if (i == 20) {
                return 4;
            }
            if (i == 21) {
                return 8;
            }
            if (i == 30) {
                return 16;
            }
            if (i == 31) {
                return 32;
            }
            if (i == 40) {
                return 64;
            }
            if (i == 41) {
                return 128;
            }
            if (i == 50) {
                return LogType.UNEXP;
            }
            if (i == 51) {
                return IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED;
            }
            switch (i) {
                case 60:
                    return IjkMediaMeta.FF_PROFILE_H264_INTRA;
                case 61:
                    return 4096;
                case 62:
                    return 8192;
                default:
                    return -1;
            }
        }
        return 1;
    }

    /* renamed from: M */
    private static int m18714M(int i) {
        if (i != 0) {
            if (i == 1) {
                return 2;
            }
            if (i == 2) {
                return 4;
            }
            return i != 3 ? -1 : 8;
        }
        return 1;
    }

    /* renamed from: a */
    private static void m18713a(String str, List<C2091s> list) {
        if ("audio/raw".equals(str)) {
            if (C2476p0.f10472a < 26 && C2476p0.f10473b.equals("R9") && list.size() == 1 && list.get(0).f9102a.equals("OMX.MTK.AUDIO.DECODER.RAW")) {
                list.add(C2091s.m18818A("OMX.google.raw.decoder", "audio/raw", "audio/raw", null, false, true, false, false, false));
            }
            m18716K(list, C2071e.f9046a);
        }
        int i = C2476p0.f10472a;
        if (i < 21 && list.size() > 1) {
            String str2 = list.get(0).f9102a;
            if ("OMX.SEC.mp3.dec".equals(str2) || "OMX.SEC.MP3.Decoder".equals(str2) || "OMX.brcm.audio.mp3.decoder".equals(str2)) {
                m18716K(list, C2072f.f9047a);
            }
        }
        if (i >= 30 || list.size() <= 1 || !"OMX.qti.audio.decoder.flac".equals(list.get(0).f9102a)) {
            return;
        }
        list.add(list.remove(0));
    }

    /* renamed from: b */
    private static int m18712b(int i) {
        switch (i) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 4;
            case 3:
                return 8;
            case 4:
                return 16;
            case 5:
                return 32;
            case 6:
                return 64;
            case 7:
                return 128;
            case 8:
                return LogType.UNEXP;
            case 9:
                return IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED;
            case 10:
                return 1024;
            case 11:
                return IjkMediaMeta.FF_PROFILE_H264_INTRA;
            case 12:
                return 4096;
            case 13:
                return 8192;
            case 14:
                return 16384;
            case 15:
                return 32768;
            case 16:
                return BufferedRandomAccessFile.BuffSz_;
            case 17:
                return 131072;
            case 18:
                return 262144;
            case 19:
                return 524288;
            case 20:
                return LogType.ANR;
            case 21:
                return 2097152;
            case 22:
                return 4194304;
            case 23:
                return 8388608;
            default:
                return -1;
        }
    }

    /* renamed from: c */
    private static int m18711c(int i) {
        switch (i) {
            case 10:
                return 1;
            case 11:
                return 4;
            case 12:
                return 8;
            case 13:
                return 16;
            default:
                switch (i) {
                    case 20:
                        return 32;
                    case 21:
                        return 64;
                    case 22:
                        return 128;
                    default:
                        switch (i) {
                            case 30:
                                return LogType.UNEXP;
                            case 31:
                                return IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED;
                            case 32:
                                return 1024;
                            default:
                                switch (i) {
                                    case 40:
                                        return IjkMediaMeta.FF_PROFILE_H264_INTRA;
                                    case 41:
                                        return 4096;
                                    case 42:
                                        return 8192;
                                    default:
                                        switch (i) {
                                            case 50:
                                                return 16384;
                                            case 51:
                                                return 32768;
                                            case 52:
                                                return BufferedRandomAccessFile.BuffSz_;
                                            default:
                                                return -1;
                                        }
                                }
                        }
                }
        }
    }

    /* renamed from: d */
    private static int m18710d(int i) {
        if (i == 1 || i == 2) {
            return 25344;
        }
        switch (i) {
            case 8:
            case 16:
            case 32:
                return 101376;
            case 64:
                return 202752;
            case 128:
            case LogType.UNEXP /* 256 */:
                return 414720;
            case IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED /* 512 */:
                return 921600;
            case 1024:
                return 1310720;
            case IjkMediaMeta.FF_PROFILE_H264_INTRA /* 2048 */:
            case 4096:
                return 2097152;
            case 8192:
                return 2228224;
            case 16384:
                return 5652480;
            case 32768:
            case BufferedRandomAccessFile.BuffSz_ /* 65536 */:
                return 9437184;
            default:
                return -1;
        }
    }

    /* renamed from: e */
    private static int m18709e(int i) {
        if (i != 66) {
            if (i == 77) {
                return 2;
            }
            if (i == 88) {
                return 4;
            }
            if (i == 100) {
                return 8;
            }
            if (i == 110) {
                return 16;
            }
            if (i == 122) {
                return 32;
            }
            return i != 244 ? -1 : 64;
        }
        return 1;
    }

    /* renamed from: f */
    private static Integer m18708f(String str) {
        int i;
        if (str == null) {
            return null;
        }
        char c = 65535;
        switch (str.hashCode()) {
            case 1537:
                if (str.equals("01")) {
                    c = 0;
                    break;
                }
                break;
            case 1538:
                if (str.equals("02")) {
                    c = 1;
                    break;
                }
                break;
            case 1539:
                if (str.equals("03")) {
                    c = 2;
                    break;
                }
                break;
            case 1540:
                if (str.equals("04")) {
                    c = 3;
                    break;
                }
                break;
            case 1541:
                if (str.equals("05")) {
                    c = 4;
                    break;
                }
                break;
            case 1542:
                if (str.equals("06")) {
                    c = 5;
                    break;
                }
                break;
            case 1543:
                if (str.equals("07")) {
                    c = 6;
                    break;
                }
                break;
            case 1544:
                if (str.equals("08")) {
                    c = 7;
                    break;
                }
                break;
            case 1545:
                if (str.equals("09")) {
                    c = '\b';
                    break;
                }
                break;
            case 1567:
                if (str.equals("10")) {
                    c = '\t';
                    break;
                }
                break;
            case 1568:
                if (str.equals("11")) {
                    c = '\n';
                    break;
                }
                break;
            case 1569:
                if (str.equals("12")) {
                    c = 11;
                    break;
                }
                break;
            case 1570:
                if (str.equals("13")) {
                    c = '\f';
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 4;
            case 3:
                return 8;
            case 4:
                i = 16;
                break;
            case 5:
                i = 32;
                break;
            case 6:
                i = 64;
                break;
            case 7:
                i = 128;
                break;
            case '\b':
                i = LogType.UNEXP;
                break;
            case '\t':
                i = IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED;
                break;
            case '\n':
                i = 1024;
                break;
            case 11:
                i = IjkMediaMeta.FF_PROFILE_H264_INTRA;
                break;
            case '\f':
                i = 4096;
                break;
            default:
                return null;
        }
        return Integer.valueOf(i);
    }

    /* renamed from: g */
    private static Integer m18707g(String str) {
        int i;
        if (str == null) {
            return null;
        }
        char c = 65535;
        switch (str.hashCode()) {
            case 1536:
                if (str.equals("00")) {
                    c = 0;
                    break;
                }
                break;
            case 1537:
                if (str.equals("01")) {
                    c = 1;
                    break;
                }
                break;
            case 1538:
                if (str.equals("02")) {
                    c = 2;
                    break;
                }
                break;
            case 1539:
                if (str.equals("03")) {
                    c = 3;
                    break;
                }
                break;
            case 1540:
                if (str.equals("04")) {
                    c = 4;
                    break;
                }
                break;
            case 1541:
                if (str.equals("05")) {
                    c = 5;
                    break;
                }
                break;
            case 1542:
                if (str.equals("06")) {
                    c = 6;
                    break;
                }
                break;
            case 1543:
                if (str.equals("07")) {
                    c = 7;
                    break;
                }
                break;
            case 1544:
                if (str.equals("08")) {
                    c = '\b';
                    break;
                }
                break;
            case 1545:
                if (str.equals("09")) {
                    c = '\t';
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 4;
            case 3:
                return 8;
            case 4:
                i = 16;
                break;
            case 5:
                i = 32;
                break;
            case 6:
                i = 64;
                break;
            case 7:
                i = 128;
                break;
            case '\b':
                i = LogType.UNEXP;
                break;
            case '\t':
                i = IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED;
                break;
            default:
                return null;
        }
        return Integer.valueOf(i);
    }

    /* renamed from: h */
    private static Pair<Integer, Integer> m18706h(String str, String[] strArr) {
        int m18717J;
        if (strArr.length != 3) {
            String valueOf = String.valueOf(str);
            C2485u.m17296h("MediaCodecUtil", valueOf.length() != 0 ? "Ignoring malformed MP4A codec string: ".concat(valueOf) : new String("Ignoring malformed MP4A codec string: "));
            return null;
        }
        try {
            if ("audio/mp4a-latm".equals(C2488x.m17280h(Integer.parseInt(strArr[1], 16))) && (m18717J = m18717J(Integer.parseInt(strArr[2]))) != -1) {
                return new Pair<>(Integer.valueOf(m18717J), 0);
            }
        } catch (NumberFormatException unused) {
            String valueOf2 = String.valueOf(str);
            C2485u.m17296h("MediaCodecUtil", valueOf2.length() != 0 ? "Ignoring malformed MP4A codec string: ".concat(valueOf2) : new String("Ignoring malformed MP4A codec string: "));
        }
        return null;
    }

    /* renamed from: i */
    private static Pair<Integer, Integer> m18705i(String str, String[] strArr, C4613k c4613k) {
        StringBuilder sb;
        int i;
        String sb2;
        if (strArr.length < 4) {
            String valueOf = String.valueOf(str);
            C2485u.m17296h("MediaCodecUtil", valueOf.length() != 0 ? "Ignoring malformed AV1 codec string: ".concat(valueOf) : new String("Ignoring malformed AV1 codec string: "));
            return null;
        }
        int i2 = 1;
        try {
            int parseInt = Integer.parseInt(strArr[1]);
            int parseInt2 = Integer.parseInt(strArr[2].substring(0, 2));
            int parseInt3 = Integer.parseInt(strArr[3]);
            if (parseInt != 0) {
                sb = new StringBuilder(32);
                sb.append("Unknown AV1 profile: ");
                sb.append(parseInt);
            } else if (parseInt3 != 8 && parseInt3 != 10) {
                StringBuilder sb3 = new StringBuilder(34);
                sb3.append("Unknown AV1 bit depth: ");
                sb3.append(parseInt3);
                sb2 = sb3.toString();
                C2485u.m17296h("MediaCodecUtil", sb2);
                return null;
            } else {
                if (parseInt3 != 8) {
                    i2 = (c4613k == null || !(c4613k.f17701d != null || (i = c4613k.f17700c) == 7 || i == 6)) ? 2 : 4096;
                }
                int m18712b = m18712b(parseInt2);
                if (m18712b != -1) {
                    return new Pair<>(Integer.valueOf(i2), Integer.valueOf(m18712b));
                }
                sb = new StringBuilder(30);
                sb.append("Unknown AV1 level: ");
                sb.append(parseInt2);
            }
            sb2 = sb.toString();
            C2485u.m17296h("MediaCodecUtil", sb2);
            return null;
        } catch (NumberFormatException unused) {
            String valueOf2 = String.valueOf(str);
            C2485u.m17296h("MediaCodecUtil", valueOf2.length() != 0 ? "Ignoring malformed AV1 codec string: ".concat(valueOf2) : new String("Ignoring malformed AV1 codec string: "));
            return null;
        }
    }

    /* renamed from: j */
    private static Pair<Integer, Integer> m18704j(String str, String[] strArr) {
        int parseInt;
        int i;
        String sb;
        if (strArr.length < 2) {
            String valueOf = String.valueOf(str);
            C2485u.m17296h("MediaCodecUtil", valueOf.length() != 0 ? "Ignoring malformed AVC codec string: ".concat(valueOf) : new String("Ignoring malformed AVC codec string: "));
            return null;
        }
        try {
            if (strArr[1].length() == 6) {
                i = Integer.parseInt(strArr[1].substring(0, 2), 16);
                parseInt = Integer.parseInt(strArr[1].substring(4), 16);
            } else if (strArr.length < 3) {
                String valueOf2 = String.valueOf(str);
                C2485u.m17296h("MediaCodecUtil", valueOf2.length() != 0 ? "Ignoring malformed AVC codec string: ".concat(valueOf2) : new String("Ignoring malformed AVC codec string: "));
                return null;
            } else {
                int parseInt2 = Integer.parseInt(strArr[1]);
                parseInt = Integer.parseInt(strArr[2]);
                i = parseInt2;
            }
            int m18709e = m18709e(i);
            if (m18709e == -1) {
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append("Unknown AVC profile: ");
                sb2.append(i);
                sb = sb2.toString();
            } else {
                int m18711c = m18711c(parseInt);
                if (m18711c != -1) {
                    return new Pair<>(Integer.valueOf(m18709e), Integer.valueOf(m18711c));
                }
                StringBuilder sb3 = new StringBuilder(30);
                sb3.append("Unknown AVC level: ");
                sb3.append(parseInt);
                sb = sb3.toString();
            }
            C2485u.m17296h("MediaCodecUtil", sb);
            return null;
        } catch (NumberFormatException unused) {
            String valueOf3 = String.valueOf(str);
            C2485u.m17296h("MediaCodecUtil", valueOf3.length() != 0 ? "Ignoring malformed AVC codec string: ".concat(valueOf3) : new String("Ignoring malformed AVC codec string: "));
            return null;
        }
    }

    /* renamed from: k */
    private static String m18703k(MediaCodecInfo mediaCodecInfo, String str, String str2) {
        String[] supportedTypes;
        for (String str3 : mediaCodecInfo.getSupportedTypes()) {
            if (str3.equalsIgnoreCase(str2)) {
                return str3;
            }
        }
        if (str2.equals("video/dolby-vision")) {
            if ("OMX.MS.HEVCDV.Decoder".equals(str)) {
                return "video/hevcdv";
            }
            if (!"OMX.RTK.video.decoder".equals(str) && !"OMX.realtek.video.decoder.tunneled".equals(str)) {
                return null;
            }
            return "video/dv_hevc";
        } else if (str2.equals("audio/alac") && "OMX.lge.alac.decoder".equals(str)) {
            return "audio/x-lg-alac";
        } else {
            if (str2.equals("audio/flac") && "OMX.lge.flac.decoder".equals(str)) {
                return "audio/x-lg-flac";
            }
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0075, code lost:
        if (r3.equals("av01") == false) goto L11;
     */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Pair<Integer, Integer> m18702l(C2521v0 c2521v0) {
        String str = c2521v0.f10665i;
        if (str == null) {
            return null;
        }
        String[] split = str.split("\\.");
        if ("video/dolby-vision".equals(c2521v0.f10668l)) {
            return m18696r(c2521v0.f10665i, split);
        }
        char c = 0;
        String str2 = split[0];
        str2.hashCode();
        switch (str2.hashCode()) {
            case 3004662:
                break;
            case 3006243:
                if (str2.equals("avc1")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 3006244:
                if (str2.equals("avc2")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 3199032:
                if (str2.equals("hev1")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 3214780:
                if (str2.equals("hvc1")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 3356560:
                if (str2.equals("mp4a")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case 3624515:
                if (str2.equals("vp09")) {
                    c = 6;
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
                return m18705i(c2521v0.f10665i, split, c2521v0.f10680x);
            case 1:
            case 2:
                return m18704j(c2521v0.f10665i, split);
            case 3:
            case 4:
                return m18695s(c2521v0.f10665i, split);
            case 5:
                return m18706h(c2521v0.f10665i, split);
            case 6:
                return m18694t(c2521v0.f10665i, split);
            default:
                return null;
        }
    }

    /* renamed from: m */
    public static C2091s m18701m(String str, boolean z, boolean z2) {
        List<C2091s> m18700n = m18700n(str, z, z2);
        if (m18700n.isEmpty()) {
            return null;
        }
        return m18700n.get(0);
    }

    /* renamed from: n */
    public static synchronized List<C2091s> m18700n(String str, boolean z, boolean z2) {
        synchronized (C2095v.class) {
            C2097b c2097b = new C2097b(str, z, z2);
            HashMap<C2097b, List<C2091s>> hashMap = f9194b;
            List<C2091s> list = hashMap.get(c2097b);
            if (list != null) {
                return list;
            }
            int i = C2476p0.f10472a;
            ArrayList<C2091s> m18699o = m18699o(c2097b, i >= 21 ? new C2101f(z, z2) : new C2100e());
            if (z && m18699o.isEmpty() && 21 <= i && i <= 23) {
                m18699o = m18699o(c2097b, new C2100e());
                if (!m18699o.isEmpty()) {
                    String str2 = m18699o.get(0).f9102a;
                    StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 63 + String.valueOf(str2).length());
                    sb.append("MediaCodecList API didn't list secure decoder for: ");
                    sb.append(str);
                    sb.append(". Assuming: ");
                    sb.append(str2);
                    C2485u.m17296h("MediaCodecUtil", sb.toString());
                }
            }
            m18713a(str, m18699o);
            List<C2091s> unmodifiableList = Collections.unmodifiableList(m18699o);
            hashMap.put(c2097b, unmodifiableList);
            return unmodifiableList;
        }
    }

    /* renamed from: o */
    private static ArrayList<C2091s> m18699o(C2097b c2097b, AbstractC2099d abstractC2099d) {
        String m18703k;
        String str;
        String str2;
        int i;
        boolean z;
        int i2;
        MediaCodecInfo.CodecCapabilities capabilitiesForType;
        boolean mo18686b;
        boolean mo18685c;
        boolean z2;
        try {
            ArrayList<C2091s> arrayList = new ArrayList<>();
            String str3 = c2097b.f9196a;
            int mo18684d = abstractC2099d.mo18684d();
            boolean mo18683e = abstractC2099d.mo18683e();
            int i3 = 0;
            while (i3 < mo18684d) {
                MediaCodecInfo mo18687a = abstractC2099d.mo18687a(i3);
                if (!m18692v(mo18687a)) {
                    String name = mo18687a.getName();
                    if (m18690x(mo18687a, name, mo18683e, str3) && (m18703k = m18703k(mo18687a, name, str3)) != null) {
                        try {
                            capabilitiesForType = mo18687a.getCapabilitiesForType(m18703k);
                            mo18686b = abstractC2099d.mo18686b("tunneled-playback", m18703k, capabilitiesForType);
                            mo18685c = abstractC2099d.mo18685c("tunneled-playback", m18703k, capabilitiesForType);
                            z2 = c2097b.f9198c;
                        } catch (Exception e) {
                            e = e;
                            str = m18703k;
                            str2 = name;
                            i = i3;
                            z = mo18683e;
                            i2 = mo18684d;
                        }
                        if ((z2 || !mo18685c) && (!z2 || mo18686b)) {
                            boolean mo18686b2 = abstractC2099d.mo18686b("secure-playback", m18703k, capabilitiesForType);
                            boolean mo18685c2 = abstractC2099d.mo18685c("secure-playback", m18703k, capabilitiesForType);
                            boolean z3 = c2097b.f9197b;
                            if ((z3 || !mo18685c2) && (!z3 || mo18686b2)) {
                                boolean m18689y = m18689y(mo18687a);
                                boolean m18726A = m18726A(mo18687a);
                                boolean m18724C = m18724C(mo18687a);
                                if ((!mo18683e || c2097b.f9197b != mo18686b2) && (mo18683e || c2097b.f9197b)) {
                                    str = m18703k;
                                    str2 = name;
                                    i = i3;
                                    z = mo18683e;
                                    i2 = mo18684d;
                                    if (!z && mo18686b2) {
                                        arrayList.add(C2091s.m18818A(String.valueOf(str2).concat(".secure"), str3, str, capabilitiesForType, m18689y, m18726A, m18724C, false, true));
                                        return arrayList;
                                    }
                                    i3 = i + 1;
                                    mo18684d = i2;
                                    mo18683e = z;
                                } else {
                                    str = m18703k;
                                    str2 = name;
                                    i = i3;
                                    z = mo18683e;
                                    i2 = mo18684d;
                                    try {
                                        arrayList.add(C2091s.m18818A(name, str3, m18703k, capabilitiesForType, m18689y, m18726A, m18724C, false, false));
                                    } catch (Exception e2) {
                                        e = e2;
                                        if (C2476p0.f10472a > 23 || arrayList.isEmpty()) {
                                            String str4 = str2;
                                            StringBuilder sb = new StringBuilder(String.valueOf(str4).length() + 25 + str.length());
                                            sb.append("Failed to query codec ");
                                            sb.append(str4);
                                            sb.append(" (");
                                            sb.append(str);
                                            sb.append(")");
                                            C2485u.m17301c("MediaCodecUtil", sb.toString());
                                            throw e;
                                        }
                                        StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 46);
                                        sb2.append("Skipping codec ");
                                        sb2.append(str2);
                                        sb2.append(" (failed to query capabilities)");
                                        C2485u.m17301c("MediaCodecUtil", sb2.toString());
                                        i3 = i + 1;
                                        mo18684d = i2;
                                        mo18683e = z;
                                    }
                                    i3 = i + 1;
                                    mo18684d = i2;
                                    mo18683e = z;
                                }
                            }
                        }
                    }
                }
                i = i3;
                z = mo18683e;
                i2 = mo18684d;
                i3 = i + 1;
                mo18684d = i2;
                mo18683e = z;
            }
            return arrayList;
        } catch (Exception e3) {
            throw new C2098c(e3);
        }
    }

    /* renamed from: p */
    public static List<C2091s> m18698p(List<C2091s> list, final C2521v0 c2521v0) {
        ArrayList arrayList = new ArrayList(list);
        m18716K(arrayList, new AbstractC2102g() { // from class: c.i.a.a.j2.g
            @Override // p063c.p118i.p119a.p120a.p141j2.C2095v.AbstractC2102g
            /* renamed from: a */
            public final int mo18681a(Object obj) {
                return C2095v.m18720G(c2521v0, (C2091s) obj);
            }
        });
        return arrayList;
    }

    /* renamed from: q */
    public static C2091s m18697q() {
        return m18701m("audio/raw", false, false);
    }

    /* renamed from: r */
    private static Pair<Integer, Integer> m18696r(String str, String[] strArr) {
        if (strArr.length < 3) {
            String valueOf = String.valueOf(str);
            C2485u.m17296h("MediaCodecUtil", valueOf.length() != 0 ? "Ignoring malformed Dolby Vision codec string: ".concat(valueOf) : new String("Ignoring malformed Dolby Vision codec string: "));
            return null;
        }
        Matcher matcher = f9193a.matcher(strArr[1]);
        if (!matcher.matches()) {
            String valueOf2 = String.valueOf(str);
            C2485u.m17296h("MediaCodecUtil", valueOf2.length() != 0 ? "Ignoring malformed Dolby Vision codec string: ".concat(valueOf2) : new String("Ignoring malformed Dolby Vision codec string: "));
            return null;
        }
        String group = matcher.group(1);
        Integer m18707g = m18707g(group);
        if (m18707g == null) {
            String valueOf3 = String.valueOf(group);
            C2485u.m17296h("MediaCodecUtil", valueOf3.length() != 0 ? "Unknown Dolby Vision profile string: ".concat(valueOf3) : new String("Unknown Dolby Vision profile string: "));
            return null;
        }
        String str2 = strArr[2];
        Integer m18708f = m18708f(str2);
        if (m18708f != null) {
            return new Pair<>(m18707g, m18708f);
        }
        String valueOf4 = String.valueOf(str2);
        C2485u.m17296h("MediaCodecUtil", valueOf4.length() != 0 ? "Unknown Dolby Vision level string: ".concat(valueOf4) : new String("Unknown Dolby Vision level string: "));
        return null;
    }

    /* renamed from: s */
    private static Pair<Integer, Integer> m18695s(String str, String[] strArr) {
        if (strArr.length < 4) {
            String valueOf = String.valueOf(str);
            C2485u.m17296h("MediaCodecUtil", valueOf.length() != 0 ? "Ignoring malformed HEVC codec string: ".concat(valueOf) : new String("Ignoring malformed HEVC codec string: "));
            return null;
        }
        int i = 1;
        Matcher matcher = f9193a.matcher(strArr[1]);
        if (!matcher.matches()) {
            String valueOf2 = String.valueOf(str);
            C2485u.m17296h("MediaCodecUtil", valueOf2.length() != 0 ? "Ignoring malformed HEVC codec string: ".concat(valueOf2) : new String("Ignoring malformed HEVC codec string: "));
            return null;
        }
        String group = matcher.group(1);
        if (!SdkVersion.MINI_VERSION.equals(group)) {
            if (!"2".equals(group)) {
                String valueOf3 = String.valueOf(group);
                C2485u.m17296h("MediaCodecUtil", valueOf3.length() != 0 ? "Unknown HEVC profile string: ".concat(valueOf3) : new String("Unknown HEVC profile string: "));
                return null;
            }
            i = 2;
        }
        String str2 = strArr[3];
        Integer m18693u = m18693u(str2);
        if (m18693u != null) {
            return new Pair<>(Integer.valueOf(i), m18693u);
        }
        String valueOf4 = String.valueOf(str2);
        C2485u.m17296h("MediaCodecUtil", valueOf4.length() != 0 ? "Unknown HEVC level string: ".concat(valueOf4) : new String("Unknown HEVC level string: "));
        return null;
    }

    /* renamed from: t */
    private static Pair<Integer, Integer> m18694t(String str, String[] strArr) {
        String sb;
        if (strArr.length < 3) {
            String valueOf = String.valueOf(str);
            C2485u.m17296h("MediaCodecUtil", valueOf.length() != 0 ? "Ignoring malformed VP9 codec string: ".concat(valueOf) : new String("Ignoring malformed VP9 codec string: "));
            return null;
        }
        try {
            int parseInt = Integer.parseInt(strArr[1]);
            int parseInt2 = Integer.parseInt(strArr[2]);
            int m18714M = m18714M(parseInt);
            if (m18714M == -1) {
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append("Unknown VP9 profile: ");
                sb2.append(parseInt);
                sb = sb2.toString();
            } else {
                int m18715L = m18715L(parseInt2);
                if (m18715L != -1) {
                    return new Pair<>(Integer.valueOf(m18714M), Integer.valueOf(m18715L));
                }
                StringBuilder sb3 = new StringBuilder(30);
                sb3.append("Unknown VP9 level: ");
                sb3.append(parseInt2);
                sb = sb3.toString();
            }
            C2485u.m17296h("MediaCodecUtil", sb);
            return null;
        } catch (NumberFormatException unused) {
            String valueOf2 = String.valueOf(str);
            C2485u.m17296h("MediaCodecUtil", valueOf2.length() != 0 ? "Ignoring malformed VP9 codec string: ".concat(valueOf2) : new String("Ignoring malformed VP9 codec string: "));
            return null;
        }
    }

    /* renamed from: u */
    private static Integer m18693u(String str) {
        int i;
        if (str == null) {
            return null;
        }
        char c = 65535;
        switch (str.hashCode()) {
            case 70821:
                if (str.equals("H30")) {
                    c = 0;
                    break;
                }
                break;
            case 70914:
                if (str.equals("H60")) {
                    c = 1;
                    break;
                }
                break;
            case 70917:
                if (str.equals("H63")) {
                    c = 2;
                    break;
                }
                break;
            case 71007:
                if (str.equals("H90")) {
                    c = 3;
                    break;
                }
                break;
            case 71010:
                if (str.equals("H93")) {
                    c = 4;
                    break;
                }
                break;
            case 74665:
                if (str.equals("L30")) {
                    c = 5;
                    break;
                }
                break;
            case 74758:
                if (str.equals("L60")) {
                    c = 6;
                    break;
                }
                break;
            case 74761:
                if (str.equals("L63")) {
                    c = 7;
                    break;
                }
                break;
            case 74851:
                if (str.equals("L90")) {
                    c = '\b';
                    break;
                }
                break;
            case 74854:
                if (str.equals("L93")) {
                    c = '\t';
                    break;
                }
                break;
            case 2193639:
                if (str.equals("H120")) {
                    c = '\n';
                    break;
                }
                break;
            case 2193642:
                if (str.equals("H123")) {
                    c = 11;
                    break;
                }
                break;
            case 2193732:
                if (str.equals("H150")) {
                    c = '\f';
                    break;
                }
                break;
            case 2193735:
                if (str.equals("H153")) {
                    c = '\r';
                    break;
                }
                break;
            case 2193738:
                if (str.equals("H156")) {
                    c = 14;
                    break;
                }
                break;
            case 2193825:
                if (str.equals("H180")) {
                    c = 15;
                    break;
                }
                break;
            case 2193828:
                if (str.equals("H183")) {
                    c = 16;
                    break;
                }
                break;
            case 2193831:
                if (str.equals("H186")) {
                    c = 17;
                    break;
                }
                break;
            case 2312803:
                if (str.equals("L120")) {
                    c = 18;
                    break;
                }
                break;
            case 2312806:
                if (str.equals("L123")) {
                    c = 19;
                    break;
                }
                break;
            case 2312896:
                if (str.equals("L150")) {
                    c = 20;
                    break;
                }
                break;
            case 2312899:
                if (str.equals("L153")) {
                    c = 21;
                    break;
                }
                break;
            case 2312902:
                if (str.equals("L156")) {
                    c = 22;
                    break;
                }
                break;
            case 2312989:
                if (str.equals("L180")) {
                    c = 23;
                    break;
                }
                break;
            case 2312992:
                if (str.equals("L183")) {
                    c = 24;
                    break;
                }
                break;
            case 2312995:
                if (str.equals("L186")) {
                    c = 25;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return 2;
            case 1:
                return 8;
            case 2:
                i = 32;
                break;
            case 3:
                i = 128;
                break;
            case 4:
                i = IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED;
                break;
            case 5:
                return 1;
            case 6:
                return 4;
            case 7:
                return 16;
            case '\b':
                i = 64;
                break;
            case '\t':
                i = LogType.UNEXP;
                break;
            case '\n':
                i = IjkMediaMeta.FF_PROFILE_H264_INTRA;
                break;
            case 11:
                i = 8192;
                break;
            case '\f':
                i = 32768;
                break;
            case '\r':
                i = 131072;
                break;
            case 14:
                i = 524288;
                break;
            case 15:
                i = 2097152;
                break;
            case 16:
                i = 8388608;
                break;
            case 17:
                i = 33554432;
                break;
            case 18:
                i = 1024;
                break;
            case 19:
                i = 4096;
                break;
            case 20:
                i = 16384;
                break;
            case 21:
                i = BufferedRandomAccessFile.BuffSz_;
                break;
            case 22:
                i = 262144;
                break;
            case 23:
                i = LogType.ANR;
                break;
            case 24:
                i = 4194304;
                break;
            case 25:
                i = 16777216;
                break;
            default:
                return null;
        }
        return Integer.valueOf(i);
    }

    /* renamed from: v */
    private static boolean m18692v(MediaCodecInfo mediaCodecInfo) {
        return C2476p0.f10472a >= 29 && m18691w(mediaCodecInfo);
    }

    /* renamed from: w */
    private static boolean m18691w(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isAlias();
    }

    /* renamed from: x */
    private static boolean m18690x(MediaCodecInfo mediaCodecInfo, String str, boolean z, String str2) {
        if (mediaCodecInfo.isEncoder() || (!z && str.endsWith(".secure"))) {
            return false;
        }
        int i = C2476p0.f10472a;
        if (i < 21 && ("CIPAACDecoder".equals(str) || "CIPMP3Decoder".equals(str) || "CIPVorbisDecoder".equals(str) || "CIPAMRNBDecoder".equals(str) || "AACDecoder".equals(str) || "MP3Decoder".equals(str))) {
            return false;
        }
        if (i < 18 && "OMX.MTK.AUDIO.DECODER.AAC".equals(str)) {
            String str3 = C2476p0.f10473b;
            if ("a70".equals(str3) || ("Xiaomi".equals(C2476p0.f10474c) && str3.startsWith("HM"))) {
                return false;
            }
        }
        if (i == 16 && "OMX.qcom.audio.decoder.mp3".equals(str)) {
            String str4 = C2476p0.f10473b;
            if ("dlxu".equals(str4) || "protou".equals(str4) || "ville".equals(str4) || "villeplus".equals(str4) || "villec2".equals(str4) || str4.startsWith("gee") || "C6602".equals(str4) || "C6603".equals(str4) || "C6606".equals(str4) || "C6616".equals(str4) || "L36h".equals(str4) || "SO-02E".equals(str4)) {
                return false;
            }
        }
        if (i == 16 && "OMX.qcom.audio.decoder.aac".equals(str)) {
            String str5 = C2476p0.f10473b;
            if ("C1504".equals(str5) || "C1505".equals(str5) || "C1604".equals(str5) || "C1605".equals(str5)) {
                return false;
            }
        }
        if (i < 24 && (("OMX.SEC.aac.dec".equals(str) || "OMX.Exynos.AAC.Decoder".equals(str)) && "samsung".equals(C2476p0.f10474c))) {
            String str6 = C2476p0.f10473b;
            if (str6.startsWith("zeroflte") || str6.startsWith("zerolte") || str6.startsWith("zenlte") || "SC-05G".equals(str6) || "marinelteatt".equals(str6) || "404SC".equals(str6) || "SC-04G".equals(str6) || "SCV31".equals(str6)) {
                return false;
            }
        }
        if (i <= 19 && "OMX.SEC.vp8.dec".equals(str) && "samsung".equals(C2476p0.f10474c)) {
            String str7 = C2476p0.f10473b;
            if (str7.startsWith("d2") || str7.startsWith("serrano") || str7.startsWith("jflte") || str7.startsWith("santos") || str7.startsWith("t0")) {
                return false;
            }
        }
        if (i <= 19 && C2476p0.f10473b.startsWith("jflte") && "OMX.qcom.video.decoder.vp8".equals(str)) {
            return false;
        }
        return !"audio/eac3-joc".equals(str2) || !"OMX.MTK.AUDIO.DECODER.DSPAC3".equals(str);
    }

    /* renamed from: y */
    private static boolean m18689y(MediaCodecInfo mediaCodecInfo) {
        return C2476p0.f10472a >= 29 ? m18688z(mediaCodecInfo) : !m18726A(mediaCodecInfo);
    }

    /* renamed from: z */
    private static boolean m18688z(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isHardwareAccelerated();
    }
}
