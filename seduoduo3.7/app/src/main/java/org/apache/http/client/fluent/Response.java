package org.apache.http.client.fluent;

import java.io.IOException;
import java.io.InputStream;
import org.apache.http.HttpResponse;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.ResponseHandler;

/* loaded from: classes3.dex */
public class Response {

    /* renamed from: a */
    public final HttpResponse f42707a;

    /* renamed from: b */
    public boolean f42708b;

    public Response(HttpResponse httpResponse) {
        this.f42707a = httpResponse;
    }

    /* renamed from: a */
    public final void m2010a() {
        if (this.f42708b) {
            throw new IllegalStateException("Response content has been already consumed");
        }
    }

    /* renamed from: b */
    public final void m2008b() {
        if (!this.f42708b) {
            try {
                InputStream content = this.f42707a.mo701a().getContent();
                if (content != null) {
                    content.close();
                }
            } catch (Exception unused) {
            } catch (Throwable th) {
                this.f42708b = true;
                throw th;
            }
            this.f42708b = true;
        }
    }

    /* renamed from: a */
    public <T> T m2009a(ResponseHandler<T> responseHandler) throws ClientProtocolException, IOException {
        m2010a();
        try {
            return responseHandler.mo1502a(this.f42707a);
        } finally {
            m2008b();
        }
    }
}
