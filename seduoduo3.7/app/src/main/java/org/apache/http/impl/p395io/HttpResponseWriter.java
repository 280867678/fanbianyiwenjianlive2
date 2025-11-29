package org.apache.http.impl.p395io;

import java.io.IOException;
import org.apache.http.HttpResponse;

@Deprecated
/* renamed from: org.apache.http.impl.io.HttpResponseWriter */
/* loaded from: classes3.dex */
public class HttpResponseWriter extends AbstractMessageWriter<HttpResponse> {
    /* renamed from: a */
    public void mo776b(HttpResponse httpResponse) throws IOException {
        this.f43963c.mo650a(this.f43962b, httpResponse.mo696f());
        this.f43961a.mo741a(this.f43962b);
    }
}
