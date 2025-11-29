package p063c.p118i.p119a.p120a.p154n2.p161t;

import android.text.Layout;
import com.efs.sdk.base.Constants;
import com.umeng.analytics.pro.C6448am;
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
import p063c.p118i.p119a.p120a.p154n2.AbstractC2299d;
import p063c.p118i.p119a.p120a.p154n2.AbstractC2301f;
import p063c.p118i.p119a.p120a.p154n2.C2303h;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2442j;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p119a.p120a.p165p2.C2460q0;
import p063c.p118i.p119a.p120a.p165p2.C2467u;

/* renamed from: c.i.a.a.n2.t.b */
/* loaded from: classes.dex */
public final class C2350b extends AbstractC2299d {

    /* renamed from: o */
    private static final Pattern f10065o = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");

    /* renamed from: p */
    private static final Pattern f10066p = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");

    /* renamed from: q */
    private static final Pattern f10067q = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");

    /* renamed from: r */
    private static final Pattern f10068r = Pattern.compile("^(\\d+\\.?\\d*?)% (\\d+\\.?\\d*?)%$");

    /* renamed from: s */
    private static final Pattern f10069s = Pattern.compile("^(\\d+\\.?\\d*?)px (\\d+\\.?\\d*?)px$");

    /* renamed from: t */
    private static final Pattern f10070t = Pattern.compile("^(\\d+) (\\d+)$");

    /* renamed from: u */
    private static final C2352b f10071u = new C2352b(30.0f, 1, 1);

    /* renamed from: v */
    private static final C2351a f10072v = new C2351a(32, 15);

    /* renamed from: w */
    private final XmlPullParserFactory f10073w;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.n2.t.b$a */
    /* loaded from: classes.dex */
    public static final class C2351a {

        /* renamed from: a */
        final int f10074a;

        /* renamed from: b */
        final int f10075b;

