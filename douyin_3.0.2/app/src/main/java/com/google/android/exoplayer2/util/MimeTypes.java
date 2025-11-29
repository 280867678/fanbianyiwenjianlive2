package com.google.android.exoplayer2.util;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.util.ArrayList;

/* renamed from: com.google.android.exoplayer2.util.n */
/* loaded from: classes.dex */
public final class MimeTypes {

    /* renamed from: A */
    public static final String f18389A = "audio/eac3";

    /* renamed from: B */
    public static final String f18390B = "audio/eac3-joc";

    /* renamed from: C */
    public static final String f18391C = "audio/true-hd";

    /* renamed from: D */
    public static final String f18392D = "audio/vnd.dts";

    /* renamed from: E */
    public static final String f18393E = "audio/vnd.dts.hd";

    /* renamed from: F */
    public static final String f18394F = "audio/vnd.dts.hd;profile=lbr";

    /* renamed from: G */
    public static final String f18395G = "audio/vorbis";

    /* renamed from: H */
    public static final String f18396H = "audio/opus";

    /* renamed from: I */
    public static final String f18397I = "audio/3gpp";

    /* renamed from: J */
    public static final String f18398J = "audio/amr-wb";

    /* renamed from: K */
    public static final String f18399K = "audio/flac";

    /* renamed from: L */
    public static final String f18400L = "audio/alac";

    /* renamed from: M */
    public static final String f18401M = "audio/gsm";

    /* renamed from: N */
    public static final String f18402N = "audio/x-unknown";

    /* renamed from: O */
    public static final String f18403O = "text/vtt";

    /* renamed from: P */
    public static final String f18404P = "text/x-ssa";

    /* renamed from: Q */
    public static final String f18405Q = "application/mp4";

    /* renamed from: R */
    public static final String f18406R = "application/webm";

    /* renamed from: S */
    public static final String f18407S = "application/dash+xml";

    /* renamed from: T */
    public static final String f18408T = "application/x-mpegURL";

    /* renamed from: U */
    public static final String f18409U = "application/vnd.ms-sstr+xml";

    /* renamed from: V */
    public static final String f18410V = "application/id3";

    /* renamed from: W */
    public static final String f18411W = "application/cea-608";

    /* renamed from: X */
    public static final String f18412X = "application/cea-708";

    /* renamed from: Y */
    public static final String f18413Y = "application/x-subrip";

    /* renamed from: Z */
    public static final String f18414Z = "application/ttml+xml";

    /* renamed from: a */
    public static final String f18415a = "video";

    /* renamed from: aa */
    public static final String f18416aa = "application/x-quicktime-tx3g";

    /* renamed from: ab */
    public static final String f18417ab = "application/x-mp4-vtt";

    /* renamed from: ac */
    public static final String f18418ac = "application/x-mp4-cea-608";

    /* renamed from: ad */
    public static final String f18419ad = "application/x-rawcc";

    /* renamed from: ae */
    public static final String f18420ae = "application/vobsub";

    /* renamed from: af */
    public static final String f18421af = "application/pgs";

    /* renamed from: ag */
    public static final String f18422ag = "application/x-scte35";

    /* renamed from: ah */
    public static final String f18423ah = "application/x-camera-motion";

    /* renamed from: ai */
    public static final String f18424ai = "application/x-emsg";

    /* renamed from: aj */
    public static final String f18425aj = "application/dvbsubs";

    /* renamed from: ak */
    public static final String f18426ak = "application/x-exif";

    /* renamed from: al */
    private static final ArrayList<C2497a> f18427al = new ArrayList<>();

    /* renamed from: b */
    public static final String f18428b = "audio";

    /* renamed from: c */
    public static final String f18429c = "text";

    /* renamed from: d */
    public static final String f18430d = "application";

    /* renamed from: e */
    public static final String f18431e = "video/mp4";

    /* renamed from: f */
    public static final String f18432f = "video/webm";

    /* renamed from: g */
    public static final String f18433g = "video/3gpp";

    /* renamed from: h */
    public static final String f18434h = "video/avc";

    /* renamed from: i */
    public static final String f18435i = "video/hevc";

    /* renamed from: j */
    public static final String f18436j = "video/x-vnd.on2.vp8";

