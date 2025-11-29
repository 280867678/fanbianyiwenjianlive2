package org.apache.http.impl.cookie;

import org.apache.http.conn.util.PublicSuffixMatcher;
import org.apache.http.cookie.Cookie;
import org.apache.http.cookie.CookieOrigin;
import org.apache.http.cookie.CookieSpec;
import org.apache.http.cookie.CookieSpecProvider;
import org.apache.http.cookie.MalformedCookieException;
import org.apache.http.protocol.HttpContext;

/* loaded from: classes3.dex */
public class RFC6265CookieSpecProvider implements CookieSpecProvider {

    /* renamed from: a */
    public final CompatibilityLevel f43891a;

    /* renamed from: b */
    public final PublicSuffixMatcher f43892b;

    /* renamed from: c */
    public volatile CookieSpec f43893c;

    /* renamed from: org.apache.http.impl.cookie.RFC6265CookieSpecProvider$2 */
    /* loaded from: classes3.dex */
    static /* synthetic */ class C53432 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f43894a = new int[CompatibilityLevel.values().length];

        static {
            try {
                f43894a[CompatibilityLevel.STRICT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f43894a[CompatibilityLevel.IE_MEDIUM_SECURITY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* loaded from: classes3.dex */
    public enum CompatibilityLevel {
        STRICT,
        RELAXED,
        IE_MEDIUM_SECURITY
    }

    public RFC6265CookieSpecProvider(CompatibilityLevel compatibilityLevel, PublicSuffixMatcher publicSuffixMatcher) {
        this.f43891a = compatibilityLevel == null ? CompatibilityLevel.RELAXED : compatibilityLevel;
        this.f43892b = publicSuffixMatcher;
    }

    @Override // org.apache.http.cookie.CookieSpecProvider
    /* renamed from: a */
    public CookieSpec mo841a(HttpContext httpContext) {
        if (this.f43893c == null) {
            synchronized (this) {
                if (this.f43893c == null) {
                    int i = C53432.f43894a[this.f43891a.ordinal()];
                    if (i == 1) {
                        this.f43893c = new RFC6265StrictSpec(new BasicPathHandler(), PublicSuffixDomainFilter.m867a(new BasicDomainHandler(), this.f43892b), new BasicMaxAgeHandler(), new BasicSecureHandler(), new BasicExpiresHandler(RFC6265StrictSpec.f43899g));
                    } else if (i != 2) {
                        this.f43893c = new RFC6265LaxSpec(new BasicPathHandler(), PublicSuffixDomainFilter.m867a(new BasicDomainHandler(), this.f43892b), new LaxMaxAgeHandler(), new BasicSecureHandler(), new LaxExpiresHandler());
                    } else {
                        this.f43893c = new RFC6265LaxSpec(new BasicPathHandler() { // from class: org.apache.http.impl.cookie.RFC6265CookieSpecProvider.1
                            @Override // org.apache.http.impl.cookie.BasicPathHandler, org.apache.http.cookie.CookieAttributeHandler
                            /* renamed from: a */
                            public void mo840a(Cookie cookie, CookieOrigin cookieOrigin) throws MalformedCookieException {
                            }
                        }, PublicSuffixDomainFilter.m867a(new BasicDomainHandler(), this.f43892b), new BasicMaxAgeHandler(), new BasicSecureHandler(), new BasicExpiresHandler(RFC6265StrictSpec.f43899g));
                    }
                }
            }
        }
        return this.f43893c;
    }

    public RFC6265CookieSpecProvider() {
        this(CompatibilityLevel.RELAXED, null);
    }
}
