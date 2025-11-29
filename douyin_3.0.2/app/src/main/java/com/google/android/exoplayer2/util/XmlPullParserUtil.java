package com.google.android.exoplayer2.util;

import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: com.google.android.exoplayer2.util.ac */
/* loaded from: classes.dex */
public final class XmlPullParserUtil {
    private XmlPullParserUtil() {
    }

    /* renamed from: a */
    public static boolean m20313a(XmlPullParser xmlPullParser, String str) throws XmlPullParserException {
        return m20314a(xmlPullParser) && xmlPullParser.getName().equals(str);
    }

    /* renamed from: a */
    public static boolean m20314a(XmlPullParser xmlPullParser) throws XmlPullParserException {
        return xmlPullParser.getEventType() == 3;
    }

    /* renamed from: b */
    public static boolean m20311b(XmlPullParser xmlPullParser, String str) throws XmlPullParserException {
        return m20312b(xmlPullParser) && xmlPullParser.getName().equals(str);
    }

    /* renamed from: b */
    public static boolean m20312b(XmlPullParser xmlPullParser) throws XmlPullParserException {
        return xmlPullParser.getEventType() == 2;
    }

    /* renamed from: c */
    public static boolean m20310c(XmlPullParser xmlPullParser, String str) throws XmlPullParserException {
        return m20312b(xmlPullParser) && m20315a(xmlPullParser.getName()).equals(str);
    }

    /* renamed from: d */
    public static String m20309d(XmlPullParser xmlPullParser, String str) {
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            if (xmlPullParser.getAttributeName(i).equals(str)) {
                return xmlPullParser.getAttributeValue(i);
            }
        }
        return null;
    }

    /* renamed from: e */
    public static String m20308e(XmlPullParser xmlPullParser, String str) {
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            if (m20315a(xmlPullParser.getAttributeName(i)).equals(str)) {
                return xmlPullParser.getAttributeValue(i);
            }
        }
        return null;
    }

    /* renamed from: a */
    private static String m20315a(String str) {
        int indexOf = str.indexOf(58);
        return indexOf == -1 ? str : str.substring(indexOf + 1);
    }
}
