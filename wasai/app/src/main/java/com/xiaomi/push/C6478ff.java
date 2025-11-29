package com.xiaomi.push;

import com.wasai.apk.socket.ConnectManager;
import java.io.ByteArrayInputStream;
import java.io.InputStreamReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* renamed from: com.xiaomi.push.ff */
/* loaded from: classes2.dex */
public class C6478ff {

    /* renamed from: a */
    private XmlPullParser f24603a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C6478ff() {
        try {
            this.f24603a = XmlPullParserFactory.newInstance().newPullParser();
            this.f24603a.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", true);
        } catch (XmlPullParserException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public AbstractC6506gc m1894a(byte[] bArr, AbstractC6485fl flVar) {
        this.f24603a.setInput(new InputStreamReader(new ByteArrayInputStream(bArr)));
        this.f24603a.next();
        int eventType = this.f24603a.getEventType();
        String name = this.f24603a.getName();
        if (eventType != 2) {
            return null;
        }
        if (name.equals(ConnectManager.MESSAGE)) {
            return C6517gk.m1737a(this.f24603a);
        }
        if (name.equals("iq")) {
            return C6517gk.m1732a(this.f24603a, flVar);
        }
        if (name.equals("presence")) {
            return C6517gk.m1736a(this.f24603a);
        }
        if (this.f24603a.getName().equals("stream")) {
            return null;
        }
        if (this.f24603a.getName().equals("error")) {
            throw new C6497fw(C6517gk.m1735a(this.f24603a));
        } else if (this.f24603a.getName().equals("warning")) {
            this.f24603a.next();
            this.f24603a.getName().equals("multi-login");
            return null;
        } else {
            this.f24603a.getName().equals("bind");
            return null;
        }
    }
}
