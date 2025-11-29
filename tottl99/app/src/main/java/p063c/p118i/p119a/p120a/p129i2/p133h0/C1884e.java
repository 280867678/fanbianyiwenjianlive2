package p063c.p118i.p119a.p120a.p129i2.p133h0;

import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import p063c.p118i.p119a.p120a.C1834h1;
import p063c.p118i.p119a.p120a.p129i2.p133h0.C1879b;
import p063c.p118i.p119a.p120a.p165p2.C2460q0;
import p063c.p118i.p119a.p120a.p165p2.C2467u;
import p063c.p118i.p182b.p184b.AbstractC2716q;

/* renamed from: c.i.a.a.i2.h0.e */
/* loaded from: classes.dex */
final class C1884e {

    /* renamed from: a */
    private static final String[] f8148a = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};

    /* renamed from: b */
    private static final String[] f8149b = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};

    /* renamed from: c */
    private static final String[] f8150c = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    /* renamed from: a */
    public static C1879b m9034a(String str) {
        try {
            return m9035b(str);
        } catch (C1834h1 | NumberFormatException | XmlPullParserException unused) {
            C2467u.m12054h("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
            return null;
        }
    }

    /* renamed from: b */
    private static C1879b m9035b(String str) {
        XmlPullParser newPullParser = XmlPullParserFactory.newInstance().newPullParser();
        newPullParser.setInput(new StringReader(str));
        newPullParser.next();
        if (C2460q0.m12013f(newPullParser, "x:xmpmeta")) {
            long j = -9223372036854775807L;
            AbstractC2716q<C1879b.C1880a> m13328p = AbstractC2716q.m13328p();
            do {
                newPullParser.next();
                if (C2460q0.m12013f(newPullParser, "rdf:Description")) {
                    if (!m9037d(newPullParser)) {
                        return null;
                    }
                    j = m9038e(newPullParser);
                    m13328p = m9036c(newPullParser);
                } else if (C2460q0.m12013f(newPullParser, "Container:Directory")) {
                    m13328p = m9039f(newPullParser);
                }
            } while (!C2460q0.m12011d(newPullParser, "x:xmpmeta"));
            if (!m13328p.isEmpty()) {
                return new C1879b(j, m13328p);
            }
            return null;
        }
        throw new C1834h1("Couldn't find xmp metadata");
    }

    /* renamed from: c */
    private static AbstractC2716q<C1879b.C1880a> m9036c(XmlPullParser xmlPullParser) {
        for (String str : f8150c) {
            String m12008a = C2460q0.m12008a(xmlPullParser, str);
            if (m12008a != null) {
                return AbstractC2716q.m13330r(new C1879b.C1880a("image/jpeg", "Primary", 0L, 0L), new C1879b.C1880a("video/mp4", "MotionPhoto", Long.parseLong(m12008a), 0L));
            }
        }
        return AbstractC2716q.m13328p();
    }

    /* renamed from: d */
    private static boolean m9037d(XmlPullParser xmlPullParser) {
        for (String str : f8148a) {
            String m12008a = C2460q0.m12008a(xmlPullParser, str);
            if (m12008a != null) {
                return Integer.parseInt(m12008a) == 1;
            }
        }
        return false;
    }

    /* renamed from: e */
    private static long m9038e(XmlPullParser xmlPullParser) {
        for (String str : f8149b) {
            String m12008a = C2460q0.m12008a(xmlPullParser, str);
            if (m12008a != null) {
                long parseLong = Long.parseLong(m12008a);
                if (parseLong != -1) {
                    return parseLong;
                }
                return -9223372036854775807L;
            }
        }
        return -9223372036854775807L;
    }

    /* renamed from: f */
    private static AbstractC2716q<C1879b.C1880a> m9039f(XmlPullParser xmlPullParser) {
        AbstractC2716q.C2717a m13325k = AbstractC2716q.m13325k();
        do {
            xmlPullParser.next();
            if (C2460q0.m12013f(xmlPullParser, "Container:Item")) {
                String m12008a = C2460q0.m12008a(xmlPullParser, "Item:Mime");
                String m12008a2 = C2460q0.m12008a(xmlPullParser, "Item:Semantic");
                String m12008a3 = C2460q0.m12008a(xmlPullParser, "Item:Length");
                String m12008a4 = C2460q0.m12008a(xmlPullParser, "Item:Padding");
                if (m12008a == null || m12008a2 == null) {
                    return AbstractC2716q.m13328p();
                }
                m13325k.mo9747d(new C1879b.C1880a(m12008a, m12008a2, m12008a3 != null ? Long.parseLong(m12008a3) : 0L, m12008a4 != null ? Long.parseLong(m12008a4) : 0L));
            }
        } while (!C2460q0.m12011d(xmlPullParser, "Container:Directory"));
        return m13325k.mo9748e();
    }
}