    /* renamed from: k */
    public static final String f18437k = "video/x-vnd.on2.vp9";

    /* renamed from: l */
    public static final String f18438l = "video/mp4v-es";

    /* renamed from: m */
    public static final String f18439m = "video/mpeg";

    /* renamed from: n */
    public static final String f18440n = "video/mpeg2";

    /* renamed from: o */
    public static final String f18441o = "video/wvc1";

    /* renamed from: p */
    public static final String f18442p = "video/x-unknown";

    /* renamed from: q */
    public static final String f18443q = "audio/mp4";

    /* renamed from: r */
    public static final String f18444r = "audio/mp4a-latm";

    /* renamed from: s */
    public static final String f18445s = "audio/webm";

    /* renamed from: t */
    public static final String f18446t = "audio/mpeg";

    /* renamed from: u */
    public static final String f18447u = "audio/mpeg-L1";

    /* renamed from: v */
    public static final String f18448v = "audio/mpeg-L2";

    /* renamed from: w */
    public static final String f18449w = "audio/raw";

    /* renamed from: x */
    public static final String f18450x = "audio/g711-alaw";

    /* renamed from: y */
    public static final String f18451y = "audio/g711-mlaw";

    /* renamed from: z */
    public static final String f18452z = "audio/ac3";

    @Nullable
    /* renamed from: a */
    public static String m20249a(int i) {
        if (i == 35) {
            return f18435i;
        }
        if (i == 64) {
            return f18444r;
        }
        if (i == 163) {
            return f18441o;
        }
        if (i == 177) {
            return f18437k;
        }
        switch (i) {
            case 32:
                return f18438l;
            case 33:
                return f18434h;
            default:
                switch (i) {
                    case 96:
                    case 97:
                    case 98:
                    case 99:
                    case 100:
                    case 101:
                        return f18440n;
                    case 102:
                    case 103:
                    case 104:
                        return f18444r;
                    case 105:
                    case 107:
                        return f18446t;
                    case 106:
                        return f18439m;
                    default:
                        switch (i) {
                            case 165:
                                return f18452z;
                            case 166:
                                return f18389A;
                            default:
                                switch (i) {
                                    case 169:
                                    case 172:
                                        return f18392D;
                                    case 170:
                                    case 171:
                                        return f18393E;
                                    case 173:
                                        return f18396H;
                                    default:
                                        return null;
                                }
                        }
                }
        }
    }

