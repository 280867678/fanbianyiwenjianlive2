package org.apache.http.impl.cookie;

import org.apache.http.cookie.CookieSpec;
import org.apache.http.cookie.CookieSpecProvider;
import org.apache.http.protocol.HttpContext;

/* loaded from: classes3.dex */
public class IgnoreSpecProvider implements CookieSpecProvider {

    /* renamed from: a */
    public volatile CookieSpec f43852a;

    @Override // org.apache.http.cookie.CookieSpecProvider
    /* renamed from: a */
    public CookieSpec mo841a(HttpContext httpContext) {
        if (this.f43852a == null) {
            synchronized (this) {
                if (this.f43852a == null) {
                    this.f43852a = new IgnoreSpec();
                }
            }
        }
        return this.f43852a;
    }
}
