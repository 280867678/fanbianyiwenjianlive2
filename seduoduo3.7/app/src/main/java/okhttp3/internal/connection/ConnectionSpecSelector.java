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
import javax.net.ssl.SSLSocket;
import okhttp3.ConnectionSpec;
import okhttp3.internal.Internal;

/* loaded from: classes3.dex */
public final class ConnectionSpecSelector {

    /* renamed from: a */
    public final List<ConnectionSpec> f41779a;

    /* renamed from: b */
    public int f41780b = 0;

    /* renamed from: c */
    public boolean f41781c;

    /* renamed from: d */
    public boolean f41782d;

    public ConnectionSpecSelector(List<ConnectionSpec> list) {
        this.f41779a = list;
    }

    /* renamed from: a */
    public ConnectionSpec m2979a(SSLSocket sSLSocket) throws IOException {
        ConnectionSpec connectionSpec;
        int i = this.f41780b;
        int size = this.f41779a.size();
        while (true) {
            if (i >= size) {
                connectionSpec = null;
                break;
            }
            connectionSpec = this.f41779a.get(i);
            if (connectionSpec.m3379a(sSLSocket)) {
                this.f41780b = i + 1;
                break;
            }
            i++;
        }
        if (connectionSpec != null) {
            this.f41781c = m2978b(sSLSocket);
            Internal.f41690a.mo3080a(connectionSpec, sSLSocket, this.f41782d);
            return connectionSpec;
        }
        throw new UnknownServiceException("Unable to find acceptable protocols. isFallback=" + this.f41782d + ", modes=" + this.f41779a + ", supported protocols=" + Arrays.toString(sSLSocket.getEnabledProtocols()));
    }

    /* renamed from: b */
    public final boolean m2978b(SSLSocket sSLSocket) {
        for (int i = this.f41780b; i < this.f41779a.size(); i++) {
            if (this.f41779a.get(i).m3379a(sSLSocket)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public boolean m2980a(IOException iOException) {
        this.f41782d = true;
        if (!this.f41781c || (iOException instanceof ProtocolException) || (iOException instanceof InterruptedIOException)) {
            return false;
        }
        if ((!(iOException instanceof SSLHandshakeException) || !(iOException.getCause() instanceof CertificateException)) && !(iOException instanceof SSLPeerUnverifiedException)) {
            return iOException instanceof SSLException;
        }
        return false;
    }
}
