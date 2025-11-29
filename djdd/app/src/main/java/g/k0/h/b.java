package g.k0.h;

import g.k0.a;
import g.l;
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

/* compiled from: ConnectionSpecSelector.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private final List<l> f11964a;

    /* renamed from: b  reason: collision with root package name */
    private int f11965b = 0;

    /* renamed from: c  reason: collision with root package name */
    private boolean f11966c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f11967d;

    public b(List<l> list) {
        this.f11964a = list;
    }

    private boolean b(SSLSocket sSLSocket) {
        for (int i2 = this.f11965b; i2 < this.f11964a.size(); i2++) {
            if (this.f11964a.get(i2).a(sSLSocket)) {
                return true;
            }
        }
        return false;
    }

    public l a(SSLSocket sSLSocket) throws IOException {
        l lVar;
        int i2 = this.f11965b;
        int size = this.f11964a.size();
        while (true) {
            if (i2 >= size) {
                lVar = null;
                break;
            }
            lVar = this.f11964a.get(i2);
            if (lVar.a(sSLSocket)) {
                this.f11965b = i2 + 1;
                break;
            }
            i2++;
        }
        if (lVar != null) {
            this.f11966c = b(sSLSocket);
            a.instance.a(lVar, sSLSocket, this.f11967d);
            return lVar;
        }
        throw new UnknownServiceException("Unable to find acceptable protocols. isFallback=" + this.f11967d + ", modes=" + this.f11964a + ", supported protocols=" + Arrays.toString(sSLSocket.getEnabledProtocols()));
    }

    public boolean a(IOException iOException) {
        this.f11967d = true;
        if (!this.f11966c || (iOException instanceof ProtocolException) || (iOException instanceof InterruptedIOException)) {
            return false;
        }
        boolean z = iOException instanceof SSLHandshakeException;
        if ((!z || !(iOException.getCause() instanceof CertificateException)) && !(iOException instanceof SSLPeerUnverifiedException)) {
            return z || (iOException instanceof SSLProtocolException) || (iOException instanceof SSLException);
        }
        return false;
    }
}
