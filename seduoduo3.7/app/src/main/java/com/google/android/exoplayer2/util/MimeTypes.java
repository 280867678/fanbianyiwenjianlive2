package com.google.android.exoplayer2.util;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.audio.AacUtil;
import com.google.common.base.Ascii;
import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class MimeTypes {

    /* renamed from: a */
    public static final ArrayList<CustomMimeType> f19488a = new ArrayList<>();

    /* renamed from: b */
    public static final Pattern f19489b = Pattern.compile("^mp4a\\.([a-zA-Z0-9]{2})(?:\\.([0-9]{1,2}))?$");

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class CustomMimeType {

        /* renamed from: a */
        public final String f19490a;

        /* renamed from: b */
        public final String f19491b;

        /* renamed from: c */
        public final int f19492c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting
    /* loaded from: classes.dex */
    public static final class Mp4aObjectType {

        /* renamed from: a */
        public final int f19493a;

        /* renamed from: b */
        public final int f19494b;

        public Mp4aObjectType(int i, int i2) {
            this.f19493a = i;
            this.f19494b = i2;
        }
    }

    @Nullable
    /* renamed from: a */
    public static String m25582a(int i) {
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
                    case TbsListener.ErrorCode.STARTDOWNLOAD_10 /* 169 */:
                    case TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_2 /* 172 */:
                        return "audio/vnd.dts";
                    case TbsListener.ErrorCode.NEEDDOWNLOAD_TRUE /* 170 */:
                    case TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_1 /* 171 */:
                        return "audio/vnd.dts.hd";
                    case TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_3 /* 173 */:
                        return "audio/opus";
                    case TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_4 /* 174 */:
                        return "audio/ac4";
                    default:
                        return null;
                }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    public static boolean m25580a(@Nullable String str, @Nullable String str2) {
        char c;
        Mp4aObjectType d;
        int a;
        if (str == null) {
            return false;
        }
        switch (str.hashCode()) {
            case -2123537834:
                if (str.equals("audio/eac3-joc")) {
                    c = '\t';
                    break;
                }
                c = 65535;
                break;
            case -432837260:
                if (str.equals("audio/mpeg-L1")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case -432837259:
                if (str.equals("audio/mpeg-L2")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case -53558318:
                if (str.equals("audio/mp4a-latm")) {
                    c = '\n';
                    break;
                }
                c = 65535;
                break;
            case 187078296:
                if (str.equals("audio/ac3")) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case 187094639:
                if (str.equals("audio/raw")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 1504578661:
                if (str.equals("audio/eac3")) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case 1504619009:
                if (str.equals("audio/flac")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case 1504831518:
                if (str.equals("audio/mpeg")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 1903231877:
                if (str.equals("audio/g711-alaw")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 1903589369:
                if (str.equals("audio/g711-mlaw")) {
                    c = 5;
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
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case '\b':
            case '\t':
                return true;
            case '\n':
                return (str2 == null || (d = m25575d(str2)) == null || (a = AacUtil.m29912a(d.f19494b)) == 0 || a == 16) ? false : true;
            default:
                return false;
        }
    }

    /* renamed from: b */
    public static boolean m25578b(@Nullable String str, String str2) {
        return m25576c(str, str2) != null;
    }

    @Nullable
    /* renamed from: c */
    public static String m25576c(@Nullable String str, @Nullable String str2) {
        if (str == null || str2 == null) {
            return null;
        }
        String[] j = Util.m25263j(str);
        StringBuilder sb = new StringBuilder();
        for (String str3 : j) {
            if (str2.equals(m25577c(str3))) {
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

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: d */
    public static int m25574d(String str, @Nullable String str2) {
        char c;
        Mp4aObjectType d;
        switch (str.hashCode()) {
            case -2123537834:
                if (str.equals("audio/eac3-joc")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case -1095064472:
                if (str.equals("audio/vnd.dts")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case -53558318:
                if (str.equals("audio/mp4a-latm")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 187078296:
                if (str.equals("audio/ac3")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 187078297:
                if (str.equals("audio/ac4")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case 1504578661:
                if (str.equals("audio/eac3")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 1504831518:
                if (str.equals("audio/mpeg")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 1505942594:
                if (str.equals("audio/vnd.dts.hd")) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case 1556697186:
                if (str.equals("audio/true-hd")) {
                    c = '\b';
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
                return 9;
            case 1:
                if (str2 == null || (d = m25575d(str2)) == null) {
                    return 0;
                }
                return AacUtil.m29912a(d.f19494b);
            case 2:
                return 5;
            case 3:
                return 6;
            case 4:
                return 18;
            case 5:
                return 17;
            case 6:
                return 7;
            case 7:
                return 8;
            case '\b':
                return 14;
            default:
                return 0;
        }
    }

    @Nullable
    /* renamed from: e */
    public static String m25573e(@Nullable String str) {
        if (str == null) {
            return null;
        }
        for (String str2 : Util.m25263j(str)) {
            String c = m25577c(str2);
            if (c != null && m25565m(c)) {
                return c;
            }
        }
        return null;
    }

    @Nullable
    /* renamed from: f */
    public static String m25572f(@Nullable String str) {
        int indexOf;
        if (str == null || (indexOf = str.indexOf(47)) == -1) {
            return null;
        }
        return str.substring(0, indexOf);
    }

    /* renamed from: g */
    public static int m25571g(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (m25567k(str)) {
            return 1;
        }
        if (m25564n(str)) {
            return 2;
        }
        if (m25565m(str)) {
            return 3;
        }
        if ("application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str)) {
            return 5;
        }
        if ("application/x-camera-motion".equals(str)) {
            return 6;
        }
        return m25570h(str);
    }

    /* renamed from: h */
    public static int m25570h(String str) {
        int size = f19488a.size();
        for (int i = 0; i < size; i++) {
            CustomMimeType customMimeType = f19488a.get(i);
            if (str.equals(customMimeType.f19490a)) {
                return customMimeType.f19492c;
            }
        }
        return -1;
    }

    /* renamed from: i */
    public static int m25569i(String str) {
        return m25571g(m25577c(str));
    }

    @Nullable
    /* renamed from: j */
    public static String m25568j(@Nullable String str) {
        if (str == null) {
            return null;
        }
        for (String str2 : Util.m25263j(str)) {
            String c = m25577c(str2);
            if (c != null && m25564n(c)) {
                return c;
            }
        }
        return null;
    }

    /* renamed from: k */
    public static boolean m25567k(@Nullable String str) {
        return "audio".equals(m25572f(str));
    }

    /* renamed from: l */
    public static boolean m25566l(@Nullable String str) {
        if (str == null) {
            return false;
        }
        return str.startsWith("video/webm") || str.startsWith("audio/webm") || str.startsWith("application/webm") || str.startsWith("video/x-matroska") || str.startsWith("audio/x-matroska") || str.startsWith("application/x-matroska");
    }

    /* renamed from: m */
    public static boolean m25565m(@Nullable String str) {
        return "text".equals(m25572f(str)) || "application/cea-608".equals(str) || "application/cea-708".equals(str) || "application/x-mp4-cea-608".equals(str) || "application/x-subrip".equals(str) || "application/ttml+xml".equals(str) || "application/x-quicktime-tx3g".equals(str) || "application/x-mp4-vtt".equals(str) || "application/x-rawcc".equals(str) || "application/vobsub".equals(str) || "application/pgs".equals(str) || "application/dvbsubs".equals(str);
    }

    /* renamed from: n */
    public static boolean m25564n(@Nullable String str) {
        return "video".equals(m25572f(str));
    }

    /* renamed from: o */
    public static String m25563o(String str) {
        char c;
        int hashCode = str.hashCode();
        if (hashCode == -1007807498) {
            if (str.equals("audio/x-flac")) {
                c = 0;
            }
            c = 65535;
        } else if (hashCode != -586683234) {
            if (hashCode == 187090231 && str.equals("audio/mp3")) {
                c = 1;
            }
            c = 65535;
        } else {
            if (str.equals("audio/x-wav")) {
                c = 2;
            }
            c = 65535;
        }
        return c != 0 ? c != 1 ? c != 2 ? str : "audio/wav" : "audio/mpeg" : "audio/flac";
    }

    @Nullable
    /* renamed from: b */
    public static String m25579b(String str) {
        int size = f19488a.size();
        for (int i = 0; i < size; i++) {
            CustomMimeType customMimeType = f19488a.get(i);
            if (str.startsWith(customMimeType.f19491b)) {
                return customMimeType.f19490a;
            }
        }
        return null;
    }

    @Nullable
    /* renamed from: a */
    public static String m25581a(@Nullable String str) {
        if (str == null) {
            return null;
        }
        for (String str2 : Util.m25263j(str)) {
            String c = m25577c(str2);
            if (c != null && m25567k(c)) {
                return c;
            }
        }
        return null;
    }

    @Nullable
    @VisibleForTesting
    /* renamed from: d */
    public static Mp4aObjectType m25575d(String str) {
        Matcher matcher = f19489b.matcher(str);
        if (!matcher.matches()) {
            return null;
        }
        String group = matcher.group(1);
        Assertions.m25717a(group);
        String str2 = group;
        String group2 = matcher.group(2);
        int i = 0;
        try {
            int parseInt = Integer.parseInt(str2, 16);
            if (group2 != null) {
                i = Integer.parseInt(group2);
            }
            return new Mp4aObjectType(parseInt, i);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    @Nullable
    /* renamed from: c */
    public static String m25577c(@Nullable String str) {
        Mp4aObjectType d;
        String str2 = null;
        if (str == null) {
            return null;
        }
        String a = Ascii.m19140a(str.trim());
        if (a.startsWith("avc1") || a.startsWith("avc3")) {
            return "video/avc";
        }
        if (a.startsWith("hev1") || a.startsWith("hvc1")) {
            return "video/hevc";
        }
        if (a.startsWith("dvav") || a.startsWith("dva1") || a.startsWith("dvhe") || a.startsWith("dvh1")) {
            return "video/dolby-vision";
        }
        if (a.startsWith("av01")) {
            return "video/av01";
        }
        if (a.startsWith("vp9") || a.startsWith("vp09")) {
            return "video/x-vnd.on2.vp9";
        }
        if (a.startsWith("vp8") || a.startsWith("vp08")) {
            return "video/x-vnd.on2.vp8";
        }
        if (!a.startsWith("mp4a")) {
            return a.startsWith("mha1") ? "audio/mha1" : a.startsWith("mhm1") ? "audio/mhm1" : (a.startsWith("ac-3") || a.startsWith("dac3")) ? "audio/ac3" : (a.startsWith("ec-3") || a.startsWith("dec3")) ? "audio/eac3" : a.startsWith("ec+3") ? "audio/eac3-joc" : (a.startsWith("ac-4") || a.startsWith("dac4")) ? "audio/ac4" : (a.startsWith("dtsc") || a.startsWith("dtse")) ? "audio/vnd.dts" : (a.startsWith("dtsh") || a.startsWith("dtsl")) ? "audio/vnd.dts.hd" : a.startsWith("opus") ? "audio/opus" : a.startsWith("vorbis") ? "audio/vorbis" : a.startsWith("flac") ? "audio/flac" : a.startsWith("stpp") ? "application/ttml+xml" : a.startsWith("wvtt") ? "text/vtt" : a.contains("cea708") ? "application/cea-708" : (a.contains("eia608") || a.contains("cea608")) ? "application/cea-608" : m25579b(a);
        }
        if (a.startsWith("mp4a.") && (d = m25575d(a)) != null) {
            str2 = m25582a(d.f19493a);
        }
        return str2 == null ? "audio/mp4a-latm" : str2;
    }
}
