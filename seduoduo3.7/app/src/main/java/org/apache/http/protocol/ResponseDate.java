package org.apache.http.protocol;

import java.io.IOException;
import org.apache.http.HttpException;
import org.apache.http.HttpResponse;
import org.apache.http.HttpResponseInterceptor;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class ResponseDate implements HttpResponseInterceptor {

    /* renamed from: a */
    public static final HttpDateGenerator f44198a = new HttpDateGenerator();

    @Override // org.apache.http.HttpResponseInterceptor
    /* renamed from: a */
    public void mo490a(HttpResponse httpResponse, HttpContext httpContext) throws HttpException, IOException {
        Args.m475a(httpResponse, "HTTP response");
        if (httpResponse.mo696f().mo679d() >= 200 && !httpResponse.mo729d("Date")) {
            httpResponse.mo734b("Date", f44198a.m516a());
        }
    }
}
