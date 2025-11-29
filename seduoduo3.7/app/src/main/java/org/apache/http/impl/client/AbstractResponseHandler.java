package org.apache.http.impl.client;

import java.io.IOException;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.StatusLine;
import org.apache.http.client.HttpResponseException;
import org.apache.http.client.ResponseHandler;
import org.apache.http.util.EntityUtils;

/* loaded from: classes3.dex */
public abstract class AbstractResponseHandler<T> implements ResponseHandler<T> {
    /* renamed from: a */
    public abstract T mo1503a(HttpEntity httpEntity) throws IOException;

    @Override // org.apache.http.client.ResponseHandler
    /* renamed from: a */
    public T mo1502a(HttpResponse httpResponse) throws HttpResponseException, IOException {
        StatusLine f = httpResponse.mo696f();
        HttpEntity a = httpResponse.mo701a();
        if (f.mo679d() >= 300) {
            EntityUtils.m438a(a);
            throw new HttpResponseException(f.mo679d(), f.mo678e());
        } else if (a == null) {
            return null;
        } else {
            return mo1503a(a);
        }
    }
}
