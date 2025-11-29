package p063c.p118i.p119a.p120a.p165p2;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p063c.p118i.p119a.p120a.p122c2.C1704k;

/* renamed from: c.i.a.a.p2.x */
/* loaded from: classes.dex */
public final class C2488x {

    /* renamed from: a */
    private static final ArrayList<C2489a> f10508a = new ArrayList<>();

    /* renamed from: b */
    private static final Pattern f10509b = Pattern.compile("^mp4a\\.([a-zA-Z0-9]{2})(?:\\.([0-9]{1,2}))?$");

    /* renamed from: c.i.a.a.p2.x$a */
    /* loaded from: classes.dex */
    public static final class C2489a {

        /* renamed from: a */
        public final String f10510a;

        /* renamed from: b */
        public final String f10511b;

        /* renamed from: c */
        public final int f10512c;
    }

    /* renamed from: c.i.a.a.p2.x$b */
    /* loaded from: classes.dex */
    public static final class C2490b {

        /* renamed from: a */
        public final int f10513a;

        /* renamed from: b */
        public final int f10514b;

        public C2490b(int i, int i2) {
            this.f10513a = i;
            this.f10514b = i2;
        }
    }

    /* renamed from: a */
    public static boolean m17287a(String str, String str2) {
        C2490b m17279i;
        int m20109d;
        if (str == null) {
            return false;
        }
        char c = 65535;
        switch (str.hashCode()) {
            case -2123537834:
                if (str.equals("audio/eac3-joc")) {
                    c = 0;
                    break;
                }
                break;
            case -432837260:
                if (str.equals("audio/mpeg-L1")) {
                    c = 1;
                    break;
                }
                break;
            case -432837259:
                if (str.equals("audio/mpeg-L2")) {
                    c = 2;
                    break;
                }
                break;
            case -53558318:
                if (str.equals("audio/mp4a-latm")) {
                    c = 3;
                    break;
                }
                break;
            case 187078296:
                if (str.equals("audio/ac3")) {
                    c = 4;
                    break;
                }
                break;
            case 187094639:
                if (str.equals("audio/raw")) {
                    c = 5;
                    break;
                }
                break;
            case 1504578661:
                if (str.equals("audio/eac3")) {
                    c = 6;
                    break;
                }
                break;
            case 1504619009:
                if (str.equals("audio/flac")) {
                    c = 7;
                    break;
                }
                break;
            case 1504831518:
                if (str.equals("audio/mpeg")) {
                    c = '\b';
                    break;
                }
                break;
            case 1903231877:
                if (str.equals("audio/g711-alaw")) {
                    c = '\t';
                    break;
                }
                break;
            case 1903589369:
                if (str.equals("audio/g711-mlaw")) {
                    c = '\n';
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
            case 1:
            case 2:
            case 4:
            case 5:
            case 6:
            case 7:
            case '\b':
            case '\t':
            case '\n':
                return true;
            case 3:
                return (str2 == null || (m17279i = m17279i(str2)) == null || (m20109d = C1704k.m20109d(m17279i.f10514b)) == 0 || m20109d == 16) ? false : true;
            default:
                return false;
        }
    }

    /* renamed from: b */
    public static boolean m17286b(String str, String str2) {
        return m17284d(str, str2) != null;
    }

    /* renamed from: c */
    public static String m17285c(String str) {
        if (str == null) {
            return null;
        }
        for (String str2 : C2476p0.m17424P0(str)) {
            String m17281g = m17281g(str2);
            if (m17281g != null && m17272p(m17281g)) {
                return m17281g;
            }
        }
        return null;
    }

    /* renamed from: d */
    public static String m17284d(String str, String str2) {
        if (str == null || str2 == null) {
            return null;
        }
        String[] m17424P0 = C2476p0.m17424P0(str);
        StringBuilder sb = new StringBuilder();
        for (String str3 : m17424P0) {
            if (str2.equals(m17281g(str3))) {
                if (sb.length() > 0) {
                    sb.append(",");
                }
                sb.append(str3);
            }
        }
        if (sb.length() <= 0) {
            return null;
        }
        return sb.toString();
    }

    /* renamed from: e */
    private static String m17283e(String str) {
        int size = f10508a.size();
        for (int i = 0; i < size; i++) {
            C2489a c2489a = f10508a.get(i);
            if (str.startsWith(c2489a.f10511b)) {
                return c2489a.f10510a;
            }
        }
        return null;
    }

    /* renamed from: f */
    public static int m17282f(String str, String str2) {
        C2490b m17279i;
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -2123537834:
                if (str.equals("audio/eac3-joc")) {
                    c = 0;
                    break;
                }
                break;
            case -1095064472:
                if (str.equals("audio/vnd.dts")) {
                    c = 1;
                    break;
                }
                break;
            case -53558318:
                if (str.equals("audio/mp4a-latm")) {
                    c = 2;
                    break;
                }
                break;
            case 187078296:
                if (str.equals("audio/ac3")) {
                    c = 3;
                    break;
                }
                break;
            case 187078297:
                if (str.equals("audio/ac4")) {
                    c = 4;
                    break;
                }
                break;
            case 1504578661:
                if (str.equals("audio/eac3")) {
                    c = 5;
                    break;
                }
                break;
            case 1504831518:
                if (str.equals("audio/mpeg")) {
                    c = 6;
                    break;
                }
                break;
            case 1505942594:
                if (str.equals("audio/vnd.dts.hd")) {
                    c = 7;
                    break;
                }
                break;
            case 1556697186:
                if (str.equals("audio/true-hd")) {
                    c = '\b';
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return 18;
            case 1:
                return 7;
            case 2:
                if (str2 != null && (m17279i = m17279i(str2)) != null) {
                    return C1704k.m20109d(m17279i.f10514b);
                }
                return 0;
            case 3:
                return 5;
            case 4:
                return 17;
            case 5:
                return 6;
            case 6:
                return 9;
            case 7:
                return 8;
            case '\b':
                return 14;
            default:
                return 0;
        }
    }

    /* renamed from: g */
    public static String m17281g(String str) {
        C2490b m17279i;
        String str2 = null;
        if (str == null) {
            return null;
        }
        String m17414U0 = C2476p0.m17414U0(str.trim());
        if (m17414U0.startsWith("avc1") || m17414U0.startsWith("avc3")) {
            return "video/avc";
        }
        if (m17414U0.startsWith("hev1") || m17414U0.startsWith("hvc1")) {
            return "video/hevc";
        }
        if (m17414U0.startsWith("dvav") || m17414U0.startsWith("dva1") || m17414U0.startsWith("dvhe") || m17414U0.startsWith("dvh1")) {
            return "video/dolby-vision";
        }
        if (m17414U0.startsWith("av01")) {
            return "video/av01";
        }
        if (m17414U0.startsWith("vp9") || m17414U0.startsWith("vp09")) {
            return "video/x-vnd.on2.vp9";
        }
        if (m17414U0.startsWith("vp8") || m17414U0.startsWith("vp08")) {
            return "video/x-vnd.on2.vp8";
        }
        if (!m17414U0.startsWith("mp4a")) {
            return (m17414U0.startsWith("ac-3") || m17414U0.startsWith("dac3")) ? "audio/ac3" : (m17414U0.startsWith("ec-3") || m17414U0.startsWith("dec3")) ? "audio/eac3" : m17414U0.startsWith("ec+3") ? "audio/eac3-joc" : (m17414U0.startsWith("ac-4") || m17414U0.startsWith("dac4")) ? "audio/ac4" : (m17414U0.startsWith("dtsc") || m17414U0.startsWith("dtse")) ? "audio/vnd.dts" : (m17414U0.startsWith("dtsh") || m17414U0.startsWith("dtsl")) ? "audio/vnd.dts.hd" : m17414U0.startsWith("opus") ? "audio/opus" : m17414U0.startsWith("vorbis") ? "audio/vorbis" : m17414U0.startsWith("flac") ? "audio/flac" : m17414U0.startsWith("stpp") ? "application/ttml+xml" : m17414U0.startsWith("wvtt") ? "text/vtt" : m17414U0.contains("cea708") ? "application/cea-708" : (m17414U0.contains("eia608") || m17414U0.contains("cea608")) ? "application/cea-608" : m17283e(m17414U0);
        }
        if (m17414U0.startsWith("mp4a.") && (m17279i = m17279i(m17414U0)) != null) {
            str2 = m17280h(m17279i.f10513a);
        }
        return str2 == null ? "audio/mp4a-latm" : str2;
    }

    /* renamed from: h */
    public static String m17280h(int i) {
        if (i != 32) {
            if (i == 33) {
                return "video/avc";
            }
            if (i == 35) {
                return "video/hevc";
            }
            if (i == 64) {
                return "audio/mp4a-latm";
            }
            if (i == 163) {
                return "video/wvc1";
            }
            if (i == 177) {
                return "video/x-vnd.on2.vp9";
            }
            if (i == 165) {
                return "audio/ac3";
            }
            if (i == 166) {
                return "audio/eac3";
            }
            switch (i) {
                case 96:
                case 97:
                case 98:
                case 99:
                case 100:
                case 101:
                    return "video/mpeg2";
                case 102:
                case 103:
                case 104:
                    return "audio/mp4a-latm";
                case 105:
                case 107:
                    return "audio/mpeg";
                case 106:
                    return "video/mpeg";
                default:
                    switch (i) {
                        case 169:
                        case 172:
                            return "audio/vnd.dts";
                        case 170:
                        case 171:
                            return "audio/vnd.dts.hd";
                        case 173:
                            return "audio/opus";
                        case 174:
                            return "audio/ac4";
                        default:
                            return null;
                    }
            }
        }
        return "video/mp4v-es";
    }

    /* renamed from: i */
    static C2490b m17279i(String str) {
        Matcher matcher = f10509b.matcher(str);
        if (!matcher.matches()) {
            return null;
        }
        String str2 = (String) C2445f.m17560e(matcher.group(1));
        String group = matcher.group(2);
        int i = 0;
        try {
            int parseInt = Integer.parseInt(str2, 16);
            if (group != null) {
                i = Integer.parseInt(group);
            }
            return new C2490b(parseInt, i);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    /* renamed from: j */
    public static String m17278j(String str) {
        if (str == null) {
            return null;
        }
        for (String str2 : C2476p0.m17424P0(str)) {
            String m17281g = m17281g(str2);
            if (m17281g != null && m17270r(m17281g)) {
                return m17281g;
            }
        }
        return null;
    }

    /* renamed from: k */
    private static String m17277k(String str) {
        int indexOf;
        if (str == null || (indexOf = str.indexOf(47)) == -1) {
            return null;
        }
        return str.substring(0, indexOf);
    }

    /* renamed from: l */
    public static int m17276l(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (m17272p(str)) {
            return 1;
        }
        if (m17269s(str)) {
            return 2;
        }
        if (m17270r(str)) {
            return 3;
        }
        if ("application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str)) {
            return 5;
        }
        if (!"application/x-camera-motion".equals(str)) {
            return m17275m(str);
        }
        return 6;
    }

    /* renamed from: m */
    private static int m17275m(String str) {
        int size = f10508a.size();
        for (int i = 0; i < size; i++) {
            C2489a c2489a = f10508a.get(i);
            if (str.equals(c2489a.f10510a)) {
                return c2489a.f10512c;
            }
        }
        return -1;
    }

    /* renamed from: n */
    public static int m17274n(String str) {
        return m17276l(m17281g(str));
    }

    /* renamed from: o */
    public static String m17273o(String str) {
        if (str == null) {
            return null;
        }
        for (String str2 : C2476p0.m17424P0(str)) {
            String m17281g = m17281g(str2);
            if (m17281g != null && m17269s(m17281g)) {
                return m17281g;
            }
        }
        return null;
    }

    /* renamed from: p */
    public static boolean m17272p(String str) {
        return "audio".equals(m17277k(str));
    }

    /* renamed from: q */
    public static boolean m17271q(String str) {
        if (str == null) {
            return false;
        }
        return str.startsWith("video/webm") || str.startsWith("audio/webm") || str.startsWith("application/webm") || str.startsWith("video/x-matroska") || str.startsWith("audio/x-matroska") || str.startsWith("application/x-matroska");
    }

    /* renamed from: r */
    public static boolean m17270r(String str) {
        return "text".equals(m17277k(str)) || "application/cea-608".equals(str) || "application/cea-708".equals(str) || "application/x-mp4-cea-608".equals(str) || "application/x-subrip".equals(str) || "application/ttml+xml".equals(str) || "application/x-quicktime-tx3g".equals(str) || "application/x-mp4-vtt".equals(str) || "application/x-rawcc".equals(str) || "application/vobsub".equals(str) || "application/pgs".equals(str) || "application/dvbsubs".equals(str);
    }

    /* renamed from: s */
    public static boolean m17269s(String str) {
        return "video".equals(m17277k(str));
    }

    /* renamed from: t */
    public static String m17268t(String str) {
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1007807498:
                if (str.equals("audio/x-flac")) {
                    c = 0;
                    break;
                }
                break;
            case -586683234:
                if (str.equals("audio/x-wav")) {
                    c = 1;
                    break;
                }
                break;
            case 187090231:
                if (str.equals("audio/mp3")) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return "audio/flac";
            case 1:
                return "audio/wav";
            case 2:
                return "audio/mpeg";
            default:
                return str;
        }
    }
}
