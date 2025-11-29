package com.google.android.exoplayer2.extractor.mp4;

import android.util.Log;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.ApicFrame;
import com.google.android.exoplayer2.metadata.id3.CommentFrame;
import com.google.android.exoplayer2.metadata.id3.Id3Frame;
import com.google.android.exoplayer2.metadata.id3.InternalFrame;
import com.google.android.exoplayer2.metadata.id3.TextInformationFrame;
import com.google.android.exoplayer2.util.C2493ab;
import com.google.android.exoplayer2.util.ParsableByteArray;

/* renamed from: com.google.android.exoplayer2.extractor.mp4.d */
/* loaded from: classes.dex */
final class MetadataUtil {

    /* renamed from: F */
    private static final String f14684F = "und";

    /* renamed from: a */
    private static final String f14685a = "MetadataUtil";

    /* renamed from: b */
    private static final int f14686b = C2493ab.m20321h("nam");

    /* renamed from: c */
    private static final int f14687c = C2493ab.m20321h("trk");

    /* renamed from: d */
    private static final int f14688d = C2493ab.m20321h("cmt");

    /* renamed from: e */
    private static final int f14689e = C2493ab.m20321h("day");

    /* renamed from: f */
    private static final int f14690f = C2493ab.m20321h("ART");

    /* renamed from: g */
    private static final int f14691g = C2493ab.m20321h("too");

    /* renamed from: h */
    private static final int f14692h = C2493ab.m20321h("alb");

    /* renamed from: i */
    private static final int f14693i = C2493ab.m20321h("com");

    /* renamed from: j */
    private static final int f14694j = C2493ab.m20321h("wrt");

    /* renamed from: k */
    private static final int f14695k = C2493ab.m20321h("lyr");

    /* renamed from: l */
    private static final int f14696l = C2493ab.m20321h("gen");

    /* renamed from: m */
    private static final int f14697m = C2493ab.m20321h("covr");

    /* renamed from: n */
    private static final int f14698n = C2493ab.m20321h("gnre");

    /* renamed from: o */
    private static final int f14699o = C2493ab.m20321h("grp");

    /* renamed from: p */
    private static final int f14700p = C2493ab.m20321h("disk");

    /* renamed from: q */
    private static final int f14701q = C2493ab.m20321h("trkn");

    /* renamed from: r */
    private static final int f14702r = C2493ab.m20321h("tmpo");

    /* renamed from: s */
    private static final int f14703s = C2493ab.m20321h("cpil");

    /* renamed from: t */
    private static final int f14704t = C2493ab.m20321h("aART");

    /* renamed from: u */
    private static final int f14705u = C2493ab.m20321h("sonm");

    /* renamed from: v */
    private static final int f14706v = C2493ab.m20321h("soal");

    /* renamed from: w */
    private static final int f14707w = C2493ab.m20321h("soar");

    /* renamed from: x */
    private static final int f14708x = C2493ab.m20321h("soaa");

    /* renamed from: y */
    private static final int f14709y = C2493ab.m20321h("soco");

    /* renamed from: z */
    private static final int f14710z = C2493ab.m20321h("rtng");

    /* renamed from: A */
    private static final int f14679A = C2493ab.m20321h("pgap");

    /* renamed from: B */
    private static final int f14680B = C2493ab.m20321h("sosn");

    /* renamed from: C */
    private static final int f14681C = C2493ab.m20321h("tvsh");

    /* renamed from: D */
    private static final int f14682D = C2493ab.m20321h(InternalFrame.f15448a);

