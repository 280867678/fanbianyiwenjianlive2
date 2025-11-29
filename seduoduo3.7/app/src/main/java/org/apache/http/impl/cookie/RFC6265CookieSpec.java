package org.apache.http.impl.cookie;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.apache.http.FormattedHeader;
import org.apache.http.Header;
import org.apache.http.cookie.CommonCookieAttributeHandler;
import org.apache.http.cookie.Cookie;
import org.apache.http.cookie.CookieAttributeHandler;
import org.apache.http.cookie.CookieOrigin;
import org.apache.http.cookie.CookiePriorityComparator;
import org.apache.http.cookie.CookieSpec;
import org.apache.http.cookie.MalformedCookieException;
import org.apache.http.message.BufferedHeader;
import org.apache.http.message.ParserCursor;
import org.apache.http.message.TokenParser;
import org.apache.http.util.Args;
import org.apache.http.util.CharArrayBuffer;

/* loaded from: classes3.dex */
public class RFC6265CookieSpec implements CookieSpec {

    /* renamed from: a */
    public static final BitSet f43885a = TokenParser.m636a(61, 59);

    /* renamed from: b */
    public static final BitSet f43886b = TokenParser.m636a(59);

    /* renamed from: c */
    public static final BitSet f43887c = TokenParser.m636a(32, 34, 44, 59, 92);

    /* renamed from: d */
    public final CookieAttributeHandler[] f43888d;

    /* renamed from: e */
    public final Map<String, CookieAttributeHandler> f43889e;

    /* renamed from: f */
    public final TokenParser f43890f;

    public RFC6265CookieSpec(CommonCookieAttributeHandler... commonCookieAttributeHandlerArr) {
        this.f43888d = (CookieAttributeHandler[]) commonCookieAttributeHandlerArr.clone();
        this.f43889e = new ConcurrentHashMap(commonCookieAttributeHandlerArr.length);
        for (CommonCookieAttributeHandler commonCookieAttributeHandler : commonCookieAttributeHandlerArr) {
            this.f43889e.put(commonCookieAttributeHandler.mo853a().toLowerCase(Locale.ROOT), commonCookieAttributeHandler);
        }
        this.f43890f = TokenParser.f44125a;
    }

    /* renamed from: a */
    public static String m844a(CookieOrigin cookieOrigin) {
        return cookieOrigin.m1758a();
    }

    /* renamed from: b */
    public static String m842b(CookieOrigin cookieOrigin) {
        String b = cookieOrigin.m1757b();
        int lastIndexOf = b.lastIndexOf(47);
        if (lastIndexOf < 0) {
            return b;
        }
        if (lastIndexOf == 0) {
            lastIndexOf = 1;
        }
        return b.substring(0, lastIndexOf);
    }

    @Override // org.apache.http.cookie.CookieSpec
    /* renamed from: a */
    public final Header mo850a() {
        return null;
    }

    @Override // org.apache.http.cookie.CookieSpec
    public final int getVersion() {
        return 0;
    }

