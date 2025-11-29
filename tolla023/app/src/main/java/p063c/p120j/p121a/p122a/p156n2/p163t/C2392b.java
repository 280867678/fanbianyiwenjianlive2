package p063c.p120j.p121a.p122a.p156n2.p163t;

import android.text.Layout;
import com.efs.sdk.base.Constants;
import com.umeng.analytics.pro.C6817am;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import p063c.p120j.p121a.p122a.p156n2.AbstractC2341d;
import p063c.p120j.p121a.p122a.p156n2.AbstractC2343f;
import p063c.p120j.p121a.p122a.p156n2.C2345h;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2484j;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p121a.p122a.p167p2.C2502q0;
import p063c.p120j.p121a.p122a.p167p2.C2509u;

/* renamed from: c.j.a.a.n2.t.b */
/* loaded from: classes.dex */
public final class C2392b extends AbstractC2341d {

    /* renamed from: o */
    private static final Pattern f10099o = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");

    /* renamed from: p */
    private static final Pattern f10100p = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");

    /* renamed from: q */
    private static final Pattern f10101q = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");

    /* renamed from: r */
    private static final Pattern f10102r = Pattern.compile("^(\\d+\\.?\\d*?)% (\\d+\\.?\\d*?)%$");

    /* renamed from: s */
    private static final Pattern f10103s = Pattern.compile("^(\\d+\\.?\\d*?)px (\\d+\\.?\\d*?)px$");

    /* renamed from: t */
    private static final Pattern f10104t = Pattern.compile("^(\\d+) (\\d+)$");

    /* renamed from: u */
    private static final C2394b f10105u = new C2394b(30.0f, 1, 1);

    /* renamed from: v */
    private static final C2393a f10106v = new C2393a(32, 15);

    /* renamed from: w */
    private final XmlPullParserFactory f10107w;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.j.a.a.n2.t.b$a */
    /* loaded from: classes.dex */
    public static final class C2393a {

        /* renamed from: a */
        final int f10108a;

        /* renamed from: b */
        final int f10109b;

