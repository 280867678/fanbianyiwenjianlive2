package tencent.p774y6;

import android.text.TextUtils;
import com.umeng.commonsdk.statistics.UMErrorCode;
import java.util.ArrayList;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p741x4.AacUtil;

/* renamed from: tencent.y6.x */
/* loaded from: classes.dex */
public final class MimeTypes {

    /* renamed from: a */
    public static final ArrayList<C6967a> f26393a = new ArrayList<>();

    /* renamed from: b */
    public static final Pattern f26394b = Pattern.compile("^mp4a\\.([a-zA-Z0-9]{2})(?:\\.([0-9]{1,2}))?$");

    /* compiled from: MimeTypes.java */
    /* renamed from: tencent.y6.x$a */
    /* loaded from: classes.dex */
    public static final class C6967a {
    }

    /* compiled from: MimeTypes.java */
    /* renamed from: tencent.y6.x$b */
    /* loaded from: classes.dex */
    public static final class C6968b {

        /* renamed from: a */
        public final int f26395a;

        /* renamed from: b */
        public final int f26396b;

        public C6968b(int i, int i2) {
            this.f26395a = i;
            this.f26396b = i2;
        }
    }

    /* renamed from: a */
    public static boolean m577a(String str, String str2) {
        C6968b g;
        int c;
        if (str == null) {
            return false;
        }
        char c2 = 65535;
        switch (str.hashCode()) {
            case -2123537834:
                if (str.equals("audio/eac3-joc")) {
                    c2 = 0;
                    break;
                }
                break;
            case -432837260:
                if (str.equals("audio/mpeg-L1")) {
                    c2 = 1;
                    break;
                }
                break;
            case -432837259:
                if (str.equals("audio/mpeg-L2")) {
                    c2 = 2;
                    break;
                }
                break;
            case -53558318:
                if (str.equals("audio/mp4a-latm")) {
                    c2 = 3;
                    break;
                }
                break;
            case 187078296:
                if (str.equals("audio/ac3")) {
                    c2 = 4;
                    break;
                }
                break;
            case 187094639:
                if (str.equals("audio/raw")) {
                    c2 = 5;
                    break;
                }
                break;
            case 1504578661:
                if (str.equals("audio/eac3")) {
                    c2 = 6;
                    break;
                }
                break;
            case 1504619009:
                if (str.equals("audio/flac")) {
                    c2 = 7;
                    break;
                }
                break;
            case 1504831518:
                if (str.equals("audio/mpeg")) {
                    c2 = '\b';
                    break;
                }
                break;
            case 1903231877:
                if (str.equals("audio/g711-alaw")) {
                    c2 = '\t';
                    break;
                }
                break;
            case 1903589369:
                if (str.equals("audio/g711-mlaw")) {
                    c2 = '\n';
                    break;
                }
                break;
        }
        switch (c2) {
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
                return (str2 == null || (g = m571g(str2)) == null || (c = AacUtil.m1436c(g.f26396b)) == 0 || c == 16) ? false : true;
            default:
                return false;
        }
    }

    /* renamed from: b */
    public static String m576b(String str) {
        if (str == null) {
            return null;
        }
        for (String str2 : C6958m0.m633T(str)) {
            String e = m573e(str2);
            if (e != null && m567k(e)) {
                return e;
            }
        }
        return null;
    }

    /* renamed from: c */
    public static String m575c(String str, String str2) {
        if (str == null || str2 == null) {
            return null;
        }
        String[] T = C6958m0.m633T(str);
        StringBuilder sb = new StringBuilder();
        for (String str3 : T) {
            if (str2.equals(m573e(str3))) {
                if (sb.length() > 0) {
                    sb.append(",");
                }
                sb.append(str3);
            }
        }
        if (sb.length() > 0) {
            return sb.toString();
        }
        return null;
    }

