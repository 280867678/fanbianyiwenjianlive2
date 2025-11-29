package org.apache.http.impl.cookie;

import org.apache.http.conn.util.PublicSuffixMatcher;
import org.apache.http.cookie.CommonCookieAttributeHandler;
import org.apache.http.cookie.Cookie;
import org.apache.http.cookie.CookieOrigin;
import org.apache.http.cookie.CookieSpec;
import org.apache.http.cookie.CookieSpecProvider;
import org.apache.http.cookie.MalformedCookieException;
import org.apache.http.protocol.HttpContext;

/* loaded from: classes3.dex */
public class DefaultCookieSpecProvider implements CookieSpecProvider {

    /* renamed from: a */
    public final CompatibilityLevel f43844a;

    /* renamed from: b */
    public final PublicSuffixMatcher f43845b;

    /* renamed from: c */
    public final String[] f43846c;

    /* renamed from: d */
    public final boolean f43847d;

    /* renamed from: e */
    public volatile CookieSpec f43848e;

    /* loaded from: classes3.dex */
    public enum CompatibilityLevel {
        DEFAULT,
        IE_MEDIUM_SECURITY
    }

    public DefaultCookieSpecProvider(CompatibilityLevel compatibilityLevel, PublicSuffixMatcher publicSuffixMatcher, String[] strArr, boolean z) {
        this.f43844a = compatibilityLevel == null ? CompatibilityLevel.DEFAULT : compatibilityLevel;
        this.f43845b = publicSuffixMatcher;
        this.f43846c = strArr;
        this.f43847d = z;
    }

    @Override // org.apache.http.cookie.CookieSpecProvider
    /* renamed from: a */
    public CookieSpec mo841a(HttpContext httpContext) {
        if (this.f43848e == null) {
            synchronized (this) {
                if (this.f43848e == null) {
                    RFC2965Spec rFC2965Spec = new RFC2965Spec(this.f43847d, new RFC2965VersionAttributeHandler(), new BasicPathHandler(), PublicSuffixDomainFilter.m867a(new RFC2965DomainAttributeHandler(), this.f43845b), new RFC2965PortAttributeHandler(), new BasicMaxAgeHandler(), new BasicSecureHandler(), new BasicCommentHandler(), new RFC2965CommentUrlAttributeHandler(), new RFC2965DiscardAttributeHandler());
                    RFC2109Spec rFC2109Spec = new RFC2109Spec(this.f43847d, new RFC2109VersionHandler(), new BasicPathHandler(), PublicSuffixDomainFilter.m867a(new RFC2109DomainHandler(), this.f43845b), new BasicMaxAgeHandler(), new BasicSecureHandler(), new BasicCommentHandler());
                    CommonCookieAttributeHandler[] commonCookieAttributeHandlerArr = new CommonCookieAttributeHandler[5];
                    commonCookieAttributeHandlerArr[0] = PublicSuffixDomainFilter.m867a(new BasicDomainHandler(), this.f43845b);
                    commonCookieAttributeHandlerArr[1] = this.f43844a == CompatibilityLevel.IE_MEDIUM_SECURITY ? new BasicPathHandler() { // from class: org.apache.http.impl.cookie.DefaultCookieSpecProvider.1
                        @Override // org.apache.http.impl.cookie.BasicPathHandler, org.apache.http.cookie.CookieAttributeHandler
                        /* renamed from: a */
                        public void mo840a(Cookie cookie, CookieOrigin cookieOrigin) throws MalformedCookieException {
                        }
                    } : new BasicPathHandler();
                    commonCookieAttributeHandlerArr[2] = new BasicSecureHandler();
                    commonCookieAttributeHandlerArr[3] = new BasicCommentHandler();
                    commonCookieAttributeHandlerArr[4] = new BasicExpiresHandler(this.f43846c != null ? (String[]) this.f43846c.clone() : new String[]{"EEE, dd-MMM-yy HH:mm:ss z"});
                    this.f43848e = new DefaultCookieSpec(rFC2965Spec, rFC2109Spec, new NetscapeDraftSpec(commonCookieAttributeHandlerArr));
                }
            }
        }
        return this.f43848e;
    }

    public DefaultCookieSpecProvider(PublicSuffixMatcher publicSuffixMatcher) {
        this(CompatibilityLevel.DEFAULT, publicSuffixMatcher, null, false);
    }

    public DefaultCookieSpecProvider() {
        this(CompatibilityLevel.DEFAULT, null, null, false);
    }
}