    /* renamed from: a */
    public static void m20247a(String str, String str2, int i) {
        C2497a aVar = new C2497a(str, str2, i);
        int size = f18427al.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                break;
            } else if (str.equals(f18427al.get(i2).f18453a)) {
                f18427al.remove(i2);
                break;
            } else {
                i2++;
            }
        }
        f18427al.add(aVar);
    }

    /* renamed from: a */
    public static boolean m20248a(String str) {
        return "audio".equals(m20237k(str));
    }

    /* renamed from: b */
    public static boolean m20246b(String str) {
        return "video".equals(m20237k(str));
    }

    /* renamed from: c */
    public static boolean m20245c(String str) {
        return f18429c.equals(m20237k(str));
    }

    /* renamed from: d */
    public static boolean m20244d(String str) {
        return f18430d.equals(m20237k(str));
    }

    @Nullable
    /* renamed from: e */
    public static String m20243e(@Nullable String str) {
        if (str == null) {
            return null;
        }
        for (String str2 : C2493ab.m20367a(str, ",")) {
            String g = m20241g(str2);
            if (g != null && m20246b(g)) {
                return g;
            }
        }
        return null;
    }

    @Nullable
    /* renamed from: f */
    public static String m20242f(@Nullable String str) {
        if (str == null) {
            return null;
        }
        for (String str2 : C2493ab.m20367a(str, ",")) {
            String g = m20241g(str2);
            if (g != null && m20248a(g)) {
                return g;
            }
        }
        return null;
    }

    @Nullable
    /* renamed from: g */
    public static String m20241g(@Nullable String str) {
        String str2 = null;
        if (str == null) {
            return null;
        }
        String trim = str.trim();
        if (trim.startsWith("avc1") || trim.startsWith("avc3")) {
            return f18434h;
        }
        if (trim.startsWith("hev1") || trim.startsWith("hvc1")) {
            return f18435i;
        }
        if (trim.startsWith("vp9") || trim.startsWith("vp09")) {
            return f18437k;
        }
        if (trim.startsWith("vp8") || trim.startsWith("vp08")) {
            return f18436j;
        }
        if (!trim.startsWith("mp4a")) {
            return (trim.startsWith("ac-3") || trim.startsWith("dac3")) ? f18452z : (trim.startsWith("ec-3") || trim.startsWith("dec3")) ? f18389A : trim.startsWith("ec+3") ? f18390B : (trim.startsWith("dtsc") || trim.startsWith("dtse")) ? f18392D : (trim.startsWith("dtsh") || trim.startsWith("dtsl")) ? f18393E : trim.startsWith("opus") ? f18396H : trim.startsWith("vorbis") ? f18395G : m20236l(trim);
        }
        if (trim.startsWith("mp4a.")) {
            String substring = trim.substring(5);
            if (substring.length() >= 2) {
                try {
                    str2 = m20249a(Integer.parseInt(C2493ab.m20327e(substring.substring(0, 2)), 16));
                } catch (NumberFormatException unused) {
                }
            }
        }
        return str2 == null ? f18444r : str2;
    }

    /* renamed from: h */
    public static int m20240h(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (m20248a(str)) {
            return 1;
        }
        if (m20246b(str)) {
            return 2;
        }
        if (m20245c(str) || f18411W.equals(str) || f18412X.equals(str) || f18418ac.equals(str) || f18413Y.equals(str) || f18414Z.equals(str) || f18416aa.equals(str) || f18417ab.equals(str) || f18419ad.equals(str) || f18420ae.equals(str) || f18421af.equals(str) || f18425aj.equals(str)) {
            return 3;
        }
        if (f18410V.equals(str) || f18424ai.equals(str) || f18422ag.equals(str) || f18423ah.equals(str)) {
            return 4;
        }
        return m20235m(str);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: i */
    public static int m20239i(String str) {
        char c;
        switch (str.hashCode()) {
            case -2123537834:
                if (str.equals(f18390B)) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case -1095064472:
                if (str.equals(f18392D)) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 187078296:
                if (str.equals(f18452z)) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 1504578661:
                if (str.equals(f18389A)) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 1505942594:
                if (str.equals(f18393E)) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 1556697186:
                if (str.equals(f18391C)) {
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
                return 5;
            case 1:
            case 2:
                return 6;
            case 3:
                return 7;
            case 4:
                return 8;
            case 5:
                return 14;
            default:
                return 0;
        }
    }

    /* renamed from: j */
    public static int m20238j(String str) {
        return m20240h(m20241g(str));
    }

    @Nullable
    /* renamed from: k */
    private static String m20237k(@Nullable String str) {
        if (str == null) {
            return null;
        }
        int indexOf = str.indexOf(47);
        if (indexOf != -1) {
            return str.substring(0, indexOf);
        }
        throw new IllegalArgumentException("Invalid mime type: " + str);
    }

    @Nullable
    /* renamed from: l */
    private static String m20236l(String str) {
        int size = f18427al.size();
        for (int i = 0; i < size; i++) {
            C2497a aVar = f18427al.get(i);
            if (str.startsWith(aVar.f18454b)) {
                return aVar.f18453a;
            }
        }
        return null;
    }

    /* renamed from: m */
    private static int m20235m(String str) {
        int size = f18427al.size();
        for (int i = 0; i < size; i++) {
            C2497a aVar = f18427al.get(i);
            if (str.equals(aVar.f18453a)) {
                return aVar.f18455c;
            }
        }
        return -1;
    }

    private MimeTypes() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: MimeTypes.java */
    /* renamed from: com.google.android.exoplayer2.util.n$a */
    /* loaded from: classes.dex */
    public static final class C2497a {

        /* renamed from: a */
        public final String f18453a;

        /* renamed from: b */
        public final String f18454b;

        /* renamed from: c */
        public final int f18455c;

        public C2497a(String str, String str2, int i) {
            this.f18453a = str;
            this.f18454b = str2;
            this.f18455c = i;
        }
    }
}
