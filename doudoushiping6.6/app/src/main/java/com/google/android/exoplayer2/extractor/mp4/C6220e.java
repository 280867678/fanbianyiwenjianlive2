package com.google.android.exoplayer2.extractor.mp4;

import android.util.Log;
import co.tinode.tinodesdk.Tinode;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.ApicFrame;
import com.google.android.exoplayer2.metadata.id3.CommentFrame;
import com.google.android.exoplayer2.metadata.id3.Id3Frame;
import com.google.android.exoplayer2.metadata.id3.InternalFrame;
import com.google.android.exoplayer2.metadata.id3.TextInformationFrame;
import com.google.android.exoplayer2.util.C6812ad;
import com.google.android.exoplayer2.util.C6836r;
import com.p117c.p118a.p119a.C3829ap;
import com.p117c.p118a.p119a.C3919w;
import com.tomatolive.library.utils.ConstantUtils;
import org.eclipse.jetty.http.C20552k;
import org.fourthline.cling.support.model.dlna.DLNAProfiles;

/* renamed from: com.google.android.exoplayer2.extractor.mp4.e */
/* loaded from: classes4.dex */
final class C6220e {

    /* renamed from: F */
    private static final String f19182F = "und";

    /* renamed from: a */
    private static final String f19183a = "MetadataUtil";

    /* renamed from: b */
    private static final int f19184b = C6812ad.m47729h("nam");

    /* renamed from: c */
    private static final int f19185c = C6812ad.m47729h("trk");

    /* renamed from: d */
    private static final int f19186d = C6812ad.m47729h("cmt");

    /* renamed from: e */
    private static final int f19187e = C6812ad.m47729h(ConstantUtils.TOP_DAY);

    /* renamed from: f */
    private static final int f19188f = C6812ad.m47729h("ART");

    /* renamed from: g */
    private static final int f19189g = C6812ad.m47729h("too");

    /* renamed from: h */
    private static final int f19190h = C6812ad.m47729h("alb");

    /* renamed from: i */
    private static final int f19191i = C6812ad.m47729h("com");

    /* renamed from: j */
    private static final int f19192j = C6812ad.m47729h("wrt");

    /* renamed from: k */
    private static final int f19193k = C6812ad.m47729h("lyr");

    /* renamed from: l */
    private static final int f19194l = C6812ad.m47729h("gen");

    /* renamed from: m */
    private static final int f19195m = C6812ad.m47729h("covr");

    /* renamed from: n */
    private static final int f19196n = C6812ad.m47729h(C3919w.f11563a);

    /* renamed from: o */
    private static final int f19197o = C6812ad.m47729h(Tinode.TOPIC_GRP_PREFIX);

    /* renamed from: p */
    private static final int f19198p = C6812ad.m47729h("disk");

    /* renamed from: q */
    private static final int f19199q = C6812ad.m47729h("trkn");

    /* renamed from: r */
    private static final int f19200r = C6812ad.m47729h("tmpo");

    /* renamed from: s */
    private static final int f19201s = C6812ad.m47729h("cpil");

    /* renamed from: t */
    private static final int f19202t = C6812ad.m47729h("aART");

    /* renamed from: u */
    private static final int f19203u = C6812ad.m47729h("sonm");

    /* renamed from: v */
    private static final int f19204v = C6812ad.m47729h("soal");

    /* renamed from: w */
    private static final int f19205w = C6812ad.m47729h("soar");

    /* renamed from: x */
    private static final int f19206x = C6812ad.m47729h("soaa");

    /* renamed from: y */
    private static final int f19207y = C6812ad.m47729h("soco");

    /* renamed from: z */
    private static final int f19208z = C6812ad.m47729h(C3829ap.f11259a);

    /* renamed from: A */
    private static final int f19177A = C6812ad.m47729h("pgap");

    /* renamed from: B */
    private static final int f19178B = C6812ad.m47729h("sosn");

    /* renamed from: C */
    private static final int f19179C = C6812ad.m47729h("tvsh");

    /* renamed from: D */
    private static final int f19180D = C6812ad.m47729h(InternalFrame.f19601a);

