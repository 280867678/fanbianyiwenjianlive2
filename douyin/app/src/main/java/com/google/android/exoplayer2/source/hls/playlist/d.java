package com.google.android.exoplayer2.source.hls.playlist;

import android.net.Uri;
import android.util.Base64;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.source.UnrecognizedInputFormatException;
import com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist;
import com.google.android.exoplayer2.upstream.s;
import com.google.android.exoplayer2.util.b0;
import com.google.android.exoplayer2.util.n;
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

/* compiled from: HlsPlaylistParser.java */
/* loaded from: classes.dex */
public final class d implements s.a<c> {
    private static final String A = "SAMPLE-AES-CENC";
    private static final String B = "SAMPLE-AES-CTR";
    private static final String C = "identity";
    private static final String D = "urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed";
    private static final String E = "com.widevine";
    private static final String F = "YES";
    private static final String G = "NO";
    private static final String H = "CLOSED-CAPTIONS=NONE";

    /* renamed from: a  reason: collision with root package name */
    private static final String f5258a = "#EXTM3U";

    /* renamed from: b  reason: collision with root package name */
    private static final String f5259b = "#EXT";

    /* renamed from: c  reason: collision with root package name */
    private static final String f5260c = "#EXT-X-VERSION";

    /* renamed from: d  reason: collision with root package name */
    private static final String f5261d = "#EXT-X-PLAYLIST-TYPE";
    private static final String e = "#EXT-X-STREAM-INF";
    private static final String f = "#EXT-X-MEDIA";
    private static final String g = "#EXT-X-TARGETDURATION";
    private static final String h = "#EXT-X-DISCONTINUITY";
    private static final String i = "#EXT-X-DISCONTINUITY-SEQUENCE";
    private static final String j = "#EXT-X-PROGRAM-DATE-TIME";
    private static final String k = "#EXT-X-MAP";
    private static final String l = "#EXT-X-INDEPENDENT-SEGMENTS";
    private static final String m = "#EXTINF";
    private static final String n = "#EXT-X-MEDIA-SEQUENCE";
    private static final String o = "#EXT-X-START";
    private static final String p = "#EXT-X-ENDLIST";
    private static final String q = "#EXT-X-KEY";
    private static final String r = "#EXT-X-BYTERANGE";
    private static final String s = "#EXT-X-GAP";
    private static final String t = "AUDIO";
    private static final String u = "VIDEO";
    private static final String v = "SUBTITLES";
    private static final String w = "CLOSED-CAPTIONS";
    private static final String x = "NONE";
    private static final String y = "AES-128";
    private static final String z = "SAMPLE-AES";
    private static final Pattern I = Pattern.compile("AVERAGE-BANDWIDTH=(\\d+)\\b");
    private static final Pattern J = Pattern.compile("AUDIO=\"(.+?)\"");
    private static final Pattern K = Pattern.compile("[^-]BANDWIDTH=(\\d+)\\b");
    private static final Pattern L = Pattern.compile("CODECS=\"(.+?)\"");
    private static final Pattern M = Pattern.compile("RESOLUTION=(\\d+x\\d+)");
    private static final Pattern N = Pattern.compile("FRAME-RATE=([\\d\\.]+)\\b");
    private static final Pattern O = Pattern.compile("#EXT-X-TARGETDURATION:(\\d+)\\b");
    private static final Pattern P = Pattern.compile("#EXT-X-VERSION:(\\d+)\\b");
    private static final Pattern Q = Pattern.compile("#EXT-X-PLAYLIST-TYPE:(.+)\\b");
    private static final Pattern R = Pattern.compile("#EXT-X-MEDIA-SEQUENCE:(\\d+)\\b");
    private static final Pattern S = Pattern.compile("#EXTINF:([\\d\\.]+)\\b");
    private static final Pattern T = Pattern.compile("TIME-OFFSET=(-?[\\d\\.]+)\\b");
    private static final Pattern U = Pattern.compile("#EXT-X-BYTERANGE:(\\d+(?:@\\d+)?)\\b");
    private static final Pattern V = Pattern.compile("BYTERANGE=\"(\\d+(?:@\\d+)?)\\b\"");
    private static final Pattern W = Pattern.compile("METHOD=(NONE|AES-128|SAMPLE-AES|SAMPLE-AES-CENC|SAMPLE-AES-CTR)\\s*(,|$)");
    private static final Pattern X = Pattern.compile("KEYFORMAT=\"(.+?)\"");
    private static final Pattern Y = Pattern.compile("URI=\"(.+?)\"");
    private static final Pattern Z = Pattern.compile("IV=([^,.*]+)");
    private static final Pattern a0 = Pattern.compile("TYPE=(AUDIO|VIDEO|SUBTITLES|CLOSED-CAPTIONS)");
    private static final Pattern b0 = Pattern.compile("LANGUAGE=\"(.+?)\"");
    private static final Pattern c0 = Pattern.compile("NAME=\"(.+?)\"");
    private static final Pattern d0 = Pattern.compile("GROUP-ID=\"(.+?)\"");
    private static final Pattern e0 = Pattern.compile("INSTREAM-ID=\"((?:CC|SERVICE)\\d+)\"");
    private static final Pattern f0 = a("AUTOSELECT");
    private static final Pattern g0 = a("DEFAULT");
    private static final Pattern h0 = a("FORCED");

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: HlsPlaylistParser.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private final BufferedReader f5262a;