    @Override // org.apache.http.cookie.CookieSpec
    /* renamed from: a */
    public final List<Cookie> mo846a(Header header, CookieOrigin cookieOrigin) throws MalformedCookieException {
        ParserCursor parserCursor;
        CharArrayBuffer charArrayBuffer;
        Args.m475a(header, "Header");
        Args.m475a(cookieOrigin, "Cookie origin");
        if (header.getName().equalsIgnoreCase("Set-Cookie")) {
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
            String a = this.f43890f.m638a(charArrayBuffer, parserCursor, f43885a);
            if (a.isEmpty()) {
                return Collections.emptyList();
            }
            if (parserCursor.m645a()) {
                return Collections.emptyList();
            }
            char charAt = charArrayBuffer.charAt(parserCursor.m643b());
            parserCursor.m644a(parserCursor.m643b() + 1);
            if (charAt == '=') {
                String b = this.f43890f.m635b(charArrayBuffer, parserCursor, f43886b);
                if (!parserCursor.m645a()) {
                    parserCursor.m644a(parserCursor.m643b() + 1);
                }
                BasicClientCookie basicClientCookie = new BasicClientCookie(a, b);
                basicClientCookie.mo892b(m842b(cookieOrigin));
                basicClientCookie.mo895a(m844a(cookieOrigin));
                basicClientCookie.m889c(new Date());
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                while (!parserCursor.m645a()) {
                    String lowerCase = this.f43890f.m638a(charArrayBuffer, parserCursor, f43885a).toLowerCase(Locale.ROOT);
                    String str = null;
                    if (!parserCursor.m645a()) {
                        char charAt2 = charArrayBuffer.charAt(parserCursor.m643b());
                        parserCursor.m644a(parserCursor.m643b() + 1);
                        if (charAt2 == '=') {
                            str = this.f43890f.m638a(charArrayBuffer, parserCursor, f43886b);
                            if (!parserCursor.m645a()) {
                                parserCursor.m644a(parserCursor.m643b() + 1);
                            }
                        }
                    }
                    basicClientCookie.m894a(lowerCase, str);
                    linkedHashMap.put(lowerCase, str);
                }
                if (linkedHashMap.containsKey("max-age")) {
                    linkedHashMap.remove("expires");
                }
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    String str2 = (String) entry.getValue();
                    CookieAttributeHandler cookieAttributeHandler = this.f43889e.get((String) entry.getKey());
                    if (cookieAttributeHandler != null) {
                        cookieAttributeHandler.mo852a(basicClientCookie, str2);
                    }
                }
                return Collections.singletonList(basicClientCookie);
            }
            throw new MalformedCookieException("Cookie value is invalid: '" + header.toString() + "'");
        }
        throw new MalformedCookieException("Unrecognized cookie header: '" + header.toString() + "'");
    }

    @Override // org.apache.http.cookie.CookieSpec
    /* renamed from: b */
    public final boolean mo843b(Cookie cookie, CookieOrigin cookieOrigin) {
        Args.m475a(cookie, "Cookie");
        Args.m475a(cookieOrigin, "Cookie origin");
        for (CookieAttributeHandler cookieAttributeHandler : this.f43888d) {
            if (!cookieAttributeHandler.mo851b(cookie, cookieOrigin)) {
                return false;
            }
        }
        return true;
    }

    @Override // org.apache.http.cookie.CookieSpec
    /* renamed from: a */
    public final void mo845a(Cookie cookie, CookieOrigin cookieOrigin) throws MalformedCookieException {
        Args.m475a(cookie, "Cookie");
        Args.m475a(cookieOrigin, "Cookie origin");
        for (CookieAttributeHandler cookieAttributeHandler : this.f43888d) {
            cookieAttributeHandler.mo840a(cookie, cookieOrigin);
        }
    }

    @Override // org.apache.http.cookie.CookieSpec
    /* renamed from: a */
    public List<Header> mo847a(List<Cookie> list) {
        Args.m474a(list, "List of cookies");
        if (list.size() > 1) {
            ArrayList arrayList = new ArrayList(list);
            Collections.sort(arrayList, CookiePriorityComparator.f42928a);
            list = arrayList;
        }
        CharArrayBuffer charArrayBuffer = new CharArrayBuffer(list.size() * 20);
        charArrayBuffer.m450a("Cookie");
        charArrayBuffer.m450a(": ");
        for (int i = 0; i < list.size(); i++) {
            Cookie cookie = list.get(i);
            if (i > 0) {
                charArrayBuffer.append(';');
                charArrayBuffer.append(' ');
            }
            charArrayBuffer.m450a(cookie.getName());
            String value = cookie.getValue();
            if (value != null) {
                charArrayBuffer.append('=');
                if (m849a(value)) {
                    charArrayBuffer.append('\"');
                    for (int i2 = 0; i2 < value.length(); i2++) {
                        char charAt = value.charAt(i2);
                        if (charAt == '\"' || charAt == '\\') {
                            charArrayBuffer.append('\\');
                        }
                        charArrayBuffer.append(charAt);
                    }
                    charArrayBuffer.append('\"');
                } else {
                    charArrayBuffer.m450a(value);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList(1);
        arrayList2.add(new BufferedHeader(charArrayBuffer));
        return arrayList2;
    }

    /* renamed from: a */
    public boolean m849a(CharSequence charSequence) {
        return m848a(charSequence, f43887c);
    }

    /* renamed from: a */
    public boolean m848a(CharSequence charSequence, BitSet bitSet) {
        for (int i = 0; i < charSequence.length(); i++) {
            if (bitSet.get(charSequence.charAt(i))) {
                return true;
            }
        }
        return false;
    }
}
