package org.apache.http.client.methods;

import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.HttpEntityEnclosingRequest;
import org.apache.http.client.utils.CloneUtils;

/* loaded from: classes3.dex */
public abstract class HttpEntityEnclosingRequestBase extends HttpRequestBase implements HttpEntityEnclosingRequest {

    /* renamed from: g */
    public HttpEntity f42712g;

    @Override // org.apache.http.HttpEntityEnclosingRequest
    /* renamed from: a */
    public HttpEntity mo705a() {
        return this.f42712g;
    }

    @Override // org.apache.http.client.methods.AbstractExecutionAwareRequest
    public Object clone() throws CloneNotSupportedException {
        HttpEntityEnclosingRequestBase httpEntityEnclosingRequestBase = (HttpEntityEnclosingRequestBase) super.clone();
        HttpEntity httpEntity = this.f42712g;
        if (httpEntity != null) {
            httpEntityEnclosingRequestBase.f42712g = (HttpEntity) CloneUtils.m1956a(httpEntity);
        }
        return httpEntityEnclosingRequestBase;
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
        this.f42712g = httpEntity;
    }
}
