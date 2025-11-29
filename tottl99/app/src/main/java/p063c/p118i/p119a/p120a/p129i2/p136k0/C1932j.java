package p063c.p118i.p119a.p120a.p129i2.p136k0;

import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p129i2.C2038u;
import p063c.p118i.p119a.p120a.p142k2.C2092a;
import p063c.p118i.p119a.p120a.p142k2.p147m.AbstractC2135i;
import p063c.p118i.p119a.p120a.p142k2.p147m.C2120b;
import p063c.p118i.p119a.p120a.p142k2.p147m.C2128f;
import p063c.p118i.p119a.p120a.p142k2.p147m.C2136j;
import p063c.p118i.p119a.p120a.p142k2.p147m.C2142m;
import p063c.p118i.p119a.p120a.p142k2.p148n.C2147b;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2467u;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.a.a.i2.k0.j */
/* loaded from: classes.dex */
public final class C1932j {

    /* renamed from: a */
    static final String[] f8422a = {"Blues", "Classic Rock", "Country", "Dance", "Disco", "Funk", "Grunge", "Hip-Hop", "Jazz", "Metal", "New Age", "Oldies", "Other", "Pop", "R&B", "Rap", "Reggae", "Rock", "Techno", "Industrial", "Alternative", "Ska", "Death Metal", "Pranks", "Soundtrack", "Euro-Techno", "Ambient", "Trip-Hop", "Vocal", "Jazz+Funk", "Fusion", "Trance", "Classical", "Instrumental", "Acid", "House", "Game", "Sound Clip", "Gospel", "Noise", "AlternRock", "Bass", "Soul", "Punk", "Space", "Meditative", "Instrumental Pop", "Instrumental Rock", "Ethnic", "Gothic", "Darkwave", "Techno-Industrial", "Electronic", "Pop-Folk", "Eurodance", "Dream", "Southern Rock", "Comedy", "Cult", "Gangsta", "Top 40", "Christian Rap", "Pop/Funk", "Jungle", "Native American", "Cabaret", "New Wave", "Psychadelic", "Rave", "Showtunes", "Trailer", "Lo-Fi", "Tribal", "Acid Punk", "Acid Jazz", "Polka", "Retro", "Musical", "Rock & Roll", "Hard Rock", "Folk", "Folk-Rock", "National Folk", "Swing", "Fast Fusion", "Bebob", "Latin", "Revival", "Celtic", "Bluegrass", "Avantgarde", "Gothic Rock", "Progressive Rock", "Psychedelic Rock", "Symphonic Rock", "Slow Rock", "Big Band", "Chorus", "Easy Listening", "Acoustic", "Humour", "Speech", "Chanson", "Opera", "Chamber Music", "Sonata", "Symphony", "Booty Bass", "Primus", "Porn Groove", "Satire", "Slow Jam", "Club", "Tango", "Samba", "Folklore", "Ballad", "Power Ballad", "Rhythmic Soul", "Freestyle", "Duet", "Punk Rock", "Drum Solo", "A capella", "Euro-House", "Dance Hall", "Goa", "Drum & Bass", "Club-House", "Hardcore", "Terror", "Indie", "BritPop", "Afro-Punk", "Polsk Punk", "Beat", "Christian Gangsta Rap", "Heavy Metal", "Black Metal", "Crossover", "Contemporary Christian", "Christian Rock", "Merengue", "Salsa", "Thrash Metal", "Anime", "Jpop", "Synthpop", "Abstract", "Art Rock", "Baroque", "Bhangra", "Big beat", "Breakbeat", "Chillout", "Downtempo", "Dub", "EBM", "Eclectic", "Electro", "Electroclash", "Emo", "Experimental", "Garage", "Global", "IDM", "Illbient", "Industro-Goth", "Jam Band", "Krautrock", "Leftfield", "Lounge", "Math Rock", "New Romantic", "Nu-Breakz", "Post-Punk", "Post-Rock", "Psytrance", "Shoegaze", "Space Rock", "Trop Rock", "World Music", "Neoclassical", "Audiobook", "Audio theatre", "Neue Deutsche Welle", "Podcast", "Indie-Rock", "G-Funk", "Dubstep", "Garage Rock", "Psybient"};