    /* renamed from: E */
    private static final String[] f19181E = {"Blues", "Classic Rock", "Country", "Dance", "Disco", "Funk", "Grunge", "Hip-Hop", "Jazz", "Metal", "New Age", "Oldies", "Other", "Pop", "R&B", "Rap", "Reggae", "Rock", "Techno", "Industrial", "Alternative", "Ska", "Death Metal", "Pranks", "Soundtrack", "Euro-Techno", "Ambient", "Trip-Hop", "Vocal", "Jazz+Funk", "Fusion", "Trance", "Classical", "Instrumental", "Acid", "House", "Game", "Sound Clip", "Gospel", "Noise", "AlternRock", "Bass", "Soul", "Punk", "Space", "Meditative", "Instrumental Pop", "Instrumental Rock", "Ethnic", "Gothic", "Darkwave", "Techno-Industrial", "Electronic", "Pop-Folk", "Eurodance", "Dream", "Southern Rock", "Comedy", "Cult", "Gangsta", "Top 40", "Christian Rap", "Pop/Funk", "Jungle", "Native American", "Cabaret", "New Wave", "Psychadelic", "Rave", "Showtunes", C20552k.f63616f, "Lo-Fi", "Tribal", "Acid Punk", "Acid Jazz", "Polka", "Retro", "Musical", "Rock & Roll", "Hard Rock", "Folk", "Folk-Rock", "National Folk", "Swing", "Fast Fusion", "Bebob", "Latin", "Revival", "Celtic", "Bluegrass", "Avantgarde", "Gothic Rock", "Progressive Rock", "Psychedelic Rock", "Symphonic Rock", "Slow Rock", "Big Band", "Chorus", "Easy Listening", "Acoustic", "Humour", "Speech", "Chanson", "Opera", "Chamber Music", "Sonata", "Symphony", "Booty Bass", "Primus", "Porn Groove", "Satire", "Slow Jam", "Club", "Tango", "Samba", "Folklore", "Ballad", "Power Ballad", "Rhythmic Soul", "Freestyle", "Duet", "Punk Rock", "Drum Solo", "A capella", "Euro-House", "Dance Hall", "Goa", "Drum & Bass", "Club-House", "Hardcore", "Terror", "Indie", "BritPop", "Negerpunk", "Polsk Punk", "Beat", "Christian Gangsta Rap", "Heavy Metal", "Black Metal", "Crossover", "Contemporary Christian", "Christian Rock", "Merengue", "Salsa", "Thrash Metal", "Anime", "Jpop", "Synthpop"};

    private C6220e() {
    }

    /* renamed from: a */
    public static Metadata.Entry m50198a(C6836r rVar) {
        int d = rVar.m47595d() + rVar.m47577s();
        int s = rVar.m47577s();
        int i = (s >> 24) & 255;
        try {
            if (i == 169 || i == 65533) {
                int i2 = 16777215 & s;
                if (i2 == f19186d) {
                    return m50201a(s, rVar);
                }
                if (!(i2 == f19184b || i2 == f19185c)) {
                    if (!(i2 == f19191i || i2 == f19192j)) {
                        if (i2 == f19187e) {
                            return m50200a(s, "TDRC", rVar);
                        }
                        if (i2 == f19188f) {
                            return m50200a(s, "TPE1", rVar);
                        }
                        if (i2 == f19189g) {
                            return m50200a(s, "TSSE", rVar);
                        }
                        if (i2 == f19190h) {
                            return m50200a(s, "TALB", rVar);
                        }
                        if (i2 == f19193k) {
                            return m50200a(s, "USLT", rVar);
                        }
                        if (i2 == f19194l) {
                            return m50200a(s, "TCON", rVar);
                        }
                        if (i2 == f19197o) {
                            return m50200a(s, "TIT1", rVar);
                        }
                    }
                    return m50200a(s, "TCOM", rVar);
                }
                return m50200a(s, "TIT2", rVar);
            } else if (s == f19196n) {
                return m50195b(rVar);
            } else {
                if (s == f19198p) {
                    return m50196b(s, "TPOS", rVar);
                }
                if (s == f19199q) {
                    return m50196b(s, "TRCK", rVar);
                }
                if (s == f19200r) {
                    return m50199a(s, "TBPM", rVar, true, false);
                }
                if (s == f19201s) {
                    return m50199a(s, "TCMP", rVar, true, true);
                }
                if (s == f19195m) {
                    return m50194c(rVar);
                }
                if (s == f19202t) {
                    return m50200a(s, "TPE2", rVar);
                }
                if (s == f19203u) {
                    return m50200a(s, "TSOT", rVar);
                }
                if (s == f19204v) {
                    return m50200a(s, "TSO2", rVar);
                }
                if (s == f19205w) {
                    return m50200a(s, "TSOA", rVar);
                }
                if (s == f19206x) {
                    return m50200a(s, "TSOP", rVar);
                }
                if (s == f19207y) {
                    return m50200a(s, "TSOC", rVar);
                }
                if (s == f19208z) {
                    return m50199a(s, "ITUNESADVISORY", rVar, false, false);
                }
                if (s == f19177A) {
                    return m50199a(s, "ITUNESGAPLESS", rVar, false, true);
                }
                if (s == f19178B) {
                    return m50200a(s, "TVSHOWSORT", rVar);
                }
                if (s == f19179C) {
                    return m50200a(s, "TVSHOW", rVar);
                }
                if (s == f19180D) {
                    return m50197a(rVar, d);
                }
            }
            Log.d(f19183a, "Skipped unknown metadata entry: " + AbstractC6208a.m50251c(s));
            return null;
        } finally {
            rVar.m47596c(d);
        }
    }

    /* renamed from: a */
    private static TextInformationFrame m50200a(int i, String str, C6836r rVar) {
        int s = rVar.m47577s();
        if (rVar.m47577s() == AbstractC6208a.f19040aK) {
            rVar.m47594d(8);
            return new TextInformationFrame(str, null, rVar.m47590f(s - 16));
        }
        Log.w(f19183a, "Failed to parse text attribute: " + AbstractC6208a.m50251c(i));
        return null;
    }

