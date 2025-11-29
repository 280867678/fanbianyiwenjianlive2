package com.google.android.exoplayer2.source.hls.p325v;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import com.google.android.exoplayer2.source.hls.C4406r;
import com.google.android.exoplayer2.source.hls.p325v.C4419f;
import com.google.android.exoplayer2.source.hls.p325v.C4422g;
import com.google.android.exoplayer2.upstream.C4602h0;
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
import p063c.p120j.p121a.p122a.C1876h1;
import p063c.p120j.p121a.p122a.C1880i0;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p128g2.C1860t;
import p063c.p120j.p121a.p122a.p131i2.p138k0.C1977l;
import p063c.p120j.p121a.p122a.p144k2.C2134a;
import p063c.p120j.p121a.p122a.p153m2.C2292t0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2498o0;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p121a.p122a.p167p2.C2509u;
import p063c.p120j.p121a.p122a.p167p2.C2512x;
import p063c.p120j.p184b.p186b.C2775v;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.google.android.exoplayer2.source.hls.v.i */
/* loaded from: classes.dex */
public final class C4430i implements C4602h0.AbstractC4603a<AbstractC4429h> {

    /* renamed from: Z */
    private final C4419f f16669Z;

    /* renamed from: a0 */
    private final C4422g f16670a0;

    /* renamed from: a */
    private static final Pattern f16643a = Pattern.compile("AVERAGE-BANDWIDTH=(\\d+)\\b");

    /* renamed from: b */
    private static final Pattern f16644b = Pattern.compile("VIDEO=\"(.+?)\"");

    /* renamed from: c */
    private static final Pattern f16645c = Pattern.compile("AUDIO=\"(.+?)\"");

    /* renamed from: d */
    private static final Pattern f16646d = Pattern.compile("SUBTITLES=\"(.+?)\"");

    /* renamed from: e */
    private static final Pattern f16647e = Pattern.compile("CLOSED-CAPTIONS=\"(.+?)\"");

    /* renamed from: f */
    private static final Pattern f16648f = Pattern.compile("[^-]BANDWIDTH=(\\d+)\\b");

    /* renamed from: g */
    private static final Pattern f16649g = Pattern.compile("CHANNELS=\"(.+?)\"");

    /* renamed from: h */
    private static final Pattern f16650h = Pattern.compile("CODECS=\"(.+?)\"");

    /* renamed from: i */
    private static final Pattern f16651i = Pattern.compile("RESOLUTION=(\\d+x\\d+)");

    /* renamed from: j */
    private static final Pattern f16652j = Pattern.compile("FRAME-RATE=([\\d\\.]+)\\b");

    /* renamed from: k */
    private static final Pattern f16653k = Pattern.compile("#EXT-X-TARGETDURATION:(\\d+)\\b");

    /* renamed from: l */
    private static final Pattern f16654l = Pattern.compile("DURATION=([\\d\\.]+)\\b");

    /* renamed from: m */
    private static final Pattern f16655m = Pattern.compile("PART-TARGET=([\\d\\.]+)\\b");

    /* renamed from: n */
    private static final Pattern f16656n = Pattern.compile("#EXT-X-VERSION:(\\d+)\\b");

    /* renamed from: o */
    private static final Pattern f16657o = Pattern.compile("#EXT-X-PLAYLIST-TYPE:(.+)\\b");

    /* renamed from: p */
    private static final Pattern f16658p = Pattern.compile("CAN-SKIP-UNTIL=([\\d\\.]+)\\b");

    /* renamed from: q */
    private static final Pattern f16659q = m12703c("CAN-SKIP-DATERANGES");

    /* renamed from: r */
    private static final Pattern f16660r = Pattern.compile("SKIPPED-SEGMENTS=(\\d+)\\b");

    /* renamed from: s */
    private static final Pattern f16661s = Pattern.compile("[:|,]HOLD-BACK=([\\d\\.]+)\\b");

    /* renamed from: t */
    private static final Pattern f16662t = Pattern.compile("PART-HOLD-BACK=([\\d\\.]+)\\b");

    /* renamed from: u */
    private static final Pattern f16663u = m12703c("CAN-BLOCK-RELOAD");

    /* renamed from: v */
    private static final Pattern f16664v = Pattern.compile("#EXT-X-MEDIA-SEQUENCE:(\\d+)\\b");

    /* renamed from: w */
    private static final Pattern f16665w = Pattern.compile("#EXTINF:([\\d\\.]+)\\b");

    /* renamed from: x */
    private static final Pattern f16666x = Pattern.compile("#EXTINF:[\\d\\.]+\\b,(.+)");

    /* renamed from: y */
    private static final Pattern f16667y = Pattern.compile("LAST-MSN=(\\d+)\\b");

    /* renamed from: z */
    private static final Pattern f16668z = Pattern.compile("LAST-PART=(\\d+)\\b");

    /* renamed from: A */
    private static final Pattern f16618A = Pattern.compile("TIME-OFFSET=(-?[\\d\\.]+)\\b");

    /* renamed from: B */
    private static final Pattern f16619B = Pattern.compile("#EXT-X-BYTERANGE:(\\d+(?:@\\d+)?)\\b");

    /* renamed from: C */
    private static final Pattern f16620C = Pattern.compile("BYTERANGE=\"(\\d+(?:@\\d+)?)\\b\"");

    /* renamed from: D */
    private static final Pattern f16621D = Pattern.compile("BYTERANGE-START=(\\d+)\\b");

    /* renamed from: E */
    private static final Pattern f16622E = Pattern.compile("BYTERANGE-LENGTH=(\\d+)\\b");

    /* renamed from: F */
    private static final Pattern f16623F = Pattern.compile("METHOD=(NONE|AES-128|SAMPLE-AES|SAMPLE-AES-CENC|SAMPLE-AES-CTR)\\s*(?:,|$)");

    /* renamed from: G */
    private static final Pattern f16624G = Pattern.compile("KEYFORMAT=\"(.+?)\"");

    /* renamed from: H */
    private static final Pattern f16625H = Pattern.compile("KEYFORMATVERSIONS=\"(.+?)\"");

    /* renamed from: I */
    private static final Pattern f16626I = Pattern.compile("URI=\"(.+?)\"");

