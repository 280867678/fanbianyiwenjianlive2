package org.apache.http.impl.client;

import java.io.Closeable;
import java.io.IOException;
import java.net.ProxySelector;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import org.apache.http.ConnectionReuseStrategy;
import org.apache.http.Header;
import org.apache.http.HttpHost;
import org.apache.http.HttpRequestInterceptor;
import org.apache.http.HttpResponseInterceptor;
import org.apache.http.auth.AuthSchemeProvider;
import org.apache.http.client.AuthenticationStrategy;
import org.apache.http.client.BackoffManager;
import org.apache.http.client.ConnectionBackoffStrategy;
import org.apache.http.client.CookieStore;
import org.apache.http.client.CredentialsProvider;
import org.apache.http.client.HttpRequestRetryHandler;
import org.apache.http.client.RedirectStrategy;
import org.apache.http.client.ServiceUnavailableRetryStrategy;
import org.apache.http.client.UserTokenHandler;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.client.entity.InputStreamFactory;
import org.apache.http.client.protocol.RequestAcceptEncoding;
import org.apache.http.client.protocol.RequestAddCookies;
import org.apache.http.client.protocol.RequestAuthCache;
import org.apache.http.client.protocol.RequestClientConnControl;
import org.apache.http.client.protocol.RequestDefaultHeaders;
import org.apache.http.client.protocol.RequestExpectContinue;
import org.apache.http.client.protocol.ResponseContentEncoding;
import org.apache.http.client.protocol.ResponseProcessCookies;
import org.apache.http.config.ConnectionConfig;
import org.apache.http.config.Lookup;
import org.apache.http.config.Registry;
import org.apache.http.config.RegistryBuilder;
import org.apache.http.config.SocketConfig;
import org.apache.http.conn.ConnectionKeepAliveStrategy;
import org.apache.http.conn.DnsResolver;
import org.apache.http.conn.HttpClientConnectionManager;
import org.apache.http.conn.SchemePortResolver;
import org.apache.http.conn.routing.HttpRoutePlanner;
import org.apache.http.conn.socket.ConnectionSocketFactory;
import org.apache.http.conn.socket.LayeredConnectionSocketFactory;
import org.apache.http.conn.socket.PlainConnectionSocketFactory;
import org.apache.http.conn.ssl.DefaultHostnameVerifier;
import org.apache.http.conn.ssl.SSLConnectionSocketFactory;
import org.apache.http.conn.util.PublicSuffixMatcher;
import org.apache.http.conn.util.PublicSuffixMatcherLoader;
import org.apache.http.cookie.CookieSpecProvider;
import org.apache.http.impl.NoConnectionReuseStrategy;
import org.apache.http.impl.auth.BasicSchemeFactory;
import org.apache.http.impl.auth.DigestSchemeFactory;
import org.apache.http.impl.auth.KerberosSchemeFactory;
import org.apache.http.impl.auth.NTLMSchemeFactory;
import org.apache.http.impl.auth.SPNegoSchemeFactory;
import org.apache.http.impl.conn.DefaultProxyRoutePlanner;
import org.apache.http.impl.conn.DefaultRoutePlanner;
import org.apache.http.impl.conn.DefaultSchemePortResolver;
import org.apache.http.impl.conn.PoolingHttpClientConnectionManager;
import org.apache.http.impl.conn.SystemDefaultRoutePlanner;
import org.apache.http.impl.execchain.BackoffStrategyExec;
import org.apache.http.impl.execchain.ClientExecChain;
import org.apache.http.impl.execchain.MainClientExec;
import org.apache.http.impl.execchain.ProtocolExec;
import org.apache.http.impl.execchain.RedirectExec;
import org.apache.http.impl.execchain.RetryExec;
import org.apache.http.impl.execchain.ServiceUnavailableRetryExec;
import org.apache.http.protocol.HttpProcessor;
import org.apache.http.protocol.HttpProcessorBuilder;
import org.apache.http.protocol.HttpRequestExecutor;
import org.apache.http.protocol.ImmutableHttpProcessor;
import org.apache.http.protocol.RequestContent;
import org.apache.http.protocol.RequestTargetHost;
import org.apache.http.protocol.RequestUserAgent;
import org.apache.http.ssl.SSLContexts;
import org.apache.http.util.TextUtils;
import org.apache.http.util.VersionInfo;

