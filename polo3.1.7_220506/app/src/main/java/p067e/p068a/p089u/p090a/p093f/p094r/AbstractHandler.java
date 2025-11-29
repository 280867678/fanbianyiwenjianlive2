package p067e.p068a.p089u.p090a.p093f.p094r;

import java.util.Iterator;
import java.util.LinkedList;
import org.xml.sax.Attributes;
import org.xml.sax.helpers.DefaultHandler;

/* renamed from: e.a.u.a.f.r.a */
/* loaded from: classes.dex */
public abstract class AbstractHandler extends DefaultHandler {

    /* renamed from: b */
    public final StringBuilder f12063b = new StringBuilder();

    /* renamed from: c */
    public final LinkedList<String> f12064c = new LinkedList<>();

    /* renamed from: a */
    public abstract void mo10530a(String str, String str2, String str3);

    /* renamed from: a */
    public abstract void mo10529a(String str, String str2, String str3, Attributes attributes);

    /* renamed from: a */
    public final boolean m10544a() {
        return this.f12064c.isEmpty();
    }

    /* renamed from: b */
    public final String m10542b() {
        return this.f12063b.toString();
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public final void characters(char[] cArr, int i, int i2) {
        this.f12063b.append(cArr, i, i2);
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public final void endElement(String str, String str2, String str3) {
        this.f12064c.removeLast();
        mo10530a(str, str2, str3);
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public final void startElement(String str, String str2, String str3, Attributes attributes) {
        this.f12063b.setLength(0);
        mo10529a(str, str2, str3, attributes);
        this.f12064c.add(str2);
    }

    /* renamed from: a */
    public final boolean m10543a(String... strArr) {
        if (strArr.length != this.f12064c.size()) {
            return false;
        }
        Iterator<String> it = this.f12064c.iterator();
        int i = 0;
        while (it.hasNext()) {
            String next = it.next();
            String str = strArr[i];
            if (!str.equals("*") && !str.equals(next)) {
                return false;
            }
            i++;
        }
        return true;
    }
}
