package p063c.p120j.p121a.p122a.p131i2.p135h0;

import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import p063c.p120j.p121a.p122a.C1876h1;
import p063c.p120j.p121a.p122a.p131i2.p135h0.C1921b;
import p063c.p120j.p121a.p122a.p167p2.C2502q0;
import p063c.p120j.p121a.p122a.p167p2.C2509u;
import p063c.p120j.p184b.p186b.AbstractC2758q;

/* renamed from: c.j.a.a.i2.h0.e */
/* loaded from: classes.dex */
final class C1926e {

    /* renamed from: a */
    private static final String[] f8182a = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};

    /* renamed from: b */
    private static final String[] f8183b = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};

    /* renamed from: c */
    private static final String[] f8184c = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    /* renamed from: a */
    public static C1921b m20461a(String str) {
        try {
            return m20460b(str);
        } catch (C1876h1 | NumberFormatException | XmlPullParserException unused) {
            C2509u.m18303h("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
            return null;
        }
    }

    /* renamed from: b */
    private static C1921b m20460b(String str) {
        XmlPullParser newPullParser = XmlPullParserFactory.newInstance().newPullParser();
        newPullParser.setInput(new StringReader(str));
        newPullParser.next();
        if (C2502q0.m18343f(newPullParser, "x:xmpmeta")) {
            long j = -9223372036854775807L;
            AbstractC2758q<C1921b.C1922a> m17206p = AbstractC2758q.m17206p();
            do {
                newPullParser.next();
                if (C2502q0.m18343f(newPullParser, "rdf:Description")) {
                    if (!m20458d(newPullParser)) {
                        return null;
                    }
                    j = m20457e(newPullParser);
                    m17206p = m20459c(newPullParser);
                } else if (C2502q0.m18343f(newPullParser, "Container:Directory")) {
                    m17206p = m20456f(newPullParser);
                }
            } while (!C2502q0.m18345d(newPullParser, "x:xmpmeta"));
            if (!m17206p.isEmpty()) {
                return new C1921b(j, m17206p);
            }
            return null;
        }
        throw new C1876h1("Couldn't find xmp metadata");
    }

    /* renamed from: c */
    private static AbstractC2758q<C1921b.C1922a> m20459c(XmlPullParser xmlPullParser) {
        for (String str : f8184c) {
            String m18348a = C2502q0.m18348a(xmlPullParser, str);
            if (m18348a != null) {
                return AbstractC2758q.m17204r(new C1921b.C1922a("image/jpeg", "Primary", 0L, 0L), new C1921b.C1922a("video/mp4", "MotionPhoto", Long.parseLong(m18348a), 0L));
            }
        }
        return AbstractC2758q.m17206p();
    }

    /* renamed from: d */
    private static boolean m20458d(XmlPullParser xmlPullParser) {
        for (String str : f8182a) {
            String m18348a = C2502q0.m18348a(xmlPullParser, str);
            if (m18348a != null) {
                return Integer.parseInt(m18348a) == 1;
            }
        }
        return false;
    }

    /* renamed from: e */
    private static long m20457e(XmlPullParser xmlPullParser) {
        for (String str : f8183b) {
            String m18348a = C2502q0.m18348a(xmlPullParser, str);
            if (m18348a != null) {
                long parseLong = Long.parseLong(m18348a);
                if (parseLong != -1) {
                    return parseLong;
                }
                return -9223372036854775807L;
            }
        }
        return -9223372036854775807L;
    }

    /* renamed from: f */
    private static AbstractC2758q<C1921b.C1922a> m20456f(XmlPullParser xmlPullParser) {
        AbstractC2758q.C2759a m17211k = AbstractC2758q.m17211k();
        do {
            xmlPullParser.next();
            if (C2502q0.m18343f(xmlPullParser, "Container:Item")) {
                String m18348a = C2502q0.m18348a(xmlPullParser, "Item:Mime");
                String m18348a2 = C2502q0.m18348a(xmlPullParser, "Item:Semantic");
                String m18348a3 = C2502q0.m18348a(xmlPullParser, "Item:Length");
                String m18348a4 = C2502q0.m18348a(xmlPullParser, "Item:Padding");
                if (m18348a == null || m18348a2 == null) {
                    return AbstractC2758q.m17206p();
                }
                m17211k.m17200d(new C1921b.C1922a(m18348a, m18348a2, m18348a3 != null ? Long.parseLong(m18348a3) : 0L, m18348a4 != null ? Long.parseLong(m18348a4) : 0L));
            }
        } while (!C2502q0.m18345d(xmlPullParser, "Container:Directory"));
        return m17211k.m17199e();
    }
}
