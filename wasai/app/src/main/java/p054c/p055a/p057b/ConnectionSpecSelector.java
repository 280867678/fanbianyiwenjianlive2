package p054c.p055a.p057b;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.UnknownServiceException;
import java.security.cert.CertificateException;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLProtocolException;
import javax.net.ssl.SSLSocket;
import p054c.ConnectionSpec;
import p054c.p055a.Internal;

/* renamed from: c.a.b.b */
/* loaded from: classes.dex */
public final class ConnectionSpecSelector {

    /* renamed from: a */
    private final List<ConnectionSpec> f4474a;

    /* renamed from: b */
    private int f4475b = 0;

    /* renamed from: c */
    private boolean f4476c;

    /* renamed from: d */
    private boolean f4477d;

    public ConnectionSpecSelector(List<ConnectionSpec> list) {
        this.f4474a = list;
    }

    /* renamed from: a */
    public ConnectionSpec m21534a(SSLSocket sSLSocket) throws IOException {
        ConnectionSpec kVar;
        int i = this.f4475b;
        int size = this.f4474a.size();
        while (true) {
            if (i >= size) {
                kVar = null;
                break;
            }
            kVar = this.f4474a.get(i);
            if (kVar.m21094a(sSLSocket)) {
                this.f4475b = i + 1;
                break;
            }
            i++;
        }
        if (kVar != null) {
            this.f4476c = m21533b(sSLSocket);
            Internal.f4425a.mo20921a(kVar, sSLSocket, this.f4477d);
            return kVar;
        }
        throw new UnknownServiceException("Unable to find acceptable protocols. isFallback=" + this.f4477d + ", modes=" + this.f4474a + ", supported protocols=" + Arrays.toString(sSLSocket.getEnabledProtocols()));
    }

    /* renamed from: a */
    public boolean m21535a(IOException iOException) {
        this.f4477d = true;
        if (!this.f4476c || (iOException instanceof ProtocolException) || (iOException instanceof InterruptedIOException)) {
            return false;
        }
        boolean z = iOException instanceof SSLHandshakeException;
        if ((!z || !(iOException.getCause() instanceof CertificateException)) && !(iOException instanceof SSLPeerUnverifiedException)) {
            return z || (iOException instanceof SSLProtocolException);
        }
        return false;
    }

    /* renamed from: b */
    private boolean m21533b(SSLSocket sSLSocket) {
        for (int i = this.f4475b; i < this.f4474a.size(); i++) {
            if (this.f4474a.get(i).m21094a(sSLSocket)) {
                return true;
            }
        }
        return false;
    }
}