    /* renamed from: E */
    private static final String[] f14683E = {"Blues", "Classic Rock", "Country", "Dance", "Disco", "Funk", "Grunge", "Hip-Hop", "Jazz", "Metal", "New Age", "Oldies", "Other", "Pop", "R&B", "Rap", "Reggae", "Rock", "Techno", "Industrial", "Alternative", "Ska", "Death Metal", "Pranks", "Soundtrack", "Euro-Techno", "Ambient", "Trip-Hop", "Vocal", "Jazz+Funk", "Fusion", "Trance", "Classical", "Instrumental", "Acid", "House", "Game", "Sound Clip", "Gospel", "Noise", "AlternRock", "Bass", "Soul", "Punk", "Space", "Meditative", "Instrumental Pop", "Instrumental Rock", "Ethnic", "Gothic", "Darkwave", "Techno-Industrial", "Electronic", "Pop-Folk", "Eurodance", "Dream", "Southern Rock", "Comedy", "Cult", "Gangsta", "Top 40", "Christian Rap", "Pop/Funk", "Jungle", "Native American", "Cabaret", "New Wave", "Psychadelic", "Rave", "Showtunes", "Trailer", "Lo-Fi", "Tribal", "Acid Punk", "Acid Jazz", "Polka", "Retro", "Musical", "Rock & Roll", "Hard Rock", "Folk", "Folk-Rock", "National Folk", "Swing", "Fast Fusion", "Bebob", "Latin", "Revival", "Celtic", "Bluegrass", "Avantgarde", "Gothic Rock", "Progressive Rock", "Psychedelic Rock", "Symphonic Rock", "Slow Rock", "Big Band", "Chorus", "Easy Listening", "Acoustic", "Humour", "Speech", "Chanson", "Opera", "Chamber Music", "Sonata", "Symphony", "Booty Bass", "Primus", "Porn Groove", "Satire", "Slow Jam", "Club", "Tango", "Samba", "Folklore", "Ballad", "Power Ballad", "Rhythmic Soul", "Freestyle", "Duet", "Punk Rock", "Drum Solo", "A capella", "Euro-House", "Dance Hall", "Goa", "Drum & Bass", "Club-House", "Hardcore", "Terror", "Indie", "BritPop", "Negerpunk", "Polsk Punk", "Beat", "Christian Gangsta Rap", "Heavy Metal", "Black Metal", "Crossover", "Contemporary Christian", "Christian Rock", "Merengue", "Salsa", "Thrash Metal", "Anime", "Jpop", "Synthpop"};

    private MetadataUtil() {
    }

    /* renamed from: a */
    public static Metadata.Entry m22924a(ParsableByteArray qVar) {
        int d = qVar.m20189d() + qVar.m20171s();
        int s = qVar.m20171s();
        int i = (s >> 24) & 255;
        try {
            if (i == 169 || i == 65533) {
                int i2 = 16777215 & s;
                if (i2 == f14688d) {
                    return m22927a(s, qVar);
                }
                if (!(i2 == f14686b || i2 == f14687c)) {
                    if (!(i2 == f14693i || i2 == f14694j)) {
                        if (i2 == f14689e) {
                            return m22926a(s, "TDRC", qVar);
                        }
                        if (i2 == f14690f) {
                            return m22926a(s, "TPE1", qVar);
                        }
                        if (i2 == f14691g) {
                            return m22926a(s, "TSSE", qVar);
                        }
                        if (i2 == f14692h) {
                            return m22926a(s, "TALB", qVar);
                        }
                        if (i2 == f14695k) {
                            return m22926a(s, "USLT", qVar);
                        }
                        if (i2 == f14696l) {
                            return m22926a(s, "TCON", qVar);
                        }
                        if (i2 == f14699o) {
                            return m22926a(s, "TIT1", qVar);
                        }
                    }
                    return m22926a(s, "TCOM", qVar);
                }
                return m22926a(s, "TIT2", qVar);
            } else if (s == f14698n) {
                return m22921b(qVar);
            } else {
                if (s == f14700p) {
                    return m22922b(s, "TPOS", qVar);
                }
                if (s == f14701q) {
                    return m22922b(s, "TRCK", qVar);
                }
                if (s == f14702r) {
                    return m22925a(s, "TBPM", qVar, true, false);
                }
                if (s == f14703s) {
                    return m22925a(s, "TCMP", qVar, true, true);
                }
                if (s == f14697m) {
                    return m22920c(qVar);
                }
                if (s == f14704t) {
                    return m22926a(s, "TPE2", qVar);
                }
                if (s == f14705u) {
                    return m22926a(s, "TSOT", qVar);
                }
                if (s == f14706v) {
                    return m22926a(s, "TSO2", qVar);
                }
                if (s == f14707w) {
                    return m22926a(s, "TSOA", qVar);
                }
                if (s == f14708x) {
                    return m22926a(s, "TSOP", qVar);
                }
                if (s == f14709y) {
                    return m22926a(s, "TSOC", qVar);
                }
                if (s == f14710z) {
                    return m22925a(s, "ITUNESADVISORY", qVar, false, false);
                }
                if (s == f14679A) {
                    return m22925a(s, "ITUNESGAPLESS", qVar, false, true);
                }
                if (s == f14680B) {
                    return m22926a(s, "TVSHOWSORT", qVar);
                }
                if (s == f14681C) {
                    return m22926a(s, "TVSHOW", qVar);
                }
                if (s == f14682D) {
                    return m22923a(qVar, d);
                }
            }
            Log.d(f14685a, "Skipped unknown metadata entry: " + Atom.m22934c(s));
            return null;
        } finally {
            qVar.m20190c(d);
        }
    }

