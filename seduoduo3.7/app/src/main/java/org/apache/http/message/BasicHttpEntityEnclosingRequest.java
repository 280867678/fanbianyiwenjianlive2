package org.apache.http.message;

import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.HttpEntityEnclosingRequest;
import org.apache.http.RequestLine;

/* loaded from: classes3.dex */
public class BasicHttpEntityEnclosingRequest extends BasicHttpRequest implements HttpEntityEnclosingRequest {

    /* renamed from: f */
    public HttpEntity f44085f;

    public BasicHttpEntityEnclosingRequest(RequestLine requestLine) {
        super(requestLine);
    }

    @Override // org.apache.http.HttpEntityEnclosingRequest
    /* renamed from: a */
    public HttpEntity mo705a() {
        return this.f44085f;
    }

    @Override // org.apache.http.HttpEntityEnclosingRequest
    /* renamed from: i */
    public boolean mo703i() {
        Header e = mo727e("Expect");
        return e != null && "100-continue".equalsIgnoreCase(e.getValue());
    }

    @Override // org.apache.http.HttpEntityEnclosingRequest
    /* renamed from: a */
    public void mo704a(HttpEntity httpEntity) {
        this.f44085f = httpEntity;
    }
}
