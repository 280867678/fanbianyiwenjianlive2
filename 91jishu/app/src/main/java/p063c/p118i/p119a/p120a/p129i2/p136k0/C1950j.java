package p063c.p118i.p119a.p120a.p129i2.p136k0;

import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p129i2.C2056u;
import p063c.p118i.p119a.p120a.p142k2.C2110a;
import p063c.p118i.p119a.p120a.p142k2.p147m.AbstractC2153i;
import p063c.p118i.p119a.p120a.p142k2.p147m.C2138b;
import p063c.p118i.p119a.p120a.p142k2.p147m.C2146f;
import p063c.p118i.p119a.p120a.p142k2.p147m.C2154j;
import p063c.p118i.p119a.p120a.p142k2.p147m.C2160m;
import p063c.p118i.p119a.p120a.p142k2.p148n.C2165b;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2485u;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.a.a.i2.k0.j */
/* loaded from: classes.dex */
public final class C1950j {

    /* renamed from: a */
    static final String[] f8428a = {"Blues", "Classic Rock", "Country", "Dance", "Disco", "Funk", "Grunge", "Hip-Hop", "Jazz", "Metal", "New Age", "Oldies", "Other", "Pop", "R&B", "Rap", "Reggae", "Rock", "Techno", "Industrial", "Alternative", "Ska", "Death Metal", "Pranks", "Soundtrack", "Euro-Techno", "Ambient", "Trip-Hop", "Vocal", "Jazz+Funk", "Fusion", "Trance", "Classical", "Instrumental", "Acid", "House", "Game", "Sound Clip", "Gospel", "Noise", "AlternRock", "Bass", "Soul", "Punk", "Space", "Meditative", "Instrumental Pop", "Instrumental Rock", "Ethnic", "Gothic", "Darkwave", "Techno-Industrial", "Electronic", "Pop-Folk", "Eurodance", "Dream", "Southern Rock", "Comedy", "Cult", "Gangsta", "Top 40", "Christian Rap", "Pop/Funk", "Jungle", "Native American", "Cabaret", "New Wave", "Psychadelic", "Rave", "Showtunes", "Trailer", "Lo-Fi", "Tribal", "Acid Punk", "Acid Jazz", "Polka", "Retro", "Musical", "Rock & Roll", "Hard Rock", "Folk", "Folk-Rock", "National Folk", "Swing", "Fast Fusion", "Bebob", "Latin", "Revival", "Celtic", "Bluegrass", "Avantgarde", "Gothic Rock", "Progressive Rock", "Psychedelic Rock", "Symphonic Rock", "Slow Rock", "Big Band", "Chorus", "Easy Listening", "Acoustic", "Humour", "Speech", "Chanson", "Opera", "Chamber Music", "Sonata", "Symphony", "Booty Bass", "Primus", "Porn Groove", "Satire", "Slow Jam", "Club", "Tango", "Samba", "Folklore", "Ballad", "Power Ballad", "Rhythmic Soul", "Freestyle", "Duet", "Punk Rock", "Drum Solo", "A capella", "Euro-House", "Dance Hall", "Goa", "Drum & Bass", "Club-House", "Hardcore", "Terror", "Indie", "BritPop", "Afro-Punk", "Polsk Punk", "Beat", "Christian Gangsta Rap", "Heavy Metal", "Black Metal", "Crossover", "Contemporary Christian", "Christian Rock", "Merengue", "Salsa", "Thrash Metal", "Anime", "Jpop", "Synthpop", "Abstract", "Art Rock", "Baroque", "Bhangra", "Big beat", "Breakbeat", "Chillout", "Downtempo", "Dub", "EBM", "Eclectic", "Electro", "Electroclash", "Emo", "Experimental", "Garage", "Global", "IDM", "Illbient", "Industro-Goth", "Jam Band", "Krautrock", "Leftfield", "Lounge", "Math Rock", "New Romantic", "Nu-Breakz", "Post-Punk", "Post-Rock", "Psytrance", "Shoegaze", "Space Rock", "Trop Rock", "World Music", "Neoclassical", "Audiobook", "Audio theatre", "Neue Deutsche Welle", "Podcast", "Indie-Rock", "G-Funk", "Dubstep", "Garage Rock", "Psybient"};

