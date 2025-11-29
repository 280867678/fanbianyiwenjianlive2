package org.apache.http.impl.conn;

import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.http.HttpHost;
import org.apache.http.conn.ClientConnectionOperator;
import org.apache.http.conn.DnsResolver;
import org.apache.http.conn.OperatedClientConnection;
import org.apache.http.conn.scheme.Scheme;
import org.apache.http.conn.scheme.SchemeLayeredSocketFactory;
import org.apache.http.conn.scheme.SchemeRegistry;
import org.apache.http.params.HttpConnectionParams;
import org.apache.http.params.HttpParams;
import org.apache.http.protocol.HttpContext;
import org.apache.http.util.Args;
import org.apache.http.util.Asserts;

@Deprecated
/* loaded from: classes3.dex */
public class DefaultClientConnectionOperator implements ClientConnectionOperator {

    /* renamed from: a */
    public final Log f43672a;

    /* renamed from: b */
    public final SchemeRegistry f43673b;

    /* renamed from: c */
    public final DnsResolver f43674c;

    public DefaultClientConnectionOperator(SchemeRegistry schemeRegistry) {
        this.f43672a = LogFactory.m2191c(DefaultClientConnectionOperator.class);
        Args.m475a(schemeRegistry, "Scheme registry");
        this.f43673b = schemeRegistry;
        this.f43674c = new SystemDefaultDnsResolver();
    }

    @Override // org.apache.http.conn.ClientConnectionOperator
    /* renamed from: a */
    public OperatedClientConnection mo1064a() {
        return new DefaultClientConnection();
    }

