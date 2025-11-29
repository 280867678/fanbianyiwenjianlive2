package org.apache.http.impl.client;

import com.tencent.smtt.sdk.TbsListener;
import java.net.URI;
import java.net.URISyntaxException;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.http.Header;
import org.apache.http.HttpHost;
import org.apache.http.HttpRequest;
import org.apache.http.HttpResponse;
import org.apache.http.ProtocolException;
import org.apache.http.client.CircularRedirectException;
import org.apache.http.client.RedirectHandler;
import org.apache.http.client.utils.URIUtils;
import org.apache.http.params.HttpParams;
import org.apache.http.protocol.HttpContext;
import org.apache.http.util.Args;
import org.apache.http.util.Asserts;

@Deprecated
/* loaded from: classes3.dex */
public class DefaultRedirectHandler implements RedirectHandler {
    public static final String REDIRECT_LOCATIONS = "http.protocol.redirect-locations";
    public final Log log = LogFactory.m2191c(getClass());

    @Override // org.apache.http.client.RedirectHandler
    public URI getLocationURI(HttpResponse httpResponse, HttpContext httpContext) throws ProtocolException {
        URI a;
        Args.m475a(httpResponse, "HTTP response");
        Header e = httpResponse.mo727e("location");
        if (e != null) {
            String value = e.getValue();
            if (this.log.mo2133c()) {
                Log log = this.log;
                log.mo2143a("Redirect requested to location '" + value + "'");
            }
            try {
                URI uri = new URI(value);
                HttpParams params = httpResponse.getParams();
                if (!uri.isAbsolute()) {
                    if (!params.mo619a("http.protocol.reject-relative-redirect")) {
                        HttpHost httpHost = (HttpHost) httpContext.getAttribute("http.target_host");
                        Asserts.m468a(httpHost, "Target host");
                        try {
                            uri = URIUtils.m1919a(URIUtils.m1918a(new URI(((HttpRequest) httpContext.getAttribute("http.request")).mo702h().getUri()), httpHost, URIUtils.f42769d), uri);
                        } catch (URISyntaxException e2) {
                            throw new ProtocolException(e2.getMessage(), e2);
                        }
                    } else {
                        throw new ProtocolException("Relative redirect location '" + uri + "' not allowed");
                    }
                }
                if (params.mo615b("http.protocol.allow-circular-redirects")) {
                    RedirectLocations redirectLocations = (RedirectLocations) httpContext.getAttribute(REDIRECT_LOCATIONS);
                    if (redirectLocations == null) {
                        redirectLocations = new RedirectLocations();
                        httpContext.mo488a(REDIRECT_LOCATIONS, redirectLocations);
                    }
                    if (uri.getFragment() != null) {
                        try {
                            a = URIUtils.m1918a(uri, new HttpHost(uri.getHost(), uri.getPort(), uri.getScheme()), URIUtils.f42769d);
                        } catch (URISyntaxException e3) {
                            throw new ProtocolException(e3.getMessage(), e3);
                        }
                    } else {
                        a = uri;
                    }
                    if (!redirectLocations.m1436b(a)) {
                        redirectLocations.m1437a(a);
                    } else {
                        throw new CircularRedirectException("Circular redirect to '" + a + "'");
                    }
                }
                return uri;
            } catch (URISyntaxException e4) {
                throw new ProtocolException("Invalid redirect URI: " + value, e4);
            }
        } else {
            throw new ProtocolException("Received redirect response " + httpResponse.mo696f() + " but no location header");
        }
    }

    @Override // org.apache.http.client.RedirectHandler
    public boolean isRedirectRequested(HttpResponse httpResponse, HttpContext httpContext) {
        Args.m475a(httpResponse, "HTTP response");
        int d = httpResponse.mo696f().mo679d();
        if (d != 307) {
            switch (d) {
                case 301:
                case TbsListener.ErrorCode.ERROR_UNMATCH_TBSCORE_VER_THIRDPARTY /* 302 */:
                    break;
                case TbsListener.ErrorCode.ERROR_UNMATCH_TBSCORE_VER /* 303 */:
                    return true;
                default:
                    return false;
            }
        }
        String method = ((HttpRequest) httpContext.getAttribute("http.request")).mo702h().getMethod();
        return method.equalsIgnoreCase("GET") || method.equalsIgnoreCase("HEAD");
    }
}
