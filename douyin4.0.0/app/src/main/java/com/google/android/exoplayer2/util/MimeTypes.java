package com.google.android.exoplayer2.util;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.util.ArrayList;

/* renamed from: com.google.android.exoplayer2.util.n */
/* loaded from: classes.dex */
public final class MimeTypes {

    /* renamed from: A */
    public static final String f20415A = "audio/eac3";

    /* renamed from: B */
    public static final String f20416B = "audio/eac3-joc";

    /* renamed from: C */
    public static final String f20417C = "audio/true-hd";

    /* renamed from: D */
    public static final String f20418D = "audio/vnd.dts";

    /* renamed from: E */
    public static final String f20419E = "audio/vnd.dts.hd";

    /* renamed from: F */
    public static final String f20420F = "audio/vnd.dts.hd;profile=lbr";

    /* renamed from: G */
    public static final String f20421G = "audio/vorbis";

    /* renamed from: H */
    public static final String f20422H = "audio/opus";

    /* renamed from: I */
    public static final String f20423I = "audio/3gpp";

    /* renamed from: J */
    public static final String f20424J = "audio/amr-wb";

    /* renamed from: K */
    public static final String f20425K = "audio/flac";

    /* renamed from: L */
    public static final String f20426L = "audio/alac";

    /* renamed from: M */
    public static final String f20427M = "audio/gsm";

    /* renamed from: N */
    public static final String f20428N = "audio/x-unknown";

    /* renamed from: O */
    public static final String f20429O = "text/vtt";

    /* renamed from: P */
    public static final String f20430P = "text/x-ssa";

    /* renamed from: Q */
    public static final String f20431Q = "application/mp4";

    /* renamed from: R */
    public static final String f20432R = "application/webm";

    /* renamed from: S */
    public static final String f20433S = "application/dash+xml";

    /* renamed from: T */
    public static final String f20434T = "application/x-mpegURL";

    /* renamed from: U */
    public static final String f20435U = "application/vnd.ms-sstr+xml";

    /* renamed from: V */
    public static final String f20436V = "application/id3";

    /* renamed from: W */
    public static final String f20437W = "application/cea-608";

    /* renamed from: X */
    public static final String f20438X = "application/cea-708";

    /* renamed from: Y */
    public static final String f20439Y = "application/x-subrip";

    /* renamed from: Z */
    public static final String f20440Z = "application/ttml+xml";

    /* renamed from: a */
    public static final String f20441a = "video";

    /* renamed from: aa */
    public static final String f20442aa = "application/x-quicktime-tx3g";

    /* renamed from: ab */
    public static final String f20443ab = "application/x-mp4-vtt";

    /* renamed from: ac */
    public static final String f20444ac = "application/x-mp4-cea-608";

    /* renamed from: ad */
    public static final String f20445ad = "application/x-rawcc";

    /* renamed from: ae */
    public static final String f20446ae = "application/vobsub";

    /* renamed from: af */
    public static final String f20447af = "application/pgs";

    /* renamed from: ag */
    public static final String f20448ag = "application/x-scte35";

    /* renamed from: ah */
    public static final String f20449ah = "application/x-camera-motion";

    /* renamed from: ai */
    public static final String f20450ai = "application/x-emsg";

    /* renamed from: aj */
    public static final String f20451aj = "application/dvbsubs";

    /* renamed from: ak */
    public static final String f20452ak = "application/x-exif";

    /* renamed from: al */
    private static final ArrayList<C2859a> f20453al = new ArrayList<>();

    /* renamed from: b */
    public static final String f20454b = "audio";

    /* renamed from: c */
    public static final String f20455c = "text";

    /* renamed from: d */
    public static final String f20456d = "application";

    /* renamed from: e */
    public static final String f20457e = "video/mp4";

    /* renamed from: f */
    public static final String f20458f = "video/webm";

    /* renamed from: g */
    public static final String f20459g = "video/3gpp";

