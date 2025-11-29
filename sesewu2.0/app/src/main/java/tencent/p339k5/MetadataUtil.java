package tencent.p339k5;

import android.util.Log;
import tencent.p583s1.outline;
import tencent.p680v5.ApicFrame;
import tencent.p680v5.CommentFrame;
import tencent.p680v5.Id3Frame;
import tencent.p680v5.TextInformationFrame;
import tencent.p774y6.ParsableByteArray;

/* renamed from: tencent.k5.h */
/* loaded from: classes.dex */
public final class MetadataUtil {

    /* renamed from: a */
    public static final String[] f12479a = {"Blues", "Classic Rock", "Country", "Dance", "Disco", "Funk", "Grunge", "Hip-Hop", "Jazz", "Metal", "New Age", "Oldies", "Other", "Pop", "R&B", "Rap", "Reggae", "Rock", "Techno", "Industrial", "Alternative", "Ska", "Death Metal", "Pranks", "Soundtrack", "Euro-Techno", "Ambient", "Trip-Hop", "Vocal", "Jazz+Funk", "Fusion", "Trance", "Classical", "Instrumental", "Acid", "House", "Game", "Sound Clip", "Gospel", "Noise", "AlternRock", "Bass", "Soul", "Punk", "Space", "Meditative", "Instrumental Pop", "Instrumental Rock", "Ethnic", "Gothic", "Darkwave", "Techno-Industrial", "Electronic", "Pop-Folk", "Eurodance", "Dream", "Southern Rock", "Comedy", "Cult", "Gangsta", "Top 40", "Christian Rap", "Pop/Funk", "Jungle", "Native American", "Cabaret", "New Wave", "Psychadelic", "Rave", "Showtunes", "Trailer", "Lo-Fi", "Tribal", "Acid Punk", "Acid Jazz", "Polka", "Retro", "Musical", "Rock & Roll", "Hard Rock", "Folk", "Folk-Rock", "National Folk", "Swing", "Fast Fusion", "Bebob", "Latin", "Revival", "Celtic", "Bluegrass", "Avantgarde", "Gothic Rock", "Progressive Rock", "Psychedelic Rock", "Symphonic Rock", "Slow Rock", "Big Band", "Chorus", "Easy Listening", "Acoustic", "Humour", "Speech", "Chanson", "Opera", "Chamber Music", "Sonata", "Symphony", "Booty Bass", "Primus", "Porn Groove", "Satire", "Slow Jam", "Club", "Tango", "Samba", "Folklore", "Ballad", "Power Ballad", "Rhythmic Soul", "Freestyle", "Duet", "Punk Rock", "Drum Solo", "A capella", "Euro-House", "Dance Hall", "Goa", "Drum & Bass", "Club-House", "Hardcore", "Terror", "Indie", "BritPop", "Afro-Punk", "Polsk Punk", "Beat", "Christian Gangsta Rap", "Heavy Metal", "Black Metal", "Crossover", "Contemporary Christian", "Christian Rock", "Merengue", "Salsa", "Thrash Metal", "Anime", "Jpop", "Synthpop", "Abstract", "Art Rock", "Baroque", "Bhangra", "Big beat", "Breakbeat", "Chillout", "Downtempo", "Dub", "EBM", "Eclectic", "Electro", "Electroclash", "Emo", "Experimental", "Garage", "Global", "IDM", "Illbient", "Industro-Goth", "Jam Band", "Krautrock", "Leftfield", "Lounge", "Math Rock", "New Romantic", "Nu-Breakz", "Post-Punk", "Post-Rock", "Psytrance", "Shoegaze", "Space Rock", "Trop Rock", "World Music", "Neoclassical", "Audiobook", "Audio theatre", "Neue Deutsche Welle", "Podcast", "Indie-Rock", "G-Funk", "Dubstep", "Garage Rock", "Psybient"};

