package org.apache.http.impl.cookie;

import java.util.Collection;
import org.apache.http.cookie.CookieSpec;
import org.apache.http.cookie.CookieSpecFactory;
import org.apache.http.cookie.CookieSpecProvider;
import org.apache.http.params.HttpParams;
import org.apache.http.protocol.HttpContext;

@Deprecated
/* loaded from: classes3.dex */
public class RFC2109SpecFactory implements CookieSpecFactory, CookieSpecProvider {

    /* renamed from: a */
    public final CookieSpec f43877a;

    public RFC2109SpecFactory(String[] strArr, boolean z) {
        this.f43877a = new RFC2109Spec(strArr, z);
    }

    @Override // org.apache.http.cookie.CookieSpecFactory
    /* renamed from: a */
    public CookieSpec mo854a(HttpParams httpParams) {
        if (httpParams == null) {
            return new RFC2109Spec();
        }
        String[] strArr = null;
        Collection collection = (Collection) httpParams.getParameter("http.protocol.cookie-datepatterns");
        if (collection != null) {
            strArr = (String[]) collection.toArray(new String[collection.size()]);
        }
        return new RFC2109Spec(strArr, httpParams.mo612b("http.protocol.single-cookie-header", false));
    }

    public RFC2109SpecFactory() {
        this(null, false);
    }

    @Override // org.apache.http.cookie.CookieSpecProvider
    /* renamed from: a */
    public CookieSpec mo841a(HttpContext httpContext) {
        return this.f43877a;
    }
}
