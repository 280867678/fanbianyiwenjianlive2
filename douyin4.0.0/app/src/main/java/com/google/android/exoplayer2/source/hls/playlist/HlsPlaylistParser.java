package com.google.android.exoplayer2.source.hls.playlist;

import android.net.Uri;
import android.util.Base64;
import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.source.UnrecognizedInputFormatException;
import com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist;
import com.google.android.exoplayer2.upstream.ParsingLoadable;
import com.google.android.exoplayer2.util.C2855ab;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Queue;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.google.android.exoplayer2.source.hls.playlist.d */
/* loaded from: classes.dex */
public final class HlsPlaylistParser implements ParsingLoadable.AbstractC2853a<HlsPlaylist> {

    /* renamed from: A */
    private static final String f18530A = "SAMPLE-AES-CENC";

    /* renamed from: B */
    private static final String f18531B = "SAMPLE-AES-CTR";

    /* renamed from: C */
    private static final String f18532C = "identity";

    /* renamed from: D */
    private static final String f18533D = "urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed";

    /* renamed from: E */
    private static final String f18534E = "com.widevine";

    /* renamed from: F */
    private static final String f18535F = "YES";

    /* renamed from: G */
    private static final String f18536G = "NO";

    /* renamed from: H */
    private static final String f18537H = "CLOSED-CAPTIONS=NONE";

    /* renamed from: a */
    private static final String f18556a = "#EXTM3U";

    /* renamed from: b */
    private static final String f18565b = "#EXT";

    /* renamed from: c */
    private static final String f18566c = "#EXT-X-VERSION";

    /* renamed from: d */
    private static final String f18567d = "#EXT-X-PLAYLIST-TYPE";

    /* renamed from: e */
    private static final String f18568e = "#EXT-X-STREAM-INF";

    /* renamed from: f */
    private static final String f18569f = "#EXT-X-MEDIA";

    /* renamed from: g */
    private static final String f18570g = "#EXT-X-TARGETDURATION";

    /* renamed from: h */
    private static final String f18571h = "#EXT-X-DISCONTINUITY";

    /* renamed from: i */
    private static final String f18572i = "#EXT-X-DISCONTINUITY-SEQUENCE";

    /* renamed from: j */
    private static final String f18573j = "#EXT-X-PROGRAM-DATE-TIME";

    /* renamed from: k */
    private static final String f18574k = "#EXT-X-MAP";

    /* renamed from: l */
    private static final String f18575l = "#EXT-X-INDEPENDENT-SEGMENTS";

    /* renamed from: m */
    private static final String f18576m = "#EXTINF";

    /* renamed from: n */
    private static final String f18577n = "#EXT-X-MEDIA-SEQUENCE";

    /* renamed from: o */
    private static final String f18578o = "#EXT-X-START";

    /* renamed from: p */
    private static final String f18579p = "#EXT-X-ENDLIST";

    /* renamed from: q */
    private static final String f18580q = "#EXT-X-KEY";

    /* renamed from: r */
    private static final String f18581r = "#EXT-X-BYTERANGE";

    /* renamed from: s */
    private static final String f18582s = "#EXT-X-GAP";

    /* renamed from: t */
    private static final String f18583t = "AUDIO";

    /* renamed from: u */
    private static final String f18584u = "VIDEO";

    /* renamed from: v */
    private static final String f18585v = "SUBTITLES";

    /* renamed from: w */
    private static final String f18586w = "CLOSED-CAPTIONS";

    /* renamed from: x */
    private static final String f18587x = "NONE";

    /* renamed from: y */
    private static final String f18588y = "AES-128";

    /* renamed from: z */
    private static final String f18589z = "SAMPLE-AES";

    /* renamed from: I */
    private static final Pattern f18538I = Pattern.compile("AVERAGE-BANDWIDTH=(\\d+)\\b");

    /* renamed from: J */
    private static final Pattern f18539J = Pattern.compile("AUDIO=\"(.+?)\"");

    /* renamed from: K */
    private static final Pattern f18540K = Pattern.compile("[^-]BANDWIDTH=(\\d+)\\b");

    /* renamed from: L */
    private static final Pattern f18541L = Pattern.compile("CODECS=\"(.+?)\"");

    /* renamed from: M */
    private static final Pattern f18542M = Pattern.compile("RESOLUTION=(\\d+x\\d+)");

    /* renamed from: N */
    private static final Pattern f18543N = Pattern.compile("FRAME-RATE=([\\d\\.]+)\\b");

    /* renamed from: O */
    private static final Pattern f18544O = Pattern.compile("#EXT-X-TARGETDURATION:(\\d+)\\b");

