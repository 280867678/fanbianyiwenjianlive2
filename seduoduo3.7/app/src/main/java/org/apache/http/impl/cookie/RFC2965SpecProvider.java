package org.apache.http.impl.cookie;

import org.apache.http.annotation.Obsolete;
import org.apache.http.conn.util.PublicSuffixMatcher;
import org.apache.http.cookie.CookieSpec;
import org.apache.http.cookie.CookieSpecProvider;
import org.apache.http.protocol.HttpContext;

@Obsolete
/* loaded from: classes3.dex */
public class RFC2965SpecProvider implements CookieSpecProvider {

    /* renamed from: a */
    public final PublicSuffixMatcher f43882a;

    /* renamed from: b */
    public final boolean f43883b;

    /* renamed from: c */
    public volatile CookieSpec f43884c;

    public RFC2965SpecProvider(PublicSuffixMatcher publicSuffixMatcher, boolean z) {
        this.f43883b = z;
        this.f43882a = publicSuffixMatcher;
    }

    @Override // org.apache.http.cookie.CookieSpecProvider
    /* renamed from: a */
    public CookieSpec mo841a(HttpContext httpContext) {
        if (this.f43884c == null) {
            synchronized (this) {
                if (this.f43884c == null) {
                    this.f43884c = new RFC2965Spec(this.f43883b, new RFC2965VersionAttributeHandler(), new BasicPathHandler(), PublicSuffixDomainFilter.m867a(new RFC2965DomainAttributeHandler(), this.f43882a), new RFC2965PortAttributeHandler(), new BasicMaxAgeHandler(), new BasicSecureHandler(), new BasicCommentHandler(), new RFC2965CommentUrlAttributeHandler(), new RFC2965DiscardAttributeHandler());
                }
            }
        }
        return this.f43884c;
    }

    public RFC2965SpecProvider() {
        this(null, false);
    }
}
