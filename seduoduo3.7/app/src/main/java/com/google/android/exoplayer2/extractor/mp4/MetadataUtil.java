package com.google.android.exoplayer2.extractor.mp4;

import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.GaplessInfoHolder;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.ApicFrame;
import com.google.android.exoplayer2.metadata.id3.CommentFrame;
import com.google.android.exoplayer2.metadata.id3.Id3Frame;
import com.google.android.exoplayer2.metadata.id3.InternalFrame;
import com.google.android.exoplayer2.metadata.id3.TextInformationFrame;
import com.google.android.exoplayer2.metadata.mp4.MdtaMetadataEntry;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableByteArray;

/* loaded from: classes.dex */
public final class MetadataUtil {
    @VisibleForTesting

    /* renamed from: a */
    public static final String[] f15481a = {"Blues", "Classic Rock", "Country", "Dance", "Disco", "Funk", "Grunge", "Hip-Hop", "Jazz", "Metal", "New Age", "Oldies", "Other", "Pop", "R&B", "Rap", "Reggae", "Rock", "Techno", "Industrial", "Alternative", "Ska", "Death Metal", "Pranks", "Soundtrack", "Euro-Techno", "Ambient", "Trip-Hop", "Vocal", "Jazz+Funk", "Fusion", "Trance", "Classical", "Instrumental", "Acid", "House", "Game", "Sound Clip", "Gospel", "Noise", "AlternRock", "Bass", "Soul", "Punk", "Space", "Meditative", "Instrumental Pop", "Instrumental Rock", "Ethnic", "Gothic", "Darkwave", "Techno-Industrial", "Electronic", "Pop-Folk", "Eurodance", "Dream", "Southern Rock", "Comedy", "Cult", "Gangsta", "Top 40", "Christian Rap", "Pop/Funk", "Jungle", "Native American", "Cabaret", "New Wave", "Psychadelic", "Rave", "Showtunes", "Trailer", "Lo-Fi", "Tribal", "Acid Punk", "Acid Jazz", "Polka", "Retro", "Musical", "Rock & Roll", "Hard Rock", "Folk", "Folk-Rock", "National Folk", "Swing", "Fast Fusion", "Bebob", "Latin", "Revival", "Celtic", "Bluegrass", "Avantgarde", "Gothic Rock", "Progressive Rock", "Psychedelic Rock", "Symphonic Rock", "Slow Rock", "Big Band", "Chorus", "Easy Listening", "Acoustic", "Humour", "Speech", "Chanson", "Opera", "Chamber Music", "Sonata", "Symphony", "Booty Bass", "Primus", "Porn Groove", "Satire", "Slow Jam", "Club", "Tango", "Samba", "Folklore", "Ballad", "Power Ballad", "Rhythmic Soul", "Freestyle", "Duet", "Punk Rock", "Drum Solo", "A capella", "Euro-House", "Dance Hall", "Goa", "Drum & Bass", "Club-House", "Hardcore", "Terror", "Indie", "BritPop", "Afro-Punk", "Polsk Punk", "Beat", "Christian Gangsta Rap", "Heavy Metal", "Black Metal", "Crossover", "Contemporary Christian", "Christian Rock", "Merengue", "Salsa", "Thrash Metal", "Anime", "Jpop", "Synthpop", "Abstract", "Art Rock", "Baroque", "Bhangra", "Big beat", "Breakbeat", "Chillout", "Downtempo", "Dub", "EBM", "Eclectic", "Electro", "Electroclash", "Emo", "Experimental", "Garage", "Global", "IDM", "Illbient", "Industro-Goth", "Jam Band", "Krautrock", "Leftfield", "Lounge", "Math Rock", "New Romantic", "Nu-Breakz", "Post-Punk", "Post-Rock", "Psytrance", "Shoegaze", "Space Rock", "Trop Rock", "World Music", "Neoclassical", "Audiobook", "Audio theatre", "Neue Deutsche Welle", "Podcast", "Indie-Rock", "G-Funk", "Dubstep", "Garage Rock", "Psybient"};

