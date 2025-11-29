package com.google.android.exoplayer2.source.hls.p321v;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import com.google.android.exoplayer2.source.hls.C4311r;
import com.google.android.exoplayer2.source.hls.p321v.C4324f;
import com.google.android.exoplayer2.source.hls.p321v.C4327g;
import com.google.android.exoplayer2.upstream.C4507h0;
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
import p063c.p118i.p119a.p120a.C1834h1;
import p063c.p118i.p119a.p120a.C1838i0;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p126g2.C1818t;
import p063c.p118i.p119a.p120a.p129i2.p136k0.C1935l;
import p063c.p118i.p119a.p120a.p142k2.C2092a;
import p063c.p118i.p119a.p120a.p151m2.C2250t0;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2456o0;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p119a.p120a.p165p2.C2467u;
import p063c.p118i.p119a.p120a.p165p2.C2470x;
import p063c.p118i.p182b.p184b.C2733v;
import p485tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.google.android.exoplayer2.source.hls.v.i */
/* loaded from: classes.dex */
public final class C4335i implements C4507h0.AbstractC4508a<AbstractC4334h> {

    /* renamed from: Z */
    private final C4324f f16483Z;

    /* renamed from: a0 */
    private final C4327g f16484a0;

    /* renamed from: a */
    private static final Pattern f16457a = Pattern.compile("AVERAGE-BANDWIDTH=(\\d+)\\b");

    /* renamed from: b */
    private static final Pattern f16458b = Pattern.compile("VIDEO=\"(.+?)\"");

    /* renamed from: c */
    private static final Pattern f16459c = Pattern.compile("AUDIO=\"(.+?)\"");

    /* renamed from: d */
    private static final Pattern f16460d = Pattern.compile("SUBTITLES=\"(.+?)\"");

    /* renamed from: e */
    private static final Pattern f16461e = Pattern.compile("CLOSED-CAPTIONS=\"(.+?)\"");

    /* renamed from: f */
    private static final Pattern f16462f = Pattern.compile("[^-]BANDWIDTH=(\\d+)\\b");

    /* renamed from: g */
    private static final Pattern f16463g = Pattern.compile("CHANNELS=\"(.+?)\"");

    /* renamed from: h */
    private static final Pattern f16464h = Pattern.compile("CODECS=\"(.+?)\"");

    /* renamed from: i */
    private static final Pattern f16465i = Pattern.compile("RESOLUTION=(\\d+x\\d+)");

    /* renamed from: j */
    private static final Pattern f16466j = Pattern.compile("FRAME-RATE=([\\d\\.]+)\\b");

    /* renamed from: k */
    private static final Pattern f16467k = Pattern.compile("#EXT-X-TARGETDURATION:(\\d+)\\b");

    /* renamed from: l */
    private static final Pattern f16468l = Pattern.compile("DURATION=([\\d\\.]+)\\b");

    /* renamed from: m */
    private static final Pattern f16469m = Pattern.compile("PART-TARGET=([\\d\\.]+)\\b");

    /* renamed from: n */
    private static final Pattern f16470n = Pattern.compile("#EXT-X-VERSION:(\\d+)\\b");

    /* renamed from: o */
    private static final Pattern f16471o = Pattern.compile("#EXT-X-PLAYLIST-TYPE:(.+)\\b");

    /* renamed from: p */
    private static final Pattern f16472p = Pattern.compile("CAN-SKIP-UNTIL=([\\d\\.]+)\\b");

    /* renamed from: q */
    private static final Pattern f16473q = m18834c("CAN-SKIP-DATERANGES");

    /* renamed from: r */
    private static final Pattern f16474r = Pattern.compile("SKIPPED-SEGMENTS=(\\d+)\\b");

    /* renamed from: s */
    private static final Pattern f16475s = Pattern.compile("[:|,]HOLD-BACK=([\\d\\.]+)\\b");

    /* renamed from: t */
    private static final Pattern f16476t = Pattern.compile("PART-HOLD-BACK=([\\d\\.]+)\\b");

    /* renamed from: u */
    private static final Pattern f16477u = m18834c("CAN-BLOCK-RELOAD");

    /* renamed from: v */
    private static final Pattern f16478v = Pattern.compile("#EXT-X-MEDIA-SEQUENCE:(\\d+)\\b");

    /* renamed from: w */
    private static final Pattern f16479w = Pattern.compile("#EXTINF:([\\d\\.]+)\\b");

    /* renamed from: x */
    private static final Pattern f16480x = Pattern.compile("#EXTINF:[\\d\\.]+\\b,(.+)");

    /* renamed from: y */
    private static final Pattern f16481y = Pattern.compile("LAST-MSN=(\\d+)\\b");

    /* renamed from: z */
    private static final Pattern f16482z = Pattern.compile("LAST-PART=(\\d+)\\b");

    /* renamed from: A */
    private static final Pattern f16432A = Pattern.compile("TIME-OFFSET=(-?[\\d\\.]+)\\b");

    /* renamed from: B */
    private static final Pattern f16433B = Pattern.compile("#EXT-X-BYTERANGE:(\\d+(?:@\\d+)?)\\b");

    /* renamed from: C */
    private static final Pattern f16434C = Pattern.compile("BYTERANGE=\"(\\d+(?:@\\d+)?)\\b\"");

    /* renamed from: D */
    private static final Pattern f16435D = Pattern.compile("BYTERANGE-START=(\\d+)\\b");

    /* renamed from: E */
    private static final Pattern f16436E = Pattern.compile("BYTERANGE-LENGTH=(\\d+)\\b");

    /* renamed from: F */
    private static final Pattern f16437F = Pattern.compile("METHOD=(NONE|AES-128|SAMPLE-AES|SAMPLE-AES-CENC|SAMPLE-AES-CTR)\\s*(?:,|$)");

    /* renamed from: G */
    private static final Pattern f16438G = Pattern.compile("KEYFORMAT=\"(.+?)\"");

    /* renamed from: H */
    private static final Pattern f16439H = Pattern.compile("KEYFORMATVERSIONS=\"(.+?)\"");

    /* renamed from: I */
    private static final Pattern f16440I = Pattern.compile("URI=\"(.+?)\"");

