package org.apache.http.impl.auth;

import java.net.InetAddress;
import java.net.UnknownHostException;
import org.apache.commons.codec.binary.Base64;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.http.Header;
import org.apache.http.HttpHost;
import org.apache.http.HttpRequest;
import org.apache.http.auth.AuthenticationException;
import org.apache.http.auth.Credentials;
import org.apache.http.auth.InvalidCredentialsException;
import org.apache.http.auth.KerberosCredentials;
import org.apache.http.auth.MalformedChallengeException;
import org.apache.http.conn.routing.HttpRoute;
import org.apache.http.message.BufferedHeader;
import org.apache.http.protocol.HttpContext;
import org.apache.http.util.Args;
import org.apache.http.util.CharArrayBuffer;
import org.ietf.jgss.GSSContext;
import org.ietf.jgss.GSSCredential;
import org.ietf.jgss.GSSException;
import org.ietf.jgss.GSSManager;
import org.ietf.jgss.GSSName;
import org.ietf.jgss.Oid;

/* loaded from: classes3.dex */
public abstract class GGSSchemeBase extends AuthSchemeBase {

    /* renamed from: b */
    public final Log f43088b;

    /* renamed from: c */
    public final Base64 f43089c;

    /* renamed from: d */
    public final boolean f43090d;

    /* renamed from: e */
    public final boolean f43091e;

    /* renamed from: f */
    public State f43092f;

    /* renamed from: g */
    public byte[] f43093g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: org.apache.http.impl.auth.GGSSchemeBase$1 */
    /* loaded from: classes3.dex */
    public static /* synthetic */ class C53141 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f43094a = new int[State.values().length];