/* loaded from: classes3.dex */
public class HttpClientBuilder {

    /* renamed from: A */
    public Map<String, InputStreamFactory> f43296A;

    /* renamed from: B */
    public CookieStore f43297B;

    /* renamed from: C */
    public CredentialsProvider f43298C;

    /* renamed from: D */
    public String f43299D;

    /* renamed from: E */
    public HttpHost f43300E;

    /* renamed from: F */
    public Collection<? extends Header> f43301F;

    /* renamed from: G */
    public SocketConfig f43302G;

    /* renamed from: H */
    public ConnectionConfig f43303H;

    /* renamed from: I */
    public RequestConfig f43304I;

    /* renamed from: J */
    public boolean f43305J;

    /* renamed from: K */
    public boolean f43306K;

    /* renamed from: L */
    public long f43307L;

    /* renamed from: M */
    public TimeUnit f43308M;

    /* renamed from: N */
    public boolean f43309N;

    /* renamed from: O */
    public boolean f43310O;

    /* renamed from: P */
    public boolean f43311P;

    /* renamed from: Q */
    public boolean f43312Q;

    /* renamed from: R */
    public boolean f43313R;

    /* renamed from: S */
    public boolean f43314S;

    /* renamed from: T */
    public boolean f43315T;

    /* renamed from: U */
    public boolean f43316U;

    /* renamed from: V */
    public int f43317V = 0;

    /* renamed from: W */
    public int f43318W = 0;

    /* renamed from: X */
    public long f43319X = -1;

    /* renamed from: Y */
    public TimeUnit f43320Y = TimeUnit.MILLISECONDS;

    /* renamed from: Z */
    public List<Closeable> f43321Z;

    /* renamed from: a */
    public HttpRequestExecutor f43322a;

    /* renamed from: aa */
    public PublicSuffixMatcher f43323aa;

    /* renamed from: b */
    public HostnameVerifier f43324b;

    /* renamed from: c */
    public LayeredConnectionSocketFactory f43325c;

    /* renamed from: d */
    public SSLContext f43326d;

    /* renamed from: e */
    public HttpClientConnectionManager f43327e;

    /* renamed from: f */
    public boolean f43328f;

    /* renamed from: g */
    public SchemePortResolver f43329g;

    /* renamed from: h */
    public ConnectionReuseStrategy f43330h;

    /* renamed from: i */
    public ConnectionKeepAliveStrategy f43331i;

    /* renamed from: j */
    public AuthenticationStrategy f43332j;

    /* renamed from: k */
    public AuthenticationStrategy f43333k;

    /* renamed from: l */
    public UserTokenHandler f43334l;

    /* renamed from: m */
    public HttpProcessor f43335m;

    /* renamed from: n */
    public DnsResolver f43336n;

    /* renamed from: o */
    public LinkedList<HttpRequestInterceptor> f43337o;

    /* renamed from: p */
    public LinkedList<HttpRequestInterceptor> f43338p;

    /* renamed from: q */
    public LinkedList<HttpResponseInterceptor> f43339q;

    /* renamed from: r */
    public LinkedList<HttpResponseInterceptor> f43340r;

    /* renamed from: s */
    public HttpRequestRetryHandler f43341s;

    /* renamed from: t */
    public HttpRoutePlanner f43342t;

    /* renamed from: u */
    public RedirectStrategy f43343u;

    /* renamed from: v */
    public ConnectionBackoffStrategy f43344v;

    /* renamed from: w */
    public BackoffManager f43345w;

    /* renamed from: x */
    public ServiceUnavailableRetryStrategy f43346x;

    /* renamed from: y */
    public Lookup<AuthSchemeProvider> f43347y;

    /* renamed from: z */
    public Lookup<CookieSpecProvider> f43348z;

