package p451h.p452k0.p456f;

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
import p426f.p440x.p442c.C7603l;
import p451h.C7888l;

/* renamed from: h.k0.f.b */
/* loaded from: classes2.dex */
public final class C7719b {

    /* renamed from: a */
    private int f30435a;

    /* renamed from: b */
    private boolean f30436b;

    /* renamed from: c */
    private boolean f30437c;

    /* renamed from: d */
    private final List<C7888l> f30438d;

    public C7719b(List<C7888l> list) {
        C7603l.m1980e(list, "connectionSpecs");
        this.f30438d = list;
    }

    /* renamed from: c */
    private final boolean m1473c(SSLSocket sSLSocket) {
        int size = this.f30438d.size();
        for (int i = this.f30435a; i < size; i++) {
            if (this.f30438d.get(i).m906e(sSLSocket)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public final C7888l m1475a(SSLSocket sSLSocket) {
        C7888l c7888l;
        C7603l.m1980e(sSLSocket, "sslSocket");
        int i = this.f30435a;
        int size = this.f30438d.size();
        while (true) {
            if (i >= size) {
                c7888l = null;
                break;
            }
            c7888l = this.f30438d.get(i);
            i++;
            if (c7888l.m906e(sSLSocket)) {
                this.f30435a = i;
                break;
            }
        }
        if (c7888l != null) {
            this.f30436b = m1473c(sSLSocket);
            c7888l.m908c(sSLSocket, this.f30437c);
            return c7888l;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Unable to find acceptable protocols. isFallback=");
        sb.append(this.f30437c);
        sb.append(',');
        sb.append(" modes=");
        sb.append(this.f30438d);
        sb.append(',');
        sb.append(" supported protocols=");
        String[] enabledProtocols = sSLSocket.getEnabledProtocols();
        C7603l.m1982c(enabledProtocols);
        String arrays = Arrays.toString(enabledProtocols);
        C7603l.m1981d(arrays, "java.util.Arrays.toString(this)");
        sb.append(arrays);
        throw new UnknownServiceException(sb.toString());
    }

    /* renamed from: b */
    public final boolean m1474b(IOException iOException) {
        C7603l.m1980e(iOException, "e");
        this.f30437c = true;
        return this.f30436b && !(iOException instanceof ProtocolException) && !(iOException instanceof InterruptedIOException) && (!(iOException instanceof SSLHandshakeException) || !(iOException.getCause() instanceof CertificateException)) && !(iOException instanceof SSLPeerUnverifiedException) && (iOException instanceof SSLException);
    }
}