    /* renamed from: a */
    public static CommentFrame m7470a(int i, ParsableByteArray b0Var) {
        int f = b0Var.m725f();
        if (b0Var.m725f() == 1684108385) {
            b0Var.m731F(8);
            String o = b0Var.m716o(f - 16);
            return new CommentFrame("und", o, o);
        }
        String valueOf = String.valueOf(Atom.m7492a(i));
        Log.w("MetadataUtil", valueOf.length() != 0 ? "Failed to parse comment attribute: ".concat(valueOf) : new String("Failed to parse comment attribute: "));
        return null;
    }

    /* renamed from: b */
    public static ApicFrame m7469b(ParsableByteArray b0Var) {
        int f = b0Var.m725f();
        if (b0Var.m725f() == 1684108385) {
            int f2 = b0Var.m725f() & 16777215;
            String str = f2 == 13 ? "image/jpeg" : f2 == 14 ? "image/png" : null;
            if (str == null) {
                outline.m3624h0(41, "Unrecognized cover art flags: ", f2, "MetadataUtil");
                return null;
            }
            b0Var.m731F(4);
            int i = f - 16;
            byte[] bArr = new byte[i];
            System.arraycopy(b0Var.f26283a, b0Var.f26284b, bArr, 0, i);
            b0Var.f26284b += i;
            return new ApicFrame(str, null, 3, bArr);
        }
        Log.w("MetadataUtil", "Failed to parse cover art attribute");
        return null;
    }

    /* renamed from: c */
    public static TextInformationFrame m7468c(int i, String str, ParsableByteArray b0Var) {
        int f = b0Var.m725f();
        if (b0Var.m725f() == 1684108385 && f >= 22) {
            b0Var.m731F(10);
            int y = b0Var.m706y();
            if (y > 0) {
                StringBuilder sb = new StringBuilder(11);
                sb.append(y);
                String sb2 = sb.toString();
                int y2 = b0Var.m706y();
                if (y2 > 0) {
                    String valueOf = String.valueOf(sb2);
                    StringBuilder sb3 = new StringBuilder(valueOf.length() + 12);
                    sb3.append(valueOf);
                    sb3.append("/");
                    sb3.append(y2);
                    sb2 = sb3.toString();
                }
                return new TextInformationFrame(str, null, sb2);
            }
        }
        String valueOf2 = String.valueOf(Atom.m7492a(i));
        Log.w("MetadataUtil", valueOf2.length() != 0 ? "Failed to parse index/count attribute: ".concat(valueOf2) : new String("Failed to parse index/count attribute: "));
        return null;
    }

    /* renamed from: d */
    public static TextInformationFrame m7467d(int i, String str, ParsableByteArray b0Var) {
        int f = b0Var.m725f();
        if (b0Var.m725f() == 1684108385) {
            b0Var.m731F(8);
            return new TextInformationFrame(str, null, b0Var.m716o(f - 16));
        }
        String valueOf = String.valueOf(Atom.m7492a(i));
        Log.w("MetadataUtil", valueOf.length() != 0 ? "Failed to parse text attribute: ".concat(valueOf) : new String("Failed to parse text attribute: "));
        return null;
    }

    /* renamed from: e */
    public static Id3Frame m7466e(int i, String str, ParsableByteArray b0Var, boolean z, boolean z2) {
        int f = m7465f(b0Var);
        if (z2) {
            f = Math.min(1, f);
        }
        if (f < 0) {
            String valueOf = String.valueOf(Atom.m7492a(i));
            Log.w("MetadataUtil", valueOf.length() != 0 ? "Failed to parse uint8 attribute: ".concat(valueOf) : new String("Failed to parse uint8 attribute: "));
            return null;
        } else if (z) {
            return new TextInformationFrame(str, null, Integer.toString(f));
        } else {
            return new CommentFrame("und", str, Integer.toString(f));
        }
    }

    /* renamed from: f */
    public static int m7465f(ParsableByteArray b0Var) {
        b0Var.m731F(4);
        if (b0Var.m725f() == 1684108385) {
            b0Var.m731F(8);
            return b0Var.m711t();
        }
        Log.w("MetadataUtil", "Failed to parse uint8 attribute value");
        return -1;
    }
}
