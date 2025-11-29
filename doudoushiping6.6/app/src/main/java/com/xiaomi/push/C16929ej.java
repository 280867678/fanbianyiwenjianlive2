package com.xiaomi.push;

import io.fabric.sdk.android.services.settings.C17720u;
import java.io.ByteArrayInputStream;
import java.io.InputStreamReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* renamed from: com.xiaomi.push.ej */
/* loaded from: classes5.dex */
public class C16929ej {

    /* renamed from: a */
    private XmlPullParser f53173a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C16929ej() {
        try {
            this.f53173a = XmlPullParserFactory.newInstance().newPullParser();
            this.f53173a.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", true);
        } catch (XmlPullParserException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public AbstractC16959fj m20682a(byte[] bArr, AbstractC16936ep epVar) {
        this.f53173a.setInput(new InputStreamReader(new ByteArrayInputStream(bArr)));
        this.f53173a.next();
        int eventType = this.f53173a.getEventType();
        String name = this.f53173a.getName();
        if (eventType != 2) {
            return null;
        }
        if (name.equals(C17720u.f56325aw)) {
            return C16967fq.m20497a(this.f53173a);
        }
        if (name.equals("iq")) {
            return C16967fq.m20496a(this.f53173a, epVar);
        }
        if (name.equals("presence")) {
            return C16967fq.m20494b(this.f53173a);
        }
        if (this.f53173a.getName().equals("stream")) {
            return null;
        }
        if (this.f53173a.getName().equals("error")) {
            throw new C16973fw(C16967fq.m20493c(this.f53173a));
        } else if (this.f53173a.getName().equals("warning")) {
            this.f53173a.next();
            this.f53173a.getName().equals("multi-login");
            return null;
        } else {
            this.f53173a.getName().equals("bind");
            return null;
        }
    }
}
