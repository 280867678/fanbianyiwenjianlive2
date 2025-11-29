package p451h.p452k0.p461k.p462i;

import android.annotation.SuppressLint;
import android.net.ssl.SSLSockets;
import android.os.Build;
import java.io.IOException;
import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;
import p451h.EnumC7641b0;
import p451h.p452k0.p461k.C7837h;

@SuppressLint({"NewApi"})
/* renamed from: h.k0.k.i.a */
/* loaded from: classes2.dex */
public final class C7839a implements AbstractC7859k {

    /* renamed from: a */
    public static final C7840a f30845a = new C7840a(null);

    /* renamed from: h.k0.k.i.a$a */
    /* loaded from: classes2.dex */
    public static final class C7840a {
        private C7840a() {
        }

        public /* synthetic */ C7840a(C7598g c7598g) {
            this();
        }

        /* renamed from: a */
        public final AbstractC7859k m1003a() {
            if (m1002b()) {
                return new C7839a();
            }
            return null;
        }

        /* renamed from: b */
        public final boolean m1002b() {
            return C7837h.f30844c.m1007h() && Build.VERSION.SDK_INT >= 29;
        }
    }

    @Override // p451h.p452k0.p461k.p462i.AbstractC7859k
    /* renamed from: a */
    public boolean mo979a(SSLSocket sSLSocket) {
        C7603l.m1980e(sSLSocket, "sslSocket");
        return SSLSockets.isSupportedSocket(sSLSocket);
    }

    @Override // p451h.p452k0.p461k.p462i.AbstractC7859k
    /* renamed from: b */
    public boolean mo978b() {
        return f30845a.m1002b();
    }

    @Override // p451h.p452k0.p461k.p462i.AbstractC7859k
    @SuppressLint({"NewApi"})
    /* renamed from: c */
    public String mo977c(SSLSocket sSLSocket) {
        C7603l.m1980e(sSLSocket, "sslSocket");
        String applicationProtocol = sSLSocket.getApplicationProtocol();
        if (applicationProtocol != null && (applicationProtocol.hashCode() != 0 || !applicationProtocol.equals(""))) {
            return applicationProtocol;
        }
        return null;
    }

    @Override // p451h.p452k0.p461k.p462i.AbstractC7859k
    @SuppressLint({"NewApi"})
    /* renamed from: d */
    public void mo976d(SSLSocket sSLSocket, String str, List<? extends EnumC7641b0> list) {
        C7603l.m1980e(sSLSocket, "sslSocket");
        C7603l.m1980e(list, "protocols");
        try {
            SSLSockets.setUseSessionTickets(sSLSocket, true);
            SSLParameters sSLParameters = sSLSocket.getSSLParameters();
            C7603l.m1981d(sSLParameters, "sslParameters");
            Object[] array = C7837h.f30844c.m1013b(list).toArray(new String[0]);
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