    /* renamed from: J */
    private static final Pattern f16441J = Pattern.compile("IV=([^,.*]+)");

    /* renamed from: K */
    private static final Pattern f16442K = Pattern.compile("TYPE=(AUDIO|VIDEO|SUBTITLES|CLOSED-CAPTIONS)");

    /* renamed from: L */
    private static final Pattern f16443L = Pattern.compile("TYPE=(PART|MAP)");

    /* renamed from: M */
    private static final Pattern f16444M = Pattern.compile("LANGUAGE=\"(.+?)\"");

    /* renamed from: N */
    private static final Pattern f16445N = Pattern.compile("NAME=\"(.+?)\"");

    /* renamed from: O */
    private static final Pattern f16446O = Pattern.compile("GROUP-ID=\"(.+?)\"");

    /* renamed from: P */
    private static final Pattern f16447P = Pattern.compile("CHARACTERISTICS=\"(.+?)\"");

    /* renamed from: Q */
    private static final Pattern f16448Q = Pattern.compile("INSTREAM-ID=\"((?:CC|SERVICE)\\d+)\"");

    /* renamed from: R */
    private static final Pattern f16449R = m18834c("AUTOSELECT");

    /* renamed from: S */
    private static final Pattern f16450S = m18834c("DEFAULT");

    /* renamed from: T */
    private static final Pattern f16451T = m18834c("FORCED");

    /* renamed from: U */
    private static final Pattern f16452U = m18834c("INDEPENDENT");

    /* renamed from: V */
    private static final Pattern f16453V = m18834c("GAP");

    /* renamed from: W */
    private static final Pattern f16454W = Pattern.compile("VALUE=\"(.+?)\"");

    /* renamed from: X */
    private static final Pattern f16455X = Pattern.compile("IMPORT=\"(.+?)\"");

    /* renamed from: Y */
    private static final Pattern f16456Y = Pattern.compile("\\{\\$([a-zA-Z0-9\\-_]+)\\}");

    /* renamed from: com.google.android.exoplayer2.source.hls.v.i$a */
    /* loaded from: classes.dex */
    public static final class C4336a extends IOException {
    }

    /* renamed from: com.google.android.exoplayer2.source.hls.v.i$b */
    /* loaded from: classes.dex */
    public static class C4337b {

        /* renamed from: a */
        private final BufferedReader f16485a;

        /* renamed from: b */
        private final Queue<String> f16486b;

        /* renamed from: c */
        private String f16487c;

        public C4337b(Queue<String> queue, BufferedReader bufferedReader) {
            this.f16486b = queue;
            this.f16485a = bufferedReader;
        }

        @EnsuresNonNullIf(expression = {"next"}, result = true)
        /* renamed from: a */
        public boolean mo15308a() {
            String trim;
            if (this.f16487c != null) {
                return true;
            }
            if (!this.f16486b.isEmpty()) {
                this.f16487c = (String) C2427f.m11766e(this.f16486b.poll());
                return true;
            }
            do {
                String readLine = this.f16485a.readLine();
                this.f16487c = readLine;
                if (readLine == null) {
                    return false;
                }
                trim = readLine.trim();
                this.f16487c = trim;
            } while (trim.isEmpty());
            return true;
        }

        /* renamed from: b */
        public String mo15309b() {
            if (mo15308a()) {
                String str = this.f16487c;
                this.f16487c = null;
                return str;
            }
            throw new NoSuchElementException();
        }
    }

    public C4335i() {
        this(C4324f.f16368d, null);
    }

    public C4335i(C4324f c4324f, C4327g c4327g) {
        this.f16483Z = c4324f;
        this.f16484a0 = c4327g;
    }

