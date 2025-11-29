package com.google.android.exoplayer2.util;

import android.support.annotation.AbstractC0209ag;
import android.text.TextUtils;
import com.googlecode.mp4parser.p235b.C7316a;
import com.googlecode.mp4parser.p235b.C7378e;
import com.p117c.p118a.p119a.p124e.C3885c;
import com.p117c.p118a.p119a.p124e.C3893h;
import com.xiaomi.mipush.sdk.C16737c;
import java.util.ArrayList;

/* renamed from: com.google.android.exoplayer2.util.n */
/* loaded from: classes4.dex */
public final class C6828n {

    /* renamed from: A */
    public static final String f22534A = "audio/eac3";

    /* renamed from: B */
    public static final String f22535B = "audio/eac3-joc";

    /* renamed from: C */
    public static final String f22536C = "audio/true-hd";

    /* renamed from: D */
    public static final String f22537D = "audio/vnd.dts";

    /* renamed from: E */
    public static final String f22538E = "audio/vnd.dts.hd";

    /* renamed from: F */
    public static final String f22539F = "audio/vnd.dts.hd;profile=lbr";

    /* renamed from: G */
    public static final String f22540G = "audio/vorbis";

    /* renamed from: H */
    public static final String f22541H = "audio/opus";

    /* renamed from: I */
    public static final String f22542I = "audio/3gpp";

    /* renamed from: J */
    public static final String f22543J = "audio/amr-wb";

    /* renamed from: K */
    public static final String f22544K = "audio/flac";

    /* renamed from: L */
    public static final String f22545L = "audio/alac";

    /* renamed from: M */
    public static final String f22546M = "audio/gsm";

    /* renamed from: N */
    public static final String f22547N = "audio/x-unknown";

    /* renamed from: O */
    public static final String f22548O = "text/vtt";

    /* renamed from: P */
    public static final String f22549P = "text/x-ssa";

    /* renamed from: Q */
    public static final String f22550Q = "application/mp4";

    /* renamed from: R */
    public static final String f22551R = "application/webm";

    /* renamed from: S */
    public static final String f22552S = "application/dash+xml";

    /* renamed from: T */
    public static final String f22553T = "application/x-mpegURL";

    /* renamed from: U */
    public static final String f22554U = "application/vnd.ms-sstr+xml";

    /* renamed from: V */
    public static final String f22555V = "application/id3";

    /* renamed from: W */
    public static final String f22556W = "application/cea-608";

    /* renamed from: X */
    public static final String f22557X = "application/cea-708";

    /* renamed from: Y */
    public static final String f22558Y = "application/x-subrip";

    /* renamed from: Z */
    public static final String f22559Z = "application/ttml+xml";

    /* renamed from: a */
    public static final String f22560a = "video";

    /* renamed from: aa */
    public static final String f22561aa = "application/x-quicktime-tx3g";

    /* renamed from: ab */
    public static final String f22562ab = "application/x-mp4-vtt";

    /* renamed from: ac */
    public static final String f22563ac = "application/x-mp4-cea-608";

    /* renamed from: ad */
    public static final String f22564ad = "application/x-rawcc";

    /* renamed from: ae */
    public static final String f22565ae = "application/vobsub";

    /* renamed from: af */
    public static final String f22566af = "application/pgs";

    /* renamed from: ag */
    public static final String f22567ag = "application/x-scte35";

    /* renamed from: ah */
    public static final String f22568ah = "application/x-camera-motion";

    /* renamed from: ai */
    public static final String f22569ai = "application/x-emsg";

    /* renamed from: aj */
    public static final String f22570aj = "application/dvbsubs";

    /* renamed from: ak */
    public static final String f22571ak = "application/x-exif";

    /* renamed from: al */
    private static final ArrayList<C6829a> f22572al = new ArrayList<>();

    /* renamed from: b */
    public static final String f22573b = "audio";

    /* renamed from: c */
    public static final String f22574c = "text";

    /* renamed from: d */
    public static final String f22575d = "application";

    /* renamed from: e */
    public static final String f22576e = "video/mp4";

    /* renamed from: f */
    public static final String f22577f = "video/webm";

    /* renamed from: g */
    public static final String f22578g = "video/3gpp";

    /* renamed from: h */
    public static final String f22579h = "video/avc";

