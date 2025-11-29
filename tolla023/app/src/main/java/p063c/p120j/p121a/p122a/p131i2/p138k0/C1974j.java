package p063c.p120j.p121a.p122a.p131i2.p138k0;

import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p131i2.C2080u;
import p063c.p120j.p121a.p122a.p144k2.C2134a;
import p063c.p120j.p121a.p122a.p144k2.p149m.AbstractC2177i;
import p063c.p120j.p121a.p122a.p144k2.p149m.C2162b;
import p063c.p120j.p121a.p122a.p144k2.p149m.C2170f;
import p063c.p120j.p121a.p122a.p144k2.p149m.C2178j;
import p063c.p120j.p121a.p122a.p144k2.p149m.C2184m;
import p063c.p120j.p121a.p122a.p144k2.p150n.C2189b;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2509u;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.j.a.a.i2.k0.j */
/* loaded from: classes.dex */
public final class C1974j {

    /* renamed from: a */
    static final String[] f8456a = {"Blues", "Classic Rock", "Country", "Dance", "Disco", "Funk", "Grunge", "Hip-Hop", "Jazz", "Metal", "New Age", "Oldies", "Other", "Pop", "R&B", "Rap", "Reggae", "Rock", "Techno", "Industrial", "Alternative", "Ska", "Death Metal", "Pranks", "Soundtrack", "Euro-Techno", "Ambient", "Trip-Hop", "Vocal", "Jazz+Funk", "Fusion", "Trance", "Classical", "Instrumental", "Acid", "House", "Game", "Sound Clip", "Gospel", "Noise", "AlternRock", "Bass", "Soul", "Punk", "Space", "Meditative", "Instrumental Pop", "Instrumental Rock", "Ethnic", "Gothic", "Darkwave", "Techno-Industrial", "Electronic", "Pop-Folk", "Eurodance", "Dream", "Southern Rock", "Comedy", "Cult", "Gangsta", "Top 40", "Christian Rap", "Pop/Funk", "Jungle", "Native American", "Cabaret", "New Wave", "Psychadelic", "Rave", "Showtunes", "Trailer", "Lo-Fi", "Tribal", "Acid Punk", "Acid Jazz", "Polka", "Retro", "Musical", "Rock & Roll", "Hard Rock", "Folk", "Folk-Rock", "National Folk", "Swing", "Fast Fusion", "Bebob", "Latin", "Revival", "Celtic", "Bluegrass", "Avantgarde", "Gothic Rock", "Progressive Rock", "Psychedelic Rock", "Symphonic Rock", "Slow Rock", "Big Band", "Chorus", "Easy Listening", "Acoustic", "Humour", "Speech", "Chanson", "Opera", "Chamber Music", "Sonata", "Symphony", "Booty Bass", "Primus", "Porn Groove", "Satire", "Slow Jam", "Club", "Tango", "Samba", "Folklore", "Ballad", "Power Ballad", "Rhythmic Soul", "Freestyle", "Duet", "Punk Rock", "Drum Solo", "A capella", "Euro-House", "Dance Hall", "Goa", "Drum & Bass", "Club-House", "Hardcore", "Terror", "Indie", "BritPop", "Afro-Punk", "Polsk Punk", "Beat", "Christian Gangsta Rap", "Heavy Metal", "Black Metal", "Crossover", "Contemporary Christian", "Christian Rock", "Merengue", "Salsa", "Thrash Metal", "Anime", "Jpop", "Synthpop", "Abstract", "Art Rock", "Baroque", "Bhangra", "Big beat", "Breakbeat", "Chillout", "Downtempo", "Dub", "EBM", "Eclectic", "Electro", "Electroclash", "Emo", "Experimental", "Garage", "Global", "IDM", "Illbient", "Industro-Goth", "Jam Band", "Krautrock", "Leftfield", "Lounge", "Math Rock", "New Romantic", "Nu-Breakz", "Post-Punk", "Post-Rock", "Psytrance", "Shoegaze", "Space Rock", "Trop Rock", "World Music", "Neoclassical", "Audiobook", "Audio theatre", "Neue Deutsche Welle", "Podcast", "Indie-Rock", "G-Funk", "Dubstep", "Garage Rock", "Psybient"};