    /* renamed from: a */
    private static C2146f m19254a(int i, C2437b0 c2437b0) {
        int m17594n = c2437b0.m17594n();
        if (c2437b0.m17594n() == 1684108385) {
            c2437b0.m17608Q(8);
            String m17583y = c2437b0.m17583y(m17594n - 16);
            return new C2146f("und", m17583y, m17583y);
        }
        String valueOf = String.valueOf(AbstractC1933e.m19349a(i));
        C2485u.m17296h("MetadataUtil", valueOf.length() != 0 ? "Failed to parse comment attribute: ".concat(valueOf) : new String("Failed to parse comment attribute: "));
        return null;
    }

    /* renamed from: b */
    private static C2138b m19253b(C2437b0 c2437b0) {
        String str;
        int m17594n = c2437b0.m17594n();
        if (c2437b0.m17594n() == 1684108385) {
            int m19348b = AbstractC1933e.m19348b(c2437b0.m17594n());
            String str2 = m19348b == 13 ? "image/jpeg" : m19348b == 14 ? "image/png" : null;
            if (str2 != null) {
                c2437b0.m17608Q(4);
                int i = m17594n - 16;
                byte[] bArr = new byte[i];
                c2437b0.m17598j(bArr, 0, i);
                return new C2138b(str2, null, 3, bArr);
            }
            StringBuilder sb = new StringBuilder(41);
            sb.append("Unrecognized cover art flags: ");
            sb.append(m19348b);
            str = sb.toString();
        } else {
            str = "Failed to parse cover art attribute";
        }
        C2485u.m17296h("MetadataUtil", str);
        return null;
    }

    /* renamed from: c */
    public static C2110a.AbstractC2112b m19252c(C2437b0 c2437b0) {
        int m17603e = c2437b0.m17603e() + c2437b0.m17594n();
        int m17594n = c2437b0.m17594n();
        int i = (m17594n >> 24) & 255;
        try {
            if (i == 169 || i == 253) {
                int i2 = 16777215 & m17594n;
                if (i2 == 6516084) {
                    return m19254a(m17594n, c2437b0);
                }
                if (i2 == 7233901 || i2 == 7631467) {
                    return m19247h(m17594n, "TIT2", c2437b0);
                }
                if (i2 == 6516589 || i2 == 7828084) {
                    return m19247h(m17594n, "TCOM", c2437b0);
                }
                if (i2 == 6578553) {
                    return m19247h(m17594n, "TDRC", c2437b0);
                }
                if (i2 == 4280916) {
                    return m19247h(m17594n, "TPE1", c2437b0);
                }
                if (i2 == 7630703) {
                    return m19247h(m17594n, "TSSE", c2437b0);
                }
                if (i2 == 6384738) {
                    return m19247h(m17594n, "TALB", c2437b0);
                }
                if (i2 == 7108978) {
                    return m19247h(m17594n, "USLT", c2437b0);
                }
                if (i2 == 6776174) {
                    return m19247h(m17594n, "TCON", c2437b0);
                }
                if (i2 == 6779504) {
                    return m19247h(m17594n, "TIT1", c2437b0);
                }
            } else if (m17594n == 1735291493) {
                return m19248g(c2437b0);
            } else {
                if (m17594n == 1684632427) {
                    return m19251d(m17594n, "TPOS", c2437b0);
                }
                if (m17594n == 1953655662) {
                    return m19251d(m17594n, "TRCK", c2437b0);
                }
                if (m17594n == 1953329263) {
                    return m19246i(m17594n, "TBPM", c2437b0, true, false);
                }
                if (m17594n == 1668311404) {
                    return m19246i(m17594n, "TCMP", c2437b0, true, true);
                }
                if (m17594n == 1668249202) {
                    return m19253b(c2437b0);
                }
                if (m17594n == 1631670868) {
                    return m19247h(m17594n, "TPE2", c2437b0);
                }
                if (m17594n == 1936682605) {
                    return m19247h(m17594n, "TSOT", c2437b0);
                }
                if (m17594n == 1936679276) {
                    return m19247h(m17594n, "TSO2", c2437b0);
                }
                if (m17594n == 1936679282) {
                    return m19247h(m17594n, "TSOA", c2437b0);
                }
                if (m17594n == 1936679265) {
                    return m19247h(m17594n, "TSOP", c2437b0);
                }
                if (m17594n == 1936679791) {
                    return m19247h(m17594n, "TSOC", c2437b0);
                }
                if (m17594n == 1920233063) {
                    return m19246i(m17594n, "ITUNESADVISORY", c2437b0, false, false);
                }
                if (m17594n == 1885823344) {
                    return m19246i(m17594n, "ITUNESGAPLESS", c2437b0, false, true);
                }
                if (m17594n == 1936683886) {
                    return m19247h(m17594n, "TVSHOWSORT", c2437b0);
                }
                if (m17594n == 1953919848) {
                    return m19247h(m17594n, "TVSHOW", c2437b0);
                }
                if (m17594n == 757935405) {
                    return m19250e(c2437b0, m17603e);
                }
            }
            String valueOf = String.valueOf(AbstractC1933e.m19349a(m17594n));
            C2485u.m17302b("MetadataUtil", valueOf.length() != 0 ? "Skipped unknown metadata entry: ".concat(valueOf) : new String("Skipped unknown metadata entry: "));
            return null;
        } finally {
            c2437b0.m17609P(m17603e);
        }
    }

