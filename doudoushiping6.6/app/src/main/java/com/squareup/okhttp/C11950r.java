package com.squareup.okhttp;

import com.squareup.okhttp.internal.AbstractC11884e;
import com.squareup.okhttp.internal.p332b.C11869a;
import com.squareup.okhttp.internal.p332b.C11871c;
import com.squareup.okhttp.internal.p332b.C11872d;
import java.net.HttpURLConnection;
import java.net.Proxy;
import java.net.ResponseCache;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLStreamHandler;
import java.net.URLStreamHandlerFactory;

/* renamed from: com.squareup.okhttp.r */
/* loaded from: classes5.dex */
public final class C11950r implements Cloneable, URLStreamHandlerFactory {

    /* renamed from: a */
    private final C11948q f40677a;

    public C11950r(C11948q qVar) {
        this.f40677a = qVar;
    }

    /* renamed from: a */
    public C11948q m31994a() {
        return this.f40677a;
    }

    /* renamed from: a */
    C11950r m31993a(ResponseCache responseCache) {
        this.f40677a.m32046a((AbstractC11884e) (responseCache != null ? new C11869a(responseCache) : null));
        return this;
    }

    /* renamed from: b */
    ResponseCache m31990b() {
        AbstractC11884e g = this.f40677a.m32026g();
        if (g instanceof C11869a) {
            return ((C11869a) g).m32464b();
        }
        return null;
    }

    /* renamed from: c */
    public C11950r clone() {
        return new C11950r(this.f40677a.clone());
    }

    /* renamed from: a */
    public HttpURLConnection m31992a(URL url) {
        return m31991a(url, this.f40677a.m32029d());
    }

    /* renamed from: a */
    HttpURLConnection m31991a(URL url, Proxy proxy) {
        String protocol = url.getProtocol();
        C11948q r = this.f40677a.m32015r();
        r.m32040a(proxy);
        if (protocol.equals("http")) {
            return new C11871c(url, r);
        }
        if (protocol.equals("https")) {
            return new C11872d(url, r);
        }
        throw new IllegalArgumentException("Unexpected protocol: " + protocol);
    }

    @Override // java.net.URLStreamHandlerFactory
    public URLStreamHandler createURLStreamHandler(final String str) {
        if (str.equals("http") || str.equals("https")) {
            return new URLStreamHandler() { // from class: com.squareup.okhttp.r.1
                @Override // java.net.URLStreamHandler
                protected URLConnection openConnection(URL url) {
                    return C11950r.this.m31992a(url);
                }

                @Override // java.net.URLStreamHandler
                protected URLConnection openConnection(URL url, Proxy proxy) {
                    return C11950r.this.m31991a(url, proxy);
                }

                @Override // java.net.URLStreamHandler
                protected int getDefaultPort() {
                    if (str.equals("http")) {
                        return 80;
                    }
                    if (str.equals("https")) {
                        return 443;
                    }
                    throw new AssertionError();
                }
            };
        }
        return null;
    }
}
