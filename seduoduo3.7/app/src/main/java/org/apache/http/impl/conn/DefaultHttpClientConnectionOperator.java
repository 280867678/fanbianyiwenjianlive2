package org.apache.http.impl.conn;

import java.io.IOException;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.http.HttpHost;
import org.apache.http.client.protocol.HttpClientContext;
import org.apache.http.config.Lookup;
import org.apache.http.conn.DnsResolver;
import org.apache.http.conn.HttpClientConnectionOperator;
import org.apache.http.conn.ManagedHttpClientConnection;
import org.apache.http.conn.SchemePortResolver;
import org.apache.http.conn.UnsupportedSchemeException;
import org.apache.http.conn.socket.ConnectionSocketFactory;
import org.apache.http.conn.socket.LayeredConnectionSocketFactory;
import org.apache.http.protocol.HttpContext;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class DefaultHttpClientConnectionOperator implements HttpClientConnectionOperator {

    /* renamed from: a */
    public final Log f43675a = LogFactory.m2191c(DefaultHttpClientConnectionOperator.class);

    /* renamed from: b */
    public final Lookup<ConnectionSocketFactory> f43676b;

    /* renamed from: c */
    public final SchemePortResolver f43677c;

    /* renamed from: d */
    public final DnsResolver f43678d;

    public DefaultHttpClientConnectionOperator(Lookup<ConnectionSocketFactory> lookup, SchemePortResolver schemePortResolver, DnsResolver dnsResolver) {
        Args.m475a(lookup, "Socket factory registry");
        this.f43676b = lookup;
        this.f43677c = schemePortResolver == null ? DefaultSchemePortResolver.f43695a : schemePortResolver;
        this.f43678d = dnsResolver == null ? SystemDefaultDnsResolver.f43768a : dnsResolver;
    }

    /* renamed from: a */
    public final Lookup<ConnectionSocketFactory> m1056a(HttpContext httpContext) {
        Lookup<ConnectionSocketFactory> lookup = (Lookup) httpContext.getAttribute("http.socket-factory-registry");
        return lookup == null ? this.f43676b : lookup;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0135 A[SYNTHETIC] */
    @Override // org.apache.http.conn.HttpClientConnectionOperator
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo1058a(org.apache.http.conn.ManagedHttpClientConnection r21, org.apache.http.HttpHost r22, java.net.InetSocketAddress r23, int r24, org.apache.http.config.SocketConfig r25, org.apache.http.protocol.HttpContext r26) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 349
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.http.impl.conn.DefaultHttpClientConnectionOperator.mo1058a(org.apache.http.conn.ManagedHttpClientConnection, org.apache.http.HttpHost, java.net.InetSocketAddress, int, org.apache.http.config.SocketConfig, org.apache.http.protocol.HttpContext):void");
    }

    @Override // org.apache.http.conn.HttpClientConnectionOperator
    /* renamed from: a */
    public void mo1057a(ManagedHttpClientConnection managedHttpClientConnection, HttpHost httpHost, HttpContext httpContext) throws IOException {
        ConnectionSocketFactory lookup = m1056a(HttpClientContext.m1981a(httpContext)).lookup(httpHost.m2111f());
        if (lookup == null) {
            throw new UnsupportedSchemeException(httpHost.m2111f() + " protocol is not supported");
        } else if (lookup instanceof LayeredConnectionSocketFactory) {
            managedHttpClientConnection.mo1036a(((LayeredConnectionSocketFactory) lookup).createLayeredSocket(managedHttpClientConnection.mo1041C(), httpHost.m2113d(), this.f43677c.mo1052a(httpHost), httpContext));
        } else {
            throw new UnsupportedSchemeException(httpHost.m2111f() + " protocol does not support connection upgrade");
        }
    }
}