    /* renamed from: b */
    public static HttpClientBuilder m1454b() {
        return new HttpClientBuilder();
    }

    /* renamed from: a */
    public final HttpClientBuilder m1456a(HttpClientConnectionManager httpClientConnectionManager) {
        this.f43327e = httpClientConnectionManager;
        return this;
    }

    /* renamed from: a */
    public ClientExecChain mo1234a(ClientExecChain clientExecChain) {
        return clientExecChain;
    }

    /* renamed from: b */
    public ClientExecChain m1453b(ClientExecChain clientExecChain) {
        return clientExecChain;
    }

    /* renamed from: a */
    public ClientExecChain m1455a(HttpRequestExecutor httpRequestExecutor, HttpClientConnectionManager httpClientConnectionManager, ConnectionReuseStrategy connectionReuseStrategy, ConnectionKeepAliveStrategy connectionKeepAliveStrategy, HttpProcessor httpProcessor, AuthenticationStrategy authenticationStrategy, AuthenticationStrategy authenticationStrategy2, UserTokenHandler userTokenHandler) {
        return new MainClientExec(httpRequestExecutor, httpClientConnectionManager, connectionReuseStrategy, connectionKeepAliveStrategy, httpProcessor, authenticationStrategy, authenticationStrategy2, userTokenHandler);
    }

    /* renamed from: a */
    public void m1458a(Closeable closeable) {
        if (closeable != null) {
            if (this.f43321Z == null) {
                this.f43321Z = new ArrayList();
            }
            this.f43321Z.add(closeable);
        }
    }

    /* renamed from: a */
    public static String[] m1457a(String str) {
        if (TextUtils.m426b(str)) {
            return null;
        }
        return str.split(" *, *");
    }