    /* renamed from: a */
    private static C2170f m20261a(int i, C2461b0 c2461b0) {
        int m18601n = c2461b0.m18601n();
        if (c2461b0.m18601n() == 1684108385) {
            c2461b0.m18615Q(8);
            String m18590y = c2461b0.m18590y(m18601n - 16);
            return new C2170f("und", m18590y, m18590y);
        }
        String valueOf = String.valueOf(AbstractC1957e.m20356a(i));
        C2509u.m18303h("MetadataUtil", valueOf.length() != 0 ? "Failed to parse comment attribute: ".concat(valueOf) : new String("Failed to parse comment attribute: "));
        return null;
    }

    /* renamed from: b */
    private static C2162b m20260b(C2461b0 c2461b0) {
        String str;
        int m18601n = c2461b0.m18601n();
        if (c2461b0.m18601n() == 1684108385) {
            int m20355b = AbstractC1957e.m20355b(c2461b0.m18601n());
            String str2 = m20355b == 13 ? "image/jpeg" : m20355b == 14 ? "image/png" : null;
            if (str2 != null) {
                c2461b0.m18615Q(4);
                int i = m18601n - 16;
                byte[] bArr = new byte[i];
                c2461b0.m18605j(bArr, 0, i);
                return new C2162b(str2, null, 3, bArr);
            }
            StringBuilder sb = new StringBuilder(41);
            sb.append("Unrecognized cover art flags: ");
            sb.append(m20355b);
            str = sb.toString();
        } else {
            str = "Failed to parse cover art attribute";
        }
        C2509u.m18303h("MetadataUtil", str);
        return null;
    }

    /* renamed from: c */
    public static C2134a.AbstractC2136b m20259c(C2461b0 c2461b0) {
        int m18610e = c2461b0.m18610e() + c2461b0.m18601n();
        int m18601n = c2461b0.m18601n();
        int i = (m18601n >> 24) & 255;
        try {
            if (i == 169 || i == 253) {
                int i2 = 16777215 & m18601n;
                if (i2 == 6516084) {
                    return m20261a(m18601n, c2461b0);
                }
                if (i2 == 7233901 || i2 == 7631467) {
                    return m20254h(m18601n, "TIT2", c2461b0);
                }
                if (i2 == 6516589 || i2 == 7828084) {
                    return m20254h(m18601n, "TCOM", c2461b0);
                }
                if (i2 == 6578553) {
                    return m20254h(m18601n, "TDRC", c2461b0);
                }
                if (i2 == 4280916) {
                    return m20254h(m18601n, "TPE1", c2461b0);
                }
                if (i2 == 7630703) {
                    return m20254h(m18601n, "TSSE", c2461b0);
                }
                if (i2 == 6384738) {
                    return m20254h(m18601n, "TALB", c2461b0);
                }
                if (i2 == 7108978) {
                    return m20254h(m18601n, "USLT", c2461b0);
                }
                if (i2 == 6776174) {
                    return m20254h(m18601n, "TCON", c2461b0);
                }
                if (i2 == 6779504) {
                    return m20254h(m18601n, "TIT1", c2461b0);
                }
            } else if (m18601n == 1735291493) {
                return m20255g(c2461b0);
            } else {
                if (m18601n == 1684632427) {
                    return m20258d(m18601n, "TPOS", c2461b0);
                }
                if (m18601n == 1953655662) {
                    return m20258d(m18601n, "TRCK", c2461b0);
                }
                if (m18601n == 1953329263) {
                    return m20253i(m18601n, "TBPM", c2461b0, true, false);
                }
                if (m18601n == 1668311404) {
                    return m20253i(m18601n, "TCMP", c2461b0, true, true);
                }
                if (m18601n == 1668249202) {
                    return m20260b(c2461b0);
                }
                if (m18601n == 1631670868) {
                    return m20254h(m18601n, "TPE2", c2461b0);
                }
                if (m18601n == 1936682605) {
                    return m20254h(m18601n, "TSOT", c2461b0);
                }
                if (m18601n == 1936679276) {
                    return m20254h(m18601n, "TSO2", c2461b0);
                }
                if (m18601n == 1936679282) {
                    return m20254h(m18601n, "TSOA", c2461b0);
                }
                if (m18601n == 1936679265) {
                    return m20254h(m18601n, "TSOP", c2461b0);
                }
                if (m18601n == 1936679791) {
                    return m20254h(m18601n, "TSOC", c2461b0);
                }
                if (m18601n == 1920233063) {
                    return m20253i(m18601n, "ITUNESADVISORY", c2461b0, false, false);
                }
                if (m18601n == 1885823344) {
                    return m20253i(m18601n, "ITUNESGAPLESS", c2461b0, false, true);
                }
                if (m18601n == 1936683886) {
                    return m20254h(m18601n, "TVSHOWSORT", c2461b0);
                }
                if (m18601n == 1953919848) {
                    return m20254h(m18601n, "TVSHOW", c2461b0);
                }
                if (m18601n == 757935405) {
                    return m20257e(c2461b0, m18610e);
                }
            }
            String valueOf = String.valueOf(AbstractC1957e.m20356a(m18601n));
            C2509u.m18309b("MetadataUtil", valueOf.length() != 0 ? "Skipped unknown metadata entry: ".concat(valueOf) : new String("Skipped unknown metadata entry: "));
            return null;
        } finally {
            c2461b0.m18616P(m18610e);
        }
    }

