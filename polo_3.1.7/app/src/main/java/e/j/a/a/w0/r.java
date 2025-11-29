package e.j.a.a.w0;

import android.support.annotation.Nullable;
import android.text.TextUtils;
import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayList;

/* compiled from: MimeTypes.java */
/* loaded from: classes.dex */
public final class r {

    /* renamed from: a  reason: collision with root package name */
    public static final ArrayList<a> f10882a = new ArrayList<>();

    /* compiled from: MimeTypes.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final String f10883a;

        /* renamed from: b  reason: collision with root package name */
        public final String f10884b;

        /* renamed from: c  reason: collision with root package name */
        public final int f10885c;
    }

    @Nullable
    public static String a(int i2) {
        if (i2 == 32) {
            return "video/mp4v-es";
        }
        if (i2 == 33) {
            return "video/avc";
        }
        if (i2 == 35) {
            return "video/hevc";
        }
        if (i2 == 64) {
            return "audio/mp4a-latm";
        }
        if (i2 == 163) {
            return "video/wvc1";
        }
        if (i2 == 177) {
            return "video/x-vnd.on2.vp9";
        }
        if (i2 == 165) {
            return "audio/ac3";
        }
        if (i2 == 166) {
            return "audio/eac3";
        }
        switch (i2) {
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
                switch (i2) {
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
    public static String a(@Nullable String str) {
        if (str == null) {
            return null;
        }
        for (String str2 : i0.i(str)) {
            String d2 = d(str2);
            if (d2 != null && j(d2)) {
                return d2;
            }
        }
        return null;
    }

    @Nullable
    public static String b(String str) {
        int size = f10882a.size();
        for (int i2 = 0; i2 < size; i2++) {
            a aVar = f10882a.get(i2);
            if (str.startsWith(aVar.f10884b)) {
                return aVar.f10883a;
            }
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static int c(String str) {
        char c2;
        switch (str.hashCode()) {
            case -2123537834:
                if (str.equals("audio/eac3-joc")) {
                    c2 = 2;
                    break;
                }
                c2 = 65535;
                break;
            case -1095064472:
                if (str.equals("audio/vnd.dts")) {
                    c2 = 3;
                    break;
                }
                c2 = 65535;
                break;
            case 187078296:
                if (str.equals("audio/ac3")) {
                    c2 = 0;
                    break;
                }
                c2 = 65535;
                break;
            case 1504578661:
                if (str.equals("audio/eac3")) {
                    c2 = 1;
                    break;
                }
                c2 = 65535;
                break;
            case 1505942594:
                if (str.equals("audio/vnd.dts.hd")) {
                    c2 = 4;
                    break;
                }
                c2 = 65535;
                break;
            case 1556697186:
                if (str.equals("audio/true-hd")) {
                    c2 = 5;
                    break;
                }
                c2 = 65535;
                break;
            default:
                c2 = 65535;
                break;
        }
        if (c2 == 0) {
            return 5;
        }
        if (c2 == 1 || c2 == 2) {
            return 6;
        }
        if (c2 == 3) {
            return 7;
        }
        if (c2 != 4) {
            return c2 != 5 ? 0 : 14;
        }
        return 8;
    }

    @Nullable
    public static String d(@Nullable String str) {
        String str2 = null;
        if (str == null) {
            return null;
        }
        String j = i0.j(str.trim());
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
            return (j.startsWith("ac-3") || j.startsWith("dac3")) ? "audio/ac3" : (j.startsWith("ec-3") || j.startsWith("dec3")) ? "audio/eac3" : j.startsWith("ec+3") ? "audio/eac3-joc" : (j.startsWith("dtsc") || j.startsWith("dtse")) ? "audio/vnd.dts" : (j.startsWith("dtsh") || j.startsWith("dtsl")) ? "audio/vnd.dts.hd" : j.startsWith("opus") ? "audio/opus" : j.startsWith("vorbis") ? "audio/vorbis" : j.startsWith("flac") ? "audio/flac" : b(j);
        }
        if (j.startsWith("mp4a.")) {
            String substring = j.substring(5);
            if (substring.length() >= 2) {
                try {
                    str2 = a(Integer.parseInt(i0.k(substring.substring(0, 2)), 16));
                } catch (NumberFormatException unused) {
                }
            }
        }
        return str2 == null ? "audio/mp4a-latm" : str2;
    }

    @Nullable
    public static String e(@Nullable String str) {
        if (str == null) {
            return null;
        }
        int indexOf = str.indexOf(47);
        if (indexOf != -1) {
            return str.substring(0, indexOf);
        }
        throw new IllegalArgumentException("Invalid mime type: " + str);
    }

    public static int f(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (j(str)) {
            return 1;
        }
        if (l(str)) {
            return 2;
        }
        if (k(str) || "application/cea-608".equals(str) || "application/cea-708".equals(str) || "application/x-mp4-cea-608".equals(str) || "application/x-subrip".equals(str) || "application/ttml+xml".equals(str) || "application/x-quicktime-tx3g".equals(str) || "application/x-mp4-vtt".equals(str) || "application/x-rawcc".equals(str) || "application/vobsub".equals(str) || "application/pgs".equals(str) || "application/dvbsubs".equals(str)) {
            return 3;
        }
        if ("application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str)) {
            return 4;
        }
        if ("application/x-camera-motion".equals(str)) {
            return 5;
        }
        return g(str);
    }

    public static int g(String str) {
        int size = f10882a.size();
        for (int i2 = 0; i2 < size; i2++) {
            a aVar = f10882a.get(i2);
            if (str.equals(aVar.f10883a)) {
                return aVar.f10885c;
            }
        }
        return -1;
    }

    public static int h(String str) {
        return f(d(str));
    }

    @Nullable
    public static String i(@Nullable String str) {
        if (str == null) {
            return null;
        }
        for (String str2 : i0.i(str)) {
            String d2 = d(str2);
            if (d2 != null && l(d2)) {
                return d2;
            }
        }
        return null;
    }

    public static boolean j(@Nullable String str) {
        return "audio".equals(e(str));
    }

    public static boolean k(@Nullable String str) {
        return "text".equals(e(str));
    }

    public static boolean l(@Nullable String str) {
        return "video".equals(e(str));
    }
}
