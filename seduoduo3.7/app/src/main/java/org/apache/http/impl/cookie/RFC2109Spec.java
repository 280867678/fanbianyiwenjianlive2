package org.apache.http.impl.cookie;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.apache.http.Header;
import org.apache.http.annotation.Obsolete;
import org.apache.http.cookie.ClientCookie;
import org.apache.http.cookie.CommonCookieAttributeHandler;
import org.apache.http.cookie.Cookie;
import org.apache.http.cookie.CookieOrigin;
import org.apache.http.cookie.CookiePathComparator;
import org.apache.http.cookie.CookieRestrictionViolationException;
import org.apache.http.cookie.MalformedCookieException;
import org.apache.http.message.BufferedHeader;
import org.apache.http.util.Args;
import org.apache.http.util.CharArrayBuffer;

@Obsolete
/* loaded from: classes3.dex */
public class RFC2109Spec extends CookieSpecBase {

    /* renamed from: b */
    public static final String[] f43875b = {"EEE, dd MMM yyyy HH:mm:ss zzz", "EEE, dd-MMM-yy HH:mm:ss zzz", "EEE MMM d HH:mm:ss yyyy"};

    /* renamed from: c */
    public final boolean f43876c;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public RFC2109Spec(java.lang.String[] r4, boolean r5) {
        /*
            r3 = this;
            r0 = 7
            org.apache.http.cookie.CommonCookieAttributeHandler[] r0 = new org.apache.http.cookie.CommonCookieAttributeHandler[r0]
            org.apache.http.impl.cookie.RFC2109VersionHandler r1 = new org.apache.http.impl.cookie.RFC2109VersionHandler
            r1.<init>()
            r2 = 0
            r0[r2] = r1
            org.apache.http.impl.cookie.RFC2109Spec$1 r1 = new org.apache.http.impl.cookie.RFC2109Spec$1
            r1.<init>()
            r2 = 1
            r0[r2] = r1
            org.apache.http.impl.cookie.RFC2109DomainHandler r1 = new org.apache.http.impl.cookie.RFC2109DomainHandler
            r1.<init>()
            r2 = 2
            r0[r2] = r1
            org.apache.http.impl.cookie.BasicMaxAgeHandler r1 = new org.apache.http.impl.cookie.BasicMaxAgeHandler
            r1.<init>()
            r2 = 3
            r0[r2] = r1
            org.apache.http.impl.cookie.BasicSecureHandler r1 = new org.apache.http.impl.cookie.BasicSecureHandler
            r1.<init>()
            r2 = 4
            r0[r2] = r1
            org.apache.http.impl.cookie.BasicCommentHandler r1 = new org.apache.http.impl.cookie.BasicCommentHandler
            r1.<init>()
            r2 = 5
            r0[r2] = r1
            org.apache.http.impl.cookie.BasicExpiresHandler r1 = new org.apache.http.impl.cookie.BasicExpiresHandler
            if (r4 == 0) goto L3e
            java.lang.Object r4 = r4.clone()
            java.lang.String[] r4 = (java.lang.String[]) r4
            goto L40
        L3e:
            java.lang.String[] r4 = org.apache.http.impl.cookie.RFC2109Spec.f43875b
        L40:
            r1.<init>(r4)
            r4 = 6
            r0[r4] = r1
            r3.<init>(r0)
            r3.f43876c = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.http.impl.cookie.RFC2109Spec.<init>(java.lang.String[], boolean):void");
    }

    @Override // org.apache.http.cookie.CookieSpec
    /* renamed from: a */
    public List<Cookie> mo846a(Header header, CookieOrigin cookieOrigin) throws MalformedCookieException {
        Args.m475a(header, "Header");
        Args.m475a(cookieOrigin, "Cookie origin");
        if (header.getName().equalsIgnoreCase("Set-Cookie")) {
            return mo857a(header.mo668c(), cookieOrigin);
        }
        throw new MalformedCookieException("Unrecognized cookie header '" + header.toString() + "'");
    }

    @Override // org.apache.http.cookie.CookieSpec
    /* renamed from: a */
    public Header mo850a() {
        return null;
    }

    /* renamed from: b */
    public final List<Header> m863b(List<Cookie> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (Cookie cookie : list) {
            int version = cookie.getVersion();
            CharArrayBuffer charArrayBuffer = new CharArrayBuffer(40);
            charArrayBuffer.m450a("Cookie: ");
            charArrayBuffer.m450a("$Version=");
            charArrayBuffer.m450a(Integer.toString(version));
            charArrayBuffer.m450a("; ");
            mo858a(charArrayBuffer, cookie, version);
            arrayList.add(new BufferedHeader(charArrayBuffer));
        }
        return arrayList;
    }

    /* renamed from: c */
    public final List<Header> m862c(List<Cookie> list) {
        int i = Integer.MAX_VALUE;
        for (Cookie cookie : list) {
            if (cookie.getVersion() < i) {
                i = cookie.getVersion();
            }
        }
        CharArrayBuffer charArrayBuffer = new CharArrayBuffer(list.size() * 40);
        charArrayBuffer.m450a("Cookie");
        charArrayBuffer.m450a(": ");
        charArrayBuffer.m450a("$Version=");
        charArrayBuffer.m450a(Integer.toString(i));
        for (Cookie cookie2 : list) {
            charArrayBuffer.m450a("; ");
            mo858a(charArrayBuffer, cookie2, i);
        }
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(new BufferedHeader(charArrayBuffer));
        return arrayList;
    }

    @Override // org.apache.http.cookie.CookieSpec
    public int getVersion() {
        return 1;
    }

    public String toString() {
        return "rfc2109";
    }

    public RFC2109Spec() {
        this((String[]) null, false);
    }

    public RFC2109Spec(boolean z, CommonCookieAttributeHandler... commonCookieAttributeHandlerArr) {
        super(commonCookieAttributeHandlerArr);
        this.f43876c = z;
    }

    @Override // org.apache.http.impl.cookie.CookieSpecBase, org.apache.http.cookie.CookieSpec
    /* renamed from: a */
    public void mo845a(Cookie cookie, CookieOrigin cookieOrigin) throws MalformedCookieException {
        Args.m475a(cookie, "Cookie");
        String name = cookie.getName();
        if (name.indexOf(32) != -1) {
            throw new CookieRestrictionViolationException("Cookie name may not contain blanks");
        } else if (!name.startsWith("$")) {
            super.mo845a(cookie, cookieOrigin);
        } else {
            throw new CookieRestrictionViolationException("Cookie name may not start with $");
        }
    }

    @Override // org.apache.http.cookie.CookieSpec
    /* renamed from: a */
    public List<Header> mo847a(List<Cookie> list) {
        Args.m474a(list, "List of cookies");
        if (list.size() > 1) {
            ArrayList arrayList = new ArrayList(list);
            Collections.sort(arrayList, CookiePathComparator.f42927a);
            list = arrayList;
        }
        return this.f43876c ? m862c(list) : m863b(list);
    }

    /* renamed from: a */
    public void m864a(CharArrayBuffer charArrayBuffer, String str, String str2, int i) {
        charArrayBuffer.m450a(str);
        charArrayBuffer.m450a("=");
        if (str2 == null) {
            return;
        }
        if (i > 0) {
            charArrayBuffer.append('\"');
            charArrayBuffer.m450a(str2);
            charArrayBuffer.append('\"');
            return;
        }
        charArrayBuffer.m450a(str2);
    }

    /* renamed from: a */
    public void mo858a(CharArrayBuffer charArrayBuffer, Cookie cookie, int i) {
        m864a(charArrayBuffer, cookie.getName(), cookie.getValue(), i);
        if (cookie.mo897F() != null && (cookie instanceof ClientCookie) && ((ClientCookie) cookie).mo886e("path")) {
            charArrayBuffer.m450a("; ");
            m864a(charArrayBuffer, "$Path", cookie.mo897F(), i);
        }
        if (cookie.mo888d() != null && (cookie instanceof ClientCookie) && ((ClientCookie) cookie).mo886e("domain")) {
            charArrayBuffer.m450a("; ");
            m864a(charArrayBuffer, "$Domain", cookie.mo888d(), i);
        }
    }
}
