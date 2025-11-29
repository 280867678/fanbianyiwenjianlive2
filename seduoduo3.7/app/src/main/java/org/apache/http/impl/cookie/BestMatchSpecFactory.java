package org.apache.http.impl.cookie;

import java.util.Collection;
import org.apache.http.cookie.CookieSpec;
import org.apache.http.cookie.CookieSpecFactory;
import org.apache.http.cookie.CookieSpecProvider;
import org.apache.http.params.HttpParams;
import org.apache.http.protocol.HttpContext;

@Deprecated
/* loaded from: classes3.dex */
public class BestMatchSpecFactory implements CookieSpecFactory, CookieSpecProvider {

    /* renamed from: a */
    public final CookieSpec f43833a;

    public BestMatchSpecFactory(String[] strArr, boolean z) {
        this.f43833a = new BestMatchSpec(strArr, z);
    }

    @Override // org.apache.http.cookie.CookieSpecFactory
    /* renamed from: a */
    public CookieSpec mo854a(HttpParams httpParams) {
        if (httpParams == null) {
            return new BestMatchSpec();
        }
        String[] strArr = null;
        Collection collection = (Collection) httpParams.getParameter("http.protocol.cookie-datepatterns");
        if (collection != null) {
            strArr = (String[]) collection.toArray(new String[collection.size()]);
        }
        return new BestMatchSpec(strArr, httpParams.mo612b("http.protocol.single-cookie-header", false));
    }

    public BestMatchSpecFactory() {
        this(null, false);
    }

    @Override // org.apache.http.cookie.CookieSpecProvider
    /* renamed from: a */
    public CookieSpec mo841a(HttpContext httpContext) {
        return this.f43833a;
    }
}
