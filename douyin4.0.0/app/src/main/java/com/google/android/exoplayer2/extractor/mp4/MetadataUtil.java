package com.google.android.exoplayer2.extractor.mp4;

import android.util.Log;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.ApicFrame;
import com.google.android.exoplayer2.metadata.id3.CommentFrame;
import com.google.android.exoplayer2.metadata.id3.Id3Frame;
import com.google.android.exoplayer2.metadata.id3.InternalFrame;
import com.google.android.exoplayer2.metadata.id3.TextInformationFrame;
import com.google.android.exoplayer2.util.C2855ab;
import com.google.android.exoplayer2.util.ParsableByteArray;

/* renamed from: com.google.android.exoplayer2.extractor.mp4.d */
/* loaded from: classes.dex */
final class MetadataUtil {

    /* renamed from: F */
    private static final String f16710F = "und";

    /* renamed from: a */
    private static final String f16711a = "MetadataUtil";

    /* renamed from: b */
    private static final int f16712b = C2855ab.m22906h("nam");

    /* renamed from: c */
    private static final int f16713c = C2855ab.m22906h("trk");

    /* renamed from: d */
    private static final int f16714d = C2855ab.m22906h("cmt");

    /* renamed from: e */
    private static final int f16715e = C2855ab.m22906h("day");

    /* renamed from: f */
    private static final int f16716f = C2855ab.m22906h("ART");

    /* renamed from: g */
    private static final int f16717g = C2855ab.m22906h("too");

    /* renamed from: h */
    private static final int f16718h = C2855ab.m22906h("alb");

    /* renamed from: i */
    private static final int f16719i = C2855ab.m22906h("com");

    /* renamed from: j */
    private static final int f16720j = C2855ab.m22906h("wrt");

    /* renamed from: k */
    private static final int f16721k = C2855ab.m22906h("lyr");

    /* renamed from: l */
    private static final int f16722l = C2855ab.m22906h("gen");

    /* renamed from: m */
    private static final int f16723m = C2855ab.m22906h("covr");

    /* renamed from: n */
    private static final int f16724n = C2855ab.m22906h("gnre");

    /* renamed from: o */
    private static final int f16725o = C2855ab.m22906h("grp");

    /* renamed from: p */
    private static final int f16726p = C2855ab.m22906h("disk");

    /* renamed from: q */
    private static final int f16727q = C2855ab.m22906h("trkn");

    /* renamed from: r */
    private static final int f16728r = C2855ab.m22906h("tmpo");

    /* renamed from: s */
    private static final int f16729s = C2855ab.m22906h("cpil");

    /* renamed from: t */
    private static final int f16730t = C2855ab.m22906h("aART");

    /* renamed from: u */
    private static final int f16731u = C2855ab.m22906h("sonm");

    /* renamed from: v */
    private static final int f16732v = C2855ab.m22906h("soal");

    /* renamed from: w */
    private static final int f16733w = C2855ab.m22906h("soar");

    /* renamed from: x */
    private static final int f16734x = C2855ab.m22906h("soaa");

    /* renamed from: y */
    private static final int f16735y = C2855ab.m22906h("soco");

    /* renamed from: z */
    private static final int f16736z = C2855ab.m22906h("rtng");

    /* renamed from: A */
    private static final int f16705A = C2855ab.m22906h("pgap");

    /* renamed from: B */
    private static final int f16706B = C2855ab.m22906h("sosn");

    /* renamed from: C */
    private static final int f16707C = C2855ab.m22906h("tvsh");

    /* renamed from: D */
    private static final int f16708D = C2855ab.m22906h(InternalFrame.f17474a);

