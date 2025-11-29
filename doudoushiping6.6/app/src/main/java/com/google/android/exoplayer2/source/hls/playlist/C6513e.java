package com.google.android.exoplayer2.source.hls.playlist;

import android.net.Uri;
import android.util.Base64;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.source.UnrecognizedInputFormatException;
import com.google.android.exoplayer2.source.hls.playlist.C6509c;
import com.google.android.exoplayer2.upstream.C6800t;
import com.google.android.exoplayer2.util.C6812ad;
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

/* renamed from: com.google.android.exoplayer2.source.hls.playlist.e */
/* loaded from: classes4.dex */
public final class C6513e implements C6800t.AbstractC6801a<AbstractC6512d> {

    /* renamed from: A */
    private static final String f20648A = "SAMPLE-AES-CENC";

    /* renamed from: B */
    private static final String f20649B = "SAMPLE-AES-CTR";

    /* renamed from: C */
    private static final String f20650C = "identity";

    /* renamed from: D */
    private static final String f20651D = "urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed";

    /* renamed from: E */
    private static final String f20652E = "com.widevine";

    /* renamed from: F */
    private static final String f20653F = "YES";

    /* renamed from: G */
    private static final String f20654G = "NO";

    /* renamed from: H */
    private static final String f20655H = "CLOSED-CAPTIONS=NONE";

    /* renamed from: a */
    private static final String f20674a = "#EXTM3U";

    /* renamed from: b */
    private static final String f20683b = "#EXT";

    /* renamed from: c */
    private static final String f20684c = "#EXT-X-VERSION";

    /* renamed from: d */
    private static final String f20685d = "#EXT-X-PLAYLIST-TYPE";

    /* renamed from: e */
    private static final String f20686e = "#EXT-X-STREAM-INF";

    /* renamed from: f */
    private static final String f20687f = "#EXT-X-MEDIA";

    /* renamed from: g */
    private static final String f20688g = "#EXT-X-TARGETDURATION";

    /* renamed from: h */
    private static final String f20689h = "#EXT-X-DISCONTINUITY";

    /* renamed from: i */
    private static final String f20690i = "#EXT-X-DISCONTINUITY-SEQUENCE";

    /* renamed from: j */
    private static final String f20691j = "#EXT-X-PROGRAM-DATE-TIME";

    /* renamed from: k */
    private static final String f20692k = "#EXT-X-MAP";

    /* renamed from: l */
    private static final String f20693l = "#EXT-X-INDEPENDENT-SEGMENTS";

    /* renamed from: m */
    private static final String f20694m = "#EXTINF";

    /* renamed from: n */
    private static final String f20695n = "#EXT-X-MEDIA-SEQUENCE";

    /* renamed from: o */
    private static final String f20696o = "#EXT-X-START";

    /* renamed from: p */
    private static final String f20697p = "#EXT-X-ENDLIST";

    /* renamed from: q */
    private static final String f20698q = "#EXT-X-KEY";

    /* renamed from: r */
    private static final String f20699r = "#EXT-X-BYTERANGE";

    /* renamed from: s */
    private static final String f20700s = "#EXT-X-GAP";

    /* renamed from: t */
    private static final String f20701t = "AUDIO";

    /* renamed from: u */
    private static final String f20702u = "VIDEO";

    /* renamed from: v */
    private static final String f20703v = "SUBTITLES";

    /* renamed from: w */
    private static final String f20704w = "CLOSED-CAPTIONS";

    /* renamed from: x */
    private static final String f20705x = "NONE";

    /* renamed from: y */
    private static final String f20706y = "AES-128";

    /* renamed from: z */
    private static final String f20707z = "SAMPLE-AES";

    /* renamed from: I */
    private static final Pattern f20656I = Pattern.compile("AVERAGE-BANDWIDTH=(\\d+)\\b");

    /* renamed from: J */
    private static final Pattern f20657J = Pattern.compile("AUDIO=\"(.+?)\"");

    /* renamed from: K */
    private static final Pattern f20658K = Pattern.compile("[^-]BANDWIDTH=(\\d+)\\b");

    /* renamed from: L */
    private static final Pattern f20659L = Pattern.compile("CODECS=\"(.+?)\"");

    /* renamed from: M */
    private static final Pattern f20660M = Pattern.compile("RESOLUTION=(\\d+x\\d+)");

    /* renamed from: N */
    private static final Pattern f20661N = Pattern.compile("FRAME-RATE=([\\d\\.]+)\\b");

