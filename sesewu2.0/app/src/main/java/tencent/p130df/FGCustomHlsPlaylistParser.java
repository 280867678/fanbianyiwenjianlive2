package tencent.p130df;

import android.net.Uri;
import android.util.Base64;
import java.io.BufferedReader;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Queue;
import java.util.TreeMap;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import tencent.p056b5.DrmInitData;
import tencent.p185f6.HlsMasterPlaylist;
import tencent.p185f6.HlsMediaPlaylist;
import tencent.p185f6.HlsPlaylist;
import tencent.p185f6.HlsPlaylistParser;
import tencent.p461o3.AbstractApplicationC3661k;
import tencent.p583s1.outline;
import tencent.p676v1.C5708a;
import tencent.p679v4.C;
import tencent.p679v4.ParserException;
import tencent.p681v6.C5817h0;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p703vs.C5964j;
import tencent.p712w6.ParsingLoadable;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.df.c */
/* loaded from: classes.dex */
public final class FGCustomHlsPlaylistParser implements ParsingLoadable.AbstractC6151a<HlsPlaylist> {

    /* renamed from: a */
    public final HlsMasterPlaylist f7877a;

    /* renamed from: b */
    public final HlsMediaPlaylist f7878b;

    /* renamed from: c */
    public static final Pattern f7853c = Pattern.compile("AVERAGE-BANDWIDTH=(\\d+)\\b");

    /* renamed from: d */
    public static final Pattern f7854d = Pattern.compile("VIDEO=\"(.+?)\"");

    /* renamed from: e */
    public static final Pattern f7855e = Pattern.compile("AUDIO=\"(.+?)\"");

    /* renamed from: f */
    public static final Pattern f7856f = Pattern.compile("SUBTITLES=\"(.+?)\"");

    /* renamed from: g */
    public static final Pattern f7857g = Pattern.compile("CLOSED-CAPTIONS=\"(.+?)\"");

    /* renamed from: h */
    public static final Pattern f7858h = Pattern.compile("[^-]BANDWIDTH=(\\d+)\\b");

    /* renamed from: i */
    public static final Pattern f7859i = Pattern.compile("CHANNELS=\"(.+?)\"");

    /* renamed from: j */
    public static final Pattern f7860j = Pattern.compile("CODECS=\"(.+?)\"");

    /* renamed from: k */
    public static final Pattern f7861k = Pattern.compile("RESOLUTION=(\\d+x\\d+)");

    /* renamed from: l */
    public static final Pattern f7862l = Pattern.compile("FRAME-RATE=([\\d\\.]+)\\b");

    /* renamed from: m */
    public static final Pattern f7863m = Pattern.compile("#EXT-X-TARGETDURATION:(\\d+)\\b");

    /* renamed from: n */
    public static final Pattern f7864n = Pattern.compile("DURATION=([\\d\\.]+)\\b");

    /* renamed from: o */
    public static final Pattern f7865o = Pattern.compile("PART-TARGET=([\\d\\.]+)\\b");

    /* renamed from: p */
    public static final Pattern f7866p = Pattern.compile("#EXT-X-VERSION:(\\d+)\\b");

    /* renamed from: q */
    public static final Pattern f7867q = Pattern.compile("#EXT-X-PLAYLIST-TYPE:(.+)\\b");

    /* renamed from: r */
    public static final Pattern f7868r = Pattern.compile("CAN-SKIP-UNTIL=([\\d\\.]+)\\b");

    /* renamed from: s */
    public static final Pattern f7869s = m9078b("CAN-SKIP-DATERANGES");

    /* renamed from: t */
    public static final Pattern f7870t = Pattern.compile("SKIPPED-SEGMENTS=(\\d+)\\b");

    /* renamed from: u */
    public static final Pattern f7871u = Pattern.compile("[:|,]HOLD-BACK=([\\d\\.]+)\\b");

    /* renamed from: v */
    public static final Pattern f7872v = Pattern.compile("PART-HOLD-BACK=([\\d\\.]+)\\b");

    /* renamed from: w */
    public static final Pattern f7873w = m9078b("CAN-BLOCK-RELOAD");

    /* renamed from: x */
    public static final Pattern f7874x = Pattern.compile("#EXT-X-MEDIA-SEQUENCE:(\\d+)\\b");

    /* renamed from: y */
    public static final Pattern f7875y = Pattern.compile("#EXTINF:([\\d\\.]+)\\b");

    /* renamed from: z */
    public static final Pattern f7876z = Pattern.compile("#EXTINF:[\\d\\.]+\\b,(.+)");

    /* renamed from: A */
    public static final Pattern f7826A = Pattern.compile("LAST-MSN=(\\d+)\\b");

    /* renamed from: B */
    public static final Pattern f7827B = Pattern.compile("LAST-PART=(\\d+)\\b");

    /* renamed from: C */
    public static final Pattern f7828C = Pattern.compile("TIME-OFFSET=(-?[\\d\\.]+)\\b");

    /* renamed from: D */
    public static final Pattern f7829D = Pattern.compile("#EXT-X-BYTERANGE:(\\d+(?:@\\d+)?)\\b");

