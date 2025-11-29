package com.google.android.exoplayer2.source.hls.playlist;

import android.net.Uri;
import android.util.Base64;
import com.google.android.exoplayer2.C2061C;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.source.UnrecognizedInputFormatException;
import com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist;
import com.google.android.exoplayer2.upstream.ParsingLoadable;
import com.google.android.exoplayer2.util.C2493ab;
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
public final class HlsPlaylistParser implements ParsingLoadable.AbstractC2491a<HlsPlaylist> {

    /* renamed from: A */
    private static final String f16504A = "SAMPLE-AES-CENC";

    /* renamed from: B */
    private static final String f16505B = "SAMPLE-AES-CTR";

    /* renamed from: C */
    private static final String f16506C = "identity";

    /* renamed from: D */
    private static final String f16507D = "urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed";

    /* renamed from: E */
    private static final String f16508E = "com.widevine";

    /* renamed from: F */
    private static final String f16509F = "YES";

    /* renamed from: G */
    private static final String f16510G = "NO";

    /* renamed from: H */
    private static final String f16511H = "CLOSED-CAPTIONS=NONE";

    /* renamed from: a */
    private static final String f16530a = "#EXTM3U";

    /* renamed from: b */
    private static final String f16539b = "#EXT";

    /* renamed from: c */
    private static final String f16540c = "#EXT-X-VERSION";

    /* renamed from: d */
    private static final String f16541d = "#EXT-X-PLAYLIST-TYPE";

    /* renamed from: e */
    private static final String f16542e = "#EXT-X-STREAM-INF";

    /* renamed from: f */
    private static final String f16543f = "#EXT-X-MEDIA";

    /* renamed from: g */
    private static final String f16544g = "#EXT-X-TARGETDURATION";

    /* renamed from: h */
    private static final String f16545h = "#EXT-X-DISCONTINUITY";

    /* renamed from: i */
    private static final String f16546i = "#EXT-X-DISCONTINUITY-SEQUENCE";

    /* renamed from: j */
    private static final String f16547j = "#EXT-X-PROGRAM-DATE-TIME";

    /* renamed from: k */
    private static final String f16548k = "#EXT-X-MAP";

    /* renamed from: l */
    private static final String f16549l = "#EXT-X-INDEPENDENT-SEGMENTS";

    /* renamed from: m */
    private static final String f16550m = "#EXTINF";

    /* renamed from: n */
    private static final String f16551n = "#EXT-X-MEDIA-SEQUENCE";

    /* renamed from: o */
    private static final String f16552o = "#EXT-X-START";

    /* renamed from: p */
    private static final String f16553p = "#EXT-X-ENDLIST";

    /* renamed from: q */
    private static final String f16554q = "#EXT-X-KEY";

    /* renamed from: r */
    private static final String f16555r = "#EXT-X-BYTERANGE";

    /* renamed from: s */
    private static final String f16556s = "#EXT-X-GAP";

    /* renamed from: t */
    private static final String f16557t = "AUDIO";

    /* renamed from: u */
    private static final String f16558u = "VIDEO";

    /* renamed from: v */
    private static final String f16559v = "SUBTITLES";

    /* renamed from: w */
    private static final String f16560w = "CLOSED-CAPTIONS";

    /* renamed from: x */
    private static final String f16561x = "NONE";

    /* renamed from: y */
    private static final String f16562y = "AES-128";

    /* renamed from: z */
    private static final String f16563z = "SAMPLE-AES";

    /* renamed from: I */
    private static final Pattern f16512I = Pattern.compile("AVERAGE-BANDWIDTH=(\\d+)\\b");

    /* renamed from: J */
    private static final Pattern f16513J = Pattern.compile("AUDIO=\"(.+?)\"");

    /* renamed from: K */
    private static final Pattern f16514K = Pattern.compile("[^-]BANDWIDTH=(\\d+)\\b");

    /* renamed from: L */
    private static final Pattern f16515L = Pattern.compile("CODECS=\"(.+?)\"");

    /* renamed from: M */
    private static final Pattern f16516M = Pattern.compile("RESOLUTION=(\\d+x\\d+)");

    /* renamed from: N */
    private static final Pattern f16517N = Pattern.compile("FRAME-RATE=([\\d\\.]+)\\b");