    /* renamed from: a */
    private static C2128f m9316a(int i, C2419b0 c2419b0) {
        int mo8880n = c2419b0.mo8880n();
        if (c2419b0.mo8880n() == 1684108385) {
            c2419b0.mo8866Q(8);
            String mo8891y = c2419b0.mo8891y(mo8880n - 16);
            return new C2128f("und", mo8891y, mo8891y);
        }
        String valueOf = String.valueOf(AbstractC1915e.m9211a(i));
        C2467u.m12054h("MetadataUtil", valueOf.length() != 0 ? "Failed to parse comment attribute: ".concat(valueOf) : new String("Failed to parse comment attribute: "));
        return null;
    }

    /* renamed from: b */
    private static C2120b m9317b(C2419b0 c2419b0) {
        String str;
        int mo8880n = c2419b0.mo8880n();
        if (c2419b0.mo8880n() == 1684108385) {
            int m9212b = AbstractC1915e.m9212b(c2419b0.mo8880n());
            String str2 = m9212b == 13 ? "image/jpeg" : m9212b == 14 ? "image/png" : null;
            if (str2 != null) {
                c2419b0.mo8866Q(4);
                int i = mo8880n - 16;
                byte[] bArr = new byte[i];
                c2419b0.mo8876j(bArr, 0, i);
                return new C2120b(str2, null, 3, bArr);
            }
            StringBuilder sb = new StringBuilder(41);
            sb.append("Unrecognized cover art flags: ");
            sb.append(m9212b);
            str = sb.toString();
        } else {
            str = "Failed to parse cover art attribute";
        }
        C2467u.m12054h("MetadataUtil", str);
        return null;
    }

    /* renamed from: c */
    public static C2092a.AbstractC2094b m9318c(C2419b0 c2419b0) {
        int mo8871e = c2419b0.mo8871e() + c2419b0.mo8880n();
        int mo8880n = c2419b0.mo8880n();
        int i = (mo8880n >> 24) & 255;
        try {
            if (i == 169 || i == 253) {
                int i2 = 16777215 & mo8880n;
                if (i2 == 6516084) {
                    return m9316a(mo8880n, c2419b0);
                }
                if (i2 == 7233901 || i2 == 7631467) {
                    return m9323h(mo8880n, "TIT2", c2419b0);
                }
                if (i2 == 6516589 || i2 == 7828084) {
                    return m9323h(mo8880n, "TCOM", c2419b0);
                }
                if (i2 == 6578553) {
                    return m9323h(mo8880n, "TDRC", c2419b0);
                }
                if (i2 == 4280916) {
                    return m9323h(mo8880n, "TPE1", c2419b0);
                }
                if (i2 == 7630703) {
                    return m9323h(mo8880n, "TSSE", c2419b0);
                }
                if (i2 == 6384738) {
                    return m9323h(mo8880n, "TALB", c2419b0);
                }
                if (i2 == 7108978) {
                    return m9323h(mo8880n, "USLT", c2419b0);
                }
                if (i2 == 6776174) {
                    return m9323h(mo8880n, "TCON", c2419b0);
                }
                if (i2 == 6779504) {
                    return m9323h(mo8880n, "TIT1", c2419b0);
                }
            } else if (mo8880n == 1735291493) {
                return m9322g(c2419b0);
            } else {
                if (mo8880n == 1684632427) {
                    return m9319d(mo8880n, "TPOS", c2419b0);
                }
                if (mo8880n == 1953655662) {
                    return m9319d(mo8880n, "TRCK", c2419b0);
                }
                if (mo8880n == 1953329263) {
                    return m9324i(mo8880n, "TBPM", c2419b0, true, false);
                }
                if (mo8880n == 1668311404) {
                    return m9324i(mo8880n, "TCMP", c2419b0, true, true);
                }
                if (mo8880n == 1668249202) {
                    return m9317b(c2419b0);
                }
                if (mo8880n == 1631670868) {
                    return m9323h(mo8880n, "TPE2", c2419b0);
                }
                if (mo8880n == 1936682605) {
                    return m9323h(mo8880n, "TSOT", c2419b0);
                }
                if (mo8880n == 1936679276) {
                    return m9323h(mo8880n, "TSO2", c2419b0);
                }
                if (mo8880n == 1936679282) {
                    return m9323h(mo8880n, "TSOA", c2419b0);
                }
                if (mo8880n == 1936679265) {
                    return m9323h(mo8880n, "TSOP", c2419b0);
                }
                if (mo8880n == 1936679791) {
                    return m9323h(mo8880n, "TSOC", c2419b0);
                }
                if (mo8880n == 1920233063) {
                    return m9324i(mo8880n, "ITUNESADVISORY", c2419b0, false, false);
                }
                if (mo8880n == 1885823344) {
                    return m9324i(mo8880n, "ITUNESGAPLESS", c2419b0, false, true);
                }
                if (mo8880n == 1936683886) {
                    return m9323h(mo8880n, "TVSHOWSORT", c2419b0);
                }
                if (mo8880n == 1953919848) {
                    return m9323h(mo8880n, "TVSHOW", c2419b0);
                }
                if (mo8880n == 757935405) {
                    return m9320e(c2419b0, mo8871e);
                }
            }
            String valueOf = String.valueOf(AbstractC1915e.m9211a(mo8880n));
            C2467u.m12048b("MetadataUtil", valueOf.length() != 0 ? "Skipped unknown metadata entry: ".concat(valueOf) : new String("Skipped unknown metadata entry: "));
            return null;
        } finally {
            c2419b0.mo8865P(mo8871e);
        }
    }