    /* renamed from: a */
    public final SchemeRegistry m1059a(HttpContext httpContext) {
        SchemeRegistry schemeRegistry = (SchemeRegistry) httpContext.getAttribute("http.scheme-registry");
        return schemeRegistry == null ? this.f43673b : schemeRegistry;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00cf A[SYNTHETIC] */
    @Override // org.apache.http.conn.ClientConnectionOperator
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo1061a(org.apache.http.conn.OperatedClientConnection r17, org.apache.http.HttpHost r18, java.net.InetAddress r19, org.apache.http.protocol.HttpContext r20, org.apache.http.params.HttpParams r21) throws java.io.IOException {
        /*
            r16 = this;
            r1 = r16
            r2 = r17
            r3 = r18
            r4 = r19
            r5 = r20
            r6 = r21
            java.lang.String r0 = "Connection"
            org.apache.http.util.Args.m475a(r2, r0)
            java.lang.String r0 = "Target host"
            org.apache.http.util.Args.m475a(r3, r0)
            java.lang.String r0 = "HTTP parameters"
            org.apache.http.util.Args.m475a(r6, r0)
            boolean r0 = r17.isOpen()
            r7 = 1
            r8 = 0
            if (r0 != 0) goto L25
            r0 = 1
            goto L26
        L25:
            r0 = 0
        L26:
            java.lang.String r9 = "Connection must not be open"
            org.apache.http.util.Asserts.m467a(r0, r9)
            org.apache.http.conn.scheme.SchemeRegistry r0 = r1.m1059a(r5)
            java.lang.String r9 = r18.m2111f()
            org.apache.http.conn.scheme.Scheme r0 = r0.m1816b(r9)
            org.apache.http.conn.scheme.SchemeSocketFactory r9 = r0.m1821c()
            java.lang.String r10 = r18.m2113d()
            java.net.InetAddress[] r10 = r1.m1063a(r10)
            int r11 = r18.m2112e()
            int r11 = r0.m1823a(r11)
            r12 = 0
        L4c:
            int r0 = r10.length
            if (r12 >= r0) goto Ld8
            r0 = r10[r12]
            int r13 = r10.length
            int r13 = r13 - r7
            if (r12 != r13) goto L57
            r13 = 1
            goto L58
        L57:
            r13 = 0
        L58:
            java.net.Socket r14 = r9.createSocket(r6)
            r2.mo1069a(r14, r3)
            org.apache.http.conn.HttpInetSocketAddress r15 = new org.apache.http.conn.HttpInetSocketAddress
            r15.<init>(r3, r0, r11)
            r0 = 0
            if (r4 == 0) goto L6c
            java.net.InetSocketAddress r0 = new java.net.InetSocketAddress
            r0.<init>(r4, r8)
        L6c:
            org.apache.commons.logging.Log r7 = r1.f43672a
            boolean r7 = r7.mo2133c()
            if (r7 == 0) goto L8a
            org.apache.commons.logging.Log r7 = r1.f43672a
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r4 = "Connecting to "
            r8.append(r4)
            r8.append(r15)
            java.lang.String r4 = r8.toString()
            r7.mo2143a(r4)
        L8a:
            java.net.Socket r0 = r9.connectSocket(r14, r15, r0, r6)     // Catch: org.apache.http.conn.ConnectTimeoutException -> L9f java.net.ConnectException -> La4
            if (r14 == r0) goto L94
            r2.mo1069a(r0, r3)     // Catch: org.apache.http.conn.ConnectTimeoutException -> L9f java.net.ConnectException -> La4
            r14 = r0
        L94:
            r1.m1062a(r14, r5, r6)     // Catch: org.apache.http.conn.ConnectTimeoutException -> L9f java.net.ConnectException -> La4
            boolean r0 = r9.isSecure(r14)     // Catch: org.apache.http.conn.ConnectTimeoutException -> L9f java.net.ConnectException -> La4
            r2.mo1065b(r0, r6)     // Catch: org.apache.http.conn.ConnectTimeoutException -> L9f java.net.ConnectException -> La4
            return
        L9f:
            r0 = move-exception
            if (r13 != 0) goto La3
            goto La7
        La3:
            throw r0
        La4:
            r0 = move-exception
            if (r13 != 0) goto Ld7
        La7:
            org.apache.commons.logging.Log r0 = r1.f43672a
            boolean r0 = r0.mo2133c()
            if (r0 == 0) goto Lcf
            org.apache.commons.logging.Log r0 = r1.f43672a
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r7 = "Connect to "
            r4.append(r7)
            r4.append(r15)
            java.lang.String r7 = " timed out. "
            r4.append(r7)
            java.lang.String r7 = "Connection will be retried using another IP address"
            r4.append(r7)
            java.lang.String r4 = r4.toString()
            r0.mo2143a(r4)
        Lcf:
            int r12 = r12 + 1
            r4 = r19
            r7 = 1
            r8 = 0
            goto L4c
        Ld7:
            throw r0
        Ld8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.http.impl.conn.DefaultClientConnectionOperator.mo1061a(org.apache.http.conn.OperatedClientConnection, org.apache.http.HttpHost, java.net.InetAddress, org.apache.http.protocol.HttpContext, org.apache.http.params.HttpParams):void");
    }

    public DefaultClientConnectionOperator(SchemeRegistry schemeRegistry, DnsResolver dnsResolver) {
        this.f43672a = LogFactory.m2191c(DefaultClientConnectionOperator.class);
        Args.m475a(schemeRegistry, "Scheme registry");
        Args.m475a(dnsResolver, "DNS resolver");
        this.f43673b = schemeRegistry;
        this.f43674c = dnsResolver;
    }

    @Override // org.apache.http.conn.ClientConnectionOperator
    /* renamed from: a */
    public void mo1060a(OperatedClientConnection operatedClientConnection, HttpHost httpHost, HttpContext httpContext, HttpParams httpParams) throws IOException {
        Args.m475a(operatedClientConnection, "Connection");
        Args.m475a(httpHost, "Target host");
        Args.m475a(httpParams, "Parameters");
        Asserts.m467a(operatedClientConnection.isOpen(), "Connection must be open");
        Scheme b = m1059a(httpContext).m1816b(httpHost.m2111f());
        Asserts.m467a(b.m1821c() instanceof SchemeLayeredSocketFactory, "Socket factory must implement SchemeLayeredSocketFactory");
        SchemeLayeredSocketFactory schemeLayeredSocketFactory = (SchemeLayeredSocketFactory) b.m1821c();
        Socket createLayeredSocket = schemeLayeredSocketFactory.createLayeredSocket(operatedClientConnection.mo1041C(), httpHost.m2113d(), b.m1823a(httpHost.m2112e()), httpParams);
        m1062a(createLayeredSocket, httpContext, httpParams);
        operatedClientConnection.mo1068a(createLayeredSocket, httpHost, schemeLayeredSocketFactory.isSecure(createLayeredSocket), httpParams);
    }

    /* renamed from: a */
    public void m1062a(Socket socket, HttpContext httpContext, HttpParams httpParams) throws IOException {
        socket.setTcpNoDelay(HttpConnectionParams.m622e(httpParams));
        socket.setSoTimeout(HttpConnectionParams.m623d(httpParams));
        int b = HttpConnectionParams.m628b(httpParams);
        if (b >= 0) {
            socket.setSoLinger(b > 0, b);
        }
    }

    /* renamed from: a */
    public InetAddress[] m1063a(String str) throws UnknownHostException {
        return this.f43674c.resolve(str);
    }
}
