package com.google.android.exoplayer2.extractor.mp4;

import android.util.Log;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.ApicFrame;
import com.google.android.exoplayer2.metadata.id3.CommentFrame;
import com.google.android.exoplayer2.metadata.id3.Id3Frame;
import com.google.android.exoplayer2.metadata.id3.InternalFrame;
import com.google.android.exoplayer2.metadata.id3.TextInformationFrame;
import com.google.android.exoplayer2.util.b0;
import com.google.android.exoplayer2.util.q;

/* compiled from: MetadataUtil.java */
/* loaded from: classes.dex */
final class d {
    private static final String F = "und";

    /* renamed from: a  reason: collision with root package name */
    private static final String f4797a = "MetadataUtil";

    /* renamed from: b  reason: collision with root package name */
    private static final int f4798b = b0.d("nam");

    /* renamed from: c  reason: collision with root package name */
    private static final int f4799c = b0.d("trk");

    /* renamed from: d  reason: collision with root package name */
    private static final int f4800d = b0.d("cmt");
    private static final int e = b0.d("day");
    private static final int f = b0.d("ART");
    private static final int g = b0.d("too");
    private static final int h = b0.d("alb");
    private static final int i = b0.d("com");
    private static final int j = b0.d("wrt");
    private static final int k = b0.d("lyr");
    private static final int l = b0.d("gen");
    private static final int m = b0.d("covr");
    private static final int n = b0.d("gnre");
    private static final int o = b0.d("grp");
    private static final int p = b0.d("disk");
    private static final int q = b0.d("trkn");
    private static final int r = b0.d("tmpo");
    private static final int s = b0.d("cpil");
    private static final int t = b0.d("aART");
    private static final int u = b0.d("sonm");
    private static final int v = b0.d("soal");
    private static final int w = b0.d("soar");
    private static final int x = b0.d("soaa");
    private static final int y = b0.d("soco");
    private static final int z = b0.d("rtng");
    private static final int A = b0.d("pgap");
    private static final int B = b0.d("sosn");
    private static final int C = b0.d("tvsh");
    private static final int D = b0.d(InternalFrame.s0);
    private static final String[] E = {"Blues", "Classic Rock", "Country", "Dance", "Disco", "Funk", "Grunge", "Hip-Hop", "Jazz", "Metal", "New Age", "Oldies", "Other", "Pop", "R&B", "Rap", "Reggae", "Rock", "Techno", "Industrial", "Alternative", "Ska", "Death Metal", "Pranks", "Soundtrack", "Euro-Techno", "Ambient", "Trip-Hop", "Vocal", "Jazz+Funk", "Fusion", "Trance", "Classical", "Instrumental", "Acid", "House", "Game", "Sound Clip", "Gospel", "Noise", "AlternRock", "Bass", "Soul", "Punk", "Space", "Meditative", "Instrumental Pop", "Instrumental Rock", "Ethnic", "Gothic", "Darkwave", "Techno-Industrial", "Electronic", "Pop-Folk", "Eurodance", "Dream", "Southern Rock", "Comedy", "Cult", "Gangsta", "Top 40", "Christian Rap", "Pop/Funk", "Jungle", "Native American", "Cabaret", "New Wave", "Psychadelic", "Rave", "Showtunes", "Trailer", "Lo-Fi", "Tribal", "Acid Punk", "Acid Jazz", "Polka", "Retro", "Musical", "Rock & Roll", "Hard Rock", "Folk", "Folk-Rock", "National Folk", "Swing", "Fast Fusion", "Bebob", "Latin", "Revival", "Celtic", "Bluegrass", "Avantgarde", "Gothic Rock", "Progressive Rock", "Psychedelic Rock", "Symphonic Rock", "Slow Rock", "Big Band", "Chorus", "Easy Listening", "Acoustic", "Humour", "Speech", "Chanson", "Opera", "Chamber Music", "Sonata", "Symphony", "Booty Bass", "Primus", "Porn Groove", "Satire", "Slow Jam", "Club", "Tango", "Samba", "Folklore", "Ballad", "Power Ballad", "Rhythmic Soul", "Freestyle", "Duet", "Punk Rock", "Drum Solo", "A capella", "Euro-House", "Dance Hall", "Goa", "Drum & Bass", "Club-House", "Hardcore", "Terror", "Indie", "BritPop", "Negerpunk", "Polsk Punk", "Beat", "Christian Gangsta Rap", "Heavy Metal", "Black Metal", "Crossover", "Contemporary Christian", "Christian Rock", "Merengue", "Salsa", "Thrash Metal", "Anime", "Jpop", "Synthpop"};

    private d() {
    }

    private static CommentFrame a(int i2, q qVar) {
        int i3 = qVar.i();
        if (qVar.i() == a.L0) {
            qVar.f(8);
            String a2 = qVar.a(i3 - 16);
            return new CommentFrame("und", a2, a2);
        }
        Log.w(f4797a, "Failed to parse comment attribute: " + a.a(i2));
        return null;
    }

