package p446h.p447i0.p451f;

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
import p421f.p435x.p437c.C7261l;
import p446h.C7524l;

/* renamed from: h.i0.f.b */
/* loaded from: classes2.dex */
public final class C7372b {

    /* renamed from: a */
    private int f29675a;

    /* renamed from: b */
    private boolean f29676b;

    /* renamed from: c */
    private boolean f29677c;

    /* renamed from: d */
    private final List<C7524l> f29678d;

    public C7372b(List<C7524l> list) {
        C7261l.m1863e(list, "connectionSpecs");
        this.f29678d = list;
    }

    /* renamed from: c */
    private final boolean m1371c(SSLSocket sSLSocket) {
        int size = this.f29678d.size();
        for (int i = this.f29675a; i < size; i++) {
            if (this.f29678d.get(i).m858e(sSLSocket)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public final C7524l m1373a(SSLSocket sSLSocket) {
        C7524l c7524l;
        C7261l.m1863e(sSLSocket, "sslSocket");
        int i = this.f29675a;
        int size = this.f29678d.size();
        while (true) {
            if (i >= size) {
                c7524l = null;
                break;
            }
            c7524l = this.f29678d.get(i);
            i++;
            if (c7524l.m858e(sSLSocket)) {
                this.f29675a = i;
                break;
            }
        }
        if (c7524l != null) {
            this.f29676b = m1371c(sSLSocket);
            c7524l.m860c(sSLSocket, this.f29677c);
            return c7524l;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Unable to find acceptable protocols. isFallback=");
        sb.append(this.f29677c);
        sb.append(',');
        sb.append(" modes=");
        sb.append(this.f29678d);
        sb.append(',');
        sb.append(" supported protocols=");
        String[] enabledProtocols = sSLSocket.getEnabledProtocols();
        C7261l.m1865c(enabledProtocols);
        String arrays = Arrays.toString(enabledProtocols);
        C7261l.m1864d(arrays, "java.util.Arrays.toString(this)");
        sb.append(arrays);
        throw new UnknownServiceException(sb.toString());
    }

    /* renamed from: b */
    public final boolean m1372b(IOException iOException) {
        C7261l.m1863e(iOException, "e");
        this.f29677c = true;
        return this.f29676b && !(iOException instanceof ProtocolException) && !(iOException instanceof InterruptedIOException) && (!(iOException instanceof SSLHandshakeException) || !(iOException.getCause() instanceof CertificateException)) && !(iOException instanceof SSLPeerUnverifiedException) && (iOException instanceof SSLException);
    }
}