    /* renamed from: P */
    private static final Pattern f18545P = Pattern.compile("#EXT-X-VERSION:(\\d+)\\b");

    /* renamed from: Q */
    private static final Pattern f18546Q = Pattern.compile("#EXT-X-PLAYLIST-TYPE:(.+)\\b");

    /* renamed from: R */
    private static final Pattern f18547R = Pattern.compile("#EXT-X-MEDIA-SEQUENCE:(\\d+)\\b");

    /* renamed from: S */
    private static final Pattern f18548S = Pattern.compile("#EXTINF:([\\d\\.]+)\\b");

    /* renamed from: T */
    private static final Pattern f18549T = Pattern.compile("TIME-OFFSET=(-?[\\d\\.]+)\\b");

    /* renamed from: U */
    private static final Pattern f18550U = Pattern.compile("#EXT-X-BYTERANGE:(\\d+(?:@\\d+)?)\\b");

    /* renamed from: V */
    private static final Pattern f18551V = Pattern.compile("BYTERANGE=\"(\\d+(?:@\\d+)?)\\b\"");

    /* renamed from: W */
    private static final Pattern f18552W = Pattern.compile("METHOD=(NONE|AES-128|SAMPLE-AES|SAMPLE-AES-CENC|SAMPLE-AES-CTR)\\s*(,|$)");

    /* renamed from: X */
    private static final Pattern f18553X = Pattern.compile("KEYFORMAT=\"(.+?)\"");

    /* renamed from: Y */
    private static final Pattern f18554Y = Pattern.compile("URI=\"(.+?)\"");

    /* renamed from: Z */
    private static final Pattern f18555Z = Pattern.compile("IV=([^,.*]+)");

    /* renamed from: aa */
    private static final Pattern f18557aa = Pattern.compile("TYPE=(AUDIO|VIDEO|SUBTITLES|CLOSED-CAPTIONS)");

    /* renamed from: ab */
    private static final Pattern f18558ab = Pattern.compile("LANGUAGE=\"(.+?)\"");

    /* renamed from: ac */
    private static final Pattern f18559ac = Pattern.compile("NAME=\"(.+?)\"");

    /* renamed from: ad */
    private static final Pattern f18560ad = Pattern.compile("GROUP-ID=\"(.+?)\"");

    /* renamed from: ae */
    private static final Pattern f18561ae = Pattern.compile("INSTREAM-ID=\"((?:CC|SERVICE)\\d+)\"");

    /* renamed from: af */
    private static final Pattern f18562af = m24216b("AUTOSELECT");

    /* renamed from: ag */
    private static final Pattern f18563ag = m24216b("DEFAULT");

    /* renamed from: ah */
    private static final Pattern f18564ah = m24216b("FORCED");

    /* renamed from: a */
    public HlsPlaylist mo23016b(Uri uri, InputStream inputStream) throws IOException {
        String trim;
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        ArrayDeque arrayDeque = new ArrayDeque();
        try {
            if (m24223a(bufferedReader)) {
                while (true) {
                    String readLine = bufferedReader.readLine();
                    if (readLine != null) {
                        trim = readLine.trim();
                        if (!trim.isEmpty()) {
                            if (!trim.startsWith(f18568e)) {
                                if (trim.startsWith(f18570g) || trim.startsWith(f18577n) || trim.startsWith(f18576m) || trim.startsWith(f18580q) || trim.startsWith(f18581r) || trim.equals(f18571h) || trim.equals(f18572i) || trim.equals(f18579p)) {
                                    break;
                                }
                                arrayDeque.add(trim);
                            } else {
                                arrayDeque.add(trim);
                                return m24224a(new C2714a(arrayDeque, bufferedReader), uri.toString());
                            }
                        }
                    } else {
                        C2855ab.m22958a(bufferedReader);
                        throw new ParserException("Failed to parse the playlist, could not identify any tags.");
                    }
                }
                arrayDeque.add(trim);
                return m24217b(new C2714a(arrayDeque, bufferedReader), uri.toString());
            }
            throw new UnrecognizedInputFormatException("Input does not start with the #EXTM3U header.", uri);
        } finally {
            C2855ab.m22958a(bufferedReader);
        }
    }

    /* renamed from: a */
    private static boolean m24223a(BufferedReader bufferedReader) throws IOException {
        int read = bufferedReader.read();
        if (read == 239) {
            if (!(bufferedReader.read() == 187 && bufferedReader.read() == 191)) {
                return false;
            }
            read = bufferedReader.read();
        }
        int a = m24222a(bufferedReader, true, read);
        for (int i = 0; i < 7; i++) {
            if (a != f18556a.charAt(i)) {
                return false;
            }
            a = bufferedReader.read();
        }
        return C2855ab.m22976a(m24222a(bufferedReader, false, a));
    }

