package com.google.android.exoplayer2.util;

import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: com.google.android.exoplayer2.util.ac */
/* loaded from: classes.dex */
public final class XmlPullParserUtil {
    private XmlPullParserUtil() {
    }

    /* renamed from: a */
    public static boolean m22898a(XmlPullParser xmlPullParser, String str) throws XmlPullParserException {
        return m22899a(xmlPullParser) && xmlPullParser.getName().equals(str);
    }

    /* renamed from: a */
    public static boolean m22899a(XmlPullParser xmlPullParser) throws XmlPullParserException {
        return xmlPullParser.getEventType() == 3;
    }

    /* renamed from: b */
    public static boolean m22896b(XmlPullParser xmlPullParser, String str) throws XmlPullParserException {
        return m22897b(xmlPullParser) && xmlPullParser.getName().equals(str);
    }

    /* renamed from: b */
    public static boolean m22897b(XmlPullParser xmlPullParser) throws XmlPullParserException {
        return xmlPullParser.getEventType() == 2;
    }

    /* renamed from: c */
    public static boolean m22895c(XmlPullParser xmlPullParser, String str) throws XmlPullParserException {
        return m22897b(xmlPullParser) && m22900a(xmlPullParser.getName()).equals(str);
    }

    /* renamed from: d */
    public static String m22894d(XmlPullParser xmlPullParser, String str) {
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            if (xmlPullParser.getAttributeName(i).equals(str)) {
                return xmlPullParser.getAttributeValue(i);
            }
        }
        return null;
    }

    /* renamed from: e */
    public static String m22893e(XmlPullParser xmlPullParser, String str) {
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            if (m22900a(xmlPullParser.getAttributeName(i)).equals(str)) {
                return xmlPullParser.getAttributeValue(i);
            }
        }
        return null;
    }

    /* renamed from: a */
    private static String m22900a(String str) {
        int indexOf = str.indexOf(58);
        return indexOf == -1 ? str : str.substring(indexOf + 1);
    }
}
