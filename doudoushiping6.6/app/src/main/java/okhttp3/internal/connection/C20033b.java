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
import okhttp3.C20135l;
import okhttp3.internal.AbstractC20008a;

/* renamed from: okhttp3.internal.connection.b */
/* loaded from: classes3.dex */
public final class C20033b {

    /* renamed from: a */
    private final List<C20135l> f61716a;

    /* renamed from: b */
    private int f61717b = 0;

    /* renamed from: c */
    private boolean f61718c;

    /* renamed from: d */
    private boolean f61719d;

    public C20033b(List<C20135l> list) {
        this.f61716a = list;
    }

    /* renamed from: a */
    public C20135l m8290a(SSLSocket sSLSocket) throws IOException {
        C20135l lVar;
        int i = this.f61717b;
        int size = this.f61716a.size();
        while (true) {
            if (i >= size) {
                lVar = null;
                break;
            }
            lVar = this.f61716a.get(i);
            if (lVar.m7861a(sSLSocket)) {
                this.f61717b = i + 1;
                break;
            }
            i++;
        }
        if (lVar != null) {
            this.f61718c = m8289b(sSLSocket);
            AbstractC20008a.f61594a.mo7560a(lVar, sSLSocket, this.f61719d);
            return lVar;
        }
        throw new UnknownServiceException("Unable to find acceptable protocols. isFallback=" + this.f61719d + ", modes=" + this.f61716a + ", supported protocols=" + Arrays.toString(sSLSocket.getEnabledProtocols()));
    }

    /* renamed from: a */
    public boolean m8291a(IOException iOException) {
        this.f61719d = true;
        if (!this.f61718c || (iOException instanceof ProtocolException) || (iOException instanceof InterruptedIOException)) {
            return false;
        }
        boolean z = iOException instanceof SSLHandshakeException;
        if ((!z || !(iOException.getCause() instanceof CertificateException)) && !(iOException instanceof SSLPeerUnverifiedException)) {
            return z || (iOException instanceof SSLProtocolException) || (iOException instanceof SSLException);
        }
        return false;
    }

    /* renamed from: b */
    private boolean m8289b(SSLSocket sSLSocket) {
        for (int i = this.f61717b; i < this.f61716a.size(); i++) {
            if (this.f61716a.get(i).m7861a(sSLSocket)) {
                return true;
            }
        }
        return false;
    }
}
