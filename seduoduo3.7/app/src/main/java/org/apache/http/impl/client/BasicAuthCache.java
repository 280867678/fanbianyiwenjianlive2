package org.apache.http.impl.client;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.http.HttpHost;
import org.apache.http.auth.AuthScheme;
import org.apache.http.client.AuthCache;
import org.apache.http.conn.SchemePortResolver;
import org.apache.http.conn.UnsupportedSchemeException;
import org.apache.http.impl.conn.DefaultSchemePortResolver;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class BasicAuthCache implements AuthCache {

    /* renamed from: a */
    public final Log f43231a;

    /* renamed from: b */
    public final Map<HttpHost, byte[]> f43232b;

    /* renamed from: c */
    public final SchemePortResolver f43233c;

    public BasicAuthCache(SchemePortResolver schemePortResolver) {
        this.f43231a = LogFactory.m2191c(BasicAuthCache.class);
        this.f43232b = new ConcurrentHashMap();
        this.f43233c = schemePortResolver == null ? DefaultSchemePortResolver.f43695a : schemePortResolver;
    }

    @Override // org.apache.http.client.AuthCache
    /* renamed from: a */
    public void mo1509a(HttpHost httpHost, AuthScheme authScheme) {
        Args.m475a(httpHost, "HTTP host");
        if (authScheme != null) {
            if (authScheme instanceof Serializable) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                    objectOutputStream.writeObject(authScheme);
                    objectOutputStream.close();
                    this.f43232b.put(m1507c(httpHost), byteArrayOutputStream.toByteArray());
                } catch (IOException e) {
                    if (this.f43231a.mo2137b()) {
                        this.f43231a.mo2131c("Unexpected I/O error while serializing auth scheme", e);
                    }
                }
            } else if (this.f43231a.mo2133c()) {
                Log log = this.f43231a;
                log.mo2143a("Auth scheme " + authScheme.getClass() + " is not serializable");
            }
        }
    }

    @Override // org.apache.http.client.AuthCache
    /* renamed from: b */
    public void mo1508b(HttpHost httpHost) {
        Args.m475a(httpHost, "HTTP host");
        this.f43232b.remove(m1507c(httpHost));
    }

    /* renamed from: c */
    public HttpHost m1507c(HttpHost httpHost) {
        if (httpHost.m2112e() <= 0) {
            try {
                return new HttpHost(httpHost.m2113d(), this.f43233c.mo1052a(httpHost), httpHost.m2111f());
            } catch (UnsupportedSchemeException unused) {
            }
        }
        return httpHost;
    }

    public String toString() {
        return this.f43232b.toString();
    }

    public BasicAuthCache() {
        this(null);
    }

    @Override // org.apache.http.client.AuthCache
    /* renamed from: a */
    public AuthScheme mo1510a(HttpHost httpHost) {
        Args.m475a(httpHost, "HTTP host");
        byte[] bArr = this.f43232b.get(m1507c(httpHost));
        if (bArr != null) {
            try {
                ObjectInputStream objectInputStream = new ObjectInputStream(new ByteArrayInputStream(bArr));
                AuthScheme authScheme = (AuthScheme) objectInputStream.readObject();
                objectInputStream.close();
                return authScheme;
            } catch (IOException e) {
                if (this.f43231a.mo2137b()) {
                    this.f43231a.mo2131c("Unexpected I/O error while de-serializing auth scheme", e);
                }
            } catch (ClassNotFoundException e2) {
                if (this.f43231a.mo2137b()) {
                    this.f43231a.mo2131c("Unexpected error while de-serializing auth scheme", e2);
                }
                return null;
            }
        }
        return null;
    }
}