    /* renamed from: i */
    public static final String f22580i = "video/hevc";

    /* renamed from: j */
    public static final String f22581j = "video/x-vnd.on2.vp8";

    /* renamed from: k */
    public static final String f22582k = "video/x-vnd.on2.vp9";

    /* renamed from: l */
    public static final String f22583l = "video/mp4v-es";

    /* renamed from: m */
    public static final String f22584m = "video/mpeg";

    /* renamed from: n */
    public static final String f22585n = "video/mpeg2";

    /* renamed from: o */
    public static final String f22586o = "video/wvc1";

    /* renamed from: p */
    public static final String f22587p = "video/x-unknown";

    /* renamed from: q */
    public static final String f22588q = "audio/mp4";

    /* renamed from: r */
    public static final String f22589r = "audio/mp4a-latm";

    /* renamed from: s */
    public static final String f22590s = "audio/webm";

    /* renamed from: t */
    public static final String f22591t = "audio/mpeg";

    /* renamed from: u */
    public static final String f22592u = "audio/mpeg-L1";

    /* renamed from: v */
    public static final String f22593v = "audio/mpeg-L2";

    /* renamed from: w */
    public static final String f22594w = "audio/raw";

    /* renamed from: x */
    public static final String f22595x = "audio/g711-alaw";

    /* renamed from: y */
    public static final String f22596y = "audio/g711-mlaw";

    /* renamed from: z */
    public static final String f22597z = "audio/ac3";

    @AbstractC0209ag
    /* renamed from: a */
    public static String m47657a(int i) {
        if (i == 32) {
            return f22583l;
        }
        if (i == 33) {
            return "video/avc";
        }
        if (i == 35) {
            return f22580i;
        }
        if (i == 64) {
            return f22589r;
        }
        if (i == 163) {
            return f22586o;
        }
        if (i == 177) {
            return f22582k;
        }
        if (i == 165) {
            return f22597z;
        }
        if (i == 166) {
            return f22534A;
        }
        switch (i) {
            case 96:
            case 97:
            case 98:
            case 99:
            case 100:
            case 101:
                return f22585n;
            case 102:
            case 103:
            case 104:
                return f22589r;
            case 105:
            case 107:
                return "audio/mpeg";
            case 106:
                return "video/mpeg";
            default:
                switch (i) {
                    case 169:
                    case 172:
                        return f22537D;
                    case 170:
                    case 171:
                        return f22538E;
                    case 173:
                        return f22541H;
                    default:
                        return null;
                }
        }
    }

