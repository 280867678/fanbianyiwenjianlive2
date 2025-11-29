package org.apache.http.conn.ssl;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.security.auth.x500.X500Principal;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.http.HttpHost;
import org.apache.http.conn.socket.LayeredConnectionSocketFactory;
import org.apache.http.conn.util.PublicSuffixMatcherLoader;
import org.apache.http.protocol.HttpContext;
import org.apache.http.ssl.SSLContexts;
import org.apache.http.util.Args;
import org.apache.http.util.TextUtils;

/* loaded from: classes3.dex */
public class SSLConnectionSocketFactory implements LayeredConnectionSocketFactory {
    @Deprecated

    /* renamed from: a */
    public static final X509HostnameVerifier f42887a = AllowAllHostnameVerifier.f42874c;
    @Deprecated

    /* renamed from: b */
    public static final X509HostnameVerifier f42888b = BrowserCompatHostnameVerifier.f42875c;
    @Deprecated

    /* renamed from: c */
    public static final X509HostnameVerifier f42889c = StrictHostnameVerifier.f42904c;

    /* renamed from: d */
    public static final List<Pattern> f42890d = Collections.unmodifiableList(Arrays.asList(Pattern.compile("^(TLS|SSL)_(NULL|ECDH_anon|DH_anon|DH_anon_EXPORT|DHE_RSA_EXPORT|DHE_DSS_EXPORT|DSS_EXPORT|DH_DSS_EXPORT|DH_RSA_EXPORT|RSA_EXPORT|KRB5_EXPORT)_(.*)", 2), Pattern.compile("^(TLS|SSL)_(.*)_WITH_(NULL|DES_CBC|DES40_CBC|DES_CBC_40|3DES_EDE_CBC|RC4_128|RC4_40|RC2_CBC_40)_(.*)", 2)));

    /* renamed from: e */
    public final Log f42891e;

    /* renamed from: f */
    public final SSLSocketFactory f42892f;

    /* renamed from: g */
    public final HostnameVerifier f42893g;

    /* renamed from: h */
    public final String[] f42894h;

    /* renamed from: i */
    public final String[] f42895i;

    public SSLConnectionSocketFactory(SSLContext sSLContext) {
        this(sSLContext, m1796a());
    }

    /* renamed from: a */
    public static HostnameVerifier m1796a() {
        return new DefaultHostnameVerifier(PublicSuffixMatcherLoader.m1762a());
    }

    /* renamed from: b */
    public static SSLConnectionSocketFactory m1792b() throws SSLInitializationException {
        return new SSLConnectionSocketFactory(SSLContexts.m480a(), m1796a());
    }

    /* renamed from: c */
    public static SSLConnectionSocketFactory m1790c() throws SSLInitializationException {
        return new SSLConnectionSocketFactory((SSLSocketFactory) SSLSocketFactory.getDefault(), m1791b(System.getProperty("https.protocols")), m1791b(System.getProperty("https.cipherSuites")), m1796a());
    }

    /* renamed from: a */
    public void m1794a(SSLSocket sSLSocket) throws IOException {
    }

    @Override // org.apache.http.conn.socket.ConnectionSocketFactory
    public Socket connectSocket(int i, Socket socket, HttpHost httpHost, InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2, HttpContext httpContext) throws IOException {
        Args.m475a(httpHost, "HTTP host");
        Args.m475a(inetSocketAddress, "Remote address");
        if (socket == null) {
            socket = createSocket(httpContext);
        }
        if (inetSocketAddress2 != null) {
            socket.bind(inetSocketAddress2);
        }
        if (i > 0) {
            try {
                if (socket.getSoTimeout() == 0) {
                    socket.setSoTimeout(i);
                }
            } catch (IOException e) {
                try {
                    socket.close();
                } catch (IOException unused) {
                }
                throw e;
            }
        }
        if (this.f42891e.mo2133c()) {
            Log log = this.f42891e;
            log.mo2143a("Connecting socket to " + inetSocketAddress + " with timeout " + i);
        }
        socket.connect(inetSocketAddress, i);
        if (!(socket instanceof SSLSocket)) {
            return createLayeredSocket(socket, httpHost.m2113d(), inetSocketAddress.getPort(), httpContext);
        }
        SSLSocket sSLSocket = (SSLSocket) socket;
        this.f42891e.mo2143a("Starting handshake");
        sSLSocket.startHandshake();
        m1793a(sSLSocket, httpHost.m2113d());
        return socket;
    }

