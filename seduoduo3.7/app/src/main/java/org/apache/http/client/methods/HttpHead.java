package org.apache.http.client.methods;

import java.net.URI;

/* loaded from: classes3.dex */
public class HttpHead extends HttpRequestBase {
    public HttpHead() {
    }

    @Override // org.apache.http.client.methods.HttpRequestBase, org.apache.http.client.methods.HttpUriRequest
    public String getMethod() {
        return "HEAD";
    }

    public HttpHead(URI uri) {
        m2004a(uri);
    }
}
