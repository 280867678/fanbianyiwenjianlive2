package p067e.p170j.p171a.p172a.p179m0.p184v;

import android.support.annotation.Nullable;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.ApicFrame;
import com.google.android.exoplayer2.metadata.id3.CommentFrame;
import com.google.android.exoplayer2.metadata.id3.Id3Frame;
import com.google.android.exoplayer2.metadata.id3.InternalFrame;
import com.google.android.exoplayer2.metadata.id3.TextInformationFrame;
import com.slzhibo.library.utils.ConstantUtils;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.C4646o;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;

/* renamed from: e.j.a.a.m0.v.h */
/* loaded from: classes.dex */
public final class MetadataUtil {

    /* renamed from: a */
    public static final int f14289a = C4643i0.m6238b("nam");

    /* renamed from: b */
    public static final int f14290b = C4643i0.m6238b("trk");

    /* renamed from: c */
    public static final int f14291c = C4643i0.m6238b("cmt");

    /* renamed from: d */
    public static final int f14292d = C4643i0.m6238b(ConstantUtils.TOP_DAY);

    /* renamed from: e */
    public static final int f14293e = C4643i0.m6238b("ART");

    /* renamed from: f */
    public static final int f14294f = C4643i0.m6238b("too");

    /* renamed from: g */
    public static final int f14295g = C4643i0.m6238b("alb");

    /* renamed from: h */
    public static final int f14296h = C4643i0.m6238b("com");

    /* renamed from: i */
    public static final int f14297i = C4643i0.m6238b("wrt");

    /* renamed from: j */
    public static final int f14298j = C4643i0.m6238b("lyr");

    /* renamed from: k */
    public static final int f14299k = C4643i0.m6238b("gen");

    /* renamed from: l */
    public static final int f14300l = C4643i0.m6238b("covr");

    /* renamed from: m */
    public static final int f14301m = C4643i0.m6238b("gnre");

    /* renamed from: n */
    public static final int f14302n = C4643i0.m6238b("grp");

    /* renamed from: o */
    public static final int f14303o = C4643i0.m6238b("disk");

    /* renamed from: p */
    public static final int f14304p = C4643i0.m6238b("trkn");

    /* renamed from: q */
    public static final int f14305q = C4643i0.m6238b("tmpo");

    /* renamed from: r */
    public static final int f14306r = C4643i0.m6238b("cpil");

    /* renamed from: s */
    public static final int f14307s = C4643i0.m6238b("aART");

    /* renamed from: t */
    public static final int f14308t = C4643i0.m6238b("sonm");

    /* renamed from: u */
    public static final int f14309u = C4643i0.m6238b("soal");

    /* renamed from: v */
    public static final int f14310v = C4643i0.m6238b("soar");

    /* renamed from: w */
    public static final int f14311w = C4643i0.m6238b("soaa");

    /* renamed from: x */
    public static final int f14312x = C4643i0.m6238b("soco");

    /* renamed from: y */
    public static final int f14313y = C4643i0.m6238b("rtng");

    /* renamed from: z */
    public static final int f14314z = C4643i0.m6238b("pgap");

    /* renamed from: A */
    public static final int f14285A = C4643i0.m6238b("sosn");

    /* renamed from: B */
    public static final int f14286B = C4643i0.m6238b("tvsh");

    /* renamed from: C */
    public static final int f14287C = C4643i0.m6238b("----");

    /* renamed from: D */
    public static final String[] f14288D = {"Blues", "Classic Rock", "Country", "Dance", "Disco", "Funk", "Grunge", "Hip-Hop", "Jazz", "Metal", "New Age", "Oldies", "Other", "Pop", "R&B", "Rap", "Reggae", "Rock", "Techno", "Industrial", "Alternative", "Ska", "Death Metal", "Pranks", "Soundtrack", "Euro-Techno", "Ambient", "Trip-Hop", "Vocal", "Jazz+Funk", "Fusion", "Trance", "Classical", "Instrumental", "Acid", "House", "Game", "Sound Clip", "Gospel", "Noise", "AlternRock", "Bass", "Soul", "Punk", "Space", "Meditative", "Instrumental Pop", "Instrumental Rock", "Ethnic", "Gothic", "Darkwave", "Techno-Industrial", "Electronic", "Pop-Folk", "Eurodance", "Dream", "Southern Rock", "Comedy", "Cult", "Gangsta", "Top 40", "Christian Rap", "Pop/Funk", "Jungle", "Native American", "Cabaret", "New Wave", "Psychadelic", "Rave", "Showtunes", "Trailer", "Lo-Fi", "Tribal", "Acid Punk", "Acid Jazz", "Polka", "Retro", "Musical", "Rock & Roll", "Hard Rock", "Folk", "Folk-Rock", "National Folk", "Swing", "Fast Fusion", "Bebob", "Latin", "Revival", "Celtic", "Bluegrass", "Avantgarde", "Gothic Rock", "Progressive Rock", "Psychedelic Rock", "Symphonic Rock", "Slow Rock", "Big Band", "Chorus", "Easy Listening", "Acoustic", "Humour", "Speech", "Chanson", "Opera", "Chamber Music", "Sonata", "Symphony", "Booty Bass", "Primus", "Porn Groove", "Satire", "Slow Jam", "Club", "Tango", "Samba", "Folklore", "Ballad", "Power Ballad", "Rhythmic Soul", "Freestyle", "Duet", "Punk Rock", "Drum Solo", "A capella", "Euro-House", "Dance Hall", "Goa", "Drum & Bass", "Club-House", "Hardcore", "Terror", "Indie", "BritPop", "Negerpunk", "Polsk Punk", "Beat", "Christian Gangsta Rap", "Heavy Metal", "Black Metal", "Crossover", "Contemporary Christian", "Christian Rock", "Merengue", "Salsa", "Thrash Metal", "Anime", "Jpop", "Synthpop"};

