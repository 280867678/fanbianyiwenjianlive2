package p063c.p118i.p119a.p120a.p141j2;

import android.annotation.SuppressLint;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.text.TextUtils;
import android.util.Pair;
import com.arialyy.aria.util.BufferedRandomAccessFile;
import com.google.android.exoplayer2.video.C4591k;
import com.p381uc.crashsdk.export.LogType;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p119a.p120a.p165p2.C2467u;
import p063c.p118i.p119a.p120a.p165p2.C2470x;
import p485tv.danmaku.ijk.media.player.IjkMediaMeta;

@SuppressLint({"InlinedApi"})
/* renamed from: c.i.a.a.j2.v */
/* loaded from: classes.dex */
public final class C2077v {

    /* renamed from: a */
    private static final Pattern f9187a = Pattern.compile("^\\D?(\\d+)$");

    /* renamed from: b */
    private static final HashMap<C2079b, List<C2073s>> f9188b = new HashMap<>();

    /* renamed from: c */
    private static int f9189c = -1;

    /* renamed from: c.i.a.a.j2.v$b */
    /* loaded from: classes.dex */
    public static final class C2079b {

        /* renamed from: a */
        public final String f9190a;

        /* renamed from: b */
        public final boolean f9191b;

        /* renamed from: c */
        public final boolean f9192c;

        public C2079b(String str, boolean z, boolean z2) {
            this.f9190a = str;
            this.f9191b = z;
            this.f9192c = z2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || obj.getClass() != C2079b.class) {
                return false;
            }
            C2079b c2079b = (C2079b) obj;
            return TextUtils.equals(this.f9190a, c2079b.f9190a) && this.f9191b == c2079b.f9191b && this.f9192c == c2079b.f9192c;
        }