    @Override // org.apache.http.conn.socket.LayeredConnectionSocketFactory
    public Socket createLayeredSocket(Socket socket, String str, int i, HttpContext httpContext) throws IOException {
        SSLSocket sSLSocket = (SSLSocket) this.f42892f.createSocket(socket, str, i, true);
        String[] strArr = this.f42894h;
        if (strArr != null) {
            sSLSocket.setEnabledProtocols(strArr);
        } else {
            String[] enabledProtocols = sSLSocket.getEnabledProtocols();
            ArrayList arrayList = new ArrayList(enabledProtocols.length);
            for (String str2 : enabledProtocols) {
                if (!str2.startsWith(SSLSocketFactory.SSL)) {
                    arrayList.add(str2);
                }
            }
            if (!arrayList.isEmpty()) {
                sSLSocket.setEnabledProtocols((String[]) arrayList.toArray(new String[arrayList.size()]));
            }
        }
        String[] strArr2 = this.f42895i;
        if (strArr2 != null) {
            sSLSocket.setEnabledCipherSuites(strArr2);
        } else {
            String[] enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
            ArrayList arrayList2 = new ArrayList(enabledCipherSuites.length);
            for (String str3 : enabledCipherSuites) {
                if (!m1795a(str3)) {
                    arrayList2.add(str3);
                }
            }
            if (!arrayList2.isEmpty()) {
                sSLSocket.setEnabledCipherSuites((String[]) arrayList2.toArray(new String[arrayList2.size()]));
            }
        }
        if (this.f42891e.mo2133c()) {
            this.f42891e.mo2143a("Enabled protocols: " + Arrays.asList(sSLSocket.getEnabledProtocols()));
            this.f42891e.mo2143a("Enabled cipher suites:" + Arrays.asList(sSLSocket.getEnabledCipherSuites()));
        }
        m1794a(sSLSocket);
        this.f42891e.mo2143a("Starting handshake");
        sSLSocket.startHandshake();
        m1793a(sSLSocket, str);
        return sSLSocket;
    }

    @Override // org.apache.http.conn.socket.ConnectionSocketFactory
    public Socket createSocket(HttpContext httpContext) throws IOException {
        return SocketFactory.getDefault().createSocket();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SSLConnectionSocketFactory(SSLContext sSLContext, HostnameVerifier hostnameVerifier) {
        this(sSLContext.getSocketFactory(), (String[]) null, (String[]) null, hostnameVerifier);
        Args.m475a(sSLContext, "SSL context");
    }

    /* renamed from: a */
    public static boolean m1795a(String str) {
        for (Pattern pattern : f42890d) {
            if (pattern.matcher(str).matches()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public static String[] m1791b(String str) {
        if (TextUtils.m426b(str)) {
            return null;
        }
        return str.split(" *, *");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SSLConnectionSocketFactory(SSLContext sSLContext, String[] strArr, String[] strArr2, HostnameVerifier hostnameVerifier) {
        this(sSLContext.getSocketFactory(), strArr, strArr2, hostnameVerifier);
        Args.m475a(sSLContext, "SSL context");
    }

    public SSLConnectionSocketFactory(SSLSocketFactory sSLSocketFactory, String[] strArr, String[] strArr2, HostnameVerifier hostnameVerifier) {
        this.f42891e = LogFactory.m2191c(SSLConnectionSocketFactory.class);
        Args.m475a(sSLSocketFactory, "SSL socket factory");
        this.f42892f = sSLSocketFactory;
        this.f42894h = strArr;
        this.f42895i = strArr2;
        this.f42893g = hostnameVerifier == null ? m1796a() : hostnameVerifier;
    }

    /* renamed from: a */
    public final void m1793a(SSLSocket sSLSocket, String str) throws IOException {
        try {
            SSLSession session = sSLSocket.getSession();
            if (session == null) {
                sSLSocket.getInputStream().available();
                session = sSLSocket.getSession();
                if (session == null) {
                    sSLSocket.startHandshake();
                    session = sSLSocket.getSession();
                }
            }
            if (session != null) {
                if (this.f42891e.mo2133c()) {
                    this.f42891e.mo2143a("Secure session established");
                    Log log = this.f42891e;
                    log.mo2143a(" negotiated protocol: " + session.getProtocol());
                    Log log2 = this.f42891e;
                    log2.mo2143a(" negotiated cipher suite: " + session.getCipherSuite());
                    try {
                        X509Certificate x509Certificate = (X509Certificate) session.getPeerCertificates()[0];
                        X500Principal subjectX500Principal = x509Certificate.getSubjectX500Principal();
                        Log log3 = this.f42891e;
                        log3.mo2143a(" peer principal: " + subjectX500Principal.toString());
                        Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
                        if (subjectAlternativeNames != null) {
                            ArrayList arrayList = new ArrayList();
                            for (List<?> list : subjectAlternativeNames) {
                                if (!list.isEmpty()) {
                                    arrayList.add((String) list.get(1));
                                }
                            }
                            Log log4 = this.f42891e;
                            log4.mo2143a(" peer alternative names: " + arrayList);
                        }
                        X500Principal issuerX500Principal = x509Certificate.getIssuerX500Principal();
                        Log log5 = this.f42891e;
                        log5.mo2143a(" issuer principal: " + issuerX500Principal.toString());
                        Collection<List<?>> issuerAlternativeNames = x509Certificate.getIssuerAlternativeNames();
                        if (issuerAlternativeNames != null) {
                            ArrayList arrayList2 = new ArrayList();
                            for (List<?> list2 : issuerAlternativeNames) {
                                if (!list2.isEmpty()) {
                                    arrayList2.add((String) list2.get(1));
                                }
                            }
                            Log log6 = this.f42891e;
                            log6.mo2143a(" issuer alternative names: " + arrayList2);
                        }
                    } catch (Exception unused) {
                    }
                }
                if (!this.f42893g.verify(str, session)) {
                    List<SubjectName> a = DefaultHostnameVerifier.m1802a((X509Certificate) session.getPeerCertificates()[0]);
                    throw new SSLPeerUnverifiedException("Certificate for <" + str + "> doesn't match any of the subject alternative names: " + a);
                }
                return;
            }
            throw new SSLHandshakeException("SSL session not available");
        } catch (IOException e) {
            try {
                sSLSocket.close();
            } catch (Exception unused2) {
            }
            throw e;
        }
    }
}
