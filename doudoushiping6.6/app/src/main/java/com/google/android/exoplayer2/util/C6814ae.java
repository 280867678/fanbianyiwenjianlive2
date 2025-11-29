package com.google.android.exoplayer2.util;

import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: com.google.android.exoplayer2.util.ae */
/* loaded from: classes4.dex */
public final class C6814ae {
    private C6814ae() {
    }

    /* renamed from: a */
    public static boolean m47721a(XmlPullParser xmlPullParser, String str) throws XmlPullParserException {
        return m47722a(xmlPullParser) && xmlPullParser.getName().equals(str);
    }

    /* renamed from: a */
    public static boolean m47722a(XmlPullParser xmlPullParser) throws XmlPullParserException {
        return xmlPullParser.getEventType() == 3;
    }

    /* renamed from: b */
    public static boolean m47719b(XmlPullParser xmlPullParser, String str) throws XmlPullParserException {
        return m47720b(xmlPullParser) && xmlPullParser.getName().equals(str);
    }

    /* renamed from: b */
    public static boolean m47720b(XmlPullParser xmlPullParser) throws XmlPullParserException {
        return xmlPullParser.getEventType() == 2;
    }

    /* renamed from: c */
    public static boolean m47718c(XmlPullParser xmlPullParser, String str) throws XmlPullParserException {
        return m47720b(xmlPullParser) && m47723a(xmlPullParser.getName()).equals(str);
    }

    /* renamed from: d */
    public static String m47717d(XmlPullParser xmlPullParser, String str) {
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            if (xmlPullParser.getAttributeName(i).equals(str)) {
                return xmlPullParser.getAttributeValue(i);
            }
        }
        return null;
    }

    /* renamed from: e */
    public static String m47716e(XmlPullParser xmlPullParser, String str) {
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            if (m47723a(xmlPullParser.getAttributeName(i)).equals(str)) {
                return xmlPullParser.getAttributeValue(i);
            }
        }
        return null;
    }

    /* renamed from: a */
    private static String m47723a(String str) {
        int indexOf = str.indexOf(58);
        return indexOf == -1 ? str : str.substring(indexOf + 1);
    }
}