    /* renamed from: a */
    private static int m24222a(BufferedReader bufferedReader, boolean z, int i) throws IOException {
        while (i != -1 && Character.isWhitespace(i) && (z || !C2855ab.m22976a(i))) {
            i = bufferedReader.read();
        }
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:57:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01ee A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.List] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist m24224a(com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.C2714a r26, java.lang.String r27) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 532
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.m24224a(com.google.android.exoplayer2.source.hls.playlist.d$a, java.lang.String):com.google.android.exoplayer2.source.hls.playlist.b");
    }

    /* renamed from: a */
    private static int m24221a(String str) {
        int i = 0;
        int i2 = (m24218a(str, f18563ag, false) ? 1 : 0) | (m24218a(str, f18564ah, false) ? 2 : 0);
        if (m24218a(str, f18562af, false)) {
            i = 4;
        }
        return i2 | i;
    }

    /* renamed from: b */
    private static HlsMediaPlaylist m24217b(C2714a aVar, String str) throws IOException {
        DrmInitData.SchemeData a;
        String str2;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        long j = C2423C.f15137b;
        long j2 = -9223372036854775807L;
        int i = 0;
        int i2 = 0;
        long j3 = 0;
        boolean z = false;
        int i3 = 0;
        long j4 = 0;
        int i4 = 1;
        boolean z2 = false;
        boolean z3 = false;
        DrmInitData drmInitData = null;
        long j5 = 0;
        long j6 = 0;
        boolean z4 = false;
        long j7 = -1;
        long j8 = 0;
        String str3 = null;
        String str4 = null;
        long j9 = 0;
        HlsMediaPlaylist.C2709a aVar2 = null;
        while (aVar.m24211a()) {
            String b = aVar.m24210b();
            if (b.startsWith(f18565b)) {
                arrayList2.add(b);
            }
            if (b.startsWith(f18567d)) {
                String e = m24212e(b, f18546Q);
                if ("VOD".equals(e)) {
                    i2 = 1;
                } else if ("EVENT".equals(e)) {
                    i2 = 2;
                }
            } else if (b.startsWith(f18578o)) {
                j = (long) (m24214c(b, f18549T) * 1000000.0d);
            } else if (b.startsWith(f18574k)) {
                String e2 = m24212e(b, f18554Y);
                String d = m24213d(b, f18551V);
                if (d != null) {
                    String[] split = d.split("@");
                    j7 = Long.parseLong(split[0]);
                    if (split.length > 1) {
                        j5 = Long.parseLong(split[1]);
                    }
                }
                aVar2 = new HlsMediaPlaylist.C2709a(e2, j5, j7);
                j5 = 0;
                j7 = -1;
            } else if (b.startsWith(f18570g)) {
                j2 = 1000000 * m24219a(b, f18544O);
            } else if (b.startsWith(f18577n)) {
                j6 = m24215b(b, f18547R);
                j4 = j6;
            } else if (b.startsWith(f18566c)) {
                i4 = m24219a(b, f18545P);
            } else if (b.startsWith(f18576m)) {
                j9 = (long) (m24214c(b, f18548S) * 1000000.0d);
            } else if (b.startsWith(f18580q)) {
                String d2 = m24213d(b, f18552W);
                String d3 = m24213d(b, f18553X);
                if (!f18587x.equals(d2)) {
                    String d4 = m24213d(b, f18555Z);
                    if (!f18532C.equals(d3) && d3 != null) {
                        if (!(d2 == null || (a = m24220a(b, d3)) == null)) {
                            drmInitData = new DrmInitData((f18530A.equals(d2) || f18531B.equals(d2)) ? C2423C.f15146bd : C2423C.f15149bg, a);
                            str4 = d4;
                            str3 = null;
                        }
                        str4 = d4;
                        str3 = null;
                    } else if (f18588y.equals(d2)) {
                        str3 = m24212e(b, f18554Y);
                        str4 = d4;
                    } else {
                        str4 = d4;
                        str3 = null;
                    }
                } else {
                    str3 = null;
                    str4 = null;
                }
            } else if (b.startsWith(f18581r)) {
                String[] split2 = m24212e(b, f18550U).split("@");
                j7 = Long.parseLong(split2[0]);
                if (split2.length > 1) {
                    j5 = Long.parseLong(split2[1]);
                }
            } else if (b.startsWith(f18572i)) {
                i3 = Integer.parseInt(b.substring(b.indexOf(58) + 1));
                z = true;
            } else if (b.equals(f18571h)) {
                i++;
            } else if (b.startsWith(f18573j)) {
                if (j3 == 0) {
                    j3 = C2423C.m26389b(C2855ab.m22908g(b.substring(b.indexOf(58) + 1))) - j8;
                }
            } else if (b.equals(f18582s)) {
                z4 = true;
            } else if (b.equals(f18575l)) {
                z2 = true;
            } else if (b.equals(f18579p)) {
                z3 = true;
            } else if (!b.startsWith("#")) {
                if (str3 == null) {
                    str2 = null;
                } else {
                    str2 = str4 != null ? str4 : Long.toHexString(j6);
                }
                j6++;
                int i5 = (j7 > (-1L) ? 1 : (j7 == (-1L) ? 0 : -1));
                if (i5 == 0) {
                    j5 = 0;
                }
                arrayList.add(new HlsMediaPlaylist.C2709a(b, aVar2, j9, i, j8, str3, str2, j5, j7, z4));
                j8 += j9;
                if (i5 != 0) {
                    j5 += j7;
                }
                z4 = false;
                j7 = -1;
                j9 = 0;
            }
        }
        return new HlsMediaPlaylist(i2, str, arrayList2, j, j3, z, i3, j4, i4, j2, z2, z3, j3 != 0, drmInitData, arrayList);
    }

    /* renamed from: a */
    private static DrmInitData.SchemeData m24220a(String str, String str2) throws ParserException {
        if (f18533D.equals(str2)) {
            String e = m24212e(str, f18554Y);
            return new DrmInitData.SchemeData(C2423C.f15153bk, MimeTypes.f20457e, Base64.decode(e.substring(e.indexOf(44)), 0));
        } else if (!f18534E.equals(str2)) {
            return null;
        } else {
            try {
                return new DrmInitData.SchemeData(C2423C.f15153bk, "hls", str.getBytes("UTF-8"));
            } catch (UnsupportedEncodingException e2) {
                throw new ParserException(e2);
            }
        }
    }

    /* renamed from: a */
    private static int m24219a(String str, Pattern pattern) throws ParserException {
        return Integer.parseInt(m24212e(str, pattern));
    }

    /* renamed from: b */
    private static long m24215b(String str, Pattern pattern) throws ParserException {
        return Long.parseLong(m24212e(str, pattern));
    }

    /* renamed from: c */
    private static double m24214c(String str, Pattern pattern) throws ParserException {
        return Double.parseDouble(m24212e(str, pattern));
    }

    /* renamed from: d */
    private static String m24213d(String str, Pattern pattern) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            return matcher.group(1);
        }
        return null;
    }

    /* renamed from: e */
    private static String m24212e(String str, Pattern pattern) throws ParserException {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find() && matcher.groupCount() == 1) {
            return matcher.group(1);
        }
        throw new ParserException("Couldn't match " + pattern.pattern() + " in " + str);
    }

    /* renamed from: a */
    private static boolean m24218a(String str, Pattern pattern, boolean z) {
        Matcher matcher = pattern.matcher(str);
        return matcher.find() ? matcher.group(1).equals(f18535F) : z;
    }

    /* renamed from: b */
    private static Pattern m24216b(String str) {
        return Pattern.compile(str + "=(" + f18536G + "|" + f18535F + ")");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: HlsPlaylistParser.java */
    /* renamed from: com.google.android.exoplayer2.source.hls.playlist.d$a */
    /* loaded from: classes.dex */
    public static class C2714a {

        /* renamed from: a */
        private final BufferedReader f18590a;

        /* renamed from: b */
        private final Queue<String> f18591b;

        /* renamed from: c */
        private String f18592c;

        public C2714a(Queue<String> queue, BufferedReader bufferedReader) {
            this.f18591b = queue;
            this.f18590a = bufferedReader;
        }

        /* renamed from: a */
        public boolean m24211a() throws IOException {
            if (this.f18592c != null) {
                return true;
            }
            if (!this.f18591b.isEmpty()) {
                this.f18592c = this.f18591b.poll();
                return true;
            }
            do {
                String readLine = this.f18590a.readLine();
                this.f18592c = readLine;
                if (readLine == null) {
                    return false;
                }
                this.f18592c = this.f18592c.trim();
            } while (this.f18592c.isEmpty());
            return true;
        }

        /* renamed from: b */
        public String m24210b() throws IOException {
            if (!m24211a()) {
                return null;
            }
            String str = this.f18592c;
            this.f18592c = null;
            return str;
        }
    }
}