        C2393a(int i, int i2) {
            this.f10108a = i;
            this.f10109b = i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.j.a.a.n2.t.b$b */
    /* loaded from: classes.dex */
    public static final class C2394b {

        /* renamed from: a */
        final float f10110a;

        /* renamed from: b */
        final int f10111b;

        /* renamed from: c */
        final int f10112c;

        C2394b(float f, int i, int i2) {
            this.f10110a = f;
            this.f10111b = i;
            this.f10112c = i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.j.a.a.n2.t.b$c */
    /* loaded from: classes.dex */
    public static final class C2395c {

        /* renamed from: a */
        final int f10113a;

        /* renamed from: b */
        final int f10114b;

        C2395c(int i, int i2) {
            this.f10113a = i;
            this.f10114b = i2;
        }
    }

    public C2392b() {
        super("TtmlDecoder");
        try {
            XmlPullParserFactory newInstance = XmlPullParserFactory.newInstance();
            this.f10107w = newInstance;
            newInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e);
        }
    }

    /* renamed from: B */
    private static C2399f m18953B(C2399f c2399f) {
        return c2399f == null ? new C2399f() : c2399f;
    }

    /* renamed from: C */
    private static boolean m18952C(String str) {
        return str.equals("tt") || str.equals("head") || str.equals("body") || str.equals("div") || str.equals(C6817am.f26940ax) || str.equals("span") || str.equals("br") || str.equals("style") || str.equals("styling") || str.equals("layout") || str.equals("region") || str.equals("metadata") || str.equals("image") || str.equals("data") || str.equals("information");
    }

    /* renamed from: D */
    private static C2393a m18951D(XmlPullParser xmlPullParser, C2393a c2393a) {
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "cellResolution");
        if (attributeValue == null) {
            return c2393a;
        }
        Matcher matcher = f10104t.matcher(attributeValue);
        if (!matcher.matches()) {
            C2509u.m18303h("TtmlDecoder", attributeValue.length() != 0 ? "Ignoring malformed cell resolution: ".concat(attributeValue) : new String("Ignoring malformed cell resolution: "));
            return c2393a;
        }
        try {
            int parseInt = Integer.parseInt((String) C2469f.m18567e(matcher.group(1)));
            int parseInt2 = Integer.parseInt((String) C2469f.m18567e(matcher.group(2)));
            if (parseInt != 0 && parseInt2 != 0) {
                return new C2393a(parseInt, parseInt2);
            }
            StringBuilder sb = new StringBuilder(47);
            sb.append("Invalid cell resolution ");
            sb.append(parseInt);
            sb.append(" ");
            sb.append(parseInt2);
            throw new C2345h(sb.toString());
        } catch (NumberFormatException unused) {
            C2509u.m18303h("TtmlDecoder", attributeValue.length() != 0 ? "Ignoring malformed cell resolution: ".concat(attributeValue) : new String("Ignoring malformed cell resolution: "));
            return c2393a;
        }
    }

    /* renamed from: E */
    private static void m18950E(String str, C2399f c2399f) {
        Matcher matcher;
        String[] m18435N0 = C2500p0.m18435N0(str, "\\s+");
        if (m18435N0.length == 1) {
            matcher = f10101q.matcher(str);
        } else if (m18435N0.length != 2) {
            int length = m18435N0.length;
            StringBuilder sb = new StringBuilder(52);
            sb.append("Invalid number of entries for fontSize: ");
            sb.append(length);
            sb.append(".");
            throw new C2345h(sb.toString());
        } else {
            matcher = f10101q.matcher(m18435N0[1]);
            C2509u.m18303h("TtmlDecoder", "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
        }
        if (!matcher.matches()) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 36);
            sb2.append("Invalid expression for fontSize: '");
            sb2.append(str);
            sb2.append("'.");
            throw new C2345h(sb2.toString());
        }
        String str2 = (String) C2469f.m18567e(matcher.group(3));
        str2.hashCode();
        char c = 65535;
        switch (str2.hashCode()) {
            case 37:
                if (str2.equals("%")) {
                    c = 0;
                    break;
                }
                break;
            case 3240:
                if (str2.equals("em")) {
                    c = 1;
                    break;
                }
                break;
            case 3592:
                if (str2.equals("px")) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                c2399f.m18891w(3);
                break;
            case 1:
                c2399f.m18891w(2);
                break;
            case 2:
                c2399f.m18891w(1);
                break;
            default:
                StringBuilder sb3 = new StringBuilder(str2.length() + 30);
                sb3.append("Invalid unit for fontSize: '");
                sb3.append(str2);
                sb3.append("'.");
                throw new C2345h(sb3.toString());
        }
        c2399f.m18892v(Float.parseFloat((String) C2469f.m18567e(matcher.group(1))));
    }

