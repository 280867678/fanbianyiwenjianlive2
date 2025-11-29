package e.a.u.a.f.r;

import java.util.Iterator;
import java.util.LinkedList;
import org.xml.sax.Attributes;
import org.xml.sax.helpers.DefaultHandler;

/* compiled from: AbstractHandler.java */
/* loaded from: classes.dex */
public abstract class a extends DefaultHandler {

    /* renamed from: b  reason: collision with root package name */
    public final StringBuilder f7821b = new StringBuilder();

    /* renamed from: c  reason: collision with root package name */
    public final LinkedList<String> f7822c = new LinkedList<>();

    public abstract void a(String str, String str2, String str3);

    public abstract void a(String str, String str2, String str3, Attributes attributes);

    public final boolean a() {
        return this.f7822c.isEmpty();
    }

    public final String b() {
        return this.f7821b.toString();
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public final void characters(char[] cArr, int i2, int i3) {
        this.f7821b.append(cArr, i2, i3);
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public final void endElement(String str, String str2, String str3) {
        this.f7822c.removeLast();
        a(str, str2, str3);
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public final void startElement(String str, String str2, String str3, Attributes attributes) {
        this.f7821b.setLength(0);
        a(str, str2, str3, attributes);
        this.f7822c.add(str2);
    }

    public final boolean a(String... strArr) {
        if (strArr.length != this.f7822c.size()) {
            return false;
        }
        Iterator<String> it = this.f7822c.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            String next = it.next();
            String str = strArr[i2];
            if (!str.equals("*") && !str.equals(next)) {
                return false;
            }
            i2++;
        }
        return true;
    }
}
