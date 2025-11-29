package tencent.p101ci;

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

/* renamed from: tencent.ci.b */
/* loaded from: classes.dex */
public final class MDHlsPlaylistParser implements ParsingLoadable.AbstractC6151a<HlsPlaylist> {

    /* renamed from: a */
    public final HlsMasterPlaylist f6942a;

    /* renamed from: b */
    public final HlsMediaPlaylist f6943b;

    /* renamed from: c */
    public static final Pattern f6918c = Pattern.compile("AVERAGE-BANDWIDTH=(\\d+)\\b");

    /* renamed from: d */
    public static final Pattern f6919d = Pattern.compile("VIDEO=\"(.+?)\"");

    /* renamed from: e */
    public static final Pattern f6920e = Pattern.compile("AUDIO=\"(.+?)\"");

    /* renamed from: f */
    public static final Pattern f6921f = Pattern.compile("SUBTITLES=\"(.+?)\"");

    /* renamed from: g */
    public static final Pattern f6922g = Pattern.compile("CLOSED-CAPTIONS=\"(.+?)\"");

    /* renamed from: h */
    public static final Pattern f6923h = Pattern.compile("[^-]BANDWIDTH=(\\d+)\\b");

    /* renamed from: i */
    public static final Pattern f6924i = Pattern.compile("CHANNELS=\"(.+?)\"");

    /* renamed from: j */
    public static final Pattern f6925j = Pattern.compile("CODECS=\"(.+?)\"");

    /* renamed from: k */
    public static final Pattern f6926k = Pattern.compile("RESOLUTION=(\\d+x\\d+)");

    /* renamed from: l */
    public static final Pattern f6927l = Pattern.compile("FRAME-RATE=([\\d\\.]+)\\b");

    /* renamed from: m */
    public static final Pattern f6928m = Pattern.compile("#EXT-X-TARGETDURATION:(\\d+)\\b");

    /* renamed from: n */
    public static final Pattern f6929n = Pattern.compile("DURATION=([\\d\\.]+)\\b");

    /* renamed from: o */
    public static final Pattern f6930o = Pattern.compile("PART-TARGET=([\\d\\.]+)\\b");

    /* renamed from: p */
    public static final Pattern f6931p = Pattern.compile("#EXT-X-VERSION:(\\d+)\\b");

    /* renamed from: q */
    public static final Pattern f6932q = Pattern.compile("#EXT-X-PLAYLIST-TYPE:(.+)\\b");

    /* renamed from: r */
    public static final Pattern f6933r = Pattern.compile("CAN-SKIP-UNTIL=([\\d\\.]+)\\b");

    /* renamed from: s */
    public static final Pattern f6934s = m9368b("CAN-SKIP-DATERANGES");

    /* renamed from: t */
    public static final Pattern f6935t = Pattern.compile("SKIPPED-SEGMENTS=(\\d+)\\b");

    /* renamed from: u */
    public static final Pattern f6936u = Pattern.compile("[:|,]HOLD-BACK=([\\d\\.]+)\\b");

    /* renamed from: v */
    public static final Pattern f6937v = Pattern.compile("PART-HOLD-BACK=([\\d\\.]+)\\b");

    /* renamed from: w */
    public static final Pattern f6938w = m9368b("CAN-BLOCK-RELOAD");

    /* renamed from: x */
    public static final Pattern f6939x = Pattern.compile("#EXT-X-MEDIA-SEQUENCE:(\\d+)\\b");

    /* renamed from: y */
    public static final Pattern f6940y = Pattern.compile("#EXTINF:([\\d\\.]+)\\b");

    /* renamed from: z */
    public static final Pattern f6941z = Pattern.compile("#EXTINF:[\\d\\.]+\\b,(.+)");

    /* renamed from: A */
    public static final Pattern f6891A = Pattern.compile("LAST-MSN=(\\d+)\\b");

    /* renamed from: B */
    public static final Pattern f6892B = Pattern.compile("LAST-PART=(\\d+)\\b");

    /* renamed from: C */
    public static final Pattern f6893C = Pattern.compile("TIME-OFFSET=(-?[\\d\\.]+)\\b");

    /* renamed from: D */
    public static final Pattern f6894D = Pattern.compile("#EXT-X-BYTERANGE:(\\d+(?:@\\d+)?)\\b");

    /* renamed from: E */
    public static final Pattern f6895E = Pattern.compile("BYTERANGE=\"(\\d+(?:@\\d+)?)\\b\"");