    /* renamed from: a */
    public static void m47655a(String str, String str2, int i) {
        C6829a aVar = new C6829a(str, str2, i);
        int size = f22572al.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                break;
            } else if (str.equals(f22572al.get(i2).f22598a)) {
                f22572al.remove(i2);
                break;
            } else {
                i2++;
            }
        }
        f22572al.add(aVar);
    }

    /* renamed from: a */
    public static boolean m47656a(String str) {
        return "audio".equals(m47645k(str));
    }

    /* renamed from: b */
    public static boolean m47654b(String str) {
        return "video".equals(m47645k(str));
    }

    /* renamed from: c */
    public static boolean m47653c(String str) {
        return "text".equals(m47645k(str));
    }

    /* renamed from: d */
    public static boolean m47652d(String str) {
        return f22575d.equals(m47645k(str));
    }

    @AbstractC0209ag
    /* renamed from: e */
    public static String m47651e(@AbstractC0209ag String str) {
        if (str == null) {
            return null;
        }
        for (String str2 : C6812ad.m47775a(str, C16737c.f52602r)) {
            String g = m47649g(str2);
            if (g != null && m47654b(g)) {
                return g;
            }
        }
        return null;
    }

    @AbstractC0209ag
    /* renamed from: f */
    public static String m47650f(@AbstractC0209ag String str) {
        if (str == null) {
            return null;
        }
        for (String str2 : C6812ad.m47775a(str, C16737c.f52602r)) {
            String g = m47649g(str2);
            if (g != null && m47656a(g)) {
                return g;
            }
        }
        return null;
    }

    @AbstractC0209ag
    /* renamed from: g */
    public static String m47649g(@AbstractC0209ag String str) {
        String str2 = null;
        if (str == null) {
            return null;
        }
        String trim = str.trim();
        if (trim.startsWith(C3893h.f11477d) || trim.startsWith(C3893h.f11478e)) {
            return "video/avc";
        }
        if (trim.startsWith(C3893h.f11481h) || trim.startsWith(C3893h.f11480g)) {
            return f22580i;
        }
        if (trim.startsWith("vp9") || trim.startsWith("vp09")) {
            return f22582k;
        }
        if (trim.startsWith("vp8") || trim.startsWith("vp08")) {
            return f22581j;
        }
        if (!trim.startsWith(C3885c.f11427d)) {
            return (trim.startsWith(C3885c.f11431h) || trim.startsWith(C7316a.f24387a)) ? f22597z : (trim.startsWith(C3885c.f11432i) || trim.startsWith(C7378e.f24520a)) ? f22534A : trim.startsWith("ec+3") ? f22535B : (trim.startsWith("dtsc") || trim.startsWith(C3885c.f11436m)) ? f22537D : (trim.startsWith(C3885c.f11435l) || trim.startsWith(C3885c.f11434k)) ? f22538E : trim.startsWith("opus") ? f22541H : trim.startsWith("vorbis") ? f22540G : m47644l(trim);
        }
        if (trim.startsWith("mp4a.")) {
            String substring = trim.substring(5);
            if (substring.length() >= 2) {
                try {
                    str2 = m47657a(Integer.parseInt(C6812ad.m47735e(substring.substring(0, 2)), 16));
                } catch (NumberFormatException unused) {
                }
            }
        }
        return str2 == null ? f22589r : str2;
    }

    /* renamed from: h */
    public static int m47648h(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (m47656a(str)) {
            return 1;
        }
        if (m47654b(str)) {
            return 2;
        }
        if (m47653c(str) || f22556W.equals(str) || f22557X.equals(str) || f22563ac.equals(str) || f22558Y.equals(str) || f22559Z.equals(str) || f22561aa.equals(str) || f22562ab.equals(str) || f22564ad.equals(str) || f22565ae.equals(str) || f22566af.equals(str) || f22570aj.equals(str)) {
            return 3;
        }
        if (f22555V.equals(str) || f22569ai.equals(str) || f22567ag.equals(str) || f22568ah.equals(str)) {
            return 4;
        }
        return m47643m(str);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: i */
    public static int m47647i(String str) {
        char c;
        switch (str.hashCode()) {
            case -2123537834:
                if (str.equals(f22535B)) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case -1095064472:
                if (str.equals(f22537D)) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 187078296:
                if (str.equals(f22597z)) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 1504578661:
                if (str.equals(f22534A)) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 1505942594:
                if (str.equals(f22538E)) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 1556697186:
                if (str.equals(f22536C)) {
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

    /* renamed from: j */
    public static int m47646j(String str) {
        return m47648h(m47649g(str));
    }

    @AbstractC0209ag
    /* renamed from: k */
    private static String m47645k(@AbstractC0209ag String str) {
        if (str == null) {
            return null;
        }
        int indexOf = str.indexOf(47);
        if (indexOf != -1) {
            return str.substring(0, indexOf);
        }
        throw new IllegalArgumentException("Invalid mime type: " + str);
    }

    @AbstractC0209ag
    /* renamed from: l */
    private static String m47644l(String str) {
        int size = f22572al.size();
        for (int i = 0; i < size; i++) {
            C6829a aVar = f22572al.get(i);
            if (str.startsWith(aVar.f22599b)) {
                return aVar.f22598a;
            }
        }
        return null;
    }

    /* renamed from: m */
    private static int m47643m(String str) {
        int size = f22572al.size();
        for (int i = 0; i < size; i++) {
            C6829a aVar = f22572al.get(i);
            if (str.equals(aVar.f22598a)) {
                return aVar.f22600c;
            }
        }
        return -1;
    }

    private C6828n() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.util.n$a */
    /* loaded from: classes4.dex */
    public static final class C6829a {

        /* renamed from: a */
        public final String f22598a;

        /* renamed from: b */
        public final String f22599b;

        /* renamed from: c */
        public final int f22600c;

        public C6829a(String str, String str2, int i) {
            this.f22598a = str;
            this.f22599b = str2;
            this.f22600c = i;
        }
    }
}