    /* renamed from: a */
    private static CommentFrame m50201a(int i, C6836r rVar) {
        int s = rVar.m47577s();
        if (rVar.m47577s() == AbstractC6208a.f19040aK) {
            rVar.m47594d(8);
            String f = rVar.m47590f(s - 16);
            return new CommentFrame("und", f, f);
        }
        Log.w(f19183a, "Failed to parse comment attribute: " + AbstractC6208a.m50251c(i));
        return null;
    }

    /* renamed from: a */
    private static Id3Frame m50199a(int i, String str, C6836r rVar, boolean z, boolean z2) {
        int d = m50193d(rVar);
        if (z2) {
            d = Math.min(1, d);
        }
        if (d < 0) {
            Log.w(f19183a, "Failed to parse uint8 attribute: " + AbstractC6208a.m50251c(i));
            return null;
        } else if (z) {
            return new TextInformationFrame(str, null, Integer.toString(d));
        } else {
            return new CommentFrame("und", str, Integer.toString(d));
        }
    }

    /* renamed from: b */
    private static TextInformationFrame m50196b(int i, String str, C6836r rVar) {
        int s = rVar.m47577s();
        if (rVar.m47577s() == AbstractC6208a.f19040aK && s >= 22) {
            rVar.m47594d(10);
            int i2 = rVar.m47587i();
            if (i2 > 0) {
                String str2 = "" + i2;
                int i3 = rVar.m47587i();
                if (i3 > 0) {
                    str2 = str2 + "/" + i3;
                }
                return new TextInformationFrame(str, null, str2);
            }
        }
        Log.w(f19183a, "Failed to parse index/count attribute: " + AbstractC6208a.m50251c(i));
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0014  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static com.google.android.exoplayer2.metadata.id3.TextInformationFrame m50195b(com.google.android.exoplayer2.util.C6836r r3) {
        /*
            int r3 = m50193d(r3)
            r0 = 0
            if (r3 <= 0) goto L11
            java.lang.String[] r1 = com.google.android.exoplayer2.extractor.mp4.C6220e.f19181E
            int r2 = r1.length
            if (r3 > r2) goto L11
            int r3 = r3 + (-1)
            r3 = r1[r3]
            goto L12
        L11:
            r3 = r0
        L12:
            if (r3 == 0) goto L1c
            com.google.android.exoplayer2.metadata.id3.TextInformationFrame r1 = new com.google.android.exoplayer2.metadata.id3.TextInformationFrame
            java.lang.String r2 = "TCON"
            r1.<init>(r2, r0, r3)
            return r1
        L1c:
            java.lang.String r3 = "MetadataUtil"
            java.lang.String r1 = "Failed to parse standard genre code"
            android.util.Log.w(r3, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.mp4.C6220e.m50195b(com.google.android.exoplayer2.util.r):com.google.android.exoplayer2.metadata.id3.TextInformationFrame");
    }

    /* renamed from: c */
    private static ApicFrame m50194c(C6836r rVar) {
        int s = rVar.m47577s();
        if (rVar.m47577s() == AbstractC6208a.f19040aK) {
            int b = AbstractC6208a.m50252b(rVar.m47577s());
            String str = b == 13 ? DLNAProfiles.DLNAMimeTypes.MIME_IMAGE_JPEG : b == 14 ? DLNAProfiles.DLNAMimeTypes.MIME_IMAGE_PNG : null;
            if (str == null) {
                Log.w(f19183a, "Unrecognized cover art flags: " + b);
                return null;
            }
            rVar.m47594d(4);
            byte[] bArr = new byte[s - 16];
            rVar.m47600a(bArr, 0, bArr.length);
            return new ApicFrame(str, null, 3, bArr);
        }
        Log.w(f19183a, "Failed to parse cover art attribute");
        return null;
    }

    /* renamed from: a */
    private static Id3Frame m50197a(C6836r rVar, int i) {
        String str = null;
        String str2 = null;
        int i2 = -1;
        int i3 = -1;
        while (rVar.m47595d() < i) {
            int d = rVar.m47595d();
            int s = rVar.m47577s();
            int s2 = rVar.m47577s();
            rVar.m47594d(4);
            if (s2 == AbstractC6208a.f19038aI) {
                str = rVar.m47590f(s - 12);
            } else if (s2 == AbstractC6208a.f19039aJ) {
                str2 = rVar.m47590f(s - 12);
            } else {
                if (s2 == AbstractC6208a.f19040aK) {
                    i2 = d;
                    i3 = s;
                }
                rVar.m47594d(s - 12);
            }
        }
        if (str == null || str2 == null || i2 == -1) {
            return null;
        }
        rVar.m47596c(i2);
        rVar.m47594d(16);
        return new InternalFrame(str, str2, rVar.m47590f(i3 - 16));
    }

    /* renamed from: d */
    private static int m50193d(C6836r rVar) {
        rVar.m47594d(4);
        if (rVar.m47577s() == AbstractC6208a.f19040aK) {
            rVar.m47594d(8);
            return rVar.m47588h();
        }
        Log.w(f19183a, "Failed to parse uint8 attribute value");
        return -1;
    }
}
