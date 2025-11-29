package p063c.p120j.p121a.p122a.p167p2;

import org.xmlpull.v1.XmlPullParser;

/* renamed from: c.j.a.a.p2.q0 */
/* loaded from: classes.dex */
public final class C2502q0 {
    /* renamed from: a */
    public static String m18348a(XmlPullParser xmlPullParser, String str) {
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            if (xmlPullParser.getAttributeName(i).equals(str)) {
                return xmlPullParser.getAttributeValue(i);
            }
        }
        return null;
    }

    /* renamed from: b */
    public static String m18347b(XmlPullParser xmlPullParser, String str) {
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            if (m18341h(xmlPullParser.getAttributeName(i)).equals(str)) {
                return xmlPullParser.getAttributeValue(i);
            }
        }
        return null;
    }

    /* renamed from: c */
    public static boolean m18346c(XmlPullParser xmlPullParser) {
        return xmlPullParser.getEventType() == 3;
    }

    /* renamed from: d */
    public static boolean m18345d(XmlPullParser xmlPullParser, String str) {
        return m18346c(xmlPullParser) && xmlPullParser.getName().equals(str);
    }

    /* renamed from: e */
    public static boolean m18344e(XmlPullParser xmlPullParser) {
        return xmlPullParser.getEventType() == 2;
    }

    /* renamed from: f */
    public static boolean m18343f(XmlPullParser xmlPullParser, String str) {
        return m18344e(xmlPullParser) && xmlPullParser.getName().equals(str);
    }

    /* renamed from: g */
    public static boolean m18342g(XmlPullParser xmlPullParser, String str) {
        return m18344e(xmlPullParser) && m18341h(xmlPullParser.getName()).equals(str);
    }

    /* renamed from: h */
    private static String m18341h(String str) {
        int indexOf = str.indexOf(58);
        return indexOf == -1 ? str : str.substring(indexOf + 1);
    }
}
