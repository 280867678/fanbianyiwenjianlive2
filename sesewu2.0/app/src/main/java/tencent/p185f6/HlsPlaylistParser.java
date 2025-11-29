package tencent.p185f6;

import android.net.Uri;
import android.util.Base64;
import java.io.BufferedReader;
import java.io.IOException;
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
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import tencent.p056b5.DrmInitData;
import tencent.p185f6.HlsMediaPlaylist;
import tencent.p583s1.outline;
import tencent.p676v1.C5708a;
import tencent.p679v4.C;
import tencent.p679v4.ParserException;
import tencent.p681v6.C5817h0;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p712w6.ParsingLoadable;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.f6.i */
/* loaded from: classes.dex */
public final class HlsPlaylistParser implements ParsingLoadable.AbstractC6151a<HlsPlaylist> {

    /* renamed from: a */
    public final HlsMasterPlaylist f8938a;

    /* renamed from: b */
    public final HlsMediaPlaylist f8939b;

    /* renamed from: c */
    public static final Pattern f8914c = Pattern.compile("AVERAGE-BANDWIDTH=(\\d+)\\b");

    /* renamed from: d */
    public static final Pattern f8915d = Pattern.compile("VIDEO=\"(.+?)\"");

    /* renamed from: e */
    public static final Pattern f8916e = Pattern.compile("AUDIO=\"(.+?)\"");

    /* renamed from: f */
    public static final Pattern f8917f = Pattern.compile("SUBTITLES=\"(.+?)\"");

    /* renamed from: g */
    public static final Pattern f8918g = Pattern.compile("CLOSED-CAPTIONS=\"(.+?)\"");

    /* renamed from: h */
    public static final Pattern f8919h = Pattern.compile("[^-]BANDWIDTH=(\\d+)\\b");

    /* renamed from: i */
    public static final Pattern f8920i = Pattern.compile("CHANNELS=\"(.+?)\"");

    /* renamed from: j */
    public static final Pattern f8921j = Pattern.compile("CODECS=\"(.+?)\"");

    /* renamed from: k */
    public static final Pattern f8922k = Pattern.compile("RESOLUTION=(\\d+x\\d+)");

    /* renamed from: l */
    public static final Pattern f8923l = Pattern.compile("FRAME-RATE=([\\d\\.]+)\\b");

    /* renamed from: m */
    public static final Pattern f8924m = Pattern.compile("#EXT-X-TARGETDURATION:(\\d+)\\b");

    /* renamed from: n */
    public static final Pattern f8925n = Pattern.compile("DURATION=([\\d\\.]+)\\b");

    /* renamed from: o */
    public static final Pattern f8926o = Pattern.compile("PART-TARGET=([\\d\\.]+)\\b");

    /* renamed from: p */
    public static final Pattern f8927p = Pattern.compile("#EXT-X-VERSION:(\\d+)\\b");

    /* renamed from: q */
    public static final Pattern f8928q = Pattern.compile("#EXT-X-PLAYLIST-TYPE:(.+)\\b");

    /* renamed from: r */
    public static final Pattern f8929r = Pattern.compile("CAN-SKIP-UNTIL=([\\d\\.]+)\\b");

    /* renamed from: s */
    public static final Pattern f8930s = m8705b("CAN-SKIP-DATERANGES");

    /* renamed from: t */
    public static final Pattern f8931t = Pattern.compile("SKIPPED-SEGMENTS=(\\d+)\\b");

    /* renamed from: u */
    public static final Pattern f8932u = Pattern.compile("[:|,]HOLD-BACK=([\\d\\.]+)\\b");

    /* renamed from: v */
    public static final Pattern f8933v = Pattern.compile("PART-HOLD-BACK=([\\d\\.]+)\\b");

    /* renamed from: w */
    public static final Pattern f8934w = m8705b("CAN-BLOCK-RELOAD");

    /* renamed from: x */
    public static final Pattern f8935x = Pattern.compile("#EXT-X-MEDIA-SEQUENCE:(\\d+)\\b");

    /* renamed from: y */
    public static final Pattern f8936y = Pattern.compile("#EXTINF:([\\d\\.]+)\\b");

    /* renamed from: z */
    public static final Pattern f8937z = Pattern.compile("#EXTINF:[\\d\\.]+\\b,(.+)");

    /* renamed from: A */
    public static final Pattern f8886A = Pattern.compile("LAST-MSN=(\\d+)\\b");

    /* renamed from: B */
    public static final Pattern f8887B = Pattern.compile("LAST-PART=(\\d+)\\b");

    /* renamed from: C */
    public static final Pattern f8888C = Pattern.compile("TIME-OFFSET=(-?[\\d\\.]+)\\b");

    /* renamed from: D */
    public static final Pattern f8889D = Pattern.compile("#EXT-X-BYTERANGE:(\\d+(?:@\\d+)?)\\b");

    /* renamed from: E */
    public static final Pattern f8890E = Pattern.compile("BYTERANGE=\"(\\d+(?:@\\d+)?)\\b\"");