    /* renamed from: F */
    public static final Pattern f6896F = Pattern.compile("BYTERANGE-START=(\\d+)\\b");

    /* renamed from: G */
    public static final Pattern f6897G = Pattern.compile("BYTERANGE-LENGTH=(\\d+)\\b");

    /* renamed from: H */
    public static final Pattern f6898H = Pattern.compile("METHOD=(NONE|AES-128|SAMPLE-AES|SAMPLE-AES-CENC|SAMPLE-AES-CTR)\\s*(?:,|$)");

    /* renamed from: I */
    public static final Pattern f6899I = Pattern.compile("KEYFORMAT=\"(.+?)\"");

    /* renamed from: J */
    public static final Pattern f6900J = Pattern.compile("KEYFORMATVERSIONS=\"(.+?)\"");

    /* renamed from: K */
    public static final Pattern f6901K = Pattern.compile("URI=\"(.+?)\"");

    /* renamed from: L */
    public static final Pattern f6902L = Pattern.compile("IV=([^,.*]+)");

    /* renamed from: M */
    public static final Pattern f6903M = Pattern.compile("TYPE=(AUDIO|VIDEO|SUBTITLES|CLOSED-CAPTIONS)");

    /* renamed from: N */
    public static final Pattern f6904N = Pattern.compile("TYPE=(PART|MAP)");

    /* renamed from: O */
    public static final Pattern f6905O = Pattern.compile("LANGUAGE=\"(.+?)\"");

    /* renamed from: P */
    public static final Pattern f6906P = Pattern.compile("NAME=\"(.+?)\"");

    /* renamed from: Q */
    public static final Pattern f6907Q = Pattern.compile("GROUP-ID=\"(.+?)\"");

    /* renamed from: R */
    public static final Pattern f6908R = Pattern.compile("CHARACTERISTICS=\"(.+?)\"");

    /* renamed from: S */
    public static final Pattern f6909S = Pattern.compile("INSTREAM-ID=\"((?:CC|SERVICE)\\d+)\"");

    /* renamed from: T */
    public static final Pattern f6910T = m9368b("AUTOSELECT");

    /* renamed from: U */
    public static final Pattern f6911U = m9368b("DEFAULT");

    /* renamed from: V */
    public static final Pattern f6912V = m9368b("FORCED");

    /* renamed from: W */
    public static final Pattern f6913W = m9368b("INDEPENDENT");

    /* renamed from: X */
    public static final Pattern f6914X = m9368b("GAP");

    /* renamed from: Y */
    public static final Pattern f6915Y = Pattern.compile("VALUE=\"(.+?)\"");

    /* renamed from: Z */
    public static final Pattern f6916Z = Pattern.compile("IMPORT=\"(.+?)\"");

    /* renamed from: a0 */
    public static final Pattern f6917a0 = Pattern.compile("\\{\\$([a-zA-Z0-9\\-_]+)\\}");

    /* compiled from: MDHlsPlaylistParser.java */
    /* renamed from: tencent.ci.b$a */
    /* loaded from: classes.dex */
    public static class C1380a {

        /* renamed from: a */
        public final BufferedReader f6944a;

        /* renamed from: b */
        public final Queue<String> f6945b;

        /* renamed from: c */
        public String f6946c;

        public C1380a(Queue<String> queue, BufferedReader bufferedReader) {
            this.f6945b = queue;
            this.f6944a = bufferedReader;
        }

        /* renamed from: a */
        public boolean m9350a() {
            String trim;
            if (this.f6946c != null) {
                return true;
            }
            if (!this.f6945b.isEmpty()) {
                String poll = this.f6945b.poll();
                Objects.requireNonNull(poll);
                this.f6946c = poll;
                return true;
            }
            do {
                String readLine = this.f6944a.readLine();
                this.f6946c = readLine;
                if (readLine == null) {
                    return false;
                }
                trim = readLine.trim();
                this.f6946c = trim;
            } while (trim.isEmpty());
            return true;
        }

        /* renamed from: b */
        public String m9349b() {
            if (m9350a()) {
                String str = this.f6946c;
                this.f6946c = null;
                return str;
            }
            throw new NoSuchElementException();
        }
    }

    public MDHlsPlaylistParser(HlsMasterPlaylist fVar, HlsMediaPlaylist gVar) {
        this.f6942a = fVar;
        this.f6943b = gVar;
        File externalCacheDir = AbstractApplicationC3661k.f15444c.getExternalCacheDir();
        C5964j.m2155c(externalCacheDir);
        C5964j.m2149i(externalCacheDir.getAbsolutePath(), "/kh");
    }