    /* renamed from: d */
    private static C2142m m9319d(int i, String str, C2419b0 c2419b0) {
        int mo8880n = c2419b0.mo8880n();
        if (c2419b0.mo8880n() == 1684108385 && mo8880n >= 22) {
            c2419b0.mo8866Q(10);
            int mo8859J = c2419b0.mo8859J();
            if (mo8859J > 0) {
                StringBuilder sb = new StringBuilder(11);
                sb.append(mo8859J);
                String sb2 = sb.toString();
                int mo8859J2 = c2419b0.mo8859J();
                if (mo8859J2 > 0) {
                    String valueOf = String.valueOf(sb2);
                    StringBuilder sb3 = new StringBuilder(valueOf.length() + 12);
                    sb3.append(valueOf);
                    sb3.append("/");
                    sb3.append(mo8859J2);
                    sb2 = sb3.toString();
                }
                return new C2142m(str, null, sb2);
            }
        }
        String valueOf2 = String.valueOf(AbstractC1915e.m9211a(i));
        C2467u.m12054h("MetadataUtil", valueOf2.length() != 0 ? "Failed to parse index/count attribute: ".concat(valueOf2) : new String("Failed to parse index/count attribute: "));
        return null;
    }

    /* renamed from: e */
    private static AbstractC2135i m9320e(C2419b0 c2419b0, int i) {
        String str = null;
        String str2 = null;
        int i2 = -1;
        int i3 = -1;
        while (c2419b0.mo8871e() < i) {
            int mo8871e = c2419b0.mo8871e();
            int mo8880n = c2419b0.mo8880n();
            int mo8880n2 = c2419b0.mo8880n();
            c2419b0.mo8866Q(4);
            if (mo8880n2 == 1835360622) {
                str = c2419b0.mo8891y(mo8880n - 12);
            } else if (mo8880n2 == 1851878757) {
                str2 = c2419b0.mo8891y(mo8880n - 12);
            } else {
                if (mo8880n2 == 1684108385) {
                    i2 = mo8871e;
                    i3 = mo8880n;
                }
                c2419b0.mo8866Q(mo8880n - 12);
            }
        }
        if (str == null || str2 == null || i2 == -1) {
            return null;
        }
        c2419b0.mo8865P(i2);
        c2419b0.mo8866Q(16);
        return new C2136j(str, str2, c2419b0.mo8891y(i3 - 16));
    }

