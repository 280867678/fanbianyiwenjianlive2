package org.seamless.xml;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.logging.Logger;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import org.xmlpull.v1.XmlSerializer;

/* renamed from: org.seamless.xml.f */
/* loaded from: classes.dex */
public class C21522f {

    /* renamed from: a */
    static XmlPullParserFactory f66667a;

    /* renamed from: b */
    private static final Logger f66668b = Logger.getLogger(C21522f.class.getName());

    static {
        try {
            f66667a = XmlPullParserFactory.newInstance();
            f66667a.setNamespaceAware(true);
        } catch (XmlPullParserException e) {
            f66668b.severe("cannot create XmlPullParserFactory instance: " + e);
        }
    }

    /* renamed from: a */
    public static XmlPullParser m1134a(String str) throws XmlPullParserException {
        XmlPullParser a = m1135a();
        try {
            a.setInput(new ByteArrayInputStream(str.getBytes("UTF-8")), "UTF-8");
            return a;
        } catch (UnsupportedEncodingException unused) {
            throw new XmlPullParserException("UTF-8: unsupported encoding");
        }
    }

    /* renamed from: a */
    public static XmlPullParser m1135a() throws XmlPullParserException {
        XmlPullParserFactory xmlPullParserFactory = f66667a;
        if (xmlPullParserFactory != null) {
            return xmlPullParserFactory.newPullParser();
        }
        throw new XmlPullParserException("no XML Pull parser factory");
    }

    /* renamed from: b */
    public static XmlSerializer m1129b() throws XmlPullParserException {
        XmlPullParserFactory xmlPullParserFactory = f66667a;
        if (xmlPullParserFactory != null) {
            return xmlPullParserFactory.newSerializer();
        }
        throw new XmlPullParserException("no XML Pull parser factory");
    }

    /* renamed from: a */
    public static void m1132a(XmlSerializer xmlSerializer, int i) {
        if (i > 0) {
            try {
                xmlSerializer.setFeature("http://xmlpull.org/v1/doc/features.html#indent-output", true);
            } catch (Exception e) {
                Logger logger = f66668b;
                logger.warning("error setting feature of XmlSerializer: " + e);
            }
        }
    }

    /* renamed from: a */
    public static void m1133a(XmlPullParser xmlPullParser, String str) throws IOException, XmlPullParserException {
        while (true) {
            int next = xmlPullParser.next();
            if (next == 1) {
                return;
            }
            if (next == 3 && xmlPullParser.getName().equals(str)) {
                return;
            }
        }
    }

    /* renamed from: b */
    public static void m1127b(XmlPullParser xmlPullParser, String str) throws IOException, XmlPullParserException {
        while (true) {
            int next = xmlPullParser.next();
            if (next == 1) {
                throw new IOException(String.format("tag '%s' not found", str));
            } else if (next == 2 && xmlPullParser.getName().equals(str)) {
                return;
            }
        }
    }

    /* renamed from: a */
    public static void m1130a(XmlSerializer xmlSerializer, String str, String str2, String str3) throws Exception {
        if (!m1128b(str3)) {
            xmlSerializer.startTag(str, str2);
            xmlSerializer.text(str3);
            xmlSerializer.endTag(str, str2);
        }
    }

    /* renamed from: b */
    public static boolean m1128b(String str) {
        return str == null || str.length() == 0;
    }

    /* renamed from: a */
    public static void m1131a(XmlSerializer xmlSerializer, String str, String str2, Object obj, Object obj2) throws Exception {
        if (obj != null && !obj.equals(obj2)) {
            xmlSerializer.startTag(str, str2);
            xmlSerializer.text(obj.toString());
            xmlSerializer.endTag(str, str2);
        }
    }

    /* renamed from: c */
    public static String m1126c(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        boolean z = false;
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (charAt == '&') {
                String substring = str.substring(i, Math.min(i + 10, str.length()));
                if (substring.startsWith("&#") || substring.startsWith("&lt;") || substring.startsWith("&gt;") || substring.startsWith("&amp;") || substring.startsWith("&apos;") || substring.startsWith("&quot;")) {
                    sb.append(charAt);
                } else {
                    sb.append("&amp;");
                    z = true;
                }
            } else {
                sb.append(charAt);
            }
        }
        if (z) {
            f66668b.warning("fixed badly encoded entities in XML");
        }
        return sb.toString();
    }
}
