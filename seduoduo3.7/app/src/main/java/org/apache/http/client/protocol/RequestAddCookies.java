package org.apache.http.client.protocol;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.http.Header;
import org.apache.http.HttpException;
import org.apache.http.HttpHost;
import org.apache.http.HttpRequest;
import org.apache.http.HttpRequestInterceptor;
import org.apache.http.client.CookieStore;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.config.Lookup;
import org.apache.http.conn.routing.RouteInfo;
import org.apache.http.cookie.Cookie;
import org.apache.http.cookie.CookieOrigin;
import org.apache.http.cookie.CookieSpec;
import org.apache.http.cookie.CookieSpecProvider;
import org.apache.http.protocol.HttpContext;
import org.apache.http.util.Args;
import org.apache.http.util.TextUtils;

/* loaded from: classes3.dex */
public class RequestAddCookies implements HttpRequestInterceptor {

    /* renamed from: a */
    public final Log f42734a = LogFactory.m2191c(RequestAddCookies.class);

    @Override // org.apache.http.HttpRequestInterceptor
    public void process(HttpRequest httpRequest, HttpContext httpContext) throws HttpException, IOException {
        URI uri;
        Header a;
        Args.m475a(httpRequest, "HTTP request");
        Args.m475a(httpContext, "HTTP context");
        if (!httpRequest.mo702h().getMethod().equalsIgnoreCase("CONNECT")) {
            HttpClientContext a2 = HttpClientContext.m1981a(httpContext);
            CookieStore k = a2.m1973k();
            if (k == null) {
                this.f42734a.mo2143a("Cookie store not specified in HTTP context");
                return;
            }
            Lookup<CookieSpecProvider> j = a2.m1974j();
            if (j == null) {
                this.f42734a.mo2143a("CookieSpec registry not specified in HTTP context");
                return;
            }
            HttpHost c = a2.m518c();
            if (c == null) {
                this.f42734a.mo2143a("Target host not set in the context");
                return;
            }
            RouteInfo m = a2.m1971m();
            if (m == null) {
                this.f42734a.mo2143a("Connection route not set in the context");
                return;
            }
            String e = a2.m1968p().m2055e();
            if (e == null) {
                e = "default";
            }
            if (this.f42734a.mo2133c()) {
                this.f42734a.mo2143a("CookieSpec selected: " + e);
            }
            String str = null;
            if (httpRequest instanceof HttpUriRequest) {
                uri = ((HttpUriRequest) httpRequest).mo1433j();
            } else {
                try {
                    uri = new URI(httpRequest.mo702h().getUri());
                } catch (URISyntaxException unused) {
                    uri = null;
                }
            }
            if (uri != null) {
                str = uri.getPath();
            }
            String d = c.m2113d();
            int e2 = c.m2112e();
            if (e2 < 0) {
                e2 = m.mo1830e().m2112e();
            }
            boolean z = false;
            if (e2 < 0) {
                e2 = 0;
            }
            if (TextUtils.m425c(str)) {
                str = "/";
            }
            CookieOrigin cookieOrigin = new CookieOrigin(d, e2, str, m.mo1840A());
            CookieSpecProvider lookup = j.lookup(e);
            if (lookup != null) {
                CookieSpec a3 = lookup.mo841a(a2);
                List<Cookie> cookies = k.getCookies();
                ArrayList arrayList = new ArrayList();
                Date date = new Date();
                for (Cookie cookie : cookies) {
                    if (cookie.mo884a(date)) {
                        if (this.f42734a.mo2133c()) {
                            this.f42734a.mo2143a("Cookie " + cookie + " expired");
                        }
                        z = true;
                    } else if (a3.mo843b(cookie, cookieOrigin)) {
                        if (this.f42734a.mo2133c()) {
                            this.f42734a.mo2143a("Cookie " + cookie + " match " + cookieOrigin);
                        }
                        arrayList.add(cookie);
                    }
                }
                if (z) {
                    k.mo1506a(date);
                }
                if (!arrayList.isEmpty()) {
                    for (Header header : a3.mo847a(arrayList)) {
                        httpRequest.mo738a(header);
                    }
                }
                if (a3.getVersion() > 0 && (a = a3.mo850a()) != null) {
                    httpRequest.mo738a(a);
                }
                httpContext.mo488a("http.cookie-spec", a3);
                httpContext.mo488a("http.cookie-origin", cookieOrigin);
            } else if (this.f42734a.mo2133c()) {
                this.f42734a.mo2143a("Unsupported cookie policy: " + e);
            }
        }
    }
}