    /* renamed from: F */
    public static final Pattern f8891F = Pattern.compile("BYTERANGE-START=(\\d+)\\b");

    /* renamed from: G */
    public static final Pattern f8892G = Pattern.compile("BYTERANGE-LENGTH=(\\d+)\\b");

    /* renamed from: H */
    public static final Pattern f8893H = Pattern.compile("METHOD=(NONE|AES-128|SAMPLE-AES|SAMPLE-AES-CENC|SAMPLE-AES-CTR)\\s*(?:,|$)");

    /* renamed from: I */
    public static final Pattern f8894I = Pattern.compile("KEYFORMAT=\"(.+?)\"");

    /* renamed from: J */
    public static final Pattern f8895J = Pattern.compile("KEYFORMATVERSIONS=\"(.+?)\"");

    /* renamed from: K */
    public static final Pattern f8896K = Pattern.compile("URI=\"(.+?)\"");

    /* renamed from: L */
    public static final Pattern f8897L = Pattern.compile("IV=([^,.*]+)");

    /* renamed from: M */
    public static final Pattern f8898M = Pattern.compile("TYPE=(AUDIO|VIDEO|SUBTITLES|CLOSED-CAPTIONS)");

    /* renamed from: N */
    public static final Pattern f8899N = Pattern.compile("TYPE=(PART|MAP)");

    /* renamed from: O */
    public static final Pattern f8900O = Pattern.compile("LANGUAGE=\"(.+?)\"");

    /* renamed from: P */
    public static final Pattern f8901P = Pattern.compile("NAME=\"(.+?)\"");

    /* renamed from: Q */
    public static final Pattern f8902Q = Pattern.compile("GROUP-ID=\"(.+?)\"");

    /* renamed from: R */
    public static final Pattern f8903R = Pattern.compile("CHARACTERISTICS=\"(.+?)\"");

    /* renamed from: S */
    public static final Pattern f8904S = Pattern.compile("INSTREAM-ID=\"((?:CC|SERVICE)\\d+)\"");

    /* renamed from: T */
    public static final Pattern f8905T = m8705b("AUTOSELECT");

    /* renamed from: U */
    public static final Pattern f8906U = m8705b("DEFAULT");

    /* renamed from: V */
    public static final Pattern f8907V = m8705b("FORCED");

    /* renamed from: W */
    public static final Pattern f8908W = m8705b("INDEPENDENT");

    /* renamed from: X */
    public static final Pattern f8909X = m8705b("GAP");

    /* renamed from: Y */
    public static final Pattern f8910Y = m8705b("PRECISE");

    /* renamed from: Z */
    public static final Pattern f8911Z = Pattern.compile("VALUE=\"(.+?)\"");

    /* renamed from: a0 */
    public static final Pattern f8912a0 = Pattern.compile("IMPORT=\"(.+?)\"");

    /* renamed from: b0 */
    public static final Pattern f8913b0 = Pattern.compile("\\{\\$([a-zA-Z0-9\\-_]+)\\}");

    /* compiled from: HlsPlaylistParser.java */
    /* renamed from: tencent.f6.i$a */
    /* loaded from: classes.dex */
    public static final class C1855a extends IOException {
    }

    /* compiled from: HlsPlaylistParser.java */
    /* renamed from: tencent.f6.i$b */
    /* loaded from: classes.dex */
    public static class C1856b {

        /* renamed from: a */
        public final BufferedReader f8940a;

        /* renamed from: b */
        public final Queue<String> f8941b;

        /* renamed from: c */
        public String f8942c;

        public C1856b(Queue<String> queue, BufferedReader bufferedReader) {
            this.f8941b = queue;
            this.f8940a = bufferedReader;
        }

        @EnsuresNonNullIf(expression = {"next"}, result = true)
        /* renamed from: a */
        public boolean m8687a() {
            String trim;
            if (this.f8942c != null) {
                return true;
            }
            if (!this.f8941b.isEmpty()) {
                String poll = this.f8941b.poll();
                Objects.requireNonNull(poll);
                this.f8942c = poll;
                return true;
            }
            do {
                String readLine = this.f8940a.readLine();
                this.f8942c = readLine;
                if (readLine == null) {
                    return false;
                }
                trim = readLine.trim();
                this.f8942c = trim;
            } while (trim.isEmpty());
            return true;
        }

        /* renamed from: b */
        public String m8686b() {
            if (m8687a()) {
                String str = this.f8942c;
                this.f8942c = null;
                return str;
            }
            throw new NoSuchElementException();
        }
    }

    public HlsPlaylistParser() {
        this.f8938a = HlsMasterPlaylist.f8822n;
        this.f8939b = null;
    }

    /* renamed from: b */
    public static Pattern m8705b(String str) {
        StringBuilder R = outline.m3648R(str.length() + 9, str, "=(", "NO", "|");
        R.append("YES");
        R.append(")");
        return Pattern.compile(R.toString());
    }