    /* renamed from: O */
    private static final Pattern f16518O = Pattern.compile("#EXT-X-TARGETDURATION:(\\d+)\\b");

    /* renamed from: P */
    private static final Pattern f16519P = Pattern.compile("#EXT-X-VERSION:(\\d+)\\b");

    /* renamed from: Q */
    private static final Pattern f16520Q = Pattern.compile("#EXT-X-PLAYLIST-TYPE:(.+)\\b");

    /* renamed from: R */
    private static final Pattern f16521R = Pattern.compile("#EXT-X-MEDIA-SEQUENCE:(\\d+)\\b");

    /* renamed from: S */
    private static final Pattern f16522S = Pattern.compile("#EXTINF:([\\d\\.]+)\\b");

    /* renamed from: T */
    private static final Pattern f16523T = Pattern.compile("TIME-OFFSET=(-?[\\d\\.]+)\\b");

    /* renamed from: U */
    private static final Pattern f16524U = Pattern.compile("#EXT-X-BYTERANGE:(\\d+(?:@\\d+)?)\\b");

    /* renamed from: V */
    private static final Pattern f16525V = Pattern.compile("BYTERANGE=\"(\\d+(?:@\\d+)?)\\b\"");

    /* renamed from: W */
    private static final Pattern f16526W = Pattern.compile("METHOD=(NONE|AES-128|SAMPLE-AES|SAMPLE-AES-CENC|SAMPLE-AES-CTR)\\s*(,|$)");

    /* renamed from: X */
    private static final Pattern f16527X = Pattern.compile("KEYFORMAT=\"(.+?)\"");

    /* renamed from: Y */
    private static final Pattern f16528Y = Pattern.compile("URI=\"(.+?)\"");

    /* renamed from: Z */
    private static final Pattern f16529Z = Pattern.compile("IV=([^,.*]+)");

    /* renamed from: aa */
    private static final Pattern f16531aa = Pattern.compile("TYPE=(AUDIO|VIDEO|SUBTITLES|CLOSED-CAPTIONS)");

    /* renamed from: ab */
    private static final Pattern f16532ab = Pattern.compile("LANGUAGE=\"(.+?)\"");

    /* renamed from: ac */
    private static final Pattern f16533ac = Pattern.compile("NAME=\"(.+?)\"");

    /* renamed from: ad */
    private static final Pattern f16534ad = Pattern.compile("GROUP-ID=\"(.+?)\"");

    /* renamed from: ae */
    private static final Pattern f16535ae = Pattern.compile("INSTREAM-ID=\"((?:CC|SERVICE)\\d+)\"");

    /* renamed from: af */
    private static final Pattern f16536af = m21631b("AUTOSELECT");

    /* renamed from: ag */
    private static final Pattern f16537ag = m21631b("DEFAULT");

    /* renamed from: ah */
    private static final Pattern f16538ah = m21631b("FORCED");

    /* renamed from: a */
    public HlsPlaylist mo20431b(Uri uri, InputStream inputStream) throws IOException {
        String trim;
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        ArrayDeque arrayDeque = new ArrayDeque();
        try {
            if (m21638a(bufferedReader)) {
                while (true) {
                    String readLine = bufferedReader.readLine();
                    if (readLine != null) {
                        trim = readLine.trim();
                        if (!trim.isEmpty()) {
                            if (!trim.startsWith(f16542e)) {
                                if (trim.startsWith(f16544g) || trim.startsWith(f16551n) || trim.startsWith(f16550m) || trim.startsWith(f16554q) || trim.startsWith(f16555r) || trim.equals(f16545h) || trim.equals(f16546i) || trim.equals(f16553p)) {
                                    break;
                                }
                                arrayDeque.add(trim);
                            } else {
                                arrayDeque.add(trim);
                                return m21639a(new C2352a(arrayDeque, bufferedReader), uri.toString());
                            }
                        }
                    } else {
                        C2493ab.m20373a(bufferedReader);
                        throw new ParserException("Failed to parse the playlist, could not identify any tags.");
                    }
                }
                arrayDeque.add(trim);
                return m21632b(new C2352a(arrayDeque, bufferedReader), uri.toString());
            }
            throw new UnrecognizedInputFormatException("Input does not start with the #EXTM3U header.", uri);
        } finally {
            C2493ab.m20373a(bufferedReader);
        }
    }

