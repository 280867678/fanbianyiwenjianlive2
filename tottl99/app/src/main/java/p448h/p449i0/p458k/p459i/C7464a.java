package p448h.p449i0.p458k.p459i;

import android.annotation.SuppressLint;
import android.net.ssl.SSLSockets;
import android.os.Build;
import java.io.IOException;
import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;
import p448h.EnumC7271b0;
import p448h.p449i0.p458k.C7462h;

@SuppressLint({"NewApi"})
/* renamed from: h.i0.k.i.a */
/* loaded from: classes2.dex */
public final class C7464a implements AbstractC7484k {

    /* renamed from: a */
    public static final C7465a f27233a = new C7465a(null);

    /* renamed from: h.i0.k.i.a$a */
    /* loaded from: classes2.dex */
    public static final class C7465a {
        private C7465a() {
        }

        public /* synthetic */ C7465a(C7229g c7229g) {
            this();
        }

        /* renamed from: a */
        public final AbstractC7484k mo25772a() {
            if (mo25773b()) {
                return new C7464a();
            }
            return null;
        }

        /* renamed from: b */
        public final boolean mo25773b() {
            return C7462h.f27232c.mo25767h() && Build.VERSION.SDK_INT >= 29;
        }
    }

    @Override // p448h.p449i0.p458k.p459i.AbstractC7484k
    /* renamed from: a */
    public boolean mo25768a(SSLSocket sSLSocket) {
        C7234l.m30617e(sSLSocket, "sslSocket");
        return SSLSockets.isSupportedSocket(sSLSocket);
    }

    @Override // p448h.p449i0.p458k.p459i.AbstractC7484k
    /* renamed from: b */
    public boolean mo25769b() {
        return f27233a.mo25773b();
    }

    @Override // p448h.p449i0.p458k.p459i.AbstractC7484k
    @SuppressLint({"NewApi"})
    /* renamed from: c */
    public String mo25770c(SSLSocket sSLSocket) {
        C7234l.m30617e(sSLSocket, "sslSocket");
        String applicationProtocol = sSLSocket.getApplicationProtocol();
        if (applicationProtocol != null && (applicationProtocol.hashCode() != 0 || !applicationProtocol.equals(""))) {
            return applicationProtocol;
        }
        return null;
    }

    @Override // p448h.p449i0.p458k.p459i.AbstractC7484k
    @SuppressLint({"NewApi"})
    /* renamed from: d */
    public void mo25771d(SSLSocket sSLSocket, String str, List<? extends EnumC7271b0> list) {
        C7234l.m30617e(sSLSocket, "sslSocket");
        C7234l.m30617e(list, "protocols");
        try {
            SSLSockets.setUseSessionTickets(sSLSocket, true);
            SSLParameters sSLParameters = sSLSocket.getSSLParameters();
            C7234l.m30616d(sSLParameters, "sslParameters");
            Object[] array = C7462h.f27232c.mo25764b(list).toArray(new String[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            sSLParameters.setApplicationProtocols((String[]) array);
            sSLSocket.setSSLParameters(sSLParameters);
        } catch (IllegalArgumentException e) {
            throw new IOException("Android internal error", e);
        }
    }
}
