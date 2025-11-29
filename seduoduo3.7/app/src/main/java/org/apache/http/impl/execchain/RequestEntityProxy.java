package org.apache.http.impl.execchain;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.HttpEntityEnclosingRequest;
import org.apache.http.HttpRequest;

/* loaded from: classes3.dex */
public class RequestEntityProxy implements HttpEntity {

    /* renamed from: a */
    public final HttpEntity f43945a;

    /* renamed from: b */
    public boolean f43946b = false;

    public RequestEntityProxy(HttpEntity httpEntity) {
        this.f43945a = httpEntity;
    }

    /* renamed from: a */
    public static void m817a(HttpEntityEnclosingRequest httpEntityEnclosingRequest) {
        HttpEntity a = httpEntityEnclosingRequest.mo705a();
        if (a != null && !a.isRepeatable() && !m818a(a)) {
            httpEntityEnclosingRequest.mo704a(new RequestEntityProxy(a));
        }
    }

    @Override // org.apache.http.HttpEntity
    /* renamed from: c */
    public Header mo815c() {
        return this.f43945a.mo815c();
    }

    @Override // org.apache.http.HttpEntity
    /* renamed from: d */
    public boolean mo814d() {
        return this.f43945a.mo814d();
    }

    @Override // org.apache.http.HttpEntity
    public InputStream getContent() throws IOException, IllegalStateException {
        return this.f43945a.getContent();
    }

    @Override // org.apache.http.HttpEntity
    public long getContentLength() {
        return this.f43945a.getContentLength();
    }

    @Override // org.apache.http.HttpEntity
    public Header getContentType() {
        return this.f43945a.getContentType();
    }

    @Override // org.apache.http.HttpEntity
    public boolean isRepeatable() {
        return this.f43945a.isRepeatable();
    }

    @Override // org.apache.http.HttpEntity
    public boolean isStreaming() {
        return this.f43945a.isStreaming();
    }

    public String toString() {
        return "RequestEntityProxy{" + this.f43945a + '}';
    }

    @Override // org.apache.http.HttpEntity
    public void writeTo(OutputStream outputStream) throws IOException {
        this.f43946b = true;
        this.f43945a.writeTo(outputStream);
    }

    /* renamed from: a */
    public static boolean m818a(HttpEntity httpEntity) {
        return httpEntity instanceof RequestEntityProxy;
    }

    /* renamed from: a */
    public static boolean m816a(HttpRequest httpRequest) {
        HttpEntity a;
        if (!(httpRequest instanceof HttpEntityEnclosingRequest) || (a = ((HttpEntityEnclosingRequest) httpRequest).mo705a()) == null) {
            return true;
        }
        if (!m818a(a) || ((RequestEntityProxy) a).m819a()) {
            return a.isRepeatable();
        }
        return true;
    }

    /* renamed from: a */
    public boolean m819a() {
        return this.f43946b;
    }
}
