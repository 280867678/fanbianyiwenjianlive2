package com.google.android.exoplayer2.source.hls.p320v;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import com.google.android.exoplayer2.source.hls.C4333r;
import com.google.android.exoplayer2.source.hls.p320v.C4346f;
import com.google.android.exoplayer2.source.hls.p320v.C4349g;
import com.google.android.exoplayer2.upstream.C4529h0;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Queue;
import java.util.TreeMap;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import p063c.p118i.p119a.p120a.C1852h1;
import p063c.p118i.p119a.p120a.C1856i0;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p126g2.C1836t;
import p063c.p118i.p119a.p120a.p129i2.p136k0.C1953l;
import p063c.p118i.p119a.p120a.p142k2.C2110a;
import p063c.p118i.p119a.p120a.p151m2.C2268t0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2474o0;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p119a.p120a.p165p2.C2485u;
import p063c.p118i.p119a.p120a.p165p2.C2488x;
import p063c.p118i.p182b.p184b.C2751v;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.google.android.exoplayer2.source.hls.v.i */
/* loaded from: classes.dex */
public final class C4357i implements C4529h0.AbstractC4530a<AbstractC4356h> {

    /* renamed from: Z */
    private final C4346f f16496Z;

    /* renamed from: a0 */
    private final C4349g f16497a0;

    /* renamed from: a */
    private static final Pattern f16470a = Pattern.compile("AVERAGE-BANDWIDTH=(\\d+)\\b");

    /* renamed from: b */
    private static final Pattern f16471b = Pattern.compile("VIDEO=\"(.+?)\"");

    /* renamed from: c */
    private static final Pattern f16472c = Pattern.compile("AUDIO=\"(.+?)\"");

    /* renamed from: d */
    private static final Pattern f16473d = Pattern.compile("SUBTITLES=\"(.+?)\"");

    /* renamed from: e */
    private static final Pattern f16474e = Pattern.compile("CLOSED-CAPTIONS=\"(.+?)\"");

    /* renamed from: f */
    private static final Pattern f16475f = Pattern.compile("[^-]BANDWIDTH=(\\d+)\\b");

    /* renamed from: g */
    private static final Pattern f16476g = Pattern.compile("CHANNELS=\"(.+?)\"");

    /* renamed from: h */
    private static final Pattern f16477h = Pattern.compile("CODECS=\"(.+?)\"");

    /* renamed from: i */
    private static final Pattern f16478i = Pattern.compile("RESOLUTION=(\\d+x\\d+)");

    /* renamed from: j */
    private static final Pattern f16479j = Pattern.compile("FRAME-RATE=([\\d\\.]+)\\b");

    /* renamed from: k */
    private static final Pattern f16480k = Pattern.compile("#EXT-X-TARGETDURATION:(\\d+)\\b");

    /* renamed from: l */
    private static final Pattern f16481l = Pattern.compile("DURATION=([\\d\\.]+)\\b");

    /* renamed from: m */
    private static final Pattern f16482m = Pattern.compile("PART-TARGET=([\\d\\.]+)\\b");

    /* renamed from: n */
    private static final Pattern f16483n = Pattern.compile("#EXT-X-VERSION:(\\d+)\\b");

    /* renamed from: o */
    private static final Pattern f16484o = Pattern.compile("#EXT-X-PLAYLIST-TYPE:(.+)\\b");

    /* renamed from: p */
    private static final Pattern f16485p = Pattern.compile("CAN-SKIP-UNTIL=([\\d\\.]+)\\b");

    /* renamed from: q */
    private static final Pattern f16486q = m11793c("CAN-SKIP-DATERANGES");

    /* renamed from: r */
    private static final Pattern f16487r = Pattern.compile("SKIPPED-SEGMENTS=(\\d+)\\b");

    /* renamed from: s */
    private static final Pattern f16488s = Pattern.compile("[:|,]HOLD-BACK=([\\d\\.]+)\\b");

    /* renamed from: t */
    private static final Pattern f16489t = Pattern.compile("PART-HOLD-BACK=([\\d\\.]+)\\b");

    /* renamed from: u */
    private static final Pattern f16490u = m11793c("CAN-BLOCK-RELOAD");

    /* renamed from: v */
    private static final Pattern f16491v = Pattern.compile("#EXT-X-MEDIA-SEQUENCE:(\\d+)\\b");

    /* renamed from: w */
    private static final Pattern f16492w = Pattern.compile("#EXTINF:([\\d\\.]+)\\b");

    /* renamed from: x */
    private static final Pattern f16493x = Pattern.compile("#EXTINF:[\\d\\.]+\\b,(.+)");

    /* renamed from: y */
    private static final Pattern f16494y = Pattern.compile("LAST-MSN=(\\d+)\\b");

    /* renamed from: z */
    private static final Pattern f16495z = Pattern.compile("LAST-PART=(\\d+)\\b");

    /* renamed from: A */
    private static final Pattern f16445A = Pattern.compile("TIME-OFFSET=(-?[\\d\\.]+)\\b");

    /* renamed from: B */
    private static final Pattern f16446B = Pattern.compile("#EXT-X-BYTERANGE:(\\d+(?:@\\d+)?)\\b");

    /* renamed from: C */
    private static final Pattern f16447C = Pattern.compile("BYTERANGE=\"(\\d+(?:@\\d+)?)\\b\"");

    /* renamed from: D */
    private static final Pattern f16448D = Pattern.compile("BYTERANGE-START=(\\d+)\\b");

    /* renamed from: E */
    private static final Pattern f16449E = Pattern.compile("BYTERANGE-LENGTH=(\\d+)\\b");

    /* renamed from: F */
    private static final Pattern f16450F = Pattern.compile("METHOD=(NONE|AES-128|SAMPLE-AES|SAMPLE-AES-CENC|SAMPLE-AES-CTR)\\s*(?:,|$)");

    /* renamed from: G */
    private static final Pattern f16451G = Pattern.compile("KEYFORMAT=\"(.+?)\"");

    /* renamed from: H */
    private static final Pattern f16452H = Pattern.compile("KEYFORMATVERSIONS=\"(.+?)\"");

    /* renamed from: I */
    private static final Pattern f16453I = Pattern.compile("URI=\"(.+?)\"");

    /* renamed from: J */
    private static final Pattern f16454J = Pattern.compile("IV=([^,.*]+)");

    /* renamed from: K */
    private static final Pattern f16455K = Pattern.compile("TYPE=(AUDIO|VIDEO|SUBTITLES|CLOSED-CAPTIONS)");

    /* renamed from: L */
    private static final Pattern f16456L = Pattern.compile("TYPE=(PART|MAP)");

    /* renamed from: M */
    private static final Pattern f16457M = Pattern.compile("LANGUAGE=\"(.+?)\"");

    /* renamed from: N */
    private static final Pattern f16458N = Pattern.compile("NAME=\"(.+?)\"");

    /* renamed from: O */
    private static final Pattern f16459O = Pattern.compile("GROUP-ID=\"(.+?)\"");

    /* renamed from: P */
    private static final Pattern f16460P = Pattern.compile("CHARACTERISTICS=\"(.+?)\"");

