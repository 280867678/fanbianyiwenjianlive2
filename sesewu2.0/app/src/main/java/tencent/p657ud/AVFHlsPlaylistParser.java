package tencent.p657ud;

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

/* renamed from: tencent.ud.b */
/* loaded from: classes.dex */
public final class AVFHlsPlaylistParser implements ParsingLoadable.AbstractC6151a<HlsPlaylist> {

    /* renamed from: a */
    public final HlsMasterPlaylist f21350a;

    /* renamed from: b */
    public final HlsMediaPlaylist f21351b;

    /* renamed from: c */
    public String f21352c;

    /* renamed from: d */
    public static final Pattern f21327d = Pattern.compile("AVERAGE-BANDWIDTH=(\\d+)\\b");

    /* renamed from: e */
    public static final Pattern f21328e = Pattern.compile("VIDEO=\"(.+?)\"");

    /* renamed from: f */
    public static final Pattern f21329f = Pattern.compile("AUDIO=\"(.+?)\"");

    /* renamed from: g */
    public static final Pattern f21330g = Pattern.compile("SUBTITLES=\"(.+?)\"");

    /* renamed from: h */
    public static final Pattern f21331h = Pattern.compile("CLOSED-CAPTIONS=\"(.+?)\"");

    /* renamed from: i */
    public static final Pattern f21332i = Pattern.compile("[^-]BANDWIDTH=(\\d+)\\b");

    /* renamed from: j */
    public static final Pattern f21333j = Pattern.compile("CHANNELS=\"(.+?)\"");

    /* renamed from: k */
    public static final Pattern f21334k = Pattern.compile("CODECS=\"(.+?)\"");

    /* renamed from: l */
    public static final Pattern f21335l = Pattern.compile("RESOLUTION=(\\d+x\\d+)");

    /* renamed from: m */
    public static final Pattern f21336m = Pattern.compile("FRAME-RATE=([\\d\\.]+)\\b");

    /* renamed from: n */
    public static final Pattern f21337n = Pattern.compile("#EXT-X-TARGETDURATION:(\\d+)\\b");

    /* renamed from: o */
    public static final Pattern f21338o = Pattern.compile("DURATION=([\\d\\.]+)\\b");

    /* renamed from: p */
    public static final Pattern f21339p = Pattern.compile("PART-TARGET=([\\d\\.]+)\\b");

    /* renamed from: q */
    public static final Pattern f21340q = Pattern.compile("#EXT-X-VERSION:(\\d+)\\b");

    /* renamed from: r */
    public static final Pattern f21341r = Pattern.compile("#EXT-X-PLAYLIST-TYPE:(.+)\\b");

    /* renamed from: s */
    public static final Pattern f21342s = Pattern.compile("CAN-SKIP-UNTIL=([\\d\\.]+)\\b");

    /* renamed from: t */
    public static final Pattern f21343t = m3074b("CAN-SKIP-DATERANGES");

    /* renamed from: u */
    public static final Pattern f21344u = Pattern.compile("SKIPPED-SEGMENTS=(\\d+)\\b");

    /* renamed from: v */
    public static final Pattern f21345v = Pattern.compile("[:|,]HOLD-BACK=([\\d\\.]+)\\b");

    /* renamed from: w */
    public static final Pattern f21346w = Pattern.compile("PART-HOLD-BACK=([\\d\\.]+)\\b");

    /* renamed from: x */
    public static final Pattern f21347x = m3074b("CAN-BLOCK-RELOAD");

    /* renamed from: y */
    public static final Pattern f21348y = Pattern.compile("#EXT-X-MEDIA-SEQUENCE:(\\d+)\\b");

    /* renamed from: z */
    public static final Pattern f21349z = Pattern.compile("#EXTINF:([\\d\\.]+)\\b");

    /* renamed from: A */
    public static final Pattern f21299A = Pattern.compile("#EXTINF:[\\d\\.]+\\b,(.+)");

    /* renamed from: B */
    public static final Pattern f21300B = Pattern.compile("LAST-MSN=(\\d+)\\b");

    /* renamed from: C */
    public static final Pattern f21301C = Pattern.compile("LAST-PART=(\\d+)\\b");

    /* renamed from: D */
    public static final Pattern f21302D = Pattern.compile("TIME-OFFSET=(-?[\\d\\.]+)\\b");

    /* renamed from: E */
    public static final Pattern f21303E = Pattern.compile("#EXT-X-BYTERANGE:(\\d+(?:@\\d+)?)\\b");

    /* renamed from: F */
    public static final Pattern f21304F = Pattern.compile("BYTERANGE=\"(\\d+(?:@\\d+)?)\\b\"");

    /* renamed from: G */
    public static final Pattern f21305G = Pattern.compile("BYTERANGE-START=(\\d+)\\b");

    /* renamed from: H */
    public static final Pattern f21306H = Pattern.compile("BYTERANGE-LENGTH=(\\d+)\\b");

    /* renamed from: I */
    public static final Pattern f21307I = Pattern.compile("METHOD=(NONE|AES-128|SAMPLE-AES|SAMPLE-AES-CENC|SAMPLE-AES-CTR)\\s*(?:,|$)");

    /* renamed from: J */
    public static final Pattern f21308J = Pattern.compile("KEYFORMAT=\"(.+?)\"");

    /* renamed from: K */
    public static final Pattern f21309K = Pattern.compile("KEYFORMATVERSIONS=\"(.+?)\"");

