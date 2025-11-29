package com.amazonaws.services.s3.model.transform;

import java.util.Iterator;
import java.util.LinkedList;
import org.slf4j.Marker;
import org.xml.sax.Attributes;
import org.xml.sax.helpers.DefaultHandler;

/* loaded from: classes.dex */
abstract class AbstractHandler extends DefaultHandler {
    private final StringBuilder a = new StringBuilder();
    private final LinkedList<String> b = new LinkedList<>();

    protected abstract void a(String str, String str2, String str3);

    protected abstract void a(String str, String str2, String str3, Attributes attributes);

    /* JADX INFO: Access modifiers changed from: protected */
    public final boolean a() {
        return this.b.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final String b() {
        return this.a.toString();
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public final void characters(char[] cArr, int i, int i2) {
        this.a.append(cArr, i, i2);
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public final void endElement(String str, String str2, String str3) {
        this.b.removeLast();
        a(str, str2, str3);
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public final void startElement(String str, String str2, String str3, Attributes attributes) {
        this.a.setLength(0);
        a(str, str2, str3, attributes);
        this.b.add(str2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final boolean a(String... strArr) {
        if (strArr.length != this.b.size()) {
            return false;
        }
        Iterator<String> it2 = this.b.iterator();
        int i = 0;
        while (it2.hasNext()) {
            String next = it2.next();
            String str = strArr[i];
            if (!str.equals(Marker.ANY_MARKER) && !str.equals(next)) {
                return false;
            }
            i++;
        }
        return true;
    }
}
