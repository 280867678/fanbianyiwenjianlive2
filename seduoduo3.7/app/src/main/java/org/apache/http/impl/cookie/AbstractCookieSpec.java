package org.apache.http.impl.cookie;

import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.apache.http.cookie.CommonCookieAttributeHandler;
import org.apache.http.cookie.CookieAttributeHandler;
import org.apache.http.cookie.CookieSpec;

/* loaded from: classes3.dex */
public abstract class AbstractCookieSpec implements CookieSpec {

    /* renamed from: a */
    public final Map<String, CookieAttributeHandler> f43818a;

    public AbstractCookieSpec() {
        this.f43818a = new ConcurrentHashMap(10);
    }

    /* renamed from: a */
    public CookieAttributeHandler m900a(String str) {
        return this.f43818a.get(str);
    }

    /* renamed from: b */
    public Collection<CookieAttributeHandler> m899b() {
        return this.f43818a.values();
    }

    public AbstractCookieSpec(CommonCookieAttributeHandler... commonCookieAttributeHandlerArr) {
        this.f43818a = new ConcurrentHashMap(commonCookieAttributeHandlerArr.length);
        for (CommonCookieAttributeHandler commonCookieAttributeHandler : commonCookieAttributeHandlerArr) {
            this.f43818a.put(commonCookieAttributeHandler.mo853a(), commonCookieAttributeHandler);
        }
    }
}