    /* renamed from: L */
    public static final Pattern f21310L = Pattern.compile("URI=\"(.+?)\"");

    /* renamed from: M */
    public static final Pattern f21311M = Pattern.compile("IV=([^,.*]+)");

    /* renamed from: N */
    public static final Pattern f21312N = Pattern.compile("TYPE=(AUDIO|VIDEO|SUBTITLES|CLOSED-CAPTIONS)");

    /* renamed from: O */
    public static final Pattern f21313O = Pattern.compile("TYPE=(PART|MAP)");

    /* renamed from: P */
    public static final Pattern f21314P = Pattern.compile("LANGUAGE=\"(.+?)\"");

    /* renamed from: Q */
    public static final Pattern f21315Q = Pattern.compile("NAME=\"(.+?)\"");

    /* renamed from: R */
    public static final Pattern f21316R = Pattern.compile("GROUP-ID=\"(.+?)\"");

    /* renamed from: S */
    public static final Pattern f21317S = Pattern.compile("CHARACTERISTICS=\"(.+?)\"");

    /* renamed from: T */
    public static final Pattern f21318T = Pattern.compile("INSTREAM-ID=\"((?:CC|SERVICE)\\d+)\"");

    /* renamed from: U */
    public static final Pattern f21319U = m3074b("AUTOSELECT");

    /* renamed from: V */
    public static final Pattern f21320V = m3074b("DEFAULT");

    /* renamed from: W */
    public static final Pattern f21321W = m3074b("FORCED");

    /* renamed from: X */
    public static final Pattern f21322X = m3074b("INDEPENDENT");

    /* renamed from: Y */
    public static final Pattern f21323Y = m3074b("GAP");

    /* renamed from: Z */
    public static final Pattern f21324Z = Pattern.compile("VALUE=\"(.+?)\"");

    /* renamed from: a0 */
    public static final Pattern f21325a0 = Pattern.compile("IMPORT=\"(.+?)\"");

    /* renamed from: b0 */
    public static final Pattern f21326b0 = Pattern.compile("\\{\\$([a-zA-Z0-9\\-_]+)\\}");

    /* compiled from: AVFHlsPlaylistParser.java */
    /* renamed from: tencent.ud.b$a */
    /* loaded from: classes.dex */
    public static class C5589a {

        /* renamed from: a */
        public final BufferedReader f21353a;

        /* renamed from: b */
        public final Queue<String> f21354b;

        /* renamed from: c */
        public String f21355c;

        public C5589a(Queue<String> queue, BufferedReader bufferedReader) {
            this.f21354b = queue;
            this.f21353a = bufferedReader;
        }

        /* renamed from: a */
        public boolean m3056a() {
            String trim;
            if (this.f21355c != null) {
                return true;
            }
            if (!this.f21354b.isEmpty()) {
                String poll = this.f21354b.poll();
                Objects.requireNonNull(poll);
                this.f21355c = poll;
                return true;
            }
            do {
                String readLine = this.f21353a.readLine();
                this.f21355c = readLine;
                if (readLine == null) {
                    return false;
                }
                trim = readLine.trim();
                this.f21355c = trim;
            } while (trim.isEmpty());
            return true;
        }

        /* renamed from: b */
        public String m3055b() {
            if (m3056a()) {
                String str = this.f21355c;
                this.f21355c = null;
                return str;
            }
            throw new NoSuchElementException();
        }
    }

    public AVFHlsPlaylistParser(HlsMasterPlaylist fVar, HlsMediaPlaylist gVar) {
        this.f21352c = "";
        this.f21350a = fVar;
        this.f21351b = gVar;
        File externalCacheDir = AbstractApplicationC3661k.f15444c.getExternalCacheDir();
        C5964j.m2155c(externalCacheDir);
        this.f21352c = C5964j.m2149i(externalCacheDir.getAbsolutePath(), "/avf");
    }

    /* renamed from: b */
    public static Pattern m3074b(String str) {
        StringBuilder X = outline.m3642X(str, "=(", "NO", "|", "YES");
        X.append(")");
        return Pattern.compile(X.toString());
    }

    /* renamed from: c */
    public static DrmInitData m3073c(String str, DrmInitData.C1027b[] bVarArr) {
        DrmInitData.C1027b[] bVarArr2 = new DrmInitData.C1027b[bVarArr.length];
        for (int i = 0; i < bVarArr.length; i++) {
            bVarArr2[i] = bVarArr[i].m9767a(null);
        }
        return new DrmInitData(str, true, bVarArr2);
    }

    /* renamed from: d */
    public static String m3072d(long j, String str, String str2) {
        if (str == null) {
            return null;
        }
        return str2 != null ? str2 : Long.toHexString(j);
    }

    /* renamed from: e */
    public static double m3071e(String str, Pattern pattern) {
        return Double.parseDouble(m3059q(str, pattern, Collections.emptyMap()));
    }

