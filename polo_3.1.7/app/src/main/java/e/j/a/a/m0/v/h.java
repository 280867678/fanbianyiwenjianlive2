package e.j.a.a.m0.v;

import android.support.annotation.Nullable;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.ApicFrame;
import com.google.android.exoplayer2.metadata.id3.CommentFrame;
import com.google.android.exoplayer2.metadata.id3.Id3Frame;
import com.google.android.exoplayer2.metadata.id3.InternalFrame;
import com.google.android.exoplayer2.metadata.id3.TextInformationFrame;
import com.slzhibo.library.utils.ConstantUtils;
import e.j.a.a.w0.i0;
import e.j.a.a.w0.o;
import e.j.a.a.w0.v;

/* compiled from: MetadataUtil.java */
/* loaded from: classes.dex */
public final class h {

    /* renamed from: a  reason: collision with root package name */
    public static final int f9419a = i0.b("nam");

    /* renamed from: b  reason: collision with root package name */
    public static final int f9420b = i0.b("trk");

    /* renamed from: c  reason: collision with root package name */
    public static final int f9421c = i0.b("cmt");

    /* renamed from: d  reason: collision with root package name */
    public static final int f9422d = i0.b(ConstantUtils.TOP_DAY);

    /* renamed from: e  reason: collision with root package name */
    public static final int f9423e = i0.b("ART");

    /* renamed from: f  reason: collision with root package name */
    public static final int f9424f = i0.b("too");

    /* renamed from: g  reason: collision with root package name */
    public static final int f9425g = i0.b("alb");

    /* renamed from: h  reason: collision with root package name */
    public static final int f9426h = i0.b("com");

    /* renamed from: i  reason: collision with root package name */
    public static final int f9427i = i0.b("wrt");
    public static final int j = i0.b("lyr");
    public static final int k = i0.b("gen");
    public static final int l = i0.b("covr");
    public static final int m = i0.b("gnre");
    public static final int n = i0.b("grp");
    public static final int o = i0.b("disk");
    public static final int p = i0.b("trkn");
    public static final int q = i0.b("tmpo");
    public static final int r = i0.b("cpil");
    public static final int s = i0.b("aART");
    public static final int t = i0.b("sonm");
    public static final int u = i0.b("soal");
    public static final int v = i0.b("soar");
    public static final int w = i0.b("soaa");
    public static final int x = i0.b("soco");
    public static final int y = i0.b("rtng");
    public static final int z = i0.b("pgap");
    public static final int A = i0.b("sosn");
    public static final int B = i0.b("tvsh");
    public static final int C = i0.b("----");
    public static final String[] D = {"Blues", "Classic Rock", "Country", "Dance", "Disco", "Funk", "Grunge", "Hip-Hop", "Jazz", "Metal", "New Age", "Oldies", "Other", "Pop", "R&B", "Rap", "Reggae", "Rock", "Techno", "Industrial", "Alternative", "Ska", "Death Metal", "Pranks", "Soundtrack", "Euro-Techno", "Ambient", "Trip-Hop", "Vocal", "Jazz+Funk", "Fusion", "Trance", "Classical", "Instrumental", "Acid", "House", "Game", "Sound Clip", "Gospel", "Noise", "AlternRock", "Bass", "Soul", "Punk", "Space", "Meditative", "Instrumental Pop", "Instrumental Rock", "Ethnic", "Gothic", "Darkwave", "Techno-Industrial", "Electronic", "Pop-Folk", "Eurodance", "Dream", "Southern Rock", "Comedy", "Cult", "Gangsta", "Top 40", "Christian Rap", "Pop/Funk", "Jungle", "Native American", "Cabaret", "New Wave", "Psychadelic", "Rave", "Showtunes", "Trailer", "Lo-Fi", "Tribal", "Acid Punk", "Acid Jazz", "Polka", "Retro", "Musical", "Rock & Roll", "Hard Rock", "Folk", "Folk-Rock", "National Folk", "Swing", "Fast Fusion", "Bebob", "Latin", "Revival", "Celtic", "Bluegrass", "Avantgarde", "Gothic Rock", "Progressive Rock", "Psychedelic Rock", "Symphonic Rock", "Slow Rock", "Big Band", "Chorus", "Easy Listening", "Acoustic", "Humour", "Speech", "Chanson", "Opera", "Chamber Music", "Sonata", "Symphony", "Booty Bass", "Primus", "Porn Groove", "Satire", "Slow Jam", "Club", "Tango", "Samba", "Folklore", "Ballad", "Power Ballad", "Rhythmic Soul", "Freestyle", "Duet", "Punk Rock", "Drum Solo", "A capella", "Euro-House", "Dance Hall", "Goa", "Drum & Bass", "Club-House", "Hardcore", "Terror", "Indie", "BritPop", "Negerpunk", "Polsk Punk", "Beat", "Christian Gangsta Rap", "Heavy Metal", "Black Metal", "Crossover", "Contemporary Christian", "Christian Rock", "Merengue", "Salsa", "Thrash Metal", "Anime", "Jpop", "Synthpop"};