    @Nullable
    /* renamed from: a */
    public static CommentFrame m8090a(int i, ParsableByteArray vVar) {
        int i2 = vVar.m6110i();
        if (vVar.m6110i() == Atom.f14103F0) {
            vVar.m6113f(8);
            String a = vVar.m6128a(i2 - 16);
            return new CommentFrame("und", a, a);
        }
        C4646o.m6182d("MetadataUtil", "Failed to parse comment attribute: " + Atom.m8173a(i));
        return null;
    }

    @Nullable
    /* renamed from: b */
    public static Metadata.Entry m8084b(ParsableByteArray vVar) {
        int c = vVar.m6120c() + vVar.m6110i();
        int i = vVar.m6110i();
        int i2 = (i >> 24) & 255;
        try {
            if (i2 == 169 || i2 == 65533) {
                int i3 = 16777215 & i;
                if (i3 == f14291c) {
                    return m8090a(i, vVar);
                }
                if (!(i3 == f14289a || i3 == f14290b)) {
                    if (!(i3 == f14296h || i3 == f14297i)) {
                        if (i3 == f14292d) {
                            return m8085b(i, "TDRC", vVar);
                        }
                        if (i3 == f14293e) {
                            return m8085b(i, "TPE1", vVar);
                        }
                        if (i3 == f14294f) {
                            return m8085b(i, "TSSE", vVar);
                        }
                        if (i3 == f14295g) {
                            return m8085b(i, "TALB", vVar);
                        }
                        if (i3 == f14298j) {
                            return m8085b(i, "USLT", vVar);
                        }
                        if (i3 == f14299k) {
                            return m8085b(i, "TCON", vVar);
                        }
                        if (i3 == f14302n) {
                            return m8085b(i, "TIT1", vVar);
                        }
                    }
                    return m8085b(i, "TCOM", vVar);
                }
                return m8085b(i, "TIT2", vVar);
            } else if (i == f14301m) {
                return m8083c(vVar);
            } else {
                if (i == f14303o) {
                    return m8089a(i, "TPOS", vVar);
                }
                if (i == f14304p) {
                    return m8089a(i, "TRCK", vVar);
                }
                if (i == f14305q) {
                    return m8088a(i, "TBPM", vVar, true, false);
                }
                if (i == f14306r) {
                    return m8088a(i, "TCMP", vVar, true, true);
                }
                if (i == f14300l) {
                    return m8087a(vVar);
                }
                if (i == f14307s) {
                    return m8085b(i, "TPE2", vVar);
                }
                if (i == f14308t) {
                    return m8085b(i, "TSOT", vVar);
                }
                if (i == f14309u) {
                    return m8085b(i, "TSO2", vVar);
                }
                if (i == f14310v) {
                    return m8085b(i, "TSOA", vVar);
                }
                if (i == f14311w) {
                    return m8085b(i, "TSOP", vVar);
                }
                if (i == f14312x) {
                    return m8085b(i, "TSOC", vVar);
                }
                if (i == f14313y) {
                    return m8088a(i, "ITUNESADVISORY", vVar, false, false);
                }
                if (i == f14314z) {
                    return m8088a(i, "ITUNESGAPLESS", vVar, false, true);
                }
                if (i == f14285A) {
                    return m8085b(i, "TVSHOWSORT", vVar);
                }
                if (i == f14286B) {
                    return m8085b(i, "TVSHOW", vVar);
                }
                if (i == f14287C) {
                    return m8086a(vVar, c);
                }
            }
            C4646o.m6188a("MetadataUtil", "Skipped unknown metadata entry: " + Atom.m8173a(i));
            return null;
        } finally {
            vVar.m6115e(c);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0014  */
    @android.support.annotation.Nullable
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.android.exoplayer2.metadata.id3.TextInformationFrame m8083c(p067e.p170j.p171a.p172a.p219w0.ParsableByteArray r3) {
        /*
            int r3 = m8082d(r3)
            r0 = 0
            if (r3 <= 0) goto L_0x0011
            java.lang.String[] r1 = p067e.p170j.p171a.p172a.p179m0.p184v.MetadataUtil.f14288D
            int r2 = r1.length
            if (r3 > r2) goto L_0x0011
            int r3 = r3 + (-1)
            r3 = r1[r3]
            goto L_0x0012
        L_0x0011:
            r3 = r0
        L_0x0012:
            if (r3 == 0) goto L_0x001c
            com.google.android.exoplayer2.metadata.id3.TextInformationFrame r1 = new com.google.android.exoplayer2.metadata.id3.TextInformationFrame
            java.lang.String r2 = "TCON"
            r1.<init>(r2, r0, r3)
            return r1
        L_0x001c:
            java.lang.String r3 = "MetadataUtil"
            java.lang.String r1 = "Failed to parse standard genre code"
            p067e.p170j.p171a.p172a.p219w0.C4646o.m6182d(r3, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p067e.p170j.p171a.p172a.p179m0.p184v.MetadataUtil.m8083c(e.j.a.a.w0.v):com.google.android.exoplayer2.metadata.id3.TextInformationFrame");
    }

    /* renamed from: d */
    public static int m8082d(ParsableByteArray vVar) {
        vVar.m6113f(4);
        if (vVar.m6110i() == Atom.f14103F0) {
            vVar.m6113f(8);
            return vVar.m6098u();
        }
        C4646o.m6182d("MetadataUtil", "Failed to parse uint8 attribute value");
        return -1;
    }

    @Nullable
    /* renamed from: a */
    public static Id3Frame m8088a(int i, String str, ParsableByteArray vVar, boolean z, boolean z2) {
        int d = m8082d(vVar);
        if (z2) {
            d = Math.min(1, d);
        }
        if (d < 0) {
            C4646o.m6182d("MetadataUtil", "Failed to parse uint8 attribute: " + Atom.m8173a(i));
            return null;
        } else if (z) {
            return new TextInformationFrame(str, null, Integer.toString(d));
        } else {
            return new CommentFrame("und", str, Integer.toString(d));
        }
    }

    @Nullable
    /* renamed from: a */
    public static TextInformationFrame m8089a(int i, String str, ParsableByteArray vVar) {
        int i2 = vVar.m6110i();
        if (vVar.m6110i() == Atom.f14103F0 && i2 >= 22) {
            vVar.m6113f(10);
            int A = vVar.m6132A();
            if (A > 0) {
                String str2 = "" + A;
                int A2 = vVar.m6132A();
                if (A2 > 0) {
                    str2 = str2 + "/" + A2;
                }
                return new TextInformationFrame(str, null, str2);
            }
        }
        C4646o.m6182d("MetadataUtil", "Failed to parse index/count attribute: " + Atom.m8173a(i));
        return null;
    }

    @Nullable
    /* renamed from: a */
    public static ApicFrame m8087a(ParsableByteArray vVar) {
        int i = vVar.m6110i();
        if (vVar.m6110i() == Atom.f14103F0) {
            int b = Atom.m8172b(vVar.m6110i());
            String str = b == 13 ? "image/jpeg" : b == 14 ? "image/png" : null;
            if (str == null) {
                C4646o.m6182d("MetadataUtil", "Unrecognized cover art flags: " + b);
                return null;
            }
            vVar.m6113f(4);
            byte[] bArr = new byte[i - 16];
            vVar.m6123a(bArr, 0, bArr.length);
            return new ApicFrame(str, null, 3, bArr);
        }
        C4646o.m6182d("MetadataUtil", "Failed to parse cover art attribute");
        return null;
    }

    @Nullable
    /* renamed from: a */
    public static Id3Frame m8086a(ParsableByteArray vVar, int i) {
        String str = null;
        String str2 = null;
        int i2 = -1;
        int i3 = -1;
        while (vVar.m6120c() < i) {
            int c = vVar.m6120c();
            int i4 = vVar.m6110i();
            int i5 = vVar.m6110i();
            vVar.m6113f(4);
            if (i5 == Atom.f14099D0) {
                str = vVar.m6128a(i4 - 12);
            } else if (i5 == Atom.f14101E0) {
                str2 = vVar.m6128a(i4 - 12);
            } else {
                if (i5 == Atom.f14103F0) {
                    i2 = c;
                    i3 = i4;
                }
                vVar.m6113f(i4 - 12);
            }
        }
        if (str == null || str2 == null || i2 == -1) {
            return null;
        }
        vVar.m6115e(i2);
        vVar.m6113f(16);
        return new InternalFrame(str, str2, vVar.m6128a(i3 - 16));
    }

    @Nullable
    /* renamed from: b */
    public static TextInformationFrame m8085b(int i, String str, ParsableByteArray vVar) {
        int i2 = vVar.m6110i();
        if (vVar.m6110i() == Atom.f14103F0) {
            vVar.m6113f(8);
            return new TextInformationFrame(str, null, vVar.m6128a(i2 - 16));
        }
        C4646o.m6182d("MetadataUtil", "Failed to parse text attribute: " + Atom.m8173a(i));
        return null;
    }
}
