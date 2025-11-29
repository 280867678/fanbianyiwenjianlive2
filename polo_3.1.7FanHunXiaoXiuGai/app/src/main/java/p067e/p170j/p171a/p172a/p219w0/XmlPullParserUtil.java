package p067e.p170j.p171a.p172a.p219w0;

import android.support.annotation.Nullable;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: e.j.a.a.w0.j0 */
/* loaded from: classes.dex */
public final class XmlPullParserUtil {
    /* renamed from: a */
    public static boolean m6212a(XmlPullParser xmlPullParser) throws XmlPullParserException {
        return xmlPullParser.getEventType() == 3;
    }

    /* renamed from: b */
    public static boolean m6210b(XmlPullParser xmlPullParser) throws XmlPullParserException {
        return xmlPullParser.getEventType() == 2;
    }

    /* renamed from: c */
    public static boolean m6208c(XmlPullParser xmlPullParser, String str) throws XmlPullParserException {
        return m6212a(xmlPullParser) && xmlPullParser.getName().equals(str);
    }

    /* renamed from: d */
    public static boolean m6207d(XmlPullParser xmlPullParser, String str) throws XmlPullParserException {
        return m6210b(xmlPullParser) && xmlPullParser.getName().equals(str);
    }

    /* renamed from: e */
    public static boolean m6206e(XmlPullParser xmlPullParser, String str) throws XmlPullParserException {
        return m6210b(xmlPullParser) && m6213a(xmlPullParser.getName()).equals(str);
    }

    @Nullable
    /* renamed from: a */
    public static String m6211a(XmlPullParser xmlPullParser, String str) {
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            if (xmlPullParser.getAttributeName(i).equals(str)) {
                return xmlPullParser.getAttributeValue(i);
            }
        }
        return null;
    }

    @Nullable
    /* renamed from: b */
    public static String m6209b(XmlPullParser xmlPullParser, String str) {
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            if (m6213a(xmlPullParser.getAttributeName(i)).equals(str)) {
                return xmlPullParser.getAttributeValue(i);
            }
        }
        return null;
    }

    /* renamed from: a */
    public static String m6213a(String str) {
        int indexOf = str.indexOf(58);
        return indexOf == -1 ? str : str.substring(indexOf + 1);
    }
}
