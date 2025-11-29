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
    private final List<ConnectionSpec> f33286a;

    /* renamed from: b */
    private int f33287b = 0;

    /* renamed from: c */
    private boolean f33288c;

    /* renamed from: d */
    private boolean f33289d;

    public ConnectionSpecSelector(List<ConnectionSpec> list) {
        this.f33286a = list;
    }

    /* renamed from: a */
    public ConnectionSpec m1552a(SSLSocket sSLSocket) throws IOException {
        ConnectionSpec lVar;
        int i = this.f33287b;
        int size = this.f33286a.size();
        while (true) {
            if (i >= size) {
                lVar = null;
                break;
            }
            lVar = this.f33286a.get(i);
            if (lVar.m1171a(sSLSocket)) {
                this.f33287b = i + 1;
                break;
            }
            i++;
        }
        if (lVar != null) {
            this.f33288c = m1551b(sSLSocket);
            Internal.f33127a.mo872a(lVar, sSLSocket, this.f33289d);
            return lVar;
        }
        throw new UnknownServiceException("Unable to find acceptable protocols. isFallback=" + this.f33289d + ", modes=" + this.f33286a + ", supported protocols=" + Arrays.toString(sSLSocket.getEnabledProtocols()));
    }

    /* renamed from: a */
    public boolean m1553a(IOException iOException) {
        this.f33289d = true;
        if (!this.f33288c || (iOException instanceof ProtocolException) || (iOException instanceof InterruptedIOException)) {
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
        for (int i = this.f33287b; i < this.f33286a.size(); i++) {
            if (this.f33286a.get(i).m1171a(sSLSocket)) {
                return true;
            }
        }
        return false;
    }
}