        C2351a(int i, int i2) {
            this.f10074a = i;
            this.f10075b = i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.n2.t.b$b */
    /* loaded from: classes.dex */
    public static final class C2352b {

        /* renamed from: a */
        final float f10076a;

        /* renamed from: b */
        final int f10077b;

        /* renamed from: c */
        final int f10078c;

        C2352b(float f, int i, int i2) {
            this.f10076a = f;
            this.f10077b = i;
            this.f10078c = i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.n2.t.b$c */
    /* loaded from: classes.dex */
    public static final class C2353c {

        /* renamed from: a */
        final int f10079a;

        /* renamed from: b */
        final int f10080b;

        C2353c(int i, int i2) {
            this.f10079a = i;
            this.f10080b = i2;
        }
    }

    public C2350b() {
        super("TtmlDecoder");
        try {
            XmlPullParserFactory newInstance = XmlPullParserFactory.newInstance();
            this.f10073w = newInstance;
            newInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e);
        }
    }

    /* renamed from: B */
    private static C2357f m11321B(C2357f c2357f) {
        return c2357f == null ? new C2357f() : c2357f;
    }

    /* renamed from: C */
    private static boolean m11322C(String str) {
        return str.equals("tt") || str.equals("head") || str.equals("body") || str.equals("div") || str.equals(C6448am.f24021ax) || str.equals("span") || str.equals("br") || str.equals("style") || str.equals("styling") || str.equals("layout") || str.equals("region") || str.equals("metadata") || str.equals("image") || str.equals("data") || str.equals("information");
    }

    /* renamed from: D */
    private static C2351a m11323D(XmlPullParser xmlPullParser, C2351a c2351a) {
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "cellResolution");
        if (attributeValue == null) {
            return c2351a;
        }
        Matcher matcher = f10070t.matcher(attributeValue);
        if (!matcher.matches()) {
            C2467u.m12054h("TtmlDecoder", attributeValue.length() != 0 ? "Ignoring malformed cell resolution: ".concat(attributeValue) : new String("Ignoring malformed cell resolution: "));
            return c2351a;
        }
        try {
            int parseInt = Integer.parseInt((String) C2427f.m11766e(matcher.group(1)));
            int parseInt2 = Integer.parseInt((String) C2427f.m11766e(matcher.group(2)));
            if (parseInt != 0 && parseInt2 != 0) {
                return new C2351a(parseInt, parseInt2);
            }
            StringBuilder sb = new StringBuilder(47);
            sb.append("Invalid cell resolution ");
            sb.append(parseInt);
            sb.append(" ");
            sb.append(parseInt2);
            throw new C2303h(sb.toString());
        } catch (NumberFormatException unused) {
            C2467u.m12054h("TtmlDecoder", attributeValue.length() != 0 ? "Ignoring malformed cell resolution: ".concat(attributeValue) : new String("Ignoring malformed cell resolution: "));
            return c2351a;
        }
    }

    /* renamed from: E */
    private static void m11324E(String str, C2357f c2357f) {
        Matcher matcher;
        String[] m11921N0 = C2458p0.m11921N0(str, "\\s+");
        if (m11921N0.length == 1) {
            matcher = f10067q.matcher(str);
        } else if (m11921N0.length != 2) {
            int length = m11921N0.length;
            StringBuilder sb = new StringBuilder(52);
            sb.append("Invalid number of entries for fontSize: ");
            sb.append(length);
            sb.append(".");
            throw new C2303h(sb.toString());
        } else {
            matcher = f10067q.matcher(m11921N0[1]);
            C2467u.m12054h("TtmlDecoder", "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
        }
        if (!matcher.matches()) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 36);
            sb2.append("Invalid expression for fontSize: '");
            sb2.append(str);
            sb2.append("'.");
            throw new C2303h(sb2.toString());
        }
        String str2 = (String) C2427f.m11766e(matcher.group(3));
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
                c2357f.mo8677w(3);
                break;
            case 1:
                c2357f.mo8677w(2);
                break;
            case 2:
                c2357f.mo8677w(1);
                break;
            default:
                StringBuilder sb3 = new StringBuilder(str2.length() + 30);
                sb3.append("Invalid unit for fontSize: '");
                sb3.append(str2);
                sb3.append("'.");
                throw new C2303h(sb3.toString());
        }
        c2357f.mo8676v(Float.parseFloat((String) C2427f.m11766e(matcher.group(1))));
    }

