package org.apache.http.impl.p395io;

import java.io.IOException;
import org.apache.http.HttpRequest;
import org.apache.http.message.LineFormatter;
import org.apache.http.p396io.SessionOutputBuffer;

/* renamed from: org.apache.http.impl.io.DefaultHttpRequestWriter */
/* loaded from: classes3.dex */
public class DefaultHttpRequestWriter extends AbstractMessageWriter<HttpRequest> {
    public DefaultHttpRequestWriter(SessionOutputBuffer sessionOutputBuffer, LineFormatter lineFormatter) {
        super(sessionOutputBuffer, lineFormatter);
    }

    /* renamed from: a */
    public void mo776b(HttpRequest httpRequest) throws IOException {
        this.f43963c.mo651a(this.f43962b, httpRequest.mo702h());
        this.f43961a.mo741a(this.f43962b);
    }
}
