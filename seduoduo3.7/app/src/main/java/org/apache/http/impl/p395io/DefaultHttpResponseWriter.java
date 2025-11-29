package org.apache.http.impl.p395io;

import java.io.IOException;
import org.apache.http.HttpResponse;
import org.apache.http.message.LineFormatter;
import org.apache.http.p396io.SessionOutputBuffer;

/* renamed from: org.apache.http.impl.io.DefaultHttpResponseWriter */
/* loaded from: classes3.dex */
public class DefaultHttpResponseWriter extends AbstractMessageWriter<HttpResponse> {
    public DefaultHttpResponseWriter(SessionOutputBuffer sessionOutputBuffer, LineFormatter lineFormatter) {
        super(sessionOutputBuffer, lineFormatter);
    }

    /* renamed from: a */
    public void mo776b(HttpResponse httpResponse) throws IOException {
        this.f43963c.mo650a(this.f43962b, httpResponse.mo696f());
        this.f43961a.mo741a(this.f43962b);
    }
}