        /* renamed from: b  reason: collision with root package name */
        private final Queue<String> f5263b;

        /* renamed from: c  reason: collision with root package name */
        private String f5264c;

        public a(Queue<String> queue, BufferedReader bufferedReader) {
            this.f5263b = queue;
            this.f5262a = bufferedReader;
        }

        public boolean a() throws IOException {
            if (this.f5264c != null) {
                return true;
            }
            if (!this.f5263b.isEmpty()) {
                this.f5264c = this.f5263b.poll();
                return true;
            }
            do {
                String readLine = this.f5262a.readLine();
                this.f5264c = readLine;
                if (readLine == null) {
                    return false;
                }
                this.f5264c = this.f5264c.trim();
            } while (this.f5264c.isEmpty());
            return true;
        }

        public String b() throws IOException {
            if (!a()) {
                return null;
            }
            String str = this.f5264c;
            this.f5264c = null;
            return str;
        }
    }

    private static int b(String str) {
        int i2 = 0;
        int i3 = (a(str, g0, false) ? 1 : 0) | (a(str, h0, false) ? 2 : 0);
        if (a(str, f0, false)) {
            i2 = 4;
        }
        return i3 | i2;
    }

    private static long c(String str, Pattern pattern) throws ParserException {
        return Long.parseLong(e(str, pattern));
    }

    private static String d(String str, Pattern pattern) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            return matcher.group(1);
        }
        return null;
    }

    private static String e(String str, Pattern pattern) throws ParserException {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find() && matcher.groupCount() == 1) {
            return matcher.group(1);
        }
        throw new ParserException("Couldn't match " + pattern.pattern() + " in " + str);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.exoplayer2.upstream.s.a
    public c a(Uri uri, InputStream inputStream) throws IOException {
        String trim;
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        ArrayDeque arrayDeque = new ArrayDeque();
        try {
            if (a(bufferedReader)) {
                while (true) {
                    String readLine = bufferedReader.readLine();
                    if (readLine != null) {
                        trim = readLine.trim();
                        if (!trim.isEmpty()) {
                            if (!trim.startsWith(e)) {
                                if (trim.startsWith(g) || trim.startsWith(n) || trim.startsWith(m) || trim.startsWith(q) || trim.startsWith(r) || trim.equals(h) || trim.equals(i) || trim.equals(p)) {
                                    break;
                                }
                                arrayDeque.add(trim);
                            } else {
                                arrayDeque.add(trim);
                                return a(new a(arrayDeque, bufferedReader), uri.toString());
                            }
                        }
                    } else {
                        b0.a(bufferedReader);
                        throw new ParserException("Failed to parse the playlist, could not identify any tags.");
                    }
                }
                arrayDeque.add(trim);
                return b(new a(arrayDeque, bufferedReader), uri.toString());
            }
            throw new UnrecognizedInputFormatException("Input does not start with the #EXTM3U header.", uri);
        } finally {
            b0.a(bufferedReader);
        }
    }

    private static HlsMediaPlaylist b(a aVar, String str) throws IOException {
        DrmInitData.SchemeData a2;
        String str2;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        long j2 = C.f4435b;
        long j3 = -9223372036854775807L;
        int i2 = 0;
        int i3 = 0;
        long j4 = 0;
        boolean z2 = false;
        int i4 = 0;
        long j5 = 0;
        int i5 = 1;
        boolean z3 = false;
        boolean z4 = false;
        DrmInitData drmInitData = null;
        long j6 = 0;
        long j7 = 0;
        boolean z5 = false;
        long j8 = -1;
        long j9 = 0;
        String str3 = null;
        String str4 = null;
        long j10 = 0;
        HlsMediaPlaylist.a aVar2 = null;
        while (aVar.a()) {
            String b2 = aVar.b();
            if (b2.startsWith(f5259b)) {
                arrayList2.add(b2);
            }
            if (b2.startsWith(f5261d)) {
                String e2 = e(b2, Q);
                if ("VOD".equals(e2)) {
                    i3 = 1;
                } else if ("EVENT".equals(e2)) {
                    i3 = 2;
                }
            } else if (b2.startsWith(o)) {
                j2 = (long) (a(b2, T) * 1000000.0d);
            } else if (b2.startsWith(k)) {
                String e3 = e(b2, Y);
                String d2 = d(b2, V);
                if (d2 != null) {
                    String[] split = d2.split("@");
                    j8 = Long.parseLong(split[0]);
                    if (split.length > 1) {
                        j6 = Long.parseLong(split[1]);
                    }
                }
                aVar2 = new HlsMediaPlaylist.a(e3, j6, j8);
                j6 = 0;
                j8 = -1;
            } else if (b2.startsWith(g)) {
                j3 = 1000000 * b(b2, O);
            } else if (b2.startsWith(n)) {
                j7 = c(b2, R);
                j5 = j7;
            } else if (b2.startsWith(f5260c)) {
                i5 = b(b2, P);
            } else if (b2.startsWith(m)) {
                j10 = (long) (a(b2, S) * 1000000.0d);
            } else if (b2.startsWith(q)) {
                String d3 = d(b2, W);
                String d4 = d(b2, X);
                if (!x.equals(d3)) {
                    String d5 = d(b2, Z);
                    if (C.equals(d4) || d4 == null) {
                        if (y.equals(d3)) {
                            str3 = e(b2, Y);
                            str4 = d5;
                        }
                    } else if (!(d3 == null || (a2 = a(b2, d4)) == null)) {
                        drmInitData = new DrmInitData((A.equals(d3) || B.equals(d3)) ? C.d1 : C.g1, a2);
                    }
                    str4 = d5;
                    str3 = null;
                } else {
                    str3 = null;
                    str4 = null;
                }
            } else if (b2.startsWith(r)) {
                String[] split2 = e(b2, U).split("@");
                j8 = Long.parseLong(split2[0]);
                if (split2.length > 1) {
                    j6 = Long.parseLong(split2[1]);
                }
            } else if (b2.startsWith(i)) {
                i4 = Integer.parseInt(b2.substring(b2.indexOf(58) + 1));
                z2 = true;
            } else if (b2.equals(h)) {
                i2++;
            } else if (b2.startsWith(j)) {
                if (j4 == 0) {
                    j4 = C.a(b0.i(b2.substring(b2.indexOf(58) + 1))) - j9;
                }
            } else if (b2.equals(s)) {
                z5 = true;
            } else if (b2.equals(l)) {
                z3 = true;
            } else if (b2.equals(p)) {
                z4 = true;
            } else if (!b2.startsWith("#")) {
                if (str3 == null) {
                    str2 = null;
                } else {
                    str2 = str4 != null ? str4 : Long.toHexString(j7);
                }
                j7++;
                int i6 = (j8 > (-1L) ? 1 : (j8 == (-1L) ? 0 : -1));
                if (i6 == 0) {
                    j6 = 0;
                }
                arrayList.add(new HlsMediaPlaylist.a(b2, aVar2, j10, i2, j9, str3, str2, j6, j8, z5));
                j9 += j10;
                if (i6 != 0) {
                    j6 += j8;
                }
                z5 = false;
                j8 = -1;
                j10 = 0;
            }
        }
        return new HlsMediaPlaylist(i3, str, arrayList2, j2, j4, z2, i4, j5, i5, j3, z3, z4, j4 != 0, drmInitData, arrayList);
    }

    private static boolean a(BufferedReader bufferedReader) throws IOException {
        int read = bufferedReader.read();
        if (read == 239) {
            if (!(bufferedReader.read() == 187 && bufferedReader.read() == 191)) {
                return false;
            }
            read = bufferedReader.read();
        }
        int a2 = a(bufferedReader, true, read);
        for (int i2 = 0; i2 < 7; i2++) {
            if (a2 != f5258a.charAt(i2)) {
                return false;
            }
            a2 = bufferedReader.read();
        }
        return b0.h(a(bufferedReader, false, a2));
    }

    private static int a(BufferedReader bufferedReader, boolean z2, int i2) throws IOException {
        while (i2 != -1 && Character.isWhitespace(i2) && (z2 || !b0.h(i2))) {
            i2 = bufferedReader.read();
        }
        return i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01bb  */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static com.google.android.exoplayer2.source.hls.playlist.b a(com.google.android.exoplayer2.source.hls.playlist.d.a r26, java.lang.String r27) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 518
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.hls.playlist.d.a(com.google.android.exoplayer2.source.hls.playlist.d$a, java.lang.String):com.google.android.exoplayer2.source.hls.playlist.b");
    }

    private static int b(String str, Pattern pattern) throws ParserException {
        return Integer.parseInt(e(str, pattern));
    }

    private static DrmInitData.SchemeData a(String str, String str2) throws ParserException {
        if (D.equals(str2)) {
            String e2 = e(str, Y);
            return new DrmInitData.SchemeData(C.k1, n.e, Base64.decode(e2.substring(e2.indexOf(44)), 0));
        } else if (!E.equals(str2)) {
            return null;
        } else {
            try {
                return new DrmInitData.SchemeData(C.k1, "hls", str.getBytes("UTF-8"));
            } catch (UnsupportedEncodingException e3) {
                throw new ParserException(e3);
            }
        }
    }

    private static double a(String str, Pattern pattern) throws ParserException {
        return Double.parseDouble(e(str, pattern));
    }

    private static boolean a(String str, Pattern pattern, boolean z2) {
        Matcher matcher = pattern.matcher(str);
        return matcher.find() ? matcher.group(1).equals(F) : z2;
    }

    private static Pattern a(String str) {
        return Pattern.compile(str + "=(" + G + "|" + F + ")");
    }
}