    /* renamed from: F */
    private static C2394b m18949F(XmlPullParser xmlPullParser) {
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRate");
        int parseInt = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
        float f = 1.0f;
        String attributeValue2 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRateMultiplier");
        if (attributeValue2 != null) {
            String[] m18435N0 = C2500p0.m18435N0(attributeValue2, " ");
            if (m18435N0.length != 2) {
                throw new C2345h("frameRateMultiplier doesn't have 2 parts");
            }
            f = Integer.parseInt(m18435N0[0]) / Integer.parseInt(m18435N0[1]);
        }
        C2394b c2394b = f10105u;
        int i = c2394b.f10111b;
        String attributeValue3 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "subFrameRate");
        if (attributeValue3 != null) {
            i = Integer.parseInt(attributeValue3);
        }
        int i2 = c2394b.f10112c;
        String attributeValue4 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "tickRate");
        if (attributeValue4 != null) {
            i2 = Integer.parseInt(attributeValue4);
        }
        return new C2394b(parseInt * f, i, i2);
    }

    /* renamed from: G */
    private static Map<String, C2399f> m18948G(XmlPullParser xmlPullParser, Map<String, C2399f> map, C2393a c2393a, C2395c c2395c, Map<String, C2397d> map2, Map<String, String> map3) {
        do {
            xmlPullParser.next();
            if (C2502q0.m18343f(xmlPullParser, "style")) {
                String m18348a = C2502q0.m18348a(xmlPullParser, "style");
                C2399f m18944K = m18944K(xmlPullParser, new C2399f());
                if (m18348a != null) {
                    for (String str : m18943L(m18348a)) {
                        m18944K.m18913a(map.get(str));
                    }
                }
                String m18907g = m18944K.m18907g();
                if (m18907g != null) {
                    map.put(m18907g, m18944K);
                }
            } else if (C2502q0.m18343f(xmlPullParser, "region")) {
                C2397d m18945J = m18945J(xmlPullParser, c2393a, c2395c);
                if (m18945J != null) {
                    map2.put(m18945J.f10128a, m18945J);
                }
            } else if (C2502q0.m18343f(xmlPullParser, "metadata")) {
                m18947H(xmlPullParser, map3);
            }
        } while (!C2502q0.m18345d(xmlPullParser, "head"));
        return map;
    }

    /* renamed from: H */
    private static void m18947H(XmlPullParser xmlPullParser, Map<String, String> map) {
        String m18348a;
        do {
            xmlPullParser.next();
            if (C2502q0.m18343f(xmlPullParser, "image") && (m18348a = C2502q0.m18348a(xmlPullParser, "id")) != null) {
                map.put(m18348a, xmlPullParser.nextText());
            }
        } while (!C2502q0.m18345d(xmlPullParser, "metadata"));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: I */
    private static C2396c m18946I(XmlPullParser xmlPullParser, C2396c c2396c, Map<String, C2397d> map, C2394b c2394b) {
        long j;
        long j2;
        char c;
        int attributeCount = xmlPullParser.getAttributeCount();
        C2399f m18944K = m18944K(xmlPullParser, null);
        String str = null;
        String str2 = "";
        long j3 = -9223372036854775807L;
        long j4 = -9223372036854775807L;
        long j5 = -9223372036854775807L;
        String[] strArr = null;
        for (int i = 0; i < attributeCount; i++) {
            String attributeName = xmlPullParser.getAttributeName(i);
            String attributeValue = xmlPullParser.getAttributeValue(i);
            attributeName.hashCode();
            switch (attributeName.hashCode()) {
                case -934795532:
                    if (attributeName.equals("region")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 99841:
                    if (attributeName.equals("dur")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case 100571:
                    if (attributeName.equals("end")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 93616297:
                    if (attributeName.equals("begin")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case 109780401:
                    if (attributeName.equals("style")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case 1292595405:
                    if (attributeName.equals("backgroundImage")) {
                        c = 5;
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
                    if (map.containsKey(attributeValue)) {
                        str2 = attributeValue;
                        continue;
                    }
                case 1:
                    j5 = m18942M(attributeValue, c2394b);
                    break;
                case 2:
                    j4 = m18942M(attributeValue, c2394b);
                    break;
                case 3:
                    j3 = m18942M(attributeValue, c2394b);
                    break;
                case 4:
                    String[] m18943L = m18943L(attributeValue);
                    if (m18943L.length > 0) {
                        strArr = m18943L;
                        break;
                    }
                    break;
                case 5:
                    if (attributeValue.startsWith("#")) {
                        str = attributeValue.substring(1);
                        break;
                    }
                    break;
            }
        }
        if (c2396c != null) {
            long j6 = c2396c.f10118d;
            j = -9223372036854775807L;
            if (j6 != -9223372036854775807L) {
                if (j3 != -9223372036854775807L) {
                    j3 += j6;
                }
                if (j4 != -9223372036854775807L) {
                    j4 += j6;
                }
            }
        } else {
            j = -9223372036854775807L;
        }
        long j7 = j3;
        if (j4 == j) {
            if (j5 != j) {
                j2 = j7 + j5;
            } else if (c2396c != null) {
                long j8 = c2396c.f10119e;
                if (j8 != j) {
                    j2 = j8;
                }
            }
            return C2396c.m18938c(xmlPullParser.getName(), j7, j2, m18944K, strArr, str2, str, c2396c);
        }
        j2 = j4;
        return C2396c.m18938c(xmlPullParser.getName(), j7, j2, m18944K, strArr, str2, str, c2396c);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x01ad, code lost:
        if (r0.equals("tb") == false) goto L48;
     */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0180  */
    /* renamed from: J */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static C2397d m18945J(XmlPullParser xmlPullParser, C2393a c2393a, C2395c c2395c) {
        String str;
        float parseFloat;
        float f;
        float parseFloat2;
        float parseFloat3;
        float f2;
        int i;
        String m18348a;
        int i2;
        String m18348a2 = C2502q0.m18348a(xmlPullParser, "id");
        if (m18348a2 == null) {
            return null;
        }
        String m18348a3 = C2502q0.m18348a(xmlPullParser, "origin");
        if (m18348a3 != null) {
            Pattern pattern = f10102r;
            Matcher matcher = pattern.matcher(m18348a3);
            Pattern pattern2 = f10103s;
            Matcher matcher2 = pattern2.matcher(m18348a3);
            if (matcher.matches()) {
                try {
                    float parseFloat4 = Float.parseFloat((String) C2469f.m18567e(matcher.group(1))) / 100.0f;
                    parseFloat = Float.parseFloat((String) C2469f.m18567e(matcher.group(2))) / 100.0f;
                    f = parseFloat4;
                } catch (NumberFormatException unused) {
                    C2509u.m18303h("TtmlDecoder", m18348a3.length() != 0 ? "Ignoring region with malformed origin: ".concat(m18348a3) : new String("Ignoring region with malformed origin: "));
                    return null;
                }
            } else if (!matcher2.matches()) {
                C2509u.m18303h("TtmlDecoder", m18348a3.length() != 0 ? "Ignoring region with unsupported origin: ".concat(m18348a3) : new String("Ignoring region with unsupported origin: "));
                return null;
            } else if (c2395c == null) {
                C2509u.m18303h("TtmlDecoder", m18348a3.length() != 0 ? "Ignoring region with missing tts:extent: ".concat(m18348a3) : new String("Ignoring region with missing tts:extent: "));
                return null;
            } else {
                try {
                    int parseInt = Integer.parseInt((String) C2469f.m18567e(matcher2.group(1)));
                    int parseInt2 = Integer.parseInt((String) C2469f.m18567e(matcher2.group(2)));
                    f = parseInt / c2395c.f10113a;
                    parseFloat = parseInt2 / c2395c.f10114b;
                } catch (NumberFormatException unused2) {
                    C2509u.m18303h("TtmlDecoder", m18348a3.length() != 0 ? "Ignoring region with malformed origin: ".concat(m18348a3) : new String("Ignoring region with malformed origin: "));
                    return null;
                }
            }
            String m18348a4 = C2502q0.m18348a(xmlPullParser, "extent");
            if (m18348a4 != null) {
                Matcher matcher3 = pattern.matcher(m18348a4);
                Matcher matcher4 = pattern2.matcher(m18348a4);
                if (matcher3.matches()) {
                    try {
                        parseFloat2 = Float.parseFloat((String) C2469f.m18567e(matcher3.group(1))) / 100.0f;
                        parseFloat3 = Float.parseFloat((String) C2469f.m18567e(matcher3.group(2))) / 100.0f;
                    } catch (NumberFormatException unused3) {
                        C2509u.m18303h("TtmlDecoder", m18348a3.length() != 0 ? "Ignoring region with malformed extent: ".concat(m18348a3) : new String("Ignoring region with malformed extent: "));
                        return null;
                    }
                } else if (!matcher4.matches()) {
                    C2509u.m18303h("TtmlDecoder", m18348a3.length() != 0 ? "Ignoring region with unsupported extent: ".concat(m18348a3) : new String("Ignoring region with unsupported extent: "));
                    return null;
                } else if (c2395c == null) {
                    C2509u.m18303h("TtmlDecoder", m18348a3.length() != 0 ? "Ignoring region with missing tts:extent: ".concat(m18348a3) : new String("Ignoring region with missing tts:extent: "));
                    return null;
                } else {
                    try {
                        int parseInt3 = Integer.parseInt((String) C2469f.m18567e(matcher4.group(1)));
                        int parseInt4 = Integer.parseInt((String) C2469f.m18567e(matcher4.group(2)));
                        parseFloat2 = parseInt3 / c2395c.f10113a;
                        parseFloat3 = parseInt4 / c2395c.f10114b;
                    } catch (NumberFormatException unused4) {
                        C2509u.m18303h("TtmlDecoder", m18348a3.length() != 0 ? "Ignoring region with malformed extent: ".concat(m18348a3) : new String("Ignoring region with malformed extent: "));
                        return null;
                    }
                }
                String m18348a5 = C2502q0.m18348a(xmlPullParser, "displayAlign");
                char c = 0;
                if (m18348a5 != null) {
                    String m18421U0 = C2500p0.m18421U0(m18348a5);
                    m18421U0.hashCode();
                    if (m18421U0.equals("center")) {
                        f2 = parseFloat + (parseFloat3 / 2.0f);
                        i = 1;
                    } else if (m18421U0.equals("after")) {
                        f2 = parseFloat + parseFloat3;
                        i = 2;
                    }
                    float f3 = 1.0f / c2393a.f10109b;
                    m18348a = C2502q0.m18348a(xmlPullParser, "writingMode");
                    if (m18348a != null) {
                        String m18421U02 = C2500p0.m18421U0(m18348a);
                        m18421U02.hashCode();
                        switch (m18421U02.hashCode()) {
                            case 3694:
                                break;
                            case 3553396:
                                if (m18421U02.equals("tblr")) {
                                    c = 1;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 3553576:
                                if (m18421U02.equals("tbrl")) {
                                    c = 2;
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
                            case 1:
                                i2 = 2;
                                break;
                            case 2:
                                i2 = 1;
                                break;
                        }
                        return new C2397d(m18348a2, f, f2, 0, i, parseFloat2, parseFloat3, 1, f3, i2);
                    }
                    i2 = Integer.MIN_VALUE;
                    return new C2397d(m18348a2, f, f2, 0, i, parseFloat2, parseFloat3, 1, f3, i2);
                }
                f2 = parseFloat;
                i = 0;
                float f32 = 1.0f / c2393a.f10109b;
                m18348a = C2502q0.m18348a(xmlPullParser, "writingMode");
                if (m18348a != null) {
                }
                i2 = Integer.MIN_VALUE;
                return new C2397d(m18348a2, f, f2, 0, i, parseFloat2, parseFloat3, 1, f32, i2);
            }
            str = "Ignoring region without an extent";
        } else {
            str = "Ignoring region without an origin";
        }
        C2509u.m18303h("TtmlDecoder", str);
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0297, code lost:
        if (r3.equals("start") == false) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x018e, code lost:
        if (r3.equals("text") == false) goto L48;
     */
    /* renamed from: K */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static C2399f m18944K(XmlPullParser xmlPullParser, C2399f c2399f) {
        char c;
        String str;
        String valueOf;
        String str2;
        C2399f m18953B;
        Layout.Alignment alignment;
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            String attributeValue = xmlPullParser.getAttributeValue(i);
            String attributeName = xmlPullParser.getAttributeName(i);
            attributeName.hashCode();
            char c2 = 5;
            char c3 = 4;
            char c4 = 65535;
            switch (attributeName.hashCode()) {
                case -1550943582:
                    if (attributeName.equals("fontStyle")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case -1224696685:
                    if (attributeName.equals("fontFamily")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case -1065511464:
                    if (attributeName.equals("textAlign")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case -879295043:
                    if (attributeName.equals("textDecoration")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case -734428249:
                    if (attributeName.equals("fontWeight")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case 3355:
                    if (attributeName.equals("id")) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                case 3511770:
                    if (attributeName.equals("ruby")) {
                        c = 6;
                        break;
                    }
                    c = 65535;
                    break;
                case 94842723:
                    if (attributeName.equals("color")) {
                        c = 7;
                        break;
                    }
                    c = 65535;
                    break;
                case 110138194:
                    if (attributeName.equals("textCombine")) {
                        c = '\b';
                        break;
                    }
                    c = 65535;
                    break;
                case 365601008:
                    if (attributeName.equals("fontSize")) {
                        c = '\t';
                        break;
                    }
                    c = 65535;
                    break;
                case 1115953443:
                    if (attributeName.equals("rubyPosition")) {
                        c = '\n';
                        break;
                    }
                    c = 65535;
                    break;
                case 1287124693:
                    if (attributeName.equals("backgroundColor")) {
                        c = 11;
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
                    c2399f = m18953B(c2399f).m18889y("italic".equalsIgnoreCase(attributeValue));
                    continue;
                case 1:
                    c2399f = m18953B(c2399f).m18893u(attributeValue);
                    continue;
                case 2:
                    String m18421U0 = C2500p0.m18421U0(attributeValue);
                    m18421U0.hashCode();
                    switch (m18421U0.hashCode()) {
                        case -1364013995:
                            if (m18421U0.equals("center")) {
                                c3 = 0;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 100571:
                            if (m18421U0.equals("end")) {
                                c3 = 1;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 3317767:
                            if (m18421U0.equals("left")) {
                                c3 = 2;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 108511772:
                            if (m18421U0.equals("right")) {
                                c3 = 3;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 109757538:
                            break;
                        default:
                            c3 = 65535;
                            break;
                    }
                    switch (c3) {
                        case 0:
                            m18953B = m18953B(c2399f);
                            alignment = Layout.Alignment.ALIGN_CENTER;
                            c2399f = m18953B.m18916C(alignment);
                            continue;
                        case 1:
                        case 3:
                            m18953B = m18953B(c2399f);
                            alignment = Layout.Alignment.ALIGN_OPPOSITE;
                            c2399f = m18953B.m18916C(alignment);
                            continue;
                        case 2:
                        case 4:
                            m18953B = m18953B(c2399f);
                            alignment = Layout.Alignment.ALIGN_NORMAL;
                            c2399f = m18953B.m18916C(alignment);
                            continue;
                    }
                    break;
                case 3:
                    String m18421U02 = C2500p0.m18421U0(attributeValue);
                    m18421U02.hashCode();
                    switch (m18421U02.hashCode()) {
                        case -1461280213:
                            if (m18421U02.equals("nounderline")) {
                                c4 = 0;
                                break;
                            }
                            break;
                        case -1026963764:
                            if (m18421U02.equals("underline")) {
                                c4 = 1;
                                break;
                            }
                            break;
                        case 913457136:
                            if (m18421U02.equals("nolinethrough")) {
                                c4 = 2;
                                break;
                            }
                            break;
                        case 1679736913:
                            if (m18421U02.equals("linethrough")) {
                                c4 = 3;
                                break;
                            }
                            break;
                    }
                    switch (c4) {
                        case 0:
                            c2399f = m18953B(c2399f).m18914E(false);
                            continue;
                        case 1:
                            c2399f = m18953B(c2399f).m18914E(true);
                            continue;
                        case 2:
                            c2399f = m18953B(c2399f).m18888z(false);
                            continue;
                        case 3:
                            c2399f = m18953B(c2399f).m18888z(true);
                            continue;
                            continue;
                    }
                    break;
                case 4:
                    c2399f = m18953B(c2399f).m18895s("bold".equalsIgnoreCase(attributeValue));
                    continue;
                case 5:
                    if ("style".equals(xmlPullParser.getName())) {
                        c2399f = m18953B(c2399f).m18890x(attributeValue);
                    } else {
                        continue;
                    }
                case 6:
                    String m18421U03 = C2500p0.m18421U0(attributeValue);
                    m18421U03.hashCode();
                    switch (m18421U03.hashCode()) {
                        case -618561360:
                            if (m18421U03.equals("baseContainer")) {
                                c2 = 0;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case -410956671:
                            if (m18421U03.equals("container")) {
                                c2 = 1;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case -250518009:
                            if (m18421U03.equals("delimiter")) {
                                c2 = 2;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case -136074796:
                            if (m18421U03.equals("textContainer")) {
                                c2 = 3;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 3016401:
                            if (m18421U03.equals("base")) {
                                c2 = 4;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 3556653:
                            break;
                        default:
                            c2 = 65535;
                            break;
                    }
                    switch (c2) {
                        case 0:
                        case 4:
                            c2399f = m18953B(c2399f).m18917B(2);
                            continue;
                        case 1:
                            c2399f = m18953B(c2399f).m18917B(1);
                            continue;
                        case 2:
                            c2399f = m18953B(c2399f).m18917B(4);
                            continue;
                        case 3:
                        case 5:
                            c2399f = m18953B(c2399f).m18917B(3);
                            continue;
                            continue;
                    }
                    break;
                case 7:
                    c2399f = m18953B(c2399f);
                    try {
                        c2399f.m18894t(C2484j.m18519c(attributeValue));
                        continue;
                    } catch (IllegalArgumentException unused) {
                        str = "Failed parsing color value: ";
                        valueOf = String.valueOf(attributeValue);
                        if (valueOf.length() == 0) {
                            str2 = new String(str);
                            break;
                        }
                        str2 = str.concat(valueOf);
                        break;
                    }
                case '\b':
                    String m18421U04 = C2500p0.m18421U0(attributeValue);
                    m18421U04.hashCode();
                    if (m18421U04.equals("all")) {
                        c2399f = m18953B(c2399f).m18915D(true);
                    } else if (m18421U04.equals(Constants.CP_NONE)) {
                        c2399f = m18953B(c2399f).m18915D(false);
                        continue;
                    }
                case '\t':
                    try {
                        c2399f = m18953B(c2399f);
                        m18950E(attributeValue, c2399f);
                        continue;
                    } catch (C2345h unused2) {
                        str = "Failed parsing fontSize value: ";
                        valueOf = String.valueOf(attributeValue);
                        if (valueOf.length() == 0) {
                            str2 = new String(str);
                            break;
                        }
                        str2 = str.concat(valueOf);
                        break;
                    }
                case '\n':
                    String m18421U05 = C2500p0.m18421U0(attributeValue);
                    m18421U05.hashCode();
                    if (m18421U05.equals("before")) {
                        c2399f = m18953B(c2399f).m18918A(1);
                    } else if (m18421U05.equals("after")) {
                        c2399f = m18953B(c2399f).m18918A(2);
                        continue;
                    }
                case 11:
                    c2399f = m18953B(c2399f);
                    try {
                        c2399f.m18896r(C2484j.m18519c(attributeValue));
                        continue;
                    } catch (IllegalArgumentException unused3) {
                        str = "Failed parsing background value: ";
                        valueOf = String.valueOf(attributeValue);
                        if (valueOf.length() == 0) {
                            str2 = new String(str);
                            break;
                        }
                        str2 = str.concat(valueOf);
                        break;
                    }
                default:
            }
            C2509u.m18303h("TtmlDecoder", str2);
        }
        return c2399f;
    }

    /* renamed from: L */
    private static String[] m18943L(String str) {
        String trim = str.trim();
        return trim.isEmpty() ? new String[0] : C2500p0.m18435N0(trim, "\\s+");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00bf, code lost:
        if (r13.equals("ms") == false) goto L21;
     */
    /* renamed from: M */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static long m18942M(String str, C2394b c2394b) {
        double d;
        double d2;
        String group;
        String group2;
        Matcher matcher = f10099o.matcher(str);
        char c = 4;
        if (matcher.matches()) {
            double parseLong = (Long.parseLong((String) C2469f.m18567e(matcher.group(1))) * 3600) + (Long.parseLong((String) C2469f.m18567e(matcher.group(2))) * 60) + Long.parseLong((String) C2469f.m18567e(matcher.group(3)));
            String group3 = matcher.group(4);
            double d3 = 0.0d;
            double parseDouble = parseLong + (group3 != null ? Double.parseDouble(group3) : 0.0d) + (matcher.group(5) != null ? ((float) Long.parseLong(group)) / c2394b.f10110a : 0.0d);
            if (matcher.group(6) != null) {
                d3 = (Long.parseLong(group2) / c2394b.f10111b) / c2394b.f10110a;
            }
            return (long) ((parseDouble + d3) * 1000000.0d);
        }
        Matcher matcher2 = f10100p.matcher(str);
        if (!matcher2.matches()) {
            String valueOf = String.valueOf(str);
            throw new C2345h(valueOf.length() != 0 ? "Malformed time expression: ".concat(valueOf) : new String("Malformed time expression: "));
        }
        double parseDouble2 = Double.parseDouble((String) C2469f.m18567e(matcher2.group(1)));
        String str2 = (String) C2469f.m18567e(matcher2.group(2));
        str2.hashCode();
        switch (str2.hashCode()) {
            case 102:
                if (str2.equals("f")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 104:
                if (str2.equals("h")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 109:
                if (str2.equals("m")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 116:
                if (str2.equals(C6817am.f26898aH)) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 3494:
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
                d = c2394b.f10110a;
                parseDouble2 /= d;
                return (long) (parseDouble2 * 1000000.0d);
            case 1:
                d2 = 3600.0d;
                parseDouble2 *= d2;
                return (long) (parseDouble2 * 1000000.0d);
            case 2:
                d2 = 60.0d;
                parseDouble2 *= d2;
                return (long) (parseDouble2 * 1000000.0d);
            case 3:
                d = c2394b.f10112c;
                parseDouble2 /= d;
                return (long) (parseDouble2 * 1000000.0d);
            case 4:
                d = 1000.0d;
                parseDouble2 /= d;
                return (long) (parseDouble2 * 1000000.0d);
            default:
                return (long) (parseDouble2 * 1000000.0d);
        }
    }

    /* renamed from: N */
    private static C2395c m18941N(XmlPullParser xmlPullParser) {
        String m18348a = C2502q0.m18348a(xmlPullParser, "extent");
        if (m18348a == null) {
            return null;
        }
        Matcher matcher = f10103s.matcher(m18348a);
        if (!matcher.matches()) {
            C2509u.m18303h("TtmlDecoder", m18348a.length() != 0 ? "Ignoring non-pixel tts extent: ".concat(m18348a) : new String("Ignoring non-pixel tts extent: "));
            return null;
        }
        try {
            return new C2395c(Integer.parseInt((String) C2469f.m18567e(matcher.group(1))), Integer.parseInt((String) C2469f.m18567e(matcher.group(2))));
        } catch (NumberFormatException unused) {
            C2509u.m18303h("TtmlDecoder", m18348a.length() != 0 ? "Ignoring malformed tts extent: ".concat(m18348a) : new String("Ignoring malformed tts extent: "));
            return null;
        }
    }

    @Override // p063c.p120j.p121a.p122a.p156n2.AbstractC2341d
    /* renamed from: y */
    protected AbstractC2343f mo18802y(byte[] bArr, int i, boolean z) {
        C2394b c2394b;
        try {
            XmlPullParser newPullParser = this.f10107w.newPullParser();
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            HashMap hashMap3 = new HashMap();
            hashMap2.put("", new C2397d(""));
            C2395c c2395c = null;
            newPullParser.setInput(new ByteArrayInputStream(bArr, 0, i), null);
            ArrayDeque arrayDeque = new ArrayDeque();
            C2394b c2394b2 = f10105u;
            C2393a c2393a = f10106v;
            C2400g c2400g = null;
            int i2 = 0;
            for (int eventType = newPullParser.getEventType(); eventType != 1; eventType = newPullParser.getEventType()) {
                C2396c c2396c = (C2396c) arrayDeque.peek();
                if (i2 == 0) {
                    String name = newPullParser.getName();
                    if (eventType == 2) {
                        if ("tt".equals(name)) {
                            c2394b2 = m18949F(newPullParser);
                            c2393a = m18951D(newPullParser, f10106v);
                            c2395c = m18941N(newPullParser);
                        }
                        C2395c c2395c2 = c2395c;
                        C2394b c2394b3 = c2394b2;
                        C2393a c2393a2 = c2393a;
                        if (!m18952C(name)) {
                            String valueOf = String.valueOf(newPullParser.getName());
                            C2509u.m18305f("TtmlDecoder", valueOf.length() != 0 ? "Ignoring unsupported tag: ".concat(valueOf) : new String("Ignoring unsupported tag: "));
                            i2++;
                            c2394b2 = c2394b3;
                        } else {
                            if ("head".equals(name)) {
                                c2394b = c2394b3;
                                m18948G(newPullParser, hashMap, c2393a2, c2395c2, hashMap2, hashMap3);
                            } else {
                                c2394b = c2394b3;
                                try {
                                    C2396c m18946I = m18946I(newPullParser, c2396c, hashMap2, c2394b);
                                    arrayDeque.push(m18946I);
                                    if (c2396c != null) {
                                        c2396c.m18940a(m18946I);
                                    }
                                } catch (C2345h e) {
                                    C2509u.m18302i("TtmlDecoder", "Suppressing parser error", e);
                                    i2++;
                                }
                            }
                            c2394b2 = c2394b;
                        }
                        c2395c = c2395c2;
                        c2393a = c2393a2;
                    } else if (eventType == 4) {
                        ((C2396c) C2469f.m18567e(c2396c)).m18940a(C2396c.m18937d(newPullParser.getText()));
                    } else if (eventType == 3) {
                        if (newPullParser.getName().equals("tt")) {
                            c2400g = new C2400g((C2396c) C2469f.m18567e((C2396c) arrayDeque.peek()), hashMap, hashMap2, hashMap3);
                        }
                        arrayDeque.pop();
                    }
                } else if (eventType == 2) {
                    i2++;
                } else if (eventType == 3) {
                    i2--;
                }
                newPullParser.next();
            }
            if (c2400g != null) {
                return c2400g;
            }
            throw new C2345h("No TTML subtitles found");
        } catch (IOException e2) {
            throw new IllegalStateException("Unexpected error when reading input.", e2);
        } catch (XmlPullParserException e3) {
            throw new C2345h("Unable to decode source", e3);
        }
    }
}
