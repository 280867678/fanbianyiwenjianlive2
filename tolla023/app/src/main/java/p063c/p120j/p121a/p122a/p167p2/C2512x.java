package p063c.p120j.p121a.p122a.p167p2;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p063c.p120j.p121a.p122a.p124c2.C1728k;

/* renamed from: c.j.a.a.p2.x */
/* loaded from: classes.dex */
public final class C2512x {

    /* renamed from: a */
    private static final ArrayList<C2513a> f10536a = new ArrayList<>();

    /* renamed from: b */
    private static final Pattern f10537b = Pattern.compile("^mp4a\\.([a-zA-Z0-9]{2})(?:\\.([0-9]{1,2}))?$");

    /* renamed from: c.j.a.a.p2.x$a */
    /* loaded from: classes.dex */
    public static final class C2513a {

        /* renamed from: a */
        public final String f10538a;

        /* renamed from: b */
        public final String f10539b;

        /* renamed from: c */
        public final int f10540c;
    }

    /* renamed from: c.j.a.a.p2.x$b */
    /* loaded from: classes.dex */
    public static final class C2514b {

        /* renamed from: a */
        public final int f10541a;

        /* renamed from: b */
        public final int f10542b;

        public C2514b(int i, int i2) {
            this.f10541a = i;
            this.f10542b = i2;
        }
    }