    /* renamed from: Q */
    private static final Pattern f16461Q = Pattern.compile("INSTREAM-ID=\"((?:CC|SERVICE)\\d+)\"");

    /* renamed from: R */
    private static final Pattern f16462R = m11793c("AUTOSELECT");

    /* renamed from: S */
    private static final Pattern f16463S = m11793c("DEFAULT");

    /* renamed from: T */
    private static final Pattern f16464T = m11793c("FORCED");

    /* renamed from: U */
    private static final Pattern f16465U = m11793c("INDEPENDENT");

    /* renamed from: V */
    private static final Pattern f16466V = m11793c("GAP");

    /* renamed from: W */
    private static final Pattern f16467W = Pattern.compile("VALUE=\"(.+?)\"");

    /* renamed from: X */
    private static final Pattern f16468X = Pattern.compile("IMPORT=\"(.+?)\"");

    /* renamed from: Y */
    private static final Pattern f16469Y = Pattern.compile("\\{\\$([a-zA-Z0-9\\-_]+)\\}");

    /* renamed from: com.google.android.exoplayer2.source.hls.v.i$a */
    /* loaded from: classes.dex */
    public static final class C4358a extends IOException {
    }

    /* renamed from: com.google.android.exoplayer2.source.hls.v.i$b */
    /* loaded from: classes.dex */
    public static class C4359b {

        /* renamed from: a */
        private final BufferedReader f16498a;

        /* renamed from: b */
        private final Queue<String> f16499b;

        /* renamed from: c */
        private String f16500c;

        public C4359b(Queue<String> queue, BufferedReader bufferedReader) {
            this.f16499b = queue;
            this.f16498a = bufferedReader;
        }

        @EnsuresNonNullIf(expression = {"next"}, result = true)
        /* renamed from: a */
        public boolean m11769a() {
            String trim;
            if (this.f16500c != null) {
                return true;
            }
            if (!this.f16499b.isEmpty()) {
                this.f16500c = (String) C2445f.m17560e(this.f16499b.poll());
                return true;
            }
            do {
                String readLine = this.f16498a.readLine();
                this.f16500c = readLine;
                if (readLine == null) {
                    return false;
                }
                trim = readLine.trim();
                this.f16500c = trim;
            } while (trim.isEmpty());
            return true;
        }

        /* renamed from: b */
        public String m11768b() {
            if (m11769a()) {
                String str = this.f16500c;
                this.f16500c = null;
                return str;
            }
            throw new NoSuchElementException();
        }
    }

    public C4357i() {
        this(C4346f.f16381d, null);
    }

    public C4357i(C4346f c4346f, C4349g c4349g) {
        this.f16496Z = c4346f;
        this.f16497a0 = c4349g;
    }

    /* renamed from: A */
    private static String m11796A(String str, Map<String, String> map) {
        Matcher matcher = f16469Y.matcher(str);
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

    /* renamed from: B */
    private static int m11795B(BufferedReader bufferedReader, boolean z, int i) {
        while (i != -1 && Character.isWhitespace(i) && (z || !C2476p0.m17370q0(i))) {
            i = bufferedReader.read();
        }
        return i;
    }

    /* renamed from: b */
    private static boolean m11794b(BufferedReader bufferedReader) {
        int read = bufferedReader.read();
        if (read == 239) {
            if (bufferedReader.read() != 187 || bufferedReader.read() != 191) {
                return false;
            }
            read = bufferedReader.read();
        }
        int m11795B = m11795B(bufferedReader, true, read);
        for (int i = 0; i < 7; i++) {
            if (m11795B != "#EXTM3U".charAt(i)) {
                return false;
            }
            m11795B = bufferedReader.read();
        }
        return C2476p0.m17370q0(m11795B(bufferedReader, false, m11795B));
    }

    /* renamed from: c */
    private static Pattern m11793c(String str) {
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 9);
        sb.append(str);
        sb.append("=(");
        sb.append("NO");
        sb.append("|");
        sb.append("YES");
        sb.append(")");
        return Pattern.compile(sb.toString());
    }

    /* renamed from: d */
    private static C1836t m11792d(String str, C1836t.C1838b[] c1838bArr) {
        C1836t.C1838b[] c1838bArr2 = new C1836t.C1838b[c1838bArr.length];
        for (int i = 0; i < c1838bArr.length; i++) {
            c1838bArr2[i] = c1838bArr[i].m19651C(null);
        }
        return new C1836t(str, c1838bArr2);
    }

    /* renamed from: e */
    private static String m11791e(long j, String str, String str2) {
        if (str == null) {
            return null;
        }
        return str2 != null ? str2 : Long.toHexString(j);
    }

    /* renamed from: f */
    private static C4346f.C4348b m11790f(ArrayList<C4346f.C4348b> arrayList, String str) {
        for (int i = 0; i < arrayList.size(); i++) {
            C4346f.C4348b c4348b = arrayList.get(i);
            if (str.equals(c4348b.f16399d)) {
                return c4348b;
            }
        }
        return null;
    }

    /* renamed from: g */
    private static C4346f.C4348b m11789g(ArrayList<C4346f.C4348b> arrayList, String str) {
        for (int i = 0; i < arrayList.size(); i++) {
            C4346f.C4348b c4348b = arrayList.get(i);
            if (str.equals(c4348b.f16400e)) {
                return c4348b;
            }
        }
        return null;
    }

    /* renamed from: h */
    private static C4346f.C4348b m11788h(ArrayList<C4346f.C4348b> arrayList, String str) {
        for (int i = 0; i < arrayList.size(); i++) {
            C4346f.C4348b c4348b = arrayList.get(i);
            if (str.equals(c4348b.f16398c)) {
                return c4348b;
            }
        }
        return null;
    }

    /* renamed from: j */
    private static double m11786j(String str, Pattern pattern) {
        return Double.parseDouble(m11770z(str, pattern, Collections.emptyMap()));
    }

    /* renamed from: k */
    private static C1836t.C1838b m11785k(String str, String str2, Map<String, String> map) {
        String m11775u = m11775u(str, f16452H, SdkVersion.MINI_VERSION, map);
        if ("urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed".equals(str2)) {
            String m11770z = m11770z(str, f16453I, map);
            return new C1836t.C1838b(C1856i0.f7952d, "video/mp4", Base64.decode(m11770z.substring(m11770z.indexOf(44)), 0));
        } else if ("com.widevine".equals(str2)) {
            return new C1836t.C1838b(C1856i0.f7952d, "hls", C2476p0.m17384j0(str));
        } else {
            if (!"com.microsoft.playready".equals(str2) || !SdkVersion.MINI_VERSION.equals(m11775u)) {
                return null;
            }
            String m11770z2 = m11770z(str, f16453I, map);
            byte[] decode = Base64.decode(m11770z2.substring(m11770z2.indexOf(44)), 0);
            UUID uuid = C1856i0.f7953e;
            return new C1836t.C1838b(uuid, "video/mp4", C1953l.m19221a(uuid, decode));
        }
    }

    /* renamed from: l */
    private static String m11784l(String str) {
        return ("SAMPLE-AES-CENC".equals(str) || "SAMPLE-AES-CTR".equals(str)) ? "cenc" : "cbcs";
    }

