package org.apache.http.impl.p395io;

import java.io.IOException;
import org.apache.http.HttpRequest;
import org.apache.http.message.LineFormatter;
import org.apache.http.p396io.SessionOutputBuffer;
import org.apache.http.params.HttpParams;

@Deprecated
/* renamed from: org.apache.http.impl.io.HttpRequestWriter */
/* loaded from: classes3.dex */
public class HttpRequestWriter extends AbstractMessageWriter<HttpRequest> {
    public HttpRequestWriter(SessionOutputBuffer sessionOutputBuffer, LineFormatter lineFormatter, HttpParams httpParams) {
        super(sessionOutputBuffer, lineFormatter, httpParams);
    }

    /* renamed from: a */
    public void mo776b(HttpRequest httpRequest) throws IOException {
        this.f43963c.mo651a(this.f43962b, httpRequest.mo702h());
        this.f43961a.mo741a(this.f43962b);
    }
}