        public int hashCode() {
            int i = 1231;
            int hashCode = (((this.f9190a.hashCode() + 31) * 31) + (this.f9191b ? 1231 : 1237)) * 31;
            if (!this.f9192c) {
                i = 1237;
            }
            return hashCode + i;
        }
    }

    /* renamed from: c.i.a.a.j2.v$c */
    /* loaded from: classes.dex */
    public static class C2080c extends Exception {
        private C2080c(Throwable th) {
            super("Failed to query underlying media codecs", th);
        }
    }

    /* renamed from: c.i.a.a.j2.v$d */
    /* loaded from: classes.dex */
    public interface AbstractC2081d {
        /* renamed from: a */
        MediaCodecInfo mo7957a(int i);

        /* renamed from: b */
        boolean mo7958b(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities);

        /* renamed from: c */
        boolean mo7959c(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities);

        /* renamed from: d */
        int mo7960d();

        /* renamed from: e */
        boolean mo7961e();
    }

    /* renamed from: c.i.a.a.j2.v$e */
    /* loaded from: classes.dex */
    public static final class C2082e implements AbstractC2081d {
        private C2082e() {
        }

        @Override // p063c.p118i.p119a.p120a.p141j2.C2077v.AbstractC2081d
        /* renamed from: a */
        public MediaCodecInfo mo7957a(int i) {
            return MediaCodecList.getCodecInfoAt(i);
        }

        @Override // p063c.p118i.p119a.p120a.p141j2.C2077v.AbstractC2081d
        /* renamed from: b */
        public boolean mo7958b(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return "secure-playback".equals(str) && "video/avc".equals(str2);
        }

        @Override // p063c.p118i.p119a.p120a.p141j2.C2077v.AbstractC2081d
        /* renamed from: c */
        public boolean mo7959c(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return false;
        }

        @Override // p063c.p118i.p119a.p120a.p141j2.C2077v.AbstractC2081d
        /* renamed from: d */
        public int mo7960d() {
            return MediaCodecList.getCodecCount();
        }

        @Override // p063c.p118i.p119a.p120a.p141j2.C2077v.AbstractC2081d
        /* renamed from: e */
        public boolean mo7961e() {
            return false;
        }
    }

    /* renamed from: c.i.a.a.j2.v$f */
    /* loaded from: classes.dex */
    public static final class C2083f implements AbstractC2081d {

        /* renamed from: a */
        private final int f9193a;

        /* renamed from: b */
        private MediaCodecInfo[] f9194b;

        public C2083f(boolean z, boolean z2) {
            this.f9193a = (z || z2) ? 1 : 0;
        }

        @EnsuresNonNull({"mediaCodecInfos"})
        /* renamed from: f */
        private void m10147f() {
            if (this.f9194b == null) {
                this.f9194b = new MediaCodecList(this.f9193a).getCodecInfos();
            }
        }

        @Override // p063c.p118i.p119a.p120a.p141j2.C2077v.AbstractC2081d
        /* renamed from: a */
        public MediaCodecInfo mo7957a(int i) {
            m10147f();
            return this.f9194b[i];
        }

        @Override // p063c.p118i.p119a.p120a.p141j2.C2077v.AbstractC2081d
        /* renamed from: b */
        public boolean mo7958b(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return codecCapabilities.isFeatureSupported(str);
        }

        @Override // p063c.p118i.p119a.p120a.p141j2.C2077v.AbstractC2081d
        /* renamed from: c */
        public boolean mo7959c(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return codecCapabilities.isFeatureRequired(str);
        }

        @Override // p063c.p118i.p119a.p120a.p141j2.C2077v.AbstractC2081d
        /* renamed from: d */
        public int mo7960d() {
            m10147f();
            return this.f9194b.length;
        }

        @Override // p063c.p118i.p119a.p120a.p141j2.C2077v.AbstractC2081d
        /* renamed from: e */
        public boolean mo7961e() {
            return true;
        }
    }

    /* renamed from: c.i.a.a.j2.v$g */
    /* loaded from: classes.dex */
    public interface AbstractC2084g<T> {
        /* renamed from: a */
        int mo7865a(T t);
    }

    /* renamed from: A */
    private static boolean m10098A(MediaCodecInfo mediaCodecInfo) {
        if (C2458p0.f10466a >= 29) {
            return m10099B(mediaCodecInfo);
        }
        String m11935U0 = C2458p0.m11935U0(mediaCodecInfo.getName());
        if (m11935U0.startsWith("arc.")) {
            return false;
        }
        return m11935U0.startsWith("omx.google.") || m11935U0.startsWith("omx.ffmpeg.") || (m11935U0.startsWith("omx.sec.") && m11935U0.contains(".sw.")) || m11935U0.equals("omx.qcom.video.decoder.hevcswvdec") || m11935U0.startsWith("c2.android.") || m11935U0.startsWith("c2.google.") || (!m11935U0.startsWith("omx.") && !m11935U0.startsWith("c2."));
    }

    /* renamed from: B */
    private static boolean m10099B(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isSoftwareOnly();
    }

    /* renamed from: C */
    private static boolean m10100C(MediaCodecInfo mediaCodecInfo) {
        if (C2458p0.f10466a >= 29) {
            return m10101D(mediaCodecInfo);
        }
        String m11935U0 = C2458p0.m11935U0(mediaCodecInfo.getName());
        return !m11935U0.startsWith("omx.google.") && !m11935U0.startsWith("c2.android.") && !m11935U0.startsWith("c2.google.");
    }

    /* renamed from: D */
    private static boolean m10101D(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isVendor();
    }

    /* renamed from: E */
    public static /* synthetic */ int m10102E(C2073s c2073s) {
        String str = c2073s.f9096a;
        if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
            return 1;
        }
        return (C2458p0.f10466a >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
    }

    /* renamed from: F */
    public static /* synthetic */ int m10103F(C2073s c2073s) {
        return c2073s.f9096a.startsWith("OMX.google") ? 1 : 0;
    }

    /* renamed from: G */
    public static /* synthetic */ int m10104G(C2503v0 c2503v0, C2073s c2073s) {
        try {
            return c2073s.mo7925m(c2503v0) ? 1 : 0;
        } catch (C2080c unused) {
            return -1;
        }
    }

    /* renamed from: H */
    public static /* synthetic */ int m10105H(AbstractC2084g abstractC2084g, Object obj, Object obj2) {
        return abstractC2084g.mo7865a(obj2) - abstractC2084g.mo7865a(obj);
    }

    /* renamed from: I */
    public static int m10106I() {
        if (f9189c == -1) {
            int i = 0;
            C2073s m10123m = m10123m("video/avc", false, false);
            if (m10123m != null) {
                MediaCodecInfo.CodecProfileLevel[] mo7921g = m10123m.mo7921g();
                int length = mo7921g.length;
                int i2 = 0;
                while (i < length) {
                    i2 = Math.max(m10114d(mo7921g[i].level), i2);
                    i++;
                }
                i = Math.max(i2, C2458p0.f10466a >= 21 ? 345600 : 172800);
            }
            f9189c = i;
        }
        return f9189c;
    }

    /* renamed from: J */
    private static int m10107J(int i) {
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
    private static <T> void m10108K(List<T> list, final AbstractC2084g<T> abstractC2084g) {
        Collections.sort(list, new Comparator() { // from class: c.i.a.a.j2.h
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C2077v.m10105H(abstractC2084g, obj, obj2);
            }
        });
    }

    /* renamed from: L */
    private static int m10109L(int i) {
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
    private static int m10110M(int i) {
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
    private static void m10111a(String str, List<C2073s> list) {
        if ("audio/raw".equals(str)) {
            if (C2458p0.f10466a < 26 && C2458p0.f10467b.equals("R9") && list.size() == 1 && list.get(0).f9096a.equals("OMX.MTK.AUDIO.DECODER.RAW")) {
                list.add(C2073s.m9976A("OMX.google.raw.decoder", "audio/raw", "audio/raw", null, false, true, false, false, false));
            }
            m10108K(list, C2053e.f9040a);
        }
        int i = C2458p0.f10466a;
        if (i < 21 && list.size() > 1) {
            String str2 = list.get(0).f9096a;
            if ("OMX.SEC.mp3.dec".equals(str2) || "OMX.SEC.MP3.Decoder".equals(str2) || "OMX.brcm.audio.mp3.decoder".equals(str2)) {
                m10108K(list, C2054f.f9041a);
            }
        }
        if (i >= 30 || list.size() <= 1 || !"OMX.qti.audio.decoder.flac".equals(list.get(0).f9096a)) {
            return;
        }
        list.add(list.remove(0));
    }

    /* renamed from: b */
    private static int m10112b(int i) {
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
    private static int m10113c(int i) {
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
    private static int m10114d(int i) {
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
    private static int m10115e(int i) {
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
    private static Integer m10116f(String str) {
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
    private static Integer m10117g(String str) {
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
    private static Pair<Integer, Integer> m10118h(String str, String[] strArr) {
        int m10107J;
        if (strArr.length != 3) {
            String valueOf = String.valueOf(str);
            C2467u.m12054h("MediaCodecUtil", valueOf.length() != 0 ? "Ignoring malformed MP4A codec string: ".concat(valueOf) : new String("Ignoring malformed MP4A codec string: "));
            return null;
        }
        try {
            if ("audio/mp4a-latm".equals(C2470x.m12070h(Integer.parseInt(strArr[1], 16))) && (m10107J = m10107J(Integer.parseInt(strArr[2]))) != -1) {
                return new Pair<>(Integer.valueOf(m10107J), 0);
            }
        } catch (NumberFormatException unused) {
            String valueOf2 = String.valueOf(str);
            C2467u.m12054h("MediaCodecUtil", valueOf2.length() != 0 ? "Ignoring malformed MP4A codec string: ".concat(valueOf2) : new String("Ignoring malformed MP4A codec string: "));
        }
        return null;
    }

    /* renamed from: i */
    private static Pair<Integer, Integer> m10119i(String str, String[] strArr, C4591k c4591k) {
        StringBuilder sb;
        int i;
        String sb2;
        if (strArr.length < 4) {
            String valueOf = String.valueOf(str);
            C2467u.m12054h("MediaCodecUtil", valueOf.length() != 0 ? "Ignoring malformed AV1 codec string: ".concat(valueOf) : new String("Ignoring malformed AV1 codec string: "));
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
                C2467u.m12054h("MediaCodecUtil", sb2);
                return null;
            } else {
                if (parseInt3 != 8) {
                    i2 = (c4591k == null || !(c4591k.f17688d != null || (i = c4591k.f17687c) == 7 || i == 6)) ? 2 : 4096;
                }
                int m10112b = m10112b(parseInt2);
                if (m10112b != -1) {
                    return new Pair<>(Integer.valueOf(i2), Integer.valueOf(m10112b));
                }
                sb = new StringBuilder(30);
                sb.append("Unknown AV1 level: ");
                sb.append(parseInt2);
            }
            sb2 = sb.toString();
            C2467u.m12054h("MediaCodecUtil", sb2);
            return null;
        } catch (NumberFormatException unused) {
            String valueOf2 = String.valueOf(str);
            C2467u.m12054h("MediaCodecUtil", valueOf2.length() != 0 ? "Ignoring malformed AV1 codec string: ".concat(valueOf2) : new String("Ignoring malformed AV1 codec string: "));
            return null;
        }
    }

    /* renamed from: j */
    private static Pair<Integer, Integer> m10120j(String str, String[] strArr) {
        int parseInt;
        int i;
        String sb;
        if (strArr.length < 2) {
            String valueOf = String.valueOf(str);
            C2467u.m12054h("MediaCodecUtil", valueOf.length() != 0 ? "Ignoring malformed AVC codec string: ".concat(valueOf) : new String("Ignoring malformed AVC codec string: "));
            return null;
        }
        try {
            if (strArr[1].length() == 6) {
                i = Integer.parseInt(strArr[1].substring(0, 2), 16);
                parseInt = Integer.parseInt(strArr[1].substring(4), 16);
            } else if (strArr.length < 3) {
                String valueOf2 = String.valueOf(str);
                C2467u.m12054h("MediaCodecUtil", valueOf2.length() != 0 ? "Ignoring malformed AVC codec string: ".concat(valueOf2) : new String("Ignoring malformed AVC codec string: "));
                return null;
            } else {
                int parseInt2 = Integer.parseInt(strArr[1]);
                parseInt = Integer.parseInt(strArr[2]);
                i = parseInt2;
            }
            int m10115e = m10115e(i);
            if (m10115e == -1) {
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append("Unknown AVC profile: ");
                sb2.append(i);
                sb = sb2.toString();
            } else {
                int m10113c = m10113c(parseInt);
                if (m10113c != -1) {
                    return new Pair<>(Integer.valueOf(m10115e), Integer.valueOf(m10113c));
                }
                StringBuilder sb3 = new StringBuilder(30);
                sb3.append("Unknown AVC level: ");
                sb3.append(parseInt);
                sb = sb3.toString();
            }
            C2467u.m12054h("MediaCodecUtil", sb);
            return null;
        } catch (NumberFormatException unused) {
            String valueOf3 = String.valueOf(str);
            C2467u.m12054h("MediaCodecUtil", valueOf3.length() != 0 ? "Ignoring malformed AVC codec string: ".concat(valueOf3) : new String("Ignoring malformed AVC codec string: "));
            return null;
        }
    }

    /* renamed from: k */
    private static String m10121k(MediaCodecInfo mediaCodecInfo, String str, String str2) {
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
    public static Pair<Integer, Integer> m10122l(C2503v0 c2503v0) {
        String str = c2503v0.f10659i;
        if (str == null) {
            return null;
        }
        String[] split = str.split("\\.");
        if ("video/dolby-vision".equals(c2503v0.f10662l)) {
            return m10128r(c2503v0.f10659i, split);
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
                return m10119i(c2503v0.f10659i, split, c2503v0.f10674x);
            case 1:
            case 2:
                return m10120j(c2503v0.f10659i, split);
            case 3:
            case 4:
                return m10129s(c2503v0.f10659i, split);
            case 5:
                return m10118h(c2503v0.f10659i, split);
            case 6:
                return m10130t(c2503v0.f10659i, split);
            default:
                return null;
        }
    }

    /* renamed from: m */
    public static C2073s m10123m(String str, boolean z, boolean z2) {
        List<C2073s> m10124n = m10124n(str, z, z2);
        if (m10124n.isEmpty()) {
            return null;
        }
        return m10124n.get(0);
    }

    /* renamed from: n */
    public static synchronized List<C2073s> m10124n(String str, boolean z, boolean z2) {
        synchronized (C2077v.class) {
            C2079b c2079b = new C2079b(str, z, z2);
            HashMap<C2079b, List<C2073s>> hashMap = f9188b;
            List<C2073s> list = hashMap.get(c2079b);
            if (list != null) {
                return list;
            }
            int i = C2458p0.f10466a;
            ArrayList<C2073s> m10125o = m10125o(c2079b, i >= 21 ? new C2083f(z, z2) : new C2082e());
            if (z && m10125o.isEmpty() && 21 <= i && i <= 23) {
                m10125o = m10125o(c2079b, new C2082e());
                if (!m10125o.isEmpty()) {
                    String str2 = m10125o.get(0).f9096a;
                    StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 63 + String.valueOf(str2).length());
                    sb.append("MediaCodecList API didn't list secure decoder for: ");
                    sb.append(str);
                    sb.append(". Assuming: ");
                    sb.append(str2);
                    C2467u.m12054h("MediaCodecUtil", sb.toString());
                }
            }
            m10111a(str, m10125o);
            List<C2073s> unmodifiableList = Collections.unmodifiableList(m10125o);
            hashMap.put(c2079b, unmodifiableList);
            return unmodifiableList;
        }
    }

    /* renamed from: o */
    private static ArrayList<C2073s> m10125o(C2079b c2079b, AbstractC2081d abstractC2081d) {
        String m10121k;
        String str;
        String str2;
        int i;
        boolean z;
        int i2;
        MediaCodecInfo.CodecCapabilities capabilitiesForType;
        boolean mo7958b;
        boolean mo7959c;
        boolean z2;
        try {
            ArrayList<C2073s> arrayList = new ArrayList<>();
            String str3 = c2079b.f9190a;
            int mo7960d = abstractC2081d.mo7960d();
            boolean mo7961e = abstractC2081d.mo7961e();
            int i3 = 0;
            while (i3 < mo7960d) {
                MediaCodecInfo mo7957a = abstractC2081d.mo7957a(i3);
                if (!m10132v(mo7957a)) {
                    String name = mo7957a.getName();
                    if (m10134x(mo7957a, name, mo7961e, str3) && (m10121k = m10121k(mo7957a, name, str3)) != null) {
                        try {
                            capabilitiesForType = mo7957a.getCapabilitiesForType(m10121k);
                            mo7958b = abstractC2081d.mo7958b("tunneled-playback", m10121k, capabilitiesForType);
                            mo7959c = abstractC2081d.mo7959c("tunneled-playback", m10121k, capabilitiesForType);
                            z2 = c2079b.f9192c;
                        } catch (Exception e) {
                            e = e;
                            str = m10121k;
                            str2 = name;
                            i = i3;
                            z = mo7961e;
                            i2 = mo7960d;
                        }
                        if ((z2 || !mo7959c) && (!z2 || mo7958b)) {
                            boolean mo7958b2 = abstractC2081d.mo7958b("secure-playback", m10121k, capabilitiesForType);
                            boolean mo7959c2 = abstractC2081d.mo7959c("secure-playback", m10121k, capabilitiesForType);
                            boolean z3 = c2079b.f9191b;
                            if ((z3 || !mo7959c2) && (!z3 || mo7958b2)) {
                                boolean m10135y = m10135y(mo7957a);
                                boolean m10098A = m10098A(mo7957a);
                                boolean m10100C = m10100C(mo7957a);
                                if ((!mo7961e || c2079b.f9191b != mo7958b2) && (mo7961e || c2079b.f9191b)) {
                                    str = m10121k;
                                    str2 = name;
                                    i = i3;
                                    z = mo7961e;
                                    i2 = mo7960d;
                                    if (!z && mo7958b2) {
                                        arrayList.add(C2073s.m9976A(String.valueOf(str2).concat(".secure"), str3, str, capabilitiesForType, m10135y, m10098A, m10100C, false, true));
                                        return arrayList;
                                    }
                                    i3 = i + 1;
                                    mo7960d = i2;
                                    mo7961e = z;
                                } else {
                                    str = m10121k;
                                    str2 = name;
                                    i = i3;
                                    z = mo7961e;
                                    i2 = mo7960d;
                                    try {
                                        arrayList.add(C2073s.m9976A(name, str3, m10121k, capabilitiesForType, m10135y, m10098A, m10100C, false, false));
                                    } catch (Exception e2) {
                                        e = e2;
                                        if (C2458p0.f10466a > 23 || arrayList.isEmpty()) {
                                            String str4 = str2;
                                            StringBuilder sb = new StringBuilder(String.valueOf(str4).length() + 25 + str.length());
                                            sb.append("Failed to query codec ");
                                            sb.append(str4);
                                            sb.append(" (");
                                            sb.append(str);
                                            sb.append(")");
                                            C2467u.m12049c("MediaCodecUtil", sb.toString());
                                            throw e;
                                        }
                                        StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 46);
                                        sb2.append("Skipping codec ");
                                        sb2.append(str2);
                                        sb2.append(" (failed to query capabilities)");
                                        C2467u.m12049c("MediaCodecUtil", sb2.toString());
                                        i3 = i + 1;
                                        mo7960d = i2;
                                        mo7961e = z;
                                    }
                                    i3 = i + 1;
                                    mo7960d = i2;
                                    mo7961e = z;
                                }
                            }
                        }
                    }
                }
                i = i3;
                z = mo7961e;
                i2 = mo7960d;
                i3 = i + 1;
                mo7960d = i2;
                mo7961e = z;
            }
            return arrayList;
        } catch (Exception e3) {
            throw new C2080c(e3);
        }
    }

    /* renamed from: p */
    public static List<C2073s> m10126p(List<C2073s> list, final C2503v0 c2503v0) {
        ArrayList arrayList = new ArrayList(list);
        m10108K(arrayList, new AbstractC2084g() { // from class: c.i.a.a.j2.g
            @Override // p063c.p118i.p119a.p120a.p141j2.C2077v.AbstractC2084g
            /* renamed from: a */
            public final int mo7865a(Object obj) {
                return C2077v.m10104G(c2503v0, (C2073s) obj);
            }
        });
        return arrayList;
    }

    /* renamed from: q */
    public static C2073s m10127q() {
        return m10123m("audio/raw", false, false);
    }

    /* renamed from: r */
    private static Pair<Integer, Integer> m10128r(String str, String[] strArr) {
        if (strArr.length < 3) {
            String valueOf = String.valueOf(str);
            C2467u.m12054h("MediaCodecUtil", valueOf.length() != 0 ? "Ignoring malformed Dolby Vision codec string: ".concat(valueOf) : new String("Ignoring malformed Dolby Vision codec string: "));
            return null;
        }
        Matcher matcher = f9187a.matcher(strArr[1]);
        if (!matcher.matches()) {
            String valueOf2 = String.valueOf(str);
            C2467u.m12054h("MediaCodecUtil", valueOf2.length() != 0 ? "Ignoring malformed Dolby Vision codec string: ".concat(valueOf2) : new String("Ignoring malformed Dolby Vision codec string: "));
            return null;
        }
        String group = matcher.group(1);
        Integer m10117g = m10117g(group);
        if (m10117g == null) {
            String valueOf3 = String.valueOf(group);
            C2467u.m12054h("MediaCodecUtil", valueOf3.length() != 0 ? "Unknown Dolby Vision profile string: ".concat(valueOf3) : new String("Unknown Dolby Vision profile string: "));
            return null;
        }
        String str2 = strArr[2];
        Integer m10116f = m10116f(str2);
        if (m10116f != null) {
            return new Pair<>(m10117g, m10116f);
        }
        String valueOf4 = String.valueOf(str2);
        C2467u.m12054h("MediaCodecUtil", valueOf4.length() != 0 ? "Unknown Dolby Vision level string: ".concat(valueOf4) : new String("Unknown Dolby Vision level string: "));
        return null;
    }

    /* renamed from: s */
    private static Pair<Integer, Integer> m10129s(String str, String[] strArr) {
        if (strArr.length < 4) {
            String valueOf = String.valueOf(str);
            C2467u.m12054h("MediaCodecUtil", valueOf.length() != 0 ? "Ignoring malformed HEVC codec string: ".concat(valueOf) : new String("Ignoring malformed HEVC codec string: "));
            return null;
        }
        int i = 1;
        Matcher matcher = f9187a.matcher(strArr[1]);
        if (!matcher.matches()) {
            String valueOf2 = String.valueOf(str);
            C2467u.m12054h("MediaCodecUtil", valueOf2.length() != 0 ? "Ignoring malformed HEVC codec string: ".concat(valueOf2) : new String("Ignoring malformed HEVC codec string: "));
            return null;
        }
        String group = matcher.group(1);
        if (!SdkVersion.MINI_VERSION.equals(group)) {
            if (!"2".equals(group)) {
                String valueOf3 = String.valueOf(group);
                C2467u.m12054h("MediaCodecUtil", valueOf3.length() != 0 ? "Unknown HEVC profile string: ".concat(valueOf3) : new String("Unknown HEVC profile string: "));
                return null;
            }
            i = 2;
        }
        String str2 = strArr[3];
        Integer m10131u = m10131u(str2);
        if (m10131u != null) {
            return new Pair<>(Integer.valueOf(i), m10131u);
        }
        String valueOf4 = String.valueOf(str2);
        C2467u.m12054h("MediaCodecUtil", valueOf4.length() != 0 ? "Unknown HEVC level string: ".concat(valueOf4) : new String("Unknown HEVC level string: "));
        return null;
    }

    /* renamed from: t */
    private static Pair<Integer, Integer> m10130t(String str, String[] strArr) {
        String sb;
        if (strArr.length < 3) {
            String valueOf = String.valueOf(str);
            C2467u.m12054h("MediaCodecUtil", valueOf.length() != 0 ? "Ignoring malformed VP9 codec string: ".concat(valueOf) : new String("Ignoring malformed VP9 codec string: "));
            return null;
        }
        try {
            int parseInt = Integer.parseInt(strArr[1]);
            int parseInt2 = Integer.parseInt(strArr[2]);
            int m10110M = m10110M(parseInt);
            if (m10110M == -1) {
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append("Unknown VP9 profile: ");
                sb2.append(parseInt);
                sb = sb2.toString();
            } else {
                int m10109L = m10109L(parseInt2);
                if (m10109L != -1) {
                    return new Pair<>(Integer.valueOf(m10110M), Integer.valueOf(m10109L));
                }
                StringBuilder sb3 = new StringBuilder(30);
                sb3.append("Unknown VP9 level: ");
                sb3.append(parseInt2);
                sb = sb3.toString();
            }
            C2467u.m12054h("MediaCodecUtil", sb);
            return null;
        } catch (NumberFormatException unused) {
            String valueOf2 = String.valueOf(str);
            C2467u.m12054h("MediaCodecUtil", valueOf2.length() != 0 ? "Ignoring malformed VP9 codec string: ".concat(valueOf2) : new String("Ignoring malformed VP9 codec string: "));
            return null;
        }
    }

    /* renamed from: u */
    private static Integer m10131u(String str) {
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
    private static boolean m10132v(MediaCodecInfo mediaCodecInfo) {
        return C2458p0.f10466a >= 29 && m10133w(mediaCodecInfo);
    }

    /* renamed from: w */
    private static boolean m10133w(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isAlias();
    }

    /* renamed from: x */
    private static boolean m10134x(MediaCodecInfo mediaCodecInfo, String str, boolean z, String str2) {
        if (mediaCodecInfo.isEncoder() || (!z && str.endsWith(".secure"))) {
            return false;
        }
        int i = C2458p0.f10466a;
        if (i < 21 && ("CIPAACDecoder".equals(str) || "CIPMP3Decoder".equals(str) || "CIPVorbisDecoder".equals(str) || "CIPAMRNBDecoder".equals(str) || "AACDecoder".equals(str) || "MP3Decoder".equals(str))) {
            return false;
        }
        if (i < 18 && "OMX.MTK.AUDIO.DECODER.AAC".equals(str)) {
            String str3 = C2458p0.f10467b;
            if ("a70".equals(str3) || ("Xiaomi".equals(C2458p0.f10468c) && str3.startsWith("HM"))) {
                return false;
            }
        }
        if (i == 16 && "OMX.qcom.audio.decoder.mp3".equals(str)) {
            String str4 = C2458p0.f10467b;
            if ("dlxu".equals(str4) || "protou".equals(str4) || "ville".equals(str4) || "villeplus".equals(str4) || "villec2".equals(str4) || str4.startsWith("gee") || "C6602".equals(str4) || "C6603".equals(str4) || "C6606".equals(str4) || "C6616".equals(str4) || "L36h".equals(str4) || "SO-02E".equals(str4)) {
                return false;
            }
        }
        if (i == 16 && "OMX.qcom.audio.decoder.aac".equals(str)) {
            String str5 = C2458p0.f10467b;
            if ("C1504".equals(str5) || "C1505".equals(str5) || "C1604".equals(str5) || "C1605".equals(str5)) {
                return false;
            }
        }
        if (i < 24 && (("OMX.SEC.aac.dec".equals(str) || "OMX.Exynos.AAC.Decoder".equals(str)) && "samsung".equals(C2458p0.f10468c))) {
            String str6 = C2458p0.f10467b;
            if (str6.startsWith("zeroflte") || str6.startsWith("zerolte") || str6.startsWith("zenlte") || "SC-05G".equals(str6) || "marinelteatt".equals(str6) || "404SC".equals(str6) || "SC-04G".equals(str6) || "SCV31".equals(str6)) {
                return false;
            }
        }
        if (i <= 19 && "OMX.SEC.vp8.dec".equals(str) && "samsung".equals(C2458p0.f10468c)) {
            String str7 = C2458p0.f10467b;
            if (str7.startsWith("d2") || str7.startsWith("serrano") || str7.startsWith("jflte") || str7.startsWith("santos") || str7.startsWith("t0")) {
                return false;
            }
        }
        if (i <= 19 && C2458p0.f10467b.startsWith("jflte") && "OMX.qcom.video.decoder.vp8".equals(str)) {
            return false;
        }
        return !"audio/eac3-joc".equals(str2) || !"OMX.MTK.AUDIO.DECODER.DSPAC3".equals(str);
    }

    /* renamed from: y */
    private static boolean m10135y(MediaCodecInfo mediaCodecInfo) {
        return C2458p0.f10466a >= 29 ? m10136z(mediaCodecInfo) : !m10098A(mediaCodecInfo);
    }

    /* renamed from: z */
    private static boolean m10136z(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isHardwareAccelerated();
    }
}
