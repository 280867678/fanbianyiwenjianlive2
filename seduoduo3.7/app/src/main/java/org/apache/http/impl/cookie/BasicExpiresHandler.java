package org.apache.http.impl.cookie;

import java.util.Date;
import org.apache.http.client.utils.DateUtils;
import org.apache.http.cookie.CommonCookieAttributeHandler;
import org.apache.http.cookie.MalformedCookieException;
import org.apache.http.cookie.SetCookie;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class BasicExpiresHandler extends AbstractCookieAttributeHandler implements CommonCookieAttributeHandler {

    /* renamed from: a */
    public final String[] f43832a;

    public BasicExpiresHandler(String[] strArr) {
        Args.m475a(strArr, "Array of date patterns");
        this.f43832a = strArr;
    }

    @Override // org.apache.http.cookie.CommonCookieAttributeHandler
    /* renamed from: a */
    public String mo853a() {
        return "expires";
    }

    @Override // org.apache.http.cookie.CookieAttributeHandler
    /* renamed from: a */
    public void mo852a(SetCookie setCookie, String str) throws MalformedCookieException {
        Args.m475a(setCookie, "Cookie");
        if (str != null) {
            Date a = DateUtils.m1954a(str, this.f43832a);
            if (a != null) {
                setCookie.mo891b(a);
                return;
            }
            throw new MalformedCookieException("Invalid 'expires' attribute: " + str);
        }
        throw new MalformedCookieException("Missing value for 'expires' attribute");
    }
}
