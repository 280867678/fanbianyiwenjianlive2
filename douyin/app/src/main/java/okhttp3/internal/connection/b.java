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
import okhttp3.i0.a;
import okhttp3.l;

/* compiled from: ConnectionSpecSelector.java */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private final List<l> f10443a;

    /* renamed from: b  reason: collision with root package name */
    private int f10444b = 0;

    /* renamed from: c  reason: collision with root package name */
    private boolean f10445c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f10446d;

    public b(List<l> list) {
        this.f10443a = list;
    }

    private boolean b(SSLSocket sSLSocket) {
        for (int i = this.f10444b; i < this.f10443a.size(); i++) {
            if (this.f10443a.get(i).a(sSLSocket)) {
                return true;
            }
        }
        return false;
    }

    public l a(SSLSocket sSLSocket) throws IOException {
        l lVar;
        int i = this.f10444b;
        int size = this.f10443a.size();
        while (true) {
            if (i >= size) {
                lVar = null;
                break;
            }
            lVar = this.f10443a.get(i);
            if (lVar.a(sSLSocket)) {
                this.f10444b = i + 1;
                break;
            }
            i++;
        }
        if (lVar != null) {
            this.f10445c = b(sSLSocket);
            a.f10347a.a(lVar, sSLSocket, this.f10446d);
            return lVar;
        }
        throw new UnknownServiceException("Unable to find acceptable protocols. isFallback=" + this.f10446d + ", modes=" + this.f10443a + ", supported protocols=" + Arrays.toString(sSLSocket.getEnabledProtocols()));
    }

    public boolean a(IOException iOException) {
        this.f10446d = true;
        if (!this.f10445c || (iOException instanceof ProtocolException) || (iOException instanceof InterruptedIOException)) {
            return false;
        }
        boolean z = iOException instanceof SSLHandshakeException;
        if ((!z || !(iOException.getCause() instanceof CertificateException)) && !(iOException instanceof SSLPeerUnverifiedException)) {
            return z || (iOException instanceof SSLProtocolException) || (iOException instanceof SSLException);
        }
        return false;
    }
}