    @Nullable
    public static CommentFrame a(int i2, v vVar) {
        int i3 = vVar.i();
        if (vVar.i() == c.F0) {
            vVar.f(8);
            String a2 = vVar.a(i3 - 16);
            return new CommentFrame("und", a2, a2);
        }
        o.d("MetadataUtil", "Failed to parse comment attribute: " + c.a(i2));
        return null;
    }

    @Nullable
    public static Metadata.Entry b(v vVar) {
        int c2 = vVar.c() + vVar.i();
        int i2 = vVar.i();
        int i3 = (i2 >> 24) & 255;
        try {
            if (i3 == 169 || i3 == 65533) {
                int i4 = 16777215 & i2;
                if (i4 == f9421c) {
                    return a(i2, vVar);
                }
                if (!(i4 == f9419a || i4 == f9420b)) {
                    if (!(i4 == f9426h || i4 == f9427i)) {
                        if (i4 == f9422d) {
                            return b(i2, "TDRC", vVar);
                        }
                        if (i4 == f9423e) {
                            return b(i2, "TPE1", vVar);
                        }
                        if (i4 == f9424f) {
                            return b(i2, "TSSE", vVar);
                        }
                        if (i4 == f9425g) {
                            return b(i2, "TALB", vVar);
                        }
                        if (i4 == j) {
                            return b(i2, "USLT", vVar);
                        }
                        if (i4 == k) {
                            return b(i2, "TCON", vVar);
                        }
                        if (i4 == n) {
                            return b(i2, "TIT1", vVar);
                        }
                    }
                    return b(i2, "TCOM", vVar);
                }
                return b(i2, "TIT2", vVar);
            } else if (i2 == m) {
                return c(vVar);
            } else {
                if (i2 == o) {
                    return a(i2, "TPOS", vVar);
                }
                if (i2 == p) {
                    return a(i2, "TRCK", vVar);
                }
                if (i2 == q) {
                    return a(i2, "TBPM", vVar, true, false);
                }
                if (i2 == r) {
                    return a(i2, "TCMP", vVar, true, true);
                }
                if (i2 == l) {
                    return a(vVar);
                }
                if (i2 == s) {
                    return b(i2, "TPE2", vVar);
                }
                if (i2 == t) {
                    return b(i2, "TSOT", vVar);
                }
                if (i2 == u) {
                    return b(i2, "TSO2", vVar);
                }
                if (i2 == v) {
                    return b(i2, "TSOA", vVar);
                }
                if (i2 == w) {
                    return b(i2, "TSOP", vVar);
                }
                if (i2 == x) {
                    return b(i2, "TSOC", vVar);
                }
                if (i2 == y) {
                    return a(i2, "ITUNESADVISORY", vVar, false, false);
                }
                if (i2 == z) {
                    return a(i2, "ITUNESGAPLESS", vVar, false, true);
                }
                if (i2 == A) {
                    return b(i2, "TVSHOWSORT", vVar);
                }
                if (i2 == B) {
                    return b(i2, "TVSHOW", vVar);
                }
                if (i2 == C) {
                    return a(vVar, c2);
                }
            }
            o.a("MetadataUtil", "Skipped unknown metadata entry: " + c.a(i2));
            return null;
        } finally {
            vVar.e(c2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0014  */
    @android.support.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.android.exoplayer2.metadata.id3.TextInformationFrame c(e.j.a.a.w0.v r3) {
        /*
            int r3 = d(r3)
            r0 = 0
            if (r3 <= 0) goto L_0x0011
            java.lang.String[] r1 = e.j.a.a.m0.v.h.D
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
            e.j.a.a.w0.o.d(r3, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: e.j.a.a.m0.v.h.c(e.j.a.a.w0.v):com.google.android.exoplayer2.metadata.id3.TextInformationFrame");
    }

    public static int d(v vVar) {
        vVar.f(4);
        if (vVar.i() == c.F0) {
            vVar.f(8);
            return vVar.u();
        }
        o.d("MetadataUtil", "Failed to parse uint8 attribute value");
        return -1;
    }

    @Nullable
    public static Id3Frame a(int i2, String str, v vVar, boolean z2, boolean z3) {
        int d2 = d(vVar);
        if (z3) {
            d2 = Math.min(1, d2);
        }
        if (d2 < 0) {
            o.d("MetadataUtil", "Failed to parse uint8 attribute: " + c.a(i2));
            return null;
        } else if (z2) {
            return new TextInformationFrame(str, null, Integer.toString(d2));
        } else {
            return new CommentFrame("und", str, Integer.toString(d2));
        }
    }

    @Nullable
    public static TextInformationFrame a(int i2, String str, v vVar) {
        int i3 = vVar.i();
        if (vVar.i() == c.F0 && i3 >= 22) {
            vVar.f(10);
            int A2 = vVar.A();
            if (A2 > 0) {
                String str2 = "" + A2;
                int A3 = vVar.A();
                if (A3 > 0) {
                    str2 = str2 + "/" + A3;
                }
                return new TextInformationFrame(str, null, str2);
            }
        }
        o.d("MetadataUtil", "Failed to parse index/count attribute: " + c.a(i2));
        return null;
    }

    @Nullable
    public static ApicFrame a(v vVar) {
        int i2 = vVar.i();
        if (vVar.i() == c.F0) {
            int b2 = c.b(vVar.i());
            String str = b2 == 13 ? "image/jpeg" : b2 == 14 ? "image/png" : null;
            if (str == null) {
                o.d("MetadataUtil", "Unrecognized cover art flags: " + b2);
                return null;
            }
            vVar.f(4);
            byte[] bArr = new byte[i2 - 16];
            vVar.a(bArr, 0, bArr.length);
            return new ApicFrame(str, null, 3, bArr);
        }
        o.d("MetadataUtil", "Failed to parse cover art attribute");
        return null;
    }

    @Nullable
    public static Id3Frame a(v vVar, int i2) {
        String str = null;
        String str2 = null;
        int i3 = -1;
        int i4 = -1;
        while (vVar.c() < i2) {
            int c2 = vVar.c();
            int i5 = vVar.i();
            int i6 = vVar.i();
            vVar.f(4);
            if (i6 == c.D0) {
                str = vVar.a(i5 - 12);
            } else if (i6 == c.E0) {
                str2 = vVar.a(i5 - 12);
            } else {
                if (i6 == c.F0) {
                    i3 = c2;
                    i4 = i5;
                }
                vVar.f(i5 - 12);
            }
        }
        if (str == null || str2 == null || i3 == -1) {
            return null;
        }
        vVar.e(i3);
        vVar.f(16);
        return new InternalFrame(str, str2, vVar.a(i4 - 16));
    }

    @Nullable
    public static TextInformationFrame b(int i2, String str, v vVar) {
        int i3 = vVar.i();
        if (vVar.i() == c.F0) {
            vVar.f(8);
            return new TextInformationFrame(str, null, vVar.a(i3 - 16));
        }
        o.d("MetadataUtil", "Failed to parse text attribute: " + c.a(i2));
        return null;
    }
}