    /* renamed from: E */
    public static final Pattern f7830E = Pattern.compile("BYTERANGE=\"(\\d+(?:@\\d+)?)\\b\"");

    /* renamed from: F */
    public static final Pattern f7831F = Pattern.compile("BYTERANGE-START=(\\d+)\\b");

    /* renamed from: G */
    public static final Pattern f7832G = Pattern.compile("BYTERANGE-LENGTH=(\\d+)\\b");

    /* renamed from: H */
    public static final Pattern f7833H = Pattern.compile("METHOD=(NONE|AES-128|SAMPLE-AES|SAMPLE-AES-CENC|SAMPLE-AES-CTR)\\s*(?:,|$)");

    /* renamed from: I */
    public static final Pattern f7834I = Pattern.compile("KEYFORMAT=\"(.+?)\"");

    /* renamed from: J */
    public static final Pattern f7835J = Pattern.compile("KEYFORMATVERSIONS=\"(.+?)\"");

    /* renamed from: K */
    public static final Pattern f7836K = Pattern.compile("URI=\"(.+?)\"");

    /* renamed from: L */
    public static final Pattern f7837L = Pattern.compile("IV=([^,.*]+)");

    /* renamed from: M */
    public static final Pattern f7838M = Pattern.compile("TYPE=(AUDIO|VIDEO|SUBTITLES|CLOSED-CAPTIONS)");

    /* renamed from: N */
    public static final Pattern f7839N = Pattern.compile("TYPE=(PART|MAP)");

    /* renamed from: O */
    public static final Pattern f7840O = Pattern.compile("LANGUAGE=\"(.+?)\"");

    /* renamed from: P */
    public static final Pattern f7841P = Pattern.compile("NAME=\"(.+?)\"");

    /* renamed from: Q */
    public static final Pattern f7842Q = Pattern.compile("GROUP-ID=\"(.+?)\"");

    /* renamed from: R */
    public static final Pattern f7843R = Pattern.compile("CHARACTERISTICS=\"(.+?)\"");

    /* renamed from: S */
    public static final Pattern f7844S = Pattern.compile("INSTREAM-ID=\"((?:CC|SERVICE)\\d+)\"");

    /* renamed from: T */
    public static final Pattern f7845T = m9078b("AUTOSELECT");

    /* renamed from: U */
    public static final Pattern f7846U = m9078b("DEFAULT");

    /* renamed from: V */
    public static final Pattern f7847V = m9078b("FORCED");

    /* renamed from: W */
    public static final Pattern f7848W = m9078b("INDEPENDENT");

    /* renamed from: X */
    public static final Pattern f7849X = m9078b("GAP");

    /* renamed from: Y */
    public static final Pattern f7850Y = Pattern.compile("VALUE=\"(.+?)\"");

    /* renamed from: Z */
    public static final Pattern f7851Z = Pattern.compile("IMPORT=\"(.+?)\"");

    /* renamed from: a0 */
    public static final Pattern f7852a0 = Pattern.compile("\\{\\$([a-zA-Z0-9\\-_]+)\\}");

    /* compiled from: FGCustomHlsPlaylistParser.java */
    /* renamed from: tencent.df.c$a */
    /* loaded from: classes.dex */
    public static class C1575a {

        /* renamed from: a */
        public final BufferedReader f7879a;

        /* renamed from: b */
        public final Queue<String> f7880b;

        /* renamed from: c */
        public String f7881c;

        public C1575a(Queue<String> queue, BufferedReader bufferedReader) {
            this.f7880b = queue;
            this.f7879a = bufferedReader;
        }

        /* renamed from: a */
        public boolean m9060a() {
            String trim;
            if (this.f7881c != null) {
                return true;
            }
            if (!this.f7880b.isEmpty()) {
                String poll = this.f7880b.poll();
                Objects.requireNonNull(poll);
                this.f7881c = poll;
                return true;
            }
            do {
                String readLine = this.f7879a.readLine();
                this.f7881c = readLine;
                if (readLine == null) {
                    return false;
                }
                trim = readLine.trim();
                this.f7881c = trim;
            } while (trim.isEmpty());
            return true;
        }

        /* renamed from: b */
        public String m9059b() {
            if (m9060a()) {
                String str = this.f7881c;
                this.f7881c = null;
                return str;
            }
            throw new NoSuchElementException();
        }
    }

    public FGCustomHlsPlaylistParser(HlsMasterPlaylist fVar, HlsMediaPlaylist gVar) {
        this.f7877a = fVar;
        this.f7878b = gVar;
        File externalCacheDir = AbstractApplicationC3661k.f15444c.getExternalCacheDir();
        C5964j.m2155c(externalCacheDir);
        C5964j.m2149i(externalCacheDir.getAbsolutePath(), "/kh");
    }

    /* renamed from: b */
    public static Pattern m9078b(String str) {
        StringBuilder X = outline.m3642X(str, "=(", "NO", "|", "YES");
        X.append(")");
        return Pattern.compile(X.toString());
    }

    /* renamed from: c */
    public static DrmInitData m9077c(String str, DrmInitData.C1027b[] bVarArr) {
        DrmInitData.C1027b[] bVarArr2 = new DrmInitData.C1027b[bVarArr.length];
        for (int i = 0; i < bVarArr.length; i++) {
            bVarArr2[i] = bVarArr[i].m9767a(null);
        }
        return new DrmInitData(str, true, bVarArr2);
    }