    /* renamed from: c */
    public static DrmInitData m8704c(String str, DrmInitData.C1027b[] bVarArr) {
        DrmInitData.C1027b[] bVarArr2 = new DrmInitData.C1027b[bVarArr.length];
        for (int i = 0; i < bVarArr.length; i++) {
            bVarArr2[i] = bVarArr[i].m9767a(null);
        }
        return new DrmInitData(str, true, bVarArr2);
    }

    /* renamed from: d */
    public static String m8703d(long j, String str, String str2) {
        if (str == null) {
            return null;
        }
        return str2 != null ? str2 : Long.toHexString(j);
    }

    /* renamed from: e */
    public static double m8702e(String str, Pattern pattern) {
        return Double.parseDouble(m8690q(str, pattern, Collections.emptyMap()));
    }

    /* renamed from: f */
    public static DrmInitData.C1027b m8701f(String str, String str2, Map<String, String> map) {
        String o = m8692o(str, f8895J, "1", map);
        if ("urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed".equals(str2)) {
            String q = m8690q(str, f8896K, map);
            return new DrmInitData.C1027b(C.f21915d, null, "video/mp4", Base64.decode(q.substring(q.indexOf(44)), 0));
        } else if ("com.widevine".equals(str2)) {
            return new DrmInitData.C1027b(C.f21915d, null, "hls", C6958m0.m649D(str));
        } else {
            if (!"com.microsoft.playready".equals(str2) || !"1".equals(o)) {
                return null;
            }
            String q2 = m8690q(str, f8896K, map);
            byte[] decode = Base64.decode(q2.substring(q2.indexOf(44)), 0);
            UUID uuid = C.f21916e;
            return new DrmInitData.C1027b(uuid, null, "video/mp4", C5708a.m2934C(uuid, decode));
        }
    }

    /* renamed from: g */
    public static String m8700g(String str) {
        return ("SAMPLE-AES-CENC".equals(str) || "SAMPLE-AES-CTR".equals(str)) ? "cenc" : "cbcs";
    }

