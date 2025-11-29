package tencent.p629tg;

import android.net.Uri;
import android.util.Base64;
import java.io.BufferedReader;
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
import tencent.p583s1.outline;
import tencent.p676v1.C5708a;
import tencent.p679v4.C;
import tencent.p679v4.ParserException;
import tencent.p681v6.C5817h0;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p712w6.ParsingLoadable;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.tg.b */
/* loaded from: classes.dex */
public final class KuaiGouHlsPlaylistParser implements ParsingLoadable.AbstractC6151a<HlsPlaylist> {

    /* renamed from: a */
    public final HlsMasterPlaylist f20736a;

    /* renamed from: b */
    public final HlsMediaPlaylist f20737b;

    /* renamed from: c */
    public static final Pattern f20712c = Pattern.compile("AVERAGE-BANDWIDTH=(\\d+)\\b");

    /* renamed from: d */
    public static final Pattern f20713d = Pattern.compile("VIDEO=\"(.+?)\"");

    /* renamed from: e */
    public static final Pattern f20714e = Pattern.compile("AUDIO=\"(.+?)\"");

    /* renamed from: f */
    public static final Pattern f20715f = Pattern.compile("SUBTITLES=\"(.+?)\"");

    /* renamed from: g */
    public static final Pattern f20716g = Pattern.compile("CLOSED-CAPTIONS=\"(.+?)\"");

    /* renamed from: h */
    public static final Pattern f20717h = Pattern.compile("[^-]BANDWIDTH=(\\d+)\\b");

    /* renamed from: i */
    public static final Pattern f20718i = Pattern.compile("CHANNELS=\"(.+?)\"");

    /* renamed from: j */
    public static final Pattern f20719j = Pattern.compile("CODECS=\"(.+?)\"");

    /* renamed from: k */
    public static final Pattern f20720k = Pattern.compile("RESOLUTION=(\\d+x\\d+)");

    /* renamed from: l */
    public static final Pattern f20721l = Pattern.compile("FRAME-RATE=([\\d\\.]+)\\b");

    /* renamed from: m */
    public static final Pattern f20722m = Pattern.compile("#EXT-X-TARGETDURATION:(\\d+)\\b");

    /* renamed from: n */
    public static final Pattern f20723n = Pattern.compile("DURATION=([\\d\\.]+)\\b");

    /* renamed from: o */
    public static final Pattern f20724o = Pattern.compile("PART-TARGET=([\\d\\.]+)\\b");

    /* renamed from: p */
    public static final Pattern f20725p = Pattern.compile("#EXT-X-VERSION:(\\d+)\\b");

    /* renamed from: q */
    public static final Pattern f20726q = Pattern.compile("#EXT-X-PLAYLIST-TYPE:(.+)\\b");

    /* renamed from: r */
    public static final Pattern f20727r = Pattern.compile("CAN-SKIP-UNTIL=([\\d\\.]+)\\b");

    /* renamed from: s */
    public static final Pattern f20728s = m3338b("CAN-SKIP-DATERANGES");

    /* renamed from: t */
    public static final Pattern f20729t = Pattern.compile("SKIPPED-SEGMENTS=(\\d+)\\b");

    /* renamed from: u */
    public static final Pattern f20730u = Pattern.compile("[:|,]HOLD-BACK=([\\d\\.]+)\\b");

    /* renamed from: v */
    public static final Pattern f20731v = Pattern.compile("PART-HOLD-BACK=([\\d\\.]+)\\b");

    /* renamed from: w */
    public static final Pattern f20732w = m3338b("CAN-BLOCK-RELOAD");

    /* renamed from: x */
    public static final Pattern f20733x = Pattern.compile("#EXT-X-MEDIA-SEQUENCE:(\\d+)\\b");

    /* renamed from: y */
    public static final Pattern f20734y = Pattern.compile("#EXTINF:([\\d\\.]+)\\b");

    /* renamed from: z */
    public static final Pattern f20735z = Pattern.compile("#EXTINF:[\\d\\.]+\\b,(.+)");