    /* renamed from: b */
    public static Pattern m9368b(String str) {
        StringBuilder X = outline.m3642X(str, "=(", "NO", "|", "YES");
        X.append(")");
        return Pattern.compile(X.toString());
    }

    /* renamed from: c */
    public static DrmInitData m9367c(String str, DrmInitData.C1027b[] bVarArr) {
        DrmInitData.C1027b[] bVarArr2 = new DrmInitData.C1027b[bVarArr.length];
        for (int i = 0; i < bVarArr.length; i++) {
            bVarArr2[i] = bVarArr[i].m9767a(null);
        }
        return new DrmInitData(str, true, bVarArr2);
    }

    /* renamed from: d */
    public static String m9366d(long j, String str, String str2) {
        if (str == null) {
            return null;
        }
        return str2 != null ? str2 : Long.toHexString(j);
    }

    /* renamed from: e */
    public static double m9365e(String str, Pattern pattern) {
        return Double.parseDouble(m9353q(str, pattern, Collections.emptyMap()));
    }

    /* renamed from: f */
    public static DrmInitData.C1027b m9364f(String str, String str2, Map<String, String> map) {
        String o = m9355o(str, f6900J, "1", map);
        if ("urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed".equals(str2)) {
            String q = m9353q(str, f6901K, map);
            return new DrmInitData.C1027b(C.f21915d, null, "video/mp4", Base64.decode(q.substring(q.indexOf(44)), 0));
        } else if ("com.widevine".equals(str2)) {
            return new DrmInitData.C1027b(C.f21915d, null, "hls", C6958m0.m649D(str));
        } else {
            if (!"com.microsoft.playready".equals(str2) || !"1".equals(o)) {
                return null;
            }
            String q2 = m9353q(str, f6901K, map);
            byte[] decode = Base64.decode(q2.substring(q2.indexOf(44)), 0);
            UUID uuid = C.f21916e;
            return new DrmInitData.C1027b(uuid, null, "video/mp4", C5708a.m2934C(uuid, decode));
        }
    }

    /* renamed from: g */
    public static String m9363g(String str) {
        return ("SAMPLE-AES-CENC".equals(str) || "SAMPLE-AES-CTR".equals(str)) ? "cenc" : "cbcs";
    }

    /* renamed from: h */
    public static int m9362h(String str, Pattern pattern) {
        return Integer.parseInt(m9353q(str, pattern, Collections.emptyMap()));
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
    public static tencent.p185f6.HlsMasterPlaylist m9361i(tencent.p101ci.MDHlsPlaylistParser.C1380a r35, java.lang.String r36) {
        /*
            Method dump skipped, instructions count: 1332
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p101ci.MDHlsPlaylistParser.m9361i(tencent.ci.b$a, java.lang.String):tencent.f6.f");
    }

    /* renamed from: k */
    public static boolean m9359k(String str, Pattern pattern, boolean z) {
        Matcher matcher = pattern.matcher(str);
        return matcher.find() ? "YES".equals(matcher.group(1)) : z;
    }

    /* renamed from: l */
    public static double m9358l(String str, Pattern pattern, double d) {
        Matcher matcher = pattern.matcher(str);
        if (!matcher.find()) {
            return d;
        }
        String group = matcher.group(1);
        Objects.requireNonNull(group);
        return Double.parseDouble(group);
    }

    /* renamed from: m */
    public static int m9357m(String str, Pattern pattern, int i) {
        Matcher matcher = pattern.matcher(str);
        if (!matcher.find()) {
            return i;
        }
        String group = matcher.group(1);
        Objects.requireNonNull(group);
        return Integer.parseInt(group);
    }

    /* renamed from: n */
    public static long m9356n(String str, Pattern pattern, long j) {
        Matcher matcher = pattern.matcher(str);
        if (!matcher.find()) {
            return j;
        }
        String group = matcher.group(1);
        Objects.requireNonNull(group);
        return Long.parseLong(group);
    }

    /* renamed from: o */
    public static String m9355o(String str, Pattern pattern, String str2, Map<String, String> map) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            str2 = matcher.group(1);
            Objects.requireNonNull(str2);
        }
        return (map.isEmpty() || str2 == null) ? str2 : m9352r(str2, map);
    }

    /* renamed from: p */
    public static String m9354p(String str, Pattern pattern, Map<String, String> map) {
        return m9355o(str, pattern, null, map);
    }