    /* renamed from: h */
    public static int m8699h(String str, Pattern pattern) {
        return Integer.parseInt(m8690q(str, pattern, Collections.emptyMap()));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0137, code lost:
        if (r6 > 0) goto L38;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v36 */
    /* JADX WARN: Type inference failed for: r12v37 */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static tencent.p185f6.HlsMasterPlaylist m8698i(tencent.p185f6.HlsPlaylistParser.C1856b r35, java.lang.String r36) {
        /*
            Method dump skipped, instructions count: 1348
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p185f6.HlsPlaylistParser.m8698i(tencent.f6.i$b, java.lang.String):tencent.f6.f");
    }

    /* renamed from: j */
    public static HlsMediaPlaylist m8697j(HlsMasterPlaylist fVar, HlsMediaPlaylist gVar, C1856b bVar, String str) {
        boolean z;
        HlsMediaPlaylist.C1850b bVar2;
        ArrayList arrayList;
        String str2;
        HashMap hashMap;
        boolean z2;
        int i;
        String str3;
        HashMap hashMap2;
        String str4;
        HlsMasterPlaylist fVar2;
        String str5;
        HashMap hashMap3;
        ArrayList arrayList2;
        long j;
        long j2;
        DrmInitData uVar;
        long j3;
        boolean z3 = fVar.f8885c;
        HashMap hashMap4 = new HashMap();
        HashMap hashMap5 = new HashMap();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        HashMap hashMap6 = new HashMap();
        ArrayList arrayList5 = new ArrayList();
        HlsMediaPlaylist.C1854f fVar3 = new HlsMediaPlaylist.C1854f(-9223372036854775807L, false, -9223372036854775807L, -9223372036854775807L, false);
        TreeMap treeMap = new TreeMap();
        String str6 = "";
        HlsMediaPlaylist gVar2 = gVar;
        HlsMasterPlaylist fVar4 = fVar;
        boolean z4 = z3;
        ArrayList arrayList6 = arrayList4;
        HlsMediaPlaylist.C1854f fVar5 = fVar3;
        String str7 = str6;
        long j4 = 0;
        long j5 = 0;
        long j6 = 0;
        long j7 = 0;
        long j8 = 0;
        long j9 = 0;
        long j10 = 0;
        long j11 = 0;
        boolean z5 = false;
        HlsMediaPlaylist.C1850b bVar3 = null;
        int i2 = 0;
        long j12 = -9223372036854775807L;
        boolean z6 = false;
        int i3 = 0;
        int i4 = 1;
        long j13 = -9223372036854775807L;
        long j14 = -9223372036854775807L;
        boolean z7 = false;
        DrmInitData uVar2 = null;
        DrmInitData uVar3 = null;
        boolean z8 = false;
        String str8 = null;
        String str9 = null;
        long j15 = -1;
        String str10 = null;
        int i5 = 0;
        boolean z9 = false;
        HlsMediaPlaylist.C1852d dVar = null;
        while (bVar.m8687a()) {
            String b = bVar.m8686b();
            if (b.startsWith("#EXT")) {
                arrayList5.add(b);
            }
            if (b.startsWith("#EXT-X-PLAYLIST-TYPE")) {
                String q = m8690q(b, f8928q, hashMap4);
                if ("VOD".equals(q)) {
                    i2 = 1;
                } else if ("EVENT".equals(q)) {
                    i2 = 2;
                }
            } else if (b.equals("#EXT-X-I-FRAMES-ONLY")) {
                z9 = true;
            } else if (b.startsWith("#EXT-X-START")) {
                j12 = (long) (m8702e(b, f8888C) * 1000000.0d);
                z5 = m8696k(b, f8910Y, false);
            } else {
                if (b.startsWith("#EXT-X-SERVER-CONTROL")) {
                    z = z5;
                    double l = m8695l(b, f8929r, -9.223372036854776E18d);
                    long j16 = l == -9.223372036854776E18d ? -9223372036854775807L : (long) (l * 1000000.0d);
                    boolean k = m8696k(b, f8930s, false);
                    double l2 = m8695l(b, f8932u, -9.223372036854776E18d);
                    long j17 = l2 == -9.223372036854776E18d ? -9223372036854775807L : (long) (l2 * 1000000.0d);
                    double l3 = m8695l(b, f8933v, -9.223372036854776E18d);
                    fVar5 = new HlsMediaPlaylist.C1854f(j16, k, j17, l3 == -9.223372036854776E18d ? -9223372036854775807L : (long) (l3 * 1000000.0d), m8696k(b, f8934w, false));
                } else {
                    z = z5;
                    if (b.startsWith("#EXT-X-PART-INF")) {
                        j14 = (long) (m8702e(b, f8926o) * 1000000.0d);
                    } else if (b.startsWith("#EXT-X-MAP")) {
                        String q2 = m8690q(b, f8896K, hashMap4);
                        String p = m8691p(b, f8890E, hashMap4);
                        if (p != null) {
                            int i6 = C6958m0.f26345a;
                            String[] split = p.split("@", -1);
                            j15 = Long.parseLong(split[0]);
                            if (split.length > 1) {
                                j6 = Long.parseLong(split[1]);
                            }
                        }
                        int i7 = (j15 > (-1L) ? 1 : (j15 == (-1L) ? 0 : -1));
                        if (i7 == 0) {
                            j6 = 0;
                        }
                        String str11 = str8;
                        String str12 = str9;
                        if (str11 == null || str12 != null) {
                            dVar = new HlsMediaPlaylist.C1852d(q2, j6, j15, str11, str12);
                            if (i7 != 0) {
                                j6 += j15;
                            }
                            str8 = str11;
                            str9 = str12;
                            z5 = z;
                            j15 = -1;
                        } else {
                            throw new ParserException("The encryption IV attribute must be present when an initialization segment is encrypted with METHOD=AES-128.");
                        }
                    } else {
                        str5 = str8;
                        str3 = str9;
                        if (b.startsWith("#EXT-X-TARGETDURATION")) {
                            z2 = z;
                            j13 = 1000000 * m8699h(b, f8924m);
                        } else {
                            z2 = z;
                            if (b.startsWith("#EXT-X-MEDIA-SEQUENCE")) {
                                j5 = Long.parseLong(m8690q(b, f8935x, Collections.emptyMap()));
                                bVar2 = bVar3;
                                i = i2;
                                hashMap = hashMap6;
                                j9 = j5;
                                fVar2 = fVar4;
                                str2 = str6;
                                arrayList = arrayList5;
                                hashMap2 = hashMap5;
                                str4 = str10;
                                i2 = i;
                                hashMap6 = hashMap;
                                str6 = str2;
                                bVar3 = bVar2;
                                fVar4 = fVar2;
                                str9 = str3;
                                z5 = z2;
                                str8 = str5;
                                arrayList5 = arrayList;
                                str10 = str4;
                                hashMap5 = hashMap2;
                            } else if (b.startsWith("#EXT-X-VERSION")) {
                                i4 = m8699h(b, f8927p);
                            } else {
                                if (b.startsWith("#EXT-X-DEFINE")) {
                                    String p2 = m8691p(b, f8912a0, hashMap4);
                                    if (p2 != null) {
                                        String str13 = fVar4.f8831l.get(p2);
                                        if (str13 != null) {
                                            hashMap4.put(p2, str13);
                                        }
                                    } else {
                                        hashMap4.put(m8690q(b, f8901P, hashMap4), m8690q(b, f8911Z, hashMap4));
                                    }
                                    hashMap3 = hashMap5;
                                    bVar2 = bVar3;
                                    i = i2;
                                    arrayList2 = arrayList5;
                                    str2 = str6;
                                    str4 = str10;
                                } else {
                                    if (b.startsWith("#EXTINF")) {
                                        j10 = (long) (m8702e(b, f8936y) * 1000000.0d);
                                        str7 = m8692o(b, f8937z, str6, hashMap4);
                                        bVar2 = bVar3;
                                        str2 = str6;
                                        hashMap = hashMap6;
                                        i = i2;
                                        arrayList = arrayList5;
                                        hashMap2 = hashMap5;
                                        str4 = str10;
                                    } else if (b.startsWith("#EXT-X-SKIP")) {
                                        int h = m8699h(b, f8931t);
                                        HlsMediaPlaylist gVar3 = gVar2;
                                        C5817h0.m2426r(gVar3 != null && arrayList3.isEmpty());
                                        int i8 = C6958m0.f26345a;
                                        int i9 = (int) (j5 - gVar3.f8849k);
                                        int i10 = h + i9;
                                        if (i9 < 0 || i10 > gVar3.f8856r.size()) {
                                            throw new C1855a();
                                        }
                                        arrayList = arrayList5;
                                        str2 = str6;
                                        String str14 = str3;
                                        long j18 = j8;
                                        while (i9 < i10) {
                                            HlsMediaPlaylist.C1852d dVar2 = gVar3.f8856r.get(i9);
                                            hashMap5 = hashMap5;
                                            bVar3 = bVar3;
                                            if (j5 != gVar3.f8849k) {
                                                dVar2 = dVar2.m8706a(j18, (gVar3.f8848j - i3) + dVar2.f8870d);
                                            }
                                            arrayList3.add(dVar2);
                                            j18 += dVar2.f8869c;
                                            long j19 = dVar2.f8876j;
                                            if (j19 != -1) {
                                                j6 = dVar2.f8875i + j19;
                                            }
                                            int i11 = dVar2.f8870d;
                                            HlsMediaPlaylist.C1852d dVar3 = dVar2.f8868b;
                                            DrmInitData uVar4 = dVar2.f8872f;
                                            String str15 = dVar2.f8873g;
                                            i10 = i10;
                                            String str16 = dVar2.f8874h;
                                            if (str16 == null || !str16.equals(Long.toHexString(j9))) {
                                                str14 = dVar2.f8874h;
                                            }
                                            j9++;
                                            i9++;
                                            dVar = dVar3;
                                            j7 = j18;
                                            str5 = str15;
                                            i5 = i11;
                                            uVar3 = uVar4;
                                            gVar3 = gVar;
                                        }
                                        bVar2 = bVar3;
                                        fVar2 = fVar;
                                        gVar2 = gVar;
                                        i = i2;
                                        j8 = j18;
                                        str3 = str14;
                                        hashMap2 = hashMap5;
                                        hashMap = hashMap6;
                                        str4 = str10;
                                        i2 = i;
                                        hashMap6 = hashMap;
                                        str6 = str2;
                                        bVar3 = bVar2;
                                        fVar4 = fVar2;
                                        str9 = str3;
                                        z5 = z2;
                                        str8 = str5;
                                        arrayList5 = arrayList;
                                        str10 = str4;
                                        hashMap5 = hashMap2;
                                    } else {
                                        hashMap3 = hashMap5;
                                        bVar2 = bVar3;
                                        arrayList2 = arrayList5;
                                        str2 = str6;
                                        if (b.startsWith("#EXT-X-KEY")) {
                                            String q3 = m8690q(b, f8893H, hashMap4);
                                            String o = m8692o(b, f8894I, "identity", hashMap4);
                                            if ("NONE".equals(q3)) {
                                                treeMap.clear();
                                                str5 = null;
                                                uVar3 = null;
                                                str9 = null;
                                            } else {
                                                String p3 = m8691p(b, f8897L, hashMap4);
                                                if (!"identity".equals(o)) {
                                                    String str17 = str10;
                                                    str10 = str17 == null ? m8700g(q3) : str17;
                                                    DrmInitData.C1027b f = m8701f(b, o, hashMap4);
                                                    if (f != null) {
                                                        treeMap.put(o, f);
                                                        uVar3 = null;
                                                    }
                                                } else if ("AES-128".equals(q3)) {
                                                    str5 = m8690q(b, f8896K, hashMap4);
                                                    str9 = p3;
                                                }
                                                str9 = p3;
                                                str5 = null;
                                            }
                                        } else {
                                            str4 = str10;
                                            if (b.startsWith("#EXT-X-BYTERANGE")) {
                                                String q4 = m8690q(b, f8889D, hashMap4);
                                                int i12 = C6958m0.f26345a;
                                                String[] split2 = q4.split("@", -1);
                                                j15 = Long.parseLong(split2[0]);
                                                if (split2.length > 1) {
                                                    j6 = Long.parseLong(split2[1]);
                                                }
                                            } else {
                                                if (b.startsWith("#EXT-X-DISCONTINUITY-SEQUENCE")) {
                                                    i3 = Integer.parseInt(b.substring(b.indexOf(58) + 1));
                                                    str10 = str4;
                                                    str9 = str3;
                                                    arrayList5 = arrayList2;
                                                    z5 = z2;
                                                    str6 = str2;
                                                    hashMap5 = hashMap3;
                                                    bVar3 = bVar2;
                                                    z6 = true;
                                                } else if (b.equals("#EXT-X-DISCONTINUITY")) {
                                                    i5++;
                                                } else if (b.startsWith("#EXT-X-PROGRAM-DATE-TIME")) {
                                                    if (j4 == 0) {
                                                        j4 = C.m2788b(C6958m0.m640M(b.substring(b.indexOf(58) + 1))) - j8;
                                                    } else {
                                                        i = i2;
                                                    }
                                                } else if (b.equals("#EXT-X-GAP")) {
                                                    str10 = str4;
                                                    str9 = str3;
                                                    arrayList5 = arrayList2;
                                                    z5 = z2;
                                                    str6 = str2;
                                                    hashMap5 = hashMap3;
                                                    bVar3 = bVar2;
                                                    z8 = true;
                                                } else if (b.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                                                    str10 = str4;
                                                    str9 = str3;
                                                    arrayList5 = arrayList2;
                                                    z5 = z2;
                                                    str6 = str2;
                                                    hashMap5 = hashMap3;
                                                    bVar3 = bVar2;
                                                    z4 = true;
                                                } else if (b.equals("#EXT-X-ENDLIST")) {
                                                    str10 = str4;
                                                    str9 = str3;
                                                    arrayList5 = arrayList2;
                                                    z5 = z2;
                                                    str6 = str2;
                                                    hashMap5 = hashMap3;
                                                    bVar3 = bVar2;
                                                    z7 = true;
                                                } else if (b.startsWith("#EXT-X-RENDITION-REPORT")) {
                                                    i = i2;
                                                    long n = m8693n(b, f8886A, (j5 + arrayList3.size()) - (arrayList6.isEmpty() ? 1L : 0L));
                                                    int m = m8694m(b, f8887B, j14 != -9223372036854775807L ? (arrayList6.isEmpty() ? ((HlsMediaPlaylist.C1852d) AnimatorSetCompat.m2361T(arrayList3)).f8866m : arrayList6).size() - 1 : -1);
                                                    Uri parse = Uri.parse(C5817h0.m2465d0(str, m8690q(b, f8896K, hashMap4)));
                                                    hashMap6.put(parse, new HlsMediaPlaylist.C1851c(parse, n, m));
                                                } else {
                                                    i = i2;
                                                    if (!b.startsWith("#EXT-X-PRELOAD-HINT")) {
                                                        j = j9;
                                                        if (b.startsWith("#EXT-X-PART")) {
                                                            String d = m8703d(j, str5, str3);
                                                            String q5 = m8690q(b, f8896K, hashMap4);
                                                            long e = (long) (m8702e(b, f8925n) * 1000000.0d);
                                                            hashMap = hashMap6;
                                                            arrayList = arrayList2;
                                                            boolean k2 = m8696k(b, f8908W, false) | (z4 && arrayList6.isEmpty());
                                                            boolean k3 = m8696k(b, f8909X, false);
                                                            String p4 = m8691p(b, f8890E, hashMap4);
                                                            if (p4 != null) {
                                                                int i13 = C6958m0.f26345a;
                                                                String[] split3 = p4.split("@", -1);
                                                                j3 = Long.parseLong(split3[0]);
                                                                if (split3.length > 1) {
                                                                    j11 = Long.parseLong(split3[1]);
                                                                }
                                                            } else {
                                                                j3 = -1;
                                                            }
                                                            int i14 = (j3 > (-1L) ? 1 : (j3 == (-1L) ? 0 : -1));
                                                            if (i14 == 0) {
                                                                j11 = 0;
                                                            }
                                                            if (uVar3 == null && !treeMap.isEmpty()) {
                                                                DrmInitData.C1027b[] bVarArr = (DrmInitData.C1027b[]) treeMap.values().toArray(new DrmInitData.C1027b[0]);
                                                                DrmInitData uVar5 = new DrmInitData(str4, true, bVarArr);
                                                                if (uVar2 == null) {
                                                                    uVar2 = m8704c(str4, bVarArr);
                                                                }
                                                                uVar3 = uVar5;
                                                            }
                                                            arrayList6.add(new HlsMediaPlaylist.C1850b(q5, dVar, e, i5, j7, uVar3, str5, d, j11, j3, k3, k2, false));
                                                            j7 += e;
                                                            if (i14 != 0) {
                                                                j11 += j3;
                                                            }
                                                        } else {
                                                            arrayList = arrayList2;
                                                            hashMap = hashMap6;
                                                            if (!b.startsWith("#")) {
                                                                String d2 = m8703d(j, str5, str3);
                                                                j9 = j + 1;
                                                                String r = m8689r(b, hashMap4);
                                                                hashMap2 = hashMap3;
                                                                HlsMediaPlaylist.C1852d dVar4 = (HlsMediaPlaylist.C1852d) hashMap2.get(r);
                                                                int i15 = (j15 > (-1L) ? 1 : (j15 == (-1L) ? 0 : -1));
                                                                if (i15 == 0) {
                                                                    j2 = 0;
                                                                } else {
                                                                    if (z9 && dVar == null && dVar4 == null) {
                                                                        dVar4 = new HlsMediaPlaylist.C1852d(r, 0L, j6, null, null);
                                                                        hashMap2.put(r, dVar4);
                                                                    }
                                                                    j2 = j6;
                                                                }
                                                                if (uVar3 != null || treeMap.isEmpty()) {
                                                                    uVar = uVar3;
                                                                } else {
                                                                    DrmInitData.C1027b[] bVarArr2 = (DrmInitData.C1027b[]) treeMap.values().toArray(new DrmInitData.C1027b[0]);
                                                                    uVar = new DrmInitData(str4, true, bVarArr2);
                                                                    if (uVar2 == null) {
                                                                        uVar2 = m8704c(str4, bVarArr2);
                                                                    }
                                                                }
                                                                arrayList3.add(new HlsMediaPlaylist.C1852d(r, dVar != null ? dVar : dVar4, str7, j10, i5, j8, uVar, str5, d2, j2, j15, z8, arrayList6));
                                                                j8 += j10;
                                                                ArrayList arrayList7 = new ArrayList();
                                                                if (i15 != 0) {
                                                                    j2 += j15;
                                                                }
                                                                gVar2 = gVar;
                                                                arrayList6 = arrayList7;
                                                                uVar3 = uVar;
                                                                j10 = 0;
                                                                j6 = j2;
                                                                str7 = str2;
                                                                j7 = j8;
                                                                z8 = false;
                                                                j15 = -1;
                                                            }
                                                        }
                                                        hashMap2 = hashMap3;
                                                        gVar2 = gVar;
                                                        j9 = j;
                                                    } else if (bVar2 == null && "PART".equals(m8690q(b, f8899N, hashMap4))) {
                                                        String q6 = m8690q(b, f8896K, hashMap4);
                                                        long n2 = m8693n(b, f8891F, -1L);
                                                        long n3 = m8693n(b, f8892G, -1L);
                                                        long j20 = j9;
                                                        String d3 = m8703d(j20, str5, str3);
                                                        if (uVar3 == null && !treeMap.isEmpty()) {
                                                            DrmInitData.C1027b[] bVarArr3 = (DrmInitData.C1027b[]) treeMap.values().toArray(new DrmInitData.C1027b[0]);
                                                            DrmInitData uVar6 = new DrmInitData(str4, true, bVarArr3);
                                                            if (uVar2 == null) {
                                                                uVar2 = m8704c(str4, bVarArr3);
                                                            }
                                                            uVar3 = uVar6;
                                                        }
                                                        int i16 = (n2 > (-1L) ? 1 : (n2 == (-1L) ? 0 : -1));
                                                        if (i16 == 0 || n3 != -1) {
                                                            bVar2 = new HlsMediaPlaylist.C1850b(q6, dVar, 0L, i5, j7, uVar3, str5, d3, i16 != 0 ? n2 : 0L, n3, false, false, true);
                                                        }
                                                        str10 = str4;
                                                        j9 = j20;
                                                        str9 = str3;
                                                        i2 = i;
                                                    }
                                                }
                                                fVar4 = fVar;
                                                gVar2 = gVar;
                                                str8 = str5;
                                            }
                                            str10 = str4;
                                            str9 = str3;
                                        }
                                        arrayList5 = arrayList2;
                                        z5 = z2;
                                        str6 = str2;
                                        hashMap5 = hashMap3;
                                        bVar3 = bVar2;
                                        fVar4 = fVar;
                                        gVar2 = gVar;
                                        str8 = str5;
                                    }
                                    fVar2 = fVar;
                                    i2 = i;
                                    hashMap6 = hashMap;
                                    str6 = str2;
                                    bVar3 = bVar2;
                                    fVar4 = fVar2;
                                    str9 = str3;
                                    z5 = z2;
                                    str8 = str5;
                                    arrayList5 = arrayList;
                                    str10 = str4;
                                    hashMap5 = hashMap2;
                                }
                                arrayList = arrayList2;
                                hashMap = hashMap6;
                                hashMap2 = hashMap3;
                                j = j9;
                                gVar2 = gVar;
                                j9 = j;
                                fVar2 = fVar;
                                i2 = i;
                                hashMap6 = hashMap;
                                str6 = str2;
                                bVar3 = bVar2;
                                fVar4 = fVar2;
                                str9 = str3;
                                z5 = z2;
                                str8 = str5;
                                arrayList5 = arrayList;
                                str10 = str4;
                                hashMap5 = hashMap2;
                            }
                        }
                        bVar2 = bVar3;
                        i = i2;
                        hashMap = hashMap6;
                        fVar2 = fVar4;
                        str2 = str6;
                        arrayList = arrayList5;
                        hashMap2 = hashMap5;
                        str4 = str10;
                        i2 = i;
                        hashMap6 = hashMap;
                        str6 = str2;
                        bVar3 = bVar2;
                        fVar4 = fVar2;
                        str9 = str3;
                        z5 = z2;
                        str8 = str5;
                        arrayList5 = arrayList;
                        str10 = str4;
                        hashMap5 = hashMap2;
                    }
                }
                bVar2 = bVar3;
                i = i2;
                str5 = str8;
                str3 = str9;
                fVar2 = fVar4;
                str2 = str6;
                z2 = z;
                hashMap = hashMap6;
                arrayList = arrayList5;
                hashMap2 = hashMap5;
                str4 = str10;
                i2 = i;
                hashMap6 = hashMap;
                str6 = str2;
                bVar3 = bVar2;
                fVar4 = fVar2;
                str9 = str3;
                z5 = z2;
                str8 = str5;
                arrayList5 = arrayList;
                str10 = str4;
                hashMap5 = hashMap2;
            }
        }
        boolean z10 = z5;
        HlsMediaPlaylist.C1850b bVar4 = bVar3;
        int i17 = i2;
        ArrayList arrayList8 = arrayList5;
        HashMap hashMap7 = hashMap6;
        boolean z11 = true;
        if (bVar4 != null) {
            arrayList6.add(bVar4);
        }
        if (j4 == 0) {
            z11 = false;
        }
        return new HlsMediaPlaylist(i17, str, arrayList8, j12, z10, j4, z6, i3, j5, i4, j13, j14, z4, z7, z11, uVar2, arrayList3, arrayList6, fVar5, hashMap7);
    }

    /* renamed from: k */
    public static boolean m8696k(String str, Pattern pattern, boolean z) {
        Matcher matcher = pattern.matcher(str);
        return matcher.find() ? "YES".equals(matcher.group(1)) : z;
    }

    /* renamed from: l */
    public static double m8695l(String str, Pattern pattern, double d) {
        Matcher matcher = pattern.matcher(str);
        if (!matcher.find()) {
            return d;
        }
        String group = matcher.group(1);
        Objects.requireNonNull(group);
        return Double.parseDouble(group);
    }

    /* renamed from: m */
    public static int m8694m(String str, Pattern pattern, int i) {
        Matcher matcher = pattern.matcher(str);
        if (!matcher.find()) {
            return i;
        }
        String group = matcher.group(1);
        Objects.requireNonNull(group);
        return Integer.parseInt(group);
    }

    /* renamed from: n */
    public static long m8693n(String str, Pattern pattern, long j) {
        Matcher matcher = pattern.matcher(str);
        if (!matcher.find()) {
            return j;
        }
        String group = matcher.group(1);
        Objects.requireNonNull(group);
        return Long.parseLong(group);
    }

    /* renamed from: o */
    public static String m8692o(String str, Pattern pattern, String str2, Map<String, String> map) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            str2 = matcher.group(1);
            Objects.requireNonNull(str2);
        }
        return (map.isEmpty() || str2 == null) ? str2 : m8689r(str2, map);
    }

