package com.amazonaws.services.p092s3.model.transform;

import java.util.Iterator;
import java.util.LinkedList;
import org.xml.sax.Attributes;
import org.xml.sax.helpers.DefaultHandler;

/* renamed from: com.amazonaws.services.s3.model.transform.AbstractHandler */
/* loaded from: classes2.dex */
abstract class AbstractHandler extends DefaultHandler {

    /* renamed from: a */
    private final StringBuilder f8881a = new StringBuilder();

    /* renamed from: b */
    private final LinkedList<String> f8882b = new LinkedList<>();

    /* renamed from: a */
    protected abstract void mo62160a(String str, String str2, String str3);

    /* renamed from: a */
    protected abstract void mo62159a(String str, String str2, String str3, Attributes attributes);

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public final void startElement(String str, String str2, String str3, Attributes attributes) {
        this.f8881a.setLength(0);
        mo62159a(str, str2, str3, attributes);
        this.f8882b.add(str2);
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public final void endElement(String str, String str2, String str3) {
        this.f8882b.removeLast();
        mo62160a(str, str2, str3);
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public final void characters(char[] cArr, int i, int i2) {
        this.f8881a.append(cArr, i, i2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final String m62365a() {
        return this.f8881a.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public final boolean m62363b() {
        return this.f8882b.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final boolean m62364a(String... strArr) {
        if (strArr.length != this.f8882b.size()) {
            return false;
        }
        Iterator<String> it2 = this.f8882b.iterator();
        int i = 0;
        while (it2.hasNext()) {
            String next = it2.next();
            String str = strArr[i];
            if (!str.equals("*") && !str.equals(next)) {
                return false;
            }
            i++;
        }
        return true;
    }
}