    /* renamed from: m */
    private static int m11783m(String str, Pattern pattern) {
        return Integer.parseInt(m11770z(str, pattern, Collections.emptyMap()));
    }

    /* renamed from: n */
    private static long m11782n(String str, Pattern pattern) {
        return Long.parseLong(m11770z(str, pattern, Collections.emptyMap()));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.List] */
    /* renamed from: o */
    private static C4346f m11781o(C4359b c4359b, String str) {
        Uri uri;
        char c;
        C2521v0 c2521v0;
        ArrayList arrayList;
        ArrayList arrayList2;
        String str2;
        ArrayList arrayList3;
        int parseInt;
        String str3;
        String str4;
        boolean z;
        int i;
        ArrayList arrayList4;
        ArrayList arrayList5;
        ArrayList arrayList6;
        ArrayList arrayList7;
        int i2;
        int i3;
        ArrayList arrayList8;
        ArrayList arrayList9;
        float f;
        ArrayList arrayList10;
        String m11796A;
        HashMap hashMap;
        int i4;
        String str5 = str;
        HashMap hashMap2 = new HashMap();
        HashMap hashMap3 = new HashMap();
        ArrayList arrayList11 = new ArrayList();
        ArrayList arrayList12 = new ArrayList();
        ArrayList arrayList13 = new ArrayList();
        ArrayList arrayList14 = new ArrayList();
        ArrayList arrayList15 = new ArrayList();
        ArrayList arrayList16 = new ArrayList();
        ArrayList arrayList17 = new ArrayList();
        ArrayList arrayList18 = new ArrayList();
        boolean z2 = false;
        boolean z3 = false;
        while (true) {
            String str6 = "application/x-mpegURL";
            if (!c4359b.m11769a()) {
                HashMap hashMap4 = hashMap2;
                ArrayList arrayList19 = arrayList16;
                ArrayList arrayList20 = arrayList12;
                ArrayList arrayList21 = arrayList13;
                ArrayList arrayList22 = arrayList14;
                ArrayList arrayList23 = arrayList15;
                ArrayList arrayList24 = arrayList18;
                boolean z4 = z2;
                ArrayList arrayList25 = arrayList17;
                ArrayList arrayList26 = new ArrayList();
                HashSet hashSet = new HashSet();
                int i5 = 0;
                while (true) {
                    uri = null;
                    if (i5 >= arrayList11.size()) {
                        break;
                    }
                    C4346f.C4348b c4348b = (C4346f.C4348b) arrayList11.get(i5);
                    if (hashSet.add(c4348b.f16396a)) {
                        C2445f.m17559f(c4348b.f16397b.f10666j == null);
                        arrayList26.add(c4348b.m11806a(c4348b.f16397b.m17045l().m17019X(new C2110a(new C4333r(null, null, (List) C2445f.m17560e((ArrayList) hashMap4.get(c4348b.f16396a))))).m17038E()));
                    }
                    i5++;
                }
                ArrayList arrayList27 = null;
                C2521v0 c2521v02 = null;
                int i6 = 0;
                while (i6 < arrayList19.size()) {
                    ArrayList arrayList28 = arrayList19;
                    String str7 = (String) arrayList28.get(i6);
                    String m11770z = m11770z(str7, f16459O, hashMap3);
                    String m11770z2 = m11770z(str7, f16458N, hashMap3);
                    C2521v0.C2523b c2523b = new C2521v0.C2523b();
                    StringBuilder sb = new StringBuilder(String.valueOf(m11770z).length() + 1 + String.valueOf(m11770z2).length());
                    sb.append(m11770z);
                    sb.append(":");
                    sb.append(m11770z2);
                    C2521v0.C2523b m17021V = c2523b.m17024S(sb.toString()).m17022U(m11770z2).m17032K(str6).m17003g0(m11772x(str7)).m17011c0(m11773w(str7, hashMap3)).m17021V(m11774v(str7, f16457M, hashMap3));
                    String m11774v = m11774v(str7, f16453I, hashMap3);
                    Uri m17459d = m11774v == null ? uri : C2474o0.m17459d(str, m11774v);
                    arrayList19 = arrayList28;
                    String str8 = str6;
                    C2110a c2110a = new C2110a(new C4333r(m11770z, m11770z2, Collections.emptyList()));
                    String m11770z3 = m11770z(str7, f16455K, hashMap3);
                    m11770z3.hashCode();
                    switch (m11770z3.hashCode()) {
                        case -959297733:
                            if (m11770z3.equals("SUBTITLES")) {
                                c = 0;
                                break;
                            }
                            c = 65535;
                            break;
                        case -333210994:
                            if (m11770z3.equals("CLOSED-CAPTIONS")) {
                                c = 1;
                                break;
                            }
                            c = 65535;
                            break;
                        case 62628790:
                            if (m11770z3.equals("AUDIO")) {
                                c = 2;
                                break;
                            }
                            c = 65535;
                            break;
                        case 81665115:
                            if (m11770z3.equals("VIDEO")) {
                                c = 3;
                                break;
                            }
                            c = 65535;
                            break;
                        default:
                            c = 65535;
                            break;
                    }
                    switch (c) {
                        case 0:
                            c2521v0 = c2521v02;
                            arrayList = arrayList21;
                            arrayList2 = arrayList20;
                            C4346f.C4348b m11789g = m11789g(arrayList11, m11770z);
                            if (m11789g != null) {
                                String m17437J = C2476p0.m17437J(m11789g.f16397b.f10665i, 3);
                                m17021V.m17034I(m17437J);
                                str2 = C2488x.m17281g(m17437J);
                            } else {
                                str2 = null;
                            }
                            if (str2 == null) {
                                str2 = "text/vtt";
                            }
                            m17021V.m17007e0(str2).m17019X(c2110a);
                            if (m17459d == null) {
                                arrayList3 = arrayList22;
                                C2485u.m17296h("HlsPlaylistParser", "EXT-X-MEDIA tag with missing mandatory URI attribute: skipping");
                                break;
                            } else {
                                arrayList3 = arrayList22;
                                arrayList3.add(new C4346f.C4347a(m17459d, m17021V.m17038E(), m11770z, m11770z2));
                                break;
                            }
                        case 1:
                            c2521v0 = c2521v02;
                            arrayList = arrayList21;
                            arrayList2 = arrayList20;
                            String m11770z4 = m11770z(str7, f16461Q, hashMap3);
                            if (m11770z4.startsWith("CC")) {
                                parseInt = Integer.parseInt(m11770z4.substring(2));
                                str3 = "application/cea-608";
                            } else {
                                parseInt = Integer.parseInt(m11770z4.substring(7));
                                str3 = "application/cea-708";
                            }
                            if (arrayList27 == null) {
                                arrayList27 = new ArrayList();
                            }
                            m17021V.m17007e0(str3).m17037F(parseInt);
                            arrayList27.add(m17021V.m17038E());
                            arrayList3 = arrayList22;
                            break;
                        case 2:
                            arrayList2 = arrayList20;
                            C4346f.C4348b m11790f = m11790f(arrayList11, m11770z);
                            if (m11790f != null) {
                                c2521v0 = c2521v02;
                                String m17437J2 = C2476p0.m17437J(m11790f.f16397b.f10665i, 1);
                                m17021V.m17034I(m17437J2);
                                str4 = C2488x.m17281g(m17437J2);
                            } else {
                                c2521v0 = c2521v02;
                                str4 = null;
                            }
                            String m11774v2 = m11774v(str7, f16476g, hashMap3);
                            if (m11774v2 != null) {
                                m17021V.m17035H(Integer.parseInt(C2476p0.m17426O0(m11774v2, "/")[0]));
                                if ("audio/eac3".equals(str4) && m11774v2.endsWith("/JOC")) {
                                    str4 = "audio/eac3-joc";
                                }
                            }
                            m17021V.m17007e0(str4);
                            if (m17459d != null) {
                                m17021V.m17019X(c2110a);
                                arrayList = arrayList21;
                                arrayList.add(new C4346f.C4347a(m17459d, m17021V.m17038E(), m11770z, m11770z2));
                            } else {
                                arrayList = arrayList21;
                                if (m11790f != null) {
                                    c2521v0 = m17021V.m17038E();
                                }
                            }
                            arrayList3 = arrayList22;
                            break;
                        case 3:
                            C4346f.C4348b m11788h = m11788h(arrayList11, m11770z);
                            if (m11788h != null) {
                                C2521v0 c2521v03 = m11788h.f16397b;
                                String m17437J3 = C2476p0.m17437J(c2521v03.f10665i, 2);
                                m17021V.m17034I(m17437J3).m17007e0(C2488x.m17281g(m17437J3)).m16997j0(c2521v03.f10673q).m17026Q(c2521v03.f10674r).m17027P(c2521v03.f10675s);
                            }
                            if (m17459d != null) {
                                m17021V.m17019X(c2110a);
                                arrayList2 = arrayList20;
                                arrayList2.add(new C4346f.C4347a(m17459d, m17021V.m17038E(), m11770z, m11770z2));
                                c2521v0 = c2521v02;
                                arrayList3 = arrayList22;
                                arrayList = arrayList21;
                                break;
                            }
                        default:
                            c2521v0 = c2521v02;
                            arrayList3 = arrayList22;
                            arrayList = arrayList21;
                            arrayList2 = arrayList20;
                            break;
                    }
                    i6++;
                    arrayList22 = arrayList3;
                    arrayList21 = arrayList;
                    arrayList20 = arrayList2;
                    str6 = str8;
                    c2521v02 = c2521v0;
                    uri = null;
                }
                return new C4346f(str, arrayList24, arrayList26, arrayList20, arrayList21, arrayList22, arrayList23, c2521v02, z3 ? Collections.emptyList() : arrayList27, z4, hashMap3, arrayList25);
            }
            String m11768b = c4359b.m11768b();
            if (m11768b.startsWith("#EXT")) {
                arrayList18.add(m11768b);
            }
            boolean startsWith = m11768b.startsWith("#EXT-X-I-FRAME-STREAM-INF");
            boolean z5 = z2;
            if (m11768b.startsWith("#EXT-X-DEFINE")) {
                hashMap3.put(m11770z(m11768b, f16458N, hashMap3), m11770z(m11768b, f16467W, hashMap3));
            } else {
                if (m11768b.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                    hashMap = hashMap2;
                    arrayList10 = arrayList16;
                    arrayList9 = arrayList12;
                    arrayList8 = arrayList13;
                    arrayList7 = arrayList14;
                    arrayList5 = arrayList15;
                    arrayList6 = arrayList18;
                    arrayList4 = arrayList17;
                    z2 = true;
                } else if (m11768b.startsWith("#EXT-X-MEDIA")) {
                    arrayList16.add(m11768b);
                } else if (m11768b.startsWith("#EXT-X-SESSION-KEY")) {
                    C1836t.C1838b m11785k = m11785k(m11768b, m11775u(m11768b, f16451G, "identity", hashMap3), hashMap3);
                    if (m11785k != null) {
                        arrayList17.add(new C1836t(m11784l(m11770z(m11768b, f16450F, hashMap3)), m11785k));
                    }
                } else if (m11768b.startsWith("#EXT-X-STREAM-INF") || startsWith) {
                    boolean contains = z3 | m11768b.contains("CLOSED-CAPTIONS=NONE");
                    if (startsWith) {
                        i = 16384;
                        z = contains;
                    } else {
                        z = contains;
                        i = 0;
                    }
                    int m11783m = m11783m(m11768b, f16475f);
                    arrayList4 = arrayList17;
                    arrayList5 = arrayList15;
                    int m11777s = m11777s(m11768b, f16470a, -1);
                    String m11774v3 = m11774v(m11768b, f16477h, hashMap3);
                    arrayList6 = arrayList18;
                    String m11774v4 = m11774v(m11768b, f16478i, hashMap3);
                    arrayList7 = arrayList14;
                    if (m11774v4 != null) {
                        String[] m17428N0 = C2476p0.m17428N0(m11774v4, "x");
                        int parseInt2 = Integer.parseInt(m17428N0[0]);
                        int parseInt3 = Integer.parseInt(m17428N0[1]);
                        if (parseInt2 <= 0 || parseInt3 <= 0) {
                            parseInt3 = -1;
                            i4 = -1;
                        } else {
                            i4 = parseInt2;
                        }
                        i3 = parseInt3;
                        i2 = i4;
                    } else {
                        i2 = -1;
                        i3 = -1;
                    }
                    arrayList8 = arrayList13;
                    String m11774v5 = m11774v(m11768b, f16479j, hashMap3);
                    if (m11774v5 != null) {
                        arrayList9 = arrayList12;
                        f = Float.parseFloat(m11774v5);
                    } else {
                        arrayList9 = arrayList12;
                        f = -1.0f;
                    }
                    String m11774v6 = m11774v(m11768b, f16471b, hashMap3);
                    arrayList10 = arrayList16;
                    String m11774v7 = m11774v(m11768b, f16472c, hashMap3);
                    HashMap hashMap5 = hashMap2;
                    String m11774v8 = m11774v(m11768b, f16473d, hashMap3);
                    String m11774v9 = m11774v(m11768b, f16474e, hashMap3);
                    if (startsWith) {
                        m11796A = m11770z(m11768b, f16453I, hashMap3);
                    } else if (!c4359b.m11769a()) {
                        throw new C1852h1("#EXT-X-STREAM-INF must be followed by another line");
                    } else {
                        m11796A = m11796A(c4359b.m11768b(), hashMap3);
                    }
                    Uri m17459d2 = C2474o0.m17459d(str5, m11796A);
                    arrayList11.add(new C4346f.C4348b(m17459d2, new C2521v0.C2523b().m17025R(arrayList11.size()).m17032K(str6).m17034I(m11774v3).m17036G(m11777s).m17017Z(m11783m).m16997j0(i2).m17026Q(i3).m17027P(f).m17011c0(i).m17038E(), m11774v6, m11774v7, m11774v8, m11774v9));
                    hashMap = hashMap5;
                    ArrayList arrayList29 = (ArrayList) hashMap.get(m17459d2);
                    if (arrayList29 == null) {
                        arrayList29 = new ArrayList();
                        hashMap.put(m17459d2, arrayList29);
                    }
                    arrayList29.add(new C4333r.C4335b(m11777s, m11783m, m11774v6, m11774v7, m11774v8, m11774v9));
                    z2 = z5;
                    z3 = z;
                }
                hashMap2 = hashMap;
                arrayList17 = arrayList4;
                arrayList15 = arrayList5;
                arrayList18 = arrayList6;
                arrayList14 = arrayList7;
                arrayList13 = arrayList8;
                arrayList12 = arrayList9;
                arrayList16 = arrayList10;
                str5 = str;
            }
            hashMap = hashMap2;
            arrayList10 = arrayList16;
            arrayList9 = arrayList12;
            arrayList8 = arrayList13;
            arrayList7 = arrayList14;
            arrayList5 = arrayList15;
            arrayList6 = arrayList18;
            arrayList4 = arrayList17;
            z2 = z5;
            hashMap2 = hashMap;
            arrayList17 = arrayList4;
            arrayList15 = arrayList5;
            arrayList18 = arrayList6;
            arrayList14 = arrayList7;
            arrayList13 = arrayList8;
            arrayList12 = arrayList9;
            arrayList16 = arrayList10;
            str5 = str;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:242:0x01b6, code lost:
        if (r10 != null) goto L244;
     */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static C4349g m11780p(C4346f c4346f, C4349g c4349g, C4359b c4359b, String str) {
        ArrayList arrayList;
        long j;
        long j2;
        String m11770z;
        HashMap hashMap;
        String str2;
        String str3;
        String str4;
        HashMap hashMap2;
        String str5;
        long j3;
        int i;
        ArrayList arrayList2;
        long j4;
        long j5;
        long j6;
        long j7;
        HashMap hashMap3;
        C1836t c1836t;
        C4346f c4346f2 = c4346f;
        C4349g c4349g2 = c4349g;
        boolean z = c4346f2.f16444c;
        HashMap hashMap4 = new HashMap();
        HashMap hashMap5 = new HashMap();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        HashMap hashMap6 = new HashMap();
        ArrayList arrayList5 = new ArrayList();
        C4349g.C4355f c4355f = new C4349g.C4355f(-9223372036854775807L, false, -9223372036854775807L, -9223372036854775807L, false);
        TreeMap treeMap = new TreeMap();
        String str6 = "";
        boolean z2 = z;
        C4349g.C4355f c4355f2 = c4355f;
        String str7 = str6;
        String str8 = null;
        String str9 = null;
        C1836t c1836t2 = null;
        C1836t c1836t3 = null;
        C4349g.C4351b c4351b = null;
        String str10 = null;
        C4349g.C4353d c4353d = null;
        long j8 = 0;
        long j9 = 0;
        long j10 = 0;
        long j11 = 0;
        long j12 = 0;
        long j13 = 0;
        long j14 = 0;
        long j15 = 0;
        boolean z3 = false;
        int i2 = 0;
        long j16 = -9223372036854775807L;
        int i3 = 0;
        int i4 = 1;
        long j17 = -9223372036854775807L;
        long j18 = -9223372036854775807L;
        boolean z4 = false;
        boolean z5 = false;
        long j19 = -1;
        int i5 = 0;
        boolean z6 = false;
        while (c4359b.m11769a()) {
            String m11768b = c4359b.m11768b();
            if (m11768b.startsWith("#EXT")) {
                arrayList5.add(m11768b);
            }
            if (m11768b.startsWith("#EXT-X-PLAYLIST-TYPE")) {
                String m11770z2 = m11770z(m11768b, f16484o, hashMap4);
                if ("VOD".equals(m11770z2)) {
                    i2 = 1;
                } else if ("EVENT".equals(m11770z2)) {
                    i2 = 2;
                }
            } else if (m11768b.equals("#EXT-X-I-FRAMES-ONLY")) {
                z6 = true;
            } else if (m11768b.startsWith("#EXT-X-START")) {
                j16 = (long) (m11786j(m11768b, f16445A) * 1000000.0d);
            } else if (m11768b.startsWith("#EXT-X-SERVER-CONTROL")) {
                c4355f2 = m11771y(m11768b);
            } else if (m11768b.startsWith("#EXT-X-PART-INF")) {
                j18 = (long) (m11786j(m11768b, f16482m) * 1000000.0d);
            } else {
                boolean z7 = z3;
                if (m11768b.startsWith("#EXT-X-MAP")) {
                    String m11770z3 = m11770z(m11768b, f16453I, hashMap4);
                    String m11774v = m11774v(m11768b, f16447C, hashMap4);
                    if (m11774v != null) {
                        String[] m17428N0 = C2476p0.m17428N0(m11774v, "@");
                        long parseLong = Long.parseLong(m17428N0[0]);
                        if (m17428N0.length > 1) {
                            j2 = parseLong;
                            j = Long.parseLong(m17428N0[1]);
                        } else {
                            j2 = parseLong;
                            j = j10;
                        }
                    } else {
                        j = j10;
                        j2 = j19;
                    }
                    if (str8 != null && str9 == null) {
                        throw new C1852h1("The encryption IV attribute must be present when an initialization segment is encrypted with METHOD=AES-128.");
                    }
                    c4353d = new C4349g.C4353d(m11770z3, j, j2, str8, str9);
                    j10 = 0;
                    z3 = z7;
                    j19 = -1;
                } else {
                    if (m11768b.startsWith("#EXT-X-TARGETDURATION")) {
                        j17 = 1000000 * m11783m(m11768b, f16480k);
                    } else if (m11768b.startsWith("#EXT-X-MEDIA-SEQUENCE")) {
                        j13 = m11782n(m11768b, f16491v);
                        j9 = j13;
                    } else if (m11768b.startsWith("#EXT-X-VERSION")) {
                        i4 = m11783m(m11768b, f16483n);
                    } else {
                        if (m11768b.startsWith("#EXT-X-DEFINE")) {
                            String m11774v2 = m11774v(m11768b, f16468X, hashMap4);
                            if (m11774v2 != null) {
                                m11770z = c4346f2.f16390m.get(m11774v2);
                            } else {
                                m11774v2 = m11770z(m11768b, f16458N, hashMap4);
                                m11770z = m11770z(m11768b, f16467W, hashMap4);
                            }
                            hashMap4.put(m11774v2, m11770z);
                            hashMap = hashMap4;
                            str2 = str6;
                            str3 = str8;
                            str4 = str9;
                            hashMap2 = hashMap6;
                            str5 = str10;
                            j3 = j13;
                            i = i2;
                            arrayList2 = arrayList5;
                        } else {
                            if (m11768b.startsWith("#EXTINF")) {
                                str3 = str8;
                                str7 = m11775u(m11768b, f16493x, str6, hashMap4);
                                j14 = (long) (m11786j(m11768b, f16492w) * 1000000.0d);
                                z3 = z7;
                                str9 = str9;
                            } else {
                                str3 = str8;
                                String str11 = str9;
                                if (m11768b.startsWith("#EXT-X-SKIP")) {
                                    int m11783m = m11783m(m11768b, f16487r);
                                    C2445f.m17559f(c4349g2 != null && arrayList3.isEmpty());
                                    int i6 = (int) (j9 - ((C4349g) C2476p0.m17387i(c4349g)).f16407i);
                                    int i7 = m11783m + i6;
                                    if (i6 < 0 || i7 > c4349g2.f16414p.size()) {
                                        throw new C4358a();
                                    }
                                    str2 = str6;
                                    String str12 = str3;
                                    long j20 = j12;
                                    str9 = str11;
                                    while (i6 < i7) {
                                        C4349g.C4353d c4353d2 = c4349g2.f16414p.get(i6);
                                        String str13 = str9;
                                        HashMap hashMap7 = hashMap6;
                                        if (j9 != c4349g2.f16407i) {
                                            c4353d2 = c4353d2.m11798b(j20, (c4349g2.f16406h - i3) + c4353d2.f16429d);
                                        }
                                        arrayList3.add(c4353d2);
                                        j20 += c4353d2.f16428c;
                                        long j21 = c4353d2.f16435j;
                                        if (j21 != -1) {
                                            j10 = c4353d2.f16434i + j21;
                                        }
                                        int i8 = c4353d2.f16429d;
                                        C4349g.C4353d c4353d3 = c4353d2.f16427b;
                                        C1836t c1836t4 = c4353d2.f16431f;
                                        String str14 = c4353d2.f16432g;
                                        String str15 = c4353d2.f16433h;
                                        String str16 = (str15 == null || !str15.equals(Long.toHexString(j13))) ? c4353d2.f16433h : str13;
                                        j13++;
                                        i6++;
                                        c4349g2 = c4349g;
                                        j11 = j20;
                                        str12 = str14;
                                        i5 = i8;
                                        c4353d = c4353d3;
                                        hashMap6 = hashMap7;
                                        c1836t3 = c1836t4;
                                        str9 = str16;
                                    }
                                    c4346f2 = c4346f;
                                    c4349g2 = c4349g;
                                    j12 = j20;
                                    str8 = str12;
                                    z3 = z7;
                                    str6 = str2;
                                } else {
                                    str2 = str6;
                                    hashMap2 = hashMap6;
                                    if (m11768b.startsWith("#EXT-X-KEY")) {
                                        String m11770z4 = m11770z(m11768b, f16450F, hashMap4);
                                        String m11775u = m11775u(m11768b, f16451G, "identity", hashMap4);
                                        if ("NONE".equals(m11770z4)) {
                                            treeMap.clear();
                                            str8 = null;
                                            str9 = null;
                                            c1836t3 = null;
                                        } else {
                                            String m11774v3 = m11774v(m11768b, f16454J, hashMap4);
                                            if ("identity".equals(m11775u)) {
                                                if ("AES-128".equals(m11770z4)) {
                                                    str8 = m11770z(m11768b, f16453I, hashMap4);
                                                    str9 = m11774v3;
                                                }
                                                str9 = m11774v3;
                                                str8 = null;
                                            } else {
                                                String str17 = str10;
                                                str10 = str17 == null ? m11784l(m11770z4) : str17;
                                                C1836t.C1838b m11785k = m11785k(m11768b, m11775u, hashMap4);
                                                if (m11785k != null) {
                                                    treeMap.put(m11775u, m11785k);
                                                    str9 = m11774v3;
                                                    str8 = null;
                                                    c1836t3 = null;
                                                }
                                                str9 = m11774v3;
                                                str8 = null;
                                            }
                                        }
                                        c4346f2 = c4346f;
                                        c4349g2 = c4349g;
                                        z3 = z7;
                                        str6 = str2;
                                        hashMap6 = hashMap2;
                                    } else {
                                        str5 = str10;
                                        if (m11768b.startsWith("#EXT-X-BYTERANGE")) {
                                            String[] m17428N02 = C2476p0.m17428N0(m11770z(m11768b, f16446B, hashMap4), "@");
                                            j19 = Long.parseLong(m17428N02[0]);
                                            if (m17428N02.length > 1) {
                                                j10 = Long.parseLong(m17428N02[1]);
                                            }
                                        } else if (m11768b.startsWith("#EXT-X-DISCONTINUITY-SEQUENCE")) {
                                            i3 = Integer.parseInt(m11768b.substring(m11768b.indexOf(58) + 1));
                                            c4346f2 = c4346f;
                                            c4349g2 = c4349g;
                                            str10 = str5;
                                            str9 = str11;
                                            str6 = str2;
                                            hashMap6 = hashMap2;
                                            z3 = true;
                                        } else if (m11768b.equals("#EXT-X-DISCONTINUITY")) {
                                            i5++;
                                        } else {
                                            if (m11768b.startsWith("#EXT-X-PROGRAM-DATE-TIME")) {
                                                if (j8 == 0) {
                                                    j8 = C1856i0.m19599c(C2476p0.m17448D0(m11768b.substring(m11768b.indexOf(58) + 1))) - j12;
                                                }
                                            } else if (m11768b.equals("#EXT-X-GAP")) {
                                                c4346f2 = c4346f;
                                                c4349g2 = c4349g;
                                                str10 = str5;
                                                z3 = z7;
                                                str9 = str11;
                                                str6 = str2;
                                                hashMap6 = hashMap2;
                                                z5 = true;
                                            } else if (m11768b.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                                                c4346f2 = c4346f;
                                                c4349g2 = c4349g;
                                                str10 = str5;
                                                z3 = z7;
                                                str9 = str11;
                                                str6 = str2;
                                                hashMap6 = hashMap2;
                                                z2 = true;
                                            } else if (m11768b.equals("#EXT-X-ENDLIST")) {
                                                c4346f2 = c4346f;
                                                c4349g2 = c4349g;
                                                str10 = str5;
                                                z3 = z7;
                                                str9 = str11;
                                                str6 = str2;
                                                hashMap6 = hashMap2;
                                                z4 = true;
                                            } else if (m11768b.startsWith("#EXT-X-RENDITION-REPORT")) {
                                                long m11776t = m11776t(m11768b, f16494y, (j9 + arrayList3.size()) - (arrayList4.isEmpty() ? 1L : 0L));
                                                int m11777s = m11777s(m11768b, f16495z, j18 != -9223372036854775807L ? (arrayList4.isEmpty() ? ((C4349g.C4353d) C2751v.m16135b(arrayList3)).f16425m : arrayList4).size() - 1 : -1);
                                                Uri parse = Uri.parse(C2474o0.m17460c(str, m11770z(m11768b, f16453I, hashMap4)));
                                                hashMap2.put(parse, new C4349g.C4352c(parse, m11776t, m11777s));
                                            } else if (m11768b.startsWith("#EXT-X-PRELOAD-HINT")) {
                                                C4349g.C4351b c4351b2 = c4351b;
                                                if (c4351b2 == null && "PART".equals(m11770z(m11768b, f16456L, hashMap4))) {
                                                    String m11770z5 = m11770z(m11768b, f16453I, hashMap4);
                                                    long m11776t2 = m11776t(m11768b, f16448D, -1L);
                                                    long m11776t3 = m11776t(m11768b, f16449E, -1L);
                                                    long j22 = j13;
                                                    str4 = str11;
                                                    String m11791e = m11791e(j22, str3, str4);
                                                    if (c1836t3 != null || treeMap.isEmpty()) {
                                                        hashMap2 = hashMap2;
                                                    } else {
                                                        hashMap2 = hashMap2;
                                                        C1836t.C1838b[] c1838bArr = (C1836t.C1838b[]) treeMap.values().toArray(new C1836t.C1838b[0]);
                                                        C1836t c1836t5 = new C1836t(str5, c1838bArr);
                                                        if (c1836t2 == null) {
                                                            c1836t2 = m11792d(str5, c1838bArr);
                                                        }
                                                        c1836t3 = c1836t5;
                                                    }
                                                    int i9 = (m11776t2 > (-1L) ? 1 : (m11776t2 == (-1L) ? 0 : -1));
                                                    if (i9 == 0 || m11776t3 != -1) {
                                                        c4351b = new C4349g.C4351b(m11770z5, c4353d, 0L, i5, j11, c1836t3, str3, m11791e, i9 != 0 ? m11776t2 : 0L, m11776t3, false, false, true);
                                                    } else {
                                                        c4351b = c4351b2;
                                                    }
                                                    c4346f2 = c4346f;
                                                    c4349g2 = c4349g;
                                                    str10 = str5;
                                                    j13 = j22;
                                                    z3 = z7;
                                                    hashMap6 = hashMap2;
                                                    str9 = str4;
                                                    str8 = str3;
                                                    str6 = str2;
                                                } else {
                                                    hashMap2 = hashMap2;
                                                    c4351b = c4351b2;
                                                }
                                            } else {
                                                hashMap2 = hashMap2;
                                                C4349g.C4351b c4351b3 = c4351b;
                                                j3 = j13;
                                                str4 = str11;
                                                if (m11768b.startsWith("#EXT-X-PART")) {
                                                    String m11791e2 = m11791e(j3, str3, str4);
                                                    String m11770z6 = m11770z(m11768b, f16453I, hashMap4);
                                                    c4351b = c4351b3;
                                                    long m11786j = (long) (m11786j(m11768b, f16481l) * 1000000.0d);
                                                    arrayList2 = arrayList5;
                                                    i = i2;
                                                    boolean m11779q = m11779q(m11768b, f16465U, false) | (z2 && arrayList4.isEmpty());
                                                    boolean m11779q2 = m11779q(m11768b, f16466V, false);
                                                    String m11774v4 = m11774v(m11768b, f16447C, hashMap4);
                                                    if (m11774v4 != null) {
                                                        String[] m17428N03 = C2476p0.m17428N0(m11774v4, "@");
                                                        long parseLong2 = Long.parseLong(m17428N03[0]);
                                                        if (m17428N03.length > 1) {
                                                            j15 = Long.parseLong(m17428N03[1]);
                                                        }
                                                        j5 = parseLong2;
                                                        j4 = -1;
                                                    } else {
                                                        j4 = -1;
                                                        j5 = -1;
                                                    }
                                                    int i10 = (j5 > j4 ? 1 : (j5 == j4 ? 0 : -1));
                                                    if (i10 == 0) {
                                                        j15 = 0;
                                                    }
                                                    if (c1836t3 == null && !treeMap.isEmpty()) {
                                                        C1836t.C1838b[] c1838bArr2 = (C1836t.C1838b[]) treeMap.values().toArray(new C1836t.C1838b[0]);
                                                        C1836t c1836t6 = new C1836t(str5, c1838bArr2);
                                                        if (c1836t2 == null) {
                                                            c1836t2 = m11792d(str5, c1838bArr2);
                                                        }
                                                        c1836t3 = c1836t6;
                                                    }
                                                    arrayList4.add(new C4349g.C4351b(m11770z6, c4353d, m11786j, i5, j11, c1836t3, str3, m11791e2, j15, j5, m11779q2, m11779q, false));
                                                    j11 += m11786j;
                                                    if (i10 != 0) {
                                                        j15 += j5;
                                                    }
                                                    c4346f2 = c4346f;
                                                    c4349g2 = c4349g;
                                                    arrayList5 = arrayList2;
                                                    i2 = i;
                                                    z3 = z7;
                                                    str10 = str5;
                                                    j13 = j3;
                                                    hashMap6 = hashMap2;
                                                    str9 = str4;
                                                    str8 = str3;
                                                    str6 = str2;
                                                } else {
                                                    c4351b = c4351b3;
                                                    i = i2;
                                                    arrayList2 = arrayList5;
                                                    if (!m11768b.startsWith("#")) {
                                                        String m11791e3 = m11791e(j3, str3, str4);
                                                        long j23 = j3 + 1;
                                                        String m11796A = m11796A(m11768b, hashMap4);
                                                        C4349g.C4353d c4353d4 = (C4349g.C4353d) hashMap5.get(m11796A);
                                                        int i11 = (j19 > (-1L) ? 1 : (j19 == (-1L) ? 0 : -1));
                                                        if (i11 == 0) {
                                                            j6 = 0;
                                                        } else {
                                                            if (z6 && c4353d == null && c4353d4 == null) {
                                                                c4353d4 = new C4349g.C4353d(m11796A, 0L, j10, null, null);
                                                                hashMap5.put(m11796A, c4353d4);
                                                            }
                                                            j6 = j10;
                                                        }
                                                        if (c1836t3 != null || treeMap.isEmpty()) {
                                                            j7 = j23;
                                                            hashMap3 = hashMap4;
                                                            c1836t = c1836t3;
                                                        } else {
                                                            j7 = j23;
                                                            hashMap3 = hashMap4;
                                                            C1836t.C1838b[] c1838bArr3 = (C1836t.C1838b[]) treeMap.values().toArray(new C1836t.C1838b[0]);
                                                            c1836t = new C1836t(str5, c1838bArr3);
                                                            if (c1836t2 == null) {
                                                                c1836t2 = m11792d(str5, c1838bArr3);
                                                            }
                                                        }
                                                        arrayList3.add(new C4349g.C4353d(m11796A, c4353d != null ? c4353d : c4353d4, str7, j14, i5, j12, c1836t, str3, m11791e3, j6, j19, z5, arrayList4));
                                                        j11 = j12 + j14;
                                                        arrayList4 = new ArrayList();
                                                        if (i11 != 0) {
                                                            j6 += j19;
                                                        }
                                                        j10 = j6;
                                                        c4346f2 = c4346f;
                                                        c4349g2 = c4349g;
                                                        c1836t3 = c1836t;
                                                        str9 = str4;
                                                        j14 = 0;
                                                        j12 = j11;
                                                        j19 = -1;
                                                        hashMap4 = hashMap3;
                                                        arrayList5 = arrayList2;
                                                        i2 = i;
                                                        z3 = z7;
                                                        str6 = str2;
                                                        str7 = str6;
                                                        hashMap6 = hashMap2;
                                                        z5 = false;
                                                        str10 = str5;
                                                        j13 = j7;
                                                    } else {
                                                        hashMap = hashMap4;
                                                    }
                                                }
                                            }
                                            hashMap = hashMap4;
                                            arrayList2 = arrayList5;
                                            j3 = j13;
                                            str4 = str11;
                                            i = i2;
                                        }
                                        c4346f2 = c4346f;
                                        c4349g2 = c4349g;
                                        str10 = str5;
                                        z3 = z7;
                                        str9 = str11;
                                        str6 = str2;
                                        hashMap6 = hashMap2;
                                    }
                                }
                            }
                            str8 = str3;
                        }
                        c4346f2 = c4346f;
                        c4349g2 = c4349g;
                        hashMap4 = hashMap;
                        arrayList5 = arrayList2;
                        i2 = i;
                        z3 = z7;
                        str10 = str5;
                        j13 = j3;
                        hashMap6 = hashMap2;
                        str9 = str4;
                        str8 = str3;
                        str6 = str2;
                    }
                    z3 = z7;
                }
            }
        }
        boolean z8 = z3;
        int i12 = i2;
        ArrayList arrayList6 = arrayList5;
        HashMap hashMap8 = hashMap6;
        boolean z9 = false;
        if (c4351b != null) {
            arrayList4.add(c4351b);
        }
        if (j8 != 0) {
            arrayList = arrayList4;
            z9 = true;
        } else {
            arrayList = arrayList4;
        }
        return new C4349g(i12, str, arrayList6, j16, j8, z8, i3, j9, i4, j17, j18, z2, z4, z9, c1836t2, arrayList3, arrayList, c4355f2, hashMap8);
    }

    /* renamed from: q */
    private static boolean m11779q(String str, Pattern pattern, boolean z) {
        Matcher matcher = pattern.matcher(str);
        return matcher.find() ? "YES".equals(matcher.group(1)) : z;
    }

    /* renamed from: r */
    private static double m11778r(String str, Pattern pattern, double d) {
        Matcher matcher = pattern.matcher(str);
        return matcher.find() ? Double.parseDouble((String) C2445f.m17560e(matcher.group(1))) : d;
    }

    /* renamed from: s */
    private static int m11777s(String str, Pattern pattern, int i) {
        Matcher matcher = pattern.matcher(str);
        return matcher.find() ? Integer.parseInt((String) C2445f.m17560e(matcher.group(1))) : i;
    }

    /* renamed from: t */
    private static long m11776t(String str, Pattern pattern, long j) {
        Matcher matcher = pattern.matcher(str);
        return matcher.find() ? Long.parseLong((String) C2445f.m17560e(matcher.group(1))) : j;
    }

    /* renamed from: u */
    private static String m11775u(String str, Pattern pattern, String str2, Map<String, String> map) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            str2 = (String) C2445f.m17560e(matcher.group(1));
        }
        return (map.isEmpty() || str2 == null) ? str2 : m11796A(str2, map);
    }

