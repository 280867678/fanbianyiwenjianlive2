package org.apache.http.cookie;

import java.util.List;
import org.apache.http.Header;
import org.apache.http.annotation.Obsolete;

/* loaded from: classes3.dex */
public interface CookieSpec {
    /* renamed from: a */
    List<Header> mo847a(List<Cookie> list);

    /* renamed from: a */
    List<Cookie> mo846a(Header header, CookieOrigin cookieOrigin) throws MalformedCookieException;

    @Obsolete
    /* renamed from: a */
    Header mo850a();

    /* renamed from: a */
    void mo845a(Cookie cookie, CookieOrigin cookieOrigin) throws MalformedCookieException;

    /* renamed from: b */
    boolean mo843b(Cookie cookie, CookieOrigin cookieOrigin);

    @Obsolete
    int getVersion();
}
