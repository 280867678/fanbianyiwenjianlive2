package org.apache.http.client;

import java.util.Date;
import java.util.List;
import org.apache.http.cookie.Cookie;

/* loaded from: classes3.dex */
public interface CookieStore {
    /* renamed from: a */
    void mo1505a(Cookie cookie);

    /* renamed from: a */
    boolean mo1506a(Date date);

    List<Cookie> getCookies();
}
