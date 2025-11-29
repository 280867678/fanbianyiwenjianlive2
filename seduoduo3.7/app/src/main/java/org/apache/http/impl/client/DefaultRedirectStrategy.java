package org.apache.http.impl.client;

import com.tencent.smtt.sdk.TbsListener;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Arrays;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.http.Header;
import org.apache.http.HttpHost;
import org.apache.http.HttpRequest;
import org.apache.http.HttpResponse;
import org.apache.http.ProtocolException;
import org.apache.http.client.CircularRedirectException;
import org.apache.http.client.RedirectStrategy;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpHead;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.client.methods.RequestBuilder;
import org.apache.http.client.protocol.HttpClientContext;
import org.apache.http.client.utils.URIUtils;
import org.apache.http.protocol.HttpContext;
import org.apache.http.util.Args;
import org.apache.http.util.Asserts;

/* loaded from: classes3.dex */
public class DefaultRedirectStrategy implements RedirectStrategy {

    /* renamed from: a */
    public static final DefaultRedirectStrategy f43252a = new DefaultRedirectStrategy();

    /* renamed from: b */
    public final Log f43253b;

    /* renamed from: c */
    public final String[] f43254c;

    public DefaultRedirectStrategy() {
        this(new String[]{"GET", "HEAD"});
    }

    /* renamed from: a */
    public URI m1494a(String str) throws ProtocolException {
        try {
            return new URI(str);
        } catch (URISyntaxException e) {
            throw new ProtocolException("Invalid redirect URI: " + str, e);
        }
    }

    @Override // org.apache.http.client.RedirectStrategy
    /* renamed from: b */
    public boolean mo1489b(HttpRequest httpRequest, HttpResponse httpResponse, HttpContext httpContext) throws ProtocolException {
        Args.m475a(httpRequest, "HTTP request");
        Args.m475a(httpResponse, "HTTP response");
        int d = httpResponse.mo696f().mo679d();
        String method = httpRequest.mo702h().getMethod();
        Header e = httpResponse.mo727e("location");
        if (d != 307) {
            switch (d) {
                case 301:
                    break;
                case TbsListener.ErrorCode.ERROR_UNMATCH_TBSCORE_VER_THIRDPARTY /* 302 */:
                    return m1493b(method) && e != null;
                case TbsListener.ErrorCode.ERROR_UNMATCH_TBSCORE_VER /* 303 */:
                    return true;
                default:
                    return false;
            }
        }
        return m1493b(method);
    }

    /* renamed from: c */
    public URI m1492c(HttpRequest httpRequest, HttpResponse httpResponse, HttpContext httpContext) throws ProtocolException {
        Args.m475a(httpRequest, "HTTP request");
        Args.m475a(httpResponse, "HTTP response");
        Args.m475a(httpContext, "HTTP context");
        HttpClientContext a = HttpClientContext.m1981a(httpContext);
        Header e = httpResponse.mo727e("location");
        if (e != null) {
            String value = e.getValue();
            if (this.f43253b.mo2133c()) {
                Log log = this.f43253b;
                log.mo2143a("Redirect requested to location '" + value + "'");
            }
            RequestConfig p = a.m1968p();
            URI a2 = m1494a(value);
            try {
                if (p.m2043q()) {
                    a2 = URIUtils.m1916b(a2);
                }
                if (!a2.isAbsolute()) {
                    if (p.m2041s()) {
                        HttpHost c = a.m518c();
                        Asserts.m468a(c, "Target host");
                        a2 = URIUtils.m1919a(URIUtils.m1918a(new URI(httpRequest.mo702h().getUri()), c, p.m2043q() ? URIUtils.f42768c : URIUtils.f42766a), a2);
                    } else {
                        throw new ProtocolException("Relative redirect location '" + a2 + "' not allowed");
                    }
                }
                RedirectLocations redirectLocations = (RedirectLocations) a.getAttribute(DefaultRedirectHandler.REDIRECT_LOCATIONS);
                if (redirectLocations == null) {
                    redirectLocations = new RedirectLocations();
                    httpContext.mo488a(DefaultRedirectHandler.REDIRECT_LOCATIONS, redirectLocations);
                }
                if (p.m2047m() || !redirectLocations.m1436b(a2)) {
                    redirectLocations.m1437a(a2);
                    return a2;
                }
                throw new CircularRedirectException("Circular redirect to '" + a2 + "'");
            } catch (URISyntaxException e2) {
                throw new ProtocolException(e2.getMessage(), e2);
            }
        } else {
            throw new ProtocolException("Received redirect response " + httpResponse.mo696f() + " but no location header");
        }
    }

    public DefaultRedirectStrategy(String[] strArr) {
        this.f43253b = LogFactory.m2191c(getClass());
        String[] strArr2 = (String[]) strArr.clone();
        Arrays.sort(strArr2);
        this.f43254c = strArr2;
    }

    @Override // org.apache.http.client.RedirectStrategy
    /* renamed from: a */
    public HttpUriRequest mo1490a(HttpRequest httpRequest, HttpResponse httpResponse, HttpContext httpContext) throws ProtocolException {
        URI c = m1492c(httpRequest, httpResponse, httpContext);
        String method = httpRequest.mo702h().getMethod();
        if (method.equalsIgnoreCase("HEAD")) {
            return new HttpHead(c);
        }
        if (method.equalsIgnoreCase("GET")) {
            return new HttpGet(c);
        }
        return httpResponse.mo696f().mo679d() == 307 ? RequestBuilder.m1993a(httpRequest).m1994a(c).m1995a() : new HttpGet(c);
    }

    /* renamed from: b */
    public boolean m1493b(String str) {
        return Arrays.binarySearch(this.f43254c, str) >= 0;
    }
}