    public static Metadata.Entry b(q qVar) {
        int c2 = qVar.c() + qVar.i();
        int i2 = qVar.i();
        int i3 = (i2 >> 24) & 255;
        try {
            if (i3 == 169 || i3 == 65533) {
                int i4 = 16777215 & i2;
                if (i4 == f4800d) {
                    return a(i2, qVar);
                }
                if (!(i4 == f4798b || i4 == f4799c)) {
                    if (!(i4 == i || i4 == j)) {
                        if (i4 == e) {
                            return b(i2, "TDRC", qVar);
                        }
                        if (i4 == f) {
                            return b(i2, "TPE1", qVar);
                        }
                        if (i4 == g) {
                            return b(i2, "TSSE", qVar);
                        }
                        if (i4 == h) {
                            return b(i2, "TALB", qVar);
                        }
                        if (i4 == k) {
                            return b(i2, "USLT", qVar);
                        }
                        if (i4 == l) {
                            return b(i2, "TCON", qVar);
                        }
                        if (i4 == o) {
                            return b(i2, "TIT1", qVar);
                        }
                    }
                    return b(i2, "TCOM", qVar);
                }
                return b(i2, "TIT2", qVar);
            } else if (i2 == n) {
                return c(qVar);
            } else {
                if (i2 == p) {
                    return a(i2, "TPOS", qVar);
                }
                if (i2 == q) {
                    return a(i2, "TRCK", qVar);
                }
                if (i2 == r) {
                    return a(i2, "TBPM", qVar, true, false);
                }
                if (i2 == s) {
                    return a(i2, "TCMP", qVar, true, true);
                }
                if (i2 == m) {
                    return a(qVar);
                }
                if (i2 == t) {
                    return b(i2, "TPE2", qVar);
                }
                if (i2 == u) {
                    return b(i2, "TSOT", qVar);
                }
                if (i2 == v) {
                    return b(i2, "TSO2", qVar);
                }
                if (i2 == w) {
                    return b(i2, "TSOA", qVar);
                }
                if (i2 == x) {
                    return b(i2, "TSOP", qVar);
                }
                if (i2 == y) {
                    return b(i2, "TSOC", qVar);
                }
                if (i2 == z) {
                    return a(i2, "ITUNESADVISORY", qVar, false, false);
                }
                if (i2 == A) {
                    return a(i2, "ITUNESGAPLESS", qVar, false, true);
                }
                if (i2 == B) {
                    return b(i2, "TVSHOWSORT", qVar);
                }
                if (i2 == C) {
                    return b(i2, "TVSHOW", qVar);
                }
                if (i2 == D) {
                    return a(qVar, c2);
                }
            }
            Log.d(f4797a, "Skipped unknown metadata entry: " + a.a(i2));
            return null;
        } finally {
            qVar.e(c2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static com.google.android.exoplayer2.metadata.id3.TextInformationFrame c(com.google.android.exoplayer2.util.q r3) {
        /*
            int r3 = d(r3)
            r0 = 0
            if (r3 <= 0) goto L_0x0011
            java.lang.String[] r1 = com.google.android.exoplayer2.extractor.mp4.d.E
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.mp4.d.c(com.google.android.exoplayer2.util.q):com.google.android.exoplayer2.metadata.id3.TextInformationFrame");
    }

    private static int d(q qVar) {
        qVar.f(4);
        if (qVar.i() == a.L0) {
            qVar.f(8);
            return qVar.x();
        }
        Log.w(f4797a, "Failed to parse uint8 attribute value");
        return -1;
    }

    private static Id3Frame a(int i2, String str, q qVar, boolean z2, boolean z3) {
        int d2 = d(qVar);
        if (z3) {
            d2 = Math.min(1, d2);
        }
        if (d2 < 0) {
            Log.w(f4797a, "Failed to parse uint8 attribute: " + a.a(i2));
            return null;
        } else if (z2) {
            return new TextInformationFrame(str, null, Integer.toString(d2));
        } else {
            return new CommentFrame("und", str, Integer.toString(d2));
        }
    }

    private static TextInformationFrame a(int i2, String str, q qVar) {
        int i3 = qVar.i();
        if (qVar.i() == a.L0 && i3 >= 22) {
            qVar.f(10);
            int D2 = qVar.D();
            if (D2 > 0) {
                String str2 = "" + D2;
                int D3 = qVar.D();
                if (D3 > 0) {
                    str2 = str2 + "/" + D3;
                }
                return new TextInformationFrame(str, null, str2);
            }
        }
        Log.w(f4797a, "Failed to parse index/count attribute: " + a.a(i2));
        return null;
    }

    private static ApicFrame a(q qVar) {
        int i2 = qVar.i();
        if (qVar.i() == a.L0) {
            int b2 = a.b(qVar.i());
            String str = b2 == 13 ? "image/jpeg" : b2 == 14 ? "image/png" : null;
            if (str == null) {
                Log.w(f4797a, "Unrecognized cover art flags: " + b2);
                return null;
            }
            qVar.f(4);
            byte[] bArr = new byte[i2 - 16];
            qVar.a(bArr, 0, bArr.length);
            return new ApicFrame(str, null, 3, bArr);
        }
        Log.w(f4797a, "Failed to parse cover art attribute");
        return null;
    }

    private static Id3Frame a(q qVar, int i2) {
        String str = null;
        String str2 = null;
        int i3 = -1;
        int i4 = -1;
        while (qVar.c() < i2) {
            int c2 = qVar.c();
            int i5 = qVar.i();
            int i6 = qVar.i();
            qVar.f(4);
            if (i6 == a.J0) {
                str = qVar.a(i5 - 12);
            } else if (i6 == a.K0) {
                str2 = qVar.a(i5 - 12);
            } else {
                if (i6 == a.L0) {
                    i3 = c2;
                    i4 = i5;
                }
                qVar.f(i5 - 12);
            }
        }
        if (str == null || str2 == null || i3 == -1) {
            return null;
        }
        qVar.e(i3);
        qVar.f(16);
        return new InternalFrame(str, str2, qVar.a(i4 - 16));
    }

    private static TextInformationFrame b(int i2, String str, q qVar) {
        int i3 = qVar.i();
        if (qVar.i() == a.L0) {
            qVar.f(8);
            return new TextInformationFrame(str, null, qVar.a(i3 - 16));
        }
        Log.w(f4797a, "Failed to parse text attribute: " + a.a(i2));
        return null;
    }
}
