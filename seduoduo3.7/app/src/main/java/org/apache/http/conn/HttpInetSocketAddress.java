package org.apache.http.conn;

import java.net.InetAddress;
import java.net.InetSocketAddress;
import org.apache.http.HttpHost;
import org.apache.http.util.Args;

@Deprecated
/* loaded from: classes3.dex */
public class HttpInetSocketAddress extends InetSocketAddress {

    /* renamed from: a */
    public final HttpHost f42833a;

    public HttpInetSocketAddress(HttpHost httpHost, InetAddress inetAddress, int i) {
        super(inetAddress, i);
        Args.m475a(httpHost, "HTTP host");
        this.f42833a = httpHost;
    }

    /* renamed from: b */
    public HttpHost m1857b() {
        return this.f42833a;
    }

    @Override // java.net.InetSocketAddress
    public String toString() {
        return this.f42833a.m2113d() + ":" + getPort();
    }
}