    /* renamed from: E */
    private static final String[] f16709E = {"Blues", "Classic Rock", "Country", "Dance", "Disco", "Funk", "Grunge", "Hip-Hop", "Jazz", "Metal", "New Age", "Oldies", "Other", "Pop", "R&B", "Rap", "Reggae", "Rock", "Techno", "Industrial", "Alternative", "Ska", "Death Metal", "Pranks", "Soundtrack", "Euro-Techno", "Ambient", "Trip-Hop", "Vocal", "Jazz+Funk", "Fusion", "Trance", "Classical", "Instrumental", "Acid", "House", "Game", "Sound Clip", "Gospel", "Noise", "AlternRock", "Bass", "Soul", "Punk", "Space", "Meditative", "Instrumental Pop", "Instrumental Rock", "Ethnic", "Gothic", "Darkwave", "Techno-Industrial", "Electronic", "Pop-Folk", "Eurodance", "Dream", "Southern Rock", "Comedy", "Cult", "Gangsta", "Top 40", "Christian Rap", "Pop/Funk", "Jungle", "Native American", "Cabaret", "New Wave", "Psychadelic", "Rave", "Showtunes", "Trailer", "Lo-Fi", "Tribal", "Acid Punk", "Acid Jazz", "Polka", "Retro", "Musical", "Rock & Roll", "Hard Rock", "Folk", "Folk-Rock", "National Folk", "Swing", "Fast Fusion", "Bebob", "Latin", "Revival", "Celtic", "Bluegrass", "Avantgarde", "Gothic Rock", "Progressive Rock", "Psychedelic Rock", "Symphonic Rock", "Slow Rock", "Big Band", "Chorus", "Easy Listening", "Acoustic", "Humour", "Speech", "Chanson", "Opera", "Chamber Music", "Sonata", "Symphony", "Booty Bass", "Primus", "Porn Groove", "Satire", "Slow Jam", "Club", "Tango", "Samba", "Folklore", "Ballad", "Power Ballad", "Rhythmic Soul", "Freestyle", "Duet", "Punk Rock", "Drum Solo", "A capella", "Euro-House", "Dance Hall", "Goa", "Drum & Bass", "Club-House", "Hardcore", "Terror", "Indie", "BritPop", "Negerpunk", "Polsk Punk", "Beat", "Christian Gangsta Rap", "Heavy Metal", "Black Metal", "Crossover", "Contemporary Christian", "Christian Rock", "Merengue", "Salsa", "Thrash Metal", "Anime", "Jpop", "Synthpop"};

    private MetadataUtil() {
    }

    /* renamed from: a */
    public static Metadata.Entry m25509a(ParsableByteArray qVar) {
        int d = qVar.m22774d() + qVar.m22756s();
        int s = qVar.m22756s();
        int i = (s >> 24) & 255;
        try {
            if (i == 169 || i == 65533) {
                int i2 = 16777215 & s;
                if (i2 == f16714d) {
                    return m25512a(s, qVar);
                }
                if (!(i2 == f16712b || i2 == f16713c)) {
                    if (!(i2 == f16719i || i2 == f16720j)) {
                        if (i2 == f16715e) {
                            return m25511a(s, "TDRC", qVar);
                        }
                        if (i2 == f16716f) {
                            return m25511a(s, "TPE1", qVar);
                        }
                        if (i2 == f16717g) {
                            return m25511a(s, "TSSE", qVar);
                        }
                        if (i2 == f16718h) {
                            return m25511a(s, "TALB", qVar);
                        }
                        if (i2 == f16721k) {
                            return m25511a(s, "USLT", qVar);
                        }
                        if (i2 == f16722l) {
                            return m25511a(s, "TCON", qVar);
                        }
                        if (i2 == f16725o) {
                            return m25511a(s, "TIT1", qVar);
                        }
                    }
                    return m25511a(s, "TCOM", qVar);
                }
                return m25511a(s, "TIT2", qVar);
            } else if (s == f16724n) {
                return m25506b(qVar);
            } else {
                if (s == f16726p) {
                    return m25507b(s, "TPOS", qVar);
                }
                if (s == f16727q) {
                    return m25507b(s, "TRCK", qVar);
                }
                if (s == f16728r) {
                    return m25510a(s, "TBPM", qVar, true, false);
                }
                if (s == f16729s) {
                    return m25510a(s, "TCMP", qVar, true, true);
                }
                if (s == f16723m) {
                    return m25505c(qVar);
                }
                if (s == f16730t) {
                    return m25511a(s, "TPE2", qVar);
                }
                if (s == f16731u) {
                    return m25511a(s, "TSOT", qVar);
                }
                if (s == f16732v) {
                    return m25511a(s, "TSO2", qVar);
                }
                if (s == f16733w) {
                    return m25511a(s, "TSOA", qVar);
                }
                if (s == f16734x) {
                    return m25511a(s, "TSOP", qVar);
                }
                if (s == f16735y) {
                    return m25511a(s, "TSOC", qVar);
                }
                if (s == f16736z) {
                    return m25510a(s, "ITUNESADVISORY", qVar, false, false);
                }
                if (s == f16705A) {
                    return m25510a(s, "ITUNESGAPLESS", qVar, false, true);
                }
                if (s == f16706B) {
                    return m25511a(s, "TVSHOWSORT", qVar);
                }
                if (s == f16707C) {
                    return m25511a(s, "TVSHOW", qVar);
                }
                if (s == f16708D) {
                    return m25508a(qVar, d);
                }
            }
            Log.d(f16711a, "Skipped unknown metadata entry: " + Atom.m25519c(s));
            return null;
        } finally {
            qVar.m22775c(d);
        }
    }