    /* renamed from: d */
    private static C2160m m19251d(int i, String str, C2437b0 c2437b0) {
        int m17594n = c2437b0.m17594n();
        if (c2437b0.m17594n() == 1684108385 && m17594n >= 22) {
            c2437b0.m17608Q(10);
            int m17615J = c2437b0.m17615J();
            if (m17615J > 0) {
                StringBuilder sb = new StringBuilder(11);
                sb.append(m17615J);
                String sb2 = sb.toString();
                int m17615J2 = c2437b0.m17615J();
                if (m17615J2 > 0) {
                    String valueOf = String.valueOf(sb2);
                    StringBuilder sb3 = new StringBuilder(valueOf.length() + 12);
                    sb3.append(valueOf);
                    sb3.append("/");
                    sb3.append(m17615J2);
                    sb2 = sb3.toString();
                }
                return new C2160m(str, null, sb2);
            }
        }
        String valueOf2 = String.valueOf(AbstractC1933e.m19349a(i));
        C2485u.m17296h("MetadataUtil", valueOf2.length() != 0 ? "Failed to parse index/count attribute: ".concat(valueOf2) : new String("Failed to parse index/count attribute: "));
        return null;
    }

    /* renamed from: e */
    private static AbstractC2153i m19250e(C2437b0 c2437b0, int i) {
        String str = null;
        String str2 = null;
        int i2 = -1;
        int i3 = -1;
        while (c2437b0.m17603e() < i) {
            int m17603e = c2437b0.m17603e();
            int m17594n = c2437b0.m17594n();
            int m17594n2 = c2437b0.m17594n();
            c2437b0.m17608Q(4);
            if (m17594n2 == 1835360622) {
                str = c2437b0.m17583y(m17594n - 12);
            } else if (m17594n2 == 1851878757) {
                str2 = c2437b0.m17583y(m17594n - 12);
            } else {
                if (m17594n2 == 1684108385) {
                    i2 = m17603e;
                    i3 = m17594n;
                }
                c2437b0.m17608Q(m17594n - 12);
            }
        }
        if (str == null || str2 == null || i2 == -1) {
            return null;
        }
        c2437b0.m17609P(i2);
        c2437b0.m17608Q(16);
        return new C2154j(str, str2, c2437b0.m17583y(i3 - 16));
    }