    /* renamed from: J */
    private static final Pattern f16627J = Pattern.compile("IV=([^,.*]+)");

    /* renamed from: K */
    private static final Pattern f16628K = Pattern.compile("TYPE=(AUDIO|VIDEO|SUBTITLES|CLOSED-CAPTIONS)");

    /* renamed from: L */
    private static final Pattern f16629L = Pattern.compile("TYPE=(PART|MAP)");

    /* renamed from: M */
    private static final Pattern f16630M = Pattern.compile("LANGUAGE=\"(.+?)\"");

    /* renamed from: N */
    private static final Pattern f16631N = Pattern.compile("NAME=\"(.+?)\"");

    /* renamed from: O */
    private static final Pattern f16632O = Pattern.compile("GROUP-ID=\"(.+?)\"");

    /* renamed from: P */
    private static final Pattern f16633P = Pattern.compile("CHARACTERISTICS=\"(.+?)\"");

    /* renamed from: Q */
    private static final Pattern f16634Q = Pattern.compile("INSTREAM-ID=\"((?:CC|SERVICE)\\d+)\"");

    /* renamed from: R */
    private static final Pattern f16635R = m12703c("AUTOSELECT");

    /* renamed from: S */
    private static final Pattern f16636S = m12703c("DEFAULT");

    /* renamed from: T */
    private static final Pattern f16637T = m12703c("FORCED");

    /* renamed from: U */
    private static final Pattern f16638U = m12703c("INDEPENDENT");

    /* renamed from: V */
    private static final Pattern f16639V = m12703c("GAP");

    /* renamed from: W */
    private static final Pattern f16640W = Pattern.compile("VALUE=\"(.+?)\"");

    /* renamed from: X */
    private static final Pattern f16641X = Pattern.compile("IMPORT=\"(.+?)\"");

    /* renamed from: Y */
    private static final Pattern f16642Y = Pattern.compile("\\{\\$([a-zA-Z0-9\\-_]+)\\}");

    /* renamed from: com.google.android.exoplayer2.source.hls.v.i$a */
    /* loaded from: classes.dex */
    public static final class C4431a extends IOException {
    }

    /* renamed from: com.google.android.exoplayer2.source.hls.v.i$b */
    /* loaded from: classes.dex */
    public static class C4432b {

        /* renamed from: a */
        private final BufferedReader f16671a;

        /* renamed from: b */
        private final Queue<String> f16672b;

        /* renamed from: c */
        private String f16673c;

        public C4432b(Queue<String> queue, BufferedReader bufferedReader) {
            this.f16672b = queue;
            this.f16671a = bufferedReader;
        }

        @EnsuresNonNullIf(expression = {"next"}, result = true)
        /* renamed from: a */
        public boolean m12679a() {
            String trim;
            if (this.f16673c != null) {
                return true;
            }
            if (!this.f16672b.isEmpty()) {
                this.f16673c = (String) C2469f.m18567e(this.f16672b.poll());
                return true;
            }
            do {
                String readLine = this.f16671a.readLine();
                this.f16673c = readLine;
                if (readLine == null) {
                    return false;
                }
                trim = readLine.trim();
                this.f16673c = trim;
            } while (trim.isEmpty());
            return true;
        }

        /* renamed from: b */
        public String m12678b() {
            if (m12679a()) {
                String str = this.f16673c;
                this.f16673c = null;
                return str;
            }
            throw new NoSuchElementException();
        }
    }

    public C4430i() {
        this(C4419f.f16554d, null);
    }

    public C4430i(C4419f c4419f, C4422g c4422g) {
        this.f16669Z = c4419f;
        this.f16670a0 = c4422g;
    }