    /* renamed from: a */
    private static TextInformationFrame m22926a(int i, String str, ParsableByteArray qVar) {
        int s = qVar.m20171s();
        if (qVar.m20171s() == Atom.f14602aK) {
            qVar.m20188d(8);
            return new TextInformationFrame(str, null, qVar.m20184f(s - 16));
        }
        Log.w(f14685a, "Failed to parse text attribute: " + Atom.m22934c(i));
        return null;
    }

    /* renamed from: a */
    private static CommentFrame m22927a(int i, ParsableByteArray qVar) {
        int s = qVar.m20171s();
        if (qVar.m20171s() == Atom.f14602aK) {
            qVar.m20188d(8);
            String f = qVar.m20184f(s - 16);
            return new CommentFrame("und", f, f);
        }
        Log.w(f14685a, "Failed to parse comment attribute: " + Atom.m22934c(i));
        return null;
    }

    /* renamed from: a */
    private static Id3Frame m22925a(int i, String str, ParsableByteArray qVar, boolean z, boolean z2) {
        int d = m22919d(qVar);
        if (z2) {
            d = Math.min(1, d);
        }
        if (d < 0) {
            Log.w(f14685a, "Failed to parse uint8 attribute: " + Atom.m22934c(i));
            return null;
        } else if (z) {
            return new TextInformationFrame(str, null, Integer.toString(d));
        } else {
            return new CommentFrame("und", str, Integer.toString(d));
        }
    }

    /* renamed from: b */
    private static TextInformationFrame m22922b(int i, String str, ParsableByteArray qVar) {
        int s = qVar.m20171s();
        if (qVar.m20171s() == Atom.f14602aK && s >= 22) {
            qVar.m20188d(10);
            int i2 = qVar.m20181i();
            if (i2 > 0) {
                String str2 = "" + i2;
                int i3 = qVar.m20181i();
                if (i3 > 0) {
                    str2 = str2 + "/" + i3;
                }
                return new TextInformationFrame(str, null, str2);
            }
        }
        Log.w(f14685a, "Failed to parse index/count attribute: " + Atom.m22934c(i));
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0014  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static com.google.android.exoplayer2.metadata.id3.TextInformationFrame m22921b(com.google.android.exoplayer2.util.ParsableByteArray r3) {
        /*
            int r3 = m22919d(r3)
            r0 = 0
            if (r3 <= 0) goto L_0x0011
            java.lang.String[] r1 = com.google.android.exoplayer2.extractor.mp4.MetadataUtil.f14683E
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.mp4.MetadataUtil.m22921b(com.google.android.exoplayer2.util.q):com.google.android.exoplayer2.metadata.id3.TextInformationFrame");
    }

    /* renamed from: c */
    private static ApicFrame m22920c(ParsableByteArray qVar) {
        int s = qVar.m20171s();
        if (qVar.m20171s() == Atom.f14602aK) {
            int b = Atom.m22935b(qVar.m20171s());
            String str = b == 13 ? "image/jpeg" : b == 14 ? "image/png" : null;
            if (str == null) {
                Log.w(f14685a, "Unrecognized cover art flags: " + b);
                return null;
            }
            qVar.m20188d(4);
            byte[] bArr = new byte[s - 16];
            qVar.m20194a(bArr, 0, bArr.length);
            return new ApicFrame(str, null, 3, bArr);
        }
        Log.w(f14685a, "Failed to parse cover art attribute");
        return null;
    }

    /* renamed from: a */
    private static Id3Frame m22923a(ParsableByteArray qVar, int i) {
        String str = null;
        String str2 = null;
        int i2 = -1;
        int i3 = -1;
        while (qVar.m20189d() < i) {
            int d = qVar.m20189d();
            int s = qVar.m20171s();
            int s2 = qVar.m20171s();
            qVar.m20188d(4);
            if (s2 == Atom.f14600aI) {
                str = qVar.m20184f(s - 12);
            } else if (s2 == Atom.f14601aJ) {
                str2 = qVar.m20184f(s - 12);
            } else {
                if (s2 == Atom.f14602aK) {
                    i2 = d;
                    i3 = s;
                }
                qVar.m20188d(s - 12);
            }
        }
        if (str == null || str2 == null || i2 == -1) {
            return null;
        }
        qVar.m20190c(i2);
        qVar.m20188d(16);
        return new InternalFrame(str, str2, qVar.m20184f(i3 - 16));
    }

    /* renamed from: d */
    private static int m22919d(ParsableByteArray qVar) {
        qVar.m20188d(4);
        if (qVar.m20171s() == Atom.f14602aK) {
            qVar.m20188d(8);
            return qVar.m20182h();
        }
        Log.w(f14685a, "Failed to parse uint8 attribute value");
        return -1;
    }
}
