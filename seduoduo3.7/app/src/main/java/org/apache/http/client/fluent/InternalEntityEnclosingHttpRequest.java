package org.apache.http.client.fluent;

import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.HttpEntityEnclosingRequest;

/* loaded from: classes3.dex */
public class InternalEntityEnclosingHttpRequest extends InternalHttpRequest implements HttpEntityEnclosingRequest {

    /* renamed from: i */
    public HttpEntity f42690i;

    @Override // org.apache.http.HttpEntityEnclosingRequest
    /* renamed from: a */
    public HttpEntity mo705a() {
        return this.f42690i;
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
        this.f42690i = httpEntity;
    }
}