    /* renamed from: d */
    public static String m9076d(long j, String str, String str2) {
        if (str == null) {
            return null;
        }
        return str2 != null ? str2 : Long.toHexString(j);
    }

    /* renamed from: e */
    public static double m9075e(String str, Pattern pattern) {
        return Double.parseDouble(m9063q(str, pattern, Collections.emptyMap()));
    }

    /* renamed from: f */
    public static DrmInitData.C1027b m9074f(String str, String str2, Map<String, String> map) {
        String o = m9065o(str, f7835J, "1", map);
        if ("urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed".equals(str2)) {
            String q = m9063q(str, f7836K, map);
            return new DrmInitData.C1027b(C.f21915d, null, "video/mp4", Base64.decode(q.substring(q.indexOf(44)), 0));
        } else if ("com.widevine".equals(str2)) {
            return new DrmInitData.C1027b(C.f21915d, null, "hls", C6958m0.m649D(str));
        } else {
            if (!"com.microsoft.playready".equals(str2) || !"1".equals(o)) {
                return null;
            }
            String q2 = m9063q(str, f7836K, map);
            byte[] decode = Base64.decode(q2.substring(q2.indexOf(44)), 0);
            UUID uuid = C.f21916e;
            return new DrmInitData.C1027b(uuid, null, "video/mp4", C5708a.m2934C(uuid, decode));
        }
    }

    /* renamed from: g */
    public static String m9073g(String str) {
        return ("SAMPLE-AES-CENC".equals(str) || "SAMPLE-AES-CTR".equals(str)) ? "cenc" : "cbcs";
    }

    /* renamed from: h */
    public static int m9072h(String str, Pattern pattern) {
        return Integer.parseInt(m9063q(str, pattern, Collections.emptyMap()));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0137, code lost:
        if (r6 > 0) goto L38;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v34 */
    /* JADX WARN: Type inference failed for: r12v35 */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static tencent.p185f6.HlsMasterPlaylist m9071i(tencent.p130df.FGCustomHlsPlaylistParser.C1575a r35, java.lang.String r36) {
        /*
            Method dump skipped, instructions count: 1332
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p130df.FGCustomHlsPlaylistParser.m9071i(tencent.df.c$a, java.lang.String):tencent.f6.f");
    }

    /* renamed from: k */
    public static boolean m9069k(String str, Pattern pattern, boolean z) {
        Matcher matcher = pattern.matcher(str);
        return matcher.find() ? "YES".equals(matcher.group(1)) : z;
    }

    /* renamed from: l */
    public static double m9068l(String str, Pattern pattern, double d) {
        Matcher matcher = pattern.matcher(str);
        if (!matcher.find()) {
            return d;
        }
        String group = matcher.group(1);
        Objects.requireNonNull(group);
        return Double.parseDouble(group);
    }

    /* renamed from: m */
    public static int m9067m(String str, Pattern pattern, int i) {
        Matcher matcher = pattern.matcher(str);
        if (!matcher.find()) {
            return i;
        }
        String group = matcher.group(1);
        Objects.requireNonNull(group);
        return Integer.parseInt(group);
    }

    /* renamed from: n */
    public static long m9066n(String str, Pattern pattern, long j) {
        Matcher matcher = pattern.matcher(str);
        if (!matcher.find()) {
            return j;
        }
        String group = matcher.group(1);
        Objects.requireNonNull(group);
        return Long.parseLong(group);
    }

    /* renamed from: o */
    public static String m9065o(String str, Pattern pattern, String str2, Map<String, String> map) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            str2 = matcher.group(1);
            Objects.requireNonNull(str2);
        }
        return (map.isEmpty() || str2 == null) ? str2 : m9062r(str2, map);
    }

    /* renamed from: p */
    public static String m9064p(String str, Pattern pattern, Map<String, String> map) {
        return m9065o(str, pattern, null, map);
    }

    /* renamed from: q */
    public static String m9063q(String str, Pattern pattern, Map<String, String> map) {
        String o = m9065o(str, pattern, null, map);
        if (o != null) {
            return o;
        }
        StringBuilder T = outline.m3646T("Couldn't match ");
        T.append(pattern.pattern());
        T.append(" in ");
        T.append(str);
        throw new ParserException(T.toString());
    }