    /* renamed from: A */
    public static final Pattern f20685A = Pattern.compile("LAST-MSN=(\\d+)\\b");

    /* renamed from: B */
    public static final Pattern f20686B = Pattern.compile("LAST-PART=(\\d+)\\b");

    /* renamed from: C */
    public static final Pattern f20687C = Pattern.compile("TIME-OFFSET=(-?[\\d\\.]+)\\b");

    /* renamed from: D */
    public static final Pattern f20688D = Pattern.compile("#EXT-X-BYTERANGE:(\\d+(?:@\\d+)?)\\b");

    /* renamed from: E */
    public static final Pattern f20689E = Pattern.compile("BYTERANGE=\"(\\d+(?:@\\d+)?)\\b\"");

    /* renamed from: F */
    public static final Pattern f20690F = Pattern.compile("BYTERANGE-START=(\\d+)\\b");

    /* renamed from: G */
    public static final Pattern f20691G = Pattern.compile("BYTERANGE-LENGTH=(\\d+)\\b");

    /* renamed from: H */
    public static final Pattern f20692H = Pattern.compile("METHOD=(NONE|AES-128|SAMPLE-AES|SAMPLE-AES-CENC|SAMPLE-AES-CTR)\\s*(?:,|$)");

    /* renamed from: I */
    public static final Pattern f20693I = Pattern.compile("KEYFORMAT=\"(.+?)\"");

    /* renamed from: J */
    public static final Pattern f20694J = Pattern.compile("KEYFORMATVERSIONS=\"(.+?)\"");

    /* renamed from: K */
    public static final Pattern f20695K = Pattern.compile("URI=\"(.+?)\"");

    /* renamed from: L */
    public static final Pattern f20696L = Pattern.compile("IV=([^,.*]+)");

    /* renamed from: M */
    public static final Pattern f20697M = Pattern.compile("TYPE=(AUDIO|VIDEO|SUBTITLES|CLOSED-CAPTIONS)");

    /* renamed from: N */
    public static final Pattern f20698N = Pattern.compile("TYPE=(PART|MAP)");

    /* renamed from: O */
    public static final Pattern f20699O = Pattern.compile("LANGUAGE=\"(.+?)\"");

    /* renamed from: P */
    public static final Pattern f20700P = Pattern.compile("NAME=\"(.+?)\"");

    /* renamed from: Q */
    public static final Pattern f20701Q = Pattern.compile("GROUP-ID=\"(.+?)\"");

    /* renamed from: R */
    public static final Pattern f20702R = Pattern.compile("CHARACTERISTICS=\"(.+?)\"");

    /* renamed from: S */
    public static final Pattern f20703S = Pattern.compile("INSTREAM-ID=\"((?:CC|SERVICE)\\d+)\"");

    /* renamed from: T */
    public static final Pattern f20704T = m3338b("AUTOSELECT");

    /* renamed from: U */
    public static final Pattern f20705U = m3338b("DEFAULT");

    /* renamed from: V */
    public static final Pattern f20706V = m3338b("FORCED");

    /* renamed from: W */
    public static final Pattern f20707W = m3338b("INDEPENDENT");

    /* renamed from: X */
    public static final Pattern f20708X = m3338b("GAP");

    /* renamed from: Y */
    public static final Pattern f20709Y = Pattern.compile("VALUE=\"(.+?)\"");

    /* renamed from: Z */
    public static final Pattern f20710Z = Pattern.compile("IMPORT=\"(.+?)\"");

    /* renamed from: a0 */
    public static final Pattern f20711a0 = Pattern.compile("\\{\\$([a-zA-Z0-9\\-_]+)\\}");

    /* compiled from: KuaiGouHlsPlaylistParser.java */
    /* renamed from: tencent.tg.b$a */
    /* loaded from: classes.dex */
    public static class C5477a {

        /* renamed from: a */
        public final BufferedReader f20738a;

        /* renamed from: b */
        public final Queue<String> f20739b;

        /* renamed from: c */
        public String f20740c;

        public C5477a(Queue<String> queue, BufferedReader bufferedReader) {
            this.f20739b = queue;
            this.f20738a = bufferedReader;
        }