    /* renamed from: d */
    private static C2184m m20258d(int i, String str, C2461b0 c2461b0) {
        int m18601n = c2461b0.m18601n();
        if (c2461b0.m18601n() == 1684108385 && m18601n >= 22) {
            c2461b0.m18615Q(10);
            int m18622J = c2461b0.m18622J();
            if (m18622J > 0) {
                StringBuilder sb = new StringBuilder(11);
                sb.append(m18622J);
                String sb2 = sb.toString();
                int m18622J2 = c2461b0.m18622J();
                if (m18622J2 > 0) {
                    String valueOf = String.valueOf(sb2);
                    StringBuilder sb3 = new StringBuilder(valueOf.length() + 12);
                    sb3.append(valueOf);
                    sb3.append("/");
                    sb3.append(m18622J2);
                    sb2 = sb3.toString();
                }
                return new C2184m(str, null, sb2);
            }
        }
        String valueOf2 = String.valueOf(AbstractC1957e.m20356a(i));
        C2509u.m18303h("MetadataUtil", valueOf2.length() != 0 ? "Failed to parse index/count attribute: ".concat(valueOf2) : new String("Failed to parse index/count attribute: "));
        return null;
    }

    /* renamed from: e */
    private static AbstractC2177i m20257e(C2461b0 c2461b0, int i) {
        String str = null;
        String str2 = null;
        int i2 = -1;
        int i3 = -1;
        while (c2461b0.m18610e() < i) {
            int m18610e = c2461b0.m18610e();
            int m18601n = c2461b0.m18601n();
            int m18601n2 = c2461b0.m18601n();
            c2461b0.m18615Q(4);
            if (m18601n2 == 1835360622) {
                str = c2461b0.m18590y(m18601n - 12);
            } else if (m18601n2 == 1851878757) {
                str2 = c2461b0.m18590y(m18601n - 12);
            } else {
                if (m18601n2 == 1684108385) {
                    i2 = m18610e;
                    i3 = m18601n;
                }
                c2461b0.m18615Q(m18601n - 12);
            }
        }
        if (str == null || str2 == null || i2 == -1) {
            return null;
        }
        c2461b0.m18616P(i2);
        c2461b0.m18615Q(16);
        return new C2178j(str, str2, c2461b0.m18590y(i3 - 16));
    }

