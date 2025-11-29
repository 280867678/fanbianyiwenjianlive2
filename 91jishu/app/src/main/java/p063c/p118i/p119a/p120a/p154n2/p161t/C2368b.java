package p063c.p118i.p119a.p120a.p154n2.p161t;

import android.text.Layout;
import com.efs.sdk.base.Constants;
import com.umeng.analytics.pro.C6475am;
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
import p063c.p118i.p119a.p120a.p154n2.AbstractC2317d;
import p063c.p118i.p119a.p120a.p154n2.AbstractC2319f;
import p063c.p118i.p119a.p120a.p154n2.C2321h;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2460j;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p119a.p120a.p165p2.C2478q0;
import p063c.p118i.p119a.p120a.p165p2.C2485u;

/* renamed from: c.i.a.a.n2.t.b */
/* loaded from: classes.dex */
public final class C2368b extends AbstractC2317d {

    /* renamed from: o */
    private static final Pattern f10071o = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");

    /* renamed from: p */
    private static final Pattern f10072p = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");

    /* renamed from: q */
    private static final Pattern f10073q = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");

    /* renamed from: r */
    private static final Pattern f10074r = Pattern.compile("^(\\d+\\.?\\d*?)% (\\d+\\.?\\d*?)%$");

    /* renamed from: s */
    private static final Pattern f10075s = Pattern.compile("^(\\d+\\.?\\d*?)px (\\d+\\.?\\d*?)px$");

    /* renamed from: t */
    private static final Pattern f10076t = Pattern.compile("^(\\d+) (\\d+)$");

    /* renamed from: u */
    private static final C2370b f10077u = new C2370b(30.0f, 1, 1);

    /* renamed from: v */
    private static final C2369a f10078v = new C2369a(32, 15);

    /* renamed from: w */
    private final XmlPullParserFactory f10079w;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.n2.t.b$a */
    /* loaded from: classes.dex */
    public static final class C2369a {

        /* renamed from: a */
        final int f10080a;

        /* renamed from: b */
        final int f10081b;