        /* renamed from: a */
        public boolean m3320a() {
            String trim;
            if (this.f20740c != null) {
                return true;
            }
            if (!this.f20739b.isEmpty()) {
                String poll = this.f20739b.poll();
                Objects.requireNonNull(poll);
                this.f20740c = poll;
                return true;
            }
            do {
                String readLine = this.f20738a.readLine();
                this.f20740c = readLine;
                if (readLine == null) {
                    return false;
                }
                trim = readLine.trim();
                this.f20740c = trim;
            } while (trim.isEmpty());
            return true;
        }

        /* renamed from: b */
        public String m3319b() {
            if (m3320a()) {
                String str = this.f20740c;
                this.f20740c = null;
                return str;
            }
            throw new NoSuchElementException();
        }
    }

    public KuaiGouHlsPlaylistParser() {
        this.f20736a = HlsMasterPlaylist.f8822n;
        this.f20737b = null;
    }

    /* renamed from: b */
    public static Pattern m3338b(String str) {
        StringBuilder X = outline.m3642X(str, "=(", "NO", "|", "YES");
        X.append(")");
        return Pattern.compile(X.toString());
    }

    /* renamed from: c */
    public static DrmInitData m3337c(String str, DrmInitData.C1027b[] bVarArr) {
        DrmInitData.C1027b[] bVarArr2 = new DrmInitData.C1027b[bVarArr.length];
        for (int i = 0; i < bVarArr.length; i++) {
            bVarArr2[i] = bVarArr[i].m9767a(null);
        }
        return new DrmInitData(str, true, bVarArr2);
    }

    /* renamed from: d */
    public static String m3336d(long j, String str, String str2) {
        if (str == null) {
            return null;
        }
        return str2 != null ? str2 : Long.toHexString(j);
    }

    /* renamed from: e */
    public static double m3335e(String str, Pattern pattern) {
        return Double.parseDouble(m3323q(str, pattern, Collections.emptyMap()));
    }

    /* renamed from: f */
    public static DrmInitData.C1027b m3334f(String str, String str2, Map<String, String> map) {
        String o = m3325o(str, f20694J, "1", map);
        if ("urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed".equals(str2)) {
            String q = m3323q(str, f20695K, map);
            return new DrmInitData.C1027b(C.f21915d, null, "video/mp4", Base64.decode(q.substring(q.indexOf(44)), 0));
        } else if ("com.widevine".equals(str2)) {
            return new DrmInitData.C1027b(C.f21915d, null, "hls", C6958m0.m649D(str));
        } else {
            if (!"com.microsoft.playready".equals(str2) || !"1".equals(o)) {
                return null;
            }
            String q2 = m3323q(str, f20695K, map);
            byte[] decode = Base64.decode(q2.substring(q2.indexOf(44)), 0);
            UUID uuid = C.f21916e;
            return new DrmInitData.C1027b(uuid, null, "video/mp4", C5708a.m2934C(uuid, decode));
        }
    }

    /* renamed from: g */
    public static String m3333g(String str) {
        return ("SAMPLE-AES-CENC".equals(str) || "SAMPLE-AES-CTR".equals(str)) ? "cenc" : "cbcs";
    }

