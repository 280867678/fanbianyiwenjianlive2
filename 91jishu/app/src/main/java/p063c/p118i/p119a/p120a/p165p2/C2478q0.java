package p063c.p118i.p119a.p120a.p165p2;

import org.xmlpull.v1.XmlPullParser;

/* renamed from: c.i.a.a.p2.q0 */
/* loaded from: classes.dex */
public final class C2478q0 {
    /* renamed from: a */
    public static String m17341a(XmlPullParser xmlPullParser, String str) {
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            if (xmlPullParser.getAttributeName(i).equals(str)) {
                return xmlPullParser.getAttributeValue(i);
            }
        }
        return null;
    }

    /* renamed from: b */
    public static String m17340b(XmlPullParser xmlPullParser, String str) {
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            if (m17334h(xmlPullParser.getAttributeName(i)).equals(str)) {
                return xmlPullParser.getAttributeValue(i);
            }
        }
        return null;
    }

    /* renamed from: c */
    public static boolean m17339c(XmlPullParser xmlPullParser) {
        return xmlPullParser.getEventType() == 3;
    }

    /* renamed from: d */
    public static boolean m17338d(XmlPullParser xmlPullParser, String str) {
        return m17339c(xmlPullParser) && xmlPullParser.getName().equals(str);
    }

    /* renamed from: e */
    public static boolean m17337e(XmlPullParser xmlPullParser) {
        return xmlPullParser.getEventType() == 2;
    }

    /* renamed from: f */
    public static boolean m17336f(XmlPullParser xmlPullParser, String str) {
        return m17337e(xmlPullParser) && xmlPullParser.getName().equals(str);
    }

    /* renamed from: g */
    public static boolean m17335g(XmlPullParser xmlPullParser, String str) {
        return m17337e(xmlPullParser) && m17334h(xmlPullParser.getName()).equals(str);
    }

    /* renamed from: h */
    private static String m17334h(String str) {
        int indexOf = str.indexOf(58);
        return indexOf == -1 ? str : str.substring(indexOf + 1);
    }
}
