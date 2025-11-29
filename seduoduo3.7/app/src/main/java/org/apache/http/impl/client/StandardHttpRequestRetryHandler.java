package org.apache.http.impl.client;

import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.apache.http.HttpRequest;

/* loaded from: classes3.dex */
public class StandardHttpRequestRetryHandler extends DefaultHttpRequestRetryHandler {

    /* renamed from: e */
    public final Map<String, Boolean> f43403e;

    public StandardHttpRequestRetryHandler(int i, boolean z) {
        super(i, z);
        this.f43403e = new ConcurrentHashMap();
        this.f43403e.put("GET", Boolean.TRUE);
        this.f43403e.put("HEAD", Boolean.TRUE);
        this.f43403e.put("PUT", Boolean.TRUE);
        this.f43403e.put("DELETE", Boolean.TRUE);
        this.f43403e.put("OPTIONS", Boolean.TRUE);
        this.f43403e.put("TRACE", Boolean.TRUE);
    }

    @Override // org.apache.http.impl.client.DefaultHttpRequestRetryHandler
    /* renamed from: a */
    public boolean mo1425a(HttpRequest httpRequest) {
        Boolean bool = this.f43403e.get(httpRequest.mo702h().getMethod().toUpperCase(Locale.ROOT));
        return bool != null && bool.booleanValue();
    }

    public StandardHttpRequestRetryHandler() {
        this(3, false);
    }
}