    /* renamed from: f */
    public static C2189b m20256f(C2461b0 c2461b0, int i, String str) {
        while (true) {
            int m18610e = c2461b0.m18610e();
            if (m18610e < i) {
                int m18601n = c2461b0.m18601n();
                if (c2461b0.m18601n() == 1684108385) {
                    int m18601n2 = c2461b0.m18601n();
                    int m18601n3 = c2461b0.m18601n();
                    int i2 = m18601n - 16;
                    byte[] bArr = new byte[i2];
                    c2461b0.m18605j(bArr, 0, i2);
                    return new C2189b(str, bArr, m18601n3, m18601n2);
                }
                c2461b0.m18616P(m18610e + m18601n);
            } else {
                return null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static C2184m m20255g(C2461b0 c2461b0) {
        String str;
        int m20252j = m20252j(c2461b0);
        if (m20252j > 0) {
            String[] strArr = f8456a;
            if (m20252j <= strArr.length) {
                str = strArr[m20252j - 1];
                if (str == null) {
                    return new C2184m("TCON", null, str);
                }
                C2509u.m18303h("MetadataUtil", "Failed to parse standard genre code");
                return null;
            }
        }
        str = null;
        if (str == null) {
        }
    }

    /* renamed from: h */
    private static C2184m m20254h(int i, String str, C2461b0 c2461b0) {
        int m18601n = c2461b0.m18601n();
        if (c2461b0.m18601n() == 1684108385) {
            c2461b0.m18615Q(8);
            return new C2184m(str, null, c2461b0.m18590y(m18601n - 16));
        }
        String valueOf = String.valueOf(AbstractC1957e.m20356a(i));
        C2509u.m18303h("MetadataUtil", valueOf.length() != 0 ? "Failed to parse text attribute: ".concat(valueOf) : new String("Failed to parse text attribute: "));
        return null;
    }

    /* renamed from: i */
    private static AbstractC2177i m20253i(int i, String str, C2461b0 c2461b0, boolean z, boolean z2) {
        int m20252j = m20252j(c2461b0);
        if (z2) {
            m20252j = Math.min(1, m20252j);
        }
        if (m20252j >= 0) {
            return z ? new C2184m(str, null, Integer.toString(m20252j)) : new C2170f("und", str, Integer.toString(m20252j));
        }
        String valueOf = String.valueOf(AbstractC1957e.m20356a(i));
        C2509u.m18303h("MetadataUtil", valueOf.length() != 0 ? "Failed to parse uint8 attribute: ".concat(valueOf) : new String("Failed to parse uint8 attribute: "));
        return null;
    }

    /* renamed from: j */
    private static int m20252j(C2461b0 c2461b0) {
        c2461b0.m18615Q(4);
        if (c2461b0.m18601n() == 1684108385) {
            c2461b0.m18615Q(8);
            return c2461b0.m18628D();
        }
        C2509u.m18303h("MetadataUtil", "Failed to parse uint8 attribute value");
        return -1;
    }

    /* renamed from: k */
    public static void m20251k(int i, C2080u c2080u, C2545v0.C2547b c2547b) {
        if (i != 1 || !c2080u.m19895a()) {
            return;
        }
        c2547b.m18037M(c2080u.f9048b).m18036N(c2080u.f9049c);
    }

    /* JADX WARN: Code restructure failed: missing block: B:3:0x000b, code lost:
        if (r6 != null) goto L5;
     */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m20250l(int i, C2134a c2134a, C2134a c2134a2, C2545v0.C2547b c2547b, C2134a... c2134aArr) {
        C2134a c2134a3 = new C2134a(new C2134a.AbstractC2136b[0]);
        if (i != 1) {
            if (i == 2 && c2134a2 != null) {
                for (int i2 = 0; i2 < c2134a2.m19645E(); i2++) {
                    C2134a.AbstractC2136b m19646D = c2134a2.m19646D(i2);
                    if (m19646D instanceof C2189b) {
                        C2189b c2189b = (C2189b) m19646D;
                        if ("com.android.capture.fps".equals(c2189b.f9329a)) {
                            c2134a = new C2134a(c2189b);
                            break;
                        }
                    }
                }
            }
            c2134a = c2134a3;
        }
        for (C2134a c2134a4 : c2134aArr) {
            c2134a = c2134a.m19647C(c2134a4);
        }
        if (c2134a.m19645E() > 0) {
            c2547b.m18026X(c2134a);
        }
    }
}