    /* renamed from: d */
    public static int m574d(String str, String str2) {
        C6968b g;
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
                if (str2 == null || (g = m571g(str2)) == null) {
                    return 0;
                }
                return AacUtil.m1436c(g.f26396b);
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

    /* renamed from: e */
    public static String m573e(String str) {
        C6968b g;
        String str2 = null;
        if (str == null) {
            return null;
        }
        String w0 = AnimatorSetCompat.m2309w0(str.trim());
        if (w0.startsWith("avc1") || w0.startsWith("avc3")) {
            return "video/avc";
        }
        if (w0.startsWith("hev1") || w0.startsWith("hvc1")) {
            return "video/hevc";
        }
        if (w0.startsWith("dvav") || w0.startsWith("dva1") || w0.startsWith("dvhe") || w0.startsWith("dvh1")) {
            return "video/dolby-vision";
        }
        if (w0.startsWith("av01")) {
            return "video/av01";
        }
        if (w0.startsWith("vp9") || w0.startsWith("vp09")) {
            return "video/x-vnd.on2.vp9";
        }
        if (w0.startsWith("vp8") || w0.startsWith("vp08")) {
            return "video/x-vnd.on2.vp8";
        }
        if (w0.startsWith("mp4a")) {
            if (w0.startsWith("mp4a.") && (g = m571g(w0)) != null) {
                str2 = m572f(g.f26395a);
            }
            return str2 == null ? "audio/mp4a-latm" : str2;
        } else if (w0.startsWith("mha1")) {
            return "audio/mha1";
        } else {
            if (w0.startsWith("mhm1")) {
                return "audio/mhm1";
            }
            if (w0.startsWith("ac-3") || w0.startsWith("dac3")) {
                return "audio/ac3";
            }
            if (w0.startsWith("ec-3") || w0.startsWith("dec3")) {
                return "audio/eac3";
            }
            if (w0.startsWith("ec+3")) {
                return "audio/eac3-joc";
            }
            if (w0.startsWith("ac-4") || w0.startsWith("dac4")) {
                return "audio/ac4";
            }
            if (w0.startsWith("dtsc") || w0.startsWith("dtse")) {
                return "audio/vnd.dts";
            }
            if (w0.startsWith("dtsh") || w0.startsWith("dtsl")) {
                return "audio/vnd.dts.hd";
            }
            if (w0.startsWith("opus")) {
                return "audio/opus";
            }
            if (w0.startsWith("vorbis")) {
                return "audio/vorbis";
            }
            if (w0.startsWith("flac")) {
                return "audio/flac";
            }
            if (w0.startsWith("stpp")) {
                return "application/ttml+xml";
            }
            if (w0.startsWith("wvtt")) {
                return "text/vtt";
            }
            if (w0.contains("cea708")) {
                return "application/cea-708";
            }
            if (w0.contains("eia608") || w0.contains("cea608")) {
                return "application/cea-608";
            }
            int size = f26393a.size();
            for (int i = 0; i < size; i++) {
                Objects.requireNonNull(f26393a.get(i));
                if (w0.startsWith(null)) {
                    break;
                }
            }
            return null;
        }
    }

    /* renamed from: f */
    public static String m572f(int i) {
        if (i == 32) {
            return "video/mp4v-es";
        }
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
            case UMErrorCode.E_UM_BE_SAVE_FAILED /* 101 */:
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

    /* renamed from: g */
    public static C6968b m571g(String str) {
        Matcher matcher = f26394b.matcher(str);
        if (!matcher.matches()) {
            return null;
        }
        String group = matcher.group(1);
        Objects.requireNonNull(group);
        String group2 = matcher.group(2);
        int i = 0;
        try {
            int parseInt = Integer.parseInt(group, 16);
            if (group2 != null) {
                i = Integer.parseInt(group2);
            }
            return new C6968b(parseInt, i);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    /* renamed from: h */
    public static String m570h(String str) {
        int indexOf;
        if (str == null || (indexOf = str.indexOf(47)) == -1) {
            return null;
        }
        return str.substring(0, indexOf);
    }

    /* renamed from: i */
    public static int m569i(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (m567k(str)) {
            return 1;
        }
        if (m565m(str)) {
            return 2;
        }
        if (m566l(str)) {
            return 3;
        }
        if ("application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str)) {
            return 5;
        }
        if ("application/x-camera-motion".equals(str)) {
            return 6;
        }
        int size = f26393a.size();
        for (int i = 0; i < size; i++) {
            Objects.requireNonNull(f26393a.get(i));
            if (str.equals(null)) {
                return 0;
            }
        }
        return -1;
    }

    /* renamed from: j */
    public static String m568j(String str) {
        if (str == null) {
            return null;
        }
        for (String str2 : C6958m0.m633T(str)) {
            String e = m573e(str2);
            if (e != null && m565m(e)) {
                return e;
            }
        }
        return null;
    }

    /* renamed from: k */
    public static boolean m567k(String str) {
        return "audio".equals(m570h(str));
    }

    /* renamed from: l */
    public static boolean m566l(String str) {
        return "text".equals(m570h(str)) || "application/cea-608".equals(str) || "application/cea-708".equals(str) || "application/x-mp4-cea-608".equals(str) || "application/x-subrip".equals(str) || "application/ttml+xml".equals(str) || "application/x-quicktime-tx3g".equals(str) || "application/x-mp4-vtt".equals(str) || "application/x-rawcc".equals(str) || "application/vobsub".equals(str) || "application/pgs".equals(str) || "application/dvbsubs".equals(str);
    }

    /* renamed from: m */
    public static boolean m565m(String str) {
        return "video".equals(m570h(str));
    }
}