    /* renamed from: f */
    public static DrmInitData.C1027b m3070f(String str, String str2, Map<String, String> map) {
        String o = m3061o(str, f21309K, "1", map);
        if ("urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed".equals(str2)) {
            String q = m3059q(str, f21310L, map);
            return new DrmInitData.C1027b(C.f21915d, null, "video/mp4", Base64.decode(q.substring(q.indexOf(44)), 0));
        } else if ("com.widevine".equals(str2)) {
            return new DrmInitData.C1027b(C.f21915d, null, "hls", C6958m0.m649D(str));
        } else {
            if (!"com.microsoft.playready".equals(str2) || !"1".equals(o)) {
                return null;
            }
            String q2 = m3059q(str, f21310L, map);
            byte[] decode = Base64.decode(q2.substring(q2.indexOf(44)), 0);
            UUID uuid = C.f21916e;
            return new DrmInitData.C1027b(uuid, null, "video/mp4", C5708a.m2934C(uuid, decode));
        }
    }

    /* renamed from: g */
    public static String m3069g(String str) {
        return ("SAMPLE-AES-CENC".equals(str) || "SAMPLE-AES-CTR".equals(str)) ? "cenc" : "cbcs";
    }

    /* renamed from: h */
    public static int m3068h(String str, Pattern pattern) {
        return Integer.parseInt(m3059q(str, pattern, Collections.emptyMap()));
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
    public static tencent.p185f6.HlsMasterPlaylist m3067i(tencent.p657ud.AVFHlsPlaylistParser.C5589a r35, java.lang.String r36) {
        /*
            Method dump skipped, instructions count: 1332
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p657ud.AVFHlsPlaylistParser.m3067i(tencent.ud.b$a, java.lang.String):tencent.f6.f");
    }

    /* renamed from: k */
    public static boolean m3065k(String str, Pattern pattern, boolean z) {
        Matcher matcher = pattern.matcher(str);
        return matcher.find() ? "YES".equals(matcher.group(1)) : z;
    }

    /* renamed from: l */
    public static double m3064l(String str, Pattern pattern, double d) {
        Matcher matcher = pattern.matcher(str);
        if (!matcher.find()) {
            return d;
        }
        String group = matcher.group(1);
        Objects.requireNonNull(group);
        return Double.parseDouble(group);
    }

    /* renamed from: m */
    public static int m3063m(String str, Pattern pattern, int i) {
        Matcher matcher = pattern.matcher(str);
        if (!matcher.find()) {
            return i;
        }
        String group = matcher.group(1);
        Objects.requireNonNull(group);
        return Integer.parseInt(group);
    }

    /* renamed from: n */
    public static long m3062n(String str, Pattern pattern, long j) {
        Matcher matcher = pattern.matcher(str);
        if (!matcher.find()) {
            return j;
        }
        String group = matcher.group(1);
        Objects.requireNonNull(group);
        return Long.parseLong(group);
    }

    /* renamed from: o */
    public static String m3061o(String str, Pattern pattern, String str2, Map<String, String> map) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            str2 = matcher.group(1);
            Objects.requireNonNull(str2);
        }
        return (map.isEmpty() || str2 == null) ? str2 : m3058r(str2, map);
    }

    /* renamed from: p */
    public static String m3060p(String str, Pattern pattern, Map<String, String> map) {
        return m3061o(str, pattern, null, map);
    }