    /* renamed from: h */
    public static int m3332h(String str, Pattern pattern) {
        return Integer.parseInt(m3323q(str, pattern, Collections.emptyMap()));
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
    public static tencent.p185f6.HlsMasterPlaylist m3331i(tencent.p629tg.KuaiGouHlsPlaylistParser.C5477a r35, java.lang.String r36) {
        /*
            Method dump skipped, instructions count: 1332
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p629tg.KuaiGouHlsPlaylistParser.m3331i(tencent.tg.b$a, java.lang.String):tencent.f6.f");
    }

    /* renamed from: k */
    public static boolean m3329k(String str, Pattern pattern, boolean z) {
        Matcher matcher = pattern.matcher(str);
        return matcher.find() ? "YES".equals(matcher.group(1)) : z;
    }

    /* renamed from: l */
    public static double m3328l(String str, Pattern pattern, double d) {
        Matcher matcher = pattern.matcher(str);
        if (!matcher.find()) {
            return d;
        }
        String group = matcher.group(1);
        Objects.requireNonNull(group);
        return Double.parseDouble(group);
    }

    /* renamed from: m */
    public static int m3327m(String str, Pattern pattern, int i) {
        Matcher matcher = pattern.matcher(str);
        if (!matcher.find()) {
            return i;
        }
        String group = matcher.group(1);
        Objects.requireNonNull(group);
        return Integer.parseInt(group);
    }

    /* renamed from: n */
    public static long m3326n(String str, Pattern pattern, long j) {
        Matcher matcher = pattern.matcher(str);
        if (!matcher.find()) {
            return j;
        }
        String group = matcher.group(1);
        Objects.requireNonNull(group);
        return Long.parseLong(group);
    }

    /* renamed from: o */
    public static String m3325o(String str, Pattern pattern, String str2, Map<String, String> map) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            str2 = matcher.group(1);
            Objects.requireNonNull(str2);
        }
        return (map.isEmpty() || str2 == null) ? str2 : m3322r(str2, map);
    }

    /* renamed from: p */
    public static String m3324p(String str, Pattern pattern, Map<String, String> map) {
        return m3325o(str, pattern, null, map);
    }