    /* renamed from: a */
    private static TextInformationFrame m25511a(int i, String str, ParsableByteArray qVar) {
        int s = qVar.m22756s();
        if (qVar.m22756s() == Atom.f16628aK) {
            qVar.m22773d(8);
            return new TextInformationFrame(str, null, qVar.m22769f(s - 16));
        }
        Log.w(f16711a, "Failed to parse text attribute: " + Atom.m25519c(i));
        return null;
    }

    /* renamed from: a */
    private static CommentFrame m25512a(int i, ParsableByteArray qVar) {
        int s = qVar.m22756s();
        if (qVar.m22756s() == Atom.f16628aK) {
            qVar.m22773d(8);
            String f = qVar.m22769f(s - 16);
            return new CommentFrame("und", f, f);
        }
        Log.w(f16711a, "Failed to parse comment attribute: " + Atom.m25519c(i));
        return null;
    }

    /* renamed from: a */
    private static Id3Frame m25510a(int i, String str, ParsableByteArray qVar, boolean z, boolean z2) {
        int d = m25504d(qVar);
        if (z2) {
            d = Math.min(1, d);
        }
        if (d < 0) {
            Log.w(f16711a, "Failed to parse uint8 attribute: " + Atom.m25519c(i));
            return null;
        } else if (z) {
            return new TextInformationFrame(str, null, Integer.toString(d));
        } else {
            return new CommentFrame("und", str, Integer.toString(d));
        }
    }

    /* renamed from: b */
    private static TextInformationFrame m25507b(int i, String str, ParsableByteArray qVar) {
        int s = qVar.m22756s();
        if (qVar.m22756s() == Atom.f16628aK && s >= 22) {
            qVar.m22773d(10);
            int i2 = qVar.m22766i();
            if (i2 > 0) {
                String str2 = "" + i2;
                int i3 = qVar.m22766i();
                if (i3 > 0) {
                    str2 = str2 + "/" + i3;
                }
                return new TextInformationFrame(str, null, str2);
            }
        }
        Log.w(f16711a, "Failed to parse index/count attribute: " + Atom.m25519c(i));
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0014  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static com.google.android.exoplayer2.metadata.id3.TextInformationFrame m25506b(com.google.android.exoplayer2.util.ParsableByteArray r3) {
        /*
            int r3 = m25504d(r3)
            r0 = 0
            if (r3 <= 0) goto L_0x0011
            java.lang.String[] r1 = com.google.android.exoplayer2.extractor.mp4.MetadataUtil.f16709E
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
            android.util.Log.w(r3, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.mp4.MetadataUtil.m25506b(com.google.android.exoplayer2.util.q):com.google.android.exoplayer2.metadata.id3.TextInformationFrame");
    }

    /* renamed from: c */
    private static ApicFrame m25505c(ParsableByteArray qVar) {
        int s = qVar.m22756s();
        if (qVar.m22756s() == Atom.f16628aK) {
            int b = Atom.m25520b(qVar.m22756s());
            String str = b == 13 ? "image/jpeg" : b == 14 ? "image/png" : null;
            if (str == null) {
                Log.w(f16711a, "Unrecognized cover art flags: " + b);
                return null;
            }
            qVar.m22773d(4);
            byte[] bArr = new byte[s - 16];
            qVar.m22779a(bArr, 0, bArr.length);
            return new ApicFrame(str, null, 3, bArr);
        }
        Log.w(f16711a, "Failed to parse cover art attribute");
        return null;
    }

    /* renamed from: a */
    private static Id3Frame m25508a(ParsableByteArray qVar, int i) {
        String str = null;
        String str2 = null;
        int i2 = -1;
        int i3 = -1;
        while (qVar.m22774d() < i) {
            int d = qVar.m22774d();
            int s = qVar.m22756s();
            int s2 = qVar.m22756s();
            qVar.m22773d(4);
            if (s2 == Atom.f16626aI) {
                str = qVar.m22769f(s - 12);
            } else if (s2 == Atom.f16627aJ) {
                str2 = qVar.m22769f(s - 12);
            } else {
                if (s2 == Atom.f16628aK) {
                    i2 = d;
                    i3 = s;
                }
                qVar.m22773d(s - 12);
            }
        }
        if (str == null || str2 == null || i2 == -1) {
            return null;
        }
        qVar.m22775c(i2);
        qVar.m22773d(16);
        return new InternalFrame(str, str2, qVar.m22769f(i3 - 16));
    }

    /* renamed from: d */
    private static int m25504d(ParsableByteArray qVar) {
        qVar.m22773d(4);
        if (qVar.m22756s() == Atom.f16628aK) {
            qVar.m22773d(8);
            return qVar.m22767h();
        }
        Log.w(f16711a, "Failed to parse uint8 attribute value");
        return -1;
    }
}
