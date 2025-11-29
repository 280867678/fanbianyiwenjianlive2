package org.apache.http.impl.client.cache;

import java.lang.reflect.Proxy;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class Proxies {
    /* renamed from: a */
    public static CloseableHttpResponse m1189a(HttpResponse httpResponse) {
        Args.m475a(httpResponse, "HTTP response");
        return httpResponse instanceof CloseableHttpResponse ? (CloseableHttpResponse) httpResponse : (CloseableHttpResponse) Proxy.newProxyInstance(ResponseProxyHandler.class.getClassLoader(), new Class[]{CloseableHttpResponse.class}, new ResponseProxyHandler(httpResponse));
    }
}
