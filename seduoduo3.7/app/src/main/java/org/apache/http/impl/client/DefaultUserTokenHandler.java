package org.apache.http.impl.client;

import java.security.Principal;
import javax.net.ssl.SSLSession;
import org.apache.http.HttpConnection;
import org.apache.http.auth.AuthScheme;
import org.apache.http.auth.AuthState;
import org.apache.http.auth.Credentials;
import org.apache.http.client.UserTokenHandler;
import org.apache.http.client.protocol.HttpClientContext;
import org.apache.http.conn.ManagedHttpClientConnection;
import org.apache.http.protocol.HttpContext;

/* loaded from: classes3.dex */
public class DefaultUserTokenHandler implements UserTokenHandler {

    /* renamed from: a */
    public static final DefaultUserTokenHandler f43282a = new DefaultUserTokenHandler();

    @Override // org.apache.http.client.UserTokenHandler
    /* renamed from: a */
    public Object mo1440a(HttpContext httpContext) {
        Principal principal;
        SSLSession D;
        HttpClientContext a = HttpClientContext.m1981a(httpContext);
        AuthState q = a.m1967q();
        if (q != null) {
            principal = m1471a(q);
            if (principal == null) {
                principal = m1471a(a.m1970n());
            }
        } else {
            principal = null;
        }
        if (principal != null) {
            return principal;
        }
        HttpConnection a2 = a.m522a();
        return (!a2.isOpen() || !(a2 instanceof ManagedHttpClientConnection) || (D = ((ManagedHttpClientConnection) a2).mo1040D()) == null) ? principal : D.getLocalPrincipal();
    }

    /* renamed from: a */
    public static Principal m1471a(AuthState authState) {
        Credentials c;
        AuthScheme b = authState.m2088b();
        if (b == null || !b.mo1542b() || !b.mo1532c() || (c = authState.m2087c()) == null) {
            return null;
        }
        return c.mo2077b();
    }
}
