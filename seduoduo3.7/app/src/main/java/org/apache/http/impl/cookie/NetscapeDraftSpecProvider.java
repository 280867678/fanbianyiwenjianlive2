package org.apache.http.impl.cookie;

import org.apache.http.annotation.Obsolete;
import org.apache.http.cookie.CookieSpec;
import org.apache.http.cookie.CookieSpecProvider;
import org.apache.http.protocol.HttpContext;

@Obsolete
/* loaded from: classes3.dex */
public class NetscapeDraftSpecProvider implements CookieSpecProvider {

    /* renamed from: a */
    public final String[] f43866a;

    /* renamed from: b */
    public volatile CookieSpec f43867b;

    public NetscapeDraftSpecProvider(String[] strArr) {
        this.f43866a = strArr;
    }

    @Override // org.apache.http.cookie.CookieSpecProvider
    /* renamed from: a */
    public CookieSpec mo841a(HttpContext httpContext) {
        if (this.f43867b == null) {
            synchronized (this) {
                if (this.f43867b == null) {
                    this.f43867b = new NetscapeDraftSpec(this.f43866a);
                }
            }
        }
        return this.f43867b;
    }

    public NetscapeDraftSpecProvider() {
        this(null);
    }
}