    /* renamed from: v */
    private static String m11774v(String str, Pattern pattern, Map<String, String> map) {
        return m11775u(str, pattern, null, map);
    }

    /* renamed from: w */
    private static int m11773w(String str, Map<String, String> map) {
        String m11774v = m11774v(str, f16460P, map);
        int i = 0;
        if (TextUtils.isEmpty(m11774v)) {
            return 0;
        }
        String[] m17428N0 = C2476p0.m17428N0(m11774v, ",");
        if (C2476p0.m17367s(m17428N0, "public.accessibility.describes-video")) {
            i = IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED;
        }
        if (C2476p0.m17367s(m17428N0, "public.accessibility.transcribes-spoken-dialog")) {
            i |= 4096;
        }
        if (C2476p0.m17367s(m17428N0, "public.accessibility.describes-music-and-sound")) {
            i |= 1024;
        }
        return C2476p0.m17367s(m17428N0, "public.easy-to-read") ? i | 8192 : i;
    }

    /* renamed from: x */
    private static int m11772x(String str) {
        int i = m11779q(str, f16463S, false) ? 1 : 0;
        if (m11779q(str, f16464T, false)) {
            i |= 2;
        }
        return m11779q(str, f16462R, false) ? i | 4 : i;
    }

    /* renamed from: y */
    private static C4349g.C4355f m11771y(String str) {
        double m11778r = m11778r(str, f16485p, -9.223372036854776E18d);
        long j = -9223372036854775807L;
        long j2 = m11778r == -9.223372036854776E18d ? -9223372036854775807L : (long) (m11778r * 1000000.0d);
        boolean m11779q = m11779q(str, f16486q, false);
        double m11778r2 = m11778r(str, f16488s, -9.223372036854776E18d);
        long j3 = m11778r2 == -9.223372036854776E18d ? -9223372036854775807L : (long) (m11778r2 * 1000000.0d);
        double m11778r3 = m11778r(str, f16489t, -9.223372036854776E18d);
        if (m11778r3 != -9.223372036854776E18d) {
            j = (long) (m11778r3 * 1000000.0d);
        }
        return new C4349g.C4355f(j2, m11779q, j3, j, m11779q(str, f16490u, false));
    }