    /* renamed from: q */
    public static String m3323q(String str, Pattern pattern, Map<String, String> map) {
        String o = m3325o(str, pattern, null, map);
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
    public static String m3322r(String str, Map<String, String> map) {
        Matcher matcher = f20711a0.matcher(str);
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
    public static int m3321s(BufferedReader bufferedReader, boolean z, int i) {
        while (i != -1 && Character.isWhitespace(i) && (z || !C6958m0.m644I(i))) {
            i = bufferedReader.read();
        }
        return i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00e9, code lost:
        r1 = r15.readLine();
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00ed, code lost:
        if (r1 == null) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00ef, code lost:
        r1 = r1.trim();
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00f7, code lost:
        if (r1.isEmpty() == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0100, code lost:
        if (r1.startsWith("#EXT-X-STREAM-INF") == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0102, code lost:
        r0.add(r1);
        r14 = m3331i(new tencent.p629tg.KuaiGouHlsPlaylistParser.C5477a(r0, r15), r14.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x011e, code lost:
        if (r1.startsWith("#EXT-X-TARGETDURATION") != false) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0126, code lost:
        if (r1.startsWith("#EXT-X-MEDIA-SEQUENCE") != false) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x012e, code lost:
        if (r1.startsWith("#EXTINF") != false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0136, code lost:
        if (r1.startsWith("#EXT-X-KEY") != false) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x013e, code lost:
        if (r1.startsWith("#EXT-X-BYTERANGE") != false) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0146, code lost:
        if (r1.equals("#EXT-X-DISCONTINUITY") != false) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x014e, code lost:
        if (r1.equals("#EXT-X-DISCONTINUITY-SEQUENCE") != false) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0156, code lost:
        if (r1.equals("#EXT-X-ENDLIST") == false) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0159, code lost:
        r0.add(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x015d, code lost:
        r0.add(r1);
        r14 = m3330j(r13.f20736a, r13.f20737b, new tencent.p629tg.KuaiGouHlsPlaylistParser.C5477a(r0, r15), r14.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0173, code lost:
        r14 = tencent.p774y6.C6958m0.f26345a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0175, code lost:
        r15.close();
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00b2 A[Catch: all -> 0x0188, TryCatch #2 {all -> 0x0188, blocks: (B:23:0x00aa, B:25:0x00b2, B:27:0x00ba, B:30:0x00c3, B:31:0x00c7, B:33:0x00cf, B:36:0x00d8, B:37:0x00df, B:39:0x00e9, B:41:0x00ef, B:44:0x00fa, B:46:0x0102, B:49:0x0118, B:51:0x0120, B:53:0x0128, B:55:0x0130, B:57:0x0138, B:59:0x0140, B:61:0x0148, B:63:0x0150, B:66:0x0159, B:67:0x015d, B:73:0x0180, B:74:0x0187), top: B:87:0x00aa }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00cf A[Catch: all -> 0x0188, TryCatch #2 {all -> 0x0188, blocks: (B:23:0x00aa, B:25:0x00b2, B:27:0x00ba, B:30:0x00c3, B:31:0x00c7, B:33:0x00cf, B:36:0x00d8, B:37:0x00df, B:39:0x00e9, B:41:0x00ef, B:44:0x00fa, B:46:0x0102, B:49:0x0118, B:51:0x0120, B:53:0x0128, B:55:0x0130, B:57:0x0138, B:59:0x0140, B:61:0x0148, B:63:0x0150, B:66:0x0159, B:67:0x015d, B:73:0x0180, B:74:0x0187), top: B:87:0x00aa }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00df A[SYNTHETIC] */
    @Override // tencent.p712w6.ParsingLoadable.AbstractC6151a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public tencent.p185f6.HlsPlaylist mo752a(android.net.Uri r14, java.io.InputStream r15) {
        /*
            Method dump skipped, instructions count: 416
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p629tg.KuaiGouHlsPlaylistParser.mo752a(android.net.Uri, java.io.InputStream):java.lang.Object");
    }

    /* renamed from: j */
    public final HlsMediaPlaylist m3330j(HlsMasterPlaylist fVar, HlsMediaPlaylist gVar, C5477a aVar, String str) {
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
        while (aVar.m3320a()) {
            String b = aVar.m3319b();
            if (b.startsWith("#EXT")) {
                arrayList10.add(b);
            }
            if (b.startsWith("#EXT-X-PLAYLIST-TYPE")) {
                String q = m3323q(b, f20726q, hashMap7);
                if ("VOD".equals(q)) {
                    i = 1;
                } else if ("EVENT".equals(q)) {
                    i = 2;
                }
            } else if (b.equals("#EXT-X-I-FRAMES-ONLY")) {
                z6 = true;
            } else if (b.startsWith("#EXT-X-START")) {
                arrayList10 = arrayList10;
                j13 = (long) (m3335e(b, f20687C) * 1000000.0d);
            } else {
                ArrayList arrayList11 = arrayList10;
                if (b.startsWith("#EXT-X-SERVER-CONTROL")) {
                    arrayList2 = arrayList11;
                    hashMap = hashMap9;
                    double l = m3328l(b, f20727r, -9.223372036854776E18d);
                    long j17 = l == -9.223372036854776E18d ? -9223372036854775807L : (long) (l * 1000000.0d);
                    boolean k = m3329k(b, f20728s, false);
                    double l2 = m3328l(b, f20730u, -9.223372036854776E18d);
                    long j18 = l2 == -9.223372036854776E18d ? -9223372036854775807L : (long) (l2 * 1000000.0d);
                    double l3 = m3328l(b, f20731v, -9.223372036854776E18d);
                    fVar4 = new HlsMediaPlaylist.C1854f(j17, k, j18, l3 == -9.223372036854776E18d ? -9223372036854775807L : (long) (l3 * 1000000.0d), m3329k(b, f20732w, false));
                } else {
                    arrayList2 = arrayList11;
                    hashMap = hashMap9;
                    if (b.startsWith("#EXT-X-PART-INF")) {
                        j15 = (long) (m3335e(b, f20724o) * 1000000.0d);
                    } else if (b.startsWith("#EXT-X-MAP")) {
                        String q2 = m3323q(b, f20695K, hashMap7);
                        String p = m3324p(b, f20689E, hashMap7);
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
                        j14 = m3332h(b, f20722m) * 1000000;
                    } else if (b.startsWith("#EXT-X-MEDIA-SEQUENCE")) {
                        j6 = Long.parseLong(m3323q(b, f20733x, Collections.emptyMap()));
                        j9 = j6;
                    } else if (b.startsWith("#EXT-X-VERSION")) {
                        i3 = m3332h(b, f20725p);
                    } else {
                        if (b.startsWith("#EXT-X-DEFINE")) {
                            String p2 = m3324p(b, f20710Z, hashMap7);
                            if (p2 != null) {
                                String str9 = fVar2.f8831l.get(p2);
                                if (str9 != null) {
                                    hashMap7.put(p2, str9);
                                }
                            } else {
                                hashMap7.put(m3323q(b, f20700P, hashMap7), m3323q(b, f20709Y, hashMap7));
                            }
                            hashMap2 = hashMap8;
                            arrayList3 = arrayList9;
                            str2 = str8;
                            hashMap3 = hashMap;
                            arrayList4 = arrayList8;
                        } else if (b.startsWith("#EXTINF")) {
                            j11 = (long) (m3335e(b, f20734y) * 1000000.0d);
                            str5 = m3325o(b, f20735z, str4, hashMap7);
                        } else if (b.startsWith("#EXT-X-SKIP")) {
                            int h = m3332h(b, f20729t);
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
                                String q3 = m3323q(b, f20692H, hashMap7);
                                String o = m3325o(b, f20693I, "identity", hashMap7);
                                if ("NONE".equals(q3)) {
                                    treeMap2.clear();
                                    str6 = null;
                                    str7 = null;
                                    uVar3 = null;
                                } else {
                                    String p3 = m3324p(b, f20696L, hashMap7);
                                    if ("identity".equals(o)) {
                                        if ("AES-128".equals(q3)) {
                                            str6 = m3323q(b, f20695K, hashMap7);
                                            str7 = p3;
                                        }
                                        str7 = p3;
                                        str6 = null;
                                    } else {
                                        String str12 = str8;
                                        str8 = str12 == null ? m3333g(q3) : str12;
                                        DrmInitData.C1027b f = m3334f(b, o, hashMap7);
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
                                    String q4 = m3323q(b, f20688D, hashMap7);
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
                                    long n = m3326n(b, f20685A, (j6 + arrayList8.size()) - (arrayList3.isEmpty() ? 1L : 0L));
                                    int m = m3327m(b, f20686B, j15 != -9223372036854775807L ? (arrayList3.isEmpty() ? ((HlsMediaPlaylist.C1852d) AnimatorSetCompat.m2361T(arrayList4)).f8866m : arrayList3).size() - 1 : -1);
                                    Uri parse = Uri.parse(C5817h0.m2465d0(str, m3323q(b, f20695K, hashMap7)));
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
                                        if (bVar == null && "PART".equals(m3323q(b, f20698N, hashMap7))) {
                                            String q5 = m3323q(b, f20695K, hashMap7);
                                            long n2 = m3326n(b, f20690F, -1L);
                                            long n3 = m3326n(b, f20691G, -1L);
                                            j2 = j9;
                                            String d = m3336d(j2, str6, str7);
                                            if (uVar3 == null && !treeMap2.isEmpty()) {
                                                DrmInitData.C1027b[] bVarArr = (DrmInitData.C1027b[]) treeMap2.values().toArray(new DrmInitData.C1027b[0]);
                                                DrmInitData uVar5 = new DrmInitData(str2, true, bVarArr);
                                                if (uVar2 == null) {
                                                    uVar2 = m3337c(str2, bVarArr);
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
                                            String d2 = m3336d(j, str6, str7);
                                            String q6 = m3323q(b, f20695K, hashMap7);
                                            long e = (long) (m3335e(b, f20723n) * 1000000.0d);
                                            hashMap4 = hashMap6;
                                            str3 = str4;
                                            boolean k2 = m3329k(b, f20707W, false) | (z2 && arrayList3.isEmpty());
                                            boolean k3 = m3329k(b, f20708X, false);
                                            String p4 = m3324p(b, f20689E, hashMap7);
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
                                                    uVar2 = m3337c(str2, bVarArr2);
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
                                                String d3 = m3336d(j, str6, str7);
                                                j9 = j + 1;
                                                String r = m3322r(b, hashMap7);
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
                                                        uVar2 = m3337c(str2, bVarArr3);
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

    public KuaiGouHlsPlaylistParser(HlsMasterPlaylist fVar, HlsMediaPlaylist gVar) {
        this.f20736a = fVar;
        this.f20737b = gVar;
    }
}
