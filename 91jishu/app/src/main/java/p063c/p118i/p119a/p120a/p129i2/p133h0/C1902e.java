package p063c.p118i.p119a.p120a.p129i2.p133h0;

import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import p063c.p118i.p119a.p120a.C1852h1;
import p063c.p118i.p119a.p120a.p129i2.p133h0.C1897b;
import p063c.p118i.p119a.p120a.p165p2.C2478q0;
import p063c.p118i.p119a.p120a.p165p2.C2485u;
import p063c.p118i.p182b.p184b.AbstractC2734q;

/* renamed from: c.i.a.a.i2.h0.e */
/* loaded from: classes.dex */
final class C1902e {

    /* renamed from: a */
    private static final String[] f8154a = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};

    /* renamed from: b */
    private static final String[] f8155b = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};

    /* renamed from: c */
    private static final String[] f8156c = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    /* renamed from: a */
    public static C1897b m19454a(String str) {
        try {
            return m19453b(str);
        } catch (C1852h1 | NumberFormatException | XmlPullParserException unused) {
            C2485u.m17296h("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
            return null;
        }
    }

    /* renamed from: b */
    private static C1897b m19453b(String str) {
        XmlPullParser newPullParser = XmlPullParserFactory.newInstance().newPullParser();
        newPullParser.setInput(new StringReader(str));
        newPullParser.next();
        if (C2478q0.m17336f(newPullParser, "x:xmpmeta")) {
            long j = -9223372036854775807L;
            AbstractC2734q<C1897b.C1898a> m16199p = AbstractC2734q.m16199p();
            do {
                newPullParser.next();
                if (C2478q0.m17336f(newPullParser, "rdf:Description")) {
                    if (!m19451d(newPullParser)) {
                        return null;
                    }
                    j = m19450e(newPullParser);
                    m16199p = m19452c(newPullParser);
                } else if (C2478q0.m17336f(newPullParser, "Container:Directory")) {
                    m16199p = m19449f(newPullParser);
                }
            } while (!C2478q0.m17338d(newPullParser, "x:xmpmeta"));
            if (!m16199p.isEmpty()) {
                return new C1897b(j, m16199p);
            }
            return null;
        }
        throw new C1852h1("Couldn't find xmp metadata");
    }

    /* renamed from: c */
    private static AbstractC2734q<C1897b.C1898a> m19452c(XmlPullParser xmlPullParser) {
        for (String str : f8156c) {
            String m17341a = C2478q0.m17341a(xmlPullParser, str);
            if (m17341a != null) {
                return AbstractC2734q.m16197r(new C1897b.C1898a("image/jpeg", "Primary", 0L, 0L), new C1897b.C1898a("video/mp4", "MotionPhoto", Long.parseLong(m17341a), 0L));
            }
        }
        return AbstractC2734q.m16199p();
    }

    /* renamed from: d */
    private static boolean m19451d(XmlPullParser xmlPullParser) {
        for (String str : f8154a) {
            String m17341a = C2478q0.m17341a(xmlPullParser, str);
            if (m17341a != null) {
                return Integer.parseInt(m17341a) == 1;
            }
        }
        return false;
    }

    /* renamed from: e */
    private static long m19450e(XmlPullParser xmlPullParser) {
        for (String str : f8155b) {
            String m17341a = C2478q0.m17341a(xmlPullParser, str);
            if (m17341a != null) {
                long parseLong = Long.parseLong(m17341a);
                if (parseLong != -1) {
                    return parseLong;
                }
                return -9223372036854775807L;
            }
        }
        return -9223372036854775807L;
    }

    /* renamed from: f */
    private static AbstractC2734q<C1897b.C1898a> m19449f(XmlPullParser xmlPullParser) {
        AbstractC2734q.C2735a m16204k = AbstractC2734q.m16204k();
        do {
            xmlPullParser.next();
            if (C2478q0.m17336f(xmlPullParser, "Container:Item")) {
                String m17341a = C2478q0.m17341a(xmlPullParser, "Item:Mime");
                String m17341a2 = C2478q0.m17341a(xmlPullParser, "Item:Semantic");
                String m17341a3 = C2478q0.m17341a(xmlPullParser, "Item:Length");
                String m17341a4 = C2478q0.m17341a(xmlPullParser, "Item:Padding");
                if (m17341a == null || m17341a2 == null) {
                    return AbstractC2734q.m16199p();
                }
                m16204k.m16193d(new C1897b.C1898a(m17341a, m17341a2, m17341a3 != null ? Long.parseLong(m17341a3) : 0L, m17341a4 != null ? Long.parseLong(m17341a4) : 0L));
            }
        } while (!C2478q0.m17338d(xmlPullParser, "Container:Directory"));
        return m16204k.m16192e();
    }
}