    /* renamed from: z */
    private static String m11770z(String str, Pattern pattern, Map<String, String> map) {
        String m11774v = m11774v(str, pattern, map);
        if (m11774v != null) {
            return m11774v;
        }
        String pattern2 = pattern.pattern();
        StringBuilder sb = new StringBuilder(String.valueOf(pattern2).length() + 19 + String.valueOf(str).length());
        sb.append("Couldn't match ");
        sb.append(pattern2);
        sb.append(" in ");
        sb.append(str);
        throw new C1852h1(sb.toString());
    }

    @Override // com.google.android.exoplayer2.upstream.C4529h0.AbstractC4530a
    /* renamed from: i */
    public AbstractC4356h mo11193a(Uri uri, InputStream inputStream) {
        String trim;
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        ArrayDeque arrayDeque = new ArrayDeque();
        try {
            if (!m11794b(bufferedReader)) {
                throw new C2268t0("Input does not start with the #EXTM3U header.", uri);
            }
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    C2476p0.m17377n(bufferedReader);
                    throw new C1852h1("Failed to parse the playlist, could not identify any tags.");
                }
                trim = readLine.trim();
                if (!trim.isEmpty()) {
                    if (!trim.startsWith("#EXT-X-STREAM-INF")) {
                        if (trim.startsWith("#EXT-X-TARGETDURATION") || trim.startsWith("#EXT-X-MEDIA-SEQUENCE") || trim.startsWith("#EXTINF") || trim.startsWith("#EXT-X-KEY") || trim.startsWith("#EXT-X-BYTERANGE") || trim.equals("#EXT-X-DISCONTINUITY") || trim.equals("#EXT-X-DISCONTINUITY-SEQUENCE") || trim.equals("#EXT-X-ENDLIST")) {
                            break;
                        }
                        arrayDeque.add(trim);
                    } else {
                        arrayDeque.add(trim);
                        return m11781o(new C4359b(arrayDeque, bufferedReader), uri.toString());
                    }
                }
            }
            arrayDeque.add(trim);
            return m11780p(this.f16496Z, this.f16497a0, new C4359b(arrayDeque, bufferedReader), uri.toString());
        } finally {
            C2476p0.m17377n(bufferedReader);
        }
    }
}