    /* renamed from: O */
    private static final Pattern f20662O = Pattern.compile("#EXT-X-TARGETDURATION:(\\d+)\\b");

    /* renamed from: P */
    private static final Pattern f20663P = Pattern.compile("#EXT-X-VERSION:(\\d+)\\b");

    /* renamed from: Q */
    private static final Pattern f20664Q = Pattern.compile("#EXT-X-PLAYLIST-TYPE:(.+)\\b");

    /* renamed from: R */
    private static final Pattern f20665R = Pattern.compile("#EXT-X-MEDIA-SEQUENCE:(\\d+)\\b");

    /* renamed from: S */
    private static final Pattern f20666S = Pattern.compile("#EXTINF:([\\d\\.]+)\\b");

    /* renamed from: T */
    private static final Pattern f20667T = Pattern.compile("TIME-OFFSET=(-?[\\d\\.]+)\\b");

    /* renamed from: U */
    private static final Pattern f20668U = Pattern.compile("#EXT-X-BYTERANGE:(\\d+(?:@\\d+)?)\\b");

    /* renamed from: V */
    private static final Pattern f20669V = Pattern.compile("BYTERANGE=\"(\\d+(?:@\\d+)?)\\b\"");

    /* renamed from: W */
    private static final Pattern f20670W = Pattern.compile("METHOD=(NONE|AES-128|SAMPLE-AES|SAMPLE-AES-CENC|SAMPLE-AES-CTR)\\s*(,|$)");

    /* renamed from: X */
    private static final Pattern f20671X = Pattern.compile("KEYFORMAT=\"(.+?)\"");

    /* renamed from: Y */
    private static final Pattern f20672Y = Pattern.compile("URI=\"(.+?)\"");

    /* renamed from: Z */
    private static final Pattern f20673Z = Pattern.compile("IV=([^,.*]+)");

    /* renamed from: aa */
    private static final Pattern f20675aa = Pattern.compile("TYPE=(AUDIO|VIDEO|SUBTITLES|CLOSED-CAPTIONS)");

    /* renamed from: ab */
    private static final Pattern f20676ab = Pattern.compile("LANGUAGE=\"(.+?)\"");

    /* renamed from: ac */
    private static final Pattern f20677ac = Pattern.compile("NAME=\"(.+?)\"");

    /* renamed from: ad */
    private static final Pattern f20678ad = Pattern.compile("GROUP-ID=\"(.+?)\"");

    /* renamed from: ae */
    private static final Pattern f20679ae = Pattern.compile("INSTREAM-ID=\"((?:CC|SERVICE)\\d+)\"");

    /* renamed from: af */
    private static final Pattern f20680af = m49056b("AUTOSELECT");

    /* renamed from: ag */
    private static final Pattern f20681ag = m49056b("DEFAULT");

    /* renamed from: ah */
    private static final Pattern f20682ah = m49056b("FORCED");

    /* renamed from: a */
    public AbstractC6512d mo47853b(Uri uri, InputStream inputStream) throws IOException {
        String trim;
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        ArrayDeque arrayDeque = new ArrayDeque();
        try {
            if (m49063a(bufferedReader)) {
                while (true) {
                    String readLine = bufferedReader.readLine();
                    if (readLine != null) {
                        trim = readLine.trim();
                        if (!trim.isEmpty()) {
                            if (!trim.startsWith(f20686e)) {
                                if (trim.startsWith(f20688g) || trim.startsWith(f20695n) || trim.startsWith(f20694m) || trim.startsWith(f20698q) || trim.startsWith(f20699r) || trim.equals(f20689h) || trim.equals(f20690i) || trim.equals(f20697p)) {
                                    break;
                                }
                                arrayDeque.add(trim);
                            } else {
                                arrayDeque.add(trim);
                                return m49064a(new C6514a(arrayDeque, bufferedReader), uri.toString());
                            }
                        }
                    } else {
                        C6812ad.m47781a(bufferedReader);
                        throw new ParserException("Failed to parse the playlist, could not identify any tags.");
                    }
                }
                arrayDeque.add(trim);
                return m49057b(new C6514a(arrayDeque, bufferedReader), uri.toString());
            }
            throw new UnrecognizedInputFormatException("Input does not start with the #EXTM3U header.", uri);
        } finally {
            C6812ad.m47781a(bufferedReader);
        }
    }

