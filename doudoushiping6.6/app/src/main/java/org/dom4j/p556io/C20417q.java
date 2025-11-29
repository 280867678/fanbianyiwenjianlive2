package org.dom4j.p556io;

import java.io.PrintStream;
import org.xml.sax.SAXException;
import org.xml.sax.SAXNotRecognizedException;
import org.xml.sax.SAXNotSupportedException;
import org.xml.sax.XMLReader;
import org.xml.sax.helpers.XMLReaderFactory;

/* renamed from: org.dom4j.io.q */
/* loaded from: classes.dex */
class C20417q {

    /* renamed from: a */
    private static boolean f62924a = true;

    protected C20417q() {
    }

    /* renamed from: a */
    public static boolean m6346a(XMLReader xMLReader, String str, Object obj) {
        try {
            xMLReader.setProperty(str, obj);
            return true;
        } catch (SAXNotRecognizedException | SAXNotSupportedException unused) {
            return false;
        }
    }

    /* renamed from: a */
    public static boolean m6345a(XMLReader xMLReader, String str, boolean z) {
        try {
            xMLReader.setFeature(str, z);
            return true;
        } catch (SAXNotRecognizedException | SAXNotSupportedException unused) {
            return false;
        }
    }

    /* renamed from: a */
    public static XMLReader m6344a(boolean z) throws SAXException {
        XMLReader a = m6343a(z, true);
        if (a == null) {
            try {
                a = XMLReaderFactory.createXMLReader();
            } catch (Exception e) {
                if (m6347a()) {
                    System.out.println("Warning: Caught exception attempting to use SAX to load a SAX XMLReader ");
                    PrintStream printStream = System.out;
                    printStream.println("Warning: Exception was: " + e);
                    System.out.println("Warning: I will print the stack trace then carry on using the default SAX parser");
                    e.printStackTrace();
                }
                throw new SAXException(e);
            }
        }
        if (a != null) {
            m6345a(a, "http://xml.org/sax/features/namespaces", true);
            m6345a(a, "http://xml.org/sax/features/namespace-prefixes", false);
            m6345a(a, "http://xml.org/sax/properties/external-general-entities", false);
            m6345a(a, "http://xml.org/sax/properties/external-parameter-entities", false);
            m6345a(a, "http://apache.org/xml/features/nonvalidating/load-external-dtd", false);
            m6345a(a, "http://xml.org/sax/features/use-locator2", true);
            return a;
        }
        throw new SAXException("Couldn't create SAX reader");
    }

    /* renamed from: a */
    protected static XMLReader m6343a(boolean z, boolean z2) {
        try {
            return C20412l.m6410a(z, z2);
        } catch (Throwable th) {
            if (f62924a) {
                return null;
            }
            f62924a = true;
            if (!m6347a()) {
                return null;
            }
            System.out.println("Warning: Caught exception attempting to use JAXP to load a SAX XMLReader");
            PrintStream printStream = System.out;
            printStream.println("Warning: Exception was: " + th);
            th.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static boolean m6347a() {
        try {
            String property = System.getProperty("org.dom4j.verbose");
            if (property != null) {
                if (property.equalsIgnoreCase("true")) {
                }
            }
        } catch (Exception unused) {
        }
        return true;
    }
}
