package p448h.p449i0.p453f;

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
import p423f.p437x.p439c.C7234l;
import p448h.C7497l;

/* renamed from: h.i0.f.b */
/* loaded from: classes2.dex */
public final class C7345b {

    /* renamed from: a */
    private int f26826a;

    /* renamed from: b */
    private boolean f26827b;

    /* renamed from: c */
    private boolean f26828c;

    /* renamed from: d */
    private final List<C7497l> f26829d;

    public C7345b(List<C7497l> list) {
        C7234l.m30617e(list, "connectionSpecs");
        this.f26829d = list;
    }

    /* renamed from: c */
    private final boolean m31152c(SSLSocket sSLSocket) {
        int size = this.f26829d.size();
        for (int i = this.f26826a; i < size; i++) {
            if (this.f26829d.get(i).mo25806e(sSLSocket)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public final C7497l mo25417a(SSLSocket sSLSocket) {
        C7497l c7497l;
        C7234l.m30617e(sSLSocket, "sslSocket");
        int i = this.f26826a;
        int size = this.f26829d.size();
        while (true) {
            if (i >= size) {
                c7497l = null;
                break;
            }
            c7497l = this.f26829d.get(i);
            i++;
            if (c7497l.mo25806e(sSLSocket)) {
                this.f26826a = i;
                break;
            }
        }
        if (c7497l != null) {
            this.f26827b = m31152c(sSLSocket);
            c7497l.mo25804c(sSLSocket, this.f26828c);
            return c7497l;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Unable to find acceptable protocols. isFallback=");
        sb.append(this.f26828c);
        sb.append(',');
        sb.append(" modes=");
        sb.append(this.f26829d);
        sb.append(',');
        sb.append(" supported protocols=");
        String[] enabledProtocols = sSLSocket.getEnabledProtocols();
        C7234l.m30615c(enabledProtocols);
        String arrays = Arrays.toString(enabledProtocols);
        C7234l.m30616d(arrays, "java.util.Arrays.toString(this)");
        sb.append(arrays);
        throw new UnknownServiceException(sb.toString());
    }

    /* renamed from: b */
    public final boolean mo25418b(IOException iOException) {
        C7234l.m30617e(iOException, "e");
        this.f26828c = true;
        return this.f26827b && !(iOException instanceof ProtocolException) && !(iOException instanceof InterruptedIOException) && (!(iOException instanceof SSLHandshakeException) || !(iOException.getCause() instanceof CertificateException)) && !(iOException instanceof SSLPeerUnverifiedException) && (iOException instanceof SSLException);
    }
}