    /* renamed from: a */
    public static boolean m18294a(String str, String str2) {
        C2514b m18286i;
        int m21116d;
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
                return (str2 == null || (m18286i = m18286i(str2)) == null || (m21116d = C1728k.m21116d(m18286i.f10542b)) == 0 || m21116d == 16) ? false : true;
            default:
                return false;
        }
    }

    /* renamed from: b */
    public static boolean m18293b(String str, String str2) {
        return m18291d(str, str2) != null;
    }

    /* renamed from: c */
    public static String m18292c(String str) {
        if (str == null) {
            return null;
        }
        for (String str2 : C2500p0.m18431P0(str)) {
            String m18288g = m18288g(str2);
            if (m18288g != null && m18279p(m18288g)) {
                return m18288g;
            }
        }
        return null;
    }

    /* renamed from: d */
    public static String m18291d(String str, String str2) {
        if (str == null || str2 == null) {
            return null;
        }
        String[] m18431P0 = C2500p0.m18431P0(str);
        StringBuilder sb = new StringBuilder();
        for (String str3 : m18431P0) {
            if (str2.equals(m18288g(str3))) {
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
    private static String m18290e(String str) {
        int size = f10536a.size();
        for (int i = 0; i < size; i++) {
            C2513a c2513a = f10536a.get(i);
            if (str.startsWith(c2513a.f10539b)) {
                return c2513a.f10538a;
            }
        }
        return null;
    }

    /* renamed from: f */
    public static int m18289f(String str, String str2) {
        C2514b m18286i;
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
                if (str2 != null && (m18286i = m18286i(str2)) != null) {
                    return C1728k.m21116d(m18286i.f10542b);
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
    public static String m18288g(String str) {
        C2514b m18286i;
        String str2 = null;
        if (str == null) {
            return null;
        }
        String m18421U0 = C2500p0.m18421U0(str.trim());
        if (m18421U0.startsWith("avc1") || m18421U0.startsWith("avc3")) {
            return "video/avc";
        }
        if (m18421U0.startsWith("hev1") || m18421U0.startsWith("hvc1")) {
            return "video/hevc";
        }
        if (m18421U0.startsWith("dvav") || m18421U0.startsWith("dva1") || m18421U0.startsWith("dvhe") || m18421U0.startsWith("dvh1")) {
            return "video/dolby-vision";
        }
        if (m18421U0.startsWith("av01")) {
            return "video/av01";
        }
        if (m18421U0.startsWith("vp9") || m18421U0.startsWith("vp09")) {
            return "video/x-vnd.on2.vp9";
        }
        if (m18421U0.startsWith("vp8") || m18421U0.startsWith("vp08")) {
            return "video/x-vnd.on2.vp8";
        }
        if (!m18421U0.startsWith("mp4a")) {
            return (m18421U0.startsWith("ac-3") || m18421U0.startsWith("dac3")) ? "audio/ac3" : (m18421U0.startsWith("ec-3") || m18421U0.startsWith("dec3")) ? "audio/eac3" : m18421U0.startsWith("ec+3") ? "audio/eac3-joc" : (m18421U0.startsWith("ac-4") || m18421U0.startsWith("dac4")) ? "audio/ac4" : (m18421U0.startsWith("dtsc") || m18421U0.startsWith("dtse")) ? "audio/vnd.dts" : (m18421U0.startsWith("dtsh") || m18421U0.startsWith("dtsl")) ? "audio/vnd.dts.hd" : m18421U0.startsWith("opus") ? "audio/opus" : m18421U0.startsWith("vorbis") ? "audio/vorbis" : m18421U0.startsWith("flac") ? "audio/flac" : m18421U0.startsWith("stpp") ? "application/ttml+xml" : m18421U0.startsWith("wvtt") ? "text/vtt" : m18421U0.contains("cea708") ? "application/cea-708" : (m18421U0.contains("eia608") || m18421U0.contains("cea608")) ? "application/cea-608" : m18290e(m18421U0);
        }
        if (m18421U0.startsWith("mp4a.") && (m18286i = m18286i(m18421U0)) != null) {
            str2 = m18287h(m18286i.f10541a);
        }
        return str2 == null ? "audio/mp4a-latm" : str2;
    }

    /* renamed from: h */
    public static String m18287h(int i) {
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
    static C2514b m18286i(String str) {
        Matcher matcher = f10537b.matcher(str);
        if (!matcher.matches()) {
            return null;
        }
        String str2 = (String) C2469f.m18567e(matcher.group(1));
        String group = matcher.group(2);
        int i = 0;
        try {
            int parseInt = Integer.parseInt(str2, 16);
            if (group != null) {
                i = Integer.parseInt(group);
            }
            return new C2514b(parseInt, i);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    /* renamed from: j */
    public static String m18285j(String str) {
        if (str == null) {
            return null;
        }
        for (String str2 : C2500p0.m18431P0(str)) {
            String m18288g = m18288g(str2);
            if (m18288g != null && m18277r(m18288g)) {
                return m18288g;
            }
        }
        return null;
    }

    /* renamed from: k */
    private static String m18284k(String str) {
        int indexOf;
        if (str == null || (indexOf = str.indexOf(47)) == -1) {
            return null;
        }
        return str.substring(0, indexOf);
    }

    /* renamed from: l */
    public static int m18283l(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (m18279p(str)) {
            return 1;
        }
        if (m18276s(str)) {
            return 2;
        }
        if (m18277r(str)) {
            return 3;
        }
        if ("application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str)) {
            return 5;
        }
        if (!"application/x-camera-motion".equals(str)) {
            return m18282m(str);
        }
        return 6;
    }

    /* renamed from: m */
    private static int m18282m(String str) {
        int size = f10536a.size();
        for (int i = 0; i < size; i++) {
            C2513a c2513a = f10536a.get(i);
            if (str.equals(c2513a.f10538a)) {
                return c2513a.f10540c;
            }
        }
        return -1;
    }

    /* renamed from: n */
    public static int m18281n(String str) {
        return m18283l(m18288g(str));
    }

    /* renamed from: o */
    public static String m18280o(String str) {
        if (str == null) {
            return null;
        }
        for (String str2 : C2500p0.m18431P0(str)) {
            String m18288g = m18288g(str2);
            if (m18288g != null && m18276s(m18288g)) {
                return m18288g;
            }
        }
        return null;
    }

    /* renamed from: p */
    public static boolean m18279p(String str) {
        return "audio".equals(m18284k(str));
    }

    /* renamed from: q */
    public static boolean m18278q(String str) {
        if (str == null) {
            return false;
        }
        return str.startsWith("video/webm") || str.startsWith("audio/webm") || str.startsWith("application/webm") || str.startsWith("video/x-matroska") || str.startsWith("audio/x-matroska") || str.startsWith("application/x-matroska");
    }

    /* renamed from: r */
    public static boolean m18277r(String str) {
        return "text".equals(m18284k(str)) || "application/cea-608".equals(str) || "application/cea-708".equals(str) || "application/x-mp4-cea-608".equals(str) || "application/x-subrip".equals(str) || "application/ttml+xml".equals(str) || "application/x-quicktime-tx3g".equals(str) || "application/x-mp4-vtt".equals(str) || "application/x-rawcc".equals(str) || "application/vobsub".equals(str) || "application/pgs".equals(str) || "application/dvbsubs".equals(str);
    }

    /* renamed from: s */
    public static boolean m18276s(String str) {
        return "video".equals(m18284k(str));
    }

    /* renamed from: t */
    public static String m18275t(String str) {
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
