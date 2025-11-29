package org.apache.http.impl.auth;

import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.apache.http.Consts;
import org.apache.http.HeaderElement;
import org.apache.http.HttpRequest;
import org.apache.http.auth.MalformedChallengeException;
import org.apache.http.message.BasicHeaderValueParser;
import org.apache.http.message.ParserCursor;
import org.apache.http.util.CharArrayBuffer;

/* loaded from: classes3.dex */
public abstract class RFC2617Scheme extends AuthSchemeBase implements Serializable {

    /* renamed from: b */
    public final Map<String, String> f43191b;

    /* renamed from: c */
    public transient Charset f43192c;

    public RFC2617Scheme(Charset charset) {
        this.f43191b = new HashMap();
        this.f43192c = charset == null ? Consts.f42555b : charset;
    }

    /* renamed from: a */
    public String m1539a(HttpRequest httpRequest) {
        String str = (String) httpRequest.getParams().getParameter("http.auth.credential-charset");
        return str == null ? m1537g().name() : str;
    }

    @Override // org.apache.http.auth.AuthScheme
    /* renamed from: d */
    public String mo1531d() {
        return m1540a("realm");
    }

    /* renamed from: g */
    public Charset m1537g() {
        Charset charset = this.f43192c;
        return charset != null ? charset : Consts.f42555b;
    }

    /* renamed from: h */
    public Map<String, String> m1536h() {
        return this.f43191b;
    }

    @Override // org.apache.http.impl.auth.AuthSchemeBase
    /* renamed from: a */
    public void mo1538a(CharArrayBuffer charArrayBuffer, int i, int i2) throws MalformedChallengeException {
        HeaderElement[] b = BasicHeaderValueParser.f44081b.mo653b(charArrayBuffer, new ParserCursor(i, charArrayBuffer.length()));
        this.f43191b.clear();
        for (HeaderElement headerElement : b) {
            this.f43191b.put(headerElement.getName().toLowerCase(Locale.ROOT), headerElement.getValue());
        }
    }

    public RFC2617Scheme() {
        this(Consts.f42555b);
    }

    /* renamed from: a */
    public String m1540a(String str) {
        if (str == null) {
            return null;
        }
        return this.f43191b.get(str.toLowerCase(Locale.ROOT));
    }
}
