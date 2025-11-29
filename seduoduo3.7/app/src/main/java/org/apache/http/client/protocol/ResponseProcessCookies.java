package org.apache.http.client.protocol;

import java.io.IOException;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.http.Header;
import org.apache.http.HeaderIterator;
import org.apache.http.HttpException;
import org.apache.http.HttpResponse;
import org.apache.http.HttpResponseInterceptor;
import org.apache.http.client.CookieStore;
import org.apache.http.cookie.Cookie;
import org.apache.http.cookie.CookieOrigin;
import org.apache.http.cookie.CookieSpec;
import org.apache.http.cookie.MalformedCookieException;
import org.apache.http.protocol.HttpContext;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class ResponseProcessCookies implements HttpResponseInterceptor {

    /* renamed from: a */
    public final Log f42744a = LogFactory.m2191c(ResponseProcessCookies.class);

    @Override // org.apache.http.HttpResponseInterceptor
    /* renamed from: a */
    public void mo490a(HttpResponse httpResponse, HttpContext httpContext) throws HttpException, IOException {
        Args.m475a(httpResponse, "HTTP request");
        Args.m475a(httpContext, "HTTP context");
        HttpClientContext a = HttpClientContext.m1981a(httpContext);
        CookieSpec i = a.m1975i();
        if (i == null) {
            this.f42744a.mo2143a("Cookie spec not specified in HTTP context");
            return;
        }
        CookieStore k = a.m1973k();
        if (k == null) {
            this.f42744a.mo2143a("Cookie store not specified in HTTP context");
            return;
        }
        CookieOrigin h = a.m1976h();
        if (h == null) {
            this.f42744a.mo2143a("Cookie origin not specified in HTTP context");
            return;
        }
        m1958a(httpResponse.mo735b("Set-Cookie"), i, h, k);
        if (i.getVersion() > 0) {
            m1958a(httpResponse.mo735b("Set-Cookie2"), i, h, k);
        }
    }

    /* renamed from: a */
    public final void m1958a(HeaderIterator headerIterator, CookieSpec cookieSpec, CookieOrigin cookieOrigin, CookieStore cookieStore) {
        while (headerIterator.hasNext()) {
            Header e = headerIterator.mo682e();
            try {
                for (Cookie cookie : cookieSpec.mo846a(e, cookieOrigin)) {
                    try {
                        cookieSpec.mo845a(cookie, cookieOrigin);
                        cookieStore.mo1505a(cookie);
                        if (this.f42744a.mo2133c()) {
                            Log log = this.f42744a;
                            log.mo2143a("Cookie accepted [" + m1957a(cookie) + "]");
                        }
                    } catch (MalformedCookieException e2) {
                        if (this.f42744a.mo2137b()) {
                            Log log2 = this.f42744a;
                            log2.mo2128d("Cookie rejected [" + m1957a(cookie) + "] " + e2.getMessage());
                        }
                    }
                }
            } catch (MalformedCookieException e3) {
                if (this.f42744a.mo2137b()) {
                    Log log3 = this.f42744a;
                    log3.mo2128d("Invalid cookie header: \"" + e + "\". " + e3.getMessage());
                }
            }
        }
    }

    /* renamed from: a */
    public static String m1957a(Cookie cookie) {
        StringBuilder sb = new StringBuilder();
        sb.append(cookie.getName());
        sb.append("=\"");
        String value = cookie.getValue();
        if (value != null) {
            if (value.length() > 100) {
                value = value.substring(0, 100) + "...";
            }
            sb.append(value);
        }
        sb.append("\"");
        sb.append(", version:");
        sb.append(Integer.toString(cookie.getVersion()));
        sb.append(", domain:");
        sb.append(cookie.mo888d());
        sb.append(", path:");
        sb.append(cookie.mo897F());
        sb.append(", expiry:");
        sb.append(cookie.mo887e());
        return sb.toString();
    }
}