        static {
            try {
                f43094a[State.UNINITIATED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f43094a[State.FAILED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f43094a[State.CHALLENGE_RECEIVED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f43094a[State.TOKEN_GENERATED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public enum State {
        UNINITIATED,
        CHALLENGE_RECEIVED,
        TOKEN_GENERATED,
        FAILED
    }

    public GGSSchemeBase(boolean z, boolean z2) {
        this.f43088b = LogFactory.m2191c(getClass());
        this.f43089c = new Base64(0);
        this.f43090d = z;
        this.f43091e = z2;
        this.f43092f = State.UNINITIATED;
    }

    @Deprecated
    /* renamed from: a */
    public byte[] mo1534a(byte[] bArr, String str) throws GSSException {
        return null;
    }

    /* renamed from: a */
    public byte[] m1648a(byte[] bArr, Oid oid, String str, Credentials credentials) throws GSSException {
        GSSManager g = m1647g();
        GSSContext a = m1649a(g, oid, g.createName("HTTP@" + str, GSSName.NT_HOSTBASED_SERVICE), credentials instanceof KerberosCredentials ? ((KerberosCredentials) credentials).m2083c() : null);
        return bArr != null ? a.initSecContext(bArr, 0, bArr.length) : a.initSecContext(new byte[0], 0, 0);
    }

    @Override // org.apache.http.auth.AuthScheme
    /* renamed from: b */
    public boolean mo1542b() {
        State state = this.f43092f;
        return state == State.TOKEN_GENERATED || state == State.FAILED;
    }

    /* renamed from: g */
    public GSSManager m1647g() {
        return GSSManager.getInstance();
    }

    public GGSSchemeBase(boolean z) {
        this(z, true);
    }

    /* renamed from: a */
    public GSSContext m1649a(GSSManager gSSManager, Oid oid, GSSName gSSName, GSSCredential gSSCredential) throws GSSException {
        GSSContext createContext = gSSManager.createContext(gSSName.canonicalize(oid), oid, gSSCredential, 0);
        createContext.requestMutualAuth(true);
        return createContext;
    }

    public GGSSchemeBase() {
        this(true, true);
    }

    /* renamed from: a */
    public byte[] mo1533a(byte[] bArr, String str, Credentials credentials) throws GSSException {
        return mo1534a(bArr, str);
    }

    @Override // org.apache.http.auth.AuthScheme
    @Deprecated
    /* renamed from: a */
    public Header mo1541a(Credentials credentials, HttpRequest httpRequest) throws AuthenticationException {
        return mo1535a(credentials, httpRequest, (HttpContext) null);
    }

    @Override // org.apache.http.impl.auth.AuthSchemeBase, org.apache.http.auth.ContextAwareAuthScheme
    /* renamed from: a */
    public Header mo1535a(Credentials credentials, HttpRequest httpRequest, HttpContext httpContext) throws AuthenticationException {
        HttpHost httpHost;
        Args.m475a(httpRequest, "HTTP request");
        int i = C53141.f43094a[this.f43092f.ordinal()];
        if (i == 1) {
            throw new AuthenticationException(mo1530e() + " authentication has not been initiated");
        } else if (i != 2) {
            if (i == 3) {
                try {
                    HttpRoute httpRoute = (HttpRoute) httpContext.getAttribute("http.route");
                    if (httpRoute != null) {
                        if (m1656f()) {
                            httpHost = httpRoute.mo1831d();
                            if (httpHost == null) {
                                httpHost = httpRoute.mo1830e();
                            }
                        } else {
                            httpHost = httpRoute.mo1830e();
                        }
                        String d = httpHost.m2113d();
                        if (this.f43091e) {
                            try {
                                d = m1650a(d);
                            } catch (UnknownHostException unused) {
                            }
                        }
                        if (!this.f43090d) {
                            d = d + ":" + httpHost.m2112e();
                        }
                        if (this.f43088b.mo2133c()) {
                            this.f43088b.mo2143a("init " + d);
                        }
                        this.f43093g = mo1533a(this.f43093g, d, credentials);
                        this.f43092f = State.TOKEN_GENERATED;
                    } else {
                        throw new AuthenticationException("Connection route is not available");
                    }
                } catch (GSSException e) {
                    this.f43092f = State.FAILED;
                    if (e.getMajor() == 9 || e.getMajor() == 8) {
                        throw new InvalidCredentialsException(e.getMessage(), e);
                    } else if (e.getMajor() == 13) {
                        throw new InvalidCredentialsException(e.getMessage(), e);
                    } else if (e.getMajor() == 10 || e.getMajor() == 19 || e.getMajor() == 20) {
                        throw new AuthenticationException(e.getMessage(), e);
                    } else {
                        throw new AuthenticationException(e.getMessage());
                    }
                }
            } else if (i != 4) {
                throw new IllegalStateException("Illegal state: " + this.f43092f);
            }
            String str = new String(this.f43089c.m2394c(this.f43093g));
            if (this.f43088b.mo2133c()) {
                this.f43088b.mo2143a("Sending response '" + str + "' back to the auth server");
            }
            CharArrayBuffer charArrayBuffer = new CharArrayBuffer(32);
            if (m1656f()) {
                charArrayBuffer.m450a("Proxy-Authorization");
            } else {
                charArrayBuffer.m450a("Authorization");
            }
            charArrayBuffer.m450a(": Negotiate ");
            charArrayBuffer.m450a(str);
            return new BufferedHeader(charArrayBuffer);
        } else {
            throw new AuthenticationException(mo1530e() + " authentication has failed");
        }
    }

    @Override // org.apache.http.impl.auth.AuthSchemeBase
    /* renamed from: a */
    public void mo1538a(CharArrayBuffer charArrayBuffer, int i, int i2) throws MalformedChallengeException {
        String b = charArrayBuffer.m443b(i, i2);
        if (this.f43088b.mo2133c()) {
            Log log = this.f43088b;
            log.mo2143a("Received challenge '" + b + "' from the auth server");
        }
        if (this.f43092f == State.UNINITIATED) {
            this.f43093g = Base64.m2408e(b.getBytes());
            this.f43092f = State.CHALLENGE_RECEIVED;
            return;
        }
        this.f43088b.mo2143a("Authentication already attempted");
        this.f43092f = State.FAILED;
    }

    /* renamed from: a */
    public final String m1650a(String str) throws UnknownHostException {
        InetAddress byName = InetAddress.getByName(str);
        String canonicalHostName = byName.getCanonicalHostName();
        return byName.getHostAddress().contentEquals(canonicalHostName) ? str : canonicalHostName;
    }
}