    /* renamed from: f */
    public static C2147b m9321f(C2419b0 c2419b0, int i, String str) {
        while (true) {
            int mo8871e = c2419b0.mo8871e();
            if (mo8871e < i) {
                int mo8880n = c2419b0.mo8880n();
                if (c2419b0.mo8880n() == 1684108385) {
                    int mo8880n2 = c2419b0.mo8880n();
                    int mo8880n3 = c2419b0.mo8880n();
                    int i2 = mo8880n - 16;
                    byte[] bArr = new byte[i2];
                    c2419b0.mo8876j(bArr, 0, i2);
                    return new C2147b(str, bArr, mo8880n3, mo8880n2);
                }
                c2419b0.mo8865P(mo8871e + mo8880n);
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
    private static C2142m m9322g(C2419b0 c2419b0) {
        String str;
        int m9325j = m9325j(c2419b0);
        if (m9325j > 0) {
            String[] strArr = f8422a;
            if (m9325j <= strArr.length) {
                str = strArr[m9325j - 1];
                if (str == null) {
                    return new C2142m("TCON", null, str);
                }
                C2467u.m12054h("MetadataUtil", "Failed to parse standard genre code");
                return null;
            }
        }
        str = null;
        if (str == null) {
        }
    }

    /* renamed from: h */
    private static C2142m m9323h(int i, String str, C2419b0 c2419b0) {
        int mo8880n = c2419b0.mo8880n();
        if (c2419b0.mo8880n() == 1684108385) {
            c2419b0.mo8866Q(8);
            return new C2142m(str, null, c2419b0.mo8891y(mo8880n - 16));
        }
        String valueOf = String.valueOf(AbstractC1915e.m9211a(i));
        C2467u.m12054h("MetadataUtil", valueOf.length() != 0 ? "Failed to parse text attribute: ".concat(valueOf) : new String("Failed to parse text attribute: "));
        return null;
    }

    /* renamed from: i */
    private static AbstractC2135i m9324i(int i, String str, C2419b0 c2419b0, boolean z, boolean z2) {
        int m9325j = m9325j(c2419b0);
        if (z2) {
            m9325j = Math.min(1, m9325j);
        }
        if (m9325j >= 0) {
            return z ? new C2142m(str, null, Integer.toString(m9325j)) : new C2128f("und", str, Integer.toString(m9325j));
        }
        String valueOf = String.valueOf(AbstractC1915e.m9211a(i));
        C2467u.m12054h("MetadataUtil", valueOf.length() != 0 ? "Failed to parse uint8 attribute: ".concat(valueOf) : new String("Failed to parse uint8 attribute: "));
        return null;
    }

    /* renamed from: j */
    private static int m9325j(C2419b0 c2419b0) {
        c2419b0.mo8866Q(4);
        if (c2419b0.mo8880n() == 1684108385) {
            c2419b0.mo8866Q(8);
            return c2419b0.mo8853D();
        }
        C2467u.m12054h("MetadataUtil", "Failed to parse uint8 attribute value");
        return -1;
    }

    /* renamed from: k */
    public static void m9326k(int i, C2038u c2038u, C2503v0.C2505b c2505b) {
        if (i != 1 || !c2038u.mo7836a()) {
            return;
        }
        c2505b.mo9058M(c2038u.f9014b).mo9059N(c2038u.f9015c);
    }

    /* JADX WARN: Code restructure failed: missing block: B:3:0x000b, code lost:
        if (r6 != null) goto L5;
     */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m9327l(int i, C2092a c2092a, C2092a c2092a2, C2503v0.C2505b c2505b, C2092a... c2092aArr) {
        C2092a c2092a3 = new C2092a(new C2092a.AbstractC2094b[0]);
        if (i != 1) {
            if (i == 2 && c2092a2 != null) {
                for (int i2 = 0; i2 < c2092a2.mo7970E(); i2++) {
                    C2092a.AbstractC2094b mo7969D = c2092a2.mo7969D(i2);
                    if (mo7969D instanceof C2147b) {
                        C2147b c2147b = (C2147b) mo7969D;
                        if ("com.android.capture.fps".equals(c2147b.f9295a)) {
                            c2092a = new C2092a(c2147b);
                            break;
                        }
                    }
                }
            }
            c2092a = c2092a3;
        }
        for (C2092a c2092a4 : c2092aArr) {
            c2092a = c2092a.mo7968C(c2092a4);
        }
        if (c2092a.mo7970E() > 0) {
            c2505b.mo9069X(c2092a);
        }
    }
}