    /* renamed from: A */
    private static String m18831A(String str, Map<String, String> map) {
        Matcher matcher = f16456Y.matcher(str);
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
    private static int m18832B(BufferedReader bufferedReader, boolean z, int i) {
        while (i != -1 && Character.isWhitespace(i) && (z || !C2458p0.m11979q0(i))) {
            i = bufferedReader.read();
        }
        return i;
    }

    /* renamed from: b */
    private static boolean m18833b(BufferedReader bufferedReader) {
        int read = bufferedReader.read();
        if (read == 239) {
            if (bufferedReader.read() != 187 || bufferedReader.read() != 191) {
                return false;
            }
            read = bufferedReader.read();
        }
        int m18832B = m18832B(bufferedReader, true, read);
        for (int i = 0; i < 7; i++) {
            if (m18832B != "#EXTM3U".charAt(i)) {
                return false;
            }
            m18832B = bufferedReader.read();
        }
        return C2458p0.m11979q0(m18832B(bufferedReader, false, m18832B));
    }

    /* renamed from: c */
    private static Pattern m18834c(String str) {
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
    private static C1818t m18835d(String str, C1818t.C1820b[] c1820bArr) {
        C1818t.C1820b[] c1820bArr2 = new C1818t.C1820b[c1820bArr.length];
        for (int i = 0; i < c1820bArr.length; i++) {
            c1820bArr2[i] = c1820bArr[i].mo7533C(null);
        }
        return new C1818t(str, c1820bArr2);
    }

    /* renamed from: e */
    private static String m18836e(long j, String str, String str2) {
        if (str == null) {
            return null;
        }
        return str2 != null ? str2 : Long.toHexString(j);
    }

    /* renamed from: f */
    private static C4324f.C4326b m18837f(ArrayList<C4324f.C4326b> arrayList, String str) {
        for (int i = 0; i < arrayList.size(); i++) {
            C4324f.C4326b c4326b = arrayList.get(i);
            if (str.equals(c4326b.f16386d)) {
                return c4326b;
            }
        }
        return null;
    }

    /* renamed from: g */
    private static C4324f.C4326b m18838g(ArrayList<C4324f.C4326b> arrayList, String str) {
        for (int i = 0; i < arrayList.size(); i++) {
            C4324f.C4326b c4326b = arrayList.get(i);
            if (str.equals(c4326b.f16387e)) {
                return c4326b;
            }
        }
        return null;
    }

    /* renamed from: h */
    private static C4324f.C4326b m18839h(ArrayList<C4324f.C4326b> arrayList, String str) {
        for (int i = 0; i < arrayList.size(); i++) {
            C4324f.C4326b c4326b = arrayList.get(i);
            if (str.equals(c4326b.f16385c)) {
                return c4326b;
            }
        }
        return null;
    }

    /* renamed from: j */
    private static double m18840j(String str, Pattern pattern) {
        return Double.parseDouble(m18856z(str, pattern, Collections.emptyMap()));
    }

    /* renamed from: k */
    private static C1818t.C1820b m18841k(String str, String str2, Map<String, String> map) {
        String m18851u = m18851u(str, f16439H, SdkVersion.MINI_VERSION, map);
        if ("urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed".equals(str2)) {
            String m18856z = m18856z(str, f16440I, map);
            return new C1818t.C1820b(C1838i0.f7946d, "video/mp4", Base64.decode(m18856z.substring(m18856z.indexOf(44)), 0));
        } else if ("com.widevine".equals(str2)) {
            return new C1818t.C1820b(C1838i0.f7946d, "hls", C2458p0.m11965j0(str));
        } else {
            if (!"com.microsoft.playready".equals(str2) || !SdkVersion.MINI_VERSION.equals(m18851u)) {
                return null;
            }
            String m18856z2 = m18856z(str, f16440I, map);
            byte[] decode = Base64.decode(m18856z2.substring(m18856z2.indexOf(44)), 0);
            UUID uuid = C1838i0.f7947e;
            return new C1818t.C1820b(uuid, "video/mp4", C1935l.m9356a(uuid, decode));
        }
    }

    /* renamed from: l */
    private static String m18842l(String str) {
        return ("SAMPLE-AES-CENC".equals(str) || "SAMPLE-AES-CTR".equals(str)) ? "cenc" : "cbcs";
    }

    /* renamed from: m */
    private static int m18843m(String str, Pattern pattern) {
        return Integer.parseInt(m18856z(str, pattern, Collections.emptyMap()));
    }

    /* renamed from: n */
    private static long m18844n(String str, Pattern pattern) {
        return Long.parseLong(m18856z(str, pattern, Collections.emptyMap()));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.List] */
    /* renamed from: o */
    private static C4324f m18845o(C4337b c4337b, String str) {
        Uri uri;
        char c;
        C2503v0 c2503v0;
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
        String m18831A;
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
            if (!c4337b.mo15308a()) {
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
                    C4324f.C4326b c4326b = (C4324f.C4326b) arrayList11.get(i5);
                    if (hashSet.add(c4326b.f16383a)) {
                        C2427f.m11767f(c4326b.f16384b.f10660j == null);
                        arrayList26.add(c4326b.mo15297a(c4326b.f16384b.mo9043l().mo9069X(new C2092a(new C4311r(null, null, (List) C2427f.m11766e((ArrayList) hashMap4.get(c4326b.f16383a))))).mo9050E()));
                    }
                    i5++;
                }
                ArrayList arrayList27 = null;
                C2503v0 c2503v02 = null;
                int i6 = 0;
                while (i6 < arrayList19.size()) {
                    ArrayList arrayList28 = arrayList19;
                    String str7 = (String) arrayList28.get(i6);
                    String m18856z = m18856z(str7, f16446O, hashMap3);
                    String m18856z2 = m18856z(str7, f16445N, hashMap3);
                    C2503v0.C2505b c2505b = new C2503v0.C2505b();
                    StringBuilder sb = new StringBuilder(String.valueOf(m18856z).length() + 1 + String.valueOf(m18856z2).length());
                    sb.append(m18856z);
                    sb.append(":");
                    sb.append(m18856z2);
                    C2503v0.C2505b mo9067V = c2505b.mo9064S(sb.toString()).mo9066U(m18856z2).mo9056K(str6).mo9078g0(m18854x(str7)).mo9074c0(m18853w(str7, hashMap3)).mo9067V(m18852v(str7, f16444M, hashMap3));
                    String m18852v = m18852v(str7, f16440I, hashMap3);
                    Uri m11890d = m18852v == null ? uri : C2456o0.m11890d(str, m18852v);
                    arrayList19 = arrayList28;
                    String str8 = str6;
                    C2092a c2092a = new C2092a(new C4311r(m18856z, m18856z2, Collections.emptyList()));
                    String m18856z3 = m18856z(str7, f16442K, hashMap3);
                    m18856z3.hashCode();
                    switch (m18856z3.hashCode()) {
                        case -959297733:
                            if (m18856z3.equals("SUBTITLES")) {
                                c = 0;
                                break;
                            }
                            c = 65535;
                            break;
                        case -333210994:
                            if (m18856z3.equals("CLOSED-CAPTIONS")) {
                                c = 1;
                                break;
                            }
                            c = 65535;
                            break;
                        case 62628790:
                            if (m18856z3.equals("AUDIO")) {
                                c = 2;
                                break;
                            }
                            c = 65535;
                            break;
                        case 81665115:
                            if (m18856z3.equals("VIDEO")) {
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
                            c2503v0 = c2503v02;
                            arrayList = arrayList21;
                            arrayList2 = arrayList20;
                            C4324f.C4326b m18838g = m18838g(arrayList11, m18856z);
                            if (m18838g != null) {
                                String m11912J = C2458p0.m11912J(m18838g.f16384b.f10659i, 3);
                                mo9067V.mo9054I(m11912J);
                                str2 = C2470x.m12069g(m11912J);
                            } else {
                                str2 = null;
                            }
                            if (str2 == null) {
                                str2 = "text/vtt";
                            }
                            mo9067V.mo9076e0(str2).mo9069X(c2092a);
                            if (m11890d == null) {
                                arrayList3 = arrayList22;
                                C2467u.m12054h("HlsPlaylistParser", "EXT-X-MEDIA tag with missing mandatory URI attribute: skipping");
                                break;
                            } else {
                                arrayList3 = arrayList22;
                                arrayList3.add(new C4324f.C4325a(m11890d, mo9067V.mo9050E(), m18856z, m18856z2));
                                break;
                            }
                        case 1:
                            c2503v0 = c2503v02;
                            arrayList = arrayList21;
                            arrayList2 = arrayList20;
                            String m18856z4 = m18856z(str7, f16448Q, hashMap3);
                            if (m18856z4.startsWith("CC")) {
                                parseInt = Integer.parseInt(m18856z4.substring(2));
                                str3 = "application/cea-608";
                            } else {
                                parseInt = Integer.parseInt(m18856z4.substring(7));
                                str3 = "application/cea-708";
                            }
                            if (arrayList27 == null) {
                                arrayList27 = new ArrayList();
                            }
                            mo9067V.mo9076e0(str3).mo9051F(parseInt);
                            arrayList27.add(mo9067V.mo9050E());
                            arrayList3 = arrayList22;
                            break;
                        case 2:
                            arrayList2 = arrayList20;
                            C4324f.C4326b m18837f = m18837f(arrayList11, m18856z);
                            if (m18837f != null) {
                                c2503v0 = c2503v02;
                                String m11912J2 = C2458p0.m11912J(m18837f.f16384b.f10659i, 1);
                                mo9067V.mo9054I(m11912J2);
                                str4 = C2470x.m12069g(m11912J2);
                            } else {
                                c2503v0 = c2503v02;
                                str4 = null;
                            }
                            String m18852v2 = m18852v(str7, f16463g, hashMap3);
                            if (m18852v2 != null) {
                                mo9067V.mo9053H(Integer.parseInt(C2458p0.m11923O0(m18852v2, "/")[0]));
                                if ("audio/eac3".equals(str4) && m18852v2.endsWith("/JOC")) {
                                    str4 = "audio/eac3-joc";
                                }
                            }
                            mo9067V.mo9076e0(str4);
                            if (m11890d != null) {
                                mo9067V.mo9069X(c2092a);
                                arrayList = arrayList21;
                                arrayList.add(new C4324f.C4325a(m11890d, mo9067V.mo9050E(), m18856z, m18856z2));
                            } else {
                                arrayList = arrayList21;
                                if (m18837f != null) {
                                    c2503v0 = mo9067V.mo9050E();
                                }
                            }
                            arrayList3 = arrayList22;
                            break;
                        case 3:
                            C4324f.C4326b m18839h = m18839h(arrayList11, m18856z);
                            if (m18839h != null) {
                                C2503v0 c2503v03 = m18839h.f16384b;
                                String m11912J3 = C2458p0.m11912J(c2503v03.f10659i, 2);
                                mo9067V.mo9054I(m11912J3).mo9076e0(C2470x.m12069g(m11912J3)).mo9081j0(c2503v03.f10667q).mo9062Q(c2503v03.f10668r).mo9061P(c2503v03.f10669s);
                            }
                            if (m11890d != null) {
                                mo9067V.mo9069X(c2092a);
                                arrayList2 = arrayList20;
                                arrayList2.add(new C4324f.C4325a(m11890d, mo9067V.mo9050E(), m18856z, m18856z2));
                                c2503v0 = c2503v02;
                                arrayList3 = arrayList22;
                                arrayList = arrayList21;
                                break;
                            }
                        default:
                            c2503v0 = c2503v02;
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
                    c2503v02 = c2503v0;
                    uri = null;
                }
                return new C4324f(str, arrayList24, arrayList26, arrayList20, arrayList21, arrayList22, arrayList23, c2503v02, z3 ? Collections.emptyList() : arrayList27, z4, hashMap3, arrayList25);
            }
            String mo15309b = c4337b.mo15309b();
            if (mo15309b.startsWith("#EXT")) {
                arrayList18.add(mo15309b);
            }
            boolean startsWith = mo15309b.startsWith("#EXT-X-I-FRAME-STREAM-INF");
            boolean z5 = z2;
            if (mo15309b.startsWith("#EXT-X-DEFINE")) {
                hashMap3.put(m18856z(mo15309b, f16445N, hashMap3), m18856z(mo15309b, f16454W, hashMap3));
            } else {
                if (mo15309b.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                    hashMap = hashMap2;
                    arrayList10 = arrayList16;
                    arrayList9 = arrayList12;
                    arrayList8 = arrayList13;
                    arrayList7 = arrayList14;
                    arrayList5 = arrayList15;
                    arrayList6 = arrayList18;
                    arrayList4 = arrayList17;
                    z2 = true;
                } else if (mo15309b.startsWith("#EXT-X-MEDIA")) {
                    arrayList16.add(mo15309b);
                } else if (mo15309b.startsWith("#EXT-X-SESSION-KEY")) {
                    C1818t.C1820b m18841k = m18841k(mo15309b, m18851u(mo15309b, f16438G, "identity", hashMap3), hashMap3);
                    if (m18841k != null) {
                        arrayList17.add(new C1818t(m18842l(m18856z(mo15309b, f16437F, hashMap3)), m18841k));
                    }
                } else if (mo15309b.startsWith("#EXT-X-STREAM-INF") || startsWith) {
                    boolean contains = z3 | mo15309b.contains("CLOSED-CAPTIONS=NONE");
                    if (startsWith) {
                        i = 16384;
                        z = contains;
                    } else {
                        z = contains;
                        i = 0;
                    }
                    int m18843m = m18843m(mo15309b, f16462f);
                    arrayList4 = arrayList17;
                    arrayList5 = arrayList15;
                    int m18849s = m18849s(mo15309b, f16457a, -1);
                    String m18852v3 = m18852v(mo15309b, f16464h, hashMap3);
                    arrayList6 = arrayList18;
                    String m18852v4 = m18852v(mo15309b, f16465i, hashMap3);
                    arrayList7 = arrayList14;
                    if (m18852v4 != null) {
                        String[] m11921N0 = C2458p0.m11921N0(m18852v4, "x");
                        int parseInt2 = Integer.parseInt(m11921N0[0]);
                        int parseInt3 = Integer.parseInt(m11921N0[1]);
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
                    String m18852v5 = m18852v(mo15309b, f16466j, hashMap3);
                    if (m18852v5 != null) {
                        arrayList9 = arrayList12;
                        f = Float.parseFloat(m18852v5);
                    } else {
                        arrayList9 = arrayList12;
                        f = -1.0f;
                    }
                    String m18852v6 = m18852v(mo15309b, f16458b, hashMap3);
                    arrayList10 = arrayList16;
                    String m18852v7 = m18852v(mo15309b, f16459c, hashMap3);
                    HashMap hashMap5 = hashMap2;
                    String m18852v8 = m18852v(mo15309b, f16460d, hashMap3);
                    String m18852v9 = m18852v(mo15309b, f16461e, hashMap3);
                    if (startsWith) {
                        m18831A = m18856z(mo15309b, f16440I, hashMap3);
                    } else if (!c4337b.mo15308a()) {
                        throw new C1834h1("#EXT-X-STREAM-INF must be followed by another line");
                    } else {
                        m18831A = m18831A(c4337b.mo15309b(), hashMap3);
                    }
                    Uri m11890d2 = C2456o0.m11890d(str5, m18831A);
                    arrayList11.add(new C4324f.C4326b(m11890d2, new C2503v0.C2505b().mo9063R(arrayList11.size()).mo9056K(str6).mo9054I(m18852v3).mo9052G(m18849s).mo9071Z(m18843m).mo9081j0(i2).mo9062Q(i3).mo9061P(f).mo9074c0(i).mo9050E(), m18852v6, m18852v7, m18852v8, m18852v9));
                    hashMap = hashMap5;
                    ArrayList arrayList29 = (ArrayList) hashMap.get(m11890d2);
                    if (arrayList29 == null) {
                        arrayList29 = new ArrayList();
                        hashMap.put(m11890d2, arrayList29);
                    }
                    arrayList29.add(new C4311r.C4313b(m18849s, m18843m, m18852v6, m18852v7, m18852v8, m18852v9));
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
    private static C4327g m18846p(C4324f c4324f, C4327g c4327g, C4337b c4337b, String str) {
        ArrayList arrayList;
        long j;
        long j2;
        String m18856z;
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
        C1818t c1818t;
        C4324f c4324f2 = c4324f;
        C4327g c4327g2 = c4327g;
        boolean z = c4324f2.f16431c;
        HashMap hashMap4 = new HashMap();
        HashMap hashMap5 = new HashMap();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        HashMap hashMap6 = new HashMap();
        ArrayList arrayList5 = new ArrayList();
        C4327g.C4333f c4333f = new C4327g.C4333f(-9223372036854775807L, false, -9223372036854775807L, -9223372036854775807L, false);
        TreeMap treeMap = new TreeMap();
        String str6 = "";
        boolean z2 = z;
        C4327g.C4333f c4333f2 = c4333f;
        String str7 = str6;
        String str8 = null;
        String str9 = null;
        C1818t c1818t2 = null;
        C1818t c1818t3 = null;
        C4327g.C4329b c4329b = null;
        String str10 = null;
        C4327g.C4331d c4331d = null;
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
        while (c4337b.mo15308a()) {
            String mo15309b = c4337b.mo15309b();
            if (mo15309b.startsWith("#EXT")) {
                arrayList5.add(mo15309b);
            }
            if (mo15309b.startsWith("#EXT-X-PLAYLIST-TYPE")) {
                String m18856z2 = m18856z(mo15309b, f16471o, hashMap4);
                if ("VOD".equals(m18856z2)) {
                    i2 = 1;
                } else if ("EVENT".equals(m18856z2)) {
                    i2 = 2;
                }
            } else if (mo15309b.equals("#EXT-X-I-FRAMES-ONLY")) {
                z6 = true;
            } else if (mo15309b.startsWith("#EXT-X-START")) {
                j16 = (long) (m18840j(mo15309b, f16432A) * 1000000.0d);
            } else if (mo15309b.startsWith("#EXT-X-SERVER-CONTROL")) {
                c4333f2 = m18855y(mo15309b);
            } else if (mo15309b.startsWith("#EXT-X-PART-INF")) {
                j18 = (long) (m18840j(mo15309b, f16469m) * 1000000.0d);
            } else {
                boolean z7 = z3;
                if (mo15309b.startsWith("#EXT-X-MAP")) {
                    String m18856z3 = m18856z(mo15309b, f16440I, hashMap4);
                    String m18852v = m18852v(mo15309b, f16434C, hashMap4);
                    if (m18852v != null) {
                        String[] m11921N0 = C2458p0.m11921N0(m18852v, "@");
                        long parseLong = Long.parseLong(m11921N0[0]);
                        if (m11921N0.length > 1) {
                            j2 = parseLong;
                            j = Long.parseLong(m11921N0[1]);
                        } else {
                            j2 = parseLong;
                            j = j10;
                        }
                    } else {
                        j = j10;
                        j2 = j19;
                    }
                    if (str8 != null && str9 == null) {
                        throw new C1834h1("The encryption IV attribute must be present when an initialization segment is encrypted with METHOD=AES-128.");
                    }
                    c4331d = new C4327g.C4331d(m18856z3, j, j2, str8, str9);
                    j10 = 0;
                    z3 = z7;
                    j19 = -1;
                } else {
                    if (mo15309b.startsWith("#EXT-X-TARGETDURATION")) {
                        j17 = 1000000 * m18843m(mo15309b, f16467k);
                    } else if (mo15309b.startsWith("#EXT-X-MEDIA-SEQUENCE")) {
                        j13 = m18844n(mo15309b, f16478v);
                        j9 = j13;
                    } else if (mo15309b.startsWith("#EXT-X-VERSION")) {
                        i4 = m18843m(mo15309b, f16470n);
                    } else {
                        if (mo15309b.startsWith("#EXT-X-DEFINE")) {
                            String m18852v2 = m18852v(mo15309b, f16455X, hashMap4);
                            if (m18852v2 != null) {
                                m18856z = c4324f2.f16377m.get(m18852v2);
                            } else {
                                m18852v2 = m18856z(mo15309b, f16445N, hashMap4);
                                m18856z = m18856z(mo15309b, f16454W, hashMap4);
                            }
                            hashMap4.put(m18852v2, m18856z);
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
                            if (mo15309b.startsWith("#EXTINF")) {
                                str3 = str8;
                                str7 = m18851u(mo15309b, f16480x, str6, hashMap4);
                                j14 = (long) (m18840j(mo15309b, f16479w) * 1000000.0d);
                                z3 = z7;
                                str9 = str9;
                            } else {
                                str3 = str8;
                                String str11 = str9;
                                if (mo15309b.startsWith("#EXT-X-SKIP")) {
                                    int m18843m = m18843m(mo15309b, f16474r);
                                    C2427f.m11767f(c4327g2 != null && arrayList3.isEmpty());
                                    int i6 = (int) (j9 - ((C4327g) C2458p0.m11962i(c4327g)).f16394i);
                                    int i7 = m18843m + i6;
                                    if (i6 < 0 || i7 > c4327g2.f16401p.size()) {
                                        throw new C4336a();
                                    }
                                    str2 = str6;
                                    String str12 = str3;
                                    long j20 = j12;
                                    str9 = str11;
                                    while (i6 < i7) {
                                        C4327g.C4331d c4331d2 = c4327g2.f16401p.get(i6);
                                        String str13 = str9;
                                        HashMap hashMap7 = hashMap6;
                                        if (j9 != c4327g2.f16394i) {
                                            c4331d2 = c4331d2.mo15304b(j20, (c4327g2.f16393h - i3) + c4331d2.f16416d);
                                        }
                                        arrayList3.add(c4331d2);
                                        j20 += c4331d2.f16415c;
                                        long j21 = c4331d2.f16422j;
                                        if (j21 != -1) {
                                            j10 = c4331d2.f16421i + j21;
                                        }
                                        int i8 = c4331d2.f16416d;
                                        C4327g.C4331d c4331d3 = c4331d2.f16414b;
                                        C1818t c1818t4 = c4331d2.f16418f;
                                        String str14 = c4331d2.f16419g;
                                        String str15 = c4331d2.f16420h;
                                        String str16 = (str15 == null || !str15.equals(Long.toHexString(j13))) ? c4331d2.f16420h : str13;
                                        j13++;
                                        i6++;
                                        c4327g2 = c4327g;
                                        j11 = j20;
                                        str12 = str14;
                                        i5 = i8;
                                        c4331d = c4331d3;
                                        hashMap6 = hashMap7;
                                        c1818t3 = c1818t4;
                                        str9 = str16;
                                    }
                                    c4324f2 = c4324f;
                                    c4327g2 = c4327g;
                                    j12 = j20;
                                    str8 = str12;
                                    z3 = z7;
                                    str6 = str2;
                                } else {
                                    str2 = str6;
                                    hashMap2 = hashMap6;
                                    if (mo15309b.startsWith("#EXT-X-KEY")) {
                                        String m18856z4 = m18856z(mo15309b, f16437F, hashMap4);
                                        String m18851u = m18851u(mo15309b, f16438G, "identity", hashMap4);
                                        if ("NONE".equals(m18856z4)) {
                                            treeMap.clear();
                                            str8 = null;
                                            str9 = null;
                                            c1818t3 = null;
                                        } else {
                                            String m18852v3 = m18852v(mo15309b, f16441J, hashMap4);
                                            if ("identity".equals(m18851u)) {
                                                if ("AES-128".equals(m18856z4)) {
                                                    str8 = m18856z(mo15309b, f16440I, hashMap4);
                                                    str9 = m18852v3;
                                                }
                                                str9 = m18852v3;
                                                str8 = null;
                                            } else {
                                                String str17 = str10;
                                                str10 = str17 == null ? m18842l(m18856z4) : str17;
                                                C1818t.C1820b m18841k = m18841k(mo15309b, m18851u, hashMap4);
                                                if (m18841k != null) {
                                                    treeMap.put(m18851u, m18841k);
                                                    str9 = m18852v3;
                                                    str8 = null;
                                                    c1818t3 = null;
                                                }
                                                str9 = m18852v3;
                                                str8 = null;
                                            }
                                        }
                                        c4324f2 = c4324f;
                                        c4327g2 = c4327g;
                                        z3 = z7;
                                        str6 = str2;
                                        hashMap6 = hashMap2;
                                    } else {
                                        str5 = str10;
                                        if (mo15309b.startsWith("#EXT-X-BYTERANGE")) {
                                            String[] m11921N02 = C2458p0.m11921N0(m18856z(mo15309b, f16433B, hashMap4), "@");
                                            j19 = Long.parseLong(m11921N02[0]);
                                            if (m11921N02.length > 1) {
                                                j10 = Long.parseLong(m11921N02[1]);
                                            }
                                        } else if (mo15309b.startsWith("#EXT-X-DISCONTINUITY-SEQUENCE")) {
                                            i3 = Integer.parseInt(mo15309b.substring(mo15309b.indexOf(58) + 1));
                                            c4324f2 = c4324f;
                                            c4327g2 = c4327g;
                                            str10 = str5;
                                            str9 = str11;
                                            str6 = str2;
                                            hashMap6 = hashMap2;
                                            z3 = true;
                                        } else if (mo15309b.equals("#EXT-X-DISCONTINUITY")) {
                                            i5++;
                                        } else {
                                            if (mo15309b.startsWith("#EXT-X-PROGRAM-DATE-TIME")) {
                                                if (j8 == 0) {
                                                    j8 = C1838i0.m8817c(C2458p0.m11901D0(mo15309b.substring(mo15309b.indexOf(58) + 1))) - j12;
                                                }
                                            } else if (mo15309b.equals("#EXT-X-GAP")) {
                                                c4324f2 = c4324f;
                                                c4327g2 = c4327g;
                                                str10 = str5;
                                                z3 = z7;
                                                str9 = str11;
                                                str6 = str2;
                                                hashMap6 = hashMap2;
                                                z5 = true;
                                            } else if (mo15309b.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                                                c4324f2 = c4324f;
                                                c4327g2 = c4327g;
                                                str10 = str5;
                                                z3 = z7;
                                                str9 = str11;
                                                str6 = str2;
                                                hashMap6 = hashMap2;
                                                z2 = true;
                                            } else if (mo15309b.equals("#EXT-X-ENDLIST")) {
                                                c4324f2 = c4324f;
                                                c4327g2 = c4327g;
                                                str10 = str5;
                                                z3 = z7;
                                                str9 = str11;
                                                str6 = str2;
                                                hashMap6 = hashMap2;
                                                z4 = true;
                                            } else if (mo15309b.startsWith("#EXT-X-RENDITION-REPORT")) {
                                                long m18850t = m18850t(mo15309b, f16481y, (j9 + arrayList3.size()) - (arrayList4.isEmpty() ? 1L : 0L));
                                                int m18849s = m18849s(mo15309b, f16482z, j18 != -9223372036854775807L ? (arrayList4.isEmpty() ? ((C4327g.C4331d) C2733v.m13405b(arrayList3)).f16412m : arrayList4).size() - 1 : -1);
                                                Uri parse = Uri.parse(C2456o0.m11889c(str, m18856z(mo15309b, f16440I, hashMap4)));
                                                hashMap2.put(parse, new C4327g.C4330c(parse, m18850t, m18849s));
                                            } else if (mo15309b.startsWith("#EXT-X-PRELOAD-HINT")) {
                                                C4327g.C4329b c4329b2 = c4329b;
                                                if (c4329b2 == null && "PART".equals(m18856z(mo15309b, f16443L, hashMap4))) {
                                                    String m18856z5 = m18856z(mo15309b, f16440I, hashMap4);
                                                    long m18850t2 = m18850t(mo15309b, f16435D, -1L);
                                                    long m18850t3 = m18850t(mo15309b, f16436E, -1L);
                                                    long j22 = j13;
                                                    str4 = str11;
                                                    String m18836e = m18836e(j22, str3, str4);
                                                    if (c1818t3 != null || treeMap.isEmpty()) {
                                                        hashMap2 = hashMap2;
                                                    } else {
                                                        hashMap2 = hashMap2;
                                                        C1818t.C1820b[] c1820bArr = (C1818t.C1820b[]) treeMap.values().toArray(new C1818t.C1820b[0]);
                                                        C1818t c1818t5 = new C1818t(str5, c1820bArr);
                                                        if (c1818t2 == null) {
                                                            c1818t2 = m18835d(str5, c1820bArr);
                                                        }
                                                        c1818t3 = c1818t5;
                                                    }
                                                    int i9 = (m18850t2 > (-1L) ? 1 : (m18850t2 == (-1L) ? 0 : -1));
                                                    if (i9 == 0 || m18850t3 != -1) {
                                                        c4329b = new C4327g.C4329b(m18856z5, c4331d, 0L, i5, j11, c1818t3, str3, m18836e, i9 != 0 ? m18850t2 : 0L, m18850t3, false, false, true);
                                                    } else {
                                                        c4329b = c4329b2;
                                                    }
                                                    c4324f2 = c4324f;
                                                    c4327g2 = c4327g;
                                                    str10 = str5;
                                                    j13 = j22;
                                                    z3 = z7;
                                                    hashMap6 = hashMap2;
                                                    str9 = str4;
                                                    str8 = str3;
                                                    str6 = str2;
                                                } else {
                                                    hashMap2 = hashMap2;
                                                    c4329b = c4329b2;
                                                }
                                            } else {
                                                hashMap2 = hashMap2;
                                                C4327g.C4329b c4329b3 = c4329b;
                                                j3 = j13;
                                                str4 = str11;
                                                if (mo15309b.startsWith("#EXT-X-PART")) {
                                                    String m18836e2 = m18836e(j3, str3, str4);
                                                    String m18856z6 = m18856z(mo15309b, f16440I, hashMap4);
                                                    c4329b = c4329b3;
                                                    long m18840j = (long) (m18840j(mo15309b, f16468l) * 1000000.0d);
                                                    arrayList2 = arrayList5;
                                                    i = i2;
                                                    boolean m18847q = m18847q(mo15309b, f16452U, false) | (z2 && arrayList4.isEmpty());
                                                    boolean m18847q2 = m18847q(mo15309b, f16453V, false);
                                                    String m18852v4 = m18852v(mo15309b, f16434C, hashMap4);
                                                    if (m18852v4 != null) {
                                                        String[] m11921N03 = C2458p0.m11921N0(m18852v4, "@");
                                                        long parseLong2 = Long.parseLong(m11921N03[0]);
                                                        if (m11921N03.length > 1) {
                                                            j15 = Long.parseLong(m11921N03[1]);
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
                                                    if (c1818t3 == null && !treeMap.isEmpty()) {
                                                        C1818t.C1820b[] c1820bArr2 = (C1818t.C1820b[]) treeMap.values().toArray(new C1818t.C1820b[0]);
                                                        C1818t c1818t6 = new C1818t(str5, c1820bArr2);
                                                        if (c1818t2 == null) {
                                                            c1818t2 = m18835d(str5, c1820bArr2);
                                                        }
                                                        c1818t3 = c1818t6;
                                                    }
                                                    arrayList4.add(new C4327g.C4329b(m18856z6, c4331d, m18840j, i5, j11, c1818t3, str3, m18836e2, j15, j5, m18847q2, m18847q, false));
                                                    j11 += m18840j;
                                                    if (i10 != 0) {
                                                        j15 += j5;
                                                    }
                                                    c4324f2 = c4324f;
                                                    c4327g2 = c4327g;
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
                                                    c4329b = c4329b3;
                                                    i = i2;
                                                    arrayList2 = arrayList5;
                                                    if (!mo15309b.startsWith("#")) {
                                                        String m18836e3 = m18836e(j3, str3, str4);
                                                        long j23 = j3 + 1;
                                                        String m18831A = m18831A(mo15309b, hashMap4);
                                                        C4327g.C4331d c4331d4 = (C4327g.C4331d) hashMap5.get(m18831A);
                                                        int i11 = (j19 > (-1L) ? 1 : (j19 == (-1L) ? 0 : -1));
                                                        if (i11 == 0) {
                                                            j6 = 0;
                                                        } else {
                                                            if (z6 && c4331d == null && c4331d4 == null) {
                                                                c4331d4 = new C4327g.C4331d(m18831A, 0L, j10, null, null);
                                                                hashMap5.put(m18831A, c4331d4);
                                                            }
                                                            j6 = j10;
                                                        }
                                                        if (c1818t3 != null || treeMap.isEmpty()) {
                                                            j7 = j23;
                                                            hashMap3 = hashMap4;
                                                            c1818t = c1818t3;
                                                        } else {
                                                            j7 = j23;
                                                            hashMap3 = hashMap4;
                                                            C1818t.C1820b[] c1820bArr3 = (C1818t.C1820b[]) treeMap.values().toArray(new C1818t.C1820b[0]);
                                                            c1818t = new C1818t(str5, c1820bArr3);
                                                            if (c1818t2 == null) {
                                                                c1818t2 = m18835d(str5, c1820bArr3);
                                                            }
                                                        }
                                                        arrayList3.add(new C4327g.C4331d(m18831A, c4331d != null ? c4331d : c4331d4, str7, j14, i5, j12, c1818t, str3, m18836e3, j6, j19, z5, arrayList4));
                                                        j11 = j12 + j14;
                                                        arrayList4 = new ArrayList();
                                                        if (i11 != 0) {
                                                            j6 += j19;
                                                        }
                                                        j10 = j6;
                                                        c4324f2 = c4324f;
                                                        c4327g2 = c4327g;
                                                        c1818t3 = c1818t;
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
                                        c4324f2 = c4324f;
                                        c4327g2 = c4327g;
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
                        c4324f2 = c4324f;
                        c4327g2 = c4327g;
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
        if (c4329b != null) {
            arrayList4.add(c4329b);
        }
        if (j8 != 0) {
            arrayList = arrayList4;
            z9 = true;
        } else {
            arrayList = arrayList4;
        }
        return new C4327g(i12, str, arrayList6, j16, j8, z8, i3, j9, i4, j17, j18, z2, z4, z9, c1818t2, arrayList3, arrayList, c4333f2, hashMap8);
    }

    /* renamed from: q */
    private static boolean m18847q(String str, Pattern pattern, boolean z) {
        Matcher matcher = pattern.matcher(str);
        return matcher.find() ? "YES".equals(matcher.group(1)) : z;
    }

    /* renamed from: r */
    private static double m18848r(String str, Pattern pattern, double d) {
        Matcher matcher = pattern.matcher(str);
        return matcher.find() ? Double.parseDouble((String) C2427f.m11766e(matcher.group(1))) : d;
    }

    /* renamed from: s */
    private static int m18849s(String str, Pattern pattern, int i) {
        Matcher matcher = pattern.matcher(str);
        return matcher.find() ? Integer.parseInt((String) C2427f.m11766e(matcher.group(1))) : i;
    }

    /* renamed from: t */
    private static long m18850t(String str, Pattern pattern, long j) {
        Matcher matcher = pattern.matcher(str);
        return matcher.find() ? Long.parseLong((String) C2427f.m11766e(matcher.group(1))) : j;
    }

    /* renamed from: u */
    private static String m18851u(String str, Pattern pattern, String str2, Map<String, String> map) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            str2 = (String) C2427f.m11766e(matcher.group(1));
        }
        return (map.isEmpty() || str2 == null) ? str2 : m18831A(str2, map);
    }

    /* renamed from: v */
    private static String m18852v(String str, Pattern pattern, Map<String, String> map) {
        return m18851u(str, pattern, null, map);
    }

    /* renamed from: w */
    private static int m18853w(String str, Map<String, String> map) {
        String m18852v = m18852v(str, f16447P, map);
        int i = 0;
        if (TextUtils.isEmpty(m18852v)) {
            return 0;
        }
        String[] m11921N0 = C2458p0.m11921N0(m18852v, ",");
        if (C2458p0.m11982s(m11921N0, "public.accessibility.describes-video")) {
            i = IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED;
        }
        if (C2458p0.m11982s(m11921N0, "public.accessibility.transcribes-spoken-dialog")) {
            i |= 4096;
        }
        if (C2458p0.m11982s(m11921N0, "public.accessibility.describes-music-and-sound")) {
            i |= 1024;
        }
        return C2458p0.m11982s(m11921N0, "public.easy-to-read") ? i | 8192 : i;
    }

    /* renamed from: x */
    private static int m18854x(String str) {
        int i = m18847q(str, f16450S, false) ? 1 : 0;
        if (m18847q(str, f16451T, false)) {
            i |= 2;
        }
        return m18847q(str, f16449R, false) ? i | 4 : i;
    }

    /* renamed from: y */
    private static C4327g.C4333f m18855y(String str) {
        double m18848r = m18848r(str, f16472p, -9.223372036854776E18d);
        long j = -9223372036854775807L;
        long j2 = m18848r == -9.223372036854776E18d ? -9223372036854775807L : (long) (m18848r * 1000000.0d);
        boolean m18847q = m18847q(str, f16473q, false);
        double m18848r2 = m18848r(str, f16475s, -9.223372036854776E18d);
        long j3 = m18848r2 == -9.223372036854776E18d ? -9223372036854775807L : (long) (m18848r2 * 1000000.0d);
        double m18848r3 = m18848r(str, f16476t, -9.223372036854776E18d);
        if (m18848r3 != -9.223372036854776E18d) {
            j = (long) (m18848r3 * 1000000.0d);
        }
        return new C4327g.C4333f(j2, m18847q, j3, j, m18847q(str, f16477u, false));
    }

    /* renamed from: z */
    private static String m18856z(String str, Pattern pattern, Map<String, String> map) {
        String m18852v = m18852v(str, pattern, map);
        if (m18852v != null) {
            return m18852v;
        }
        String pattern2 = pattern.pattern();
        StringBuilder sb = new StringBuilder(String.valueOf(pattern2).length() + 19 + String.valueOf(str).length());
        sb.append("Couldn't match ");
        sb.append(pattern2);
        sb.append(" in ");
        sb.append(str);
        throw new C1834h1(sb.toString());
    }

    @Override // com.google.android.exoplayer2.upstream.C4507h0.AbstractC4508a
    /* renamed from: i */
    public AbstractC4334h mo8204a(Uri uri, InputStream inputStream) {
        String trim;
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        ArrayDeque arrayDeque = new ArrayDeque();
        try {
            if (!m18833b(bufferedReader)) {
                throw new C2250t0("Input does not start with the #EXTM3U header.", uri);
            }
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    C2458p0.m11972n(bufferedReader);
                    throw new C1834h1("Failed to parse the playlist, could not identify any tags.");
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
                        return m18845o(new C4337b(arrayDeque, bufferedReader), uri.toString());
                    }
                }
            }
            arrayDeque.add(trim);
            return m18846p(this.f16483Z, this.f16484a0, new C4337b(arrayDeque, bufferedReader), uri.toString());
        } finally {
            C2458p0.m11972n(bufferedReader);
        }
    }
}