    /* renamed from: q */
    public static String m3059q(String str, Pattern pattern, Map<String, String> map) {
        String o = m3061o(str, pattern, null, map);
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
    public static String m3058r(String str, Map<String, String> map) {
        Matcher matcher = f21326b0.matcher(str);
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
    public static int m3057s(BufferedReader bufferedReader, boolean z, int i) {
        while (i != -1 && Character.isWhitespace(i) && (z || !C6958m0.m644I(i))) {
            i = bufferedReader.read();
        }
        return i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0050, code lost:
        r1 = r0.readLine();
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0054, code lost:
        if (r1 == null) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0056, code lost:
        r1 = r1.trim();
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005e, code lost:
        if (r1.isEmpty() == false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0067, code lost:
        if (r1.startsWith("#EXT-X-STREAM-INF") == false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0069, code lost:
        r8.add(r1);
        r7 = m3067i(new tencent.p657ud.AVFHlsPlaylistParser.C5589a(r8, r0), r7.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0085, code lost:
        if (r1.startsWith("#EXT-X-TARGETDURATION") != false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x008d, code lost:
        if (r1.startsWith("#EXT-X-MEDIA-SEQUENCE") != false) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0095, code lost:
        if (r1.startsWith("#EXTINF") != false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x009d, code lost:
        if (r1.startsWith("#EXT-X-KEY") != false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00a5, code lost:
        if (r1.startsWith("#EXT-X-BYTERANGE") != false) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00ad, code lost:
        if (r1.equals("#EXT-X-DISCONTINUITY") != false) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00b5, code lost:
        if (r1.equals("#EXT-X-DISCONTINUITY-SEQUENCE") != false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00bd, code lost:
        if (r1.equals("#EXT-X-ENDLIST") == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00c0, code lost:
        r8.add(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00c4, code lost:
        r8.add(r1);
        r7 = m3066j(r6.f21350a, r6.f21351b, new tencent.p657ud.AVFHlsPlaylistParser.C5589a(r8, r0), r7.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00da, code lost:
        r7 = tencent.p774y6.C6958m0.f26345a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00dc, code lost:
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
            r6 = this;
            java.io.BufferedReader r0 = new java.io.BufferedReader
            java.io.InputStreamReader r1 = new java.io.InputStreamReader
            r1.<init>(r8)
            r0.<init>(r1)
            java.util.ArrayDeque r8 = new java.util.ArrayDeque
            r8.<init>()
            int r1 = r0.read()     // Catch: java.lang.Throwable -> Lef
            r2 = 0
            r3 = 239(0xef, float:3.35E-43)
            if (r1 != r3) goto L2d
            int r1 = r0.read()     // Catch: java.lang.Throwable -> Lef
            r3 = 187(0xbb, float:2.62E-43)
            if (r1 != r3) goto L4e
            int r1 = r0.read()     // Catch: java.lang.Throwable -> Lef
            r3 = 191(0xbf, float:2.68E-43)
            if (r1 == r3) goto L29
            goto L4e
        L29:
            int r1 = r0.read()     // Catch: java.lang.Throwable -> Lef
        L2d:
            r3 = 1
            int r1 = m3057s(r0, r3, r1)     // Catch: java.lang.Throwable -> Lef
            r3 = 7
            r4 = r2
        L34:
            if (r4 >= r3) goto L46
            java.lang.String r5 = "#EXTM3U"
            char r5 = r5.charAt(r4)     // Catch: java.lang.Throwable -> Lef
            if (r1 == r5) goto L3f
            goto L4e
        L3f:
            int r1 = r0.read()     // Catch: java.lang.Throwable -> Lef
            int r4 = r4 + 1
            goto L34
        L46:
            int r1 = m3057s(r0, r2, r1)     // Catch: java.lang.Throwable -> Lef
            boolean r2 = tencent.p774y6.C6958m0.m644I(r1)     // Catch: java.lang.Throwable -> Lef
        L4e:
            if (r2 == 0) goto Le7
        L50:
            java.lang.String r1 = r0.readLine()     // Catch: java.lang.Throwable -> Lef
            if (r1 == 0) goto Lda
            java.lang.String r1 = r1.trim()     // Catch: java.lang.Throwable -> Lef
            boolean r2 = r1.isEmpty()     // Catch: java.lang.Throwable -> Lef
            if (r2 == 0) goto L61
            goto L50
        L61:
            java.lang.String r2 = "#EXT-X-STREAM-INF"
            boolean r2 = r1.startsWith(r2)     // Catch: java.lang.Throwable -> Lef
            if (r2 == 0) goto L7f
            r8.add(r1)     // Catch: java.lang.Throwable -> Lef
            tencent.ud.b$a r1 = new tencent.ud.b$a     // Catch: java.lang.Throwable -> Lef
            r1.<init>(r8, r0)     // Catch: java.lang.Throwable -> Lef
            java.lang.String r7 = r7.toString()     // Catch: java.lang.Throwable -> Lef
            tencent.f6.f r7 = m3067i(r1, r7)     // Catch: java.lang.Throwable -> Lef
        L79:
            int r8 = tencent.p774y6.C6958m0.f26345a
            r0.close()     // Catch: java.io.IOException -> Ld9
            goto Ld9
        L7f:
            java.lang.String r2 = "#EXT-X-TARGETDURATION"
            boolean r2 = r1.startsWith(r2)     // Catch: java.lang.Throwable -> Lef
            if (r2 != 0) goto Lc4
            java.lang.String r2 = "#EXT-X-MEDIA-SEQUENCE"
            boolean r2 = r1.startsWith(r2)     // Catch: java.lang.Throwable -> Lef
            if (r2 != 0) goto Lc4
            java.lang.String r2 = "#EXTINF"
            boolean r2 = r1.startsWith(r2)     // Catch: java.lang.Throwable -> Lef
            if (r2 != 0) goto Lc4
            java.lang.String r2 = "#EXT-X-KEY"
            boolean r2 = r1.startsWith(r2)     // Catch: java.lang.Throwable -> Lef
            if (r2 != 0) goto Lc4
            java.lang.String r2 = "#EXT-X-BYTERANGE"
            boolean r2 = r1.startsWith(r2)     // Catch: java.lang.Throwable -> Lef
            if (r2 != 0) goto Lc4
            java.lang.String r2 = "#EXT-X-DISCONTINUITY"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Throwable -> Lef
            if (r2 != 0) goto Lc4
            java.lang.String r2 = "#EXT-X-DISCONTINUITY-SEQUENCE"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Throwable -> Lef
            if (r2 != 0) goto Lc4
            java.lang.String r2 = "#EXT-X-ENDLIST"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Throwable -> Lef
            if (r2 == 0) goto Lc0
            goto Lc4
        Lc0:
            r8.add(r1)     // Catch: java.lang.Throwable -> Lef
            goto L50
        Lc4:
            r8.add(r1)     // Catch: java.lang.Throwable -> Lef
            tencent.f6.f r1 = r6.f21350a     // Catch: java.lang.Throwable -> Lef
            tencent.f6.g r2 = r6.f21351b     // Catch: java.lang.Throwable -> Lef
            tencent.ud.b$a r3 = new tencent.ud.b$a     // Catch: java.lang.Throwable -> Lef
            r3.<init>(r8, r0)     // Catch: java.lang.Throwable -> Lef
            java.lang.String r7 = r7.toString()     // Catch: java.lang.Throwable -> Lef
            tencent.f6.g r7 = r6.m3066j(r1, r2, r3, r7)     // Catch: java.lang.Throwable -> Lef
            goto L79
        Ld9:
            return r7
        Lda:
            int r7 = tencent.p774y6.C6958m0.f26345a
            r0.close()     // Catch: java.io.IOException -> Ldf
        Ldf:
            tencent.v4.k1 r7 = new tencent.v4.k1
            java.lang.String r8 = "Failed to parse the playlist, could not identify any tags."
            r7.<init>(r8)
            throw r7
        Le7:
            tencent.z5.s0 r8 = new tencent.z5.s0     // Catch: java.lang.Throwable -> Lef
            java.lang.String r1 = "Input does not start with the #EXTM3U header."
            r8.<init>(r1, r7)     // Catch: java.lang.Throwable -> Lef
            throw r8     // Catch: java.lang.Throwable -> Lef
        Lef:
            r7 = move-exception
            int r8 = tencent.p774y6.C6958m0.f26345a
            r0.close()     // Catch: java.io.IOException -> Lf5
        Lf5:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p657ud.AVFHlsPlaylistParser.mo752a(android.net.Uri, java.io.InputStream):java.lang.Object");
    }

    /* renamed from: j */
    public final HlsMediaPlaylist m3066j(HlsMasterPlaylist fVar, HlsMediaPlaylist gVar, C5589a aVar, String str) {
        long j;
        String str2;
        ArrayList arrayList;
        HashMap hashMap;
        HashMap hashMap2;
        long j2;
        ArrayList arrayList2;
        ArrayList arrayList3;
        long j3;
        String str3;
        String str4;
        long j4;
        ArrayList arrayList4;
        long j5;
        DrmInitData uVar;
        long j6;
        long j7;
        HlsMasterPlaylist fVar2 = fVar;
        boolean z = fVar2.f8885c;
        HashMap hashMap3 = new HashMap();
        HashMap hashMap4 = new HashMap();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        HashMap hashMap5 = new HashMap();
        ArrayList arrayList7 = new ArrayList();
        HlsMediaPlaylist.C1854f fVar3 = new HlsMediaPlaylist.C1854f(-9223372036854775807L, false, -9223372036854775807L, -9223372036854775807L, false);
        TreeMap treeMap = new TreeMap();
        String str5 = "";
        boolean z2 = false;
        int i = 0;
        long j8 = -9223372036854775807L;
        int i2 = 0;
        int i3 = 1;
        boolean z3 = false;
        long j9 = -1;
        int i4 = 0;
        boolean z4 = false;
        ArrayList arrayList8 = arrayList6;
        HlsMediaPlaylist.C1854f fVar4 = fVar3;
        String str6 = str5;
        String str7 = null;
        HlsMediaPlaylist.C1850b bVar = null;
        String str8 = null;
        String str9 = null;
        long j10 = 0;
        DrmInitData uVar2 = null;
        long j11 = 0;
        DrmInitData uVar3 = null;
        long j12 = 0;
        long j13 = 0;
        long j14 = 0;
        HlsMediaPlaylist.C1852d dVar = null;
        long j15 = 0;
        long j16 = 0;
        boolean z5 = z;
        boolean z6 = false;
        HlsMediaPlaylist gVar2 = gVar;
        long j17 = -9223372036854775807L;
        long j18 = -9223372036854775807L;
        long j19 = 0;
        while (aVar.m3056a()) {
            HashMap hashMap6 = hashMap4;
            String b = aVar.m3055b();
            HlsMediaPlaylist.C1850b bVar2 = bVar;
            if (b.startsWith("#EXT")) {
                arrayList7.add(b);
            }
            if (b.startsWith("#EXT-X-PLAYLIST-TYPE")) {
                String q = m3059q(b, f21341r, hashMap3);
                if ("VOD".equals(q)) {
                    i = 1;
                } else if ("EVENT".equals(q)) {
                    i = 2;
                }
            } else if (b.equals("#EXT-X-I-FRAMES-ONLY")) {
                z4 = true;
            } else {
                if (b.startsWith("#EXT-X-START")) {
                    j = j10;
                    j8 = (long) (m3071e(b, f21302D) * 1000000.0d);
                } else {
                    j = j10;
                    if (b.startsWith("#EXT-X-SERVER-CONTROL")) {
                        double l = m3064l(b, f21342s, -9.223372036854776E18d);
                        long j20 = l == -9.223372036854776E18d ? -9223372036854775807L : (long) (l * 1000000.0d);
                        boolean k = m3065k(b, f21343t, false);
                        double l2 = m3064l(b, f21345v, -9.223372036854776E18d);
                        long j21 = l2 == -9.223372036854776E18d ? -9223372036854775807L : (long) (l2 * 1000000.0d);
                        double l3 = m3064l(b, f21346w, -9.223372036854776E18d);
                        fVar4 = new HlsMediaPlaylist.C1854f(j20, k, j21, l3 == -9.223372036854776E18d ? -9223372036854775807L : (long) (l3 * 1000000.0d), m3065k(b, f21347x, false));
                    } else if (b.startsWith("#EXT-X-PART-INF")) {
                        j17 = (long) (m3071e(b, f21339p) * 1000000.0d);
                    } else if (b.startsWith("#EXT-X-MAP")) {
                        String q2 = m3059q(b, f21310L, hashMap3);
                        String p = m3060p(b, f21304F, hashMap3);
                        if (p != null) {
                            int i5 = C6958m0.f26345a;
                            String[] split = p.split("@", -1);
                            j9 = Long.parseLong(split[0]);
                            if (split.length > 1) {
                                j11 = Long.parseLong(split[1]);
                            }
                        }
                        long j22 = j11;
                        long j23 = j9;
                        if (str8 == null || str9 != null) {
                            dVar = new HlsMediaPlaylist.C1852d(q2, j22, j23, str8, str9);
                            j9 = -1;
                            hashMap4 = hashMap6;
                            bVar = bVar2;
                            j10 = j;
                            j11 = 0;
                        } else {
                            throw new ParserException("The encryption IV attribute must be present when an initialization segment is encrypted with METHOD=AES-128.");
                        }
                    } else if (b.startsWith("#EXT-X-TARGETDURATION")) {
                        j18 = 1000000 * m3068h(b, f21337n);
                    } else if (b.startsWith("#EXT-X-MEDIA-SEQUENCE")) {
                        j19 = Long.parseLong(m3059q(b, f21348y, Collections.emptyMap()));
                        j14 = j19;
                    } else if (b.startsWith("#EXT-X-VERSION")) {
                        i3 = m3068h(b, f21340q);
                    } else {
                        if (b.startsWith("#EXT-X-DEFINE")) {
                            String p2 = m3060p(b, f21325a0, hashMap3);
                            if (p2 != null) {
                                String str10 = fVar2.f8831l.get(p2);
                                if (str10 != null) {
                                    hashMap3.put(p2, str10);
                                }
                            } else {
                                hashMap3.put(m3059q(b, f21315Q, hashMap3), m3059q(b, f21324Z, hashMap3));
                            }
                        } else if (b.startsWith("#EXTINF")) {
                            j15 = (long) (m3071e(b, f21349z) * 1000000.0d);
                            str6 = m3061o(b, f21299A, str5, hashMap3);
                        } else if (b.startsWith("#EXT-X-SKIP")) {
                            int h = m3068h(b, f21344u);
                            C5817h0.m2426r(gVar2 != null && arrayList5.isEmpty());
                            int i6 = C6958m0.f26345a;
                            int i7 = (int) (j19 - gVar2.f8849k);
                            int i8 = h + i7;
                            if (i7 < 0 || i8 > gVar2.f8856r.size()) {
                                throw new HlsPlaylistParser.C1855a();
                            }
                            long j24 = j13;
                            while (i7 < i8) {
                                HlsMediaPlaylist.C1852d dVar2 = gVar2.f8856r.get(i7);
                                if (j19 != gVar2.f8849k) {
                                    dVar2 = dVar2.m8706a(j24, (gVar2.f8848j - i2) + dVar2.f8870d);
                                }
                                arrayList5.add(dVar2);
                                j24 += dVar2.f8869c;
                                long j25 = dVar2.f8876j;
                                i8 = i8;
                                if (j25 != -1) {
                                    j11 = dVar2.f8875i + j25;
                                }
                                int i9 = dVar2.f8870d;
                                HlsMediaPlaylist.C1852d dVar3 = dVar2.f8868b;
                                DrmInitData uVar4 = dVar2.f8872f;
                                str8 = dVar2.f8873g;
                                String str11 = dVar2.f8874h;
                                if (str11 == null || !str11.equals(Long.toHexString(j14))) {
                                    str9 = dVar2.f8874h;
                                }
                                j14++;
                                i7++;
                                gVar2 = gVar;
                                j12 = j24;
                                i4 = i9;
                                dVar = dVar3;
                                uVar3 = uVar4;
                            }
                            fVar2 = fVar;
                            gVar2 = gVar;
                            j13 = j24;
                        } else {
                            if (b.startsWith("#EXT-X-KEY")) {
                                String q3 = m3059q(b, f21307I, hashMap3);
                                String o = m3061o(b, f21308J, "identity", hashMap3);
                                if ("NONE".equals(q3)) {
                                    treeMap.clear();
                                    str4 = null;
                                    str3 = null;
                                    uVar3 = null;
                                } else {
                                    str3 = m3060p(b, f21311M, hashMap3);
                                    if ("identity".equals(o)) {
                                        str4 = "AES-128".equals(q3) ? outline.m3653M(outline.m3646T("file://"), this.f21352c, "/keys/mt.key") : null;
                                    } else {
                                        if (str7 == null) {
                                            str7 = m3069g(q3);
                                        }
                                        DrmInitData.C1027b f = m3070f(b, o, hashMap3);
                                        if (f != null) {
                                            treeMap.put(o, f);
                                            str4 = null;
                                            uVar3 = null;
                                        }
                                    }
                                }
                                str2 = str5;
                                str9 = str3;
                                j4 = j14;
                                j10 = j;
                                str8 = str4;
                            } else {
                                if (b.startsWith("#EXT-X-BYTERANGE")) {
                                    String q4 = m3059q(b, f21303E, hashMap3);
                                    int i10 = C6958m0.f26345a;
                                    String[] split2 = q4.split("@", -1);
                                    j9 = Long.parseLong(split2[0]);
                                    if (split2.length > 1) {
                                        j11 = Long.parseLong(split2[1]);
                                    }
                                } else {
                                    if (b.startsWith("#EXT-X-DISCONTINUITY-SEQUENCE")) {
                                        i2 = Integer.parseInt(b.substring(b.indexOf(58) + 1));
                                        z2 = true;
                                    } else if (b.equals("#EXT-X-DISCONTINUITY")) {
                                        i4++;
                                    } else if (b.startsWith("#EXT-X-PROGRAM-DATE-TIME")) {
                                        if (j == 0) {
                                            j10 = C.m2788b(C6958m0.m640M(b.substring(b.indexOf(58) + 1))) - j13;
                                            str2 = str5;
                                            j4 = j14;
                                        }
                                    } else if (b.equals("#EXT-X-GAP")) {
                                        z3 = true;
                                    } else if (b.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                                        z5 = true;
                                    } else if (b.equals("#EXT-X-ENDLIST")) {
                                        z6 = true;
                                    } else {
                                        if (b.startsWith("#EXT-X-RENDITION-REPORT")) {
                                            long n = m3062n(b, f21300B, (j19 + arrayList5.size()) - (arrayList8.isEmpty() ? 1L : 0L));
                                            int m = m3063m(b, f21301C, j17 != -9223372036854775807L ? (arrayList8.isEmpty() ? ((HlsMediaPlaylist.C1852d) AnimatorSetCompat.m2361T(arrayList5)).f8866m : arrayList8).size() - 1 : -1);
                                            Uri parse = Uri.parse(C5817h0.m2465d0(str, m3059q(b, f21310L, hashMap3)));
                                            str2 = str5;
                                            hashMap5.put(parse, new HlsMediaPlaylist.C1851c(parse, n, m));
                                        } else {
                                            str2 = str5;
                                            if (!b.startsWith("#EXT-X-PRELOAD-HINT")) {
                                                j3 = j14;
                                                if (b.startsWith("#EXT-X-PART")) {
                                                    String d = m3072d(j3, str8, str9);
                                                    String q5 = m3059q(b, f21310L, hashMap3);
                                                    long e = (long) (m3071e(b, f21338o) * 1000000.0d);
                                                    hashMap = hashMap5;
                                                    boolean k2 = m3065k(b, f21322X, false) | (z5 && arrayList8.isEmpty());
                                                    boolean k3 = m3065k(b, f21323Y, false);
                                                    String p3 = m3060p(b, f21304F, hashMap3);
                                                    if (p3 != null) {
                                                        int i11 = C6958m0.f26345a;
                                                        String[] split3 = p3.split("@", -1);
                                                        j6 = Long.parseLong(split3[0]);
                                                        if (split3.length > 1) {
                                                            j16 = Long.parseLong(split3[1]);
                                                        }
                                                        j7 = -1;
                                                    } else {
                                                        j7 = -1;
                                                        j6 = -1;
                                                    }
                                                    long j26 = j7;
                                                    long j27 = j6;
                                                    int i12 = (j27 > j26 ? 1 : (j27 == j26 ? 0 : -1));
                                                    if (i12 == 0) {
                                                        j16 = 0;
                                                    }
                                                    if (uVar3 != null || treeMap.isEmpty()) {
                                                        arrayList = arrayList7;
                                                        arrayList4 = arrayList5;
                                                    } else {
                                                        arrayList = arrayList7;
                                                        DrmInitData.C1027b[] bVarArr = (DrmInitData.C1027b[]) treeMap.values().toArray(new DrmInitData.C1027b[0]);
                                                        arrayList4 = arrayList5;
                                                        DrmInitData uVar5 = new DrmInitData(str7, true, bVarArr);
                                                        if (uVar2 == null) {
                                                            uVar2 = m3073c(str7, bVarArr);
                                                        }
                                                        uVar3 = uVar5;
                                                    }
                                                    arrayList3 = arrayList8;
                                                    arrayList3.add(new HlsMediaPlaylist.C1850b(q5, dVar, e, i4, j12, uVar3, str8, d, j16, j27, k3, k2, false));
                                                    j12 += e;
                                                    if (i12 != 0) {
                                                        j16 += j27;
                                                    }
                                                } else {
                                                    arrayList = arrayList7;
                                                    hashMap = hashMap5;
                                                    arrayList4 = arrayList5;
                                                    arrayList3 = arrayList8;
                                                    if (!b.startsWith("#")) {
                                                        String d2 = m3072d(j3, str8, str9);
                                                        j2 = j3 + 1;
                                                        String r = m3058r(b, hashMap3);
                                                        hashMap4 = hashMap6;
                                                        HlsMediaPlaylist.C1852d dVar4 = (HlsMediaPlaylist.C1852d) hashMap4.get(r);
                                                        int i13 = (j9 > (-1L) ? 1 : (j9 == (-1L) ? 0 : -1));
                                                        if (i13 == 0) {
                                                            j5 = 0;
                                                        } else {
                                                            if (z4 && dVar == null && dVar4 == null) {
                                                                dVar4 = new HlsMediaPlaylist.C1852d(r, 0L, j11, null, null);
                                                                hashMap4.put(r, dVar4);
                                                            }
                                                            j5 = j11;
                                                        }
                                                        if (uVar3 != null || treeMap.isEmpty()) {
                                                            hashMap2 = hashMap3;
                                                            uVar = uVar3;
                                                        } else {
                                                            DrmInitData.C1027b[] bVarArr2 = (DrmInitData.C1027b[]) treeMap.values().toArray(new DrmInitData.C1027b[0]);
                                                            hashMap2 = hashMap3;
                                                            uVar = new DrmInitData(str7, true, bVarArr2);
                                                            if (uVar2 == null) {
                                                                uVar2 = m3073c(str7, bVarArr2);
                                                            }
                                                        }
                                                        HlsMediaPlaylist.C1852d dVar5 = new HlsMediaPlaylist.C1852d(r, dVar != null ? dVar : dVar4, str6, j15, i4, j13, uVar, str8, d2, j5, j9, z3, arrayList3);
                                                        arrayList2 = arrayList4;
                                                        arrayList2.add(dVar5);
                                                        j13 += j15;
                                                        arrayList8 = new ArrayList();
                                                        if (i13 != 0) {
                                                            j5 += j9;
                                                        }
                                                        z3 = false;
                                                        uVar3 = uVar;
                                                        j11 = j5;
                                                        j12 = j13;
                                                        str6 = str2;
                                                        j9 = -1;
                                                        j15 = 0;
                                                        gVar2 = gVar;
                                                        arrayList5 = arrayList2;
                                                        hashMap3 = hashMap2;
                                                        hashMap5 = hashMap;
                                                        bVar = bVar2;
                                                        j10 = j;
                                                        fVar2 = fVar;
                                                        j14 = j2;
                                                        arrayList7 = arrayList;
                                                        str5 = str2;
                                                    }
                                                }
                                                hashMap2 = hashMap3;
                                                hashMap4 = hashMap6;
                                                arrayList2 = arrayList4;
                                                j2 = j3;
                                                arrayList8 = arrayList3;
                                                gVar2 = gVar;
                                                arrayList5 = arrayList2;
                                                hashMap3 = hashMap2;
                                                hashMap5 = hashMap;
                                                bVar = bVar2;
                                                j10 = j;
                                                fVar2 = fVar;
                                                j14 = j2;
                                                arrayList7 = arrayList;
                                                str5 = str2;
                                            } else if (bVar2 == null && "PART".equals(m3059q(b, f21313O, hashMap3))) {
                                                String q6 = m3059q(b, f21310L, hashMap3);
                                                long n2 = m3062n(b, f21305G, -1L);
                                                long n3 = m3062n(b, f21306H, -1L);
                                                j4 = j14;
                                                String d3 = m3072d(j4, str8, str9);
                                                if (uVar3 == null && !treeMap.isEmpty()) {
                                                    DrmInitData.C1027b[] bVarArr3 = (DrmInitData.C1027b[]) treeMap.values().toArray(new DrmInitData.C1027b[0]);
                                                    DrmInitData uVar6 = new DrmInitData(str7, true, bVarArr3);
                                                    if (uVar2 == null) {
                                                        uVar2 = m3073c(str7, bVarArr3);
                                                    }
                                                    uVar3 = uVar6;
                                                }
                                                int i14 = (n2 > (-1L) ? 1 : (n2 == (-1L) ? 0 : -1));
                                                if (i14 == 0 || n3 != -1) {
                                                    bVar2 = new HlsMediaPlaylist.C1850b(q6, dVar, 0L, i4, j12, uVar3, str8, d3, i14 != 0 ? n2 : 0L, n3, false, false, true);
                                                }
                                                j10 = j;
                                            }
                                        }
                                        hashMap2 = hashMap3;
                                        arrayList2 = arrayList5;
                                        arrayList3 = arrayList8;
                                        j3 = j14;
                                        hashMap4 = hashMap6;
                                        arrayList = arrayList7;
                                        hashMap = hashMap5;
                                        j2 = j3;
                                        arrayList8 = arrayList3;
                                        gVar2 = gVar;
                                        arrayList5 = arrayList2;
                                        hashMap3 = hashMap2;
                                        hashMap5 = hashMap;
                                        bVar = bVar2;
                                        j10 = j;
                                        fVar2 = fVar;
                                        j14 = j2;
                                        arrayList7 = arrayList;
                                        str5 = str2;
                                    }
                                    fVar2 = fVar;
                                    gVar2 = gVar;
                                }
                                j10 = j;
                                str2 = str5;
                                j4 = j14;
                            }
                            fVar2 = fVar;
                            gVar2 = gVar;
                            j14 = j4;
                            hashMap4 = hashMap6;
                            bVar = bVar2;
                            str5 = str2;
                        }
                        str2 = str5;
                        hashMap2 = hashMap3;
                        arrayList2 = arrayList5;
                        arrayList3 = arrayList8;
                        j3 = j14;
                        hashMap4 = hashMap6;
                        arrayList = arrayList7;
                        hashMap = hashMap5;
                        j2 = j3;
                        arrayList8 = arrayList3;
                        gVar2 = gVar;
                        arrayList5 = arrayList2;
                        hashMap3 = hashMap2;
                        hashMap5 = hashMap;
                        bVar = bVar2;
                        j10 = j;
                        fVar2 = fVar;
                        j14 = j2;
                        arrayList7 = arrayList;
                        str5 = str2;
                    }
                }
                hashMap4 = hashMap6;
                bVar = bVar2;
                j10 = j;
            }
            hashMap4 = hashMap6;
            bVar = bVar2;
        }
        ArrayList arrayList9 = arrayList7;
        HlsMediaPlaylist.C1850b bVar3 = bVar;
        long j28 = j10;
        HashMap hashMap7 = hashMap5;
        ArrayList arrayList10 = arrayList5;
        ArrayList arrayList11 = arrayList8;
        boolean z7 = true;
        if (bVar3 != null) {
            arrayList11.add(bVar3);
        }
        if (j28 == 0) {
            z7 = false;
        }
        return new HlsMediaPlaylist(i, str, arrayList9, j8, false, j28, z2, i2, j19, i3, j18, j17, z5, z6, z7, uVar2, arrayList10, arrayList11, fVar4, hashMap7);
    }
}
