package org.apache.http.impl.cookie;

import org.apache.http.annotation.Obsolete;
import org.apache.http.conn.util.PublicSuffixMatcher;
import org.apache.http.cookie.CookieSpec;
import org.apache.http.cookie.CookieSpecProvider;
import org.apache.http.protocol.HttpContext;

@Obsolete
/* loaded from: classes3.dex */
public class RFC2109SpecProvider implements CookieSpecProvider {

    /* renamed from: a */
    public final PublicSuffixMatcher f43878a;

    /* renamed from: b */
    public final boolean f43879b;

    /* renamed from: c */
    public volatile CookieSpec f43880c;

    public RFC2109SpecProvider(PublicSuffixMatcher publicSuffixMatcher, boolean z) {
        this.f43879b = z;
        this.f43878a = publicSuffixMatcher;
    }

    @Override // org.apache.http.cookie.CookieSpecProvider
    /* renamed from: a */
    public CookieSpec mo841a(HttpContext httpContext) {
        if (this.f43880c == null) {
            synchronized (this) {
                if (this.f43880c == null) {
                    this.f43880c = new RFC2109Spec(this.f43879b, new RFC2109VersionHandler(), new BasicPathHandler(), PublicSuffixDomainFilter.m867a(new RFC2109DomainHandler(), this.f43878a), new BasicMaxAgeHandler(), new BasicSecureHandler(), new BasicCommentHandler());
                }
            }
        }
        return this.f43880c;
    }

    public RFC2109SpecProvider() {
        this(null, false);
    }
}