        C2369a(int i, int i2) {
            this.f10080a = i;
            this.f10081b = i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.n2.t.b$b */
    /* loaded from: classes.dex */
    public static final class C2370b {

        /* renamed from: a */
        final float f10082a;

        /* renamed from: b */
        final int f10083b;

        /* renamed from: c */
        final int f10084c;

        C2370b(float f, int i, int i2) {
            this.f10082a = f;
            this.f10083b = i;
            this.f10084c = i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.n2.t.b$c */
    /* loaded from: classes.dex */
    public static final class C2371c {

        /* renamed from: a */
        final int f10085a;

        /* renamed from: b */
        final int f10086b;

        C2371c(int i, int i2) {
            this.f10085a = i;
            this.f10086b = i2;
        }
    }

    public C2368b() {
        super("TtmlDecoder");
        try {
            XmlPullParserFactory newInstance = XmlPullParserFactory.newInstance();
            this.f10079w = newInstance;
            newInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e);
        }
    }

    /* renamed from: B */
    private static C2375f m17946B(C2375f c2375f) {
        return c2375f == null ? new C2375f() : c2375f;
    }

    /* renamed from: C */
    private static boolean m17945C(String str) {
        return str.equals("tt") || str.equals("head") || str.equals("body") || str.equals("div") || str.equals(C6475am.f26182ax) || str.equals("span") || str.equals("br") || str.equals("style") || str.equals("styling") || str.equals("layout") || str.equals("region") || str.equals("metadata") || str.equals("image") || str.equals("data") || str.equals("information");
    }

    /* renamed from: D */
    private static C2369a m17944D(XmlPullParser xmlPullParser, C2369a c2369a) {
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "cellResolution");
        if (attributeValue == null) {
            return c2369a;
        }
        Matcher matcher = f10076t.matcher(attributeValue);
        if (!matcher.matches()) {
            C2485u.m17296h("TtmlDecoder", attributeValue.length() != 0 ? "Ignoring malformed cell resolution: ".concat(attributeValue) : new String("Ignoring malformed cell resolution: "));
            return c2369a;
        }
        try {
            int parseInt = Integer.parseInt((String) C2445f.m17560e(matcher.group(1)));
            int parseInt2 = Integer.parseInt((String) C2445f.m17560e(matcher.group(2)));
            if (parseInt != 0 && parseInt2 != 0) {
                return new C2369a(parseInt, parseInt2);
            }
            StringBuilder sb = new StringBuilder(47);
            sb.append("Invalid cell resolution ");
            sb.append(parseInt);
            sb.append(" ");
            sb.append(parseInt2);
            throw new C2321h(sb.toString());
        } catch (NumberFormatException unused) {
            C2485u.m17296h("TtmlDecoder", attributeValue.length() != 0 ? "Ignoring malformed cell resolution: ".concat(attributeValue) : new String("Ignoring malformed cell resolution: "));
            return c2369a;
        }
    }

    /* renamed from: E */
    private static void m17943E(String str, C2375f c2375f) {
        Matcher matcher;
        String[] m17428N0 = C2476p0.m17428N0(str, "\\s+");
        if (m17428N0.length == 1) {
            matcher = f10073q.matcher(str);
        } else if (m17428N0.length != 2) {
            int length = m17428N0.length;
            StringBuilder sb = new StringBuilder(52);
            sb.append("Invalid number of entries for fontSize: ");
            sb.append(length);
            sb.append(".");
            throw new C2321h(sb.toString());
        } else {
            matcher = f10073q.matcher(m17428N0[1]);
            C2485u.m17296h("TtmlDecoder", "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
        }
        if (!matcher.matches()) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 36);
            sb2.append("Invalid expression for fontSize: '");
            sb2.append(str);
            sb2.append("'.");
            throw new C2321h(sb2.toString());
        }
        String str2 = (String) C2445f.m17560e(matcher.group(3));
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
                c2375f.m17884w(3);
                break;
            case 1:
                c2375f.m17884w(2);
                break;
            case 2:
                c2375f.m17884w(1);
                break;
            default:
                StringBuilder sb3 = new StringBuilder(str2.length() + 30);
                sb3.append("Invalid unit for fontSize: '");
                sb3.append(str2);
                sb3.append("'.");
                throw new C2321h(sb3.toString());
        }
        c2375f.m17885v(Float.parseFloat((String) C2445f.m17560e(matcher.group(1))));
    }

