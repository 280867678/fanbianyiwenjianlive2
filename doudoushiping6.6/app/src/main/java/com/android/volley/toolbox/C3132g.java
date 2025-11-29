package com.android.volley.toolbox;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import java.io.IOException;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.apache.http.HttpResponse;
import org.apache.http.NameValuePair;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpDelete;
import org.apache.http.client.methods.HttpEntityEnclosingRequestBase;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpHead;
import org.apache.http.client.methods.HttpOptions;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpPut;
import org.apache.http.client.methods.HttpTrace;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.entity.ByteArrayEntity;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.params.HttpConnectionParams;
import org.apache.http.params.HttpParams;

/* renamed from: com.android.volley.toolbox.g */
/* loaded from: classes2.dex */
public class C3132g implements AbstractC3135i {

    /* renamed from: b */
    private static final String f9392b = "Content-Type";

    /* renamed from: a */
    protected final HttpClient f9393a;

    /* renamed from: a */
    protected void m61651a(HttpUriRequest httpUriRequest) throws IOException {
    }

    public C3132g(HttpClient httpClient) {
        this.f9393a = httpClient;
    }

    /* renamed from: a */
    private static void m61650a(HttpUriRequest httpUriRequest, Map<String, String> map) {
        for (String str : map.keySet()) {
            httpUriRequest.setHeader(str, map.get(str));
        }
    }

    /* renamed from: a */
    private static List<NameValuePair> m61653a(Map<String, String> map) {
        ArrayList arrayList = new ArrayList(map.size());
        for (String str : map.keySet()) {
            arrayList.add(new BasicNameValuePair(str, map.get(str)));
        }
        return arrayList;
    }

    @Override // com.android.volley.toolbox.AbstractC3135i
    /* renamed from: a */
    public HttpResponse mo61645a(Request<?> request, Map<String, String> map) throws IOException, AuthFailureError {
        HttpUriRequest b = m61649b(request, map);
        m61650a(b, map);
        m61650a(b, request.m61739k());
        m61651a(b);
        HttpParams params = b.getParams();
        int v = request.m61733v();
        HttpConnectionParams.setConnectionTimeout(params, 5000);
        HttpConnectionParams.setSoTimeout(params, v);
        return this.f9393a.execute(b);
    }

    /* renamed from: b */
    static HttpUriRequest m61649b(Request<?> request, Map<String, String> map) throws AuthFailureError {
        switch (request.m61762a()) {
            case -1:
                byte[] o = request.mo61602o();
                if (o == null) {
                    return new HttpGet(request.m61743f());
                }
                HttpPost httpPost = new HttpPost(request.m61743f());
                httpPost.addHeader("Content-Type", request.mo61603n());
                httpPost.setEntity(new ByteArrayEntity(o));
                return httpPost;
            case 0:
                return new HttpGet(request.m61743f());
            case 1:
                HttpPost httpPost2 = new HttpPost(request.m61743f());
                httpPost2.addHeader("Content-Type", request.mo61601r());
                m61652a((HttpEntityEnclosingRequestBase) httpPost2, request);
                return httpPost2;
            case 2:
                HttpPut httpPut = new HttpPut(request.m61743f());
                httpPut.addHeader("Content-Type", request.mo61601r());
                m61652a((HttpEntityEnclosingRequestBase) httpPut, request);
                return httpPut;
            case 3:
                return new HttpDelete(request.m61743f());
            case 4:
                return new HttpHead(request.m61743f());
            case 5:
                return new HttpOptions(request.m61743f());
            case 6:
                return new HttpTrace(request.m61743f());
            case 7:
                C3133a aVar = new C3133a(request.m61743f());
                aVar.addHeader("Content-Type", request.mo61601r());
                m61652a((HttpEntityEnclosingRequestBase) aVar, request);
                return aVar;
            default:
                throw new IllegalStateException("Unknown request method.");
        }
    }

    /* renamed from: a */
    private static void m61652a(HttpEntityEnclosingRequestBase httpEntityEnclosingRequestBase, Request<?> request) throws AuthFailureError {
        byte[] s = request.mo61600s();
        if (s != null) {
            httpEntityEnclosingRequestBase.setEntity(new ByteArrayEntity(s));
        }
    }

    /* renamed from: com.android.volley.toolbox.g$a */
    /* loaded from: classes2.dex */
    public static final class C3133a extends HttpEntityEnclosingRequestBase {

        /* renamed from: a */
        public static final String f9394a = "PATCH";

        public String getMethod() {
            return f9394a;
        }

        public C3133a() {
        }

        public C3133a(URI uri) {
            setURI(uri);
        }

        public C3133a(String str) {
            setURI(URI.create(str));
        }
    }
}
