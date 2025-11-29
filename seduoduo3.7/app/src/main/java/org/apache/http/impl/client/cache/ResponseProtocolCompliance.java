package org.apache.http.impl.client.cache;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import org.apache.http.Header;
import org.apache.http.HeaderElement;
import org.apache.http.HttpEntity;
import org.apache.http.HttpEntityEnclosingRequest;
import org.apache.http.HttpRequest;
import org.apache.http.HttpResponse;
import org.apache.http.HttpVersion;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.methods.HttpRequestWrapper;
import org.apache.http.client.utils.DateUtils;
import org.apache.http.message.BasicHeader;

/* loaded from: classes3.dex */
public class ResponseProtocolCompliance {
    /* renamed from: a */
    public void m1159a(HttpRequestWrapper httpRequestWrapper, HttpResponse httpResponse) throws IOException {
        if (m1161a((HttpRequest) httpRequestWrapper, httpResponse)) {
            m1160a(httpResponse);
            httpResponse.mo699a((HttpEntity) null);
        }
        m1156b(httpRequestWrapper, httpResponse);
        m1153c(httpRequestWrapper, httpResponse);
        m1155c((HttpRequest) httpRequestWrapper, httpResponse);
        m1158b((HttpRequest) httpRequestWrapper, httpResponse);
        m1157b(httpResponse);
        m1154c(httpResponse);
        m1152d(httpResponse);
        m1150f(httpResponse);
    }

    /* renamed from: b */
    public final void m1157b(HttpResponse httpResponse) {
        if (httpResponse.mo727e("Date") == null) {
            httpResponse.mo739a("Date", DateUtils.m1952a(new Date()));
        }
    }

    /* renamed from: c */
    public final void m1155c(HttpRequest httpRequest, HttpResponse httpResponse) throws IOException {
        if (httpRequest.mo727e("Range") == null && httpResponse.mo696f().mo679d() == 206) {
            m1160a(httpResponse);
            throw new ClientProtocolException("partial content was returned for a request that did not ask for it");
        }
    }

    /* renamed from: d */
    public final void m1152d(HttpResponse httpResponse) {
        HeaderElement[] c;
        Header[] a = httpResponse.mo740a("Content-Encoding");
        if (!(a == null || a.length == 0)) {
            ArrayList<Header> arrayList = new ArrayList();
            int length = a.length;
            int i = 0;
            boolean z = false;
            while (i < length) {
                Header header = a[i];
                StringBuilder sb = new StringBuilder();
                boolean z2 = z;
                boolean z3 = true;
                for (HeaderElement headerElement : header.mo668c()) {
                    if ("identity".equalsIgnoreCase(headerElement.getName())) {
                        z2 = true;
                    } else {
                        if (!z3) {
                            sb.append(",");
                        }
                        sb.append(headerElement.toString());
                        z3 = false;
                    }
                }
                String sb2 = sb.toString();
                if (!"".equals(sb2)) {
                    arrayList.add(new BasicHeader("Content-Encoding", sb2));
                }
                i++;
                z = z2;
            }
            if (z) {
                httpResponse.mo732c("Content-Encoding");
                for (Header header2 : arrayList) {
                    httpResponse.mo738a(header2);
                }
            }
        }
    }

    /* renamed from: e */
    public final void m1151e(HttpResponse httpResponse) {
        httpResponse.mo732c("TE");
        httpResponse.mo732c("Transfer-Encoding");
    }

    /* renamed from: f */
    public final void m1150f(HttpResponse httpResponse) {
        Header[] a;
        WarningValue[] a2;
        Date a3 = DateUtils.m1955a(httpResponse.mo727e("Date").getValue());
        if (!(a3 == null || (a = httpResponse.mo740a("Warning")) == null || a.length == 0)) {
            ArrayList<Header> arrayList = new ArrayList();
            int length = a.length;
            int i = 0;
            boolean z = false;
            while (i < length) {
                boolean z2 = z;
                for (WarningValue warningValue : WarningValue.m1135a(a[i])) {
                    Date j = warningValue.m1122j();
                    if (j == null || j.equals(a3)) {
                        arrayList.add(new BasicHeader("Warning", warningValue.toString()));
                    } else {
                        z2 = true;
                    }
                }
                i++;
                z = z2;
            }
            if (z) {
                httpResponse.mo732c("Warning");
                for (Header header : arrayList) {
                    httpResponse.mo738a(header);
                }
            }
        }
    }

    /* renamed from: b */
    public final void m1158b(HttpRequest httpRequest, HttpResponse httpResponse) {
        if (httpRequest.mo702h().getMethod().equalsIgnoreCase("OPTIONS") && httpResponse.mo696f().mo679d() == 200 && httpResponse.mo727e("Content-Length") == null) {
            httpResponse.mo739a("Content-Length", "0");
        }
    }

    /* renamed from: c */
    public final void m1154c(HttpResponse httpResponse) {
        String[] strArr = {"Allow", "Content-Encoding", "Content-Language", "Content-Length", "Content-MD5", "Content-Range", "Content-Type", "Last-Modified"};
        if (httpResponse.mo696f().mo679d() == 304) {
            for (String str : strArr) {
                httpResponse.mo732c(str);
            }
        }
    }

    /* renamed from: b */
    public final void m1156b(HttpRequestWrapper httpRequestWrapper, HttpResponse httpResponse) throws IOException {
        if (httpResponse.mo696f().mo679d() == 100) {
            HttpRequest k = httpRequestWrapper.m1997k();
            if (!(k instanceof HttpEntityEnclosingRequest) || !((HttpEntityEnclosingRequest) k).mo703i()) {
                m1160a(httpResponse);
                throw new ClientProtocolException("The incoming request did not contain a 100-continue header, but the response was a Status 100, continue.");
            }
        }
    }

    /* renamed from: c */
    public final void m1153c(HttpRequestWrapper httpRequestWrapper, HttpResponse httpResponse) {
        if (httpRequestWrapper.m1997k().mo697c().m2107a(HttpVersion.f42566f) < 0) {
            m1151e(httpResponse);
        }
    }

    /* renamed from: a */
    public final void m1160a(HttpResponse httpResponse) throws IOException {
        HttpEntity a = httpResponse.mo701a();
        if (a != null) {
            IOUtils.m1193a(a);
        }
    }

    /* renamed from: a */
    public final boolean m1161a(HttpRequest httpRequest, HttpResponse httpResponse) {
        return "HEAD".equals(httpRequest.mo702h().getMethod()) || httpResponse.mo696f().mo679d() == 204 || httpResponse.mo696f().mo679d() == 205 || httpResponse.mo696f().mo679d() == 304;
    }
}