    /* renamed from: F */
    private static C2370b m17942F(XmlPullParser xmlPullParser) {
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRate");
        int parseInt = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
        float f = 1.0f;
        String attributeValue2 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRateMultiplier");
        if (attributeValue2 != null) {
            String[] m17428N0 = C2476p0.m17428N0(attributeValue2, " ");
            if (m17428N0.length != 2) {
                throw new C2321h("frameRateMultiplier doesn't have 2 parts");
            }
            f = Integer.parseInt(m17428N0[0]) / Integer.parseInt(m17428N0[1]);
        }
        C2370b c2370b = f10077u;
        int i = c2370b.f10083b;
        String attributeValue3 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "subFrameRate");
        if (attributeValue3 != null) {
            i = Integer.parseInt(attributeValue3);
        }
        int i2 = c2370b.f10084c;
        String attributeValue4 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "tickRate");
        if (attributeValue4 != null) {
            i2 = Integer.parseInt(attributeValue4);
        }
        return new C2370b(parseInt * f, i, i2);
    }

    /* renamed from: G */
    private static Map<String, C2375f> m17941G(XmlPullParser xmlPullParser, Map<String, C2375f> map, C2369a c2369a, C2371c c2371c, Map<String, C2373d> map2, Map<String, String> map3) {
        do {
            xmlPullParser.next();
            if (C2478q0.m17336f(xmlPullParser, "style")) {
                String m17341a = C2478q0.m17341a(xmlPullParser, "style");
                C2375f m17937K = m17937K(xmlPullParser, new C2375f());
                if (m17341a != null) {
                    for (String str : m17936L(m17341a)) {
                        m17937K.m17906a(map.get(str));
                    }
                }
                String m17900g = m17937K.m17900g();
                if (m17900g != null) {
                    map.put(m17900g, m17937K);
                }
            } else if (C2478q0.m17336f(xmlPullParser, "region")) {
                C2373d m17938J = m17938J(xmlPullParser, c2369a, c2371c);
                if (m17938J != null) {
                    map2.put(m17938J.f10100a, m17938J);
                }
            } else if (C2478q0.m17336f(xmlPullParser, "metadata")) {
                m17940H(xmlPullParser, map3);
            }
        } while (!C2478q0.m17338d(xmlPullParser, "head"));
        return map;
    }

    /* renamed from: H */
    private static void m17940H(XmlPullParser xmlPullParser, Map<String, String> map) {
        String m17341a;
        do {
            xmlPullParser.next();
            if (C2478q0.m17336f(xmlPullParser, "image") && (m17341a = C2478q0.m17341a(xmlPullParser, "id")) != null) {
                map.put(m17341a, xmlPullParser.nextText());
            }
        } while (!C2478q0.m17338d(xmlPullParser, "metadata"));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: I */
    private static C2372c m17939I(XmlPullParser xmlPullParser, C2372c c2372c, Map<String, C2373d> map, C2370b c2370b) {
        long j;
        long j2;
        char c;
        int attributeCount = xmlPullParser.getAttributeCount();
        C2375f m17937K = m17937K(xmlPullParser, null);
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
                    j5 = m17935M(attributeValue, c2370b);
                    break;
                case 2:
                    j4 = m17935M(attributeValue, c2370b);
                    break;
                case 3:
                    j3 = m17935M(attributeValue, c2370b);
                    break;
                case 4:
                    String[] m17936L = m17936L(attributeValue);
                    if (m17936L.length > 0) {
                        strArr = m17936L;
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
        if (c2372c != null) {
            long j6 = c2372c.f10090d;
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
            } else if (c2372c != null) {
                long j8 = c2372c.f10091e;
                if (j8 != j) {
                    j2 = j8;
                }
            }
            return C2372c.m17931c(xmlPullParser.getName(), j7, j2, m17937K, strArr, str2, str, c2372c);
        }
        j2 = j4;
        return C2372c.m17931c(xmlPullParser.getName(), j7, j2, m17937K, strArr, str2, str, c2372c);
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
    private static C2373d m17938J(XmlPullParser xmlPullParser, C2369a c2369a, C2371c c2371c) {
        String str;
        float parseFloat;
        float f;
        float parseFloat2;
        float parseFloat3;
        float f2;
        int i;
        String m17341a;
        int i2;
        String m17341a2 = C2478q0.m17341a(xmlPullParser, "id");
        if (m17341a2 == null) {
            return null;
        }
        String m17341a3 = C2478q0.m17341a(xmlPullParser, "origin");
        if (m17341a3 != null) {
            Pattern pattern = f10074r;
            Matcher matcher = pattern.matcher(m17341a3);
            Pattern pattern2 = f10075s;
            Matcher matcher2 = pattern2.matcher(m17341a3);
            if (matcher.matches()) {
                try {
                    float parseFloat4 = Float.parseFloat((String) C2445f.m17560e(matcher.group(1))) / 100.0f;
                    parseFloat = Float.parseFloat((String) C2445f.m17560e(matcher.group(2))) / 100.0f;
                    f = parseFloat4;
                } catch (NumberFormatException unused) {
                    C2485u.m17296h("TtmlDecoder", m17341a3.length() != 0 ? "Ignoring region with malformed origin: ".concat(m17341a3) : new String("Ignoring region with malformed origin: "));
                    return null;
                }
            } else if (!matcher2.matches()) {
                C2485u.m17296h("TtmlDecoder", m17341a3.length() != 0 ? "Ignoring region with unsupported origin: ".concat(m17341a3) : new String("Ignoring region with unsupported origin: "));
                return null;
            } else if (c2371c == null) {
                C2485u.m17296h("TtmlDecoder", m17341a3.length() != 0 ? "Ignoring region with missing tts:extent: ".concat(m17341a3) : new String("Ignoring region with missing tts:extent: "));
                return null;
            } else {
                try {
                    int parseInt = Integer.parseInt((String) C2445f.m17560e(matcher2.group(1)));
                    int parseInt2 = Integer.parseInt((String) C2445f.m17560e(matcher2.group(2)));
                    f = parseInt / c2371c.f10085a;
                    parseFloat = parseInt2 / c2371c.f10086b;
                } catch (NumberFormatException unused2) {
                    C2485u.m17296h("TtmlDecoder", m17341a3.length() != 0 ? "Ignoring region with malformed origin: ".concat(m17341a3) : new String("Ignoring region with malformed origin: "));
                    return null;
                }
            }
            String m17341a4 = C2478q0.m17341a(xmlPullParser, "extent");
            if (m17341a4 != null) {
                Matcher matcher3 = pattern.matcher(m17341a4);
                Matcher matcher4 = pattern2.matcher(m17341a4);
                if (matcher3.matches()) {
                    try {
                        parseFloat2 = Float.parseFloat((String) C2445f.m17560e(matcher3.group(1))) / 100.0f;
                        parseFloat3 = Float.parseFloat((String) C2445f.m17560e(matcher3.group(2))) / 100.0f;
                    } catch (NumberFormatException unused3) {
                        C2485u.m17296h("TtmlDecoder", m17341a3.length() != 0 ? "Ignoring region with malformed extent: ".concat(m17341a3) : new String("Ignoring region with malformed extent: "));
                        return null;
                    }
                } else if (!matcher4.matches()) {
                    C2485u.m17296h("TtmlDecoder", m17341a3.length() != 0 ? "Ignoring region with unsupported extent: ".concat(m17341a3) : new String("Ignoring region with unsupported extent: "));
                    return null;
                } else if (c2371c == null) {
                    C2485u.m17296h("TtmlDecoder", m17341a3.length() != 0 ? "Ignoring region with missing tts:extent: ".concat(m17341a3) : new String("Ignoring region with missing tts:extent: "));
                    return null;
                } else {
                    try {
                        int parseInt3 = Integer.parseInt((String) C2445f.m17560e(matcher4.group(1)));
                        int parseInt4 = Integer.parseInt((String) C2445f.m17560e(matcher4.group(2)));
                        parseFloat2 = parseInt3 / c2371c.f10085a;
                        parseFloat3 = parseInt4 / c2371c.f10086b;
                    } catch (NumberFormatException unused4) {
                        C2485u.m17296h("TtmlDecoder", m17341a3.length() != 0 ? "Ignoring region with malformed extent: ".concat(m17341a3) : new String("Ignoring region with malformed extent: "));
                        return null;
                    }
                }
                String m17341a5 = C2478q0.m17341a(xmlPullParser, "displayAlign");
                char c = 0;
                if (m17341a5 != null) {
                    String m17414U0 = C2476p0.m17414U0(m17341a5);
                    m17414U0.hashCode();
                    if (m17414U0.equals("center")) {
                        f2 = parseFloat + (parseFloat3 / 2.0f);
                        i = 1;
                    } else if (m17414U0.equals("after")) {
                        f2 = parseFloat + parseFloat3;
                        i = 2;
                    }
                    float f3 = 1.0f / c2369a.f10081b;
                    m17341a = C2478q0.m17341a(xmlPullParser, "writingMode");
                    if (m17341a != null) {
                        String m17414U02 = C2476p0.m17414U0(m17341a);
                        m17414U02.hashCode();
                        switch (m17414U02.hashCode()) {
                            case 3694:
                                break;
                            case 3553396:
                                if (m17414U02.equals("tblr")) {
                                    c = 1;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 3553576:
                                if (m17414U02.equals("tbrl")) {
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
                        return new C2373d(m17341a2, f, f2, 0, i, parseFloat2, parseFloat3, 1, f3, i2);
                    }
                    i2 = Integer.MIN_VALUE;
                    return new C2373d(m17341a2, f, f2, 0, i, parseFloat2, parseFloat3, 1, f3, i2);
                }
                f2 = parseFloat;
                i = 0;
                float f32 = 1.0f / c2369a.f10081b;
                m17341a = C2478q0.m17341a(xmlPullParser, "writingMode");
                if (m17341a != null) {
                }
                i2 = Integer.MIN_VALUE;
                return new C2373d(m17341a2, f, f2, 0, i, parseFloat2, parseFloat3, 1, f32, i2);
            }
            str = "Ignoring region without an extent";
        } else {
            str = "Ignoring region without an origin";
        }
        C2485u.m17296h("TtmlDecoder", str);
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
    private static C2375f m17937K(XmlPullParser xmlPullParser, C2375f c2375f) {
        char c;
        String str;
        String valueOf;
        String str2;
        C2375f m17946B;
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
                    c2375f = m17946B(c2375f).m17882y("italic".equalsIgnoreCase(attributeValue));
                    continue;
                case 1:
                    c2375f = m17946B(c2375f).m17886u(attributeValue);
                    continue;
                case 2:
                    String m17414U0 = C2476p0.m17414U0(attributeValue);
                    m17414U0.hashCode();
                    switch (m17414U0.hashCode()) {
                        case -1364013995:
                            if (m17414U0.equals("center")) {
                                c3 = 0;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 100571:
                            if (m17414U0.equals("end")) {
                                c3 = 1;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 3317767:
                            if (m17414U0.equals("left")) {
                                c3 = 2;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 108511772:
                            if (m17414U0.equals("right")) {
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
                            m17946B = m17946B(c2375f);
                            alignment = Layout.Alignment.ALIGN_CENTER;
                            c2375f = m17946B.m17909C(alignment);
                            continue;
                        case 1:
                        case 3:
                            m17946B = m17946B(c2375f);
                            alignment = Layout.Alignment.ALIGN_OPPOSITE;
                            c2375f = m17946B.m17909C(alignment);
                            continue;
                        case 2:
                        case 4:
                            m17946B = m17946B(c2375f);
                            alignment = Layout.Alignment.ALIGN_NORMAL;
                            c2375f = m17946B.m17909C(alignment);
                            continue;
                    }
                    break;
                case 3:
                    String m17414U02 = C2476p0.m17414U0(attributeValue);
                    m17414U02.hashCode();
                    switch (m17414U02.hashCode()) {
                        case -1461280213:
                            if (m17414U02.equals("nounderline")) {
                                c4 = 0;
                                break;
                            }
                            break;
                        case -1026963764:
                            if (m17414U02.equals("underline")) {
                                c4 = 1;
                                break;
                            }
                            break;
                        case 913457136:
                            if (m17414U02.equals("nolinethrough")) {
                                c4 = 2;
                                break;
                            }
                            break;
                        case 1679736913:
                            if (m17414U02.equals("linethrough")) {
                                c4 = 3;
                                break;
                            }
                            break;
                    }
                    switch (c4) {
                        case 0:
                            c2375f = m17946B(c2375f).m17907E(false);
                            continue;
                        case 1:
                            c2375f = m17946B(c2375f).m17907E(true);
                            continue;
                        case 2:
                            c2375f = m17946B(c2375f).m17881z(false);
                            continue;
                        case 3:
                            c2375f = m17946B(c2375f).m17881z(true);
                            continue;
                            continue;
                    }
                    break;
                case 4:
                    c2375f = m17946B(c2375f).m17888s("bold".equalsIgnoreCase(attributeValue));
                    continue;
                case 5:
                    if ("style".equals(xmlPullParser.getName())) {
                        c2375f = m17946B(c2375f).m17883x(attributeValue);
                    } else {
                        continue;
                    }
                case 6:
                    String m17414U03 = C2476p0.m17414U0(attributeValue);
                    m17414U03.hashCode();
                    switch (m17414U03.hashCode()) {
                        case -618561360:
                            if (m17414U03.equals("baseContainer")) {
                                c2 = 0;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case -410956671:
                            if (m17414U03.equals("container")) {
                                c2 = 1;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case -250518009:
                            if (m17414U03.equals("delimiter")) {
                                c2 = 2;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case -136074796:
                            if (m17414U03.equals("textContainer")) {
                                c2 = 3;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 3016401:
                            if (m17414U03.equals("base")) {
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
                            c2375f = m17946B(c2375f).m17910B(2);
                            continue;
                        case 1:
                            c2375f = m17946B(c2375f).m17910B(1);
                            continue;
                        case 2:
                            c2375f = m17946B(c2375f).m17910B(4);
                            continue;
                        case 3:
                        case 5:
                            c2375f = m17946B(c2375f).m17910B(3);
                            continue;
                            continue;
                    }
                    break;
                case 7:
                    c2375f = m17946B(c2375f);
                    try {
                        c2375f.m17887t(C2460j.m17512c(attributeValue));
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
                    String m17414U04 = C2476p0.m17414U0(attributeValue);
                    m17414U04.hashCode();
                    if (m17414U04.equals("all")) {
                        c2375f = m17946B(c2375f).m17908D(true);
                    } else if (m17414U04.equals(Constants.CP_NONE)) {
                        c2375f = m17946B(c2375f).m17908D(false);
                        continue;
                    }
                case '\t':
                    try {
                        c2375f = m17946B(c2375f);
                        m17943E(attributeValue, c2375f);
                        continue;
                    } catch (C2321h unused2) {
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
                    String m17414U05 = C2476p0.m17414U0(attributeValue);
                    m17414U05.hashCode();
                    if (m17414U05.equals("before")) {
                        c2375f = m17946B(c2375f).m17911A(1);
                    } else if (m17414U05.equals("after")) {
                        c2375f = m17946B(c2375f).m17911A(2);
                        continue;
                    }
                case 11:
                    c2375f = m17946B(c2375f);
                    try {
                        c2375f.m17889r(C2460j.m17512c(attributeValue));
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
            C2485u.m17296h("TtmlDecoder", str2);
        }
        return c2375f;
    }

    /* renamed from: L */
    private static String[] m17936L(String str) {
        String trim = str.trim();
        return trim.isEmpty() ? new String[0] : C2476p0.m17428N0(trim, "\\s+");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00bf, code lost:
        if (r13.equals("ms") == false) goto L21;
     */
    /* renamed from: M */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static long m17935M(String str, C2370b c2370b) {
        double d;
        double d2;
        String group;
        String group2;
        Matcher matcher = f10071o.matcher(str);
        char c = 4;
        if (matcher.matches()) {
            double parseLong = (Long.parseLong((String) C2445f.m17560e(matcher.group(1))) * 3600) + (Long.parseLong((String) C2445f.m17560e(matcher.group(2))) * 60) + Long.parseLong((String) C2445f.m17560e(matcher.group(3)));
            String group3 = matcher.group(4);
            double d3 = 0.0d;
            double parseDouble = parseLong + (group3 != null ? Double.parseDouble(group3) : 0.0d) + (matcher.group(5) != null ? ((float) Long.parseLong(group)) / c2370b.f10082a : 0.0d);
            if (matcher.group(6) != null) {
                d3 = (Long.parseLong(group2) / c2370b.f10083b) / c2370b.f10082a;
            }
            return (long) ((parseDouble + d3) * 1000000.0d);
        }
        Matcher matcher2 = f10072p.matcher(str);
        if (!matcher2.matches()) {
            String valueOf = String.valueOf(str);
            throw new C2321h(valueOf.length() != 0 ? "Malformed time expression: ".concat(valueOf) : new String("Malformed time expression: "));
        }
        double parseDouble2 = Double.parseDouble((String) C2445f.m17560e(matcher2.group(1)));
        String str2 = (String) C2445f.m17560e(matcher2.group(2));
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
                if (str2.equals(C6475am.f26140aH)) {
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
                d = c2370b.f10082a;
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
                d = c2370b.f10084c;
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
    private static C2371c m17934N(XmlPullParser xmlPullParser) {
        String m17341a = C2478q0.m17341a(xmlPullParser, "extent");
        if (m17341a == null) {
            return null;
        }
        Matcher matcher = f10075s.matcher(m17341a);
        if (!matcher.matches()) {
            C2485u.m17296h("TtmlDecoder", m17341a.length() != 0 ? "Ignoring non-pixel tts extent: ".concat(m17341a) : new String("Ignoring non-pixel tts extent: "));
            return null;
        }
        try {
            return new C2371c(Integer.parseInt((String) C2445f.m17560e(matcher.group(1))), Integer.parseInt((String) C2445f.m17560e(matcher.group(2))));
        } catch (NumberFormatException unused) {
            C2485u.m17296h("TtmlDecoder", m17341a.length() != 0 ? "Ignoring malformed tts extent: ".concat(m17341a) : new String("Ignoring malformed tts extent: "));
            return null;
        }
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2317d
    /* renamed from: y */
    protected AbstractC2319f mo17795y(byte[] bArr, int i, boolean z) {
        C2370b c2370b;
        try {
            XmlPullParser newPullParser = this.f10079w.newPullParser();
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            HashMap hashMap3 = new HashMap();
            hashMap2.put("", new C2373d(""));
            C2371c c2371c = null;
            newPullParser.setInput(new ByteArrayInputStream(bArr, 0, i), null);
            ArrayDeque arrayDeque = new ArrayDeque();
            C2370b c2370b2 = f10077u;
            C2369a c2369a = f10078v;
            C2376g c2376g = null;
            int i2 = 0;
            for (int eventType = newPullParser.getEventType(); eventType != 1; eventType = newPullParser.getEventType()) {
                C2372c c2372c = (C2372c) arrayDeque.peek();
                if (i2 == 0) {
                    String name = newPullParser.getName();
                    if (eventType == 2) {
                        if ("tt".equals(name)) {
                            c2370b2 = m17942F(newPullParser);
                            c2369a = m17944D(newPullParser, f10078v);
                            c2371c = m17934N(newPullParser);
                        }
                        C2371c c2371c2 = c2371c;
                        C2370b c2370b3 = c2370b2;
                        C2369a c2369a2 = c2369a;
                        if (!m17945C(name)) {
                            String valueOf = String.valueOf(newPullParser.getName());
                            C2485u.m17298f("TtmlDecoder", valueOf.length() != 0 ? "Ignoring unsupported tag: ".concat(valueOf) : new String("Ignoring unsupported tag: "));
                            i2++;
                            c2370b2 = c2370b3;
                        } else {
                            if ("head".equals(name)) {
                                c2370b = c2370b3;
                                m17941G(newPullParser, hashMap, c2369a2, c2371c2, hashMap2, hashMap3);
                            } else {
                                c2370b = c2370b3;
                                try {
                                    C2372c m17939I = m17939I(newPullParser, c2372c, hashMap2, c2370b);
                                    arrayDeque.push(m17939I);
                                    if (c2372c != null) {
                                        c2372c.m17933a(m17939I);
                                    }
                                } catch (C2321h e) {
                                    C2485u.m17295i("TtmlDecoder", "Suppressing parser error", e);
                                    i2++;
                                }
                            }
                            c2370b2 = c2370b;
                        }
                        c2371c = c2371c2;
                        c2369a = c2369a2;
                    } else if (eventType == 4) {
                        ((C2372c) C2445f.m17560e(c2372c)).m17933a(C2372c.m17930d(newPullParser.getText()));
                    } else if (eventType == 3) {
                        if (newPullParser.getName().equals("tt")) {
                            c2376g = new C2376g((C2372c) C2445f.m17560e((C2372c) arrayDeque.peek()), hashMap, hashMap2, hashMap3);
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
            if (c2376g != null) {
                return c2376g;
            }
            throw new C2321h("No TTML subtitles found");
        } catch (IOException e2) {
            throw new IllegalStateException("Unexpected error when reading input.", e2);
        } catch (XmlPullParserException e3) {
            throw new C2321h("Unable to decode source", e3);
        }
    }
}