    /* renamed from: A */
    private static String m12706A(String str, Map<String, String> map) {
        Matcher matcher = f16642Y.matcher(str);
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
    private static int m12705B(BufferedReader bufferedReader, boolean z, int i) {
        while (i != -1 && Character.isWhitespace(i) && (z || !C2500p0.m18377q0(i))) {
            i = bufferedReader.read();
        }
        return i;
    }

    /* renamed from: b */
    private static boolean m12704b(BufferedReader bufferedReader) {
        int read = bufferedReader.read();
        if (read == 239) {
            if (bufferedReader.read() != 187 || bufferedReader.read() != 191) {
                return false;
            }
            read = bufferedReader.read();
        }
        int m12705B = m12705B(bufferedReader, true, read);
        for (int i = 0; i < 7; i++) {
            if (m12705B != "#EXTM3U".charAt(i)) {
                return false;
            }
            m12705B = bufferedReader.read();
        }
        return C2500p0.m18377q0(m12705B(bufferedReader, false, m12705B));
    }

    /* renamed from: c */
    private static Pattern m12703c(String str) {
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
    private static C1860t m12702d(String str, C1860t.C1862b[] c1862bArr) {
        C1860t.C1862b[] c1862bArr2 = new C1860t.C1862b[c1862bArr.length];
        for (int i = 0; i < c1862bArr.length; i++) {
            c1862bArr2[i] = c1862bArr[i].m20658C(null);
        }
        return new C1860t(str, c1862bArr2);
    }

    /* renamed from: e */
    private static String m12701e(long j, String str, String str2) {
        if (str == null) {
            return null;
        }
        return str2 != null ? str2 : Long.toHexString(j);
    }

    /* renamed from: f */
    private static C4419f.C4421b m12700f(ArrayList<C4419f.C4421b> arrayList, String str) {
        for (int i = 0; i < arrayList.size(); i++) {
            C4419f.C4421b c4421b = arrayList.get(i);
            if (str.equals(c4421b.f16572d)) {
                return c4421b;
            }
        }
        return null;
    }

    /* renamed from: g */
    private static C4419f.C4421b m12699g(ArrayList<C4419f.C4421b> arrayList, String str) {
        for (int i = 0; i < arrayList.size(); i++) {
            C4419f.C4421b c4421b = arrayList.get(i);
            if (str.equals(c4421b.f16573e)) {
                return c4421b;
            }
        }
        return null;
    }

    /* renamed from: h */
    private static C4419f.C4421b m12698h(ArrayList<C4419f.C4421b> arrayList, String str) {
        for (int i = 0; i < arrayList.size(); i++) {
            C4419f.C4421b c4421b = arrayList.get(i);
            if (str.equals(c4421b.f16571c)) {
                return c4421b;
            }
        }
        return null;
    }

    /* renamed from: j */
    private static double m12696j(String str, Pattern pattern) {
        return Double.parseDouble(m12680z(str, pattern, Collections.emptyMap()));
    }

    /* renamed from: k */
    private static C1860t.C1862b m12695k(String str, String str2, Map<String, String> map) {
        String m12685u = m12685u(str, f16625H, SdkVersion.MINI_VERSION, map);
        if ("urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed".equals(str2)) {
            String m12680z = m12680z(str, f16626I, map);
            return new C1860t.C1862b(C1880i0.f7980d, "video/mp4", Base64.decode(m12680z.substring(m12680z.indexOf(44)), 0));
        } else if ("com.widevine".equals(str2)) {
            return new C1860t.C1862b(C1880i0.f7980d, "hls", C2500p0.m18391j0(str));
        } else {
            if (!"com.microsoft.playready".equals(str2) || !SdkVersion.MINI_VERSION.equals(m12685u)) {
                return null;
            }
            String m12680z2 = m12680z(str, f16626I, map);
            byte[] decode = Base64.decode(m12680z2.substring(m12680z2.indexOf(44)), 0);
            UUID uuid = C1880i0.f7981e;
            return new C1860t.C1862b(uuid, "video/mp4", C1977l.m20228a(uuid, decode));
        }
    }

    /* renamed from: l */
    private static String m12694l(String str) {
        return ("SAMPLE-AES-CENC".equals(str) || "SAMPLE-AES-CTR".equals(str)) ? "cenc" : "cbcs";
    }

    /* renamed from: m */
    private static int m12693m(String str, Pattern pattern) {
        return Integer.parseInt(m12680z(str, pattern, Collections.emptyMap()));
    }

    /* renamed from: n */
    private static long m12692n(String str, Pattern pattern) {
        return Long.parseLong(m12680z(str, pattern, Collections.emptyMap()));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.List] */
    /* renamed from: o */
    private static C4419f m12691o(C4432b c4432b, String str) {
        Uri uri;
        char c;
        C2545v0 c2545v0;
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
        String m12706A;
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
            if (!c4432b.m12679a()) {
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
                    C4419f.C4421b c4421b = (C4419f.C4421b) arrayList11.get(i5);
                    if (hashSet.add(c4421b.f16569a)) {
                        C2469f.m18566f(c4421b.f16570b.f10694j == null);
                        arrayList26.add(c4421b.m12716a(c4421b.f16570b.m18052n().m18026X(new C2134a(new C4406r(null, null, (List) C2469f.m18567e((ArrayList) hashMap4.get(c4421b.f16569a))))).m18045E()));
                    }
                    i5++;
                }
                ArrayList arrayList27 = null;
                C2545v0 c2545v02 = null;
                int i6 = 0;
                while (i6 < arrayList19.size()) {
                    ArrayList arrayList28 = arrayList19;
                    String str7 = (String) arrayList28.get(i6);
                    String m12680z = m12680z(str7, f16632O, hashMap3);
                    String m12680z2 = m12680z(str7, f16631N, hashMap3);
                    C2545v0.C2547b c2547b = new C2545v0.C2547b();
                    StringBuilder sb = new StringBuilder(String.valueOf(m12680z).length() + 1 + String.valueOf(m12680z2).length());
                    sb.append(m12680z);
                    sb.append(":");
                    sb.append(m12680z2);
                    C2545v0.C2547b m18028V = c2547b.m18031S(sb.toString()).m18029U(m12680z2).m18039K(str6).m18010g0(m12682x(str7)).m18018c0(m12683w(str7, hashMap3)).m18028V(m12684v(str7, f16630M, hashMap3));
                    String m12684v = m12684v(str7, f16626I, hashMap3);
                    Uri m18466d = m12684v == null ? uri : C2498o0.m18466d(str, m12684v);
                    arrayList19 = arrayList28;
                    String str8 = str6;
                    C2134a c2134a = new C2134a(new C4406r(m12680z, m12680z2, Collections.emptyList()));
                    String m12680z3 = m12680z(str7, f16628K, hashMap3);
                    m12680z3.hashCode();
                    switch (m12680z3.hashCode()) {
                        case -959297733:
                            if (m12680z3.equals("SUBTITLES")) {
                                c = 0;
                                break;
                            }
                            c = 65535;
                            break;
                        case -333210994:
                            if (m12680z3.equals("CLOSED-CAPTIONS")) {
                                c = 1;
                                break;
                            }
                            c = 65535;
                            break;
                        case 62628790:
                            if (m12680z3.equals("AUDIO")) {
                                c = 2;
                                break;
                            }
                            c = 65535;
                            break;
                        case 81665115:
                            if (m12680z3.equals("VIDEO")) {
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
                            c2545v0 = c2545v02;
                            arrayList = arrayList21;
                            arrayList2 = arrayList20;
                            C4419f.C4421b m12699g = m12699g(arrayList11, m12680z);
                            if (m12699g != null) {
                                String m18444J = C2500p0.m18444J(m12699g.f16570b.f10693i, 3);
                                m18028V.m18041I(m18444J);
                                str2 = C2512x.m18288g(m18444J);
                            } else {
                                str2 = null;
                            }
                            if (str2 == null) {
                                str2 = "text/vtt";
                            }
                            m18028V.m18014e0(str2).m18026X(c2134a);
                            if (m18466d == null) {
                                arrayList3 = arrayList22;
                                C2509u.m18303h("HlsPlaylistParser", "EXT-X-MEDIA tag with missing mandatory URI attribute: skipping");
                                break;
                            } else {
                                arrayList3 = arrayList22;
                                arrayList3.add(new C4419f.C4420a(m18466d, m18028V.m18045E(), m12680z, m12680z2));
                                break;
                            }
                        case 1:
                            c2545v0 = c2545v02;
                            arrayList = arrayList21;
                            arrayList2 = arrayList20;
                            String m12680z4 = m12680z(str7, f16634Q, hashMap3);
                            if (m12680z4.startsWith("CC")) {
                                parseInt = Integer.parseInt(m12680z4.substring(2));
                                str3 = "application/cea-608";
                            } else {
                                parseInt = Integer.parseInt(m12680z4.substring(7));
                                str3 = "application/cea-708";
                            }
                            if (arrayList27 == null) {
                                arrayList27 = new ArrayList();
                            }
                            m18028V.m18014e0(str3).m18044F(parseInt);
                            arrayList27.add(m18028V.m18045E());
                            arrayList3 = arrayList22;
                            break;
                        case 2:
                            arrayList2 = arrayList20;
                            C4419f.C4421b m12700f = m12700f(arrayList11, m12680z);
                            if (m12700f != null) {
                                c2545v0 = c2545v02;
                                String m18444J2 = C2500p0.m18444J(m12700f.f16570b.f10693i, 1);
                                m18028V.m18041I(m18444J2);
                                str4 = C2512x.m18288g(m18444J2);
                            } else {
                                c2545v0 = c2545v02;
                                str4 = null;
                            }
                            String m12684v2 = m12684v(str7, f16649g, hashMap3);
                            if (m12684v2 != null) {
                                m18028V.m18042H(Integer.parseInt(C2500p0.m18433O0(m12684v2, "/")[0]));
                                if ("audio/eac3".equals(str4) && m12684v2.endsWith("/JOC")) {
                                    str4 = "audio/eac3-joc";
                                }
                            }
                            m18028V.m18014e0(str4);
                            if (m18466d != null) {
                                m18028V.m18026X(c2134a);
                                arrayList = arrayList21;
                                arrayList.add(new C4419f.C4420a(m18466d, m18028V.m18045E(), m12680z, m12680z2));
                            } else {
                                arrayList = arrayList21;
                                if (m12700f != null) {
                                    c2545v0 = m18028V.m18045E();
                                }
                            }
                            arrayList3 = arrayList22;
                            break;
                        case 3:
                            C4419f.C4421b m12698h = m12698h(arrayList11, m12680z);
                            if (m12698h != null) {
                                C2545v0 c2545v03 = m12698h.f16570b;
                                String m18444J3 = C2500p0.m18444J(c2545v03.f10693i, 2);
                                m18028V.m18041I(m18444J3).m18014e0(C2512x.m18288g(m18444J3)).m18004j0(c2545v03.f10701q).m18033Q(c2545v03.f10702r).m18034P(c2545v03.f10703s);
                            }
                            if (m18466d != null) {
                                m18028V.m18026X(c2134a);
                                arrayList2 = arrayList20;
                                arrayList2.add(new C4419f.C4420a(m18466d, m18028V.m18045E(), m12680z, m12680z2));
                                c2545v0 = c2545v02;
                                arrayList3 = arrayList22;
                                arrayList = arrayList21;
                                break;
                            }
                        default:
                            c2545v0 = c2545v02;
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
                    c2545v02 = c2545v0;
                    uri = null;
                }
                return new C4419f(str, arrayList24, arrayList26, arrayList20, arrayList21, arrayList22, arrayList23, c2545v02, z3 ? Collections.emptyList() : arrayList27, z4, hashMap3, arrayList25);
            }
            String m12678b = c4432b.m12678b();
            if (m12678b.startsWith("#EXT")) {
                arrayList18.add(m12678b);
            }
            boolean startsWith = m12678b.startsWith("#EXT-X-I-FRAME-STREAM-INF");
            boolean z5 = z2;
            if (m12678b.startsWith("#EXT-X-DEFINE")) {
                hashMap3.put(m12680z(m12678b, f16631N, hashMap3), m12680z(m12678b, f16640W, hashMap3));
            } else {
                if (m12678b.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                    hashMap = hashMap2;
                    arrayList10 = arrayList16;
                    arrayList9 = arrayList12;
                    arrayList8 = arrayList13;
                    arrayList7 = arrayList14;
                    arrayList5 = arrayList15;
                    arrayList6 = arrayList18;
                    arrayList4 = arrayList17;
                    z2 = true;
                } else if (m12678b.startsWith("#EXT-X-MEDIA")) {
                    arrayList16.add(m12678b);
                } else if (m12678b.startsWith("#EXT-X-SESSION-KEY")) {
                    C1860t.C1862b m12695k = m12695k(m12678b, m12685u(m12678b, f16624G, "identity", hashMap3), hashMap3);
                    if (m12695k != null) {
                        arrayList17.add(new C1860t(m12694l(m12680z(m12678b, f16623F, hashMap3)), m12695k));
                    }
                } else if (m12678b.startsWith("#EXT-X-STREAM-INF") || startsWith) {
                    boolean contains = z3 | m12678b.contains("CLOSED-CAPTIONS=NONE");
                    if (startsWith) {
                        i = 16384;
                        z = contains;
                    } else {
                        z = contains;
                        i = 0;
                    }
                    int m12693m = m12693m(m12678b, f16648f);
                    arrayList4 = arrayList17;
                    arrayList5 = arrayList15;
                    int m12687s = m12687s(m12678b, f16643a, -1);
                    String m12684v3 = m12684v(m12678b, f16650h, hashMap3);
                    arrayList6 = arrayList18;
                    String m12684v4 = m12684v(m12678b, f16651i, hashMap3);
                    arrayList7 = arrayList14;
                    if (m12684v4 != null) {
                        String[] m18435N0 = C2500p0.m18435N0(m12684v4, "x");
                        int parseInt2 = Integer.parseInt(m18435N0[0]);
                        int parseInt3 = Integer.parseInt(m18435N0[1]);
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
                    String m12684v5 = m12684v(m12678b, f16652j, hashMap3);
                    if (m12684v5 != null) {
                        arrayList9 = arrayList12;
                        f = Float.parseFloat(m12684v5);
                    } else {
                        arrayList9 = arrayList12;
                        f = -1.0f;
                    }
                    String m12684v6 = m12684v(m12678b, f16644b, hashMap3);
                    arrayList10 = arrayList16;
                    String m12684v7 = m12684v(m12678b, f16645c, hashMap3);
                    HashMap hashMap5 = hashMap2;
                    String m12684v8 = m12684v(m12678b, f16646d, hashMap3);
                    String m12684v9 = m12684v(m12678b, f16647e, hashMap3);
                    if (startsWith) {
                        m12706A = m12680z(m12678b, f16626I, hashMap3);
                    } else if (!c4432b.m12679a()) {
                        throw new C1876h1("#EXT-X-STREAM-INF must be followed by another line");
                    } else {
                        m12706A = m12706A(c4432b.m12678b(), hashMap3);
                    }
                    Uri m18466d2 = C2498o0.m18466d(str5, m12706A);
                    arrayList11.add(new C4419f.C4421b(m18466d2, new C2545v0.C2547b().m18032R(arrayList11.size()).m18039K(str6).m18041I(m12684v3).m18043G(m12687s).m18024Z(m12693m).m18004j0(i2).m18033Q(i3).m18034P(f).m18018c0(i).m18045E(), m12684v6, m12684v7, m12684v8, m12684v9));
                    hashMap = hashMap5;
                    ArrayList arrayList29 = (ArrayList) hashMap.get(m18466d2);
                    if (arrayList29 == null) {
                        arrayList29 = new ArrayList();
                        hashMap.put(m18466d2, arrayList29);
                    }
                    arrayList29.add(new C4406r.C4408b(m12687s, m12693m, m12684v6, m12684v7, m12684v8, m12684v9));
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
    private static C4422g m12690p(C4419f c4419f, C4422g c4422g, C4432b c4432b, String str) {
        ArrayList arrayList;
        long j;
        long j2;
        String m12680z;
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
        C1860t c1860t;
        C4419f c4419f2 = c4419f;
        C4422g c4422g2 = c4422g;
        boolean z = c4419f2.f16617c;
        HashMap hashMap4 = new HashMap();
        HashMap hashMap5 = new HashMap();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        HashMap hashMap6 = new HashMap();
        ArrayList arrayList5 = new ArrayList();
        C4422g.C4428f c4428f = new C4422g.C4428f(-9223372036854775807L, false, -9223372036854775807L, -9223372036854775807L, false);
        TreeMap treeMap = new TreeMap();
        String str6 = "";
        boolean z2 = z;
        C4422g.C4428f c4428f2 = c4428f;
        String str7 = str6;
        String str8 = null;
        String str9 = null;
        C1860t c1860t2 = null;
        C1860t c1860t3 = null;
        C4422g.C4424b c4424b = null;
        String str10 = null;
        C4422g.C4426d c4426d = null;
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
        while (c4432b.m12679a()) {
            String m12678b = c4432b.m12678b();
            if (m12678b.startsWith("#EXT")) {
                arrayList5.add(m12678b);
            }
            if (m12678b.startsWith("#EXT-X-PLAYLIST-TYPE")) {
                String m12680z2 = m12680z(m12678b, f16657o, hashMap4);
                if ("VOD".equals(m12680z2)) {
                    i2 = 1;
                } else if ("EVENT".equals(m12680z2)) {
                    i2 = 2;
                }
            } else if (m12678b.equals("#EXT-X-I-FRAMES-ONLY")) {
                z6 = true;
            } else if (m12678b.startsWith("#EXT-X-START")) {
                j16 = (long) (m12696j(m12678b, f16618A) * 1000000.0d);
            } else if (m12678b.startsWith("#EXT-X-SERVER-CONTROL")) {
                c4428f2 = m12681y(m12678b);
            } else if (m12678b.startsWith("#EXT-X-PART-INF")) {
                j18 = (long) (m12696j(m12678b, f16655m) * 1000000.0d);
            } else {
                boolean z7 = z3;
                if (m12678b.startsWith("#EXT-X-MAP")) {
                    String m12680z3 = m12680z(m12678b, f16626I, hashMap4);
                    String m12684v = m12684v(m12678b, f16620C, hashMap4);
                    if (m12684v != null) {
                        String[] m18435N0 = C2500p0.m18435N0(m12684v, "@");
                        long parseLong = Long.parseLong(m18435N0[0]);
                        if (m18435N0.length > 1) {
                            j2 = parseLong;
                            j = Long.parseLong(m18435N0[1]);
                        } else {
                            j2 = parseLong;
                            j = j10;
                        }
                    } else {
                        j = j10;
                        j2 = j19;
                    }
                    if (str8 != null && str9 == null) {
                        throw new C1876h1("The encryption IV attribute must be present when an initialization segment is encrypted with METHOD=AES-128.");
                    }
                    c4426d = new C4422g.C4426d(m12680z3, j, j2, str8, str9);
                    j10 = 0;
                    z3 = z7;
                    j19 = -1;
                } else {
                    if (m12678b.startsWith("#EXT-X-TARGETDURATION")) {
                        j17 = 1000000 * m12693m(m12678b, f16653k);
                    } else if (m12678b.startsWith("#EXT-X-MEDIA-SEQUENCE")) {
                        j13 = m12692n(m12678b, f16664v);
                        j9 = j13;
                    } else if (m12678b.startsWith("#EXT-X-VERSION")) {
                        i4 = m12693m(m12678b, f16656n);
                    } else {
                        if (m12678b.startsWith("#EXT-X-DEFINE")) {
                            String m12684v2 = m12684v(m12678b, f16641X, hashMap4);
                            if (m12684v2 != null) {
                                m12680z = c4419f2.f16563m.get(m12684v2);
                            } else {
                                m12684v2 = m12680z(m12678b, f16631N, hashMap4);
                                m12680z = m12680z(m12678b, f16640W, hashMap4);
                            }
                            hashMap4.put(m12684v2, m12680z);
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
                            if (m12678b.startsWith("#EXTINF")) {
                                str3 = str8;
                                str7 = m12685u(m12678b, f16666x, str6, hashMap4);
                                j14 = (long) (m12696j(m12678b, f16665w) * 1000000.0d);
                                z3 = z7;
                                str9 = str9;
                            } else {
                                str3 = str8;
                                String str11 = str9;
                                if (m12678b.startsWith("#EXT-X-SKIP")) {
                                    int m12693m = m12693m(m12678b, f16660r);
                                    C2469f.m18566f(c4422g2 != null && arrayList3.isEmpty());
                                    int i6 = (int) (j9 - ((C4422g) C2500p0.m18394i(c4422g)).f16580i);
                                    int i7 = m12693m + i6;
                                    if (i6 < 0 || i7 > c4422g2.f16587p.size()) {
                                        throw new C4431a();
                                    }
                                    str2 = str6;
                                    String str12 = str3;
                                    long j20 = j12;
                                    str9 = str11;
                                    while (i6 < i7) {
                                        C4422g.C4426d c4426d2 = c4422g2.f16587p.get(i6);
                                        String str13 = str9;
                                        HashMap hashMap7 = hashMap6;
                                        if (j9 != c4422g2.f16580i) {
                                            c4426d2 = c4426d2.m12708b(j20, (c4422g2.f16579h - i3) + c4426d2.f16602d);
                                        }
                                        arrayList3.add(c4426d2);
                                        j20 += c4426d2.f16601c;
                                        long j21 = c4426d2.f16608j;
                                        if (j21 != -1) {
                                            j10 = c4426d2.f16607i + j21;
                                        }
                                        int i8 = c4426d2.f16602d;
                                        C4422g.C4426d c4426d3 = c4426d2.f16600b;
                                        C1860t c1860t4 = c4426d2.f16604f;
                                        String str14 = c4426d2.f16605g;
                                        String str15 = c4426d2.f16606h;
                                        String str16 = (str15 == null || !str15.equals(Long.toHexString(j13))) ? c4426d2.f16606h : str13;
                                        j13++;
                                        i6++;
                                        c4422g2 = c4422g;
                                        j11 = j20;
                                        str12 = str14;
                                        i5 = i8;
                                        c4426d = c4426d3;
                                        hashMap6 = hashMap7;
                                        c1860t3 = c1860t4;
                                        str9 = str16;
                                    }
                                    c4419f2 = c4419f;
                                    c4422g2 = c4422g;
                                    j12 = j20;
                                    str8 = str12;
                                    z3 = z7;
                                    str6 = str2;
                                } else {
                                    str2 = str6;
                                    hashMap2 = hashMap6;
                                    if (m12678b.startsWith("#EXT-X-KEY")) {
                                        String m12680z4 = m12680z(m12678b, f16623F, hashMap4);
                                        String m12685u = m12685u(m12678b, f16624G, "identity", hashMap4);
                                        if ("NONE".equals(m12680z4)) {
                                            treeMap.clear();
                                            str8 = null;
                                            str9 = null;
                                            c1860t3 = null;
                                        } else {
                                            String m12684v3 = m12684v(m12678b, f16627J, hashMap4);
                                            if ("identity".equals(m12685u)) {
                                                if ("AES-128".equals(m12680z4)) {
                                                    str8 = m12680z(m12678b, f16626I, hashMap4);
                                                    str9 = m12684v3;
                                                }
                                                str9 = m12684v3;
                                                str8 = null;
                                            } else {
                                                String str17 = str10;
                                                str10 = str17 == null ? m12694l(m12680z4) : str17;
                                                C1860t.C1862b m12695k = m12695k(m12678b, m12685u, hashMap4);
                                                if (m12695k != null) {
                                                    treeMap.put(m12685u, m12695k);
                                                    str9 = m12684v3;
                                                    str8 = null;
                                                    c1860t3 = null;
                                                }
                                                str9 = m12684v3;
                                                str8 = null;
                                            }
                                        }
                                        c4419f2 = c4419f;
                                        c4422g2 = c4422g;
                                        z3 = z7;
                                        str6 = str2;
                                        hashMap6 = hashMap2;
                                    } else {
                                        str5 = str10;
                                        if (m12678b.startsWith("#EXT-X-BYTERANGE")) {
                                            String[] m18435N02 = C2500p0.m18435N0(m12680z(m12678b, f16619B, hashMap4), "@");
                                            j19 = Long.parseLong(m18435N02[0]);
                                            if (m18435N02.length > 1) {
                                                j10 = Long.parseLong(m18435N02[1]);
                                            }
                                        } else if (m12678b.startsWith("#EXT-X-DISCONTINUITY-SEQUENCE")) {
                                            i3 = Integer.parseInt(m12678b.substring(m12678b.indexOf(58) + 1));
                                            c4419f2 = c4419f;
                                            c4422g2 = c4422g;
                                            str10 = str5;
                                            str9 = str11;
                                            str6 = str2;
                                            hashMap6 = hashMap2;
                                            z3 = true;
                                        } else if (m12678b.equals("#EXT-X-DISCONTINUITY")) {
                                            i5++;
                                        } else {
                                            if (m12678b.startsWith("#EXT-X-PROGRAM-DATE-TIME")) {
                                                if (j8 == 0) {
                                                    j8 = C1880i0.m20606c(C2500p0.m18455D0(m12678b.substring(m12678b.indexOf(58) + 1))) - j12;
                                                }
                                            } else if (m12678b.equals("#EXT-X-GAP")) {
                                                c4419f2 = c4419f;
                                                c4422g2 = c4422g;
                                                str10 = str5;
                                                z3 = z7;
                                                str9 = str11;
                                                str6 = str2;
                                                hashMap6 = hashMap2;
                                                z5 = true;
                                            } else if (m12678b.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                                                c4419f2 = c4419f;
                                                c4422g2 = c4422g;
                                                str10 = str5;
                                                z3 = z7;
                                                str9 = str11;
                                                str6 = str2;
                                                hashMap6 = hashMap2;
                                                z2 = true;
                                            } else if (m12678b.equals("#EXT-X-ENDLIST")) {
                                                c4419f2 = c4419f;
                                                c4422g2 = c4422g;
                                                str10 = str5;
                                                z3 = z7;
                                                str9 = str11;
                                                str6 = str2;
                                                hashMap6 = hashMap2;
                                                z4 = true;
                                            } else if (m12678b.startsWith("#EXT-X-RENDITION-REPORT")) {
                                                long m12686t = m12686t(m12678b, f16667y, (j9 + arrayList3.size()) - (arrayList4.isEmpty() ? 1L : 0L));
                                                int m12687s = m12687s(m12678b, f16668z, j18 != -9223372036854775807L ? (arrayList4.isEmpty() ? ((C4422g.C4426d) C2775v.m17142b(arrayList3)).f16598m : arrayList4).size() - 1 : -1);
                                                Uri parse = Uri.parse(C2498o0.m18467c(str, m12680z(m12678b, f16626I, hashMap4)));
                                                hashMap2.put(parse, new C4422g.C4425c(parse, m12686t, m12687s));
                                            } else if (m12678b.startsWith("#EXT-X-PRELOAD-HINT")) {
                                                C4422g.C4424b c4424b2 = c4424b;
                                                if (c4424b2 == null && "PART".equals(m12680z(m12678b, f16629L, hashMap4))) {
                                                    String m12680z5 = m12680z(m12678b, f16626I, hashMap4);
                                                    long m12686t2 = m12686t(m12678b, f16621D, -1L);
                                                    long m12686t3 = m12686t(m12678b, f16622E, -1L);
                                                    long j22 = j13;
                                                    str4 = str11;
                                                    String m12701e = m12701e(j22, str3, str4);
                                                    if (c1860t3 != null || treeMap.isEmpty()) {
                                                        hashMap2 = hashMap2;
                                                    } else {
                                                        hashMap2 = hashMap2;
                                                        C1860t.C1862b[] c1862bArr = (C1860t.C1862b[]) treeMap.values().toArray(new C1860t.C1862b[0]);
                                                        C1860t c1860t5 = new C1860t(str5, c1862bArr);
                                                        if (c1860t2 == null) {
                                                            c1860t2 = m12702d(str5, c1862bArr);
                                                        }
                                                        c1860t3 = c1860t5;
                                                    }
                                                    int i9 = (m12686t2 > (-1L) ? 1 : (m12686t2 == (-1L) ? 0 : -1));
                                                    if (i9 == 0 || m12686t3 != -1) {
                                                        c4424b = new C4422g.C4424b(m12680z5, c4426d, 0L, i5, j11, c1860t3, str3, m12701e, i9 != 0 ? m12686t2 : 0L, m12686t3, false, false, true);
                                                    } else {
                                                        c4424b = c4424b2;
                                                    }
                                                    c4419f2 = c4419f;
                                                    c4422g2 = c4422g;
                                                    str10 = str5;
                                                    j13 = j22;
                                                    z3 = z7;
                                                    hashMap6 = hashMap2;
                                                    str9 = str4;
                                                    str8 = str3;
                                                    str6 = str2;
                                                } else {
                                                    hashMap2 = hashMap2;
                                                    c4424b = c4424b2;
                                                }
                                            } else {
                                                hashMap2 = hashMap2;
                                                C4422g.C4424b c4424b3 = c4424b;
                                                j3 = j13;
                                                str4 = str11;
                                                if (m12678b.startsWith("#EXT-X-PART")) {
                                                    String m12701e2 = m12701e(j3, str3, str4);
                                                    String m12680z6 = m12680z(m12678b, f16626I, hashMap4);
                                                    c4424b = c4424b3;
                                                    long m12696j = (long) (m12696j(m12678b, f16654l) * 1000000.0d);
                                                    arrayList2 = arrayList5;
                                                    i = i2;
                                                    boolean m12689q = m12689q(m12678b, f16638U, false) | (z2 && arrayList4.isEmpty());
                                                    boolean m12689q2 = m12689q(m12678b, f16639V, false);
                                                    String m12684v4 = m12684v(m12678b, f16620C, hashMap4);
                                                    if (m12684v4 != null) {
                                                        String[] m18435N03 = C2500p0.m18435N0(m12684v4, "@");
                                                        long parseLong2 = Long.parseLong(m18435N03[0]);
                                                        if (m18435N03.length > 1) {
                                                            j15 = Long.parseLong(m18435N03[1]);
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
                                                    if (c1860t3 == null && !treeMap.isEmpty()) {
                                                        C1860t.C1862b[] c1862bArr2 = (C1860t.C1862b[]) treeMap.values().toArray(new C1860t.C1862b[0]);
                                                        C1860t c1860t6 = new C1860t(str5, c1862bArr2);
                                                        if (c1860t2 == null) {
                                                            c1860t2 = m12702d(str5, c1862bArr2);
                                                        }
                                                        c1860t3 = c1860t6;
                                                    }
                                                    arrayList4.add(new C4422g.C4424b(m12680z6, c4426d, m12696j, i5, j11, c1860t3, str3, m12701e2, j15, j5, m12689q2, m12689q, false));
                                                    j11 += m12696j;
                                                    if (i10 != 0) {
                                                        j15 += j5;
                                                    }
                                                    c4419f2 = c4419f;
                                                    c4422g2 = c4422g;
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
                                                    c4424b = c4424b3;
                                                    i = i2;
                                                    arrayList2 = arrayList5;
                                                    if (!m12678b.startsWith("#")) {
                                                        String m12701e3 = m12701e(j3, str3, str4);
                                                        long j23 = j3 + 1;
                                                        String m12706A = m12706A(m12678b, hashMap4);
                                                        C4422g.C4426d c4426d4 = (C4422g.C4426d) hashMap5.get(m12706A);
                                                        int i11 = (j19 > (-1L) ? 1 : (j19 == (-1L) ? 0 : -1));
                                                        if (i11 == 0) {
                                                            j6 = 0;
                                                        } else {
                                                            if (z6 && c4426d == null && c4426d4 == null) {
                                                                c4426d4 = new C4422g.C4426d(m12706A, 0L, j10, null, null);
                                                                hashMap5.put(m12706A, c4426d4);
                                                            }
                                                            j6 = j10;
                                                        }
                                                        if (c1860t3 != null || treeMap.isEmpty()) {
                                                            j7 = j23;
                                                            hashMap3 = hashMap4;
                                                            c1860t = c1860t3;
                                                        } else {
                                                            j7 = j23;
                                                            hashMap3 = hashMap4;
                                                            C1860t.C1862b[] c1862bArr3 = (C1860t.C1862b[]) treeMap.values().toArray(new C1860t.C1862b[0]);
                                                            c1860t = new C1860t(str5, c1862bArr3);
                                                            if (c1860t2 == null) {
                                                                c1860t2 = m12702d(str5, c1862bArr3);
                                                            }
                                                        }
                                                        arrayList3.add(new C4422g.C4426d(m12706A, c4426d != null ? c4426d : c4426d4, str7, j14, i5, j12, c1860t, str3, m12701e3, j6, j19, z5, arrayList4));
                                                        j11 = j12 + j14;
                                                        arrayList4 = new ArrayList();
                                                        if (i11 != 0) {
                                                            j6 += j19;
                                                        }
                                                        j10 = j6;
                                                        c4419f2 = c4419f;
                                                        c4422g2 = c4422g;
                                                        c1860t3 = c1860t;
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
                                        c4419f2 = c4419f;
                                        c4422g2 = c4422g;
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
                        c4419f2 = c4419f;
                        c4422g2 = c4422g;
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
        if (c4424b != null) {
            arrayList4.add(c4424b);
        }
        if (j8 != 0) {
            arrayList = arrayList4;
            z9 = true;
        } else {
            arrayList = arrayList4;
        }
        return new C4422g(i12, str, arrayList6, j16, j8, z8, i3, j9, i4, j17, j18, z2, z4, z9, c1860t2, arrayList3, arrayList, c4428f2, hashMap8);
    }

    /* renamed from: q */
    private static boolean m12689q(String str, Pattern pattern, boolean z) {
        Matcher matcher = pattern.matcher(str);
        return matcher.find() ? "YES".equals(matcher.group(1)) : z;
    }

    /* renamed from: r */
    private static double m12688r(String str, Pattern pattern, double d) {
        Matcher matcher = pattern.matcher(str);
        return matcher.find() ? Double.parseDouble((String) C2469f.m18567e(matcher.group(1))) : d;
    }

    /* renamed from: s */
    private static int m12687s(String str, Pattern pattern, int i) {
        Matcher matcher = pattern.matcher(str);
        return matcher.find() ? Integer.parseInt((String) C2469f.m18567e(matcher.group(1))) : i;
    }

    /* renamed from: t */
    private static long m12686t(String str, Pattern pattern, long j) {
        Matcher matcher = pattern.matcher(str);
        return matcher.find() ? Long.parseLong((String) C2469f.m18567e(matcher.group(1))) : j;
    }

    /* renamed from: u */
    private static String m12685u(String str, Pattern pattern, String str2, Map<String, String> map) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            str2 = (String) C2469f.m18567e(matcher.group(1));
        }
        return (map.isEmpty() || str2 == null) ? str2 : m12706A(str2, map);
    }

    /* renamed from: v */
    private static String m12684v(String str, Pattern pattern, Map<String, String> map) {
        return m12685u(str, pattern, null, map);
    }

    /* renamed from: w */
    private static int m12683w(String str, Map<String, String> map) {
        String m12684v = m12684v(str, f16633P, map);
        int i = 0;
        if (TextUtils.isEmpty(m12684v)) {
            return 0;
        }
        String[] m18435N0 = C2500p0.m18435N0(m12684v, ",");
        if (C2500p0.m18374s(m18435N0, "public.accessibility.describes-video")) {
            i = IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED;
        }
        if (C2500p0.m18374s(m18435N0, "public.accessibility.transcribes-spoken-dialog")) {
            i |= 4096;
        }
        if (C2500p0.m18374s(m18435N0, "public.accessibility.describes-music-and-sound")) {
            i |= 1024;
        }
        return C2500p0.m18374s(m18435N0, "public.easy-to-read") ? i | 8192 : i;
    }

    /* renamed from: x */
    private static int m12682x(String str) {
        int i = m12689q(str, f16636S, false) ? 1 : 0;
        if (m12689q(str, f16637T, false)) {
            i |= 2;
        }
        return m12689q(str, f16635R, false) ? i | 4 : i;
    }

    /* renamed from: y */
    private static C4422g.C4428f m12681y(String str) {
        double m12688r = m12688r(str, f16658p, -9.223372036854776E18d);
        long j = -9223372036854775807L;
        long j2 = m12688r == -9.223372036854776E18d ? -9223372036854775807L : (long) (m12688r * 1000000.0d);
        boolean m12689q = m12689q(str, f16659q, false);
        double m12688r2 = m12688r(str, f16661s, -9.223372036854776E18d);
        long j3 = m12688r2 == -9.223372036854776E18d ? -9223372036854775807L : (long) (m12688r2 * 1000000.0d);
        double m12688r3 = m12688r(str, f16662t, -9.223372036854776E18d);
        if (m12688r3 != -9.223372036854776E18d) {
            j = (long) (m12688r3 * 1000000.0d);
        }
        return new C4422g.C4428f(j2, m12689q, j3, j, m12689q(str, f16663u, false));
    }

    /* renamed from: z */
    private static String m12680z(String str, Pattern pattern, Map<String, String> map) {
        String m12684v = m12684v(str, pattern, map);
        if (m12684v != null) {
            return m12684v;
        }
        String pattern2 = pattern.pattern();
        StringBuilder sb = new StringBuilder(String.valueOf(pattern2).length() + 19 + String.valueOf(str).length());
        sb.append("Couldn't match ");
        sb.append(pattern2);
        sb.append(" in ");
        sb.append(str);
        throw new C1876h1(sb.toString());
    }

    @Override // com.google.android.exoplayer2.upstream.C4602h0.AbstractC4603a
    /* renamed from: i */
    public AbstractC4429h mo12103a(Uri uri, InputStream inputStream) {
        String trim;
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        ArrayDeque arrayDeque = new ArrayDeque();
        try {
            if (!m12704b(bufferedReader)) {
                throw new C2292t0("Input does not start with the #EXTM3U header.", uri);
            }
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    C2500p0.m18384n(bufferedReader);
                    throw new C1876h1("Failed to parse the playlist, could not identify any tags.");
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
                        return m12691o(new C4432b(arrayDeque, bufferedReader), uri.toString());
                    }
                }
            }
            arrayDeque.add(trim);
            return m12690p(this.f16669Z, this.f16670a0, new C4432b(arrayDeque, bufferedReader), uri.toString());
        } finally {
            C2500p0.m18384n(bufferedReader);
        }
    }
}