    /* renamed from: a */
    private static boolean m21638a(BufferedReader bufferedReader) throws IOException {
        int read = bufferedReader.read();
        if (read == 239) {
            if (!(bufferedReader.read() == 187 && bufferedReader.read() == 191)) {
                return false;
            }
            read = bufferedReader.read();
        }
        int a = m21637a(bufferedReader, true, read);
        for (int i = 0; i < 7; i++) {
            if (a != f16530a.charAt(i)) {
                return false;
            }
            a = bufferedReader.read();
        }
        return C2493ab.m20391a(m21637a(bufferedReader, false, a));
    }

    /* renamed from: a */
    private static int m21637a(BufferedReader bufferedReader, boolean z, int i) throws IOException {
        while (i != -1 && Character.isWhitespace(i) && (z || !C2493ab.m20391a(i))) {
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
    private static com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist m21639a(com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.C2352a r26, java.lang.String r27) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 532
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.m21639a(com.google.android.exoplayer2.source.hls.playlist.d$a, java.lang.String):com.google.android.exoplayer2.source.hls.playlist.b");
    }

    /* renamed from: a */
    private static int m21636a(String str) {
        int i = 0;
        int i2 = (m21633a(str, f16537ag, false) ? 1 : 0) | (m21633a(str, f16538ah, false) ? 2 : 0);
        if (m21633a(str, f16536af, false)) {
            i = 4;
        }
        return i2 | i;
    }

    /* renamed from: b */
    private static HlsMediaPlaylist m21632b(C2352a aVar, String str) throws IOException {
        DrmInitData.SchemeData a;
        String str2;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        long j = C2061C.f13111b;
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
        HlsMediaPlaylist.C2347a aVar2 = null;
        while (aVar.m21626a()) {
            String b = aVar.m21625b();
            if (b.startsWith(f16539b)) {
                arrayList2.add(b);
            }
            if (b.startsWith(f16541d)) {
                String e = m21627e(b, f16520Q);
                if ("VOD".equals(e)) {
                    i2 = 1;
                } else if ("EVENT".equals(e)) {
                    i2 = 2;
                }
            } else if (b.startsWith(f16552o)) {
                j = (long) (m21629c(b, f16523T) * 1000000.0d);
            } else if (b.startsWith(f16548k)) {
                String e2 = m21627e(b, f16528Y);
                String d = m21628d(b, f16525V);
                if (d != null) {
                    String[] split = d.split("@");
                    j7 = Long.parseLong(split[0]);
                    if (split.length > 1) {
                        j5 = Long.parseLong(split[1]);
                    }
                }
                aVar2 = new HlsMediaPlaylist.C2347a(e2, j5, j7);
                j5 = 0;
                j7 = -1;
            } else if (b.startsWith(f16544g)) {
                j2 = 1000000 * m21634a(b, f16518O);
            } else if (b.startsWith(f16551n)) {
                j6 = m21630b(b, f16521R);
                j4 = j6;
            } else if (b.startsWith(f16540c)) {
                i4 = m21634a(b, f16519P);
            } else if (b.startsWith(f16550m)) {
                j9 = (long) (m21629c(b, f16522S) * 1000000.0d);
            } else if (b.startsWith(f16554q)) {
                String d2 = m21628d(b, f16526W);
                String d3 = m21628d(b, f16527X);
                if (!f16561x.equals(d2)) {
                    String d4 = m21628d(b, f16529Z);
                    if (!f16506C.equals(d3) && d3 != null) {
                        if (!(d2 == null || (a = m21635a(b, d3)) == null)) {
                            drmInitData = new DrmInitData((f16504A.equals(d2) || f16505B.equals(d2)) ? C2061C.f13120bd : C2061C.f13123bg, a);
                            str4 = d4;
                            str3 = null;
                        }
                        str4 = d4;
                        str3 = null;
                    } else if (f16562y.equals(d2)) {
                        str3 = m21627e(b, f16528Y);
                        str4 = d4;
                    } else {
                        str4 = d4;
                        str3 = null;
                    }
                } else {
                    str3 = null;
                    str4 = null;
                }
            } else if (b.startsWith(f16555r)) {
                String[] split2 = m21627e(b, f16524U).split("@");
                j7 = Long.parseLong(split2[0]);
                if (split2.length > 1) {
                    j5 = Long.parseLong(split2[1]);
                }
            } else if (b.startsWith(f16546i)) {
                i3 = Integer.parseInt(b.substring(b.indexOf(58) + 1));
                z = true;
            } else if (b.equals(f16545h)) {
                i++;
            } else if (b.startsWith(f16547j)) {
                if (j3 == 0) {
                    j3 = C2061C.m23804b(C2493ab.m20323g(b.substring(b.indexOf(58) + 1))) - j8;
                }
            } else if (b.equals(f16556s)) {
                z4 = true;
            } else if (b.equals(f16549l)) {
                z2 = true;
            } else if (b.equals(f16553p)) {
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
                arrayList.add(new HlsMediaPlaylist.C2347a(b, aVar2, j9, i, j8, str3, str2, j5, j7, z4));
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
    private static DrmInitData.SchemeData m21635a(String str, String str2) throws ParserException {
        if (f16507D.equals(str2)) {
            String e = m21627e(str, f16528Y);
            return new DrmInitData.SchemeData(C2061C.f13127bk, MimeTypes.f18431e, Base64.decode(e.substring(e.indexOf(44)), 0));
        } else if (!f16508E.equals(str2)) {
            return null;
        } else {
            try {
                return new DrmInitData.SchemeData(C2061C.f13127bk, "hls", str.getBytes("UTF-8"));
            } catch (UnsupportedEncodingException e2) {
                throw new ParserException(e2);
            }
        }
    }

    /* renamed from: a */
    private static int m21634a(String str, Pattern pattern) throws ParserException {
        return Integer.parseInt(m21627e(str, pattern));
    }

    /* renamed from: b */
    private static long m21630b(String str, Pattern pattern) throws ParserException {
        return Long.parseLong(m21627e(str, pattern));
    }

    /* renamed from: c */
    private static double m21629c(String str, Pattern pattern) throws ParserException {
        return Double.parseDouble(m21627e(str, pattern));
    }

    /* renamed from: d */
    private static String m21628d(String str, Pattern pattern) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            return matcher.group(1);
        }
        return null;
    }

    /* renamed from: e */
    private static String m21627e(String str, Pattern pattern) throws ParserException {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find() && matcher.groupCount() == 1) {
            return matcher.group(1);
        }
        throw new ParserException("Couldn't match " + pattern.pattern() + " in " + str);
    }

    /* renamed from: a */
    private static boolean m21633a(String str, Pattern pattern, boolean z) {
        Matcher matcher = pattern.matcher(str);
        return matcher.find() ? matcher.group(1).equals(f16509F) : z;
    }

    /* renamed from: b */
    private static Pattern m21631b(String str) {
        return Pattern.compile(str + "=(" + f16510G + "|" + f16509F + ")");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: HlsPlaylistParser.java */
    /* renamed from: com.google.android.exoplayer2.source.hls.playlist.d$a */
    /* loaded from: classes.dex */
    public static class C2352a {

        /* renamed from: a */
        private final BufferedReader f16564a;

        /* renamed from: b */
        private final Queue<String> f16565b;

        /* renamed from: c */
        private String f16566c;

        public C2352a(Queue<String> queue, BufferedReader bufferedReader) {
            this.f16565b = queue;
            this.f16564a = bufferedReader;
        }

        /* renamed from: a */
        public boolean m21626a() throws IOException {
            if (this.f16566c != null) {
                return true;
            }
            if (!this.f16565b.isEmpty()) {
                this.f16566c = this.f16565b.poll();
                return true;
            }
            do {
                String readLine = this.f16564a.readLine();
                this.f16566c = readLine;
                if (readLine == null) {
                    return false;
                }
                this.f16566c = this.f16566c.trim();
            } while (this.f16566c.isEmpty());
            return true;
        }

        /* renamed from: b */
        public String m21625b() throws IOException {
            if (!m21626a()) {
                return null;
            }
            String str = this.f16566c;
            this.f16566c = null;
            return str;
        }
    }
}
