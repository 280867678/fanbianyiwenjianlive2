package org.apache.http.impl.client;

import org.apache.http.ConnectionReuseStrategy;
import org.apache.http.auth.AuthSchemeRegistry;
import org.apache.http.auth.AuthState;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.client.protocol.RequestClientConnControl;
import org.apache.http.config.ConnectionConfig;
import org.apache.http.conn.HttpConnectionFactory;
import org.apache.http.conn.ManagedHttpClientConnection;
import org.apache.http.conn.routing.HttpRoute;
import org.apache.http.impl.DefaultConnectionReuseStrategy;
import org.apache.http.impl.auth.BasicSchemeFactory;
import org.apache.http.impl.auth.DigestSchemeFactory;
import org.apache.http.impl.auth.HttpAuthenticator;
import org.apache.http.impl.auth.KerberosSchemeFactory;
import org.apache.http.impl.auth.NTLMSchemeFactory;
import org.apache.http.impl.auth.SPNegoSchemeFactory;
import org.apache.http.impl.conn.ManagedHttpClientConnectionFactory;
import org.apache.http.protocol.HttpProcessor;
import org.apache.http.protocol.HttpRequestExecutor;
import org.apache.http.protocol.ImmutableHttpProcessor;
import org.apache.http.protocol.RequestTargetHost;
import org.apache.http.protocol.RequestUserAgent;

/* loaded from: classes3.dex */
public class ProxyClient {

    /* renamed from: a */
    public final HttpConnectionFactory<HttpRoute, ManagedHttpClientConnection> f43384a;

    /* renamed from: b */
    public final ConnectionConfig f43385b;

    /* renamed from: c */
    public final RequestConfig f43386c;

    /* renamed from: d */
    public final HttpProcessor f43387d;

    /* renamed from: e */
    public final HttpRequestExecutor f43388e;

    /* renamed from: f */
    public final ProxyAuthenticationStrategy f43389f;

    /* renamed from: g */
    public final HttpAuthenticator f43390g;

    /* renamed from: h */
    public final AuthState f43391h;

    /* renamed from: i */
    public final AuthSchemeRegistry f43392i;

    /* renamed from: j */
    public final ConnectionReuseStrategy f43393j;

    public ProxyClient(HttpConnectionFactory<HttpRoute, ManagedHttpClientConnection> httpConnectionFactory, ConnectionConfig connectionConfig, RequestConfig requestConfig) {
        this.f43384a = httpConnectionFactory == null ? ManagedHttpClientConnectionFactory.f43727b : httpConnectionFactory;
        this.f43385b = connectionConfig == null ? ConnectionConfig.f42787a : connectionConfig;
        this.f43386c = requestConfig == null ? RequestConfig.f42630a : requestConfig;
        this.f43387d = new ImmutableHttpProcessor(new RequestTargetHost(), new RequestClientConnControl(), new RequestUserAgent());
        this.f43388e = new HttpRequestExecutor();
        this.f43389f = new ProxyAuthenticationStrategy();
        this.f43390g = new HttpAuthenticator();
        this.f43391h = new AuthState();
        this.f43392i = new AuthSchemeRegistry();
        this.f43392i.m2099a("Basic", new BasicSchemeFactory());
        this.f43392i.m2099a("Digest", new DigestSchemeFactory());
        this.f43392i.m2099a("NTLM", new NTLMSchemeFactory());
        this.f43392i.m2099a("Negotiate", new SPNegoSchemeFactory());
        this.f43392i.m2099a("Kerberos", new KerberosSchemeFactory());
        this.f43393j = new DefaultConnectionReuseStrategy();
    }

    public ProxyClient() {
        this(null, null, null);
    }
}