    /* renamed from: p */
    public static String m8691p(String str, Pattern pattern, Map<String, String> map) {
        return m8692o(str, pattern, null, map);
    }

    /* renamed from: q */
    public static String m8690q(String str, Pattern pattern, Map<String, String> map) {
        String o = m8692o(str, pattern, null, map);
        if (o != null) {
            return o;
        }
        String pattern2 = pattern.pattern();
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + String.valueOf(pattern2).length() + 19);
        sb.append("Couldn't match ");
        sb.append(pattern2);
        sb.append(" in ");
        sb.append(str);
        throw new ParserException(sb.toString());
    }

    /* renamed from: r */
    public static String m8689r(String str, Map<String, String> map) {
        Matcher matcher = f8913b0.matcher(str);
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
    public static int m8688s(BufferedReader bufferedReader, boolean z, int i) {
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
        r7 = m8698i(new tencent.p185f6.HlsPlaylistParser.C1856b(r8, r0), r7.toString());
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
        r7 = m8697j(r6.f8938a, r6.f8939b, new tencent.p185f6.HlsPlaylistParser.C1856b(r8, r0), r7.toString());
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
            int r1 = m8688s(r0, r3, r1)     // Catch: java.lang.Throwable -> Lef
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
            int r1 = m8688s(r0, r2, r1)     // Catch: java.lang.Throwable -> Lef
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
            tencent.f6.i$b r1 = new tencent.f6.i$b     // Catch: java.lang.Throwable -> Lef
            r1.<init>(r8, r0)     // Catch: java.lang.Throwable -> Lef
            java.lang.String r7 = r7.toString()     // Catch: java.lang.Throwable -> Lef
            tencent.f6.f r7 = m8698i(r1, r7)     // Catch: java.lang.Throwable -> Lef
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
            tencent.f6.f r1 = r6.f8938a     // Catch: java.lang.Throwable -> Lef
            tencent.f6.g r2 = r6.f8939b     // Catch: java.lang.Throwable -> Lef
            tencent.f6.i$b r3 = new tencent.f6.i$b     // Catch: java.lang.Throwable -> Lef
            r3.<init>(r8, r0)     // Catch: java.lang.Throwable -> Lef
            java.lang.String r7 = r7.toString()     // Catch: java.lang.Throwable -> Lef
            tencent.f6.g r7 = m8697j(r1, r2, r3, r7)     // Catch: java.lang.Throwable -> Lef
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
        throw new UnsupportedOperationException("Method not decompiled: tencent.p185f6.HlsPlaylistParser.mo752a(android.net.Uri, java.io.InputStream):java.lang.Object");
    }

    public HlsPlaylistParser(HlsMasterPlaylist fVar, HlsMediaPlaylist gVar) {
        this.f8938a = fVar;
        this.f8939b = gVar;
    }
}