    /* renamed from: a */
    public CloseableHttpClient m1459a() {
        PoolingHttpClientConnectionManager poolingHttpClientConnectionManager;
        HttpRoutePlanner httpRoutePlanner;
        ArrayList arrayList;
        final HttpClientConnectionManager httpClientConnectionManager;
        ConnectionBackoffStrategy connectionBackoffStrategy;
        PublicSuffixMatcher publicSuffixMatcher = this.f43323aa;
        if (publicSuffixMatcher == null) {
            publicSuffixMatcher = PublicSuffixMatcherLoader.m1762a();
        }
        PublicSuffixMatcher publicSuffixMatcher2 = publicSuffixMatcher;
        HttpRequestExecutor httpRequestExecutor = this.f43322a;
        if (httpRequestExecutor == null) {
            httpRequestExecutor = new HttpRequestExecutor();
        }
        HttpRequestExecutor httpRequestExecutor2 = httpRequestExecutor;
        HttpClientConnectionManager httpClientConnectionManager2 = this.f43327e;
        if (httpClientConnectionManager2 == null) {
            ConnectionSocketFactory connectionSocketFactory = this.f43325c;
            if (connectionSocketFactory == null) {
                String[] a = this.f43309N ? m1457a(System.getProperty("https.protocols")) : null;
                String[] a2 = this.f43309N ? m1457a(System.getProperty("https.cipherSuites")) : null;
                HostnameVerifier hostnameVerifier = this.f43324b;
                if (hostnameVerifier == null) {
                    hostnameVerifier = new DefaultHostnameVerifier(publicSuffixMatcher2);
                }
                SSLContext sSLContext = this.f43326d;
                if (sSLContext != null) {
                    connectionSocketFactory = new SSLConnectionSocketFactory(sSLContext, a, a2, hostnameVerifier);
                } else if (this.f43309N) {
                    connectionSocketFactory = new SSLConnectionSocketFactory((SSLSocketFactory) SSLSocketFactory.getDefault(), a, a2, hostnameVerifier);
                } else {
                    connectionSocketFactory = new SSLConnectionSocketFactory(SSLContexts.m480a(), hostnameVerifier);
                }
            }
            Registry a3 = RegistryBuilder.m1873b().m1874a("http", PlainConnectionSocketFactory.m1815a()).m1874a("https", connectionSocketFactory).m1875a();
            DnsResolver dnsResolver = this.f43336n;
            long j = this.f43319X;
            TimeUnit timeUnit = this.f43320Y;
            if (timeUnit == null) {
                timeUnit = TimeUnit.MILLISECONDS;
            }
            PoolingHttpClientConnectionManager poolingHttpClientConnectionManager2 = new PoolingHttpClientConnectionManager(a3, null, null, dnsResolver, j, timeUnit);
            SocketConfig socketConfig = this.f43302G;
            if (socketConfig != null) {
                poolingHttpClientConnectionManager2.m1001a(socketConfig);
            }
            ConnectionConfig connectionConfig = this.f43303H;
            if (connectionConfig != null) {
                poolingHttpClientConnectionManager2.m1002a(connectionConfig);
            }
            if (this.f43309N && "true".equalsIgnoreCase(System.getProperty("http.keepAlive", "true"))) {
                int parseInt = Integer.parseInt(System.getProperty("http.maxConnections", "5"));
                poolingHttpClientConnectionManager2.m1008a(parseInt);
                poolingHttpClientConnectionManager2.m990e(parseInt * 2);
            }
            int i = this.f43317V;
            if (i > 0) {
                poolingHttpClientConnectionManager2.m990e(i);
            }
            int i2 = this.f43318W;
            if (i2 > 0) {
                poolingHttpClientConnectionManager2.m1008a(i2);
            }
            poolingHttpClientConnectionManager = poolingHttpClientConnectionManager2;
        } else {
            poolingHttpClientConnectionManager = httpClientConnectionManager2;
        }
        ConnectionReuseStrategy connectionReuseStrategy = this.f43330h;
        if (connectionReuseStrategy == null) {
            if (!this.f43309N) {
                connectionReuseStrategy = DefaultClientConnectionReuseStrategy.f43246b;
            } else if ("true".equalsIgnoreCase(System.getProperty("http.keepAlive", "true"))) {
                connectionReuseStrategy = DefaultClientConnectionReuseStrategy.f43246b;
            } else {
                connectionReuseStrategy = NoConnectionReuseStrategy.f43072a;
            }
        }
        ConnectionReuseStrategy connectionReuseStrategy2 = connectionReuseStrategy;
        ConnectionKeepAliveStrategy connectionKeepAliveStrategy = this.f43331i;
        if (connectionKeepAliveStrategy == null) {
            connectionKeepAliveStrategy = DefaultConnectionKeepAliveStrategy.f43247a;
        }
        ConnectionKeepAliveStrategy connectionKeepAliveStrategy2 = connectionKeepAliveStrategy;
        AuthenticationStrategy authenticationStrategy = this.f43332j;
        if (authenticationStrategy == null) {
            authenticationStrategy = TargetAuthenticationStrategy.f43406e;
        }
        AuthenticationStrategy authenticationStrategy2 = authenticationStrategy;
        AuthenticationStrategy authenticationStrategy3 = this.f43333k;
        if (authenticationStrategy3 == null) {
            authenticationStrategy3 = ProxyAuthenticationStrategy.f43383e;
        }
        AuthenticationStrategy authenticationStrategy4 = authenticationStrategy3;
        UserTokenHandler userTokenHandler = this.f43334l;
        if (userTokenHandler == null) {
            if (!this.f43315T) {
                userTokenHandler = DefaultUserTokenHandler.f43282a;
            } else {
                userTokenHandler = NoopUserTokenHandler.f43382a;
            }
        }
        UserTokenHandler userTokenHandler2 = userTokenHandler;
        String str = this.f43299D;
        if (str == null) {
            if (this.f43309N) {
                str = System.getProperty("http.agent");
            }
            if (str == null && !this.f43316U) {
                str = VersionInfo.m422a("Apache-HttpClient", "org.apache.http.client", getClass());
            }
        }
        String str2 = str;
        ClientExecChain a4 = mo1234a(m1455a(httpRequestExecutor2, poolingHttpClientConnectionManager, connectionReuseStrategy2, connectionKeepAliveStrategy2, new ImmutableHttpProcessor(new RequestTargetHost(), new RequestUserAgent(str2)), authenticationStrategy2, authenticationStrategy4, userTokenHandler2));
        HttpProcessor httpProcessor = this.f43335m;
        if (httpProcessor == null) {
            HttpProcessorBuilder b = HttpProcessorBuilder.m510b();
            LinkedList<HttpRequestInterceptor> linkedList = this.f43337o;
            if (linkedList != null) {
                Iterator<HttpRequestInterceptor> it = linkedList.iterator();
                while (it.hasNext()) {
                    b.m509b(it.next());
                }
            }
            LinkedList<HttpResponseInterceptor> linkedList2 = this.f43339q;
            if (linkedList2 != null) {
                Iterator<HttpResponseInterceptor> it2 = linkedList2.iterator();
                while (it2.hasNext()) {
                    b.m508b(it2.next());
                }
            }
            b.m511a(new RequestDefaultHeaders(this.f43301F), new RequestContent(), new RequestTargetHost(), new RequestClientConnControl(), new RequestUserAgent(str2), new RequestExpectContinue());
            if (!this.f43313R) {
                b.m513a(new RequestAddCookies());
            }
            if (!this.f43312Q) {
                Map<String, InputStreamFactory> map = this.f43296A;
                if (map != null) {
                    ArrayList arrayList2 = new ArrayList(map.keySet());
                    Collections.sort(arrayList2);
                    b.m513a(new RequestAcceptEncoding(arrayList2));
                } else {
                    b.m513a(new RequestAcceptEncoding());
                }
            }
            if (!this.f43314S) {
                b.m513a(new RequestAuthCache());
            }
            if (!this.f43313R) {
                b.m512a(new ResponseProcessCookies());
            }
            if (!this.f43312Q) {
                if (this.f43296A != null) {
                    RegistryBuilder b2 = RegistryBuilder.m1873b();
                    for (Map.Entry<String, InputStreamFactory> entry : this.f43296A.entrySet()) {
                        b2.m1874a(entry.getKey(), entry.getValue());
                    }
                    b.m512a(new ResponseContentEncoding(b2.m1875a()));
                } else {
                    b.m512a(new ResponseContentEncoding());
                }
            }
            LinkedList<HttpRequestInterceptor> linkedList3 = this.f43338p;
            if (linkedList3 != null) {
                Iterator<HttpRequestInterceptor> it3 = linkedList3.iterator();
                while (it3.hasNext()) {
                    b.m505c(it3.next());
                }
            }
            LinkedList<HttpResponseInterceptor> linkedList4 = this.f43340r;
            if (linkedList4 != null) {
                Iterator<HttpResponseInterceptor> it4 = linkedList4.iterator();
                while (it4.hasNext()) {
                    b.m504c(it4.next());
                }
            }
            httpProcessor = b.m514a();
        }
        ServiceUnavailableRetryExec b3 = m1453b(new ProtocolExec(a4, httpProcessor));
        if (!this.f43311P) {
            HttpRequestRetryHandler httpRequestRetryHandler = this.f43341s;
            if (httpRequestRetryHandler == null) {
                httpRequestRetryHandler = DefaultHttpRequestRetryHandler.f43248a;
            }
            b3 = new RetryExec(b3, httpRequestRetryHandler);
        }
        HttpRoutePlanner httpRoutePlanner2 = this.f43342t;
        if (httpRoutePlanner2 == null) {
            SchemePortResolver schemePortResolver = this.f43329g;
            if (schemePortResolver == null) {
                schemePortResolver = DefaultSchemePortResolver.f43695a;
            }
            HttpHost httpHost = this.f43300E;
            if (httpHost != null) {
                httpRoutePlanner = new DefaultProxyRoutePlanner(httpHost, schemePortResolver);
            } else if (this.f43309N) {
                httpRoutePlanner = new SystemDefaultRoutePlanner(schemePortResolver, ProxySelector.getDefault());
            } else {
                httpRoutePlanner = new DefaultRoutePlanner(schemePortResolver);
            }
        } else {
            httpRoutePlanner = httpRoutePlanner2;
        }
        ServiceUnavailableRetryStrategy serviceUnavailableRetryStrategy = this.f43346x;
        if (serviceUnavailableRetryStrategy != null) {
            b3 = new ServiceUnavailableRetryExec(b3, serviceUnavailableRetryStrategy);
        }
        if (!this.f43310O) {
            RedirectStrategy redirectStrategy = this.f43343u;
            if (redirectStrategy == null) {
                redirectStrategy = DefaultRedirectStrategy.f43252a;
            }
            b3 = new RedirectExec(b3, httpRoutePlanner, redirectStrategy);
        }
        BackoffManager backoffManager = this.f43345w;
        if (!(backoffManager == null || (connectionBackoffStrategy = this.f43344v) == null)) {
            b3 = new BackoffStrategyExec(b3, connectionBackoffStrategy, backoffManager);
        }
        Lookup lookup = this.f43347y;
        if (lookup == null) {
            lookup = RegistryBuilder.m1873b().m1874a("Basic", new BasicSchemeFactory()).m1874a("Digest", new DigestSchemeFactory()).m1874a("NTLM", new NTLMSchemeFactory()).m1874a("Negotiate", new SPNegoSchemeFactory()).m1874a("Kerberos", new KerberosSchemeFactory()).m1875a();
        }
        Lookup<CookieSpecProvider> lookup2 = this.f43348z;
        if (lookup2 == null) {
            lookup2 = CookieSpecRegistries.m1499a(publicSuffixMatcher2);
        }
        CookieStore cookieStore = this.f43297B;
        if (cookieStore == null) {
            cookieStore = new BasicCookieStore();
        }
        CredentialsProvider credentialsProvider = this.f43298C;
        if (credentialsProvider == null) {
            if (this.f43309N) {
                credentialsProvider = new SystemDefaultCredentialsProvider();
            } else {
                credentialsProvider = new BasicCredentialsProvider();
            }
        }
        List<Closeable> list = this.f43321Z;
        ArrayList arrayList3 = list != null ? new ArrayList(list) : null;
        if (!this.f43328f) {
            ArrayList arrayList4 = arrayList3 == null ? new ArrayList(1) : arrayList3;
            if (this.f43305J || this.f43306K) {
                long j2 = this.f43307L;
                if (j2 <= 0) {
                    j2 = 10;
                }
                TimeUnit timeUnit2 = this.f43308M;
                if (timeUnit2 == null) {
                    timeUnit2 = TimeUnit.SECONDS;
                }
                httpClientConnectionManager = poolingHttpClientConnectionManager;
                final IdleConnectionEvictor idleConnectionEvictor = new IdleConnectionEvictor(poolingHttpClientConnectionManager, j2, timeUnit2, this.f43307L, this.f43308M);
                arrayList4.add(new Closeable() { // from class: org.apache.http.impl.client.HttpClientBuilder.1
                    @Override // java.io.Closeable, java.lang.AutoCloseable
                    public void close() throws IOException {
                        idleConnectionEvictor.m1451a();
                        try {
                            idleConnectionEvictor.m1450a(1L, TimeUnit.SECONDS);
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                        }
                    }
                });
                idleConnectionEvictor.m1447b();
            } else {
                httpClientConnectionManager = poolingHttpClientConnectionManager;
            }
            arrayList4.add(new Closeable() { // from class: org.apache.http.impl.client.HttpClientBuilder.2
                @Override // java.io.Closeable, java.lang.AutoCloseable
                public void close() throws IOException {
                    httpClientConnectionManager.shutdown();
                }
            });
            arrayList = arrayList4;
        } else {
            httpClientConnectionManager = poolingHttpClientConnectionManager;
            arrayList = arrayList3;
        }
        RequestConfig requestConfig = this.f43304I;
        if (requestConfig == null) {
            requestConfig = RequestConfig.f42630a;
        }
        return new InternalHttpClient(b3, httpClientConnectionManager, httpRoutePlanner, lookup2, lookup, cookieStore, credentialsProvider, requestConfig, arrayList);
    }
}
