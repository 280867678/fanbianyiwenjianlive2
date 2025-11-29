package d.g.a.a;

import org.apache.http.Header;
import org.xml.sax.helpers.DefaultHandler;

/* compiled from: SaxAsyncHttpResponseHandler.java */
/* loaded from: classes.dex */
public abstract class w<T extends DefaultHandler> extends c {
    private static final String p = "SaxAsyncHttpResponseHandler";
    private T o;

    public w(T t) {
        this.o = null;
        if (t != null) {
            this.o = t;
            return;
        }
        throw new Error("null instance of <T extends DefaultHandler> passed to constructor");
    }

    public abstract void a(int i2, Header[] headerArr, T t);

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0042, code lost:
        if (r4 == null) goto L_0x005b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004d, code lost:
        if (r4 == null) goto L_0x005b;
     */
    @Override // d.g.a.a.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected byte[] a(org.apache.http.HttpEntity r7) throws java.io.IOException {
        /*
            r6 = this;
            java.lang.String r0 = "getResponseData exception"
            java.lang.String r1 = "SaxAsyncHttpResponseHandler"
            r2 = 0
            if (r7 == 0) goto L_0x005b
            java.io.InputStream r7 = r7.getContent()
            if (r7 == 0) goto L_0x005b
            javax.xml.parsers.SAXParserFactory r3 = javax.xml.parsers.SAXParserFactory.newInstance()     // Catch: all -> 0x0038, ParserConfigurationException -> 0x003a, SAXException -> 0x0045
            javax.xml.parsers.SAXParser r3 = r3.newSAXParser()     // Catch: all -> 0x0038, ParserConfigurationException -> 0x003a, SAXException -> 0x0045
            org.xml.sax.XMLReader r3 = r3.getXMLReader()     // Catch: all -> 0x0038, ParserConfigurationException -> 0x003a, SAXException -> 0x0045
            T extends org.xml.sax.helpers.DefaultHandler r4 = r6.o     // Catch: all -> 0x0038, ParserConfigurationException -> 0x003a, SAXException -> 0x0045
            r3.setContentHandler(r4)     // Catch: all -> 0x0038, ParserConfigurationException -> 0x003a, SAXException -> 0x0045
            java.io.InputStreamReader r4 = new java.io.InputStreamReader     // Catch: all -> 0x0038, ParserConfigurationException -> 0x003a, SAXException -> 0x0045
            java.lang.String r5 = "UTF-8"
            r4.<init>(r7, r5)     // Catch: all -> 0x0038, ParserConfigurationException -> 0x003a, SAXException -> 0x0045
            org.xml.sax.InputSource r5 = new org.xml.sax.InputSource     // Catch: ParserConfigurationException -> 0x0034, SAXException -> 0x0036, all -> 0x0050
            r5.<init>(r4)     // Catch: ParserConfigurationException -> 0x0034, SAXException -> 0x0036, all -> 0x0050
            r3.parse(r5)     // Catch: ParserConfigurationException -> 0x0034, SAXException -> 0x0036, all -> 0x0050
            d.g.a.a.a.a(r7)
        L_0x0030:
            r4.close()     // Catch: IOException -> 0x005b
            goto L_0x005b
        L_0x0034:
            r3 = move-exception
            goto L_0x003c
        L_0x0036:
            r3 = move-exception
            goto L_0x0047
        L_0x0038:
            r0 = move-exception
            goto L_0x0052
        L_0x003a:
            r3 = move-exception
            r4 = r2
        L_0x003c:
            android.util.Log.e(r1, r0, r3)     // Catch: all -> 0x0050
            d.g.a.a.a.a(r7)
            if (r4 == 0) goto L_0x005b
            goto L_0x0030
        L_0x0045:
            r3 = move-exception
            r4 = r2
        L_0x0047:
            android.util.Log.e(r1, r0, r3)     // Catch: all -> 0x0050
            d.g.a.a.a.a(r7)
            if (r4 == 0) goto L_0x005b
            goto L_0x0030
        L_0x0050:
            r0 = move-exception
            r2 = r4
        L_0x0052:
            d.g.a.a.a.a(r7)
            if (r2 == 0) goto L_0x005a
            r2.close()     // Catch: IOException -> 0x005a
        L_0x005a:
            throw r0
        L_0x005b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: d.g.a.a.w.a(org.apache.http.HttpEntity):byte[]");
    }

    public abstract void b(int i2, Header[] headerArr, T t);

    @Override // d.g.a.a.c
    public void b(int i2, Header[] headerArr, byte[] bArr) {
        b(i2, headerArr, (Header[]) this.o);
    }

    @Override // d.g.a.a.c
    public void b(int i2, Header[] headerArr, byte[] bArr, Throwable th) {
        b(i2, headerArr, (Header[]) this.o);
    }
}
