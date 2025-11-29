package p067e.p170j.p171a.p172a.p219w0;

import android.support.annotation.Nullable;
import android.text.TextUtils;
import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayList;

/* renamed from: e.j.a.a.w0.r */
/* loaded from: classes.dex */
public final class MimeTypes {

    /* renamed from: a */
    public static final ArrayList<C4647a> f16446a = new ArrayList<>();

    /* compiled from: MimeTypes.java */
    /* renamed from: e.j.a.a.w0.r$a */
    /* loaded from: classes.dex */
    public static final class C4647a {

        /* renamed from: a */
        public final String f16447a;

        /* renamed from: b */
        public final String f16448b;

        /* renamed from: c */
        public final int f16449c;
    }

    @Nullable
    /* renamed from: a */
    public static String m6174a(int i) {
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
                    case TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_2 /* 172 */:
                        return "audio/vnd.dts";
                    case TbsListener.ErrorCode.NEEDDOWNLOAD_TRUE /* 170 */:
                    case TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_1 /* 171 */:
                        return "audio/vnd.dts.hd";
                    case TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_3 /* 173 */:
                        return "audio/opus";
                    default:
                        return null;
                }
        }
    }

    @Nullable
    /* renamed from: a */
    public static String m6173a(@Nullable String str) {
        if (str == null) {
            return null;
        }
        for (String str2 : C4643i0.m6220i(str)) {
            String d = m6170d(str2);
            if (d != null && m6164j(d)) {
                return d;
            }
        }
        return null;
    }

    @Nullable
    /* renamed from: b */
    public static String m6172b(String str) {
        int size = f16446a.size();
        for (int i = 0; i < size; i++) {
            C4647a aVar = f16446a.get(i);
            if (str.startsWith(aVar.f16448b)) {
                return aVar.f16447a;
            }
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: c */
    public static int m6171c(String str) {
        char c;
        switch (str.hashCode()) {
            case -2123537834:
                if (str.equals("audio/eac3-joc")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case -1095064472:
                if (str.equals("audio/vnd.dts")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 187078296:
                if (str.equals("audio/ac3")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 1504578661:
                if (str.equals("audio/eac3")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 1505942594:
                if (str.equals("audio/vnd.dts.hd")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 1556697186:
                if (str.equals("audio/true-hd")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        if (c == 0) {
            return 5;
        }
        if (c == 1 || c == 2) {
            return 6;
        }
        if (c == 3) {
            return 7;
        }
        if (c != 4) {
            return c != 5 ? 0 : 14;
        }
        return 8;
    }

    @Nullable
    /* renamed from: d */
    public static String m6170d(@Nullable String str) {
        String str2 = null;
        if (str == null) {
            return null;
        }
        String j = C4643i0.m6219j(str.trim());
        if (j.startsWith("avc1") || j.startsWith("avc3")) {
            return "video/avc";
        }
        if (j.startsWith("hev1") || j.startsWith("hvc1")) {
            return "video/hevc";
        }
        if (j.startsWith("vp9") || j.startsWith("vp09")) {
            return "video/x-vnd.on2.vp9";
        }
        if (j.startsWith("vp8") || j.startsWith("vp08")) {
            return "video/x-vnd.on2.vp8";
        }
        if (!j.startsWith("mp4a")) {
            return (j.startsWith("ac-3") || j.startsWith("dac3")) ? "audio/ac3" : (j.startsWith("ec-3") || j.startsWith("dec3")) ? "audio/eac3" : j.startsWith("ec+3") ? "audio/eac3-joc" : (j.startsWith("dtsc") || j.startsWith("dtse")) ? "audio/vnd.dts" : (j.startsWith("dtsh") || j.startsWith("dtsl")) ? "audio/vnd.dts.hd" : j.startsWith("opus") ? "audio/opus" : j.startsWith("vorbis") ? "audio/vorbis" : j.startsWith("flac") ? "audio/flac" : m6172b(j);
        }
        if (j.startsWith("mp4a.")) {
            String substring = j.substring(5);
            if (substring.length() >= 2) {
                try {
                    str2 = m6174a(Integer.parseInt(C4643i0.m6218k(substring.substring(0, 2)), 16));
                } catch (NumberFormatException unused) {
                }
            }
        }
        return str2 == null ? "audio/mp4a-latm" : str2;
    }

    @Nullable
    /* renamed from: e */
    public static String m6169e(@Nullable String str) {
        if (str == null) {
            return null;
        }
        int indexOf = str.indexOf(47);
        if (indexOf != -1) {
            return str.substring(0, indexOf);
        }
        throw new IllegalArgumentException("Invalid mime type: " + str);
    }

    /* renamed from: f */
    public static int m6168f(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (m6164j(str)) {
            return 1;
        }
        if (m6162l(str)) {
            return 2;
        }
        if (m6163k(str) || "application/cea-608".equals(str) || "application/cea-708".equals(str) || "application/x-mp4-cea-608".equals(str) || "application/x-subrip".equals(str) || "application/ttml+xml".equals(str) || "application/x-quicktime-tx3g".equals(str) || "application/x-mp4-vtt".equals(str) || "application/x-rawcc".equals(str) || "application/vobsub".equals(str) || "application/pgs".equals(str) || "application/dvbsubs".equals(str)) {
            return 3;
        }
        if ("application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str)) {
            return 4;
        }
        if ("application/x-camera-motion".equals(str)) {
            return 5;
        }
        return m6167g(str);
    }

    /* renamed from: g */
    public static int m6167g(String str) {
        int size = f16446a.size();
        for (int i = 0; i < size; i++) {
            C4647a aVar = f16446a.get(i);
            if (str.equals(aVar.f16447a)) {
                return aVar.f16449c;
            }
        }
        return -1;
    }

    /* renamed from: h */
    public static int m6166h(String str) {
        return m6168f(m6170d(str));
    }

    @Nullable
    /* renamed from: i */
    public static String m6165i(@Nullable String str) {
        if (str == null) {
            return null;
        }
        for (String str2 : C4643i0.m6220i(str)) {
            String d = m6170d(str2);
            if (d != null && m6162l(d)) {
                return d;
            }
        }
        return null;
    }

    /* renamed from: j */
    public static boolean m6164j(@Nullable String str) {
        return "audio".equals(m6169e(str));
    }

    /* renamed from: k */
    public static boolean m6163k(@Nullable String str) {
        return "text".equals(m6169e(str));
    }

    /* renamed from: l */
    public static boolean m6162l(@Nullable String str) {
        return "video".equals(m6169e(str));
    }
}