    /* renamed from: h */
    public static final String f20460h = "video/avc";

    /* renamed from: i */
    public static final String f20461i = "video/hevc";

    /* renamed from: j */
    public static final String f20462j = "video/x-vnd.on2.vp8";

    /* renamed from: k */
    public static final String f20463k = "video/x-vnd.on2.vp9";

    /* renamed from: l */
    public static final String f20464l = "video/mp4v-es";

    /* renamed from: m */
    public static final String f20465m = "video/mpeg";

    /* renamed from: n */
    public static final String f20466n = "video/mpeg2";

    /* renamed from: o */
    public static final String f20467o = "video/wvc1";

    /* renamed from: p */
    public static final String f20468p = "video/x-unknown";

    /* renamed from: q */
    public static final String f20469q = "audio/mp4";

    /* renamed from: r */
    public static final String f20470r = "audio/mp4a-latm";

    /* renamed from: s */
    public static final String f20471s = "audio/webm";

    /* renamed from: t */
    public static final String f20472t = "audio/mpeg";

    /* renamed from: u */
    public static final String f20473u = "audio/mpeg-L1";

    /* renamed from: v */
    public static final String f20474v = "audio/mpeg-L2";

    /* renamed from: w */
    public static final String f20475w = "audio/raw";

    /* renamed from: x */
    public static final String f20476x = "audio/g711-alaw";

    /* renamed from: y */
    public static final String f20477y = "audio/g711-mlaw";

    /* renamed from: z */
    public static final String f20478z = "audio/ac3";

    @Nullable
    /* renamed from: a */
    public static String m22834a(int i) {
        if (i == 35) {
            return f20461i;
        }
        if (i == 64) {
            return f20470r;
        }
        if (i == 163) {
            return f20467o;
        }
        if (i == 177) {
            return f20463k;
        }
        switch (i) {
            case 32:
                return f20464l;
            case 33:
                return f20460h;
            default:
                switch (i) {
                    case 96:
                    case 97:
                    case 98:
                    case 99:
                    case 100:
                    case 101:
                        return f20466n;
                    case 102:
                    case 103:
                    case 104:
                        return f20470r;
                    case 105:
                    case 107:
                        return f20472t;
                    case 106:
                        return f20465m;
                    default:
                        switch (i) {
                            case 165:
                                return f20478z;
                            case 166:
                                return f20415A;
                            default:
                                switch (i) {
                                    case 169:
                                    case 172:
                                        return f20418D;
                                    case 170:
                                    case 171:
                                        return f20419E;
                                    case 173:
                                        return f20422H;
                                    default:
                                        return null;
                                }
                        }
                }
        }
    }