    /* renamed from: a */
    public static void m29035a(int i, @Nullable Metadata metadata, @Nullable Metadata metadata2, Format.Builder builder, Metadata... metadataArr) {
        Metadata metadata3;
        Metadata metadata4 = new Metadata(new Metadata.Entry[0]);
        if (i == 1) {
            if (metadata != null) {
                metadata3 = metadata;
            }
            metadata3 = metadata4;
        } else {
            if (i == 2 && metadata2 != null) {
                for (int i2 = 0; i2 < metadata2.m28504a(); i2++) {
                    Metadata.Entry a = metadata2.m28503a(i2);
                    if (a instanceof MdtaMetadataEntry) {
                        MdtaMetadataEntry mdtaMetadataEntry = (MdtaMetadataEntry) a;
                        if ("com.android.capture.fps".equals(mdtaMetadataEntry.f16287a)) {
                            metadata3 = new Metadata(mdtaMetadataEntry);
                            break;
                        }
                    }
                }
            }
            metadata3 = metadata4;
        }
        for (Metadata metadata5 : metadataArr) {
            metadata3 = metadata3.m28502a(metadata5);
        }
        if (metadata3.m28504a() > 0) {
            builder.m30525a(metadata3);
        }
    }

    @Nullable
    /* renamed from: b */
    public static Metadata.Entry m29027b(ParsableByteArray parsableByteArray) {
        int d = parsableByteArray.m25504d() + parsableByteArray.m25494j();
        int j = parsableByteArray.m25494j();
        int i = (j >> 24) & 255;
        try {
            if (i == 169 || i == 253) {
                int i2 = 16777215 & j;
                if (i2 == 6516084) {
                    return m29034a(j, parsableByteArray);
                }
                if (i2 == 7233901 || i2 == 7631467) {
                    return m29028b(j, "TIT2", parsableByteArray);
                }
                if (i2 == 6516589 || i2 == 7828084) {
                    return m29028b(j, "TCOM", parsableByteArray);
                }
                if (i2 == 6578553) {
                    return m29028b(j, "TDRC", parsableByteArray);
                }
                if (i2 == 4280916) {
                    return m29028b(j, "TPE1", parsableByteArray);
                }
                if (i2 == 7630703) {
                    return m29028b(j, "TSSE", parsableByteArray);
                }
                if (i2 == 6384738) {
                    return m29028b(j, "TALB", parsableByteArray);
                }
                if (i2 == 7108978) {
                    return m29028b(j, "USLT", parsableByteArray);
                }
                if (i2 == 6776174) {
                    return m29028b(j, "TCON", parsableByteArray);
                }
                if (i2 == 6779504) {
                    return m29028b(j, "TIT1", parsableByteArray);
                }
            } else if (j == 1735291493) {
                return m29026c(parsableByteArray);
            } else {
                if (j == 1684632427) {
                    return m29033a(j, "TPOS", parsableByteArray);
                }
                if (j == 1953655662) {
                    return m29033a(j, "TRCK", parsableByteArray);
                }
                if (j == 1953329263) {
                    return m29032a(j, "TBPM", parsableByteArray, true, false);
                }
                if (j == 1668311404) {
                    return m29032a(j, "TCMP", parsableByteArray, true, true);
                }
                if (j == 1668249202) {
                    return m29031a(parsableByteArray);
                }
                if (j == 1631670868) {
                    return m29028b(j, "TPE2", parsableByteArray);
                }
                if (j == 1936682605) {
                    return m29028b(j, "TSOT", parsableByteArray);
                }
                if (j == 1936679276) {
                    return m29028b(j, "TSO2", parsableByteArray);
                }
                if (j == 1936679282) {
                    return m29028b(j, "TSOA", parsableByteArray);
                }
                if (j == 1936679265) {
                    return m29028b(j, "TSOP", parsableByteArray);
                }
                if (j == 1936679791) {
                    return m29028b(j, "TSOC", parsableByteArray);
                }
                if (j == 1920233063) {
                    return m29032a(j, "ITUNESADVISORY", parsableByteArray, false, false);
                }
                if (j == 1885823344) {
                    return m29032a(j, "ITUNESGAPLESS", parsableByteArray, false, true);
                }
                if (j == 1936683886) {
                    return m29028b(j, "TVSHOWSORT", parsableByteArray);
                }
                if (j == 1953919848) {
                    return m29028b(j, "TVSHOW", parsableByteArray);
                }
                if (j == 757935405) {
                    return m29030a(parsableByteArray, d);
                }
            }
            String valueOf = String.valueOf(Atom.m29130a(j));
            Log.m25600a("MetadataUtil", valueOf.length() != 0 ? "Skipped unknown metadata entry: ".concat(valueOf) : new String("Skipped unknown metadata entry: "));
            return null;
        } finally {
            parsableByteArray.m25499f(d);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0014  */
    @androidx.annotation.Nullable
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.android.exoplayer2.metadata.id3.TextInformationFrame m29026c(com.google.android.exoplayer2.util.ParsableByteArray r3) {
        /*
            int r3 = m29025d(r3)
            r0 = 0
            if (r3 <= 0) goto L11
            java.lang.String[] r1 = com.google.android.exoplayer2.extractor.mp4.MetadataUtil.f15481a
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
            com.google.android.exoplayer2.util.Log.m25592d(r3, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.mp4.MetadataUtil.m29026c(com.google.android.exoplayer2.util.ParsableByteArray):com.google.android.exoplayer2.metadata.id3.TextInformationFrame");
    }

    /* renamed from: d */
    public static int m29025d(ParsableByteArray parsableByteArray) {
        parsableByteArray.m25497g(4);
        if (parsableByteArray.m25494j() == 1684108385) {
            parsableByteArray.m25497g(8);
            return parsableByteArray.m25481w();
        }
        Log.m25592d("MetadataUtil", "Failed to parse uint8 attribute value");
        return -1;
    }

    /* renamed from: a */
    public static void m29036a(int i, GaplessInfoHolder gaplessInfoHolder, Format.Builder builder) {
        if (i == 1 && gaplessInfoHolder.m29318a()) {
            builder.m30512d(gaplessInfoHolder.f15081b).m30509e(gaplessInfoHolder.f15082c);
        }
    }

    @Nullable
    /* renamed from: a */
    public static MdtaMetadataEntry m29029a(ParsableByteArray parsableByteArray, int i, String str) {
        while (true) {
            int d = parsableByteArray.m25504d();
            if (d >= i) {
                return null;
            }
            int j = parsableByteArray.m25494j();
            if (parsableByteArray.m25494j() == 1684108385) {
                int j2 = parsableByteArray.m25494j();
                int j3 = parsableByteArray.m25494j();
                int i2 = j - 16;
                byte[] bArr = new byte[i2];
                parsableByteArray.m25509a(bArr, 0, i2);
                return new MdtaMetadataEntry(str, bArr, j3, j2);
            }
            parsableByteArray.m25499f(d + j);
        }
    }

    @Nullable
    /* renamed from: a */
    public static CommentFrame m29034a(int i, ParsableByteArray parsableByteArray) {
        int j = parsableByteArray.m25494j();
        if (parsableByteArray.m25494j() == 1684108385) {
            parsableByteArray.m25497g(8);
            String b = parsableByteArray.m25507b(j - 16);
            return new CommentFrame("und", b, b);
        }
        String valueOf = String.valueOf(Atom.m29130a(i));
        Log.m25592d("MetadataUtil", valueOf.length() != 0 ? "Failed to parse comment attribute: ".concat(valueOf) : new String("Failed to parse comment attribute: "));
        return null;
    }

    @Nullable
    /* renamed from: a */
    public static Id3Frame m29032a(int i, String str, ParsableByteArray parsableByteArray, boolean z, boolean z2) {
        int d = m29025d(parsableByteArray);
        if (z2) {
            d = Math.min(1, d);
        }
        if (d < 0) {
            String valueOf = String.valueOf(Atom.m29130a(i));
            Log.m25592d("MetadataUtil", valueOf.length() != 0 ? "Failed to parse uint8 attribute: ".concat(valueOf) : new String("Failed to parse uint8 attribute: "));
            return null;
        } else if (z) {
            return new TextInformationFrame(str, null, Integer.toString(d));
        } else {
            return new CommentFrame("und", str, Integer.toString(d));
        }
    }

    @Nullable
    /* renamed from: a */
    public static TextInformationFrame m29033a(int i, String str, ParsableByteArray parsableByteArray) {
        int j = parsableByteArray.m25494j();
        if (parsableByteArray.m25494j() == 1684108385 && j >= 22) {
            parsableByteArray.m25497g(10);
            int C = parsableByteArray.m25518C();
            if (C > 0) {
                StringBuilder sb = new StringBuilder(11);
                sb.append(C);
                String sb2 = sb.toString();
                int C2 = parsableByteArray.m25518C();
                if (C2 > 0) {
                    String valueOf = String.valueOf(sb2);
                    StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf).length() + 12);
                    sb3.append(valueOf);
                    sb3.append("/");
                    sb3.append(C2);
                    sb2 = sb3.toString();
                }
                return new TextInformationFrame(str, null, sb2);
            }
        }
        String valueOf2 = String.valueOf(Atom.m29130a(i));
        Log.m25592d("MetadataUtil", valueOf2.length() != 0 ? "Failed to parse index/count attribute: ".concat(valueOf2) : new String("Failed to parse index/count attribute: "));
        return null;
    }

    @Nullable
    /* renamed from: a */
    public static ApicFrame m29031a(ParsableByteArray parsableByteArray) {
        int j = parsableByteArray.m25494j();
        if (parsableByteArray.m25494j() == 1684108385) {
            int b = Atom.m29129b(parsableByteArray.m25494j());
            String str = b == 13 ? "image/jpeg" : b == 14 ? "image/png" : null;
            if (str == null) {
                StringBuilder sb = new StringBuilder(41);
                sb.append("Unrecognized cover art flags: ");
                sb.append(b);
                Log.m25592d("MetadataUtil", sb.toString());
                return null;
            }
            parsableByteArray.m25497g(4);
            byte[] bArr = new byte[j - 16];
            parsableByteArray.m25509a(bArr, 0, bArr.length);
            return new ApicFrame(str, null, 3, bArr);
        }
        Log.m25592d("MetadataUtil", "Failed to parse cover art attribute");
        return null;
    }

    @Nullable
    /* renamed from: a */
    public static Id3Frame m29030a(ParsableByteArray parsableByteArray, int i) {
        String str = null;
        String str2 = null;
        int i2 = -1;
        int i3 = -1;
        while (parsableByteArray.m25504d() < i) {
            int d = parsableByteArray.m25504d();
            int j = parsableByteArray.m25494j();
            int j2 = parsableByteArray.m25494j();
            parsableByteArray.m25497g(4);
            if (j2 == 1835360622) {
                str = parsableByteArray.m25507b(j - 12);
            } else if (j2 == 1851878757) {
                str2 = parsableByteArray.m25507b(j - 12);
            } else {
                if (j2 == 1684108385) {
                    i2 = d;
                    i3 = j;
                }
                parsableByteArray.m25497g(j - 12);
            }
        }
        if (str == null || str2 == null || i2 == -1) {
            return null;
        }
        parsableByteArray.m25499f(i2);
        parsableByteArray.m25497g(16);
        return new InternalFrame(str, str2, parsableByteArray.m25507b(i3 - 16));
    }

    @Nullable
    /* renamed from: b */
    public static TextInformationFrame m29028b(int i, String str, ParsableByteArray parsableByteArray) {
        int j = parsableByteArray.m25494j();
        if (parsableByteArray.m25494j() == 1684108385) {
            parsableByteArray.m25497g(8);
            return new TextInformationFrame(str, null, parsableByteArray.m25507b(j - 16));
        }
        String valueOf = String.valueOf(Atom.m29130a(i));
        Log.m25592d("MetadataUtil", valueOf.length() != 0 ? "Failed to parse text attribute: ".concat(valueOf) : new String("Failed to parse text attribute: "));
        return null;
    }
}
