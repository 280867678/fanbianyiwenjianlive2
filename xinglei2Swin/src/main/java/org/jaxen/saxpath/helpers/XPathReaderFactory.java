package org.jaxen.saxpath.helpers;

import org.jaxen.saxpath.SAXPathException;
import org.jaxen.saxpath.XPathReader;

public class XPathReaderFactory {
    protected static final String DEFAULT_DRIVER = "org.jaxen.saxpath.base.XPathReader";
    public static final String DRIVER_PROPERTY = "org.saxpath.driver";
    static /* synthetic */ Class class$org$jaxen$saxpath$XPathReader;
    static /* synthetic */ Class class$org$jaxen$saxpath$helpers$XPathReaderFactory;

    private XPathReaderFactory() {
    }

    public static org.jaxen.saxpath.XPathReader createReader() throws org.jaxen.saxpath.SAXPathException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = "org.saxpath.driver";	 Catch:{ SecurityException -> 0x0007 }
        r0 = java.lang.System.getProperty(r0);	 Catch:{ SecurityException -> 0x0007 }
        goto L_0x0008;
    L_0x0007:
        r0 = 0;
    L_0x0008:
        if (r0 == 0) goto L_0x0010;
    L_0x000a:
        r1 = r0.length();
        if (r1 != 0) goto L_0x0012;
    L_0x0010:
        r0 = "org.jaxen.saxpath.base.XPathReader";
    L_0x0012:
        r0 = createReader(r0);
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jaxen.saxpath.helpers.XPathReaderFactory.createReader():org.jaxen.saxpath.XPathReader");
    }

    public static XPathReader createReader(String str) throws SAXPathException {
        try {
            Class class$;
            if (class$org$jaxen$saxpath$helpers$XPathReaderFactory == null) {
                class$ = class$("org.jaxen.saxpath.helpers.XPathReaderFactory");
                class$org$jaxen$saxpath$helpers$XPathReaderFactory = class$;
            } else {
                class$ = class$org$jaxen$saxpath$helpers$XPathReaderFactory;
            }
            Class cls = Class.forName(str, true, class$.getClassLoader());
            if (class$org$jaxen$saxpath$XPathReader == null) {
                class$ = class$("org.jaxen.saxpath.XPathReader");
                class$org$jaxen$saxpath$XPathReader = class$;
            } else {
                class$ = class$org$jaxen$saxpath$XPathReader;
            }
            if (class$.isAssignableFrom(cls)) {
                try {
                    return (XPathReader) cls.newInstance();
                } catch (Throwable e) {
                    throw new SAXPathException(e);
                } catch (Throwable e2) {
                    throw new SAXPathException(e2);
                }
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Class [");
            stringBuffer.append(str);
            stringBuffer.append("] does not implement the org.jaxen.saxpath.XPathReader interface.");
            throw new SAXPathException(stringBuffer.toString());
        } catch (Throwable e22) {
            throw new SAXPathException(e22);
        }
    }

    static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (String str2) {
            throw new NoClassDefFoundError(str2.getMessage());
        }
    }
}
