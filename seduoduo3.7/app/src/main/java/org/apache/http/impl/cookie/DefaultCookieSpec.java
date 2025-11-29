package org.apache.http.impl.cookie;

import com.lody.virtual.server.p371pm.VUserManagerService;
import java.util.List;
import org.apache.http.FormattedHeader;
import org.apache.http.Header;
import org.apache.http.HeaderElement;
import org.apache.http.cookie.CommonCookieAttributeHandler;
import org.apache.http.cookie.Cookie;
import org.apache.http.cookie.CookieOrigin;
import org.apache.http.cookie.CookieSpec;
import org.apache.http.cookie.MalformedCookieException;
import org.apache.http.cookie.SetCookie2;
import org.apache.http.message.ParserCursor;
import org.apache.http.util.Args;
import org.apache.http.util.CharArrayBuffer;

/* loaded from: classes3.dex */
public class DefaultCookieSpec implements CookieSpec {

    /* renamed from: a */
    public final RFC2965Spec f43841a;

    /* renamed from: b */
    public final RFC2109Spec f43842b;

    /* renamed from: c */
    public final NetscapeDraftSpec f43843c;

    public DefaultCookieSpec(RFC2965Spec rFC2965Spec, RFC2109Spec rFC2109Spec, NetscapeDraftSpec netscapeDraftSpec) {
        this.f43841a = rFC2965Spec;
        this.f43842b = rFC2109Spec;
        this.f43843c = netscapeDraftSpec;
    }

    @Override // org.apache.http.cookie.CookieSpec
    /* renamed from: a */
    public List<Cookie> mo846a(Header header, CookieOrigin cookieOrigin) throws MalformedCookieException {
        ParserCursor parserCursor;
        CharArrayBuffer charArrayBuffer;
        Args.m475a(header, "Header");
        Args.m475a(cookieOrigin, "Cookie origin");
        HeaderElement[] c = header.mo668c();
        boolean z = false;
        boolean z2 = false;
        for (HeaderElement headerElement : c) {
            if (headerElement.mo724a(VUserManagerService.ATTR_USER_VERSION) != null) {
                z2 = true;
            }
            if (headerElement.mo724a("expires") != null) {
                z = true;
            }
        }
        if (!z && z2) {
            return "Set-Cookie2".equals(header.getName()) ? this.f43841a.mo857a(c, cookieOrigin) : this.f43842b.mo857a(c, cookieOrigin);
        }
        NetscapeDraftHeaderParser netscapeDraftHeaderParser = NetscapeDraftHeaderParser.f43861a;
        if (header instanceof FormattedHeader) {
            FormattedHeader formattedHeader = (FormattedHeader) header;
            charArrayBuffer = formattedHeader.mo666m();
            parserCursor = new ParserCursor(formattedHeader.mo667d(), charArrayBuffer.length());
        } else {
            String value = header.getValue();
            if (value != null) {
                charArrayBuffer = new CharArrayBuffer(value.length());
                charArrayBuffer.m450a(value);
                parserCursor = new ParserCursor(0, charArrayBuffer.length());
            } else {
                throw new MalformedCookieException("Header value is null");
            }
        }
        return this.f43843c.mo857a(new HeaderElement[]{netscapeDraftHeaderParser.m869a(charArrayBuffer, parserCursor)}, cookieOrigin);
    }

    @Override // org.apache.http.cookie.CookieSpec
    /* renamed from: a */
    public Header mo850a() {
        return null;
    }

    @Override // org.apache.http.cookie.CookieSpec
    /* renamed from: b */
    public boolean mo843b(Cookie cookie, CookieOrigin cookieOrigin) {
        Args.m475a(cookie, "Cookie");
        Args.m475a(cookieOrigin, "Cookie origin");
        if (cookie.getVersion() > 0) {
            return cookie instanceof SetCookie2 ? this.f43841a.mo843b(cookie, cookieOrigin) : this.f43842b.mo843b(cookie, cookieOrigin);
        }
        return this.f43843c.mo843b(cookie, cookieOrigin);
    }

    @Override // org.apache.http.cookie.CookieSpec
    public int getVersion() {
        return this.f43841a.getVersion();
    }

    public String toString() {
        return "default";
    }

    public DefaultCookieSpec(String[] strArr, boolean z) {
        this.f43841a = new RFC2965Spec(z, new RFC2965VersionAttributeHandler(), new BasicPathHandler(), new RFC2965DomainAttributeHandler(), new RFC2965PortAttributeHandler(), new BasicMaxAgeHandler(), new BasicSecureHandler(), new BasicCommentHandler(), new RFC2965CommentUrlAttributeHandler(), new RFC2965DiscardAttributeHandler());
        this.f43842b = new RFC2109Spec(z, new RFC2109VersionHandler(), new BasicPathHandler(), new RFC2109DomainHandler(), new BasicMaxAgeHandler(), new BasicSecureHandler(), new BasicCommentHandler());
        CommonCookieAttributeHandler[] commonCookieAttributeHandlerArr = new CommonCookieAttributeHandler[5];
        commonCookieAttributeHandlerArr[0] = new BasicDomainHandler();
        commonCookieAttributeHandlerArr[1] = new BasicPathHandler();
        commonCookieAttributeHandlerArr[2] = new BasicSecureHandler();
        commonCookieAttributeHandlerArr[3] = new BasicCommentHandler();
        commonCookieAttributeHandlerArr[4] = new BasicExpiresHandler(strArr != null ? (String[]) strArr.clone() : new String[]{"EEE, dd-MMM-yy HH:mm:ss z"});
        this.f43843c = new NetscapeDraftSpec(commonCookieAttributeHandlerArr);
    }

    public DefaultCookieSpec() {
        this(null, false);
    }

    @Override // org.apache.http.cookie.CookieSpec
    /* renamed from: a */
    public void mo845a(Cookie cookie, CookieOrigin cookieOrigin) throws MalformedCookieException {
        Args.m475a(cookie, "Cookie");
        Args.m475a(cookieOrigin, "Cookie origin");
        if (cookie.getVersion() <= 0) {
            this.f43843c.mo845a(cookie, cookieOrigin);
        } else if (cookie instanceof SetCookie2) {
            this.f43841a.mo845a(cookie, cookieOrigin);
        } else {
            this.f43842b.mo845a(cookie, cookieOrigin);
        }
    }

    @Override // org.apache.http.cookie.CookieSpec
    /* renamed from: a */
    public List<Header> mo847a(List<Cookie> list) {
        Args.m475a(list, "List of cookies");
        int i = Integer.MAX_VALUE;
        boolean z = true;
        for (Cookie cookie : list) {
            if (!(cookie instanceof SetCookie2)) {
                z = false;
            }
            if (cookie.getVersion() < i) {
                i = cookie.getVersion();
            }
        }
        if (i <= 0) {
            return this.f43843c.mo847a(list);
        }
        return (z ? this.f43841a : this.f43842b).mo847a(list);
    }
}