    /* renamed from: a */
    public static void m22832a(String str, String str2, int i) {
        C2859a aVar = new C2859a(str, str2, i);
        int size = f20453al.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                break;
            } else if (str.equals(f20453al.get(i2).f20479a)) {
                f20453al.remove(i2);
                break;
            } else {
                i2++;
            }
        }
        f20453al.add(aVar);
    }

    /* renamed from: a */
    public static boolean m22833a(String str) {
        return "audio".equals(m22822k(str));
    }

    /* renamed from: b */
    public static boolean m22831b(String str) {
        return "video".equals(m22822k(str));
    }

    /* renamed from: c */
    public static boolean m22830c(String str) {
        return "text".equals(m22822k(str));
    }

    /* renamed from: d */
    public static boolean m22829d(String str) {
        return f20456d.equals(m22822k(str));
    }

    @Nullable
    /* renamed from: e */
    public static String m22828e(@Nullable String str) {
        if (str == null) {
            return null;
        }
        for (String str2 : C2855ab.m22952a(str, ",")) {
            String g = m22826g(str2);
            if (g != null && m22831b(g)) {
                return g;
            }
        }
        return null;
    }

    @Nullable
    /* renamed from: f */
    public static String m22827f(@Nullable String str) {
        if (str == null) {
            return null;
        }
        for (String str2 : C2855ab.m22952a(str, ",")) {
            String g = m22826g(str2);
            if (g != null && m22833a(g)) {
                return g;
            }
        }
        return null;
    }

    @Nullable
    /* renamed from: g */
    public static String m22826g(@Nullable String str) {
        String str2 = null;
        if (str == null) {
            return null;
        }
        String trim = str.trim();
        if (trim.startsWith("avc1") || trim.startsWith("avc3")) {
            return f20460h;
        }
        if (trim.startsWith("hev1") || trim.startsWith("hvc1")) {
            return f20461i;
        }
        if (trim.startsWith("vp9") || trim.startsWith("vp09")) {
            return f20463k;
        }
        if (trim.startsWith("vp8") || trim.startsWith("vp08")) {
            return f20462j;
        }
        if (!trim.startsWith("mp4a")) {
            return (trim.startsWith("ac-3") || trim.startsWith("dac3")) ? f20478z : (trim.startsWith("ec-3") || trim.startsWith("dec3")) ? f20415A : trim.startsWith("ec+3") ? f20416B : (trim.startsWith("dtsc") || trim.startsWith("dtse")) ? f20418D : (trim.startsWith("dtsh") || trim.startsWith("dtsl")) ? f20419E : trim.startsWith("opus") ? f20422H : trim.startsWith("vorbis") ? f20421G : m22821l(trim);
        }
        if (trim.startsWith("mp4a.")) {
            String substring = trim.substring(5);
            if (substring.length() >= 2) {
                try {
                    str2 = m22834a(Integer.parseInt(C2855ab.m22912e(substring.substring(0, 2)), 16));
                } catch (NumberFormatException unused) {
                }
            }
        }
        return str2 == null ? f20470r : str2;
    }

    /* renamed from: h */
    public static int m22825h(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (m22833a(str)) {
            return 1;
        }
        if (m22831b(str)) {
            return 2;
        }
        if (m22830c(str) || f20437W.equals(str) || f20438X.equals(str) || f20444ac.equals(str) || f20439Y.equals(str) || f20440Z.equals(str) || f20442aa.equals(str) || f20443ab.equals(str) || f20445ad.equals(str) || f20446ae.equals(str) || f20447af.equals(str) || f20451aj.equals(str)) {
            return 3;
        }
        if (f20436V.equals(str) || f20450ai.equals(str) || f20448ag.equals(str) || f20449ah.equals(str)) {
            return 4;
        }
        return m22820m(str);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: i */
    public static int m22824i(String str) {
        char c;
        switch (str.hashCode()) {
            case -2123537834:
                if (str.equals(f20416B)) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case -1095064472:
                if (str.equals(f20418D)) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 187078296:
                if (str.equals(f20478z)) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 1504578661:
                if (str.equals(f20415A)) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 1505942594:
                if (str.equals(f20419E)) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 1556697186:
                if (str.equals(f20417C)) {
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
    public static int m22823j(String str) {
        return m22825h(m22826g(str));
    }

    @Nullable
    /* renamed from: k */
    private static String m22822k(@Nullable String str) {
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
    private static String m22821l(String str) {
        int size = f20453al.size();
        for (int i = 0; i < size; i++) {
            C2859a aVar = f20453al.get(i);
            if (str.startsWith(aVar.f20480b)) {
                return aVar.f20479a;
            }
        }
        return null;
    }

    /* renamed from: m */
    private static int m22820m(String str) {
        int size = f20453al.size();
        for (int i = 0; i < size; i++) {
            C2859a aVar = f20453al.get(i);
            if (str.equals(aVar.f20479a)) {
                return aVar.f20481c;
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
    public static final class C2859a {

        /* renamed from: a */
        public final String f20479a;

        /* renamed from: b */
        public final String f20480b;

        /* renamed from: c */
        public final int f20481c;

        public C2859a(String str, String str2, int i) {
            this.f20479a = str;
            this.f20480b = str2;
            this.f20481c = i;
        }
    }
}