    /* renamed from: F */
    private static C2352b m11325F(XmlPullParser xmlPullParser) {
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRate");
        int parseInt = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
        float f = 1.0f;
        String attributeValue2 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRateMultiplier");
        if (attributeValue2 != null) {
            String[] m11921N0 = C2458p0.m11921N0(attributeValue2, " ");
            if (m11921N0.length != 2) {
                throw new C2303h("frameRateMultiplier doesn't have 2 parts");
            }
            f = Integer.parseInt(m11921N0[0]) / Integer.parseInt(m11921N0[1]);
        }
        C2352b c2352b = f10071u;
        int i = c2352b.f10077b;
        String attributeValue3 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "subFrameRate");
        if (attributeValue3 != null) {
            i = Integer.parseInt(attributeValue3);
        }
        int i2 = c2352b.f10078c;
        String attributeValue4 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "tickRate");
        if (attributeValue4 != null) {
            i2 = Integer.parseInt(attributeValue4);
        }
        return new C2352b(parseInt * f, i, i2);
    }

    /* renamed from: G */
    private static Map<String, C2357f> m11326G(XmlPullParser xmlPullParser, Map<String, C2357f> map, C2351a c2351a, C2353c c2353c, Map<String, C2355d> map2, Map<String, String> map3) {
        do {
            xmlPullParser.next();
            if (C2460q0.m12013f(xmlPullParser, "style")) {
                String m12008a = C2460q0.m12008a(xmlPullParser, "style");
                C2357f m11330K = m11330K(xmlPullParser, new C2357f());
                if (m12008a != null) {
                    for (String str : m11331L(m12008a)) {
                        m11330K.mo8656a(map.get(str));
                    }
                }
                String mo8662g = m11330K.mo8662g();
                if (mo8662g != null) {
                    map.put(mo8662g, m11330K);
                }
            } else if (C2460q0.m12013f(xmlPullParser, "region")) {
                C2355d m11329J = m11329J(xmlPullParser, c2351a, c2353c);
                if (m11329J != null) {
                    map2.put(m11329J.f10094a, m11329J);
                }
            } else if (C2460q0.m12013f(xmlPullParser, "metadata")) {
                m11327H(xmlPullParser, map3);
            }
        } while (!C2460q0.m12011d(xmlPullParser, "head"));
        return map;
    }

    /* renamed from: H */
    private static void m11327H(XmlPullParser xmlPullParser, Map<String, String> map) {
        String m12008a;
        do {
            xmlPullParser.next();
            if (C2460q0.m12013f(xmlPullParser, "image") && (m12008a = C2460q0.m12008a(xmlPullParser, "id")) != null) {
                map.put(m12008a, xmlPullParser.nextText());
            }
        } while (!C2460q0.m12011d(xmlPullParser, "metadata"));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: I */
    private static C2354c m11328I(XmlPullParser xmlPullParser, C2354c c2354c, Map<String, C2355d> map, C2352b c2352b) {
        long j;
        long j2;
        char c;
        int attributeCount = xmlPullParser.getAttributeCount();
        C2357f m11330K = m11330K(xmlPullParser, null);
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
                    j5 = m11332M(attributeValue, c2352b);
                    break;
                case 2:
                    j4 = m11332M(attributeValue, c2352b);
                    break;
                case 3:
                    j3 = m11332M(attributeValue, c2352b);
                    break;
                case 4:
                    String[] m11331L = m11331L(attributeValue);
                    if (m11331L.length > 0) {
                        strArr = m11331L;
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
        if (c2354c != null) {
            long j6 = c2354c.f10084d;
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
            } else if (c2354c != null) {
                long j8 = c2354c.f10085e;
                if (j8 != j) {
                    j2 = j8;
                }
            }
            return C2354c.m11336c(xmlPullParser.getName(), j7, j2, m11330K, strArr, str2, str, c2354c);
        }
        j2 = j4;
        return C2354c.m11336c(xmlPullParser.getName(), j7, j2, m11330K, strArr, str2, str, c2354c);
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
    private static C2355d m11329J(XmlPullParser xmlPullParser, C2351a c2351a, C2353c c2353c) {
        String str;
        float parseFloat;
        float f;
        float parseFloat2;
        float parseFloat3;
        float f2;
        int i;
        String m12008a;
        int i2;
        String m12008a2 = C2460q0.m12008a(xmlPullParser, "id");
        if (m12008a2 == null) {
            return null;
        }
        String m12008a3 = C2460q0.m12008a(xmlPullParser, "origin");
        if (m12008a3 != null) {
            Pattern pattern = f10068r;
            Matcher matcher = pattern.matcher(m12008a3);
            Pattern pattern2 = f10069s;
            Matcher matcher2 = pattern2.matcher(m12008a3);
            if (matcher.matches()) {
                try {
                    float parseFloat4 = Float.parseFloat((String) C2427f.m11766e(matcher.group(1))) / 100.0f;
                    parseFloat = Float.parseFloat((String) C2427f.m11766e(matcher.group(2))) / 100.0f;
                    f = parseFloat4;
                } catch (NumberFormatException unused) {
                    C2467u.m12054h("TtmlDecoder", m12008a3.length() != 0 ? "Ignoring region with malformed origin: ".concat(m12008a3) : new String("Ignoring region with malformed origin: "));
                    return null;
                }
            } else if (!matcher2.matches()) {
                C2467u.m12054h("TtmlDecoder", m12008a3.length() != 0 ? "Ignoring region with unsupported origin: ".concat(m12008a3) : new String("Ignoring region with unsupported origin: "));
                return null;
            } else if (c2353c == null) {
                C2467u.m12054h("TtmlDecoder", m12008a3.length() != 0 ? "Ignoring region with missing tts:extent: ".concat(m12008a3) : new String("Ignoring region with missing tts:extent: "));
                return null;
            } else {
                try {
                    int parseInt = Integer.parseInt((String) C2427f.m11766e(matcher2.group(1)));
                    int parseInt2 = Integer.parseInt((String) C2427f.m11766e(matcher2.group(2)));
                    f = parseInt / c2353c.f10079a;
                    parseFloat = parseInt2 / c2353c.f10080b;
                } catch (NumberFormatException unused2) {
                    C2467u.m12054h("TtmlDecoder", m12008a3.length() != 0 ? "Ignoring region with malformed origin: ".concat(m12008a3) : new String("Ignoring region with malformed origin: "));
                    return null;
                }
            }
            String m12008a4 = C2460q0.m12008a(xmlPullParser, "extent");
            if (m12008a4 != null) {
                Matcher matcher3 = pattern.matcher(m12008a4);
                Matcher matcher4 = pattern2.matcher(m12008a4);
                if (matcher3.matches()) {
                    try {
                        parseFloat2 = Float.parseFloat((String) C2427f.m11766e(matcher3.group(1))) / 100.0f;
                        parseFloat3 = Float.parseFloat((String) C2427f.m11766e(matcher3.group(2))) / 100.0f;
                    } catch (NumberFormatException unused3) {
                        C2467u.m12054h("TtmlDecoder", m12008a3.length() != 0 ? "Ignoring region with malformed extent: ".concat(m12008a3) : new String("Ignoring region with malformed extent: "));
                        return null;
                    }
                } else if (!matcher4.matches()) {
                    C2467u.m12054h("TtmlDecoder", m12008a3.length() != 0 ? "Ignoring region with unsupported extent: ".concat(m12008a3) : new String("Ignoring region with unsupported extent: "));
                    return null;
                } else if (c2353c == null) {
                    C2467u.m12054h("TtmlDecoder", m12008a3.length() != 0 ? "Ignoring region with missing tts:extent: ".concat(m12008a3) : new String("Ignoring region with missing tts:extent: "));
                    return null;
                } else {
                    try {
                        int parseInt3 = Integer.parseInt((String) C2427f.m11766e(matcher4.group(1)));
                        int parseInt4 = Integer.parseInt((String) C2427f.m11766e(matcher4.group(2)));
                        parseFloat2 = parseInt3 / c2353c.f10079a;
                        parseFloat3 = parseInt4 / c2353c.f10080b;
                    } catch (NumberFormatException unused4) {
                        C2467u.m12054h("TtmlDecoder", m12008a3.length() != 0 ? "Ignoring region with malformed extent: ".concat(m12008a3) : new String("Ignoring region with malformed extent: "));
                        return null;
                    }
                }
                String m12008a5 = C2460q0.m12008a(xmlPullParser, "displayAlign");
                char c = 0;
                if (m12008a5 != null) {
                    String m11935U0 = C2458p0.m11935U0(m12008a5);
                    m11935U0.hashCode();
                    if (m11935U0.equals("center")) {
                        f2 = parseFloat + (parseFloat3 / 2.0f);
                        i = 1;
                    } else if (m11935U0.equals("after")) {
                        f2 = parseFloat + parseFloat3;
                        i = 2;
                    }
                    float f3 = 1.0f / c2351a.f10075b;
                    m12008a = C2460q0.m12008a(xmlPullParser, "writingMode");
                    if (m12008a != null) {
                        String m11935U02 = C2458p0.m11935U0(m12008a);
                        m11935U02.hashCode();
                        switch (m11935U02.hashCode()) {
                            case 3694:
                                break;
                            case 3553396:
                                if (m11935U02.equals("tblr")) {
                                    c = 1;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 3553576:
                                if (m11935U02.equals("tbrl")) {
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
                        return new C2355d(m12008a2, f, f2, 0, i, parseFloat2, parseFloat3, 1, f3, i2);
                    }
                    i2 = Integer.MIN_VALUE;
                    return new C2355d(m12008a2, f, f2, 0, i, parseFloat2, parseFloat3, 1, f3, i2);
                }
                f2 = parseFloat;
                i = 0;
                float f32 = 1.0f / c2351a.f10075b;
                m12008a = C2460q0.m12008a(xmlPullParser, "writingMode");
                if (m12008a != null) {
                }
                i2 = Integer.MIN_VALUE;
                return new C2355d(m12008a2, f, f2, 0, i, parseFloat2, parseFloat3, 1, f32, i2);
            }
            str = "Ignoring region without an extent";
        } else {
            str = "Ignoring region without an origin";
        }
        C2467u.m12054h("TtmlDecoder", str);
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
    private static C2357f m11330K(XmlPullParser xmlPullParser, C2357f c2357f) {
        char c;
        String str;
        String valueOf;
        String str2;
        C2357f m11321B;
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
                    c2357f = m11321B(c2357f).mo8679y("italic".equalsIgnoreCase(attributeValue));
                    continue;
                case 1:
                    c2357f = m11321B(c2357f).mo8675u(attributeValue);
                    continue;
                case 2:
                    String m11935U0 = C2458p0.m11935U0(attributeValue);
                    m11935U0.hashCode();
                    switch (m11935U0.hashCode()) {
                        case -1364013995:
                            if (m11935U0.equals("center")) {
                                c3 = 0;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 100571:
                            if (m11935U0.equals("end")) {
                                c3 = 1;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 3317767:
                            if (m11935U0.equals("left")) {
                                c3 = 2;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 108511772:
                            if (m11935U0.equals("right")) {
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
                            m11321B = m11321B(c2357f);
                            alignment = Layout.Alignment.ALIGN_CENTER;
                            c2357f = m11321B.mo8653C(alignment);
                            continue;
                        case 1:
                        case 3:
                            m11321B = m11321B(c2357f);
                            alignment = Layout.Alignment.ALIGN_OPPOSITE;
                            c2357f = m11321B.mo8653C(alignment);
                            continue;
                        case 2:
                        case 4:
                            m11321B = m11321B(c2357f);
                            alignment = Layout.Alignment.ALIGN_NORMAL;
                            c2357f = m11321B.mo8653C(alignment);
                            continue;
                    }
                    break;
                case 3:
                    String m11935U02 = C2458p0.m11935U0(attributeValue);
                    m11935U02.hashCode();
                    switch (m11935U02.hashCode()) {
                        case -1461280213:
                            if (m11935U02.equals("nounderline")) {
                                c4 = 0;
                                break;
                            }
                            break;
                        case -1026963764:
                            if (m11935U02.equals("underline")) {
                                c4 = 1;
                                break;
                            }
                            break;
                        case 913457136:
                            if (m11935U02.equals("nolinethrough")) {
                                c4 = 2;
                                break;
                            }
                            break;
                        case 1679736913:
                            if (m11935U02.equals("linethrough")) {
                                c4 = 3;
                                break;
                            }
                            break;
                    }
                    switch (c4) {
                        case 0:
                            c2357f = m11321B(c2357f).mo8655E(false);
                            continue;
                        case 1:
                            c2357f = m11321B(c2357f).mo8655E(true);
                            continue;
                        case 2:
                            c2357f = m11321B(c2357f).mo8680z(false);
                            continue;
                        case 3:
                            c2357f = m11321B(c2357f).mo8680z(true);
                            continue;
                            continue;
                    }
                    break;
                case 4:
                    c2357f = m11321B(c2357f).mo8673s("bold".equalsIgnoreCase(attributeValue));
                    continue;
                case 5:
                    if ("style".equals(xmlPullParser.getName())) {
                        c2357f = m11321B(c2357f).mo8678x(attributeValue);
                    } else {
                        continue;
                    }
                case 6:
                    String m11935U03 = C2458p0.m11935U0(attributeValue);
                    m11935U03.hashCode();
                    switch (m11935U03.hashCode()) {
                        case -618561360:
                            if (m11935U03.equals("baseContainer")) {
                                c2 = 0;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case -410956671:
                            if (m11935U03.equals("container")) {
                                c2 = 1;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case -250518009:
                            if (m11935U03.equals("delimiter")) {
                                c2 = 2;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case -136074796:
                            if (m11935U03.equals("textContainer")) {
                                c2 = 3;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 3016401:
                            if (m11935U03.equals("base")) {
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
                            c2357f = m11321B(c2357f).mo8652B(2);
                            continue;
                        case 1:
                            c2357f = m11321B(c2357f).mo8652B(1);
                            continue;
                        case 2:
                            c2357f = m11321B(c2357f).mo8652B(4);
                            continue;
                        case 3:
                        case 5:
                            c2357f = m11321B(c2357f).mo8652B(3);
                            continue;
                            continue;
                    }
                    break;
                case 7:
                    c2357f = m11321B(c2357f);
                    try {
                        c2357f.mo8674t(C2442j.m11827c(attributeValue));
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
                    String m11935U04 = C2458p0.m11935U0(attributeValue);
                    m11935U04.hashCode();
                    if (m11935U04.equals("all")) {
                        c2357f = m11321B(c2357f).mo8654D(true);
                    } else if (m11935U04.equals(Constants.CP_NONE)) {
                        c2357f = m11321B(c2357f).mo8654D(false);
                        continue;
                    }
                case '\t':
                    try {
                        c2357f = m11321B(c2357f);
                        m11324E(attributeValue, c2357f);
                        continue;
                    } catch (C2303h unused2) {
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
                    String m11935U05 = C2458p0.m11935U0(attributeValue);
                    m11935U05.hashCode();
                    if (m11935U05.equals("before")) {
                        c2357f = m11321B(c2357f).mo8651A(1);
                    } else if (m11935U05.equals("after")) {
                        c2357f = m11321B(c2357f).mo8651A(2);
                        continue;
                    }
                case 11:
                    c2357f = m11321B(c2357f);
                    try {
                        c2357f.mo8672r(C2442j.m11827c(attributeValue));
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
            C2467u.m12054h("TtmlDecoder", str2);
        }
        return c2357f;
    }

    /* renamed from: L */
    private static String[] m11331L(String str) {
        String trim = str.trim();
        return trim.isEmpty() ? new String[0] : C2458p0.m11921N0(trim, "\\s+");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00bf, code lost:
        if (r13.equals("ms") == false) goto L21;
     */
    /* renamed from: M */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static long m11332M(String str, C2352b c2352b) {
        double d;
        double d2;
        String group;
        String group2;
        Matcher matcher = f10065o.matcher(str);
        char c = 4;
        if (matcher.matches()) {
            double parseLong = (Long.parseLong((String) C2427f.m11766e(matcher.group(1))) * 3600) + (Long.parseLong((String) C2427f.m11766e(matcher.group(2))) * 60) + Long.parseLong((String) C2427f.m11766e(matcher.group(3)));
            String group3 = matcher.group(4);
            double d3 = 0.0d;
            double parseDouble = parseLong + (group3 != null ? Double.parseDouble(group3) : 0.0d) + (matcher.group(5) != null ? ((float) Long.parseLong(group)) / c2352b.f10076a : 0.0d);
            if (matcher.group(6) != null) {
                d3 = (Long.parseLong(group2) / c2352b.f10077b) / c2352b.f10076a;
            }
            return (long) ((parseDouble + d3) * 1000000.0d);
        }
        Matcher matcher2 = f10066p.matcher(str);
        if (!matcher2.matches()) {
            String valueOf = String.valueOf(str);
            throw new C2303h(valueOf.length() != 0 ? "Malformed time expression: ".concat(valueOf) : new String("Malformed time expression: "));
        }
        double parseDouble2 = Double.parseDouble((String) C2427f.m11766e(matcher2.group(1)));
        String str2 = (String) C2427f.m11766e(matcher2.group(2));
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
                if (str2.equals(C6448am.f23979aH)) {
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
                d = c2352b.f10076a;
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
                d = c2352b.f10078c;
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
    private static C2353c m11333N(XmlPullParser xmlPullParser) {
        String m12008a = C2460q0.m12008a(xmlPullParser, "extent");
        if (m12008a == null) {
            return null;
        }
        Matcher matcher = f10069s.matcher(m12008a);
        if (!matcher.matches()) {
            C2467u.m12054h("TtmlDecoder", m12008a.length() != 0 ? "Ignoring non-pixel tts extent: ".concat(m12008a) : new String("Ignoring non-pixel tts extent: "));
            return null;
        }
        try {
            return new C2353c(Integer.parseInt((String) C2427f.m11766e(matcher.group(1))), Integer.parseInt((String) C2427f.m11766e(matcher.group(2))));
        } catch (NumberFormatException unused) {
            C2467u.m12054h("TtmlDecoder", m12008a.length() != 0 ? "Ignoring malformed tts extent: ".concat(m12008a) : new String("Ignoring malformed tts extent: "));
            return null;
        }
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2299d
    /* renamed from: y */
    protected AbstractC2301f mo8591y(byte[] bArr, int i, boolean z) {
        C2352b c2352b;
        try {
            XmlPullParser newPullParser = this.f10073w.newPullParser();
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            HashMap hashMap3 = new HashMap();
            hashMap2.put("", new C2355d(""));
            C2353c c2353c = null;
            newPullParser.setInput(new ByteArrayInputStream(bArr, 0, i), null);
            ArrayDeque arrayDeque = new ArrayDeque();
            C2352b c2352b2 = f10071u;
            C2351a c2351a = f10072v;
            C2358g c2358g = null;
            int i2 = 0;
            for (int eventType = newPullParser.getEventType(); eventType != 1; eventType = newPullParser.getEventType()) {
                C2354c c2354c = (C2354c) arrayDeque.peek();
                if (i2 == 0) {
                    String name = newPullParser.getName();
                    if (eventType == 2) {
                        if ("tt".equals(name)) {
                            c2352b2 = m11325F(newPullParser);
                            c2351a = m11323D(newPullParser, f10072v);
                            c2353c = m11333N(newPullParser);
                        }
                        C2353c c2353c2 = c2353c;
                        C2352b c2352b3 = c2352b2;
                        C2351a c2351a2 = c2351a;
                        if (!m11322C(name)) {
                            String valueOf = String.valueOf(newPullParser.getName());
                            C2467u.m12052f("TtmlDecoder", valueOf.length() != 0 ? "Ignoring unsupported tag: ".concat(valueOf) : new String("Ignoring unsupported tag: "));
                            i2++;
                            c2352b2 = c2352b3;
                        } else {
                            if ("head".equals(name)) {
                                c2352b = c2352b3;
                                m11326G(newPullParser, hashMap, c2351a2, c2353c2, hashMap2, hashMap3);
                            } else {
                                c2352b = c2352b3;
                                try {
                                    C2354c m11328I = m11328I(newPullParser, c2354c, hashMap2, c2352b);
                                    arrayDeque.push(m11328I);
                                    if (c2354c != null) {
                                        c2354c.mo8644a(m11328I);
                                    }
                                } catch (C2303h e) {
                                    C2467u.m12055i("TtmlDecoder", "Suppressing parser error", e);
                                    i2++;
                                }
                            }
                            c2352b2 = c2352b;
                        }
                        c2353c = c2353c2;
                        c2351a = c2351a2;
                    } else if (eventType == 4) {
                        ((C2354c) C2427f.m11766e(c2354c)).mo8644a(C2354c.m11337d(newPullParser.getText()));
                    } else if (eventType == 3) {
                        if (newPullParser.getName().equals("tt")) {
                            c2358g = new C2358g((C2354c) C2427f.m11766e((C2354c) arrayDeque.peek()), hashMap, hashMap2, hashMap3);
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
            if (c2358g != null) {
                return c2358g;
            }
            throw new C2303h("No TTML subtitles found");
        } catch (IOException e2) {
            throw new IllegalStateException("Unexpected error when reading input.", e2);
        } catch (XmlPullParserException e3) {
            throw new C2303h("Unable to decode source", e3);
        }
    }
}
