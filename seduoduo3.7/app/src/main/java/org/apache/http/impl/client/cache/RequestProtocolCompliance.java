package org.apache.http.impl.client.cache;

import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.apache.http.Header;
import org.apache.http.HeaderElement;
import org.apache.http.HttpEntity;
import org.apache.http.HttpEntityEnclosingRequest;
import org.apache.http.HttpRequest;
import org.apache.http.HttpResponse;
import org.apache.http.HttpVersion;
import org.apache.http.ProtocolVersion;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.methods.HttpRequestWrapper;
import org.apache.http.entity.ContentType;
import org.apache.http.entity.HttpEntityWrapper;
import org.apache.http.message.BasicHeader;
import org.apache.http.message.BasicHttpResponse;
import org.apache.http.message.BasicStatusLine;

/* loaded from: classes3.dex */
public class RequestProtocolCompliance {

    /* renamed from: a */
    public static final List<String> f43571a = Arrays.asList("min-fresh", "max-stale", "max-age");

    /* renamed from: b */
    public final boolean f43572b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: org.apache.http.impl.client.cache.RequestProtocolCompliance$2 */
    /* loaded from: classes3.dex */
    public static /* synthetic */ class C53262 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f43573a = new int[RequestProtocolError.values().length];

        static {
            try {
                f43573a[RequestProtocolError.BODY_BUT_NO_LENGTH_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f43573a[RequestProtocolError.WEAK_ETAG_AND_RANGE_ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f43573a[RequestProtocolError.WEAK_ETAG_ON_PUTDELETE_METHOD_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f43573a[RequestProtocolError.NO_CACHE_DIRECTIVE_WITH_FIELD_NAME.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public RequestProtocolCompliance() {
        this.f43572b = false;
    }

    /* renamed from: a */
    public void m1185a(HttpRequestWrapper httpRequestWrapper) throws ClientProtocolException {
        if (m1176i(httpRequestWrapper)) {
            ((HttpEntityEnclosingRequest) httpRequestWrapper).mo704a((HttpEntity) null);
        }
        m1172m(httpRequestWrapper);
        m1173l(httpRequestWrapper);
        m1183b(httpRequestWrapper);
        m1174k(httpRequestWrapper);
        if (m1175j(httpRequestWrapper) || m1177h(httpRequestWrapper)) {
            httpRequestWrapper.m1998a(HttpVersion.f42566f);
        }
    }

    /* renamed from: b */
    public final void m1183b(HttpRequest httpRequest) {
        Header e;
        if ("OPTIONS".equals(httpRequest.mo702h().getMethod()) && (e = httpRequest.mo727e("Max-Forwards")) != null) {
            httpRequest.mo732c("Max-Forwards");
            httpRequest.mo734b("Max-Forwards", Integer.toString(Integer.parseInt(e.getValue()) - 1));
        }
    }

    /* renamed from: c */
    public final void m1182c(HttpRequest httpRequest) {
        HeaderElement[] c;
        Header[] a = httpRequest.mo740a("Expect");
        ArrayList arrayList = new ArrayList();
        int length = a.length;
        ArrayList<HeaderElement> arrayList2 = arrayList;
        int i = 0;
        boolean z = false;
        while (i < length) {
            Header header = a[i];
            boolean z2 = z;
            for (HeaderElement headerElement : header.mo668c()) {
                if (!"100-continue".equalsIgnoreCase(headerElement.getName())) {
                    arrayList2.add(headerElement);
                } else {
                    z2 = true;
                }
            }
            if (z2) {
                httpRequest.mo733b(header);
                for (HeaderElement headerElement2 : arrayList2) {
                    httpRequest.mo738a(new BasicHeader("Expect", headerElement2.getName()));
                }
                return;
            }
            arrayList2 = new ArrayList();
            i++;
            z = z2;
        }
    }

    /* renamed from: d */
    public final RequestProtocolError m1181d(HttpRequest httpRequest) {
        HeaderElement[] c;
        for (Header header : httpRequest.mo740a("Cache-Control")) {
            for (HeaderElement headerElement : header.mo668c()) {
                if ("no-cache".equalsIgnoreCase(headerElement.getName()) && headerElement.getValue() != null) {
                    return RequestProtocolError.NO_CACHE_DIRECTIVE_WITH_FIELD_NAME;
                }
            }
        }
        return null;
    }

    /* renamed from: e */
    public final RequestProtocolError m1180e(HttpRequest httpRequest) {
        Header e;
        if ("GET".equals(httpRequest.mo702h().getMethod()) && httpRequest.mo727e("Range") != null && (e = httpRequest.mo727e("If-Range")) != null && e.getValue().startsWith("W/")) {
            return RequestProtocolError.WEAK_ETAG_AND_RANGE_ERROR;
        }
        return null;
    }

    /* renamed from: f */
    public final RequestProtocolError m1179f(HttpRequest httpRequest) {
        String method = httpRequest.mo702h().getMethod();
        if (!"PUT".equals(method) && !"DELETE".equals(method)) {
            return null;
        }
        Header e = httpRequest.mo727e("If-Match");
        if (e == null) {
            Header e2 = httpRequest.mo727e("If-None-Match");
            if (e2 != null && e2.getValue().startsWith("W/")) {
                return RequestProtocolError.WEAK_ETAG_ON_PUTDELETE_METHOD_ERROR;
            }
        } else if (e.getValue().startsWith("W/")) {
            return RequestProtocolError.WEAK_ETAG_ON_PUTDELETE_METHOD_ERROR;
        }
        return null;
    }

    /* renamed from: g */
    public List<RequestProtocolError> m1178g(HttpRequest httpRequest) {
        RequestProtocolError f;
        ArrayList arrayList = new ArrayList();
        RequestProtocolError e = m1180e(httpRequest);
        if (e != null) {
            arrayList.add(e);
        }
        if (!this.f43572b && (f = m1179f(httpRequest)) != null) {
            arrayList.add(f);
        }
        RequestProtocolError d = m1181d(httpRequest);
        if (d != null) {
            arrayList.add(d);
        }
        return arrayList;
    }

    /* renamed from: h */
    public boolean m1177h(HttpRequest httpRequest) {
        ProtocolVersion c = httpRequest.mo697c();
        return c.m2105c() == HttpVersion.f42566f.m2105c() && c.m2103d() > HttpVersion.f42566f.m2103d();
    }

    /* renamed from: i */
    public final boolean m1176i(HttpRequest httpRequest) {
        return "TRACE".equals(httpRequest.mo702h().getMethod()) && (httpRequest instanceof HttpEntityEnclosingRequest);
    }

    /* renamed from: j */
    public boolean m1175j(HttpRequest httpRequest) {
        return httpRequest.mo697c().m2107a(HttpVersion.f42566f) < 0;
    }

    /* renamed from: k */
    public final void m1174k(HttpRequest httpRequest) {
        HeaderElement[] c;
        ArrayList arrayList = new ArrayList();
        Header[] a = httpRequest.mo740a("Cache-Control");
        int length = a.length;
        int i = 0;
        boolean z = false;
        while (i < length) {
            boolean z2 = z;
            for (HeaderElement headerElement : a[i].mo668c()) {
                if (!f43571a.contains(headerElement.getName())) {
                    arrayList.add(headerElement);
                }
                if ("no-cache".equals(headerElement.getName())) {
                    z2 = true;
                }
            }
            i++;
            z = z2;
        }
        if (z) {
            httpRequest.mo732c("Cache-Control");
            httpRequest.mo734b("Cache-Control", m1188a(arrayList));
        }
    }

    /* renamed from: l */
    public final void m1173l(HttpRequest httpRequest) {
        if ("OPTIONS".equals(httpRequest.mo702h().getMethod()) && (httpRequest instanceof HttpEntityEnclosingRequest)) {
            m1187a((HttpEntityEnclosingRequest) httpRequest);
        }
    }

    /* renamed from: m */
    public final void m1172m(HttpRequest httpRequest) {
        if (httpRequest instanceof HttpEntityEnclosingRequest) {
            HttpEntityEnclosingRequest httpEntityEnclosingRequest = (HttpEntityEnclosingRequest) httpRequest;
            if (!httpEntityEnclosingRequest.mo703i() || httpEntityEnclosingRequest.mo705a() == null) {
                m1182c(httpRequest);
            } else {
                m1186a(httpRequest);
            }
        } else {
            m1182c(httpRequest);
        }
    }

    public RequestProtocolCompliance(boolean z) {
        this.f43572b = z;
    }

    /* renamed from: a */
    public final String m1188a(List<HeaderElement> list) {
        StringBuilder sb = new StringBuilder("");
        boolean z = true;
        for (HeaderElement headerElement : list) {
            if (!z) {
                sb.append(",");
            } else {
                z = false;
            }
            sb.append(headerElement.toString());
        }
        return sb.toString();
    }

    /* renamed from: a */
    public final void m1187a(HttpEntityEnclosingRequest httpEntityEnclosingRequest) {
        HttpEntity a = httpEntityEnclosingRequest.mo705a();
        if (a != null && a.getContentType() == null) {
            httpEntityEnclosingRequest.mo704a(new HttpEntityWrapper(a) { // from class: org.apache.http.impl.client.cache.RequestProtocolCompliance.1
                @Override // org.apache.http.entity.HttpEntityWrapper, org.apache.http.HttpEntity
                public Header getContentType() {
                    return new BasicHeader("Content-Type", ContentType.f42944d.m1731c());
                }
            });
        }
    }

    /* renamed from: a */
    public final void m1186a(HttpRequest httpRequest) {
        Header[] a = httpRequest.mo740a("Expect");
        int length = a.length;
        int i = 0;
        boolean z = false;
        while (i < length) {
            boolean z2 = z;
            for (HeaderElement headerElement : a[i].mo668c()) {
                if ("100-continue".equalsIgnoreCase(headerElement.getName())) {
                    z2 = true;
                }
            }
            i++;
            z = z2;
        }
        if (!z) {
            httpRequest.mo739a("Expect", "100-continue");
        }
    }

    /* renamed from: a */
    public HttpResponse m1184a(RequestProtocolError requestProtocolError) {
        int i = C53262.f43573a[requestProtocolError.ordinal()];
        if (i == 1) {
            return new BasicHttpResponse(new BasicStatusLine(HttpVersion.f42566f, TbsListener.ErrorCode.INFO_CAN_NOT_USE_X5_FINAL_REASON, ""));
        }
        if (i == 2) {
            return new BasicHttpResponse(new BasicStatusLine(HttpVersion.f42566f, TbsListener.ErrorCode.INFO_CODE_BASE, "Weak eTag not compatible with byte range"));
        }
        if (i == 3) {
            return new BasicHttpResponse(new BasicStatusLine(HttpVersion.f42566f, TbsListener.ErrorCode.INFO_CODE_BASE, "Weak eTag not compatible with PUT or DELETE requests"));
        }
        if (i == 4) {
            return new BasicHttpResponse(new BasicStatusLine(HttpVersion.f42566f, TbsListener.ErrorCode.INFO_CODE_BASE, "No-Cache directive MUST NOT include a field name"));
        }
        throw new IllegalStateException("The request was compliant, therefore no error can be generated for it.");
    }
}
