package org.apache.http.impl.client;

import java.io.IOException;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.client.HttpResponseException;
import org.apache.http.util.EntityUtils;

/* loaded from: classes3.dex */
public class BasicResponseHandler extends AbstractResponseHandler<String> {
    @Override // org.apache.http.impl.client.AbstractResponseHandler
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public String mo1503a(HttpEntity httpEntity) throws IOException {
        return EntityUtils.m435c(httpEntity);
    }

    @Override // org.apache.http.impl.client.AbstractResponseHandler, org.apache.http.client.ResponseHandler
    /* renamed from: a */
    public String mo1502a(HttpResponse httpResponse) throws HttpResponseException, IOException {
        return (String) super.mo1502a(httpResponse);
    }
}
