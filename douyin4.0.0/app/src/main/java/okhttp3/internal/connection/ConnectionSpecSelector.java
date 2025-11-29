package okhttp3.internal.connection;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.UnknownServiceException;
import java.security.cert.CertificateException;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLProtocolException;
import javax.net.ssl.SSLSocket;
import okhttp3.ConnectionSpec;
import okhttp3.internal.Internal;

/* renamed from: okhttp3.internal.connection.b */
/* loaded from: classes2.dex */
public final class ConnectionSpecSelector {

    /* renamed from: a */
    private final List<ConnectionSpec> f36804a;

    /* renamed from: b */
    private int f36805b = 0;

    /* renamed from: c */
    private boolean f36806c;

    /* renamed from: d */
    private boolean f36807d;

    public ConnectionSpecSelector(List<ConnectionSpec> list) {
        this.f36804a = list;
    }

    /* renamed from: a */
    public ConnectionSpec m1552a(SSLSocket sSLSocket) throws IOException {
        ConnectionSpec lVar;
        int i = this.f36805b;
        int size = this.f36804a.size();
        while (true) {
            if (i >= size) {
                lVar = null;
                break;
            }
            lVar = this.f36804a.get(i);
            if (lVar.m1171a(sSLSocket)) {
                this.f36805b = i + 1;
                break;
            }
            i++;
        }
        if (lVar != null) {
            this.f36806c = m1551b(sSLSocket);
            Internal.f36645a.mo872a(lVar, sSLSocket, this.f36807d);
            return lVar;
        }
        throw new UnknownServiceException("Unable to find acceptable protocols. isFallback=" + this.f36807d + ", modes=" + this.f36804a + ", supported protocols=" + Arrays.toString(sSLSocket.getEnabledProtocols()));
    }

    /* renamed from: a */
    public boolean m1553a(IOException iOException) {
        this.f36807d = true;
        if (!this.f36806c || (iOException instanceof ProtocolException) || (iOException instanceof InterruptedIOException)) {
            return false;
        }
        boolean z = iOException instanceof SSLHandshakeException;
        if ((!z || !(iOException.getCause() instanceof CertificateException)) && !(iOException instanceof SSLPeerUnverifiedException)) {
            return z || (iOException instanceof SSLProtocolException) || (iOException instanceof SSLException);
        }
        return false;
    }

    /* renamed from: b */
    private boolean m1551b(SSLSocket sSLSocket) {
        for (int i = this.f36805b; i < this.f36804a.size(); i++) {
            if (this.f36804a.get(i).m1171a(sSLSocket)) {
                return true;
            }
        }
        return false;
    }
}
