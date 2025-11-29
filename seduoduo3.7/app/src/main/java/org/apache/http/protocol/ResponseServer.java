package org.apache.http.protocol;

import java.io.IOException;
import org.apache.http.HttpException;
import org.apache.http.HttpResponse;
import org.apache.http.HttpResponseInterceptor;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class ResponseServer implements HttpResponseInterceptor {

    /* renamed from: a */
    public final String f44199a;

    public ResponseServer(String str) {
        this.f44199a = str;
    }

    @Override // org.apache.http.HttpResponseInterceptor
    /* renamed from: a */
    public void mo490a(HttpResponse httpResponse, HttpContext httpContext) throws HttpException, IOException {
        String str;
        Args.m475a(httpResponse, "HTTP response");
        if (!httpResponse.mo729d("Server") && (str = this.f44199a) != null) {
            httpResponse.mo739a("Server", str);
        }
    }

    public ResponseServer() {
        this(null);
    }
}