    /* renamed from: f */
    public static C2165b m19249f(C2437b0 c2437b0, int i, String str) {
        while (true) {
            int m17603e = c2437b0.m17603e();
            if (m17603e < i) {
                int m17594n = c2437b0.m17594n();
                if (c2437b0.m17594n() == 1684108385) {
                    int m17594n2 = c2437b0.m17594n();
                    int m17594n3 = c2437b0.m17594n();
                    int i2 = m17594n - 16;
                    byte[] bArr = new byte[i2];
                    c2437b0.m17598j(bArr, 0, i2);
                    return new C2165b(str, bArr, m17594n3, m17594n2);
                }
                c2437b0.m17609P(m17603e + m17594n);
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
    private static C2160m m19248g(C2437b0 c2437b0) {
        String str;
        int m19245j = m19245j(c2437b0);
        if (m19245j > 0) {
            String[] strArr = f8428a;
            if (m19245j <= strArr.length) {
                str = strArr[m19245j - 1];
                if (str == null) {
                    return new C2160m("TCON", null, str);
                }
                C2485u.m17296h("MetadataUtil", "Failed to parse standard genre code");
                return null;
            }
        }
        str = null;
        if (str == null) {
        }
    }

    /* renamed from: h */
    private static C2160m m19247h(int i, String str, C2437b0 c2437b0) {
        int m17594n = c2437b0.m17594n();
        if (c2437b0.m17594n() == 1684108385) {
            c2437b0.m17608Q(8);
            return new C2160m(str, null, c2437b0.m17583y(m17594n - 16));
        }
        String valueOf = String.valueOf(AbstractC1933e.m19349a(i));
        C2485u.m17296h("MetadataUtil", valueOf.length() != 0 ? "Failed to parse text attribute: ".concat(valueOf) : new String("Failed to parse text attribute: "));
        return null;
    }

    /* renamed from: i */
    private static AbstractC2153i m19246i(int i, String str, C2437b0 c2437b0, boolean z, boolean z2) {
        int m19245j = m19245j(c2437b0);
        if (z2) {
            m19245j = Math.min(1, m19245j);
        }
        if (m19245j >= 0) {
            return z ? new C2160m(str, null, Integer.toString(m19245j)) : new C2146f("und", str, Integer.toString(m19245j));
        }
        String valueOf = String.valueOf(AbstractC1933e.m19349a(i));
        C2485u.m17296h("MetadataUtil", valueOf.length() != 0 ? "Failed to parse uint8 attribute: ".concat(valueOf) : new String("Failed to parse uint8 attribute: "));
        return null;
    }

    /* renamed from: j */
    private static int m19245j(C2437b0 c2437b0) {
        c2437b0.m17608Q(4);
        if (c2437b0.m17594n() == 1684108385) {
            c2437b0.m17608Q(8);
            return c2437b0.m17621D();
        }
        C2485u.m17296h("MetadataUtil", "Failed to parse uint8 attribute value");
        return -1;
    }

    /* renamed from: k */
    public static void m19244k(int i, C2056u c2056u, C2521v0.C2523b c2523b) {
        if (i != 1 || !c2056u.m18888a()) {
            return;
        }
        c2523b.m17030M(c2056u.f9020b).m17029N(c2056u.f9021c);
    }

    /* JADX WARN: Code restructure failed: missing block: B:3:0x000b, code lost:
        if (r6 != null) goto L5;
     */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m19243l(int i, C2110a c2110a, C2110a c2110a2, C2521v0.C2523b c2523b, C2110a... c2110aArr) {
        C2110a c2110a3 = new C2110a(new C2110a.AbstractC2112b[0]);
        if (i != 1) {
            if (i == 2 && c2110a2 != null) {
                for (int i2 = 0; i2 < c2110a2.m18638E(); i2++) {
                    C2110a.AbstractC2112b m18639D = c2110a2.m18639D(i2);
                    if (m18639D instanceof C2165b) {
                        C2165b c2165b = (C2165b) m18639D;
                        if ("com.android.capture.fps".equals(c2165b.f9301a)) {
                            c2110a = new C2110a(c2165b);
                            break;
                        }
                    }
                }
            }
            c2110a = c2110a3;
        }
        for (C2110a c2110a4 : c2110aArr) {
            c2110a = c2110a.m18640C(c2110a4);
        }
        if (c2110a.m18638E() > 0) {
            c2523b.m17019X(c2110a);
        }
    }
}
