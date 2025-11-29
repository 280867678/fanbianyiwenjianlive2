package d.l.c;

import java.io.ByteArrayInputStream;
import java.io.InputStreamReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* loaded from: classes.dex */
public class o4 {

    /* renamed from: a  reason: collision with root package name */
    private XmlPullParser f10680a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public o4() {
        try {
            this.f10680a = XmlPullParserFactory.newInstance().newPullParser();
            this.f10680a.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", true);
        } catch (XmlPullParserException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public k5 a(byte[] bArr, s4 s4Var) {
        this.f10680a.setInput(new InputStreamReader(new ByteArrayInputStream(bArr)));
        this.f10680a.next();
        int eventType = this.f10680a.getEventType();
        String name = this.f10680a.getName();
        if (eventType != 2) {
            return null;
        }
        if (name.equals("message")) {
            return s5.a(this.f10680a);
        }
        if (name.equals("iq")) {
            return s5.a(this.f10680a, s4Var);
        }
        if (name.equals("presence")) {
            return s5.m5905a(this.f10680a);
        }
        if (this.f10680a.getName().equals("stream")) {
            return null;
        }
        if (this.f10680a.getName().equals("error")) {
            throw new d5(s5.m5906a(this.f10680a));
        } else if (this.f10680a.getName().equals("warning")) {
            this.f10680a.next();
            this.f10680a.getName().equals("multi-login");
            return null;
        } else {
            this.f10680a.getName().equals("bind");
            return null;
        }
    }
}