    /* renamed from: r */
    public static String m9062r(String str, Map<String, String> map) {
        Matcher matcher = f7852a0.matcher(str);
        StringBuffer stringBuffer = new StringBuffer();
        while (matcher.find()) {
            String group = matcher.group(1);
            if (map.containsKey(group)) {
                matcher.appendReplacement(stringBuffer, Matcher.quoteReplacement(map.get(group)));
            }
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    /* renamed from: s */
    public static int m9061s(BufferedReader bufferedReader, boolean z, int i) {
        while (i != -1 && Character.isWhitespace(i) && (z || !C6958m0.m644I(i))) {
            i = bufferedReader.read();
        }
        return i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x007e, code lost:
        r1 = r0.readLine();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0082, code lost:
        if (r1 == null) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0084, code lost:
        r1 = r1.trim();
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x008c, code lost:
        if (r1.isEmpty() == false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0095, code lost:
        if (r1.startsWith("#EXT-X-STREAM-INF") == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0097, code lost:
        r8.add(r1);
        r7 = m9071i(new tencent.p130df.FGCustomHlsPlaylistParser.C1575a(r8, r0), r7.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00b3, code lost:
        if (r1.startsWith("#EXT-X-TARGETDURATION") != false) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00bb, code lost:
        if (r1.startsWith("#EXT-X-MEDIA-SEQUENCE") != false) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00c3, code lost:
        if (r1.startsWith("#EXTINF") != false) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00cb, code lost:
        if (r1.startsWith("#EXT-X-KEY") != false) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00d3, code lost:
        if (r1.startsWith("#EXT-X-BYTERANGE") != false) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00db, code lost:
        if (r1.equals("#EXT-X-DISCONTINUITY") != false) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00e3, code lost:
        if (r1.equals("#EXT-X-DISCONTINUITY-SEQUENCE") != false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00eb, code lost:
        if (r1.equals("#EXT-X-ENDLIST") == false) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00ee, code lost:
        r8.add(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00f2, code lost:
        r8.add(r1);
        r7 = m9070j(r6.f7877a, r6.f7878b, new tencent.p130df.FGCustomHlsPlaylistParser.C1575a(r8, r0), r7.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0108, code lost:
        r7 = tencent.p774y6.C6958m0.f26345a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x010a, code lost:
        r0.close();
     */
    @Override // tencent.p712w6.ParsingLoadable.AbstractC6151a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public tencent.p185f6.HlsPlaylist mo752a(android.net.Uri r7, java.io.InputStream r8) {
        /*
            Method dump skipped, instructions count: 301
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p130df.FGCustomHlsPlaylistParser.mo752a(android.net.Uri, java.io.InputStream):java.lang.Object");
    }

    /* renamed from: j */
    public final HlsMediaPlaylist m9070j(HlsMasterPlaylist fVar, HlsMediaPlaylist gVar, C1575a aVar, String str) {
        ArrayList arrayList;
        ArrayList arrayList2;
        HashMap hashMap;
        HashMap hashMap2;
        ArrayList arrayList3;
        String str2;
        HashMap hashMap3;
        ArrayList arrayList4;
        HashMap hashMap4;
        TreeMap treeMap;
        HashMap hashMap5;
        String str3;
        HlsMediaPlaylist.C1850b bVar;
        ArrayList arrayList5;
        long j;
        ArrayList arrayList6;
        ArrayList arrayList7;
        long j2;
        HashMap hashMap6;
        long j3;
        DrmInitData uVar;
        long j4;
        HlsMasterPlaylist fVar2 = fVar;
        HlsMediaPlaylist gVar2 = gVar;
        boolean z = fVar2.f8885c;
        HashMap hashMap7 = new HashMap();
        HashMap hashMap8 = new HashMap();
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList();
        HashMap hashMap9 = new HashMap();
        ArrayList arrayList10 = new ArrayList();
        HlsMediaPlaylist.C1854f fVar3 = new HlsMediaPlaylist.C1854f(-9223372036854775807L, false, -9223372036854775807L, -9223372036854775807L, false);
        TreeMap treeMap2 = new TreeMap();
        String str4 = "";
        boolean z2 = z;
        HlsMediaPlaylist.C1854f fVar4 = fVar3;
        String str5 = str4;
        String str6 = null;
        String str7 = null;
        DrmInitData uVar2 = null;
        DrmInitData uVar3 = null;
        HlsMediaPlaylist.C1850b bVar2 = null;
        String str8 = null;
        HlsMediaPlaylist.C1852d dVar = null;
        long j5 = 0;
        long j6 = 0;
        long j7 = 0;
        long j8 = 0;
        long j9 = 0;
        long j10 = 0;
        long j11 = 0;
        long j12 = 0;
        boolean z3 = false;
        int i = 0;
        long j13 = -9223372036854775807L;
        int i2 = 0;
        int i3 = 1;
        long j14 = -9223372036854775807L;
        long j15 = -9223372036854775807L;
        boolean z4 = false;
        boolean z5 = false;
        long j16 = -1;
        int i4 = 0;
        boolean z6 = false;
        while (aVar.m9060a()) {
            String b = aVar.m9059b();
            if (b.startsWith("#EXT")) {
                arrayList10.add(b);
            }
            if (b.startsWith("#EXT-X-PLAYLIST-TYPE")) {
                String q = m9063q(b, f7867q, hashMap7);
                if ("VOD".equals(q)) {
                    i = 1;
                } else if ("EVENT".equals(q)) {
                    i = 2;
                }
            } else if (b.equals("#EXT-X-I-FRAMES-ONLY")) {
                z6 = true;
            } else if (b.startsWith("#EXT-X-START")) {
                arrayList10 = arrayList10;
                j13 = (long) (m9075e(b, f7828C) * 1000000.0d);
            } else {
                ArrayList arrayList11 = arrayList10;
                if (b.startsWith("#EXT-X-SERVER-CONTROL")) {
                    arrayList2 = arrayList11;
                    hashMap = hashMap9;
                    double l = m9068l(b, f7868r, -9.223372036854776E18d);
                    long j17 = l == -9.223372036854776E18d ? -9223372036854775807L : (long) (l * 1000000.0d);
                    boolean k = m9069k(b, f7869s, false);
                    double l2 = m9068l(b, f7871u, -9.223372036854776E18d);
                    long j18 = l2 == -9.223372036854776E18d ? -9223372036854775807L : (long) (l2 * 1000000.0d);
                    double l3 = m9068l(b, f7872v, -9.223372036854776E18d);
                    fVar4 = new HlsMediaPlaylist.C1854f(j17, k, j18, l3 == -9.223372036854776E18d ? -9223372036854775807L : (long) (l3 * 1000000.0d), m9069k(b, f7873w, false));
                } else {
                    arrayList2 = arrayList11;
                    hashMap = hashMap9;
                    if (b.startsWith("#EXT-X-PART-INF")) {
                        j15 = (long) (m9075e(b, f7865o) * 1000000.0d);
                    } else if (b.startsWith("#EXT-X-MAP")) {
                        String q2 = m9063q(b, f7836K, hashMap7);
                        String p = m9064p(b, f7830E, hashMap7);
                        if (p != null) {
                            int i5 = C6958m0.f26345a;
                            String[] split = p.split("@", -1);
                            j16 = Long.parseLong(split[0]);
                            if (split.length > 1) {
                                j7 = Long.parseLong(split[1]);
                            }
                        }
                        long j19 = j7;
                        long j20 = j16;
                        if (str6 == null || str7 != null) {
                            dVar = new HlsMediaPlaylist.C1852d(q2, j19, j20, str6, str7);
                            j7 = 0;
                            hashMap9 = hashMap;
                            arrayList10 = arrayList2;
                            j16 = -1;
                        } else {
                            throw new ParserException("The encryption IV attribute must be present when an initialization segment is encrypted with METHOD=AES-128.");
                        }
                    } else if (b.startsWith("#EXT-X-TARGETDURATION")) {
                        j14 = m9072h(b, f7863m) * 1000000;
                    } else if (b.startsWith("#EXT-X-MEDIA-SEQUENCE")) {
                        j6 = Long.parseLong(m9063q(b, f7874x, Collections.emptyMap()));
                        j9 = j6;
                    } else if (b.startsWith("#EXT-X-VERSION")) {
                        i3 = m9072h(b, f7866p);
                    } else {
                        if (b.startsWith("#EXT-X-DEFINE")) {
                            String p2 = m9064p(b, f7851Z, hashMap7);
                            if (p2 != null) {
                                String str9 = fVar2.f8831l.get(p2);
                                if (str9 != null) {
                                    hashMap7.put(p2, str9);
                                }
                            } else {
                                hashMap7.put(m9063q(b, f7841P, hashMap7), m9063q(b, f7850Y, hashMap7));
                            }
                            hashMap2 = hashMap8;
                            arrayList3 = arrayList9;
                            str2 = str8;
                            hashMap3 = hashMap;
                            arrayList4 = arrayList8;
                        } else if (b.startsWith("#EXTINF")) {
                            j11 = (long) (m9075e(b, f7875y) * 1000000.0d);
                            str5 = m9065o(b, f7876z, str4, hashMap7);
                        } else if (b.startsWith("#EXT-X-SKIP")) {
                            int h = m9072h(b, f7870t);
                            C5817h0.m2426r(gVar2 != null && arrayList8.isEmpty());
                            int i6 = C6958m0.f26345a;
                            int i7 = (int) (j6 - gVar2.f8849k);
                            int i8 = h + i7;
                            if (i7 < 0 || i8 > gVar2.f8856r.size()) {
                                throw new HlsPlaylistParser.C1855a();
                            }
                            long j21 = j10;
                            while (i7 < i8) {
                                HlsMediaPlaylist.C1852d dVar2 = gVar2.f8856r.get(i7);
                                hashMap8 = hashMap8;
                                arrayList9 = arrayList9;
                                if (j6 != gVar2.f8849k) {
                                    dVar2 = dVar2.m8706a(j21, (gVar2.f8848j - i2) + dVar2.f8870d);
                                }
                                arrayList8.add(dVar2);
                                j21 += dVar2.f8869c;
                                long j22 = dVar2.f8876j;
                                if (j22 != -1) {
                                    j7 = dVar2.f8875i + j22;
                                }
                                int i9 = dVar2.f8870d;
                                HlsMediaPlaylist.C1852d dVar3 = dVar2.f8868b;
                                DrmInitData uVar4 = dVar2.f8872f;
                                String str10 = dVar2.f8873g;
                                String str11 = dVar2.f8874h;
                                if (str11 == null || !str11.equals(Long.toHexString(j9))) {
                                    str7 = dVar2.f8874h;
                                }
                                j9++;
                                i7++;
                                gVar2 = gVar;
                                str6 = str10;
                                j8 = j21;
                                i4 = i9;
                                dVar = dVar3;
                                uVar3 = uVar4;
                            }
                            fVar2 = fVar;
                            gVar2 = gVar;
                            j10 = j21;
                        } else {
                            hashMap2 = hashMap8;
                            arrayList3 = arrayList9;
                            if (b.startsWith("#EXT-X-KEY")) {
                                String q3 = m9063q(b, f7833H, hashMap7);
                                String o = m9065o(b, f7834I, "identity", hashMap7);
                                if ("NONE".equals(q3)) {
                                    treeMap2.clear();
                                    str6 = null;
                                    str7 = null;
                                    uVar3 = null;
                                } else {
                                    String p3 = m9064p(b, f7837L, hashMap7);
                                    if ("identity".equals(o)) {
                                        if ("AES-128".equals(q3)) {
                                            str6 = m9063q(b, f7836K, hashMap7);
                                            str7 = p3;
                                        }
                                        str7 = p3;
                                        str6 = null;
                                    } else {
                                        String str12 = str8;
                                        str8 = str12 == null ? m9073g(q3) : str12;
                                        DrmInitData.C1027b f = m9074f(b, o, hashMap7);
                                        if (f != null) {
                                            treeMap2.put(o, f);
                                            str7 = p3;
                                            str6 = null;
                                            uVar3 = null;
                                        }
                                        str7 = p3;
                                        str6 = null;
                                    }
                                    gVar2 = gVar;
                                    j9 = j2;
                                    arrayList9 = arrayList3;
                                    arrayList8 = arrayList7;
                                    arrayList10 = arrayList2;
                                    hashMap9 = hashMap6;
                                    str8 = str2;
                                    hashMap8 = hashMap2;
                                    fVar2 = fVar;
                                }
                            } else {
                                str2 = str8;
                                if (b.startsWith("#EXT-X-BYTERANGE")) {
                                    String q4 = m9063q(b, f7829D, hashMap7);
                                    int i10 = C6958m0.f26345a;
                                    String[] split2 = q4.split("@", -1);
                                    j16 = Long.parseLong(split2[0]);
                                    if (split2.length > 1) {
                                        j7 = Long.parseLong(split2[1]);
                                    }
                                } else if (b.startsWith("#EXT-X-DISCONTINUITY-SEQUENCE")) {
                                    i2 = Integer.parseInt(b.substring(b.indexOf(58) + 1));
                                    fVar2 = fVar;
                                    gVar2 = gVar;
                                    str8 = str2;
                                    arrayList9 = arrayList3;
                                    hashMap9 = hashMap;
                                    arrayList10 = arrayList2;
                                    hashMap8 = hashMap2;
                                    z3 = true;
                                } else if (b.equals("#EXT-X-DISCONTINUITY")) {
                                    i4++;
                                } else if (b.startsWith("#EXT-X-PROGRAM-DATE-TIME")) {
                                    if (j5 == 0) {
                                        j5 = C.m2788b(C6958m0.m640M(b.substring(b.indexOf(58) + 1))) - j10;
                                    } else {
                                        arrayList4 = arrayList8;
                                        hashMap3 = hashMap;
                                    }
                                } else if (b.equals("#EXT-X-GAP")) {
                                    fVar2 = fVar;
                                    gVar2 = gVar;
                                    str8 = str2;
                                    arrayList9 = arrayList3;
                                    hashMap9 = hashMap;
                                    arrayList10 = arrayList2;
                                    hashMap8 = hashMap2;
                                    z5 = true;
                                } else if (b.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                                    fVar2 = fVar;
                                    gVar2 = gVar;
                                    str8 = str2;
                                    arrayList9 = arrayList3;
                                    hashMap9 = hashMap;
                                    arrayList10 = arrayList2;
                                    hashMap8 = hashMap2;
                                    z2 = true;
                                } else if (b.equals("#EXT-X-ENDLIST")) {
                                    fVar2 = fVar;
                                    gVar2 = gVar;
                                    str8 = str2;
                                    arrayList9 = arrayList3;
                                    hashMap9 = hashMap;
                                    arrayList10 = arrayList2;
                                    hashMap8 = hashMap2;
                                    z4 = true;
                                } else if (b.startsWith("#EXT-X-RENDITION-REPORT")) {
                                    arrayList4 = arrayList8;
                                    long n = m9066n(b, f7826A, (j6 + arrayList8.size()) - (arrayList3.isEmpty() ? 1L : 0L));
                                    int m = m9067m(b, f7827B, j15 != -9223372036854775807L ? (arrayList3.isEmpty() ? ((HlsMediaPlaylist.C1852d) AnimatorSetCompat.m2361T(arrayList4)).f8866m : arrayList3).size() - 1 : -1);
                                    Uri parse = Uri.parse(C5817h0.m2465d0(str, m9063q(b, f7836K, hashMap7)));
                                    HlsMediaPlaylist.C1851c cVar = new HlsMediaPlaylist.C1851c(parse, n, m);
                                    hashMap3 = hashMap;
                                    hashMap3.put(parse, cVar);
                                    hashMap4 = hashMap3;
                                    hashMap5 = hashMap7;
                                    treeMap = treeMap2;
                                    bVar = bVar2;
                                    j = j9;
                                    arrayList5 = arrayList4;
                                    str3 = str4;
                                    arrayList6 = arrayList3;
                                    arrayList9 = arrayList6;
                                    j9 = j;
                                    arrayList8 = arrayList5;
                                    str8 = str2;
                                    str4 = str3;
                                    hashMap7 = hashMap5;
                                    treeMap2 = treeMap;
                                    hashMap9 = hashMap4;
                                    arrayList10 = arrayList2;
                                    hashMap8 = hashMap2;
                                    fVar2 = fVar;
                                    bVar2 = bVar;
                                    gVar2 = gVar;
                                } else {
                                    arrayList7 = arrayList8;
                                    hashMap6 = hashMap;
                                    if (b.startsWith("#EXT-X-PRELOAD-HINT")) {
                                        bVar = bVar2;
                                        if (bVar == null && "PART".equals(m9063q(b, f7839N, hashMap7))) {
                                            String q5 = m9063q(b, f7836K, hashMap7);
                                            long n2 = m9066n(b, f7831F, -1L);
                                            long n3 = m9066n(b, f7832G, -1L);
                                            j2 = j9;
                                            String d = m9076d(j2, str6, str7);
                                            if (uVar3 == null && !treeMap2.isEmpty()) {
                                                DrmInitData.C1027b[] bVarArr = (DrmInitData.C1027b[]) treeMap2.values().toArray(new DrmInitData.C1027b[0]);
                                                DrmInitData uVar5 = new DrmInitData(str2, true, bVarArr);
                                                if (uVar2 == null) {
                                                    uVar2 = m9077c(str2, bVarArr);
                                                }
                                                uVar3 = uVar5;
                                            }
                                            int i11 = (n2 > (-1L) ? 1 : (n2 == (-1L) ? 0 : -1));
                                            if (i11 == 0 || n3 != -1) {
                                                bVar2 = new HlsMediaPlaylist.C1850b(q5, dVar, 0L, i4, j8, uVar3, str6, d, i11 != 0 ? n2 : 0L, n3, false, false, true);
                                            } else {
                                                bVar2 = bVar;
                                            }
                                            gVar2 = gVar;
                                            j9 = j2;
                                            arrayList9 = arrayList3;
                                            arrayList8 = arrayList7;
                                            arrayList10 = arrayList2;
                                            hashMap9 = hashMap6;
                                            str8 = str2;
                                            hashMap8 = hashMap2;
                                            fVar2 = fVar;
                                        } else {
                                            hashMap4 = hashMap6;
                                            hashMap5 = hashMap7;
                                            treeMap = treeMap2;
                                            str3 = str4;
                                            arrayList6 = arrayList3;
                                            j = j9;
                                        }
                                    } else {
                                        bVar = bVar2;
                                        j = j9;
                                        if (b.startsWith("#EXT-X-PART")) {
                                            String d2 = m9076d(j, str6, str7);
                                            String q6 = m9063q(b, f7836K, hashMap7);
                                            long e = (long) (m9075e(b, f7864n) * 1000000.0d);
                                            hashMap4 = hashMap6;
                                            str3 = str4;
                                            boolean k2 = m9069k(b, f7848W, false) | (z2 && arrayList3.isEmpty());
                                            boolean k3 = m9069k(b, f7849X, false);
                                            String p4 = m9064p(b, f7830E, hashMap7);
                                            if (p4 != null) {
                                                int i12 = C6958m0.f26345a;
                                                String[] split3 = p4.split("@", -1);
                                                j4 = Long.parseLong(split3[0]);
                                                if (split3.length > 1) {
                                                    j12 = Long.parseLong(split3[1]);
                                                }
                                            } else {
                                                j4 = -1;
                                            }
                                            int i13 = (j4 > (-1L) ? 1 : (j4 == (-1L) ? 0 : -1));
                                            if (i13 == 0) {
                                                j12 = 0;
                                            }
                                            if (uVar3 == null && !treeMap2.isEmpty()) {
                                                DrmInitData.C1027b[] bVarArr2 = (DrmInitData.C1027b[]) treeMap2.values().toArray(new DrmInitData.C1027b[0]);
                                                DrmInitData uVar6 = new DrmInitData(str2, true, bVarArr2);
                                                if (uVar2 == null) {
                                                    uVar2 = m9077c(str2, bVarArr2);
                                                }
                                                uVar3 = uVar6;
                                            }
                                            arrayList3.add(new HlsMediaPlaylist.C1850b(q6, dVar, e, i4, j8, uVar3, str6, d2, j12, j4, k3, k2, false));
                                            j8 += e;
                                            if (i13 != 0) {
                                                j12 += j4;
                                            }
                                            hashMap5 = hashMap7;
                                            treeMap = treeMap2;
                                            arrayList9 = arrayList3;
                                            j9 = j;
                                            arrayList5 = arrayList7;
                                        } else {
                                            hashMap4 = hashMap6;
                                            str3 = str4;
                                            arrayList6 = arrayList3;
                                            if (!b.startsWith("#")) {
                                                String d3 = m9076d(j, str6, str7);
                                                j9 = j + 1;
                                                String r = m9062r(b, hashMap7);
                                                HlsMediaPlaylist.C1852d dVar4 = (HlsMediaPlaylist.C1852d) hashMap2.get(r);
                                                int i14 = (j16 > (-1L) ? 1 : (j16 == (-1L) ? 0 : -1));
                                                if (i14 == 0) {
                                                    j3 = 0;
                                                } else {
                                                    if (z6 && dVar == null && dVar4 == null) {
                                                        dVar4 = new HlsMediaPlaylist.C1852d(r, 0L, j7, null, null);
                                                        hashMap2.put(r, dVar4);
                                                    }
                                                    j3 = j7;
                                                }
                                                if (uVar3 != null || treeMap2.isEmpty()) {
                                                    hashMap5 = hashMap7;
                                                    treeMap = treeMap2;
                                                    hashMap2 = hashMap2;
                                                    uVar = uVar3;
                                                } else {
                                                    hashMap5 = hashMap7;
                                                    treeMap = treeMap2;
                                                    hashMap2 = hashMap2;
                                                    DrmInitData.C1027b[] bVarArr3 = (DrmInitData.C1027b[]) treeMap2.values().toArray(new DrmInitData.C1027b[0]);
                                                    uVar = new DrmInitData(str2, true, bVarArr3);
                                                    if (uVar2 == null) {
                                                        uVar2 = m9077c(str2, bVarArr3);
                                                    }
                                                }
                                                HlsMediaPlaylist.C1852d dVar5 = new HlsMediaPlaylist.C1852d(r, dVar != null ? dVar : dVar4, str5, j11, i4, j10, uVar, str6, d3, j3, j16, z5, arrayList6);
                                                arrayList5 = arrayList7;
                                                arrayList5.add(dVar5);
                                                j10 += j11;
                                                arrayList9 = new ArrayList();
                                                if (i14 != 0) {
                                                    j3 += j16;
                                                }
                                                j7 = j3;
                                                uVar3 = uVar;
                                                j11 = 0;
                                                str5 = str3;
                                                j16 = -1;
                                                j8 = j10;
                                                z5 = false;
                                            } else {
                                                hashMap5 = hashMap7;
                                                treeMap = treeMap2;
                                            }
                                        }
                                        arrayList8 = arrayList5;
                                        str8 = str2;
                                        str4 = str3;
                                        hashMap7 = hashMap5;
                                        treeMap2 = treeMap;
                                        hashMap9 = hashMap4;
                                        arrayList10 = arrayList2;
                                        hashMap8 = hashMap2;
                                        fVar2 = fVar;
                                        bVar2 = bVar;
                                        gVar2 = gVar;
                                    }
                                    arrayList5 = arrayList7;
                                    arrayList9 = arrayList6;
                                    j9 = j;
                                    arrayList8 = arrayList5;
                                    str8 = str2;
                                    str4 = str3;
                                    hashMap7 = hashMap5;
                                    treeMap2 = treeMap;
                                    hashMap9 = hashMap4;
                                    arrayList10 = arrayList2;
                                    hashMap8 = hashMap2;
                                    fVar2 = fVar;
                                    bVar2 = bVar;
                                    gVar2 = gVar;
                                }
                                str8 = str2;
                            }
                            str2 = str8;
                            hashMap6 = hashMap;
                            arrayList7 = arrayList8;
                            j2 = j9;
                            gVar2 = gVar;
                            j9 = j2;
                            arrayList9 = arrayList3;
                            arrayList8 = arrayList7;
                            arrayList10 = arrayList2;
                            hashMap9 = hashMap6;
                            str8 = str2;
                            hashMap8 = hashMap2;
                            fVar2 = fVar;
                        }
                        hashMap4 = hashMap3;
                        hashMap5 = hashMap7;
                        treeMap = treeMap2;
                        bVar = bVar2;
                        j = j9;
                        arrayList5 = arrayList4;
                        str3 = str4;
                        arrayList6 = arrayList3;
                        arrayList9 = arrayList6;
                        j9 = j;
                        arrayList8 = arrayList5;
                        str8 = str2;
                        str4 = str3;
                        hashMap7 = hashMap5;
                        treeMap2 = treeMap;
                        hashMap9 = hashMap4;
                        arrayList10 = arrayList2;
                        hashMap8 = hashMap2;
                        fVar2 = fVar;
                        bVar2 = bVar;
                        gVar2 = gVar;
                    }
                }
                hashMap9 = hashMap;
                arrayList10 = arrayList2;
            }
        }
        ArrayList arrayList12 = arrayList9;
        ArrayList arrayList13 = arrayList10;
        HashMap hashMap10 = hashMap9;
        ArrayList arrayList14 = arrayList8;
        HlsMediaPlaylist.C1850b bVar3 = bVar2;
        boolean z7 = true;
        if (bVar3 != null) {
            arrayList12.add(bVar3);
        }
        if (j5 != 0) {
            arrayList = arrayList12;
        } else {
            arrayList = arrayList12;
            z7 = false;
        }
        return new HlsMediaPlaylist(i, str, arrayList13, j13, false, j5, z3, i2, j6, i3, j14, j15, z2, z4, z7, uVar2, arrayList14, arrayList, fVar4, hashMap10);
    }
}
