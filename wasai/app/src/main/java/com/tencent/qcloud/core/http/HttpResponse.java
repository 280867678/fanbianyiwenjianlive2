package com.tencent.qcloud.core.http;

import com.tencent.qcloud.core.common.QCloudServiceException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import p054c.Response;

/* loaded from: classes.dex */
public final class HttpResponse<T> {
    final HttpRequest<T> request;
    final Response response;

    /* JADX INFO: Access modifiers changed from: package-private */
    public HttpResponse(HttpRequest<T> httpRequest, Response acVar) {
        this.request = httpRequest;
        this.response = acVar;
    }

    public HttpRequest<T> request() {
        return this.request;
    }

    public int code() {
        return this.response.m21172b();
    }

    public String message() {
        return this.response.m21170d();
    }

    public String header(String str) {
        return this.response.m21174a(str);
    }

    public Map<String, List<String>> headers() {
        return this.response.m21168f().m21040c();
    }

    public final long contentLength() {
        if (this.response.m21167g() == null) {
            return 0L;
        }
        return this.response.m21167g().mo21139b();
    }

    public final InputStream byteStream() {
        if (this.response.m21167g() == null) {
            return null;
        }
        return this.response.m21167g().m21144c();
    }

    public final byte[] bytes() throws IOException {
        if (this.response.m21167g() == null) {
            return null;
        }
        return this.response.m21167g().m21143e();
    }

    public final String string() throws IOException {
        if (this.response.m21167g() == null) {
            return null;
        }
        return this.response.m21167g().m21142f();
    }

    public final boolean isSuccessful() {
        Response acVar = this.response;
        return acVar != null && acVar.m21171c();
    }

    public static void checkResponseSuccessful(HttpResponse httpResponse) throws QCloudServiceException {
        if (httpResponse == null) {
            throw new QCloudServiceException("response is null");
        } else if (!httpResponse.isSuccessful()) {
            QCloudServiceException qCloudServiceException = new QCloudServiceException(httpResponse.message());
            qCloudServiceException.setStatusCode(httpResponse.code());
            throw qCloudServiceException;
        }
    }

    public String toString() {
        return String.format(Locale.ENGLISH, "http code = %d, http message = %s %nheader is %s", Integer.valueOf(code()), message(), this.response.m21168f().m21040c());
    }
}