    /* renamed from: a */
    private static boolean m49063a(BufferedReader bufferedReader) throws IOException {
        int read = bufferedReader.read();
        if (read == 239) {
            if (!(bufferedReader.read() == 187 && bufferedReader.read() == 191)) {
                return false;
            }
            read = bufferedReader.read();
        }
        int a = m49062a(bufferedReader, true, read);
        for (int i = 0; i < 7; i++) {
            if (a != f20674a.charAt(i)) {
                return false;
            }
            a = bufferedReader.read();
        }
        return C6812ad.m47799a(m49062a(bufferedReader, false, a));
    }

    /* renamed from: a */
    private static int m49062a(BufferedReader bufferedReader, boolean z, int i) throws IOException {
        while (i != -1 && Character.isWhitespace(i) && (z || !C6812ad.m47799a(i))) {
            i = bufferedReader.read();
        }
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01bb  */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.List] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static com.google.android.exoplayer2.source.hls.playlist.C6507b m49064a(com.google.android.exoplayer2.source.hls.playlist.C6513e.C6514a r26, java.lang.String r27) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 518
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.hls.playlist.C6513e.m49064a(com.google.android.exoplayer2.source.hls.playlist.e$a, java.lang.String):com.google.android.exoplayer2.source.hls.playlist.b");
    }

    /* renamed from: a */
    private static int m49061a(String str) {
        int i = 0;
        int i2 = (m49058a(str, f20681ag, false) ? 1 : 0) | (m49058a(str, f20682ah, false) ? 2 : 0);
        if (m49058a(str, f20680af, false)) {
            i = 4;
        }
        return i2 | i;
    }

    /* renamed from: b */
    private static C6509c m49057b(C6514a aVar, String str) throws IOException {
        DrmInitData.SchemeData a;
        String str2;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        long j = C6011c.f17743b;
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
        C6509c.C6511b bVar = null;
        while (aVar.m49051a()) {
            String b = aVar.m49050b();
            if (b.startsWith(f20683b)) {
                arrayList2.add(b);
            }
            if (b.startsWith(f20685d)) {
                String e = m49052e(b, f20664Q);
                if ("VOD".equals(e)) {
                    i2 = 1;
                } else if ("EVENT".equals(e)) {
                    i2 = 2;
                }
            } else if (b.startsWith(f20696o)) {
                j = (long) (m49054c(b, f20667T) * 1000000.0d);
            } else if (b.startsWith(f20692k)) {
                String e2 = m49052e(b, f20672Y);
                String d = m49053d(b, f20669V);
                if (d != null) {
                    String[] split = d.split("@");
                    j7 = Long.parseLong(split[0]);
                    if (split.length > 1) {
                        j5 = Long.parseLong(split[1]);
                    }
                }
                bVar = new C6509c.C6511b(e2, j5, j7);
                j5 = 0;
                j7 = -1;
            } else if (b.startsWith(f20688g)) {
                j2 = 1000000 * m49059a(b, f20662O);
            } else if (b.startsWith(f20695n)) {
                j6 = m49055b(b, f20665R);
                j4 = j6;
            } else if (b.startsWith(f20684c)) {
                i4 = m49059a(b, f20663P);
            } else if (b.startsWith(f20694m)) {
                j9 = (long) (m49054c(b, f20666S) * 1000000.0d);
            } else if (b.startsWith(f20698q)) {
                String d2 = m49053d(b, f20670W);
                String d3 = m49053d(b, f20671X);
                if (!"NONE".equals(d2)) {
                    String d4 = m49053d(b, f20673Z);
                    if ("identity".equals(d3) || d3 == null) {
                        if (f20706y.equals(d2)) {
                            str3 = m49052e(b, f20672Y);
                            str4 = d4;
                        }
                    } else if (!(d2 == null || (a = m49060a(b, d3)) == null)) {
                        drmInitData = new DrmInitData((f20648A.equals(d2) || f20649B.equals(d2)) ? C6011c.f17752bd : C6011c.f17755bg, a);
                    }
                    str4 = d4;
                    str3 = null;
                } else {
                    str3 = null;
                    str4 = null;
                }
            } else if (b.startsWith(f20699r)) {
                String[] split2 = m49052e(b, f20668U).split("@");
                j7 = Long.parseLong(split2[0]);
                if (split2.length > 1) {
                    j5 = Long.parseLong(split2[1]);
                }
            } else if (b.startsWith(f20690i)) {
                i3 = Integer.parseInt(b.substring(b.indexOf(58) + 1));
                z = true;
            } else if (b.equals(f20689h)) {
                i++;
            } else if (b.startsWith(f20691j)) {
                if (j3 == 0) {
                    j3 = C6011c.m50781b(C6812ad.m47731g(b.substring(b.indexOf(58) + 1))) - j8;
                }
            } else if (b.equals(f20700s)) {
                z4 = true;
            } else if (b.equals(f20693l)) {
                z2 = true;
            } else if (b.equals(f20697p)) {
                z3 = true;
            } else if (!b.startsWith("#")) {
                if (str3 == null) {
                    str2 = null;
                } else {
                    str2 = str4 != null ? str4 : Long.toHexString(j6);
                }
                j6++;
                if (j7 == -1) {
                    j5 = 0;
                }
                arrayList.add(new C6509c.C6511b(b, bVar, j9, i, j8, str3, str2, j5, j7, z4));
                j8 += j9;
                if (j7 != -1) {
                    j5 += j7;
                }
                j7 = -1;
                z4 = false;
                j9 = 0;
            }
        }
        return new C6509c(i2, str, arrayList2, j, j3, z, i3, j4, i4, j2, z2, z3, j3 != 0, drmInitData, arrayList);
    }

    /* renamed from: a */
    private static DrmInitData.SchemeData m49060a(String str, String str2) throws ParserException {
        if (f20651D.equals(str2)) {
            String e = m49052e(str, f20672Y);
            return new DrmInitData.SchemeData(C6011c.f17759bk, "video/mp4", Base64.decode(e.substring(e.indexOf(44)), 0));
        } else if (!f20652E.equals(str2)) {
            return null;
        } else {
            try {
                return new DrmInitData.SchemeData(C6011c.f17759bk, "hls", str.getBytes("UTF-8"));
            } catch (UnsupportedEncodingException e2) {
                throw new ParserException(e2);
            }
        }
    }

    /* renamed from: a */
    private static int m49059a(String str, Pattern pattern) throws ParserException {
        return Integer.parseInt(m49052e(str, pattern));
    }

    /* renamed from: b */
    private static long m49055b(String str, Pattern pattern) throws ParserException {
        return Long.parseLong(m49052e(str, pattern));
    }

    /* renamed from: c */
    private static double m49054c(String str, Pattern pattern) throws ParserException {
        return Double.parseDouble(m49052e(str, pattern));
    }

    /* renamed from: d */
    private static String m49053d(String str, Pattern pattern) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            return matcher.group(1);
        }
        return null;
    }

    /* renamed from: e */
    private static String m49052e(String str, Pattern pattern) throws ParserException {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find() && matcher.groupCount() == 1) {
            return matcher.group(1);
        }
        throw new ParserException("Couldn't match " + pattern.pattern() + " in " + str);
    }

    /* renamed from: a */
    private static boolean m49058a(String str, Pattern pattern, boolean z) {
        Matcher matcher = pattern.matcher(str);
        return matcher.find() ? matcher.group(1).equals(f20653F) : z;
    }

    /* renamed from: b */
    private static Pattern m49056b(String str) {
        return Pattern.compile(str + "=(" + f20654G + "|" + f20653F + ")");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.source.hls.playlist.e$a */
    /* loaded from: classes4.dex */
    public static class C6514a {

        /* renamed from: a */
        private final BufferedReader f20708a;

        /* renamed from: b */
        private final Queue<String> f20709b;

        /* renamed from: c */
        private String f20710c;

        public C6514a(Queue<String> queue, BufferedReader bufferedReader) {
            this.f20709b = queue;
            this.f20708a = bufferedReader;
        }

        /* renamed from: a */
        public boolean m49051a() throws IOException {
            if (this.f20710c != null) {
                return true;
            }
            if (!this.f20709b.isEmpty()) {
                this.f20710c = this.f20709b.poll();
                return true;
            }
            do {
                String readLine = this.f20708a.readLine();
                this.f20710c = readLine;
                if (readLine == null) {
                    return false;
                }
                this.f20710c = this.f20710c.trim();
            } while (this.f20710c.isEmpty());
            return true;
        }

        /* renamed from: b */
        public String m49050b() throws IOException {
            if (!m49051a()) {
                return null;
            }
            String str = this.f20710c;
            this.f20710c = null;
            return str;
        }
    }
}