    /* renamed from: q */
    public static String m9353q(String str, Pattern pattern, Map<String, String> map) {
        String o = m9355o(str, pattern, null, map);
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
    public static String m9352r(String str, Map<String, String> map) {
        Matcher matcher = f6917a0.matcher(str);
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
    public static int m9351s(BufferedReader bufferedReader, boolean z, int i) {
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
        r7 = m9361i(new tencent.p101ci.MDHlsPlaylistParser.C1380a(r8, r0), r7.toString());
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
        r7 = m9360j(r6.f6942a, r6.f6943b, new tencent.p101ci.MDHlsPlaylistParser.C1380a(r8, r0), r7.toString());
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
            int r1 = m9351s(r0, r3, r1)     // Catch: java.lang.Throwable -> Lef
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
            int r1 = m9351s(r0, r2, r1)     // Catch: java.lang.Throwable -> Lef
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
            tencent.ci.b$a r1 = new tencent.ci.b$a     // Catch: java.lang.Throwable -> Lef
            r1.<init>(r8, r0)     // Catch: java.lang.Throwable -> Lef
            java.lang.String r7 = r7.toString()     // Catch: java.lang.Throwable -> Lef
            tencent.f6.f r7 = m9361i(r1, r7)     // Catch: java.lang.Throwable -> Lef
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
            tencent.f6.f r1 = r6.f6942a     // Catch: java.lang.Throwable -> Lef
            tencent.f6.g r2 = r6.f6943b     // Catch: java.lang.Throwable -> Lef
            tencent.ci.b$a r3 = new tencent.ci.b$a     // Catch: java.lang.Throwable -> Lef
            r3.<init>(r8, r0)     // Catch: java.lang.Throwable -> Lef
            java.lang.String r7 = r7.toString()     // Catch: java.lang.Throwable -> Lef
            tencent.f6.g r7 = r6.m9360j(r1, r2, r3, r7)     // Catch: java.lang.Throwable -> Lef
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
        throw new UnsupportedOperationException("Method not decompiled: tencent.p101ci.MDHlsPlaylistParser.mo752a(android.net.Uri, java.io.InputStream):java.lang.Object");
    }

    /* renamed from: j */
    public final HlsMediaPlaylist m9360j(HlsMasterPlaylist fVar, HlsMediaPlaylist gVar, C1380a aVar, String str) {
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
        while (aVar.m9350a()) {
            String b = aVar.m9349b();
            if (b.startsWith("#EXT")) {
                arrayList10.add(b);
            }
            if (b.startsWith("#EXT-X-PLAYLIST-TYPE")) {
                String q = m9353q(b, f6932q, hashMap7);
                if ("VOD".equals(q)) {
                    i = 1;
                } else if ("EVENT".equals(q)) {
                    i = 2;
                }
            } else if (b.equals("#EXT-X-I-FRAMES-ONLY")) {
                z6 = true;
            } else if (b.startsWith("#EXT-X-START")) {
                arrayList10 = arrayList10;
                j13 = (long) (m9365e(b, f6893C) * 1000000.0d);
            } else {
                ArrayList arrayList11 = arrayList10;
                if (b.startsWith("#EXT-X-SERVER-CONTROL")) {
                    arrayList2 = arrayList11;
                    hashMap = hashMap9;
                    double l = m9358l(b, f6933r, -9.223372036854776E18d);
                    long j17 = l == -9.223372036854776E18d ? -9223372036854775807L : (long) (l * 1000000.0d);
                    boolean k = m9359k(b, f6934s, false);
                    double l2 = m9358l(b, f6936u, -9.223372036854776E18d);
                    long j18 = l2 == -9.223372036854776E18d ? -9223372036854775807L : (long) (l2 * 1000000.0d);
                    double l3 = m9358l(b, f6937v, -9.223372036854776E18d);
                    fVar4 = new HlsMediaPlaylist.C1854f(j17, k, j18, l3 == -9.223372036854776E18d ? -9223372036854775807L : (long) (l3 * 1000000.0d), m9359k(b, f6938w, false));
                } else {
                    arrayList2 = arrayList11;
                    hashMap = hashMap9;
                    if (b.startsWith("#EXT-X-PART-INF")) {
                        j15 = (long) (m9365e(b, f6930o) * 1000000.0d);
                    } else if (b.startsWith("#EXT-X-MAP")) {
                        String q2 = m9353q(b, f6901K, hashMap7);
                        String p = m9354p(b, f6895E, hashMap7);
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
                        j14 = m9362h(b, f6928m) * 1000000;
                    } else if (b.startsWith("#EXT-X-MEDIA-SEQUENCE")) {
                        j6 = Long.parseLong(m9353q(b, f6939x, Collections.emptyMap()));
                        j9 = j6;
                    } else if (b.startsWith("#EXT-X-VERSION")) {
                        i3 = m9362h(b, f6931p);
                    } else {
                        if (b.startsWith("#EXT-X-DEFINE")) {
                            String p2 = m9354p(b, f6916Z, hashMap7);
                            if (p2 != null) {
                                String str9 = fVar2.f8831l.get(p2);
                                if (str9 != null) {
                                    hashMap7.put(p2, str9);
                                }
                            } else {
                                hashMap7.put(m9353q(b, f6906P, hashMap7), m9353q(b, f6915Y, hashMap7));
                            }
                            hashMap2 = hashMap8;
                            arrayList3 = arrayList9;
                            str2 = str8;
                            hashMap3 = hashMap;
                            arrayList4 = arrayList8;
                        } else if (b.startsWith("#EXTINF")) {
                            j11 = (long) (m9365e(b, f6940y) * 1000000.0d);
                            str5 = m9355o(b, f6941z, str4, hashMap7);
                        } else if (b.startsWith("#EXT-X-SKIP")) {
                            int h = m9362h(b, f6935t);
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
                                String q3 = m9353q(b, f6898H, hashMap7);
                                String o = m9355o(b, f6899I, "identity", hashMap7);
                                if ("NONE".equals(q3)) {
                                    treeMap2.clear();
                                    str6 = null;
                                    str7 = null;
                                    uVar3 = null;
                                } else {
                                    String p3 = m9354p(b, f6902L, hashMap7);
                                    if ("identity".equals(o)) {
                                        if ("AES-128".equals(q3)) {
                                            str6 = m9353q(b.replace("asdfghjkl", "key"), f6901K, hashMap7);
                                            str7 = p3;
                                        }
                                        str7 = p3;
                                        str6 = null;
                                    } else {
                                        String str12 = str8;
                                        str8 = str12 == null ? m9363g(q3) : str12;
                                        DrmInitData.C1027b f = m9364f(b, o, hashMap7);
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
                                    String q4 = m9353q(b, f6894D, hashMap7);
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
                                    long n = m9356n(b, f6891A, (j6 + arrayList8.size()) - (arrayList3.isEmpty() ? 1L : 0L));
                                    int m = m9357m(b, f6892B, j15 != -9223372036854775807L ? (arrayList3.isEmpty() ? ((HlsMediaPlaylist.C1852d) AnimatorSetCompat.m2361T(arrayList4)).f8866m : arrayList3).size() - 1 : -1);
                                    Uri parse = Uri.parse(C5817h0.m2465d0(str, m9353q(b, f6901K, hashMap7)));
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
                                        if (bVar == null && "PART".equals(m9353q(b, f6904N, hashMap7))) {
                                            String q5 = m9353q(b, f6901K, hashMap7);
                                            long n2 = m9356n(b, f6896F, -1L);
                                            long n3 = m9356n(b, f6897G, -1L);
                                            j2 = j9;
                                            String d = m9366d(j2, str6, str7);
                                            if (uVar3 == null && !treeMap2.isEmpty()) {
                                                DrmInitData.C1027b[] bVarArr = (DrmInitData.C1027b[]) treeMap2.values().toArray(new DrmInitData.C1027b[0]);
                                                DrmInitData uVar5 = new DrmInitData(str2, true, bVarArr);
                                                if (uVar2 == null) {
                                                    uVar2 = m9367c(str2, bVarArr);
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
                                            String d2 = m9366d(j, str6, str7);
                                            String q6 = m9353q(b, f6901K, hashMap7);
                                            long e = (long) (m9365e(b, f6929n) * 1000000.0d);
                                            hashMap4 = hashMap6;
                                            str3 = str4;
                                            boolean k2 = m9359k(b, f6913W, false) | (z2 && arrayList3.isEmpty());
                                            boolean k3 = m9359k(b, f6914X, false);
                                            String p4 = m9354p(b, f6895E, hashMap7);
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
                                                    uVar2 = m9367c(str2, bVarArr2);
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
                                                String d3 = m9366d(j, str6, str7);
                                                j9 = j + 1;
                                                String r = m9352r(b, hashMap7);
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
                                                        uVar2 = m9367c(str2, bVarArr3);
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
